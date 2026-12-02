Vimeo

What this node is for

Vimeo API 3.4. Official Vimeo REST API 3.4 via the engine. Base https://api.vimeo.com. extra headers send Accept: application/vnd.vimeo.+json;version=3.4 (https://developer.vimeo.com/api/common-formats).

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting access_token is sent as Authorization Bearer. The service address starts at https://api.vimeo.com. Every call also sends Accept set to application/vnd.vimeo.+json;version=3.4. Operations: video_get, video_list, video_upload (placeholder POST /me/videos only, tus binary is out of band), folder_list (/me/projects), trigger. Auth secret access_token is instance config only.

The calls you can run

video_get
Video Get. Method GET. Path /videos/{video_id}. The call requires video_id. Query fields: fields.

video_list
Video List. Method GET. Path /me/videos. Query fields: page, per_page, query, fields, sort, and direction.

video_upload
Video Upload. Method POST. Path /me/videos. The call requires name. Body fields: name, description, and upload.

folder_list
Folder List. Method GET. Path /me/projects. Query fields: page, per_page, and fields.

trigger
Trigger (Incoming). This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. Per-operation fields. video_get needs video_id. video_list/folder_list accept page, per_page. video_upload accepts name, description. the engine does not stream tus bytes. Do not put access_token here. Example: {"operation":"video_get","video_id":"258684937"}.

operation
When this is not empty, it overrides the setting. Accepted values: 'video_get', 'video_list', 'video_upload', 'folder_list', 'trigger'. trigger (incoming webhook) is configured on the node via webhook_key (the webhook key) for inbound webhooks (does not use the input port). Example: 'video_get'.
Optional.
Allowed values: video_get (Video Get), video_list (Video List), video_upload (Video Upload), folder_list (Folder List), or trigger (Trigger (Incoming)). Default is video_get.

video_id
Numeric Vimeo clip id or URI tail for video_get (path /videos/{video_id}). Strip a leading /videos/ if present. Required for video_get. Example: '258684937'.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

page
1-based page for video_list and folder_list. Omit = provider default. Example: 1.
Optional.
Allowed values: a number. Default is 0.

per_page
Page size for video_list and folder_list. Vimeo max 100. Example: 25.
Optional.
Allowed values: a number. Default is 0.

name
Video title. video_upload. Example: Launch recap.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

description
Video description. video_upload.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

fields
Query-string parameter fields for operations: video_get, video_list, folder_list.
Optional.
Allowed values: an object. Leave it empty when you do not need it.

query
Query-string parameter query for operation: video_list.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

sort
Query-string parameter sort for operation: video_list.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

direction
Query-string parameter direction for operation: video_list.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

upload
Vimeo upload object for video_upload POST /me/videos. Official tus approach: {"approach":"tus","size":12345}. The actual tus bytes go to upload.upload_link (second step, not this HTTP call). https://developer.vimeo.com/api/upload/videos
Optional.
Allowed values: an object. Default is an empty object.

Output port: output

This port is required. You receive one object. Success {status:ok, http_status, data}. Inbound webhook events () emit normalized event data on output. Never includes access_token. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact ok on HTTP 2xx. Absent on failure.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Provider HTTP status code.
Optional.
Allowed values: a number. Default is 0.

data
Parsed Vimeo JSON (clip, paging list, or project list).
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Official Vimeo verb. Accepted values: video_get, video_list, video_upload, folder_list, trigger. Default video_get. Selecting trigger (incoming webhook) reveals webhook_key (the webhook key), does not use the input port, and The incoming webhook is delivered to this node.
Required.
Allowed values: video_get (Video Get), video_list (Video List), video_upload (Video Upload), folder_list (Folder List), or trigger (Trigger (Incoming)). Default is video_get.

Access token
Vimeo OAuth access token. Sent as Authorization: Bearer (StudioQuack secret). Never on INPUT, never logged. Empty to error. Upload/private clips need matching scopes (upload, edit, private).
Required.
Allowed values: the secret value.

Timeout (seconds)
Connect + read timeout. Default 60. Floor 1. Keep at or below the daemon invoke budget.
Optional.
Allowed values: a number. Default is 60.

Webhook Key
Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional. The form shows this when the operation is trigger.
Allowed values: a webhook key for this node. Leave it empty when you do not need it.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
