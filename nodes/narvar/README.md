NARVAR

What this node is for

Use Narvar for Hub Orders API v1 (enterprise). Enterprise/partner-gated.

How it works

Default host api.narvar.com/api/v1 overridable via store_host path prefix. Basic
account_id:api_key. The node signs the call with HTTP Basic authentication. The user name is
account_id and the password is api_key. Calls go to https://api.narvar.com/api/v1. Choose the
operation in settings, or send operation on the input to override it for one run. Fill the
fields that operation needs. Secrets stay in settings. Do not put them on the input.

Operations

order_push
The call is POST /orders. This operation does not mark an extra required field beyond the
credential and the operation name. Body fields: order_info, order_number, order_date,
order_items, shipments, billing, customer.

shipment_push
The call is PUT /orders/{order_number}/shipments. Required on this operation: order_number. Body
fields: shipments, carrier, tracking_number, ship_date, items_info.

return_create
The call is POST /{returns_path}. Required on this operation: returns_path.

Input port: input

This port is required. Send one object. One official API operation. Secrets stay in settings.

operation
Official API verb. Accepted values: order_push or shipment_push or return_create. Blank uses
settings.operation. trigger is ingress (BPMN message event), not an HTTP call.
Optional. Text. The stored default is order_push.
Allowed values: order_push or shipment_push or return_create.

order_number
Narvar order number (primary id). Path for shipment_push; nested as order_info.order_number on
order_push. Example: SO-1042.
Optional. Text.
Allowed values: text, as described above.

returns_path
Customer-specific returns path segment for return_create POST /{returns_path}. Not a public URL.
Example: returns/v1/orders.
Optional. Text.
Allowed values: text, as described above.

order_info
Full official order_info object for order_push. Escape hatch when you already have the payload.
Prefer the flat order_ fields. Example: {"order_number":"SO-1042","order_date":"2026-10-31"}.
Optional. An object.
Allowed values: an object, as described above.

order_date
Order placement date for order_push (sent as order_info.order_date). ISO date. Example:
2026-10-31.
Optional. Text.
Allowed values: text, as described above.

order_items
Order items for order_push (sent as order_info.order_items). Official: [{sku, name, quantity,
item_id, item_image}].
Optional. A list.
Allowed values: a list, as described above.

shipments
Shipments array for order_push (sent as order_info.shipments) and shipment_push. Official:
[{carrier, tracking_number, ship_date, items_info, shipped_to}].
Optional. A list.
Allowed values: a list, as described above.

billing
Billing object for order_push (sent as order_info.billing). Official: {amount, tax_amount}.
Optional. An object.
Allowed values: an object, as described above.

customer
Customer object for order_push (sent as order_info.customer). Official: {first_name, last_name,
email, phone, address}.
Optional. An object.
Allowed values: an object, as described above.

carrier
shipment_push carrier moniker when not wrapping a shipments array. EXACT common: ups or fedex or
usps or lasership or ontrac. Prefer shipments.
Optional. Text.
Allowed values: text, as described above.

tracking_number
shipment_push tracking number when not wrapping a shipments array. Example: 1Z999... Prefer
shipments.
Optional. Text.
Allowed values: text, as described above.

ship_date
shipment_push ship date when not wrapping a shipments array. ISO date. Prefer shipments.
Optional. Text.
Allowed values: text, as described above.

items_info
shipment_push items when not wrapping a shipments array. Official item shape: [{sku, quantity,
item_id}]. Prefer shipments.
Optional. A list.
Allowed values: a list, as described above.

Output port: output

You receive one object on this port. status=ok + data on 2xx. Secrets never present. A failed
call raises an error the workflow can catch on an error boundary.

status
Exact ok on HTTP 2xx.
Optional. Text.
Allowed values: text, as described above.

http_status
Provider HTTP status. Never includes secrets.
Optional. A number.
Allowed values: a number, as described above.

data
Parsed JSON body. May contain order PII, do not log values.
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. HTTP verb for this node. Accepted values: order_push or
shipment_push or return_create. trigger does not open a socket.
Required. A choice. The stored default is order_push.
Allowed values: order_push, shipment_push, return_create.

Api Key
The stored name is api_key. a secret stored on the node. Auth type basic. Never log. Customer
owns the merchant account.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Account Id
The stored name is account_id. Auth username / companion key (account_id).
Required. Text.
Allowed values: text, as described above.

Retailer Moniker
The stored name is retailer_moniker. Hub retailer slug.
Required. Text.
Allowed values: text, as described above.

Timeout Seconds
The stored name is timeout_seconds. Per-request HTTP timeout seconds (connect + read). <=0 uses
the catalog timeout.
Optional. A number. The stored default is 25.
Allowed values: a number, as described above.

When the call fails

On success, status is ok. data is the payload when the operation returns one. http_status is
present when the call used HTTP, and it is absent for work that stays inside the workflow. A
failed call raises an error the workflow can catch on an error boundary. Look for INVALID_INPUT
when a required field is missing or a value is not allowed, AUTH_FAILED when the credential was
rejected, RATE_LIMITED when the service is throttling, HTTP_ followed by the status when the
service returned an error status, REQUEST_FAILED when the call could not be completed. The error
does not include secrets. Check the operation, the required fields for that operation, the
credential, and the identifiers the call needs, such as an id or a host. If the service returns
a message inside data, read that message before you retry. If the status is unauthorized or
forbidden, replace the credential in settings. Do not paste it into the input.
