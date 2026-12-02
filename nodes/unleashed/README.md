UNLEASHED

What this node is for

api.unleashedsoftware.com. Official auth is api-auth-id + HMAC-SHA256 of the query
string. Wholesale inventory. Never log customer PII.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://api.unleashedsoftware.com. The Api Id setting is sent in the
api-auth-id header. On success the output has status ok, the HTTP status, and data with
the parsed body. Leave optional fields blank when you are not using them. Keep
credentials in the settings. Every call also sends client-type set from {client_type}.
The getting started page says a partial update overwrites omitted fields with blanks, so
send a full object when you update. This node sends the API id in the api-auth-id header
and does not add an HMAC signature of the query string.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

product_get

GET https://api.unleashedsoftware.com/Products/{productGuid}. Requires productGuid. Path
fields: productGuid.

sales_order_get

GET https://api.unleashedsoftware.com/SalesOrders/{orderGuid}. Requires orderGuid. Path
fields: orderGuid.

purchase_order_get

GET https://api.unleashedsoftware.com/PurchaseOrders/{orderGuid}. Requires orderGuid.
Path fields: orderGuid.

stock_on_hand

GET https://api.unleashedsoftware.com/StockOnHand. No input field is marked required.
Query fields: warehouseCode and asAtDate.

Input port: input

This port is required. Send one object. Do not put secrets on this port. One official
API operation. Secrets stay in settings.

operation

Official API verb. Accepted values: product_get or sales_order_get or purchase_order_get
or stock_on_hand. Blank uses settings.operation. trigger is ingress (workflow message
event), not an HTTP call. Optional.
Allowed values: product_get, sales_order_get, purchase_order_get, and stock_on_hand.

productGuid

URL path parameter productGuid for operation: product_get. Required by: product_get.
Optional here. Required for product_get.
Allowed values: text.

orderGuid

URL path parameter orderGuid for operations: sales_order_get, purchase_order_get.
Required by: sales_order_get, purchase_order_get. Optional here. Required for
sales_order_get and purchase_order_get.
Allowed values: text.

warehouseCode

WarehouseCode. Stock_on_hand can send it as a query parameter. Optional.
Allowed values: text.

asAtDate

AsAtDate. Stock_on_hand can send it as a query parameter. Optional.
Allowed values: text.

Output port: output

The node returns one object on this port. status=ok + data on 2xx. Secrets never
present. Errors raise a workflow error for the error boundary event (INVALID_INPUT,
AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets are redacted.

status

Exact ok on HTTP 2xx. Optional.
Allowed values: text.

http_status

Provider HTTP status. Never includes secrets. Optional.
Allowed values: a number.

data

Parsed JSON body. May contain order PII, do not log values. Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Accepted values: product_get or sales_order_get or purchase_order_get or stock_on_hand.
trigger does not open a socket. Required.
Allowed values: product_get, sales_order_get, purchase_order_get, and stock_on_hand.
Default: product_get.

Api Id

Unleashed API id. Header api-auth-id. StudioQuack secret. Never log. Customer owns the
merchant account. Store this as a credential. Do not send it on the input. Required.
Allowed values: a secret.

Client Type

Sent as the client-type header Unleashed requires on every request to identify the
integration. Free text, lowercase, no spaces or special characters, ideally ~20
characters: / for in-house integrations or / when outsourced. Example:
yourcompany/studioquack. Required.
Allowed values: text.

Timeout Seconds

Per-request HTTP timeout seconds (connect + read). Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. status=ok + data on 2xx.
Secrets never present. Errors raise a workflow error for the error boundary event
(INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets
are redacted.
