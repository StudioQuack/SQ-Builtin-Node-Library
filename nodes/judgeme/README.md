JUDGE.ME

What this node is for

This node lists or creates product reviews in Judge.me. The token is sent in the X-Api-Token header. Judge.me documents reviews on judge.me and on api.judge.me. This node calls api.judge.me/api/v1, which is the base in the node definition. Private api_token as recommended X-Api-Token header, and still as query api_token (docs allow both).

How it works

The node calls https://api.judge.me/api/v1. The credential in settings is sent in the X-Api-Token header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port.

review_list
Sends GET https://api.judge.me/api/v1/reviews. No input field is required beyond the settings.

review_create
Sends POST https://api.judge.me/api/v1/reviews. You must send email, name, rating, and body.

Input port: input

This port is required. Send one object. One official API operation. Secrets stay in settings.

operation
Official API verb. EXACT: review_list or review_create. Blank uses settings.operation. trigger is ingress (workflow message event), not an HTTP call.
Optional. Text.
Allowed values: review_list or review_create.

page
Page number for review_list. Example: 1.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

per_page
Page size for review_list. Example: 20.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

email
Reviewer email. Official body email for review_create. Example: ada@example.com. Never log.
Optional. Text. Required when you run review_create.
Allowed values: Text this field accepts. Leave it empty to omit it.

name
Reviewer display name for review_create. Example: Ada.
Optional. Text. Required when you run review_create.
Allowed values: Text this field accepts. Leave it empty to omit it.

rating
Star rating 1 to 5 for review_create. Official rating. Example: 5.
Optional. Number. Required when you run review_create.
Allowed values: A number. Leave it empty to omit it.

title
Review title for review_create. Official title.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

body
Review text for review_create. Official body.
Optional. Text. Required when you run review_create.
Allowed values: Text this field accepts. Leave it empty to omit it.

product_id
Judge.me product id for review_create. One of product_id / product_handle / product_external_id is required.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

product_handle
Store product handle for review_create.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

product_external_id
Platform product id (e.g. Shopify product id) for review_create.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

id
Optional reviewer external id for review_create.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

platform
Platform slug for review_create. Typical: shopify or bigcommerce or woocommerce. Example: shopify.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

ip_addr
Reviewer IP for review_create. Official ip_addr.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

shop_domain
Shop domain query (also config). review_list and review_create. Example: example.myshopify.com.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. status=ok + data on 2xx. Secrets never present. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Exact ok on HTTP 2xx.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

http_status
Provider HTTP status. Never includes secrets.
Present when the result includes it. Number.
Allowed values: A number.

data
Parsed JSON body. May contain order PII, do not log values.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Stored as operation. HTTP verb for the connector. EXACT: review_list or review_create. trigger does not open a socket.
Required. Choice. Default is review_list.
Allowed values: review_list or review_create.

Api Token
StudioQuack secret. Sent as X-Api-Token (recommended) and as query api_token (still documented). Never log. Customer owns the merchant account.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Shop Domain
Shop domain sent as query shop_domain on every call. Example: example.myshopify.com.
Required. Text.
Allowed values: Text this field accepts.

Timeout Seconds
Stored as timeout_seconds. Per-request HTTP timeout seconds (connect + read). <=0 uses api_spec defaultTimeout.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

When the call fails

Secrets never present. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
