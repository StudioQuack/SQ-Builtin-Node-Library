TIKTOK

What this node is for

TikTok Content Posting API at https://open.tiktokapis.com.
https://developers.tiktok.com/doc/content-posting-api-get-started. direct_post_ send
official post_info + source_info (not a flat media blob). creator_info is POST with an
empty body. Bearer access_token. Never log access_token.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://open.tiktokapis.com. The Access token setting is sent as an
Authorization Bearer token. On success the output has status ok, the HTTP status, and
data with the parsed body. Leave optional fields blank when you are not using them. Keep
credentials in the settings. A listen or trigger operation does not call the vendor. The
input port is not used. Set the webhook key. The event starts a message event. The
vendor photo example places photo_cover_index inside source_info. This node sends
photo_cover_index as post_info.photo_cover_index. Privacy values on this node are
PUBLIC_TO_EVERYONE, MUTUAL_FOLLOW_FRIENDS, FOLLOWER_OF_CREATOR, and SELF_ONLY. Creator
info is an empty POST. A video can be uploaded from a file or pulled from an HTTPS URL.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

creator_info

POST https://open.tiktokapis.com/v2/post/publish/creator_info/query/. No input field is
marked required. Body fields: _.

direct_post_video

POST https://open.tiktokapis.com/v2/post/publish/video/init/. No input field is marked
required. Body fields: title, privacy_level, video_url, media, source, video_size,
chunk_size, and total_chunk_count. Field placement: title is sent as post_info.title,
privacy_level is sent as post_info.privacy_level, video_url is sent as
source_info.video_url, media is sent as source_info.media, source is sent as
source_info.source, video_size is sent as source_info.video_size, chunk_size is sent as
source_info.chunk_size, and total_chunk_count is sent as source_info.total_chunk_count.

direct_post_photo

POST https://open.tiktokapis.com/v2/post/publish/content/init/. No input field is marked
required. Body fields: title, privacy_level, media, source, post_mode, media_type, and
photo_cover_index. Field placement: title is sent as post_info.title, privacy_level is
sent as post_info.privacy_level, media is sent as source_info.photo_images, source is
sent as source_info.source, post_mode is sent as post_info.post_mode, media_type is sent
as post_info.media_type, and photo_cover_index is sent as post_info.photo_cover_index.

upload_inbox

POST https://open.tiktokapis.com/v2/post/publish/inbox/video/init/. No input field is
marked required. Body fields: title, video_url, media, source, video_size, chunk_size,
and total_chunk_count. Field placement: title is sent as post_info.title, video_url is
sent as source_info.video_url, media is sent as source_info.media, source is sent as
source_info.source, video_size is sent as source_info.video_size, chunk_size is sent as
source_info.chunk_size, and total_chunk_count is sent as source_info.total_chunk_count.

publish_status

POST https://open.tiktokapis.com/v2/post/publish/status/fetch/. Requires publish_id.
Body fields: publish_id.

video_list

POST https://open.tiktokapis.com/v2/video/list/. No input field is marked required. Body
fields: max_count and cursor. Query fields: fields.

insights_get

POST https://open.tiktokapis.com/v2/video/query/. No input field is marked required.
Body fields: video_ids. Query fields: fields. Field placement: video_ids is sent as
filters.video_ids.

research_query

POST https://open.tiktokapis.com/v2/research/video/query/. Requires query, start_date,
and end_date. Body fields: query, start_date, end_date, and max_count.

trigger

This choice does not call the vendor. It receives an inbound webhook and the workflow
starts from a message event. The input port is not used on that path. Set the webhook
key so the engine can route the call.

Input port: input

This port is required. Send one object. Do not put secrets on this port. Per-operation
fields. Do not put access_token here. Example: {"operation":"creator_info"}.

operation

Overrides config operation when non-blank. Accepted values: creator_info or
direct_post_video or direct_post_photo or upload_inbox or publish_status or video_list
or insights_get or research_query or trigger. Optional.
Allowed values: creator_info, direct_post_video, direct_post_photo, upload_inbox, publish_status, video_list, insights_get, research_query, and trigger.

media

Upload bytes nested as source_info.media (video) or source_info.photo_images (photo).
Optional.
Allowed values: a file reference from the platform.

video_url

HTTPS URL nested as source_info.video_url (PULL_FROM_URL) on direct_post_video /
upload_inbox. Optional.
Allowed values: text.

title

Caption/title nested as post_info.title on direct_post_video / direct_post_photo /
upload_inbox. Max 2200 chars. Optional.
Allowed values: text.

privacy_level

post_info.privacy_level on direct_post_. Accepted values: PUBLIC_TO_EVERYONE or
MUTUAL_FOLLOW_FRIENDS or FOLLOWER_OF_CREATOR or SELF_ONLY. Optional.
Allowed values: PUBLIC_TO_EVERYONE, MUTUAL_FOLLOW_FRIENDS, FOLLOWER_OF_CREATOR, and SELF_ONLY.

total_chunk_count

FILE_UPLOAD source_info.total_chunk_count. Example: 1. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

chunk_size

FILE_UPLOAD source_info.chunk_size. Example: 10485760. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

video_size

FILE_UPLOAD source_info.video_size bytes. Example: 10485760. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

photo_cover_index

direct_post_photo cover image index. Example: 0. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

media_type

direct_post_photo media_type required. Example: PHOTO. Optional.
Allowed values: text.

post_mode

direct_post_photo post_mode required. Example: DIRECT_POST. Optional.
Allowed values: text.

source

source_info.source for init (PULL_FROM_URL or FILE_UPLOAD). Example: PULL_FROM_URL.
Optional.
Allowed values: text.

publish_id

publish_status body. Returned by init. Optional here. Required for publish_status.
Allowed values: text.

fields

video_list query fields. Example: id,title,cover_image_url,create_time. Optional.
Allowed values: text.

max_count

video_list / research_query page size. Display max 20; Research max 100. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

video_ids

Video ids nested as filters.video_ids on insights_get. Optional.
Allowed values: a list.

query

research_query condition tree as a JSON string. Academic Research API only. Optional
here. Required for research_query.
Allowed values: text.

start_date

research_query start_date YYYYMMDD. Optional here. Required for research_query.
Allowed values: text.

end_date

research_query end_date YYYYMMDD. Optional here. Required for research_query.
Allowed values: text.

_

Dummy body key for creator_info so the engine sends {} instead of the whole input. Leave
blank. Optional.
Allowed values: text.

cursor

video_list pagination cursor (official body cursor). 0 for the first page. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

Output port: output

The node returns one object on this port. Success: status=ok, http_status, data. Inbound
webhook events (:listen) emit normalized event data on output. Errors raise a workflow
error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP
status code, REQUEST_FAILED); secrets are redacted.

status

Exact 'ok' on HTTP 2xx. Optional.
Allowed values: ok.

http_status

Upstream status code. Optional.
Allowed values: a number.

data

Provider JSON (creator, publish_id, videos, research). Do not log upload_url query
tokens. Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Default operation when input.operation is blank. Required.
Allowed values: creator_info, direct_post_video, direct_post_photo, upload_inbox, publish_status, video_list, insights_get, research_query, and trigger.
Default: creator_info.

Access token

User token (act.) for posting/display, or Research client token (clt.) for
research_query. StudioQuack secret. Authorization: Bearer. Never log or place on INPUT.
Store this as a credential. Do not send it on the input. Required.
Allowed values: a secret.

Source

source_info.source for init (PULL_FROM_URL or FILE_UPLOAD). Example: PULL_FROM_URL.
Optional.
Allowed values: text.

Post Mode

direct_post_photo post_mode required. Example: DIRECT_POST. Optional.
Allowed values: text.

Media Type

direct_post_photo media_type required. Example: PHOTO. Optional.
Allowed values: text.

Photo Cover Index

direct_post_photo cover image index. Example: 0. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

Video Size

FILE_UPLOAD source_info.video_size bytes. Example: 10485760. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

Chunk Size

FILE_UPLOAD source_info.chunk_size. Example: 10485760. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

Total Chunk Count

FILE_UPLOAD source_info.total_chunk_count. Example: 1. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

Timeout (seconds)

Per-request HTTP timeout. Positive number; =0 → 30. Example: 30. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 30.

Webhook Key

Webhook key. The engine uses this key to route an inbound webhook to this node.
Optional.
Allowed values: a webhook key.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Success: status=ok,
http_status, data. Inbound webhook events (:listen) emit normalized event data on
output. Errors raise a workflow error for the error boundary event (INVALID_INPUT,
AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets are redacted.
