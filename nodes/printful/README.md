Printful

What this node is for

Printful API v2 Open Beta at api.printful.com/v2. Bearer private token. X-PF-Store-Id from config store_id when set (required for account-level tokens).

How it works

The node calls https://api.printful.com/v2. The credential is sent as a bearer token and stays on the node. Do not put it on the input. The default wait is 25 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. sync_product sends POST /store/products. Required fields: sync_product. Body fields: sync_product, sync_variants. order_create sends POST /orders. Required fields: recipient. Body fields: recipient, order_items, items, external_id, shipping. order_get sends GET /orders/{id}. Required fields: id. file_upload sends POST /files. Required fields: url. Body fields: url, filename, role. shipping_rates sends POST /shipping-rates. Required fields: recipient. Body fields: recipient, order_items, items.

trigger does not call the service over HTTP. It receives an inbound event. Start the workflow from a message event. The input port is not the HTTP request for that run.

Every request also sends X-PF-Store-Id.

Input port: input

This port is required. One official API operation. Secrets stay in configurationParameters.

operation

Official API verb. EXACT: sync_product, order_create, order_get, file_upload, shipping_rates, trigger. Blank uses configurationParameters.operation. v2 Open Beta except sync_product (v1). trigger (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port).
Text. Optional. Default: sync_product.

id

Resource id for get/update/delete path {id} when that operation needs it.
Text. Optional. Required for order_get.

url

Request-body parameter url for operation: file_upload.
Text. Optional. Required for file_upload.

filename

Request-body parameter filename for operation: file_upload.
Text. Optional. Used by file_upload.

sync_product

v1 POST /store/products sync_product object. Required name. Example: {"name":"Tee"}. sync_product only.
Object. Optional. Required for sync_product.

sync_variants

v1 sync_variants array (variant_id, retail_price, files). sync_product. Example: [{"variant_id":4011,"retail_price":"24.00"}].
List. Optional. Used by sync_product.

recipient

v2 order/shipping recipient. Required keys: name, address1, city, country_code, zip. Also state_code, email, phone. order_create and shipping_rates. Example: {"name":"Ada","address1":"1 Market","city":"San Francisco","country_code":"US","zip":"94105"}.
Object. Optional. Required for order_create, shipping_rates.

order_items

v2 order items [{source, catalog_variant_id, quantity, placements}]. order_create and shipping_rates. Example: [{"source":"catalog","catalog_variant_id":4012,"quantity":1}].
List. Optional. Used by order_create, shipping_rates.

items

Alias of order_items kept for existing workflows. Prefer order_items.
List. Optional. Used by order_create, shipping_rates.

external_id

Merchant order id for order_create. Example: ORD-1001.
Text. Optional. Used by order_create.

shipping

Shipping method for order_create. Common: STANDARD, EXPRESS. Example: STANDARD.
Text. Optional. Used by order_create.

role

file_upload file role. Common: printfile, preview, label. Example: printfile.
Text. Optional. Used by file_upload.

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

HTTP verb for this node. EXACT: sync_product, order_create, order_get, file_upload, shipping_rates, trigger. sync_product is v1; others are v2 Open Beta. Selecting trigger (:listen role) reveals webhook_key (the webhook key), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Stored as operation. Required. Choice. Default: sync_product. Allowed values: sync_product, order_create, order_get, file_upload, shipping_rates, trigger.

Api Token

StudioQuack secret. Auth type bearer. Never log. Customer owns the merchant account.
Stored as api_token. Required. Secret.

Store Id

X-PF-Store-Id for account-level tokens. Sent via extraHeaders when set; omitted when blank.
Stored as store_id. Optional. Text.

Timeout Seconds

Per-request HTTP timeout seconds (connect + read). <=0 uses api_spec defaultTimeout.
Stored as timeout_seconds. Optional. Number. Default: 25.

Webhook Key

Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Stored as webhook_key. Optional. Webhook key.

When the call fails

status=ok + data on 2xx. Inbound webhook events (:listen) emit normalized event data on output. Secrets never present. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
