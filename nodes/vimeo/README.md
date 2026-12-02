VIMEO

What this node is for

Base https://api.vimeo.com. extraHeaders send Accept:
application/vnd.vimeo.+json;version=3.4
(https://developer.vimeo.com/api/common-formats). Operations: video_get, video_list,
video_upload (placeholder POST /me/videos only, tus binary is out of band), folder_list
(/me/projects), trigger. Auth secret access_token is instance config only. Official API
only.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://api.vimeo.com. The Access token setting is sent as an Authorization
Bearer token. On success the output has status ok, the HTTP status, and data with the
parsed body. Leave optional fields blank when you are not using them. Keep credentials
in the settings. Every call also sends Accept set from
application/vnd.vimeo.+json;version=3.4. A listen or trigger operation does not call the
vendor. The input port is not used. Set the webhook key. The event starts a message
event.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

video_get

GET https://api.vimeo.com/videos/{video_id}. Requires video_id. Path fields: video_id.
Query fields: fields.

video_list

GET https://api.vimeo.com/me/videos. No input field is marked required. Query fields:
page, per_page, query, fields, sort, and direction.

video_upload

POST https://api.vimeo.com/me/videos. Requires name. Body fields: name, description, and
upload.

folder_list

GET https://api.vimeo.com/me/projects. No input field is marked required. Query fields:
page, per_page, and fields.

trigger

This choice does not call the vendor. It receives an inbound webhook and the workflow
starts from a message event. The input port is not used on that path. Set the webhook
key so the engine can route the call.

Input port: input

This port is required. Send one object. Do not put secrets on this port. Per-operation
fields. video_get needs video_id. video_list/folder_list accept page, per_page.
video_upload accepts name, description. Do not put access_token here. Example:
{"operation":"video_get","video_id":"258684937"}.

operation

Overrides config operation when non-blank. Accepted values: 'video_get' or 'video_list'
or 'video_upload' or 'folder_list' or 'trigger'. Example: 'video_get'. Optional.
Allowed values: video_get, video_list, video_upload, folder_list, and trigger.

video_id

Numeric Vimeo clip id or URI tail for video_get (path /videos/{video_id}). Strip a
leading /videos/ if present. Required for video_get. Example: '258684937'. Optional
here. Required for video_get.
Allowed values: text.

page

1-based page for video_list and folder_list. Omit = provider default. Example: 1.
Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

per_page

Page size for video_list and folder_list. Vimeo max 100. Example: 25. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

name

Video title. video_upload. Example: Launch recap. Optional here. Required for
video_upload.
Allowed values: text.

description

Video description. video_upload. Optional.
Allowed values: text.

fields

Fields. Video_get can send it as a query parameter. video_list can send it as a query
parameter. folder_list can send it as a query parameter. Optional.
Allowed values: an object.

query

Query. Video_list can send it as a query parameter. Optional.
Allowed values: text.

sort

Sort. Video_list can send it as a query parameter. Optional.
Allowed values: text.

direction

Direction. Video_list can send it as a query parameter. Optional.
Allowed values: text.

upload

Vimeo upload object for video_upload POST /me/videos. Official tus approach:
{"approach":"tus","size":12345}. The actual tus bytes go to upload.upload_link (second
step, not this HTTP call). https://developer.vimeo.com/api/upload/videos Optional.
Allowed values: an object.

Output port: output

The node returns one object on this port. Success {status:ok, http_status, data}.
Inbound webhook events (:listen) emit normalized event data on output. Never includes
access_token. Errors raise a workflow error for the error boundary event (INVALID_INPUT,
AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets are redacted.

status

Exact ok on HTTP 2xx. Absent on failure. Optional.
Allowed values: text.

http_status

Provider HTTP status code. Optional.
Allowed values: a number.

data

Parsed Vimeo JSON (clip, paging list, or project list). Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Official Vimeo verb. Accepted values: video_get or video_list or video_upload or
folder_list or trigger. Default video_get. Required.
Allowed values: video_get, video_list, video_upload, folder_list, and trigger.
Default: video_get.

Access token

Vimeo OAuth access token. Sent as Authorization: Bearer (StudioQuack secret). Never on
INPUT, never logged. Empty → error. Upload/private clips need matching scopes (upload,
edit, private). Store this as a credential. Do not send it on the input. Required.
Allowed values: a secret.

Timeout (seconds)

Connect + read timeout. Default 60. Floor 1. Keep at or below the daemon invoke budget.
Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 60.

Webhook Key

Webhook key. The engine uses this key to route an inbound webhook to this node.
Optional.
Allowed values: a webhook key.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Success {status:ok,
http_status, data}. Inbound webhook events (:listen) emit normalized event data on
output. Never includes access_token. Errors raise a workflow error for the error
boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code,
REQUEST_FAILED); secrets are redacted.
