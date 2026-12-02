TWITCH

What this node is for

Base https://api.twitch.tv/helix. Operations: stream_get, user_get, clip_create,
chat_send, trigger (EventSub webhooks). Auth secret access_token is instance config only
(never on INPUT, never logged). extraHeaders send required Client-Id: {client_id}.
Failures are output.error. Official API only. https://dev.twitch.tv/docs/api/

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://api.twitch.tv/helix. The Access token setting is sent as an
Authorization Bearer token. On success the output has status ok, the HTTP status, and
data with the parsed body. Leave optional fields blank when you are not using them. Keep
credentials in the settings. Every call also sends Client-Id set from {client_id}. A
listen or trigger operation does not call the vendor. The input port is not used. Set
the webhook key. The event starts a message event.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

stream_get

GET https://api.twitch.tv/helix/streams. No input field is marked required. Query
fields: user_id, user_login, game_id, type, first, and after.

user_get

GET https://api.twitch.tv/helix/users. No input field is marked required. Query fields:
id and login.

clip_create

POST https://api.twitch.tv/helix/clips. Requires broadcaster_id. Query fields:
broadcaster_id and has_delay.

chat_send

POST https://api.twitch.tv/helix/chat/messages. Requires broadcaster_id, sender_id, and
message. Body fields: broadcaster_id, sender_id, and message.

trigger

This choice does not call the vendor. It receives an inbound webhook and the workflow
starts from a message event. The input port is not used on that path. Set the webhook
key so the engine can route the call.

Input port: input

This port is required. Send one object. Do not put secrets on this port. Per-operation
fields. stream_get: user_id, user_login. user_get: id, login. clip_create:
broadcaster_id. chat_send: broadcaster_id, sender_id, message. Do not put access_token
here. Example: {"operation":"user_get","login":"twitch"}.

operation

Overrides config operation when non-blank. Accepted values: 'stream_get' or 'user_get'
or 'clip_create' or 'chat_send' or 'trigger'. Example: 'user_get'. Optional.
Allowed values: stream_get, user_get, clip_create, chat_send, and trigger.

user_id

Helix user_id query for stream_get. Repeatable on Helix; this node sends one string.
Example: '141981764'. Optional.
Allowed values: text.

user_login

Helix user_login query for stream_get. Example: 'twitchdev'. Optional.
Allowed values: text.

id

Helix user id query for user_get. Combined with login, Helix max 100. Example:
'141981764'. Optional.
Allowed values: text.

login

Helix login query for user_get. Omit id and login → token user (user access token).
Example: 'twitchdev'. Optional.
Allowed values: text.

broadcaster_id

Twitch user id of the broadcaster. Required on clip_create and chat_send. Example:
141981764. Optional here. Required for clip_create and chat_send.
Allowed values: text.

sender_id

Twitch user id of the sender (must match the token user). Required on chat_send.
Optional here. Required for chat_send.
Allowed values: text.

message

Chat text. Required on chat_send. Max 500 characters. Optional here. Required for
chat_send.
Allowed values: text.

game_id

Game id. Stream_get can send it as a query parameter. Optional.
Allowed values: text.

type

Type. Stream_get can send it as a query parameter. Optional.
Allowed values: text.

first

First. Stream_get can send it as a query parameter. Optional.
Allowed values: text.

after

After. Stream_get can send it as a query parameter. Optional.
Allowed values: text.

has_delay

clip_create query. true adds a delay so the clip captures the moment the broadcaster
clicks. Default false. https://dev.twitch.tv/docs/api/reference/ Optional.
Allowed values: true or false.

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

Parsed Helix JSON (data array, clip edit_url, chat is_sent). Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Official Helix verb. Accepted values: stream_get or user_get or clip_create or chat_send
or trigger. Default user_get. Required.
Allowed values: stream_get, user_get, clip_create, chat_send, and trigger.
Default: user_get.

Access token

Twitch user or app OAuth access token. Sent as Authorization: Bearer (StudioQuack
secret). Never on INPUT, never logged. Empty → error. Chat send needs a user token with
user:write:chat. Store this as a credential. Do not send it on the input. Required.
Allowed values: a secret.

Client ID

Twitch application Client-Id. Required by Helix on every call; sent as header Client-Id
via extraHeaders. Not a secret.
Allowed values: text.

Timeout (seconds)

Connect + read timeout. Default 25. Floor 1. Keep at or below the daemon invoke budget.
Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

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
