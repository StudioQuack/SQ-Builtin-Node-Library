Stamped

What this node is for

Stamped.io reviews. Review_create POST /api/reviews3 with email, reviewRating, reviewMessage (+ product fields). Dashboard list uses /api/v2/{store_hash}/dashboard/reviews. Basic api_key:api_secret. Never log secrets or reviewer email.

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://stamped.io. The node uses HTTP basic authentication. The user name is the api_key setting and the password is the api_secret setting.

Stamped documents review calls with HTTP basic authentication. The public key is the user name and the private key is the password. Dashboard review lists use the store hash.

Operations

review_list

Sends GET to /api/v2/{store_hash}/dashboard/reviews. Query fields: search, rating, state, page.

review_create

Sends POST to /api/reviews3. Required input: email, reviewRating, reviewMessage. Body fields: email, author, reviewRating, reviewTitle, reviewMessage, productId, productName, productSKU, location, dateCreated. Query fields: apiKey, sId. Body format: application/json.

nps

Sends GET to /api/v2/{store_hash}/dashboard/nps/.

Input port: input

This port is required. Send one object. One official API operation. Secrets stay in settings.

operation
Official API verb. Blank uses settings.operation. trigger is an inbound event (workflow message event), not an HTTP call.
Optional.
Allowed values: review_list, review_create, or nps.

search
Query-string parameter search for operation: review_list.
Optional.
Allowed values: text.

rating
Query-string parameter rating for operation: review_list.
Optional.
Allowed values: text.

state
Query-string parameter state for operation: review_list.
Optional.
Allowed values: text.

page
Query-string parameter page for operation: review_list.
Optional.
Allowed values: a number.

apiKey
Public storefront apiKey query on review_create. Prefer config api_key (same shortCode wins from input).
Optional.
Allowed values: text.

sId
Store id query sId on review_create. Prefer config store_hash when that is your sId.
Optional.
Allowed values: text.

email
Reviewer email for review_create. Required. Example: ada@example.com.
Optional.
Allowed values: text.

author
Reviewer display name for review_create. Example: Ada L.
Optional.
Allowed values: text.

reviewRating
Star rating 1, 5 for review_create. Required. Example: 5.
Optional.
Allowed values: a number.

reviewTitle
Review title for review_create.
Optional.
Allowed values: text.

reviewMessage
Review body for review_create. Required.
Optional.
Allowed values: text.

productId
Product id for review_create.
Optional.
Allowed values: text.

productName
Product name for review_create.
Optional.
Allowed values: text.

productSKU
Product SKU for review_create.
Optional.
Allowed values: text.

location
Reviewer location for review_create.
Optional.
Allowed values: text.

dateCreated
ISO datetime for review_create when backfilling. Example: 2026-01-15T12:00:00Z.
Optional.
Allowed values: text.

Output port: output

You receive one object on this port when the node finishes. status=ok + data on 2xx. Secrets never present. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
This is the status value.
Optional.
Allowed values: ok on HTTP 2xx.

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
HTTP verb for this node. trigger does not open a socket.
Required.
Default: review_list.
Allowed values: review_list, review_create, or nps.

Api Secret
StudioQuack secret. Auth type basic. Never log. Customer owns the merchant account.
Required.
Allowed values: a secret. Do not put this value on the input port.

Api Key
Auth username / companion key (api_key).
Required.
Allowed values: a secret. Do not put this value on the input port.

Store Hash
ShopId / store hash.
Required.
Allowed values: text.

Timeout Seconds
Per-request HTTP timeout seconds (connect + read). =0 uses api_spec defaultTimeout.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
