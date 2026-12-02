Dailymotion

What this node is for

Dailymotion API v2. Docs: https://developers.dailymotion.com/api/ video_create is form-urlencoded (title, channel, published, tags, description, language, private). Bearer access_token.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting access_token is sent as Authorization Bearer. The service address starts at https://api.dailymotion.com/v2.

The calls you can run

video_get
Video Get. Method GET. Path /videos/{video_id}. The call requires video_id. Query fields: fields.

video_list
Video List. Method GET. Path /videos. Query fields: limit, fields, search, and sort.

video_create
Video Create. Method POST. Path /videos. The call requires title, visibility, is_for_kids, and source.file_url. Body fields: title, channel, published, tags, description, language, private, visibility, is_for_kids, and source.file_url.

channel_get
Channel Get. Method GET. Path /profiles/{profile_id}. The call requires profile_id. Query fields: fields.

trigger
Trigger (Incoming). This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. Per-operation fields. video_get needs video_id. video_list accepts limit. video_create needs title. channel_get needs profile_id. Do not put access_token here. Example: {"operation":"video_get","video_id":"xID"}.

operation
Official Dailymotion API verb. Accepted values: video_get, video_list, video_create, channel_get, trigger. trigger (incoming webhook) is configured on the node via webhook_key (the webhook key) for inbound webhooks (does not use the input port). Example: video_create.
Optional.
Allowed values: video_get (Video Get), video_list (Video List), video_create (Video Create), channel_get (Channel Get), or trigger (Trigger (Incoming)). Leave it empty when you do not need it.

video_id
Video_get path id. Example: x8abcd.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

limit
Video_list limit. Example: 20.
Optional.
Allowed values: a number. Default is 0.

title
Video_create required title. Example: Launch recap.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

source.file_url
Video_create required source.file_url (v2 remote file). Example: https://cdn.example.com/video.mp4.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

is_for_kids
Video_create required is_for_kids (v2). Example: false.
Optional.
Allowed values: yes or no. Leave it empty when you do not need it.

visibility
Video_create required visibility (v2). Example: public.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

profile_id
Channel_get path id.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

fields
Comma-separated fields projection for get/list. Example: id,title,url.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

channel
Video_create form channel (official channel id / user). Example: x1abc.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

published
Video_create form published. true publishes immediately. Example: false.
Optional.
Allowed values: yes or no. Leave it empty when you do not need it.

tags
Video_create form tags (comma-separated). Example: news,launch.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

description
Video_create form description.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

language
Video_create form language (ISO 639-1). Example: en.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

private
Video_create form private. Example: true.
Optional.
Allowed values: yes or no. Leave it empty when you do not need it.

search
Video_list query search.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

sort
Video_list query sort. Example: recent.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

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
Parsed Dailymotion JSON (video, profile, or list).
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Official Dailymotion v2 verb. Accepted values: video_get, video_list, video_create, channel_get, trigger. Default video_get. Selecting trigger (incoming webhook) reveals webhook_key (the webhook key), does not use the input port, and The incoming webhook is delivered to this node.
Required.
Allowed values: video_get (Video Get), video_list (Video List), video_create (Video Create), channel_get (Channel Get), or trigger (Trigger (Incoming)). Default is video_get.

Access token
Dailymotion OAuth access token. Sent as Authorization: Bearer (StudioQuack secret). Never on INPUT, never logged. Tokens expire (~1800s). Empty to error.
Required.
Allowed values: the secret value.

visibility
Video_create required visibility (v2). Example: public.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Is For Kids
Video_create required is_for_kids (v2). Example: false.
Optional.
Allowed values: yes or no. Leave it empty when you do not need it.

Source File URL
Video_create required source.file_url (v2 remote file). Example: https://cdn.example.com/video.mp4.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Timeout (seconds)
Connect + read timeout. Default 30. Floor 1. Keep at or below the daemon invoke budget.
Optional.
Allowed values: a number. Default is 30.

Webhook Key
Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional. The form shows this when the operation is trigger.
Allowed values: a webhook key for this node. Leave it empty when you do not need it.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
