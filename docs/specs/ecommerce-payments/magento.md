MAGENTO

What this node is for

This node is for Magento. Magento 2 / Adobe Commerce REST V1.
Magento Open Source / Adobe Commerce REST /rest/V1.
Customer create/update take email, firstname, lastname (nested under customer) plus optional password.
Product create/update take sku, name, price, status, type_id.
Docs: https://developer.adobe.com/commerce/webapi/rest/.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting access_token is sent on the Authorization header as Bearer, then the token.
The host comes from the settings. The spec does not fix a full host.

Operations

customer_create
POST https:{store_host}/rest/V1/customers
Required fields: email, firstname, lastname.
Body fields: email, firstname, lastname, password, store_id, website_id, addresses.
email is sent as customer.email.
firstname is sent as customer.firstname.
lastname is sent as customer.lastname.
store_id is sent as customer.store_id.
website_id is sent as customer.website_id.
addresses is sent as customer.addresses.

customer_get
GET https:{store_host}/rest/V1/customers/{id}
Required fields: id.

customer_list
GET https:{store_host}/rest/V1/customers/search
Required fields: none.
Query fields: searchCriteria[pageSize].

customer_update
PUT https:{store_host}/rest/V1/customers/{id}
Required fields: id.
Body fields: customer, email, firstname, lastname, password, store_id, website_id, addresses.
email is sent as customer.email.
firstname is sent as customer.firstname.
lastname is sent as customer.lastname.
store_id is sent as customer.store_id.
website_id is sent as customer.website_id.
addresses is sent as customer.addresses.

customer_delete
DELETE https:{store_host}/rest/V1/customers/{id}
Required fields: id.

invoice_create
POST https:{store_host}/rest/V1/order/{orderId}/invoice
Required fields: orderId.

order_cancel
POST https:{store_host}/rest/V1/orders/{id}/cancel
Required fields: id.

order_get
GET https:{store_host}/rest/V1/orders/{id}
Required fields: id.

order_list
GET https:{store_host}/rest/V1/orders
Required fields: none.
Query fields: searchCriteria[pageSize].

order_ship
POST https:{store_host}/rest/V1/order/{orderId}/ship
Required fields: orderId.

product_create
POST https:{store_host}/rest/V1/products
Required fields: sku, name.
Body fields: sku, name, price, status, type_id, attribute_set_id, weight.
sku is sent as product.sku.
name is sent as product.name.
price is sent as product.price.
status is sent as product.status.
type_id is sent as product.type_id.
attribute_set_id is sent as product.attribute_set_id.
weight is sent as product.weight.

product_get
GET https:{store_host}/rest/V1/products/{sku}
Required fields: sku.

product_list
GET https:{store_host}/rest/V1/products
Required fields: none.
Query fields: searchCriteria[pageSize].

product_update
PUT https:{store_host}/rest/V1/products/{sku}
Required fields: sku.
Body fields: product, sku, name, price, status, type_id, attribute_set_id, weight.
sku is sent as product.sku.
name is sent as product.name.
price is sent as product.price.
status is sent as product.status.
type_id is sent as product.type_id.
attribute_set_id is sent as product.attribute_set_id.
weight is sent as product.weight.

product_delete
DELETE https:{store_host}/rest/V1/products/{sku}
Required fields: sku.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
One official API operation.

operation
Optional. Text. Official API verb.
Allowed values:
customer_create
customer_get
customer_list
customer_update
customer_delete
invoice_create
order_cancel
order_get
order_list
order_ship
product_create
product_get
product_list
product_update
product_delete

id
Optional. Text. Customer or order id for get/update/delete/cancel. Example: 3.
Allowed values: text. Leave it empty to omit it.
Required when the operation is customer_get, customer_update, customer_delete, order_cancel, or order_get.

searchCriteria[pageSize]
Optional. Text. Magento searchCriteria[pageSize] query for customer_list, order_list, product_list. Example: 20.
Allowed values: text. Leave it empty to omit it.
Also sent on customer_list as query, order_list as query, product_list as query.

orderId
Optional. Text. Order id for invoice_create and order_ship. Example: 12.
Allowed values: text. Leave it empty to omit it.
Required when the operation is invoice_create or order_ship.

sku
Optional. Text. Product SKU. Path for product_get/update/delete; also product.sku on create/update. Example: 24-MB01.
Allowed values: text. Leave it empty to omit it.
Required when the operation is product_create, product_get, product_update, or product_delete.

email
Optional. Text. Customer email. Wired to customer.email on customer_create / customer_update. Example: jane@example.com.
Allowed values: text. Leave it empty to omit it.
Required when the operation is customer_create.
Also sent on customer_update as body.

firstname
Optional. Text. Customer first name. Wired to customer.firstname. Example: Jane.
Allowed values: text. Leave it empty to omit it.
Required when the operation is customer_create.
Also sent on customer_update as body.

lastname
Optional. Text. Customer last name. Wired to customer.lastname. Example: Doe.
Allowed values: text. Leave it empty to omit it.
Required when the operation is customer_create.
Also sent on customer_update as body.

password
Optional. Text. New customer password (customer_create only). Official top-level password. Never log.
Allowed values: text. Leave it empty to omit it.
Also sent on customer_create as body, customer_update as body.

store_id
Optional. A number. Store view id. Wired to customer.store_id. Example: 1.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on customer_create as body, customer_update as body.

website_id
Optional. A number. Website id. Wired to customer.website_id. Example: 1.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on customer_create as body, customer_update as body.

addresses
Optional. A list. Customer addresses array. Wired to customer.addresses. Official Magento address objects.
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Also sent on customer_create as body, customer_update as body.

customer
Optional. An object. Customer envelope escape hatch for customer_create/update. Purpose fields email/firstname/lastname/store_id/website_id/addresses merge as fields under customer via bodyMap. password stays at the JSON root.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on customer_update as body.

name
Optional. Text. Product name. Wired to product.name on product_create / product_update. Example: Watch.
Allowed values: text. Leave it empty to omit it.
Required when the operation is product_create.
Also sent on product_update as body.

price
Optional. A number. Product price. Wired to product.price. Example: 19.99.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on product_create as body, product_update as body.

status
Optional. A number. Product status. Wired to product.status.
Allowed values: 1 enabled or 2 disabled.
Stored default: 0.
Also sent on product_create as body, product_update as body.

type_id
Optional. Text. Product type. Wired to product.type_id. Typical: simple or configurable or virtual or downloadable.
Allowed values: text. Leave it empty to omit it.
Also sent on product_create as body, product_update as body.

attribute_set_id
Optional. A number. Attribute set id. Wired to product.attribute_set_id. Example: 4.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on product_create as body, product_update as body.

weight
Optional. A number. Product weight. Wired to product.weight.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on product_create as body, product_update as body.

product
Optional. An object. Product envelope escape hatch for product_create/update. Purpose fields sku/name/price/status/type_id/attribute_set_id/weight merge as fields under product via bodyMap.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on product_update as body.

Output port: output

This port is required. You receive one object when the call succeeds.
status=ok + data on 2xx.
Secrets never present.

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
Required. A choice. trigger does not open a socket.
Allowed values:
customer_create
customer_get
customer_list
customer_update
customer_delete
invoice_create
order_cancel
order_get
order_list
order_ship
product_create
product_get
product_list
product_update
product_delete
Default: customer_create.

Access Token
Required. Secret text. StudioQuack secret. Auth type bearer. Never log. Customer owns the merchant account.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Store Host
Required. Text. Store hostname only (magento.example.com), no scheme.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Timeout Seconds
Optional. A number. Per-request HTTP timeout seconds (connect + read).
Allowed values: a number.
Default: 25.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
