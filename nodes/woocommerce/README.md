WOOCOMMERCE

What this node is for

Merchant WooCommerce Admin REST /wp-json/wc/v3 over HTTPS Basic
(consumer_key:consumer_secret). store_host is hostname only. HTTPS required. Never log
keys or order PII.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://. The call uses HTTP basic authentication. The username is Consumer
Key. The password is Consumer Secret. On success the output has status ok, the HTTP
status, and data with the parsed body. Leave optional fields blank when you are not
using them. Keep credentials in the settings. A listen or trigger operation does not
call the vendor. The input port is not used. Set the webhook key. The event starts a
message event.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

customer_create

POST https://{store_host}/wp-json/wc/v3/customers. Requires email. Path fields:
store_host. Body fields: email, first_name, last_name, username, password, billing, and
shipping.

customer_get

GET https://{store_host}/wp-json/wc/v3/customers/{id}. Requires id. Path fields:
store_host and id.

customer_list

GET https://{store_host}/wp-json/wc/v3/customers. No input field is marked required.
Path fields: store_host. Query fields: page, per_page, and search.

customer_update

PUT https://{store_host}/wp-json/wc/v3/customers/{id}. Requires id. Path fields:
store_host and id. Body fields: email, first_name, last_name, username, password,
billing, and shipping.

customer_delete

DELETE https://{store_host}/wp-json/wc/v3/customers/{id}. Requires id. Path fields:
store_host and id. Query fields: force.

order_create

POST https://{store_host}/wp-json/wc/v3/orders. No input field is marked required. Path
fields: store_host. Body fields: status, currency, customer_id, payment_method,
payment_method_title, set_paid, billing, shipping, line_items, shipping_lines,
fee_lines, coupon_lines, and customer_note.

order_get

GET https://{store_host}/wp-json/wc/v3/orders/{id}. Requires id. Path fields: store_host
and id.

order_list

GET https://{store_host}/wp-json/wc/v3/orders. No input field is marked required. Path
fields: store_host. Query fields: page, per_page, and status.

order_update

PUT https://{store_host}/wp-json/wc/v3/orders/{id}. Requires id. Path fields: store_host
and id. Body fields: status, currency, customer_id, payment_method,
payment_method_title, set_paid, billing, shipping, line_items, shipping_lines,
fee_lines, coupon_lines, and customer_note.

order_delete

DELETE https://{store_host}/wp-json/wc/v3/orders/{id}. Requires id. Path fields:
store_host and id. Query fields: force.

product_create

POST https://{store_host}/wp-json/wc/v3/products. No input field is marked required.
Path fields: store_host. Body fields: name, type, regular_price, sale_price,
description, short_description, sku, manage_stock, stock_quantity, stock_status,
categories, images, and status.

product_get

GET https://{store_host}/wp-json/wc/v3/products/{id}. Requires id. Path fields:
store_host and id.

product_list

GET https://{store_host}/wp-json/wc/v3/products. No input field is marked required. Path
fields: store_host. Query fields: page, per_page, and search.

product_update

PUT https://{store_host}/wp-json/wc/v3/products/{id}. Requires id. Path fields:
store_host and id. Body fields: name, type, regular_price, sale_price, description,
short_description, sku, manage_stock, stock_quantity, stock_status, categories, images,
and status.

product_delete

DELETE https://{store_host}/wp-json/wc/v3/products/{id}. Requires id. Path fields:
store_host and id. Query fields: force.

trigger

This choice does not call the vendor. It receives an inbound webhook and the workflow
starts from a message event. The input port is not used on that path. Set the webhook
key so the engine can route the call.

Input port: input

This port is required. Send one object. Do not put secrets on this port. One official
API operation. Secrets stay in settings.

operation

Official API verb. Accepted values: customer_create or customer_get or customer_list or
customer_update or customer_delete or order_create or order_get or order_list or
order_update or order_delete or product_create or product_get or product_list or
product_update or product_delete or trigger. Blank uses settings.operation. Optional.
Allowed values: customer_create, customer_get, customer_list, customer_update, customer_delete, order_create, order_get, order_list, order_update, order_delete, product_create, product_get, product_list, product_update, product_delete, and trigger.

id

Resource id for get/update/delete path {id} when that operation needs it. Optional here.
Required for customer_get, customer_update, customer_delete, order_get, order_update,
order_delete, product_get, and product_update.
Allowed values: text.

email

Customer email. Required on customer_create; used on customer_update. PII, do not log.
Example: john.doe@example.com. Optional here. Required for customer_create.
Allowed values: text.

first_name

Customer first name. customer_create/update. Example: John. Optional.
Allowed values: text.

last_name

Customer last name. customer_create/update. Example: Doe. Optional.
Allowed values: text.

username

WP username. customer_create (cannot change later). Example: john.doe. Optional.
Allowed values: text.

billing

Billing address object
{first_name,last_name,company,address_1,address_2,city,state,postcode,country,email,phone}.
customer_create/update and order_create/update. Optional.
Allowed values: text.

shipping

Shipping address object
{first_name,last_name,company,address_1,address_2,city,state,postcode,country}.
customer_create/update and order_create/update. Optional.
Allowed values: text.

page

Page. Customer_list can send it as a query parameter. order_list can send it as a query
parameter. product_list can send it as a query parameter. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

per_page

Per page. Customer_list can send it as a query parameter. order_list can send it as a
query parameter. product_list can send it as a query parameter. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

search

Search. Customer_list can send it as a query parameter. product_list can send it as a
query parameter. Optional.
Allowed values: text.

force

Force. Customer_delete can send it as a query parameter. order_delete can send it as a
query parameter. product_delete can send it as a query parameter. Optional.
Allowed values: text.

status

Order or product status. Orders: pending or processing or on-hold or completed or
cancelled or refunded or failed or trash. Products: draft or pending or private or
publish. Used on order_create/update, product_create/update, and order_list query.
Optional.
Allowed values: text.

password

Customer password for customer_create/update. Write-only. Never log. Example: a
generated secret. Optional.
Allowed values: text.

currency

ISO 4217 currency for order_create/update. Example: USD. Optional.
Allowed values: text.

customer_id

Existing WP user id for order_create/update. Example: 2. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

payment_method

Payment method id for order_create/update. Example: bacs. Optional.
Allowed values: text.

payment_method_title

Payment method title for order_create/update. Example: Direct Bank Transfer. Optional.
Allowed values: text.

set_paid

order_create/update. true marks the order paid (status processing, stock reduced).
Default false. Optional.
Allowed values: true or false.

line_items

Order line items [{product_id, quantity, variation_id?}]. order_create/update. Example:
[{"product_id":93,"quantity":2}].
https://developer.woocommerce.com/docs/apis/rest-api/v3/orders Optional.
Allowed values: a list.

shipping_lines

Order shipping lines [{method_id, method_title, total}]. order_create/update. Example:
[{"method_id":"flat_rate","method_title":"Flat Rate","total":"10.00"}]. Optional.
Allowed values: a list.

fee_lines

Order fee lines. order_create/update. Example: [{"name":"Fee","total":"5.00"}].
Optional.
Allowed values: a list.

coupon_lines

Order coupon lines [{code}]. order_create/update. Example: [{"code":"SAVE10"}].
Optional.
Allowed values: a list.

customer_note

Note from the customer. order_create/update. Optional.
Allowed values: text.

name

Product name. product_create/update. Example: Premium Hoodie. Optional.
Allowed values: text.

type

Product type. Accepted values: simple or grouped or external or variable.
product_create/update. Default simple. Optional.
Allowed values: simple, grouped, external, and variable.

regular_price

Product regular price as a decimal string. product_create/update. Example: 29.99.
Optional.
Allowed values: text.

sale_price

Product sale price as a decimal string. product_create/update. Optional.
Allowed values: text.

description

Product long description (HTML allowed). product_create/update. Optional.
Allowed values: text.

short_description

Product short description. product_create/update. Optional.
Allowed values: text.

sku

Product SKU. product_create/update. Example: HOODIE-1. Optional.
Allowed values: text.

manage_stock

product_create/update. true to track stock_quantity. Optional.
Allowed values: true or false.

stock_quantity

Stock count when manage_stock is true. product_create/update. Example: 12. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

stock_status

Accepted values: instock or outofstock or onbackorder. product_create/update. Optional.
Allowed values: instock, outofstock, and onbackorder.

categories

Product categories [{id}]. product_create/update. Example: [{"id":9}]. Optional.
Allowed values: a list.

images

Product images [{src}]. product_create/update. Example:
[{"src":"https://example.com/a.jpg"}]. Optional.
Allowed values: a list.

Output port: output

The node returns one object on this port. status=ok + data on 2xx. Inbound webhook
events (:listen) emit normalized event data on output. Secrets never present. Errors
raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED,
RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets are redacted.

status

Exact ok on HTTP 2xx. Optional.
Allowed values: text.

http_status

Provider HTTP status. Never includes secrets. Optional.
Allowed values: a number.

data

Parsed JSON body. May contain order PII, do not log values. Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Accepted values: customer_create or customer_get or customer_list or customer_update or
customer_delete or order_create or order_get or order_list or order_update or
order_delete or product_create or product_get or product_list or product_update or
product_delete or trigger. Required.
Allowed values: customer_create, customer_get, customer_list, customer_update, customer_delete, order_create, order_get, order_list, order_update, order_delete, product_create, product_get, product_list, product_update, product_delete, and trigger.
Default: customer_create.

Consumer Secret

StudioQuack secret. Auth type basic. Never log. Customer owns the merchant account.
Store this as a credential. Do not send it on the input. Required.
Allowed values: a secret.

Consumer Key

Auth username / companion key (consumer_key). Store this as a credential. Do not send it
on the input. Required.
Allowed values: a secret.

Store Host

Store hostname only (shop.example.com), no scheme. Required.
Allowed values: text.

Timeout Seconds

Per-request HTTP timeout seconds (connect + read). Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

Webhook Key

Webhook key. The engine uses this key to route an inbound webhook to this node.
Optional.
Allowed values: a webhook key.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. status=ok + data on 2xx.
Inbound webhook events (:listen) emit normalized event data on output. Secrets never
present. Errors raise a workflow error for the error boundary event (INVALID_INPUT,
AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets are redacted.
