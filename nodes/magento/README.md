MAGENTO

What this node is for

Use Magento for 2 / Adobe Commerce REST V1. Magento Open Source / Adobe Commerce REST /rest/V1.

How it works

Customer create/update take email, firstname, lastname (nested under customer) plus optional
password. Product create/update take sku, name, price, status, type_id. The node sends
access_token on the Authorization header, using the prefix Bearer. You set the service address
on the node. The catalog leaves the host blank or fills it from settings. Choose the operation
in settings, or send operation on the input to override it for one run. Fill the fields that
operation needs. Secrets stay in settings. Do not put them on the input.

Operations

customer_create
The call is POST {store_host}/rest/V1/customers. Required on this operation: email, firstname,
lastname. Body fields: email, firstname, lastname, password, store_id, website_id, addresses.

customer_get
The call is GET {store_host}/rest/V1/customers/{id}. Required on this operation: id.

customer_list
The call is GET {store_host}/rest/V1/customers/search. This operation does not mark an extra
required field beyond the credential and the operation name. Query fields:
searchCriteria[pageSize].

customer_update
The call is PUT {store_host}/rest/V1/customers/{id}. Required on this operation: id. Body
fields: customer, email, firstname, lastname, password, store_id, website_id, addresses.

customer_delete
The call is DELETE {store_host}/rest/V1/customers/{id}. Required on this operation: id.

invoice_create
The call is POST {store_host}/rest/V1/order/{orderId}/invoice. Required on this operation:
orderId.

order_cancel
The call is POST {store_host}/rest/V1/orders/{id}/cancel. Required on this operation: id.

order_get
The call is GET {store_host}/rest/V1/orders/{id}. Required on this operation: id.

order_list
The call is GET {store_host}/rest/V1/orders. This operation does not mark an extra required
field beyond the credential and the operation name. Query fields: searchCriteria[pageSize].

order_ship
The call is POST {store_host}/rest/V1/order/{orderId}/ship. Required on this operation: orderId.

product_create
The call is POST {store_host}/rest/V1/products. Required on this operation: sku, name. Body
fields: sku, name, price, status, type_id, attribute_set_id, weight.

product_get
The call is GET {store_host}/rest/V1/products/{sku}. Required on this operation: sku.

product_list
The call is GET {store_host}/rest/V1/products. This operation does not mark an extra required
field beyond the credential and the operation name. Query fields: searchCriteria[pageSize].

product_update
The call is PUT {store_host}/rest/V1/products/{sku}. Required on this operation: sku. Body
fields: product, sku, name, price, status, type_id, attribute_set_id, weight.

product_delete
The call is DELETE {store_host}/rest/V1/products/{sku}. Required on this operation: sku.

Input port: input

This port is required. Send one object. One official API operation. Secrets stay in settings.

operation
Official API verb. Accepted values: customer_create or customer_get or customer_list or
customer_update or customer_delete or invoice_create or order_cancel or order_get or order_list
or order_ship or product_create or product_get or product_list or product_update or
product_delete. Blank uses settings.operation. trigger is ingress (BPMN message event), not an
HTTP call.
Optional. Text. The stored default is customer_create.
Allowed values: customer_create or customer_get or customer_list or customer_update or
customer_delete or invoice_create or order_cancel or order_get or order_list or order_ship or
product_create or product_get or product_list or product_update or product_delete.

id
Customer or order id for get/update/delete/cancel. Example: 3.
Optional. Text.
Allowed values: text, as described above.

searchCriteria[pageSize]
Magento searchCriteria[pageSize] query for customer_list, order_list, product_list. Example: 20.
Optional. Text.
Allowed values: text, as described above.

orderId
Order id for invoice_create and order_ship. Example: 12.
Optional. Text.
Allowed values: text, as described above.

sku
Product SKU. Path for product_get/update/delete; also product.sku on create/update. Example:
24-MB01.
Optional. Text.
Allowed values: text, as described above.

email
Customer email. Wired to customer.email on customer_create / customer_update. Example:
jane@example.com.
Optional. Text.
Allowed values: text, as described above.

firstname
Customer first name. Wired to customer.firstname. Example: Jane.
Optional. Text.
Allowed values: text, as described above.

lastname
Customer last name. Wired to customer.lastname. Example: Doe.
Optional. Text.
Allowed values: text, as described above.

password
New customer password (customer_create only). Official top-level password. Never log.
Optional. Text.
Allowed values: text, as described above.

store_id
Store view id. Wired to customer.store_id. Example: 1.
Optional. A number.
Allowed values: a number, as described above.

website_id
Website id. Wired to customer.website_id. Example: 1.
Optional. A number.
Allowed values: a number, as described above.

addresses
Customer addresses array. Wired to customer.addresses. Official Magento address objects.
Optional. A list.
Allowed values: a list, as described above.

customer
Customer envelope escape hatch for customer_create/update. Purpose fields
email/firstname/lastname/store_id/website_id/addresses merge as customer. password stays at the
JSON root.
Optional. An object.
Allowed values: an object, as described above.

name
Product name. Wired to product.name on product_create / product_update. Example: Watch.
Optional. Text.
Allowed values: text, as described above.

price
Product price. Wired to product.price. Example: 19.99.
Optional. A number.
Allowed values: a number, as described above.

status
Product status. Wired to product.status. Accepted values: 1 enabled or 2 disabled.
Optional. A number.
Allowed values: 1 enabled or 2 disabled.

type_id
Product type. Wired to product.type_id. Typical: simple or configurable or virtual or
downloadable. Example: simple.
Optional. Text.
Allowed values: text, as described above.

attribute_set_id
Attribute set id. Wired to product.attribute_set_id. Example: 4.
Optional. A number.
Allowed values: a number, as described above.

weight
Product weight. Wired to product.weight.
Optional. A number.
Allowed values: a number, as described above.

product
Product envelope escape hatch for product_create/update. Purpose fields
sku/name/price/status/type_id/attribute_set_id/weight merge as product.
Optional. An object.
Allowed values: an object, as described above.

Output port: output

You receive one object on this port. status=ok + data on 2xx. Secrets never present. A failed
call raises an error the workflow can catch on an error boundary.

status
Exact ok on HTTP 2xx.
Optional. Text.
Allowed values: text, as described above.

http_status
Provider HTTP status. Never includes secrets.
Optional. A number.
Allowed values: a number, as described above.

data
Parsed JSON body. May contain order PII, do not log values.
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. HTTP verb for this node. Accepted values: customer_create or
customer_get or customer_list or customer_update or customer_delete or invoice_create or
order_cancel or order_get or order_list or order_ship or product_create or product_get or
product_list or product_update or product_delete. trigger does not open a socket.
Required. A choice. The stored default is customer_create.
Allowed values: customer_create, customer_get, customer_list, customer_update, customer_delete,
invoice_create, order_cancel, order_get, order_list, order_ship, product_create, product_get,
product_list, product_update, product_delete.

Access Token
The stored name is access_token. a secret stored on the node. Auth type bearer. Never log.
Customer owns the merchant account.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Store Host
The stored name is store_host. Store hostname only (magento.example.com), no scheme.
Required. Text.
Allowed values: text, as described above.

Timeout Seconds
The stored name is timeout_seconds. Per-request HTTP timeout seconds (connect + read). <=0 uses
the catalog timeout.
Optional. A number. The stored default is 25.
Allowed values: a number, as described above.

When the call fails

On success, status is ok. data is the payload when the operation returns one. http_status is
present when the call used HTTP, and it is absent for work that stays inside the workflow. A
failed call raises an error the workflow can catch on an error boundary. Look for INVALID_INPUT
when a required field is missing or a value is not allowed, AUTH_FAILED when the credential was
rejected, RATE_LIMITED when the service is throttling, HTTP_ followed by the status when the
service returned an error status, REQUEST_FAILED when the call could not be completed. The error
does not include secrets. Check the operation, the required fields for that operation, the
credential, and the identifiers the call needs, such as an id or a host. If the service returns
a message inside data, read that message before you retry. If the status is unauthorized or
forbidden, replace the credential in settings. Do not paste it into the input.
