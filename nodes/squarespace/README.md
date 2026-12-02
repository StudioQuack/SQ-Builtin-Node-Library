Squarespace Commerce

What this node is for

Squarespace Commerce Orders 1.0, Inventory 1.0, Products v2 (URI /v2/commerce/products, not /2.0), Webhook Subscriptions 1.0. Partner/plan gated. Bearer API key. Inbound webhooks: selecting the :listen operation (trigger) via webhook_key (the webhook key) blocks the canvas INPUT port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://api.squarespace.com. The node sends the api_key setting as a bearer token in the Authorization header.

Squarespace documents commerce calls with a bearer key. Orders use version 1.0 under /1.0/commerce/orders. Product calls use /v2/commerce/products.

Operations

order_list

Sends GET to /1.0/commerce/orders. Query fields: cursor, modifiedAfter, modifiedBefore.

order_get

Sends GET to /1.0/commerce/orders/{id}. Required input: id.

inventory_get

Sends GET to /1.0/commerce/inventory. Query fields: cursor.

product_list

Sends GET to /v2/commerce/products. Query fields: cursor.

trigger

This operation does not send an HTTP request. An inbound message starts the workflow, and the input port is not used for that call.

Input port: input

This port is required. Send one object. One official API operation. Secrets stay in settings.

operation
Official API verb. Blank uses settings.operation. trigger (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port).
Optional.
Allowed values: order_list, order_get, inventory_get, product_list, or trigger.

id
Resource id for get/update/delete path {id} when that operation needs it.
Optional.
Allowed values: text.

cursor
Query-string parameter cursor for operations: order_list, inventory_get, product_list.
Optional.
Allowed values: text.

modifiedAfter
Query-string parameter modifiedAfter for operation: order_list.
Optional.
Allowed values: text.

modifiedBefore
Query-string parameter modifiedBefore for operation: order_list.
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
Allowed values: order_list:Order List, order_get:Order Get, inventory_get:Inventory Get, product_list:Product List, or trigger:Trigger (Incoming):listen.

Api Key
StudioQuack secret. Auth type bearer. Never log. Customer owns the merchant account.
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
