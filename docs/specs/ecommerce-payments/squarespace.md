SQUARESPACE COMMERCE

What this node is for
This node lists and reads Squarespace Commerce orders, reads inventory, and lists products. Access depends on the Squarespace plan and on partner access. It does not take payment card data.

How it works
Calls go to https://api.squarespace.com. The API key is sent as a bearer token. Squarespace versions each resource on its own. This node uses Orders 1.0, Inventory 1.0, and Products v2. Those are the current versions on the Squarespace versioning page: orders and inventory stay on 1.0, and products are v2. The product path is /v2/commerce/products, not a 1.0 path.

Order list is GET /1.0/commerce/orders. One order is GET /1.0/commerce/orders/ and the id. Inventory is GET /1.0/commerce/inventory. Product list is GET /v2/commerce/products.

If you choose trigger, the node does not call Squarespace. It waits for an inbound webhook. Set Webhook Key. The input port is not used in that mode.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required for the HTTP calls. Send one object.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: order_list, order_get, inventory_get, product_list, trigger.

id
The order id. Optional on the port. Required for order_get.
Allowed values: the Squarespace order id.

cursor
The next page token. Optional. Sent on order_list, inventory_get, and product_list.
Allowed values: the cursor from the previous response. Leave it empty for the first page.

modifiedAfter
Only return orders modified after this time. Optional. Sent on order_list.
Allowed values: text the orders API accepts as modifiedAfter. Leave it empty to skip the bound.

modifiedBefore
Only return orders modified before this time. Optional. Sent on order_list.
Allowed values: text the orders API accepts as modifiedBefore. Leave it empty to skip the bound.

Output port: output
You receive this object when the call succeeds. A webhook event uses the same object. Secrets are never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when Squarespace returns a status from 200 to 299.

http_status
The status code from Squarespace.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body, or the webhook event. Orders can contain a buyer address. Do not write those values to a log.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default order_list.
Allowed values: order_list, order_get, inventory_get, product_list, trigger.

Api Key
Required. The Commerce API key. Sent as a bearer token. Never log it.
Allowed values: the key from the Squarespace site. The site plan must allow the Commerce API.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses that same default of 25 seconds.
Allowed values: a number of seconds.

Webhook Key
Optional. Required when operation is trigger. Routes the inbound webhook to this node.
Allowed values: a webhook key from the engine.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the key is removed from the message.

INVALID_INPUT means order_get is missing id, or a cursor is not the token from the previous page.

AUTH_FAILED means the key was rejected, or the plan does not include that Commerce API.

RATE_LIMITED means Squarespace asked you to slow down.

A name that starts with HTTP_ and a status number means Squarespace returned an error status. Read http_status.

REQUEST_FAILED means the call did not finish, such as a timeout.
