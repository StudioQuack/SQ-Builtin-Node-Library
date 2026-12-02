BIGCOMMERCE

What this node is for

BigCommerce REST: Catalog v3, Orders v2, Customers v3. Header X-Auth-Token.

How it works

Use it for BigCommerce Management API. Catalog v3, Orders v2, Webhooks v3. Calls go to https://api.bigcommerce.com/stores. The node sends the header X-Auth-Token set to the access_token setting, with no scheme added in front. Store it as a secret. It is never logged. Pick an operation, then send the fields that operation needs. trigger does not call the service. It waits for a workflow message on a message start, catch, or boundary event. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

product_list
GET /{store_hash}/v3/catalog/products. Query fields: limit, page, sku, name, and is_visible.

product_get
GET /{store_hash}/v3/catalog/products/{product_id}. Requires product_id.

product_create
POST /{store_hash}/v3/catalog/products. Requires name, type, weight, and price. Also sends sku, description, categories, brand_id, brand_name, inventory_level, and 4 more.

order_list
GET /{store_hash}/v2/orders. Query fields: limit, page, and status_id.

order_get
GET /{store_hash}/v2/orders/{id}. Requires id.

order_update
PUT /{store_hash}/v2/orders/{id}. Requires id. Also sends status_id, staff_notes, customer_message, customer_id, payment_method, billing_address, shipping_addresses, and is_deleted.

customer_get
GET /{store_hash}/v3/customers. Query fields: id:in, email:in, limit, page, and include.

trigger
This does not call the service. It waits for a workflow message. Use a message start event, a message catch event, or a message boundary event.

Input port: input

This port is required. Send one object. One official API operation. Secrets stay in configurationParameters.

operation
Official API verb. EXACT: product_list, product_get, product_create, order_list, order_get, order_update, customer_get, trigger. Example: product_create.
Optional.
Allowed values: text.

id
Order id for order_get / order_update path {id}. Example: 100.
Optional on the form. Required for order_get and order_update.
Allowed values: text.

limit
Page size for product_list, order_list, customer_get. Example: 50.
Optional.
Also sent on product_list, order_list, and customer_get.
Allowed values: a number.

page
Page number for product_list, order_list, customer_get. Example: 1.
Optional.
Also sent on product_list, order_list, and customer_get.
Allowed values: a number.

product_id
product_get path {product_id}. Example: 77.
Optional on the form. Required for product_get.
Allowed values: a number.

status_id
order_list query filter and order_update body status id. Example: 11 (Awaiting Fulfillment).
Optional.
Also sent on order_list and order_update.
Allowed values: a number.

id:in
customer_get query id:in (comma-separated customer ids).
Optional.
Also sent on customer_get.
Allowed values: text.

name
product_create required unique product name. product_list query filter. Example: Studio mug.
Optional on the form. Required for product_create.
Also sent on product_list and product_create.
Allowed values: text.

type
product_create required type. EXACT: physical, digital. Example: physical.
Optional on the form. Required for product_create.
Allowed values: text.

weight
product_create required weight in the store's unit. Example: 4.
Optional on the form. Required for product_create.
Allowed values: a number.

price
product_create required price (tax included or excluded per store settings). Example: 10.
Optional on the form. Required for product_create.
Allowed values: a number.

sku
product_create SKU (unique). product_list query filter. Example: MUG-001.
Optional.
Also sent on product_list and product_create.
Allowed values: text.

description
product_create HTML description.
Optional.
Also sent on product_create.
Allowed values: text.

categories
product_create category id array. Required when Catalog V2 product experience is enabled. Example: [23,21].
Optional.
Also sent on product_create.
Allowed values: a list.

brand_id
product_create existing brand id. Alternative to brand_name.
Optional.
Also sent on product_create.
Allowed values: a number.

brand_name
product_create brand name (created if missing). Alternative to brand_id.
Optional.
Also sent on product_create.
Allowed values: text.

inventory_level
product_create current inventory (when inventory_tracking is on). Example: 50.
Optional.
Also sent on product_create.
Allowed values: a number.

sale_price
product_create sale price override.
Optional.
Also sent on product_create.
Allowed values: a number.

cost_price
product_create cost price (not displayed).
Optional.
Also sent on product_create.
Allowed values: a number.

retail_price
product_create retail/MSRP shown on the product page.
Optional.
Also sent on product_create.
Allowed values: a number.

is_visible
product_create visibility. product_list query filter. Example: true.
Optional.
Also sent on product_list and product_create.
Allowed values: true or false.

staff_notes
order_update staff-only notes.
Optional.
Also sent on order_update.
Allowed values: text.

customer_message
order_update customer-facing message / order comment.
Optional.
Also sent on order_update.
Allowed values: text.

customer_id
order_update customer id. Example: 1.
Optional.
Also sent on order_update.
Allowed values: a number.

payment_method
order_update payment method label. Example: Manual.
Optional.
Also sent on order_update.
Allowed values: text.

billing_address
order_update billing address {first_name,last_name,street_1,city,state,zip,country,country_iso2}.
Optional.
Also sent on order_update.
Allowed values: an object.

shipping_addresses
order_update shipping address objects.
Optional.
Also sent on order_update.
Allowed values: a list.

is_deleted
order_update archive flag. true archives the order.
Optional.
Also sent on order_update.
Allowed values: true or false.

email:in
customer_get query email:in (comma-separated emails). Example: ada@example.com.
Optional.
Also sent on customer_get.
Allowed values: text.

include
customer_get query include. Example: addresses,storecredit.
Optional.
Also sent on customer_get.
Allowed values: text.

Output port: output

You receive this object when the call succeeds. status=ok + data on 2xx. Inbound webhook events (:listen) emit normalized event data on output.

status
Exact ok on HTTP 2xx.
Optional.
Allowed values: text.

http_status
Provider HTTP status. Never includes secrets.
Optional.
Allowed values: a number.

data
Parsed JSON body. May contain order PII. do not log values.
Optional.
Allowed values: an object.

Settings

Operation
HTTP verb for this node. EXACT: product_list, product_get, product_create, order_list, order_get, order_update, customer_get, trigger.
Required.
Default: product_list.
Allowed values: product_list:Product List, product_get:Product Get, product_create:Product Create, order_list:Order List, order_get:Order Get, order_update:Order Update, customer_get:Customer Get, trigger:Trigger (Incoming):listen.

Access Token
StudioQuack secret. Auth type header. Never log.
Required.
Allowed values: a secret value. It is never logged.

Store Hash
Store hash from the control panel.
Required.
Allowed values: text.

Timeout Seconds
Per-request HTTP timeout seconds (connect + read).
Optional.
Default: 25.
Allowed values: a number.

Webhook Key
A setting for this node.
Optional.
Allowed values: text.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later. The message operation does not use HTTP, so an HTTP status does not apply to it.
