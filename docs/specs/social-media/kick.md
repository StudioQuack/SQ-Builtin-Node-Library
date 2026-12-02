Kick

What this node is for

Kick Public API v1 (+ v2 livestream list). Official Kick Public API via the engine. Base https://api.kick.com.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting access_token is sent as Authorization Bearer. The service address starts at https://api.kick.com. Paths /public/v1/users, /public/v1/channels, /public/v1/users/livestreams, /public/v2/livestreams, /public/v1/chat. GET /public/v1/livestreams is deprecated (Kick OpenAPI). Bearer access_token. Supports EventSub-style webhooks.

The calls you can run

user_get
User Get. Method GET. Path /public/v1/users. Query fields: id.

channel_get
Channel Get. Method GET. Path /public/v1/channels. Query fields: slug and broadcaster_user_id.

livestream_get
Livestream Get. Method GET. Path /public/v1/livestreams. Query fields: broadcaster_user_id.

livestream_user
Livestream User. Method GET. Path /public/v1/users/livestreams. The call requires user_id. Query fields: user_id.

livestream_list
Livestream List. Method GET. Path /public/v2/livestreams. Query fields: category_id, language_code, limit, and cursor.

chat_send
Chat Send. Method POST. Path /public/v1/chat. The call requires content. Body fields: content, broadcaster_user_id, and type.

trigger
Trigger (Incoming). This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put access_token here. Do not accept stream keys. Example: {"operation":"channel_get","slug":"example"}.

operation
When this is not empty, it overrides the setting. Accepted values: user_get, channel_get, livestream_get (deprecated GET /public/v1/livestreams), livestream_user, livestream_list, chat_send, trigger. trigger (incoming webhook) is configured on the node via webhook_key (the webhook key) for inbound webhooks (does not use the input port).
Optional.
Allowed values: user_get (User Get), channel_get (Channel Get), livestream_get (Livestream Get), livestream_user (Livestream User), livestream_list (Livestream List), chat_send (Chat Send), or trigger (Trigger (Incoming)). Default is user_get.

id
User id query for user_get. Official id.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

slug
Channel slug query for channel_get.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

broadcaster_user_id
Broadcaster user id for channel_get / livestream_get / chat_send.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

user_id
User id for livestream_user.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

category_id
Category filter for livestream_list.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

language_code
Language filter for livestream_list. Example: en.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

limit
Page size for livestream_list.
Optional.
Allowed values: a number. Default is 0.

cursor
Cursor for livestream_list.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

content
Chat message text for chat_send. Official content.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

type
Chat_send type. Typical: user, bot.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data. Never return stream.key or ingest URL even if the token has streamkey:read. Inbound webhook events () emit normalized event data on output. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Upstream status code.
Optional.
Allowed values: a number. Default is 0.

data
Provider JSON. Secrets never included.
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Default operation when input.operation is blank. livestream_get is Kick-deprecated; prefer livestream_user or livestream_list. Selecting trigger (incoming webhook) reveals webhook_key (the webhook key), does not use the input port, and The incoming webhook is delivered to this node.
Required.
Allowed values: user_get (User Get), channel_get (Channel Get), livestream_get (Livestream Get), livestream_user (Livestream User), livestream_list (Livestream List), chat_send (Chat Send), or trigger (Trigger (Incoming)). Default is channel_get.

Access token
Kick OAuth 2.1 access token. Sent as Authorization: Bearer. Never log or place on INPUT. Empty to no HTTP.
Required.
Allowed values: the secret value.

Timeout (seconds)
Per-request HTTP timeout. Positive number; <=0 to 25.
Optional.
Allowed values: a number. Default is 25.

Webhook Key
Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional. The form shows this when the operation is trigger.
Allowed values: a webhook key for this node. Leave it empty when you do not need it.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
