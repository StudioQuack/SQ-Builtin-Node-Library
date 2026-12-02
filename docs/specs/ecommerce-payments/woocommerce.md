WOOCOMMERCE

What this node is for
This node creates, reads, lists, updates, and deletes customers, orders, and products on a WooCommerce shop through the REST API version wc/v3. The shop must be yours. Card capture is not this node.

How it works
Set the store hostname, the consumer key, and the consumer secret. The hostname has no scheme. Calls use HTTPS at https:// that host /wp-json/wc/v3/. WooCommerce documents that base path. The key is the HTTP Basic username and the secret is the password, which is the REST key pair from the WordPress admin.

Customers live under /customers. Orders live under /orders. Products live under /products. Create is POST. Read one is GET with the id. List is GET on the collection. Update is PUT with the id. Delete is DELETE with the id. Delete accepts a force query. WooCommerce documents force as text: true deletes the record permanently, and the default false moves it to the trash.

If you choose trigger, the node does not call the shop. It waits for an inbound webhook. Set Webhook Key. The input port is not used in that mode.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required for the HTTP calls. Send one object. Send only the fields that operation uses.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: customer_create, customer_get, customer_list, customer_update, customer_delete, order_create, order_get, order_list, order_update, order_delete, product_create, product_get, product_list, product_update, product_delete, trigger.

id
The customer, order, or product id. Optional on the port. Required for every get, update, and delete.
Allowed values: the id from the shop.

email
Customer email. Optional on the port. Required for customer_create. Also sent on customer_update. This is personal data. Do not log it. WooCommerce marks email as mandatory when you create a customer.
Allowed values: an email address.

first_name
Customer first name. Optional. Sent on customer_create and customer_update.
Allowed values: text.

last_name
Customer last name. Optional. Sent on customer_create and customer_update.
Allowed values: text.

username
The WordPress username. Optional. Sent on customer_create and customer_update. WooCommerce does not let you change the username later, so set it on create.
Allowed values: text.

billing
Billing address. Optional. The port type is text. Sent on customer_create, customer_update, order_create, and order_update. WooCommerce documents billing as an object. This node accepts the value as text.
Allowed values: text that carries first_name, last_name, company, address_1, address_2, city, state, postcode, country, email, and phone. Country is an ISO code on the shop.

shipping
Shipping address. Optional. The port type is text. Sent on the same create and update calls as billing.
Allowed values: text that carries first_name, last_name, company, address_1, address_2, city, state, postcode, and country.

page
Which page to read. Optional. Sent on customer_list, order_list, and product_list. WooCommerce defaults this to 1.
Allowed values: a number.

per_page
How many rows on a page. Optional. Sent on customer_list, order_list, and product_list. WooCommerce defaults this to 10.
Allowed values: a number.

search
A text filter. Optional. Sent on customer_list and product_list.
Allowed values: text. Leave it empty to skip the filter.

force
Whether delete is permanent. Optional. Sent on customer_delete, order_delete, and product_delete. The port type is text.
Allowed values: true or false. WooCommerce uses true to delete permanently. The default is false, which trashes the record instead.

status
Order or product status. Optional. Sent on order_create, order_update, order_list, product_create, and product_update.
Allowed values: for an order, pending, processing, on-hold, completed, cancelled, refunded, failed, or trash. WooCommerce defaults a new order to pending. For a product, draft, pending, private, or publish. WooCommerce defaults a new product to publish.

password
The customer password. Optional. Sent on customer_create and customer_update. Write-only. Never log it.
Allowed values: text. Use a generated secret.

currency
Order currency. Optional. Sent on order_create and order_update.
Allowed values: an ISO 4217 code, such as USD.

customer_id
The WordPress user on the order. Optional. Sent on order_create and order_update. The stored default is 0.
Allowed values: a number, the user id.

payment_method
The payment method id. Optional. Sent on order_create and order_update.
Allowed values: a method id the shop has enabled, such as bacs.

payment_method_title
The payment method title shown on the order. Optional. Sent on order_create and order_update.
Allowed values: text, such as Direct Bank Transfer.

set_paid
Whether to mark the order paid. Optional. Sent on order_create and order_update. Default false. WooCommerce documents the same default. True sets the status to processing and reduces stock. It is write-only on the shop.
Allowed values: true or false.

line_items
The products on the order. Optional. Sent on order_create and order_update.
Allowed values: a list. Each item has product_id and quantity, and can have variation_id.

shipping_lines
Shipping charges on the order. Optional. Sent on order_create and order_update.
Allowed values: a list. Each item has method_id, method_title, and total.

fee_lines
Fees on the order. Optional. Sent on order_create and order_update.
Allowed values: a list. Each item has a name and a total.

coupon_lines
Coupons on the order. Optional. Sent on order_create and order_update.
Allowed values: a list. Each item has a code.

customer_note
A note from the customer. Optional. Sent on order_create and order_update.
Allowed values: text.

name
Product name. Optional. Sent on product_create and product_update.
Allowed values: text.

type
Product type. Optional. Sent on product_create and product_update. WooCommerce defaults this to simple.
Allowed values: simple, grouped, external, or variable.

regular_price
The regular price. Optional. Sent on product_create and product_update.
Allowed values: a decimal written as text, such as 29.99.

sale_price
The sale price. Optional. Sent on product_create and product_update.
Allowed values: a decimal written as text, or empty.

description
The long product description. Optional. Sent on product_create and product_update. HTML is allowed by the shop.
Allowed values: text.

short_description
The short product description. Optional. Sent on product_create and product_update.
Allowed values: text.

sku
The product SKU. Optional. Sent on product_create and product_update.
Allowed values: text, unique on the shop.

manage_stock
Whether this product tracks a stock count. Optional. Sent on product_create and product_update. Default false. WooCommerce documents the same default.
Allowed values: true or false.

stock_quantity
The stock count. Optional. Sent on product_create and product_update. Used when manage_stock is true. The stored default is 0.
Allowed values: a number.

stock_status
Whether the product can be bought. Optional. Sent on product_create and product_update. WooCommerce defaults this to instock.
Allowed values: instock, outofstock, or onbackorder.

categories
Product categories. Optional. Sent on product_create and product_update.
Allowed values: a list of objects with an id.

images
Product images. Optional. Sent on product_create and product_update.
Allowed values: a list of objects with a src address.

Output port: output
You receive this object when the call succeeds. A webhook event uses the same object. Secrets are never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when the shop returns a status from 200 to 299.

http_status
The status code from the shop.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body, or the webhook event. Orders and customers contain personal data. Do not write those values to a log.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default customer_create.
Allowed values: customer_create, customer_get, customer_list, customer_update, customer_delete, order_create, order_get, order_list, order_update, order_delete, product_create, product_get, product_list, product_update, product_delete, trigger.

Consumer Secret
Required. The REST consumer secret. Sent as the HTTP Basic password. Never log it.
Allowed values: the consumer secret from WooCommerce, under Settings, then Advanced, then REST API.

Consumer Key
Required. The REST consumer key. Sent as the HTTP Basic username. Never log it.
Allowed values: the consumer key from the same REST API key.

Store Host
Required. The shop hostname only.
Allowed values: a hostname such as shop.example.com. The shop must serve HTTPS.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses that same default of 25 seconds.
Allowed values: a number of seconds.

Webhook Key
Optional. Required when operation is trigger. Routes the inbound webhook to this node.
Allowed values: a webhook key from the engine.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the keys are removed from the message.

INVALID_INPUT means a required field is missing or a status or product type is not one of the values above. Customer create needs email. Get, update, and delete need id.

AUTH_FAILED means the consumer key or secret was rejected, or the host is not HTTPS. WooCommerce also rejects the key when the WordPress user behind it cannot perform that action.

RATE_LIMITED means the shop asked you to slow down.

A name that starts with HTTP_ and a status number means the shop returned an error status. Read http_status. A 404 often means the id does not exist. A delete without force true can look like a trash rather than a removal.

REQUEST_FAILED means the call did not finish, such as a timeout or a certificate problem on the shop.
