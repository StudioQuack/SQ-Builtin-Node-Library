TikTok

What this node is for

TikTok, Content Posting / Display / Research API v2. TikTok Content Posting API at https://open.tiktokapis.com. Docs: https://developers.tiktok.com/doc/content-posting-api-get-started. direct_post_ send official post_info + source_info (not a flat media blob). creator_info is POST with an empty body.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting access_token is sent as Authorization Bearer. The service address starts at https://open.tiktokapis.com. Bearer access_token.

The calls you can run

creator_info
Creator Info. Method POST. Path /v2/post/publish/creator_info/query/. The body is sent as application/json.

direct_post_video
Direct Post Video. Method POST. Path /v2/post/publish/video/init/. Body fields: title, privacy_level, video_url, media, source, video_size, chunk_size, and total_chunk_count. The body is sent as application/json.

direct_post_photo
Direct Post Photo. Method POST. Path /v2/post/publish/content/init/. Body fields: title, privacy_level, media, source, post_mode, media_type, and photo_cover_index. The body is sent as application/json.

upload_inbox
Upload Inbox. Method POST. Path /v2/post/publish/inbox/video/init/. Body fields: title, video_url, media, source, video_size, chunk_size, and total_chunk_count. The body is sent as application/json.

publish_status
Publish Status. Method POST. Path /v2/post/publish/status/fetch/. The call requires publish_id. Body fields: publish_id.

video_list
Video List. Method POST. Path /v2/video/list/. Query fields: fields. Body fields: max_count and cursor. The body is sent as application/json.

insights_get
Insights Get. Method POST. Path /v2/video/query/. Query fields: fields. Body fields: video_ids. The body is sent as application/json.

research_query
Research Query. Method POST. Path /v2/research/video/query/. The call requires query, start_date, and end_date. Body fields: query, start_date, end_date, and max_count.

trigger
Trigger (Incoming). This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put access_token here. Example: {"operation":"creator_info"}.

operation
When this is not empty, it overrides the setting. Accepted values: creator_info, direct_post_video, direct_post_photo, upload_inbox, publish_status, video_list, insights_get, research_query, trigger. trigger (incoming webhook) is configured on the node via webhook_key (the webhook key) for inbound webhooks (does not use the input port).
Optional.
Allowed values: creator_info (Creator Info), direct_post_video (Direct Post Video), direct_post_photo (Direct Post Photo), upload_inbox (Upload Inbox), publish_status (Publish Status), video_list (Video List), insights_get (Insights Get), research_query (Research Query), or trigger (Trigger (Incoming)). Default is creator_info.

media
Upload bytes nested as source_info.media (video) or source_info.photo_images (photo).
Optional.
Allowed values: a platform file, not the raw file bytes. Leave it empty when you do not need it.

video_url
HTTPS URL nested as source_info.video_url (PULL_FROM_URL) on direct_post_video / upload_inbox.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

title
Caption/title nested as post_info.title on direct_post_video / direct_post_photo / upload_inbox. Max 2200 chars.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

privacy_level
Post_info.privacy_level on direct_post_.
Optional.
Allowed values: PUBLIC_TO_EVERYONE, MUTUAL_FOLLOW_FRIENDS, FOLLOWER_OF_CREATOR, or SELF_ONLY. Leave it empty when you do not need it.

total_chunk_count
FILE_UPLOAD source_info.total_chunk_count. Example: 1.
Optional.
Allowed values: a number. Leave it empty when you do not need it.

chunk_size
FILE_UPLOAD source_info.chunk_size. Example: 10485760.
Optional.
Allowed values: a number. Leave it empty when you do not need it.

video_size
FILE_UPLOAD source_info.video_size bytes. Example: 10485760.
Optional.
Allowed values: a number. Leave it empty when you do not need it.

photo_cover_index
Direct_post_photo cover image index. Example: 0.
Optional.
Allowed values: a number. Leave it empty when you do not need it.

media_type
Direct_post_photo media_type required. Example: PHOTO.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

post_mode
Direct_post_photo post_mode required. Example: DIRECT_POST.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

source
Source_info.source for init (PULL_FROM_URL or FILE_UPLOAD). Example: PULL_FROM_URL.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

publish_id
Publish_status body. Returned by init.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

fields
Video_list query fields. Example: id,title,cover_image_url,create_time.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

max_count
Video_list / research_query page size. Display max 20; Research max 100.
Optional.
Allowed values: a number. Default is 0.

video_ids
Video ids nested as filters.video_ids on insights_get.
Optional.
Allowed values: a list. Default is an empty list.

query
Research_query condition tree as a JSON string. Academic Research API only.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

start_date
Research_query start_date YYYYMMDD.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

end_date
Research_query end_date YYYYMMDD.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

_
Dummy body key for creator_info so the engine sends {} instead of the whole input. Leave blank.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

cursor
Video_list pagination cursor (official body cursor). 0 for the first page.
Optional.
Allowed values: a number. Default is 0.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data. Inbound webhook events () emit normalized event data on output. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Upstream status code.
Optional.
Allowed values: a number. Default is 0.

data
Provider JSON (creator, publish_id, videos, research). Do not log upload_url query tokens.
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Default operation when input.operation is blank. Selecting trigger (incoming webhook) reveals webhook_key (the webhook key), does not use the input port, and The incoming webhook is delivered to this node.
Required.
Allowed values: creator_info (Creator Info), direct_post_video (Direct Post Video), direct_post_photo (Direct Post Photo), upload_inbox (Upload Inbox), publish_status (Publish Status), video_list (Video List), insights_get (Insights Get), research_query (Research Query), or trigger (Trigger (Incoming)). Default is creator_info.

Access token
User token (act.) for posting/display, or Research client token (clt.) for research_query. StudioQuack secret. Authorization: Bearer. Never log or place on INPUT.
Required.
Allowed values: the secret value.

source
Source_info.source for init (PULL_FROM_URL or FILE_UPLOAD). Example: PULL_FROM_URL.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Post Mode
Direct_post_photo post_mode required. Example: DIRECT_POST.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Media Type
Direct_post_photo media_type required. Example: PHOTO.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Photo Cover Index
Direct_post_photo cover image index. Example: 0.
Optional.
Allowed values: a number. Leave it empty when you do not need it.

Video Size
FILE_UPLOAD source_info.video_size bytes. Example: 10485760.
Optional.
Allowed values: a number. Leave it empty when you do not need it.

Chunk Size
FILE_UPLOAD source_info.chunk_size. Example: 10485760.
Optional.
Allowed values: a number. Leave it empty when you do not need it.

Total Chunk Count
FILE_UPLOAD source_info.total_chunk_count. Example: 1.
Optional.
Allowed values: a number. Leave it empty when you do not need it.

Timeout (seconds)
Per-request HTTP timeout. Positive number; <=0 to 30. Example: 30.
Optional.
Allowed values: a number. Default is 30.

Webhook Key
Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional. The form shows this when the operation is trigger.
Allowed values: a webhook key for this node. Leave it empty when you do not need it.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
