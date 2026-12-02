Sprout Social

What this node is for

Official Sprout Social Public API v1 at https://api.sproutsocial.com. Draft publishing (message_create), retrieve (message_get), profile analytics (analytics_get), media upload (media_upload).

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting access_token is sent as Authorization Bearer. The service address starts at https://api.sproutsocial.com. Bearer access_token. customer_id is a path variable. Eligible plan + API Permissions required.

The calls you can run

message_create
Message create. Method POST. Path /v1/{customer_id}/publishing/posts. The call requires group_id, customer_profile_ids, and is_draft. Body fields: group_id, customer_profile_ids, text, is_draft, scheduled_times, delivery_type, media_ids, tag_ids, media, and delivery.

message_get
Message get. Method GET. Path /v1/{customer_id}/publishing/posts/{publishing_post_id}. The call requires publishing_post_id.

analytics_get
Analytics get. Method POST. Path /v1/{customer_id}/analytics/profiles. The call requires filters. Body fields: filters and metrics.

media_upload
Media upload. Method POST. Path /v1/{customer_id}/media/. The call requires media. Body fields: media and media_type. The body is sent as multipart/form-data.

Input port: input

This port is required. Send one object. Per-operation fields. Path vars customer_id and publishing_post_id may come from config. media is type file. Do not put access_token here. Example: {"operation":"message_get","publishing_post_id":"…"}.

operation
When this is not empty, it overrides the setting. Accepted values: 'message_create', 'message_get', 'analytics_get', 'media_upload'.
Optional.
Allowed values: message_create, message_get, analytics_get, or media_upload. Default is message_create.

customer_id
Path {customer_id}. Falls back to config. Discover via GET /v1/metadata/client.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

publishing_post_id
Calendar post id for message_get. Required for that operation.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

group_id
Sprout group id. Required for message_create.
Optional.
Allowed values: a number. Default is 0.

customer_profile_ids
Profile ids in the group. Required for message_create.
Optional.
Allowed values: a list. Default is an empty list.

text
Post body. Per-network rules apply.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

is_draft
Must be true for message_create (draft-only create on Public API v1).
Optional.
Allowed values: yes or no. Default is yes.

scheduled_times
ISO-8601 UTC future times. Seconds rounded down to the minute.
Optional.
Allowed values: a list. Default is an empty list.

delivery_type
Only SCHEDULED when scheduling a draft.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

media_ids
Array of { media_id, media_type } PHOTO, VIDEO, DOCUMENT.
Optional.
Allowed values: a list. Default is an empty list.

tag_ids
Optional Sprout tag ids.
Optional.
Allowed values: a list. Default is an empty list.

filters
Analytics_get JSON body (profiles, date range, metrics). Cap date range.
Optional.
Allowed values: an object. Default is an empty object.

metrics
Analytics_get Owned Profile Analytics body metrics (with filters). Example: {"metrics":["lifetime.impressions"]}.
Optional.
Allowed values: an object. Default is an empty object.

media
Platform file ref-id for media_upload. Cap 50_000_000 bytes. Never inline bytes.
Optional.
Allowed values: a platform file, not the raw file bytes. Leave it empty when you do not need it.

media_type
Hint PHOTO, VIDEO, DOCUMENT for media_upload.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

delivery
Request-body parameter delivery for operation: message_create.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (provider JSON). A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Upstream status code.
Optional.
Allowed values: a number. Default is 0.

data
Provider JSON (posts, analytics, media_id).
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Default operation when input.operation is blank. Accepted values: message_create, message_get, analytics_get, media_upload.
Required.
Allowed values: message_create, message_get, analytics_get, or media_upload. Default is message_get.

Access token
Sprout account token or OAuth JWT. Sent as Authorization: Bearer. StudioQuack secret only. Never log or place on INPUT. Settings to Global Features to API.
Required.
Allowed values: the secret value.

Customer ID
Sprout customer id used as path {customer_id}. Discover via GET /v1/metadata/client.
Required.
Allowed values: any text.

metrics
Analytics_get body metrics alongside filters. Example: ["lifetime.impressions"].
Optional.
Allowed values: an object. Default is an empty object.

Timeout (seconds)
Per-request HTTP timeout. Positive number; <=0 to 30. Use 60 for media_upload. Keep below the daemon invoke budget.
Optional.
Allowed values: a number. Default is 30.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
