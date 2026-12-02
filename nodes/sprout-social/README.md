Sprout Social

What this node is for

Official Sprout Social Public API v1 at this node. Draft publishing (message_create), retrieve (message_get), profile analytics (analytics_get), media upload (media_upload). Bearer access_token. Customer_id is a path variable. Eligible plan + API Permissions required. Never log access_token.

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://api.sproutsocial.com. The node sends the access_token setting as a bearer token in the Authorization header.

Sprout Social documents a bearer token and paths that include the customer id. The account needs an eligible plan and API permission.

Operations

message_create

Sends POST to /v1/{customer_id}/publishing/posts. Required input: group_id, customer_profile_ids, is_draft. Body fields: group_id, customer_profile_ids, text, is_draft, scheduled_times, delivery_type, media_ids, tag_ids, media, delivery.

message_get

Sends GET to /v1/{customer_id}/publishing/posts/{publishing_post_id}. Required input: publishing_post_id.

analytics_get

Sends POST to /v1/{customer_id}/analytics/profiles. Required input: filters. Body fields: filters, metrics.

media_upload

Sends POST to /v1/{customer_id}/media/. Required input: media. Body fields: media, media_type. Body format: multipart.

Input port: input

This port is required. Send one object. Per-operation fields. Path vars customer_id and publishing_post_id may come from config. media is type file. Do not put access_token here. Example: {"operation":"message_get","publishing_post_id":"…"}.

operation
Overrides config operation when non-blank.
Optional.
Allowed values: message_create, message_get, analytics_get, or media_upload.

customer_id
Path {customer_id}. Falls back to config. Discover via GET /v1/metadata/client.
Optional.
Allowed values: text.

publishing_post_id
Calendar post id for message_get. Required for that operation.
Optional.
Allowed values: text.

group_id
Sprout group id. Required for message_create.
Optional.
Allowed values: a number.

customer_profile_ids
Profile ids in the group. Required for message_create.
Optional.
Allowed values: a list.

text
Post body. Per-network rules apply.
Optional.
Allowed values: text.

is_draft
Must be true for message_create (draft-only create on Public API v1).
Optional.
Allowed values: true or false.

scheduled_times
ISO-8601 UTC future times. Seconds rounded down to the minute.
Optional.
Allowed values: a list.

delivery_type
Only SCHEDULED when scheduling a draft.
Optional.
Allowed values: text.

media_ids
Array of { media_id, media_type } PHOTO or VIDEO or DOCUMENT.
Optional.
Allowed values: a list.

tag_ids
Optional Sprout tag ids.
Optional.
Allowed values: a list.

filters
analytics_get JSON body (profiles, date range, metrics). Cap date range.
Optional.
Allowed values: an object.

metrics
analytics_get Owned Profile Analytics body metrics (with filters). Example: {"metrics":["lifetime.impressions"]}.
Optional.
Allowed values: an object.

media
Platform file ref-id for media_upload. Cap 50_000_000 bytes. Never inline bytes.
Optional.
Allowed values: a file.

media_type
Hint PHOTO or VIDEO or DOCUMENT for media_upload.
Optional.
Allowed values: text.

delivery
Request-body parameter delivery for operation: message_create.
Optional.
Allowed values: text.

Output port: output

You receive one object on this port when the node finishes. Success: status=ok, http_status, data (provider JSON). Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
This is the Status value.
Optional.
Allowed values: ok' on HTTP 2xx.

http_status
Upstream status code.
Optional.
Allowed values: a number.

data
Provider JSON (posts, analytics, media_id).
Optional.
Allowed values: an object.

Settings

Operation
Default operation when input.operation is blank.
Required.
Default: message_get.
Allowed values: message_create, message_get, analytics_get, or media_upload.

Access token
Sprout account token or OAuth JWT. Sent as Authorization: Bearer. StudioQuack secret only. Never log or place on INPUT. Settings becomes Global Features becomes API.
Required.
Allowed values: a secret. Do not put this value on the input port.

Customer ID
Sprout customer id used as path {customer_id}. Discover via GET /v1/metadata/client.
Required.
Allowed values: text.

Metrics
analytics_get body metrics alongside filters. Example: ["lifetime.impressions"].
Optional.
Allowed values: an object.

Timeout (seconds)
Per-request HTTP timeout. Positive number; =0 becomes 30. Use 60 for media_upload. Keep below the daemon invoke budget.
Optional.
Default: 30.
Allowed values: a number.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
