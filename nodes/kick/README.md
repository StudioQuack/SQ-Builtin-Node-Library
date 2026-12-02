KICK

What this node is for

This node reads Kick users, channels, and livestreams, and it can send a chat message. Chat send uses Kick's public chat API and needs a token that is allowed to write chat. Inbound webhooks: selecting the :listen operation (trigger) via webhook_key (the webhook key) hides the input port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

The node calls https://api.kick.com. The access token in settings is sent as a Bearer authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port. Listen operations do not call the provider. An incoming webhook starts the workflow, and the event is on the output port.

user_get
Sends GET https://api.kick.com/public/v1/users. No input field is required beyond the settings.

channel_get
Sends GET https://api.kick.com/public/v1/channels. No input field is required beyond the settings.

livestream_get
Sends GET https://api.kick.com/public/v1/livestreams. No input field is required beyond the settings.

livestream_user
Sends GET https://api.kick.com/public/v1/users/livestreams. You must send user_id.

livestream_list
Sends GET https://api.kick.com/public/v2/livestreams. No input field is required beyond the settings.

chat_send
Sends POST https://api.kick.com/public/v1/chat. You must send content.

trigger
Incoming webhook. The node does not call the provider. Set the webhook key and the provider secret in settings. The event arrives on the output port.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put access_token here. Do not accept stream keys. Example: {"operation":"channel_get","slug":"example"}.

operation
Overrides config operation when non-blank. EXACT: user_get or channel_get or livestream_get (deprecated GET /public/v1/livestreams) or livestream_user or livestream_list or chat_send or trigger. trigger (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (hides the input port).
Optional. Text.
Allowed values: user_get (User Get), channel_get (Channel Get), livestream_get (Livestream Get), livestream_user (Livestream User), livestream_list (Livestream List), chat_send (Chat Send), or trigger (Trigger (Incoming)).

id
User id query for user_get. Official id.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

slug
Channel slug query for channel_get.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

broadcaster_user_id
Broadcaster user id for channel_get / livestream_get / chat_send.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

user_id
User id for livestream_user.
Optional. Text. Required when you run livestream_user.
Allowed values: Text this field accepts. Leave it empty to omit it.

category_id
Category filter for livestream_list.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

language_code
Language filter for livestream_list. Example: en.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

limit
Page size for livestream_list.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

cursor
Cursor for livestream_list.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

content
Chat message text for chat_send. Official content.
Optional. Text. Required when you run chat_send.
Allowed values: Text this field accepts. Leave it empty to omit it.

type
chat_send type. Typical: user or bot.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data. Never return stream.key or ingest URL even if the token has streamkey:read. Inbound webhook events (:listen) emit normalized event data on output. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

http_status
Upstream status code.
Present when the result includes it. Number.
Allowed values: A number.

data
Provider JSON. Secrets never included.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Default operation when input.operation is blank. livestream_get is Kick-deprecated; prefer livestream_user or livestream_list. Selecting trigger (:listen role) reveals webhook_key (the webhook key), hides the input port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required. Choice. Default is channel_get.
Allowed values: user_get (User Get), channel_get (Channel Get), livestream_get (Livestream Get), livestream_user (Livestream User), livestream_list (Livestream List), chat_send (Chat Send), or trigger (Trigger (Incoming)).

Access token
Stored as access_token. Kick OAuth 2.1 access token. Sent as Authorization: Bearer. Never log or place on input. Empty then no HTTP. Store this as a secret. Keep it off the input.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 then 25.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

Webhook Key
Stored as webhook_key. Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional. Webhook key.
Allowed values: The webhook key issued for this node.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
