NARVAR

What this node is for

This node is for Narvar. Narvar Hub Orders API v1 (enterprise).
Enterprise/partner-gated.
Default host api.narvar.com/api/v1 overridable via store_host path prefix.
Basic account_id:api_key.
return_create uses customer returns_path only, unverified public Returns URL.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
HTTP Basic uses the setting account_id as the username and api_key as the password.
The base address is https://api.narvar.com/api/v1.

Operations

order_push
POST https://api.narvar.com/api/v1/orders
Required fields: none.
Body fields: order_info, order_number, order_date, order_items, shipments, billing, customer.

shipment_push
PUT https://api.narvar.com/api/v1/orders/{order_number}/shipments
Required fields: order_number.
Body fields: shipments, carrier, tracking_number, ship_date, items_info.

return_create
POST https://api.narvar.com/api/v1/{returns_path}
Required fields: returns_path.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
One official API operation.

operation
Optional. Text. Official API verb.
Allowed values: order_push, shipment_push, or return_create.

order_number
Optional. Text. Narvar order number (primary id). Path for shipment_push; nested as order_info.order_number on order_push. Example: SO-1042.
Allowed values: text. Leave it empty to omit it.
Required when the operation is shipment_push.
Also sent on order_push as body.

returns_path
Optional. Text. Customer-specific returns path segment for return_create POST /{returns_path}. Not a public URL. Example: returns/v1/orders.
Allowed values: text. Leave it empty to omit it.
Required when the operation is return_create.

order_info
Optional. An object. Full official order_info object for order_push. Escape hatch when you already have the payload. Prefer the flat order_ fields.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on order_push as body.

order_date
Optional. Text. Order placement date for order_push (→ order_info.order_date). ISO date. Example: 2026-10-31.
Allowed values: text. Leave it empty to omit it.
Also sent on order_push as body.

order_items
Optional. A list. Order items for order_push (→ order_info.order_items). Official: [{sku, name, quantity, item_id, item_image}].
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Also sent on order_push as body.

shipments
Optional. A list. Shipments array for order_push (→ order_info.shipments) and shipment_push. Official: [{carrier, tracking_number, ship_date, items_info, shipped_to}].
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Also sent on order_push as body, shipment_push as body.

billing
Optional. An object. Billing object for order_push (→ order_info.billing). Official: {amount, tax_amount}.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on order_push as body.

customer
Optional. An object. Customer object for order_push (→ order_info.customer). Official: {first_name, last_name, email, phone, address}.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on order_push as body.

carrier
Optional. Text. shipment_push carrier moniker when not wrapping a shipments array. Prefer shipments.
Allowed values: ups, fedex, usps, lasership, or ontrac.
Also sent on shipment_push as body.

tracking_number
Optional. Text. shipment_push tracking number when not wrapping a shipments array. Example: 1Z999 and similar values Prefer shipments.
Allowed values: text. Leave it empty to omit it.
Also sent on shipment_push as body.

ship_date
Optional. Text. shipment_push ship date when not wrapping a shipments array. ISO date. Prefer shipments.
Allowed values: text. Leave it empty to omit it.
Also sent on shipment_push as body.

items_info
Optional. A list. shipment_push items when not wrapping a shipments array. Official item shape: [{sku, quantity, item_id}]. Prefer shipments.
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Also sent on shipment_push as body.

Output port: output

This port is required. You receive one object when the call succeeds.
status=ok + data on 2xx.
Secrets never present.

status
Returned when the call succeeds. Text. The node passes this value through.
Allowed values: text.

http_status
Returned when the call succeeds. A number. Provider HTTP status. Never includes secrets.
Allowed values: a number.

data
Returned when the call succeeds. An object. Parsed JSON body. May contain order PII, do not log values.
Allowed values: an object.

Settings

Operation
Required. A choice. trigger does not open a socket.
Allowed values: order_push, shipment_push, or return_create.
Default: order_push.

Api Key
Required. Secret text. StudioQuack secret. Auth type basic. Never log. Customer owns the merchant account.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Account Id
Required. Text. Auth username / companion key (account_id).
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Retailer Moniker
Required. Text. Hub retailer slug.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Timeout Seconds
Optional. A number. Per-request HTTP timeout seconds (connect + read).
Allowed values: a number.
Default: 25.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
