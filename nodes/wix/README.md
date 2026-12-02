WIX STORES

What this node is for

Wix eCom Orders v1 (POST /ecom/v1/orders/search), Stores Catalog v1 reader (POST
/stores-reader/v1/products/query still published), Inventory v3 PATCH
/stores/v3/inventory-items/{id} on www.wixapis.com. Catalog v3 search is POST
/stores/v3/products/search, not switched here. Bearer site access token (operator
supplies refreshed token). App review for public apps.
https://dev.wix.com/docs/api-reference/business-solutions/e-commerce/orders/orders/search-orders

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://www.wixapis.com. The Access Token setting is sent as an Authorization
Bearer token. On success the output has status ok, the HTTP status, and data with the
parsed body. Leave optional fields blank when you are not using them. Keep credentials
in the settings. Every call also sends wix-site-id set from {site_id}. A listen or
trigger operation does not call the vendor. The input port is not used. Set the webhook
key. The event starts a message event.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

order_list

POST https://www.wixapis.com/ecom/v1/orders/search. No input field is marked required.
Body fields: filter, sort, limit, and cursor. Field placement: filter is sent as
search.filter, sort is sent as search.sort, limit is sent as search.cursorPaging.limit,
and cursor is sent as search.cursorPaging.cursor.

order_get

GET https://www.wixapis.com/ecom/v1/orders/{id}. Requires id. Path fields: id.

product_list

POST https://www.wixapis.com/stores-reader/v1/products/query. No input field is marked
required. Body fields: filter, sort, and paging. Field placement: filter is sent as
query.filter, sort is sent as query.sort, and paging is sent as query.paging.

product_get

GET https://www.wixapis.com/stores-reader/v1/products/{id}. Requires id. Path fields:
id.

inventory_update

PATCH https://www.wixapis.com/stores/v3/inventory-items/{inventory_item_id}. Requires
inventory_item_id and revision. Path fields: inventory_item_id. Body fields:
inventory_item_id, revision, quantity, and trackQuantity. Field placement:
inventory_item_id is sent as inventoryItem.id, revision is sent as
inventoryItem.revision, quantity is sent as inventoryItem.quantity, and trackQuantity is
sent as inventoryItem.trackQuantity.

trigger

This choice does not call the vendor. It receives an inbound webhook and the workflow
starts from a message event. The input port is not used on that path. Set the webhook
key so the engine can route the call.

Input port: input

This port is required. Send one object. Do not put secrets on this port. One official
API operation. Secrets stay in settings.

operation

Official API verb. Accepted values: order_list or order_get or product_list or
product_get or inventory_update or trigger. Blank uses settings.operation. Optional.
Allowed values: order_list, order_get, product_list, product_get, inventory_update, and trigger.

id

Resource id for get/update/delete path {id} when that operation needs it. Optional here.
Required for order_get and product_get.
Allowed values: text.

inventory_item_id

URL path parameter inventory_item_id for operation: inventory_update. Required by:
inventory_update. Optional here. Required for inventory_update.
Allowed values: text.

filter

Wix query-language filter. order_list nests as search.filter; product_list as
query.filter. Example: {"status":"APPROVED"}. Optional.
Allowed values: an object.

sort

Sort objects [{fieldName, order: ASC or DESC}]. Max 4. order_list → search.sort;
product_list → query.sort. Example: [{"fieldName":"createdDate","order":"DESC"}].
Optional.
Allowed values: a list.

limit

order_list cursorPaging.limit. 0-100, default 100. Example: 50. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

cursor

order_list paging cursor from the previous pagingMetadata. Omit on the first page.
Optional.
Allowed values: text.

paging

product_list query.paging {limit, offset}. Example: {"limit":50,"offset":0}. Optional.
Allowed values: an object.

trackQuantity

inventory_update. Whether Wix tracks quantity for this item. Nested as
inventoryItem.trackQuantity. Optional.
Allowed values: true or false.

revision

inventory_update current inventory item revision (required by Inventory v3 to prevent
overwrites; increments by 1 on every update). Read it from the item first, then pass it
unchanged. Nested as inventoryItem.revision. Example: "1". Optional here. Required for
inventory_update.
Allowed values: text.

quantity

inventory_update stock level for quantity-tracked items (integer -99999.99999). Nested
as inventoryItem.quantity. Example: 106. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

Output port: output

The node returns one object on this port. status=ok + data on 2xx. Inbound webhook
events (:listen) emit normalized event data on output. Secrets never present. Errors
raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED,
RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets are redacted.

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

Accepted values: order_list or order_get or product_list or product_get or
inventory_update or trigger. Required.
Allowed values: order_list, order_get, product_list, product_get, inventory_update, and trigger.
Default: order_list.

Access Token

StudioQuack secret. Auth type bearer. Never log. Customer owns the merchant account.
Store this as a credential. Do not send it on the input. Required.
Allowed values: a secret.

Site Id

Wix site id. Sent as wix-site-id on every site-level REST call. Required.
Allowed values: text.

Filter

Wix query-language filter. order_list nests as search.filter; product_list as
query.filter. Example: {"status":"APPROVED"}. Optional.
Allowed values: an object.

Sort

Sort objects [{fieldName, order: ASC or DESC}]. Max 4. order_list → search.sort;
product_list → query.sort. Example: [{"fieldName":"createdDate","order":"DESC"}].
Optional.
Allowed values: a list.

Limit

order_list cursorPaging.limit. 0-100, default 100. Example: 50. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

Cursor

order_list paging cursor from the previous pagingMetadata. Omit on the first page.
Optional.
Allowed values: text.

ID

Resource id for get/update/delete path {id} when that operation needs it. Optional here.
Required for order_get and product_get.
Allowed values: text.

Paging

product_list query.paging {limit, offset}. Example: {"limit":50,"offset":0}. Optional.
Allowed values: an object.

Inventory Item ID

URL path parameter inventory_item_id for operation: inventory_update. Required by:
inventory_update. Optional here. Required for inventory_update.
Allowed values: text.

Revision

Fallback inventory_update revision when INPUT revision is blank. Inventory v3 requires
the item's CURRENT revision (it increments on every update), so prefer passing it per
run on INPUT. Nested as inventoryItem.revision. Example: "1". Optional here. Required
for inventory_update.
Allowed values: text.

Quantity

Default inventory_update stock level when INPUT quantity is blank (integer -99999.99999,
quantity-tracked items only). Nested as inventoryItem.quantity. Example: 106. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

Trackquantity

inventory_update. Whether Wix tracks quantity for this item. Nested as
inventoryItem.trackQuantity. Optional.
Allowed values: true or false.

Timeout Seconds

Per-request HTTP timeout seconds (connect + read). Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

Webhook Key

Webhook key. The engine uses this key to route an inbound webhook to this node.
Optional.
Allowed values: a webhook key.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. status=ok + data on 2xx.
Inbound webhook events (:listen) emit normalized event data on output. Secrets never
present. Errors raise a workflow error for the error boundary event (INVALID_INPUT,
AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets are redacted.
