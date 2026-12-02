BIGCOMMERCE

What this node is for

This node is for BigCommerce. BigCommerce Management API, Catalog v3, Orders v2, Webhooks v3.
BigCommerce REST: Catalog v3, Orders v2, Customers v3.
Header X-Auth-Token.
Path includes store_hash.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting access_token is sent on the X-Auth-Token header.
The base address is https://api.bigcommerce.com/stores.
Choosing trigger waits for an incoming webhook and does not use the input port.

Operations

product_list
GET https://api.bigcommerce.com/stores/{store_hash}/v3/catalog/products
Required fields: none.
Query fields: limit, page, sku, name, is_visible.

product_get
GET https://api.bigcommerce.com/stores/{store_hash}/v3/catalog/products/{product_id}
Required fields: product_id.

product_create
POST https://api.bigcommerce.com/stores/{store_hash}/v3/catalog/products
Required fields: name, type, weight, price.
Body fields: name, type, weight, price, sku, description, categories, brand_id, brand_name, inventory_level, sale_price, cost_price, retail_price, is_visible.

order_list
GET https://api.bigcommerce.com/stores/{store_hash}/v2/orders
Required fields: none.
Query fields: limit, page, status_id.

order_get
GET https://api.bigcommerce.com/stores/{store_hash}/v2/orders/{id}
Required fields: id.

order_update
PUT https://api.bigcommerce.com/stores/{store_hash}/v2/orders/{id}
Required fields: id.
Body fields: status_id, staff_notes, customer_message, customer_id, payment_method, billing_address, shipping_addresses, is_deleted.

customer_get
GET https://api.bigcommerce.com/stores/{store_hash}/v3/customers
Required fields: none.
Query fields: id:in, email:in, limit, page, include.

trigger
This operation waits for an incoming webhook. It does not call the vendor when the workflow reaches the node.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
One official API operation.

operation
Optional. Text. Official API verb. Example: product_create.
Allowed values:
product_list (Product List)
product_get (Product Get)
product_create (Product Create)
order_list (Order List)
order_get (Order Get)
order_update (Order Update)
customer_get (Customer Get)
trigger (Trigger (Incoming))
Leave this blank to use the Operation setting.

id
Optional. Text. Order id for order_get / order_update path {id}. Example: 100.
Allowed values: text. Leave it empty to omit it.
Required when the operation is order_get or order_update.

limit
Optional. A number. Page size for product_list, order_list, customer_get. Example: 50.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on product_list as query, order_list as query, customer_get as query.

page
Optional. A number. Page number for product_list, order_list, customer_get. Example: 1.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on product_list as query, order_list as query, customer_get as query.

product_id
Optional. A number. product_get path {product_id}. Example: 77.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Required when the operation is product_get.

status_id
Optional. A number. order_list query filter and order_update body status id. Example: 11 (Awaiting Fulfillment).
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on order_list as query, order_update as body.

id:in
Optional. Text. customer_get query id:in (comma-separated customer ids).
Allowed values: text. Leave it empty to omit it.
Also sent on customer_get as query.

name
Optional. Text. product_create required unique product name. product_list query filter. Example: Studio mug.
Allowed values: text. Leave it empty to omit it.
Required when the operation is product_create.
Also sent on product_list as query.

type
Optional. Text. product_create required type. Example: physical.
Allowed values: physical or digital.
Required when the operation is product_create.

weight
Optional. A number. product_create required weight in the store's unit. Example: 4.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Required when the operation is product_create.

price
Optional. A number. product_create required price (tax included or excluded per store settings). Example: 10.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Required when the operation is product_create.

sku
Optional. Text. product_create SKU (unique). product_list query filter. Example: MUG-001.
Allowed values: text. Leave it empty to omit it.
Also sent on product_list as query, product_create as body.

description
Optional. Text. product_create HTML description.
Allowed values: text. Leave it empty to omit it.
Also sent on product_create as body.

categories
Optional. A list. product_create category id array. Required when Catalog V2 product experience is enabled. Example: [23,21].
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Also sent on product_create as body.

brand_id
Optional. A number. product_create existing brand id. Alternative to brand_name.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on product_create as body.

brand_name
Optional. Text. product_create brand name (created if missing). Alternative to brand_id.
Allowed values: text. Leave it empty to omit it.
Also sent on product_create as body.

inventory_level
Optional. A number. product_create current inventory (when inventory_tracking is on). Example: 50.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on product_create as body.

sale_price
Optional. A number. product_create sale price override.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on product_create as body.

cost_price
Optional. A number. product_create cost price (not displayed).
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on product_create as body.

retail_price
Optional. A number. product_create retail/MSRP shown on the product page.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on product_create as body.

is_visible
Optional. Yes or no. product_create visibility. product_list query filter. Example: true.
Allowed values: yes or no.
Also sent on product_list as query, product_create as body.

staff_notes
Optional. Text. order_update staff-only notes.
Allowed values: text. Leave it empty to omit it.
Also sent on order_update as body.

customer_message
Optional. Text. order_update customer-facing message / order comment.
Allowed values: text. Leave it empty to omit it.
Also sent on order_update as body.

customer_id
Optional. A number. order_update customer id. Example: 1.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on order_update as body.

payment_method
Optional. Text. order_update payment method label. Example: Manual.
Allowed values: text. Leave it empty to omit it.
Also sent on order_update as body.

billing_address
Optional. An object. order_update billing address {first_name,last_name,street_1,city,state,zip,country,country_iso2}.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on order_update as body.

shipping_addresses
Optional. A list. order_update shipping address objects.
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Also sent on order_update as body.

is_deleted
Optional. Yes or no. order_update archive flag. true archives the order.
Allowed values: yes or no.
Also sent on order_update as body.

email:in
Optional. Text. customer_get query email:in (comma-separated emails). Example: ada@example.com.
Allowed values: text. Leave it empty to omit it.
Also sent on customer_get as query.

include
Optional. Text. customer_get query include. Example: addresses,storecredit.
Allowed values: text. Leave it empty to omit it.
Also sent on customer_get as query.

Output port: output

This port is required. You receive one object when the call succeeds.
status=ok + data on 2xx.
Inbound webhook events (:listen) emit normalized event data on output.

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
Required. A choice. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values:
product_list (Product List)
product_get (Product Get)
product_create (Product Create)
order_list (Order List)
order_get (Order Get)
order_update (Order Update)
customer_get (Customer Get)
trigger (Trigger (Incoming))
Default: product_list.
Choosing trigger waits for an incoming webhook and does not use the input port.

Access Token
Required. Secret text. StudioQuack secret. Auth type header. Never log. Customer owns the merchant account.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Store Hash
Required. Text. Store hash from the control panel.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Timeout Seconds
Optional. A number. Per-request HTTP timeout seconds (connect + read).
Allowed values: a number.
Default: 25.

Webhook Key
Optional. A webhook key. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values: a webhook key from this environment.
Default: empty.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
