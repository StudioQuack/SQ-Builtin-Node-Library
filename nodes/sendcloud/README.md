Sendcloud

What this node is for

EU fulfillment via Sendcloud API v3. Parcel_create requires ship_with, to_address, from_address, parcels. Basic auth public_key:secret_key. Never log keys or addresses. Inbound webhooks: selecting the :listen operation (trigger) via webhook_key (the webhook key) blocks the canvas INPUT port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://panel.sendcloud.sc/api/v3. The node uses HTTP basic authentication. The user name is the public_key setting and the password is the secret_key setting.

Sendcloud documents shipment calls on the v3 API with basic authentication. Creating a shipment can succeed. HTTP level and still fail the carrier announcement, so check the status in the body.

Operations

parcel_create

Sends POST to /shipments/announce. Required input: ship_with, to_address, from_address, parcels. Body fields: ship_with, to_address, from_address, parcels, brand_id, order_number, total_order_price, external_reference_id, customs_information. Body format: application/json.

label_create

Sends GET to /parcels/{id}/documents/label. Required input: id.

shipping_method_list

Sends POST to /shipping-options. Body fields: from_address, to_address, parcels, functionalities. Body format: application/json.

trigger

This operation does not send an HTTP request. An inbound message starts the workflow, and the input port is not used for that call.

Input port: input

This port is required. Send one object. One official API operation. Secrets stay in settings.

operation
Official API v3 verb. Blank uses settings.operation. trigger (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port).
Optional.
Allowed values: parcel_create, label_create, shipping_method_list, or trigger.

id
Parcel id for label_create path /parcels/{id}/documents/label.
Optional.
Allowed values: text.

ship_with
How to ship. Required on parcel_create. Official: {"type":"shipping_option_code","properties":{"shipping_option_code":"postnl:standard","contract_id":517}}.
Optional.
Allowed values: an object.

to_address
Recipient address for parcel_create (required) and shipping_method_list. Official Sendcloud address: name, company_name, address_line_1, house_number, city, postal_code, country_code, email, phone_number.
Optional.
Allowed values: an object.

from_address
Sender address for parcel_create (required) and shipping_method_list. Full address or {"sender_address_id":123}.
Optional.
Allowed values: an object.

parcels
Parcels array (1, 15) for parcel_create (required) and shipping_method_list. Each: weight {value,unit}, optional dimensions and parcel_items.
Optional.
Allowed values: a list.

brand_id
Brand id for parcel_create. When omitted, brand of from_address.sender_address_id is used.
Optional.
Allowed values: a number.

order_number
Shop/order number on parcel_create. Example: ORD-1042.
Optional.
Allowed values: text.

total_order_price
Official price object on parcel_create: {"value":"12.65","currency":"EUR"}.
Optional.
Allowed values: an object.

external_reference_id
Your external shipment id on parcel_create.
Optional.
Allowed values: text.

customs_information
Customs block on parcel_create for non-EU: invoice_number, export_reason, invoice_date, goods_description.
Optional.
Allowed values: an object.

functionalities
shipping_method_list filter, e.g. {"signature":true}. Omit to list activated options.
Optional.
Allowed values: an object.

accept
label_create Accept header. application/pdf (default) or application/zpl or image/png.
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
HTTP verb for this node v3. Selecting trigger (:listen role) reveals webhook_key (the webhook key), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required.
Default: parcel_create.
Allowed values: parcel_create:Parcel Create, label_create:Label Create, shipping_method_list:Shipping Method List, or trigger:Trigger (Incoming):listen.

Secret Key
StudioQuack secret. Auth type basic. Never log. Customer owns the merchant account.
Required.
Allowed values: a secret. Do not put this value on the input port.

Public Key
Auth username / companion key (public_key).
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
