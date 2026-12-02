UNLEASHED

What this node is for
This node reads one product, one sales order, one purchase order, and stock on hand from Unleashed. It is a wholesale inventory read. It does not create orders.

How it works
Calls go to https://api.unleashedsoftware.com. Product read is GET /Products/ and the product GUID. Sales order read is GET /SalesOrders/ and the order GUID. Purchase order read is GET /PurchaseOrders/ and the order GUID. Stock on hand is GET /StockOnHand.

Unleashed documents five headers on every call: Content-Type, Accept, api-auth-id, api-auth-signature, and client-type. The signature is a Base64 HMAC-SHA256 of the query string only, using the API private key. An empty query still needs a signature of an empty string. A bad or missing signature comes back as 403.

This node sends the API id in api-auth-id and sends client-type. It does not compute or send api-auth-signature. That is how the node is defined. A call can fail with 403 until a signature is present, because Unleashed requires it and this node does not add it.

There is no webhook listener on this node.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required. Send one object.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: product_get, sales_order_get, purchase_order_get, stock_on_hand.

productGuid
The product to read. Optional on the port. Required for product_get.
Allowed values: the product GUID. Unleashed writes it as 36 characters with hyphens, in the form 8-4-4-4-12.

orderGuid
The order to read. Optional on the port. Required for sales_order_get and purchase_order_get.
Allowed values: the sales order GUID or the purchase order GUID, in the same GUID form.

warehouseCode
Which warehouse the stock read covers. Optional. Sent on stock_on_hand.
Allowed values: the warehouse code. Leave it empty to skip the filter.

asAtDate
The date the stock read should use. Optional. Sent on stock_on_hand.
Allowed values: text. Leave it empty to skip the filter.

Output port: output
You receive this object when the call succeeds. Secrets are never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when Unleashed returns a status from 200 to 299.

http_status
The status code from Unleashed.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body. Orders can contain a customer. Do not write those values to a log.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default product_get.
Allowed values: product_get, sales_order_get, purchase_order_get, stock_on_hand.

Api Id
Required. The Unleashed API id. Sent as api-auth-id. Never log it. This is not the private key. The private key would be used to sign the request, and this node does not send that signature.
Allowed values: the API id from the Unleashed API access page.

Client Type
Required. Sent as the client-type header so Unleashed can identify the integration.
Allowed values: free text. Use lowercase, no spaces, and no special characters. Keep it short, about 20 characters. Use account name, a slash, and app name for an in-house integration, or partner name, a slash, and app name when someone else built it. An example is yourcompany/studioquack.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses that same default of 25 seconds.
Allowed values: a number of seconds.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the API id is removed from the message.

INVALID_INPUT means the GUID for that operation is missing or not a GUID.

AUTH_FAILED means Unleashed rejected the call. The usual cause is the missing api-auth-signature. Confirm the API id and client-type as well. A 403 from Unleashed means the signature check failed.

RATE_LIMITED means Unleashed asked you to slow down.

A name that starts with HTTP_ and a status number means Unleashed returned an error status. Read http_status.

REQUEST_FAILED means the call did not finish, such as a timeout.
