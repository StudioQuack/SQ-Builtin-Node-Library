THREADS

What this node is for

Official Threads API v1.0 on https://graph.threads.net/v1.0 (graph.threads.com is an
equivalent host; not Facebook Graph). Two-step publish: container create then
threads_publish (https://developers.facebook.com/docs/threads/posts. Also media get,
replies, media insights. threads_user_token is never logged or returned. Profile cap 250
published posts / 24 h. Do not scrape threads.net. Customer owns the Meta Threads app.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://graph.threads.net/v1.0. The Threads user token setting is sent as an
Authorization Bearer token. On success the output has status ok, the HTTP status, and
data with the parsed body. Leave optional fields blank when you are not using them. Keep
credentials in the settings. A listen or trigger operation does not call the vendor. The
input port is not used. Set the webhook key. The event starts a message event. The
Threads publishing guide also documents carousel child lists, a link attachment, a GIF
attachment, and an AI-content flag. This node does not send those. It sends media type,
text, image URL, video URL, reply id, and creation id. Media type on this node is TEXT,
IMAGE, VIDEO, or CAROUSEL. Text is limited to 500 characters. Wait about 30 seconds
after creating a container before publishing it. A profile can publish 250 posts in 24
hours.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

thread_create

POST https://graph.threads.net/v1.0/{threads_user_id}/threads. Requires threads_user_id.
Path fields: threads_user_id. Body fields: media_type, text, image_url, and video_url.

thread_get

GET https://graph.threads.net/v1.0/{media_id}. Requires media_id. Path fields: media_id.

reply_create

POST https://graph.threads.net/v1.0/{threads_user_id}/threads. Requires threads_user_id
and reply_to_id. Path fields: threads_user_id. Body fields: media_type, text, and
reply_to_id.

insights_get

GET https://graph.threads.net/v1.0/{media_id}/insights. Requires media_id and metric.
Path fields: media_id. Query fields: metric.

thread_publish

POST https://graph.threads.net/v1.0/{threads_user_id}/threads_publish. Requires
threads_user_id and creation_id. Path fields: threads_user_id. Body fields: creation_id.

trigger

This choice does not call the vendor. It receives an inbound webhook and the workflow
starts from a message event. The input port is not used on that path. Set the webhook
key so the engine can route the call.

Input port: input

This port is required. Send one object. Do not put secrets on this port. Per-operation
fields. Do not put threads_user_token here. Example:
{"operation":"thread_create","threads_user_id":"123","media_type":"TEXT","text":"Hello"}.

operation

Overrides config operation when non-blank. Accepted values: thread_create or
thread_publish or thread_get or reply_create or insights_get or trigger. Optional.
Allowed values: thread_create, thread_publish, thread_get, reply_create, insights_get, and trigger.

threads_user_id

Path {threads_user_id} for thread_create, thread_publish, and reply_create. Use me if
the token allows. Optional here. Required for thread_create, reply_create, and
thread_publish.
Allowed values: text.

media_type

thread_create / reply_create: TEXT or IMAGE or VIDEO or CAROUSEL. Optional.
Allowed values: TEXT, IMAGE, VIDEO, and CAROUSEL.

text

Post/reply text. Official max 500 characters. Do not log. Optional.
Allowed values: text.

image_url

Public image URL Meta can fetch (thread_create). Optional.
Allowed values: text.

video_url

Public video URL Meta can fetch (thread_create). Optional.
Allowed values: text.

media_id

thread_get path {media_id}; insights_get path {media_id}. Optional here. Required for
thread_get and insights_get.
Allowed values: text.

reply_to_id

reply_create parent Threads media id (required). Optional here. Required for
reply_create.
Allowed values: text.

metric

insights_get query metric (views, likes, replies, reposts, quotes, clicks, shares, …).
Optional here. Required for insights_get.
Allowed values: text.

creation_id

thread_publish body creation_id, container id returned by thread_create. Official second
step (POST /{threads-user-id}/threads_publish). Wait ~30s after container create for
media. https://developers.facebook.com/docs/threads/posts/ Optional here. Required for
thread_publish.
Allowed values: text.

Output port: output

The node returns one object on this port. Success: status=ok, http_status, data
(container/media/insights JSON). Inbound webhook events (:listen) emit normalized event
data on output. Errors raise a workflow error for the error boundary event
(INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets
are redacted.

status

Exact 'ok' on HTTP 2xx. Optional.
Allowed values: ok.

http_status

Upstream status code. Optional.
Allowed values: a number.

data

Provider JSON (container id, media object, or insights). Do not log post text. Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Default operation when input.operation is blank. EXACT includes thread_publish (official
second publish step). Required.
Allowed values: thread_create, thread_publish, thread_get, reply_create, insights_get, and trigger.
Default: thread_create.

Threads user token

Threads access token (StudioQuack secret). Sent as Authorization: Bearer. Never log or
place on INPUT. Empty → no HTTP. Store this as a credential. Do not send it on the
input. Required.
Allowed values: a secret.

Timeout (seconds)

Per-request HTTP timeout. Positive number; =0 → 30. Example: 30. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 30.

Webhook Key

Webhook key. The engine uses this key to route an inbound webhook to this node.
Optional.
Allowed values: a webhook key.

Meta App Secret

Meta App Secret for constant-time X-Hub-Signature-256 HMAC-SHA256 verification. Never
logged. Store this as a credential. Do not send it on the input. Optional.
Allowed values: a secret.

Webhook Verify Token

Shared verify token checked during Meta GET hub.mode=subscribe handshake. Never logged.
Store this as a credential. Do not send it on the input. Optional.
Allowed values: a secret.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Success: status=ok,
http_status, data (container/media/insights JSON). Inbound webhook events (:listen) emit
normalized event data on output. Errors raise a workflow error for the error boundary
event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED);
secrets are redacted.
