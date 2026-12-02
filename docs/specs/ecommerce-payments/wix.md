WIX STORES

What this node is for
This node searches and reads Wix eCommerce orders, queries and reads catalog products through the stores reader, and updates one inventory item. You supply a site access token that is already refreshed. A public app still needs Wix app review. Catalog search on stores v3 is not used here.

How it works
Calls go to https://www.wixapis.com. The token is sent as a bearer token. The site id is sent as wix-site-id on every site call.

Order search is POST /ecom/v1/orders/search. Wix documents that method. The filter, sort, limit, and cursor you send are nested under search: filter and sort under search, and limit and cursor under search.cursorPaging. Wix defaults the sort to createdDate descending and the page size to 100. By default the search leaves out orders whose status is PENDING or REJECTED. Ask for those statuses in the filter if you need them. The search never returns INITIALIZED. Read that order with order get.

One order is GET /ecom/v1/orders/ and the id. Product query is POST /stores-reader/v1/products/query. Filter and sort are nested under query, and paging is query.paging. One product is GET /stores-reader/v1/products/ and the id.

Inventory update is PATCH /stores/v3/inventory-items/ and the inventory item id. The body is nested under inventoryItem: id, revision, quantity, and trackQuantity.

The same names exist as settings. Use the input when the value changes on each run. For revision, the setting is used only when the input revision is blank. Inventory v3 rejects an update whose revision is not the current one. Read the item, then send that revision unchanged. It increases by 1 on every update.

If you choose trigger, the node does not call Wix. It waits for an inbound webhook. Set Webhook Key. The input port is not used in that mode.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required for the HTTP calls. Send one object.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: order_list, order_get, product_list, product_get, inventory_update, trigger.

id
The order id or the product id. Optional on the port. Required for order_get and product_get.
Allowed values: the Wix id.

inventory_item_id
The inventory item to update. Optional on the port. Required for inventory_update. Nested as inventoryItem.id.
Allowed values: the inventory item id.

filter
A Wix query filter. Optional. On order_list it is sent as search.filter. On product_list it is sent as query.filter.
Allowed values: an object. An example is a status of APPROVED. Order search can filter status, paymentStatus, fulfillmentStatus, createdDate, and updatedDate, among the fields Wix marks as searchable.

sort
Sort rules. Optional. On order_list it is sent as search.sort. On product_list it is sent as query.sort.
Allowed values: a list of up to 4 objects. Each object has fieldName and order. Order is ASC or DESC.

limit
How many orders to return. Optional. Sent on order_list as search.cursorPaging.limit. Wix defaults this to 100 when you omit it.
Allowed values: a number from 0 to 100.

cursor
The next or previous page token. Optional. Sent on order_list as search.cursorPaging.cursor.
Allowed values: the cursor from pagingMetadata on the previous response. Leave it empty on the first page. Wix limits the token length.

paging
Page size and offset for products. Optional. Sent on product_list as query.paging.
Allowed values: an object with limit and offset, such as limit 50 and offset 0.

trackQuantity
Whether Wix tracks a quantity for this inventory item. Optional. Sent on inventory_update as inventoryItem.trackQuantity. Default false.
Allowed values: true or false.

revision
The current inventory revision. Optional on the port. Required for inventory_update. Nested as inventoryItem.revision. If this is blank, the Revision setting is sent instead.
Allowed values: the revision string from the item, such as 1. Do not invent the next number. Send the current value.

quantity
The stock count for a quantity-tracked item. Optional. Sent on inventory_update as inventoryItem.quantity. If this is blank, the Quantity setting is used when that setting is set.
Allowed values: an integer from minus 99999 to 99999.

Output port: output
You receive this object when the call succeeds. A webhook event uses the same object. Secrets are never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when Wix returns a status from 200 to 299.

http_status
The status code from Wix.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body, or the webhook event. Orders contain buyer details. Do not write those values to a log.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default order_list.
Allowed values: order_list, order_get, product_list, product_get, inventory_update, trigger.

Access Token
Required. A site access token that is already refreshed. Sent as a bearer token. Never log it. The token needs read orders for search, and the matching write scope for an inventory update.
Allowed values: the Wix access token for this site.

Site Id
Required. Sent as wix-site-id on every site call.
Allowed values: the Wix site id.

Filter
Optional. A stored Wix query filter. Same meaning as the input filter: search.filter for orders, query.filter for products.
Allowed values: an object, or empty.

Sort
Optional. A stored sort list. Same meaning as the input sort.
Allowed values: a list of up to 4 objects with fieldName and order ASC or DESC, or empty.

Limit
Optional. A stored order page size. Same meaning as the input limit.
Allowed values: a number from 0 to 100, or empty. Wix uses 100 when the limit is omitted.

Cursor
Optional. A stored order page cursor. Same meaning as the input cursor. Leave it empty on the first page.
Allowed values: a cursor string, or empty.

ID
Optional. A stored resource id for order_get or product_get when you want it kept on the node.
Allowed values: the Wix id, or empty.

Paging
Optional. A stored product page object. Same meaning as the input paging.
Allowed values: an object with limit and offset, or empty.

Inventory Item ID
Optional. A stored inventory item id for inventory_update.
Allowed values: the inventory item id, or empty. The call requires this id from the input or from this setting.

Revision
Optional. Used for inventory_update only when the input revision is blank. Inventory v3 needs the item's current revision.
Allowed values: the current revision string, or empty.

Quantity
Optional. A stored stock level used when the input quantity is blank.
Allowed values: an integer from minus 99999 to 99999, or empty. Only quantity-tracked items use it.

Trackquantity
Optional. Whether Wix tracks quantity. Same meaning as the input trackQuantity. Nested as inventoryItem.trackQuantity.
Allowed values: true or false, or empty.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses that same default of 25 seconds.
Allowed values: a number of seconds.

Webhook Key
Optional. Required when operation is trigger. Routes the inbound webhook to this node.
Allowed values: a webhook key from the engine.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the token is removed from the message.

INVALID_INPUT means an id is missing, the inventory revision is missing or stale, limit is outside 0 to 100, or sort has more than 4 rules.

AUTH_FAILED means the token was rejected, it is expired, or wix-site-id does not match the token.

RATE_LIMITED means Wix asked you to slow down.

A name that starts with HTTP_ and a status number means Wix returned an error status. A wrong revision is a common inventory failure. Read the item again and send the new revision.

REQUEST_FAILED means the call did not finish, such as a timeout.
