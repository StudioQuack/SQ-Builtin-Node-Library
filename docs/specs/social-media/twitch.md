Twitch

What this node is for

Official Twitch Helix API via the engine. Base https://api.twitch.tv/helix.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting access_token is sent as Authorization Bearer. The service address starts at https://api.twitch.tv/helix. Every call also sends Client-Id set to {client_id}. Operations: stream_get, user_get, clip_create, chat_send, trigger (EventSub webhooks). Failures are output.error.

The calls you can run

stream_get
Stream Get. Method GET. Path /streams. Query fields: user_id, user_login, game_id, type, first, and after.

user_get
User Get. Method GET. Path /users. Query fields: id and login.

clip_create
Clip Create. Method POST. Path /clips. The call requires broadcaster_id. Query fields: broadcaster_id and has_delay.

chat_send
Chat Send. Method POST. Path /chat/messages. The call requires broadcaster_id, sender_id, and message. Body fields: broadcaster_id, sender_id, and message.

trigger
Trigger (Incoming). This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. Per-operation fields. stream_get: user_id, user_login. user_get: id, login. clip_create: broadcaster_id. chat_send: broadcaster_id, sender_id, message. Do not put access_token here. Example: {"operation":"user_get","login":"twitch"}.

operation
When this is not empty, it overrides the setting. Accepted values: 'stream_get', 'user_get', 'clip_create', 'chat_send', 'trigger'. trigger (incoming webhook) is configured on the node via webhook_key (the webhook key) for inbound webhooks (does not use the input port). Example: 'user_get'.
Optional.
Allowed values: stream_get (Stream Get), user_get (User Get), clip_create (Clip Create), chat_send (Chat Send), or trigger (Trigger (Incoming)). Default is stream_get.

user_id
Helix user_id query for stream_get. Repeatable on Helix; this node sends one string. Example: '141981764'.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

user_login
Helix user_login query for stream_get. Example: 'twitchdev'.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

id
Helix user id query for user_get. Combined with login, Helix max 100. Example: '141981764'.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

login
Helix login query for user_get. Omit id and login to token user (user access token). Example: 'twitchdev'.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

broadcaster_id
Twitch user id of the broadcaster. Required on clip_create and chat_send. Example: 141981764.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

sender_id
Twitch user id of the sender (must match the token user). Required on chat_send.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

message
Chat text. Required on chat_send. Max 500 characters.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

game_id
Query-string parameter game_id for operation: stream_get.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

type
Query-string parameter type for operation: stream_get.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

first
Query-string parameter first for operation: stream_get.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

after
Query-string parameter after for operation: stream_get.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

has_delay
Clip_create query. true adds a delay so the clip captures the moment the broadcaster clicks. Default false. https://dev.twitch.tv/docs/api/reference/create-clip
Optional.
Allowed values: yes or no. Leave it empty when you do not need it.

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
Parsed Helix JSON (data array, clip edit_url, chat is_sent).
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Official Helix verb. Accepted values: stream_get, user_get, clip_create, chat_send, trigger. Default user_get. Selecting trigger (incoming webhook) reveals webhook_key (the webhook key), does not use the input port, and The incoming webhook is delivered to this node.
Required.
Allowed values: stream_get (Stream Get), user_get (User Get), clip_create (Clip Create), chat_send (Chat Send), or trigger (Trigger (Incoming)). Default is user_get.

Access token
Twitch user or app OAuth access token. Sent as Authorization: Bearer (StudioQuack secret). Never on INPUT, never logged. Empty to error. Chat send needs a user token with user:write:chat.
Required.
Allowed values: the secret value.

Client ID
Twitch application Client-Id. Required by Helix on every call; sent as header Client-Id via extra headers. Not a secret.
Required.
Allowed values: any text.

Timeout (seconds)
Connect + read timeout. Default 25. Floor 1. Keep at or below the daemon invoke budget.
Optional.
Allowed values: a number. Default is 25.

Webhook Key
Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional. The form shows this when the operation is trigger.
Allowed values: a webhook key for this node. Leave it empty when you do not need it.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
