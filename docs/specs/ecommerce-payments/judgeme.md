JUDGE.ME

What this node is for

This node is for Judge.me. Judge.me REST v1, reviews.
Private api_token as recommended X-Api-Token header, and still as query api_token (docs allow both).
shop_domain required.
Never log reviewer email/body.
Docs: https://judge.me/api/docs.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting api_token is sent on the X-Api-Token header.
The base address is https://api.judge.me/api/v1.

Operations

review_list
GET https://api.judge.me/api/v1/reviews
Required fields: none.
Query fields: shop_domain, api_token, page, per_page.

review_create
POST https://api.judge.me/api/v1/reviews
Required fields: email, name, rating, body.
Query fields: shop_domain, api_token.
Body fields: email, name, rating, title, body, product_id, product_handle, product_external_id, id, platform, ip_addr.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
One official API operation.

operation
Optional. Text. Official API verb.
Allowed values: review_list or review_create.

page
Optional. A number. Page number for review_list. Example: 1.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on review_list as query.

per_page
Optional. A number. Page size for review_list. Example: 20.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on review_list as query.

email
Optional. Text. Reviewer email. Official body email for review_create. Example: ada@example.com.
Allowed values: text. Leave it empty to omit it.
Required when the operation is review_create.

name
Optional. Text. Reviewer display name for review_create. Example: Ada.
Allowed values: text. Leave it empty to omit it.
Required when the operation is review_create.

rating
Optional. A number. Star rating from 1 to 5 for review_create. Official rating. Example: 5.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Required when the operation is review_create.

title
Optional. Text. Review title for review_create. Official title.
Allowed values: text. Leave it empty to omit it.
Also sent on review_create as body.

body
Optional. Text. Review text for review_create. Official body.
Allowed values: text. Leave it empty to omit it.
Required when the operation is review_create.

product_id
Optional. Text. Judge.me product id for review_create. One of product_id / product_handle / product_external_id is required.
Allowed values: text. Leave it empty to omit it.
Also sent on review_create as body.

product_handle
Optional. Text. Store product handle for review_create.
Allowed values: text. Leave it empty to omit it.
Also sent on review_create as body.

product_external_id
Optional. Text. Platform product id (e.g. Shopify product id) for review_create.
Allowed values: text. Leave it empty to omit it.
Also sent on review_create as body.

id
Optional. Text. Optional reviewer external id for review_create.
Allowed values: text. Leave it empty to omit it.
Also sent on review_create as body.

platform
Optional. Text. Platform slug for review_create. Typical: shopify or bigcommerce then a vertical bar then woocommerce. Example: shopify.
Allowed values: text. Leave it empty to omit it.
Also sent on review_create as body.

ip_addr
Optional. Text. Reviewer IP for review_create. Official ip_addr.
Allowed values: text. Leave it empty to omit it.
Also sent on review_create as body.

shop_domain
Optional. Text. Shop domain query (also config). review_list and review_create. Example: example.myshopify.com.
Allowed values: text. Leave it empty to omit it.
Also sent on review_list as query, review_create as query.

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
Allowed values: review_list or review_create.
Default: review_list.

Api Token
Required. Secret text. StudioQuack secret. Sent as X-Api-Token (recommended) and as query api_token (still documented). Never log. Customer owns the merchant account.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Shop Domain
Required. Text. Shop domain sent as query shop_domain on every call. Example: example.myshopify.com.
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
