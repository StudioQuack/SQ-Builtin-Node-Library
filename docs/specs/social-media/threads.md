Threads

What this node is for

Threads, API v1.0 posts, replies, insights. Official Threads API v1.0 on https://graph.threads.net/v1.0 (graph.threads.com is an equivalent host; not Facebook Graph). Two-step publish: container create then threads_publish (https://developers.facebook.com/docs/threads/posts/).

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting threads_user_token is sent as Authorization Bearer. The service address starts at https://graph.threads.net/v1.0. Profile cap 250 published posts / 24 h. Do not scrape threads.net. Customer owns the Meta Threads app. Meta documents text of at most 500 characters and 250 API-published posts in a rolling 24 hours. This node calls graph.threads.net. Meta also accepts graph.threads.com.

The calls you can run

thread_create
Thread Create. Method POST. Path /{threads_user_id}/threads. The call requires threads_user_id. Body fields: media_type, text, image_url, and video_url.

thread_publish
Thread Publish. Method POST. Path /{threads_user_id}/threads_publish. The call requires threads_user_id and creation_id. Body fields: creation_id.

thread_get
Thread Get. Method GET. Path /{media_id}. The call requires media_id.

reply_create
Reply Create. Method POST. Path /{threads_user_id}/threads. The call requires threads_user_id and reply_to_id. Body fields: media_type, text, and reply_to_id.

insights_get
Insights Get. Method GET. Path /{media_id}/insights. The call requires media_id and metric. Query fields: metric.

trigger
Trigger (Incoming). This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put threads_user_token here. Example: {"operation":"thread_create","threads_user_id":"123","media_type":"TEXT","text":"Hello"}.

operation
When this is not empty, it overrides the setting. Accepted values: thread_create, thread_publish, thread_get, reply_create, insights_get, trigger. trigger (incoming webhook) is configured on the node via webhook_key (the webhook key) for inbound webhooks (does not use the input port).
Optional.
Allowed values: thread_create (Thread Create), thread_publish (Thread Publish), thread_get (Thread Get), reply_create (Reply Create), insights_get (Insights Get), or trigger (Trigger (Incoming)). Default is thread_create.

threads_user_id
Path {threads_user_id} for thread_create, thread_publish, and reply_create. Use me if the token allows.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

media_type
Thread_create / reply_create: TEXT, IMAGE, VIDEO, CAROUSEL.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

text
Post/reply text. Official max 500 characters. Do not log.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

image_url
Public image URL Meta can fetch (thread_create).
Optional.
Allowed values: any text. Leave it empty when you do not need it.

video_url
Public video URL Meta can fetch (thread_create).
Optional.
Allowed values: any text. Leave it empty when you do not need it.

media_id
Thread_get path {media_id}; insights_get path {media_id}.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

reply_to_id
Reply_create parent Threads media id (required).
Optional.
Allowed values: any text. Leave it empty when you do not need it.

metric
Insights_get query metric (views, likes, replies, reposts, quotes, clicks, shares, …).
Optional.
Allowed values: any text. Leave it empty when you do not need it.

creation_id
Thread_publish body creation_id, container id returned by thread_create. Official second step (POST /{threads-user-id}/threads_publish). Wait ~30s after container create for media. Docs: https://developers.facebook.com/docs/threads/posts/
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (container/media/insights JSON). Inbound webhook events () emit normalized event data on output. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Upstream status code.
Optional.
Allowed values: a number. Default is 0.

data
Provider JSON (container id, media object, or insights). Do not log post text.
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Default operation when input.operation is blank. Accepted includes thread_publish (official second publish step). Selecting trigger (incoming webhook) reveals webhook_key (the webhook key) and provider verification fields (app_secret, verify_token), does not use the input port, and The incoming webhook is delivered to this node.
Required.
Allowed values: thread_create (Thread Create), thread_publish (Thread Publish), thread_get (Thread Get), reply_create (Reply Create), insights_get (Insights Get), or trigger (Trigger (Incoming)). Default is thread_create.

Threads user token
Threads access token (StudioQuack secret). Sent as Authorization: Bearer. Never log or place on INPUT. Empty to no HTTP.
Required.
Allowed values: the secret value.

Timeout (seconds)
Per-request HTTP timeout. Positive number; <=0 to 30. Example: 30.
Optional.
Allowed values: a number. Default is 30.

Webhook Key
Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional. The form shows this when the operation is trigger.
Allowed values: a webhook key for this node. Leave it empty when you do not need it.

Meta App Secret
Meta App Secret for constant-time X-Hub-Signature-256 HMAC-SHA256 verification. Never logged.
Optional. The form shows this when the operation is trigger.
Allowed values: the secret value. Leave it empty when you do not need it.

Webhook Verify Token
Shared verify token checked during Meta GET hub.mode=subscribe handshake. Never logged.
Optional. The form shows this when the operation is trigger.
Allowed values: the secret value. Leave it empty when you do not need it.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
