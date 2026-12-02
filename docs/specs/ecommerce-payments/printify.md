PRINTIFY

What this node is for
This node lists shops, creates a product, publishes a product, submits an order, and reads one order in a Printify shop. Use it when you own the merchant account and you have the right to the artwork.

How it works
Set a personal access token and a shop id. This node calls https://api.printify.com and sends the token as Authorization Bearer, which is what Printify documents. The shop id goes in the path. If the shop id setting is empty, the input shop id is used instead.

Shop list is GET /v1/shops.json. Create product is POST /v1/shops/ and the shop id /products.json. Publish is POST to that product plus /publish.json. Submit order is POST /v1/shops/ and the shop id /orders.json. Read order is GET that orders path plus the order id and .json.

Publish does not push the product by itself unless the shop is connected to a sales channel. For a custom shop, Printify locks the product until publishing succeeds or fails. The body is a set of true or false flags for the fields you want included.

If you choose trigger, the node does not call Printify. It waits for an inbound webhook. Set Webhook Key. The input port is not used in that mode.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required for the HTTP calls. Send one object.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: shop_list, product_create, product_publish, order_submit, order_get, trigger.

product_id
The product to publish. Optional on the port. Required for product_publish.
Allowed values: a number, the Printify product id.

order_id
The order to read. Optional on the port. Required for order_get.
Allowed values: text, the Printify order id.

title
On product_create, the product title. On product_publish, send true to include the title in the publish. Optional.
Allowed values: text for a create, or true when publishing.

description
On product_create, the product description, which may contain HTML. On product_publish, send true to include the description. Optional.
Allowed values: text for a create, or true when publishing.

blueprint_id
The catalog blueprint. Optional on the port. Required for product_create. The stored default is 0, which is not a real blueprint.
Allowed values: a number, such as 384.

print_provider_id
Who prints the product. Optional on the port. Required for product_create. The stored default is 0.
Allowed values: a number, such as 1.

variants
On product_create, the variants to sell. Required for that call. On product_publish, this is a publish flag.
Allowed values: for a create, a list of objects with id, price, and is_enabled. Price is in cents. For a publish, send true to include variants.

print_areas
Where the artwork sits on the product. Optional. Sent on product_create.
Allowed values: a list. Each area can include variant_ids and placeholders. A placeholder has a position, such as front, and images.

tags
Tags on a new product, or a publish flag. Optional.
Allowed values: a list of text for a create, such as one tag summer. For a publish, send true to include tags.

images
A publish flag. Optional. Sent on product_publish.
Allowed values: text. Send true to publish images.

keyFeatures
A publish flag. Optional. Sent on product_publish.
Allowed values: text. Send true to publish key features.

shipping_template
A publish flag. Optional. Sent on product_publish.
Allowed values: text. Send true to publish the shipping template.

external_id
Your own order id. Optional. Sent on order_submit.
Allowed values: text, such as ORD-1001.

label
A label stored on the order. Optional. Sent on order_submit.
Allowed values: text.

line_items
What the order contains. Optional on the port. Required for order_submit.
Allowed values: a list. Each item needs product_id, variant_id, and quantity.

shipping_method
How the order ships. Optional on the port. Required by this node for order_submit. The stored default is 0. Printify treats 1 as the default when a caller omits it. This node still requires you to send it.
Allowed values: a number. Printify uses 1 for standard, 2 for express priority, 3 for Printify Express, and 4 for economy. Express and economy only work for products that are eligible, and economy ships only to the US.

send_shipping_notification
Whether Printify emails the customer. Optional. Sent on order_submit. Default false.
Allowed values: true or false.

address_to
Where the order ships. Optional on the port. Required for order_submit.
Allowed values: an object with first_name, last_name, email, phone, country, region, address1, city, and zip.

shop_id
A shop id used only when the shop id setting is empty. Optional.
Allowed values: text, the shop id.

Output port: output
You receive this object when the call succeeds. A webhook event uses the same object. Secrets are never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when Printify returns a status from 200 to 299.

http_status
The status code from Printify.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body, or the webhook event. Orders contain a delivery address. Do not write those values to a log.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default shop_list.
Allowed values: shop_list, product_create, product_publish, order_submit, order_get, trigger.

Api Token
Required. The personal access token. Sent as a bearer token. Never log it.
Allowed values: the token from the Printify account. The token needs the scopes for shops, products, or orders, depending on the call.

Shop Id
Required. The shop whose products and orders you are changing. Printify lists shops from GET /v1/shops.json.
Allowed values: the shop id.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses that same default of 25 seconds.
Allowed values: a number of seconds.

Webhook Key
Optional. Required when operation is trigger. Routes the inbound webhook to this node.
Allowed values: a webhook key from the engine.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the token is removed from the message.

INVALID_INPUT means a required field is missing. A product needs title, blueprint_id, print_provider_id, and variants. Publish needs product_id. An order needs line_items, shipping_method, and address_to. A read needs order_id.

AUTH_FAILED means the token was rejected or the token cannot access that shop.

RATE_LIMITED means Printify asked you to slow down.

A name that starts with HTTP_ and a status number means Printify returned an error status. Publish returns 400 when the shop is not connected to a channel, 404 when the product is missing, and 409 when the product is still syncing.

REQUEST_FAILED means the call did not finish, such as a timeout.
