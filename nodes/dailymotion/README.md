DAILYMOTION

What this node is for

Dailymotion API. Docs: https://developers.dailymotion.com/api/ video_create is form-urlencoded (title, channel, published, tags, description, language, private).

How it works

Use it for Dailymotion API v2. Calls go to https://api.dailymotion.com/v2. The node sends an Authorization Bearer header using the access_token setting. Store that value as a secret. It is never logged. Pick an operation, then send the fields that operation needs. trigger does not call the service. It waits for a workflow message on a message start, catch, or boundary event. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

video_get
GET /videos/{video_id}. Requires video_id. Query fields: fields.

video_list
GET /videos. Query fields: limit, fields, search, and sort.

video_create
POST /videos. Requires title, visibility, is_for_kids, and source.file_url. Also sends channel, published, tags, description, language, and private.

channel_get
GET /profiles/{profile_id}. Requires profile_id. Query fields: fields.

trigger
This does not call the service. It waits for a workflow message. Use a message start event, a message catch event, or a message boundary event.

Input port: input

This port is required. Send one object. Per-operation fields. video_get needs video_id.

operation
Official Dailymotion API verb. EXACT: video_get, video_list, video_create, channel_get, trigger. Example: video_create.
Optional.
Allowed values: text.

video_id
video_get path id. Example: x8abcd.
Optional on the form. Required for video_get.
Allowed values: text.

limit
video_list limit. Example: 20.
Optional.
Also sent on video_list.
Allowed values: a number.

title
video_create required title. Example: Launch recap.
Optional on the form. Required for video_create.
Allowed values: text.

source.file_url
video_create required source.file_url (v2 remote file). Example: https://cdn.example.com/video.mp4.
Optional on the form. Required for video_create.
Allowed values: text.

is_for_kids
video_create required is_for_kids (v2). Example: false.
Optional on the form. Required for video_create.
Allowed values: true or false.

visibility
video_create required visibility (v2). Example: public.
Optional on the form. Required for video_create.
Allowed values: text.

profile_id
channel_get path id.
Optional on the form. Required for channel_get.
Allowed values: text.

fields
Comma-separated fields projection for get/list. Example: id,title,url.
Optional.
Also sent on video_get, video_list, and channel_get.
Allowed values: text.

channel
video_create form channel (official channel id / user). Example: x1abc.
Optional.
Also sent on video_create.
Allowed values: text.

published
video_create form published. true publishes immediately. Example: false.
Optional.
Also sent on video_create.
Allowed values: true or false.

tags
video_create form tags (comma-separated). Example: news,launch.
Optional.
Also sent on video_create.
Allowed values: text.

description
video_create form description.
Optional.
Also sent on video_create.
Allowed values: text.

language
video_create form language (ISO 639-1). Example: en.
Optional.
Also sent on video_create.
Allowed values: text.

private
video_create form private. Example: true.
Optional.
Also sent on video_create.
Allowed values: true or false.

search
video_list query search.
Optional.
Also sent on video_list.
Allowed values: text.

sort
video_list query sort. Example: recent.
Optional.
Also sent on video_list.
Allowed values: text.

Output port: output

You receive this object when the call succeeds. Success {status:ok, http_status, data}. Inbound webhook events (:listen) emit normalized event data on output.

status
Exact ok on HTTP 2xx. Absent on failure.
Optional.
Allowed values: text.

http_status
Provider HTTP status code.
Optional.
Allowed values: a number.

data
Parsed Dailymotion JSON (video, profile, or list).
Optional.
Allowed values: an object.

Settings

Operation
Official Dailymotion v2 verb. EXACT: video_get, video_list, video_create, channel_get, trigger. Default video_get.
Required.
Default: video_get.
Allowed values: video_get:Video Get, video_list:Video List, video_create:Video Create, channel_get:Channel Get, trigger:Trigger (Incoming):listen.

Access token
Dailymotion OAuth access token. Sent as Authorization: Bearer (StudioQuack secret). Never on INPUT, never logged.
Required.
Allowed values: a secret value. It is never logged.

Visibility
video_create required visibility (v2). Example: public.
Optional.
Allowed values: text.

Is For Kids
video_create required is_for_kids (v2). Example: false.
Optional.
Allowed values: true or false.

Source File URL
video_create required source.file_url (v2 remote file). Example: https://cdn.example.com/video.mp4.
Optional.
Allowed values: text.

Timeout (seconds)
Connect + read timeout. Default 30. Floor 1.
Optional.
Default: 30.
Allowed values: a number.

Webhook Key
A setting for this node.
Optional.
Allowed values: text.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later. The message operation does not use HTTP, so an HTTP status does not apply to it.
