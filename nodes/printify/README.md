Printify

What this node is for

Printify API v1. Bearer token. Customer warrants artwork rights.

How it works

The node calls https://api.printify.com. The credential is sent as a bearer token and stays on the node. Do not put it on the input. The default wait is 25 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. shop_list sends GET /v1/shops.json. product_create sends POST /v1/shops/{shop_id}/products.json. Required fields: title, blueprint_id, print_provider_id, variants. Body fields: title, description, blueprint_id, print_provider_id, variants, print_areas, tags. product_publish sends POST /v1/shops/{shop_id}/products/{product_id}/publish.json. Required fields: product_id. Body fields: title, description, images, variants, tags, keyFeatures, shipping_template. order_submit sends POST /v1/shops/{shop_id}/orders.json. Required fields: line_items, shipping_method, address_to. Body fields: external_id, label, line_items, shipping_method, send_shipping_notification, address_to. order_get sends GET /v1/shops/{shop_id}/orders/{order_id}.json. Required fields: order_id.

trigger does not call the service over HTTP. It receives an inbound event. Start the workflow from a message event. The input port is not the HTTP request for that run.

Input port: input

This port is required. One official API operation. Secrets stay in configurationParameters.

operation

Official API verb. EXACT: shop_list, product_create, product_publish, order_submit, order_get, trigger. Blank uses configurationParameters.operation. trigger (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port).
Text. Optional. Default: shop_list.

product_id

URL path parameter product_id for operation: product_publish. Required by: product_publish.
Number. Optional. Required for product_publish.

order_id

URL path parameter order_id for operation: order_get. Required by: order_get.
Text. Optional. Required for order_get.

title

Product title for product_create; also a publish flag (boolean true) on product_publish when publishing the title. Example: Classic Tee.
Text. Optional. Required for product_create.

description

Product HTML description for product_create; publish flag on product_publish. Example: 100% cotton.
Text. Optional. Used by product_create, product_publish.

blueprint_id

Printify catalog blueprint id. Required on product_create. Example: 384.
Number. Optional. Required for product_create. Default: 0.

print_provider_id

Print provider id. Required on product_create. Example: 1.
Number. Optional. Required for product_create. Default: 0.

variants

product_create variant list [{id, price, is_enabled}]. Also a publish flag on product_publish. Example: [{"id":45740,"price":2100,"is_enabled":true}].
List. Optional. Required for product_create.

print_areas

product_create print areas with placeholders/images. Example: [{"variant_ids":[45740],"placeholders":[{"position":"front","images":[]}]}].
List. Optional. Used by product_create.

tags

Product tags on product_create, or publish flag on product_publish. Example: ["summer"].
List. Optional. Used by product_create, product_publish.

images

product_publish: send true to publish images. Example: true.
Text. Optional. Used by product_publish.

keyFeatures

product_publish: send true to publish key features. Example: true.
Text. Optional. Used by product_publish.

shipping_template

product_publish: send true to publish the shipping template. Example: true.
Text. Optional. Used by product_publish.

external_id

Merchant order id for order_submit. Example: ORD-1001.
Text. Optional. Used by order_submit.

label

Optional order label for order_submit.
Text. Optional. Used by order_submit.

line_items

order_submit line items [{product_id, variant_id, quantity}]. Required. Example: [{"product_id":"abc","variant_id":45740,"quantity":1}].
List. Optional. Required for order_submit.

shipping_method

order_submit shipping method id. Required. 1=standard. Example: 1.
Number. Optional. Required for order_submit. Default: 0.

send_shipping_notification

order_submit. Whether Printify emails the customer. Default false.
Boolean. Optional. Used by order_submit. Default: false.

address_to

order_submit shipping address {first_name, last_name, email, phone, country, region, address1, city, zip}. Required. Example: {"first_name":"Ada","last_name":"Lovelace","email":"ada@example.com","country":"US","address1":"1 Market","city":"San Francisco","zip":"94105"}.
Object. Optional. Required for order_submit.

shop_id

Printify shop id. Path fallback when config shop_id is empty. Example: 1234567.
Text. Optional. Required for product_create, product_publish, order_submit, order_get.

Output port: output

This port is required. status=ok + data on 2xx. Inbound webhook events (:listen) emit normalized event data on output. Secrets never present. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted.

status

Exact ok on HTTP 2xx.
Text. Optional.

http_status

Provider HTTP status. Never includes secrets.
Number. Optional. Default: 0.

data

Parsed JSON body. May contain order PII, do not log values.
Object. Optional.

Settings

Operation

HTTP verb for this node. EXACT: shop_list, product_create, product_publish, order_submit, order_get, trigger. Selecting trigger (:listen role) reveals webhook_key (the webhook key), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Stored as operation. Required. Choice. Default: shop_list. Allowed values: shop_list, product_create, product_publish, order_submit, order_get, trigger.

Api Token

StudioQuack secret. Auth type bearer. Never log. Customer owns the merchant account.
Stored as api_token. Required. Secret.

Shop Id

Printify shop id.
Stored as shop_id. Required. Text.

Timeout Seconds

Per-request HTTP timeout seconds (connect + read). <=0 uses api_spec defaultTimeout.
Stored as timeout_seconds. Optional. Number. Default: 25.

Webhook Key

Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Stored as webhook_key. Optional. Webhook key.

When the call fails

status=ok + data on 2xx. Inbound webhook events (:listen) emit normalized event data on output. Secrets never present. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
