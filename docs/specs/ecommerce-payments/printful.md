PRINTFUL

What this node is for
This node creates a synced store product, creates and reads orders, uploads a print file from an address, and asks for shipping rates on Printful. Use it when the merchant account is yours and you already have the right to the artwork. Do not send the artwork as raw file bytes. Send a file address.

How it works
Set a private token. The token is sent as a bearer token. If the token is an account token, also set the store id. That id is sent as the header X-PF-Store-Id when it is not blank, and it is left off when it is blank.

Most calls use the v2 address api.printful.com/v2. Creating the synced store product is the exception: this node posts that call to the v1 address api.printful.com/store/products, because the node still defines store product sync on v1.

If you choose trigger, the node does not call Printful. It waits for an inbound webhook. Set Webhook Key for that mode. The input port is not used while trigger is selected. A webhook event arrives on the output.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required for the HTTP calls. Send one object. Trigger does not use this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: sync_product, order_create, order_get, file_upload, shipping_rates, trigger.

id
The order id. Optional on the port. Required for order_get.
Allowed values: the Printful order id.

url
Where Printful should read the artwork. Optional on the port. Required for file_upload.
Allowed values: an address Printful can fetch. Do not send the file bytes in this node.

filename
The file name to store with the upload. Optional. Sent on file_upload.
Allowed values: text.

sync_product
The v1 product object. Optional on the port. Required for sync_product. It needs a name.
Allowed values: an object. A minimum object is a name, such as Tee.

sync_variants
The v1 variants for that product. Optional. Sent on sync_product.
Allowed values: a list. Each item can include variant_id, retail_price, and files.

recipient
Who the shipment is for. Optional on the port. Required for order_create and shipping_rates.
Allowed values: an object. Required keys are name, address1, city, country_code, and zip. You can also send state_code, email, and phone.

order_items
What to print. Optional. Sent on order_create and shipping_rates.
Allowed values: a list. Each item can include source, catalog_variant_id, quantity, and placements. Printful rate quotes need the recipient, the variant and quantity, and a currency. This node has no currency field, so the currency is not sent.

items
Another name for the line items. Optional. Sent on order_create and shipping_rates. Prefer order_items.
Allowed values: a list, same shape as order_items.

external_id
Your own order id. Optional. Sent on order_create.
Allowed values: text, such as ORD-1001.

shipping
The shipping method on a new order. Optional. Sent on order_create.
Allowed values: text. Common values are STANDARD and EXPRESS. Printful rate results use the same shipping names.

role
How the uploaded file is used. Optional. Sent on file_upload.
Allowed values: text. Common values are printfile, preview, and label.

Output port: output
You receive this object when the call succeeds. A webhook event uses the same object. Secrets are never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when Printful returns a status from 200 to 299.

http_status
The status code from Printful.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body, or the webhook event. Orders can contain a person's address. Do not write those values to a log.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default sync_product.
Allowed values: sync_product, order_create, order_get, file_upload, shipping_rates, trigger. Trigger listens for a webhook and does not call Printful.

Api Token
Required. The private token. Sent as a bearer token. Never log it.
Allowed values: the token from the Printful account.

Store Id
Optional. Sent as X-PF-Store-Id when set. Account-level tokens need it. Leave it empty to omit the header.
Allowed values: the Printful store id, or empty.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses that same default of 25 seconds.
Allowed values: a number of seconds.

Webhook Key
Optional. Required when operation is trigger. Routes the inbound webhook to this node.
Allowed values: a webhook key from the engine.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the token is removed from the message.

INVALID_INPUT means a field that operation needs is missing. Check sync_product for a product, recipient for an order or a rate quote, url for a file, and id for an order read.

AUTH_FAILED means the token was rejected. For an account token, also set Store Id.

RATE_LIMITED means Printful asked you to slow down.

A name that starts with HTTP_ and a status number means Printful returned an error status. Read http_status.

REQUEST_FAILED means the call did not finish, such as a timeout. Raise Timeout Seconds or check that the file address is reachable.
