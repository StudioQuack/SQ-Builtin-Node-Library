ShipStation

What this node is for

ShipStation API v2. Shipment_create sends official shipments[] (V2 has no sales-order endpoints). Label_create sends shipment or rate_id/shipment_id. Auth header API-Key. Never log api_key. Inbound webhooks: selecting the :listen operation (trigger) via webhook_key (the webhook key) blocks the canvas INPUT port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://api.shipstation.com. The node sends the api_key setting in the API-Key header.

ShipStation documents the API-Key header and HTTPS on api.shipstation.com. Creating shipments is a POST of a shipments array.

Operations

order_list

Sends GET to /v2/shipments. Query fields: page, page_size, shipment_status, batch_id.

shipment_create

Sends POST to /v2/shipments. Required input: shipments. Body fields: shipments. Body format: application/json.

label_create

Sends POST to /v2/labels. Body fields: shipment, rate_id, shipment_id, validate_address, label_format, label_layout. Body format: application/json.

trigger

This operation does not send an HTTP request. An inbound message starts the workflow, and the input port is not used for that call.

Input port: input

This port is required. Send one object. One official API operation. Secrets stay in settings.

operation
Official API verb. Blank uses settings.operation. trigger (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port).
Optional.
Allowed values: order_list, shipment_create, label_create, or trigger.

page
order_list page (1-based).
Optional.
Allowed values: a number.

page_size
order_list page size.
Optional.
Allowed values: a number.

shipments
Official shipments array for shipment_create (POST /v2/shipments). Each item requires ship_to, packages, and ship_from or warehouse_id. Optional: carrier_id, service_code, items, customs.
Optional.
Allowed values: a list.

shipment
Label shipment object for label_create (POST /v2/labels) when not using rate_id/shipment_id. Requires carrier_id, service_code, ship_to, ship_from, packages[].weight.
Optional.
Allowed values: an object.

rate_id
Existing rate id for label_create from a quoted rate.
Optional.
Allowed values: text.

shipment_id
Existing shipment id for label_create from a created shipment.
Optional.
Allowed values: text.

validate_address
Address validation on label_create.
Optional.
Allowed values: no_validation, validate_only, or validate_and_clean.

label_format
label_create format. pdf or png or zpl. Example: pdf.
Optional.
Allowed values: text.

label_layout
label_create layout. 4x6 or letter. Example: 4x6.
Optional.
Allowed values: text.

shipment_status
order_list filter. pending or processing or label_purchased or cancelled.
Optional.
Allowed values: text.

batch_id
order_list filter by batch id.
Optional.
Allowed values: text.

Output port: output

You receive one object on this port when the node finishes. status=ok + data on 2xx. Inbound webhook events (:listen) emit normalized event data on output. Secrets never present. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
This is the status value.
Optional.
Allowed values: ok on HTTP 2xx.

http_status
Provider HTTP status. Never includes secrets.
Optional.
Allowed values: a number.

data
Parsed JSON body. May contain order PII. do not log values.
Optional.
Allowed values: an object.

Settings

Operation
HTTP verb for this node. Selecting trigger (:listen role) reveals webhook_key (the webhook key), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required.
Default: order_list.
Allowed values: order_list:Order List, shipment_create:Shipment Create, label_create:Label Create, or trigger:Trigger (Incoming):listen.

Api Key
StudioQuack secret. Auth type header API-Key (docs.shipstation.com/authentication). Never log. Customer owns the merchant account.
Required.
Allowed values: a secret. Do not put this value on the input port.

Timeout Seconds
Per-request HTTP timeout seconds (connect + read). =0 uses api_spec defaultTimeout.
Optional.
Default: 25.
Allowed values: a number.

Webhook Key
Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional.
Allowed values: a webhook key for this environment.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
