Rocket.Chat

What this node is for

Rocket.Chat via the official Rocket.Chat REST API. Host is customer-supplied (config host). And Every authenticated call sends X-Auth-Token (auth_token) plus X-User-Id ({user_id} extraHeader). This node (the operation list). OUTPUT is {status,http_status,data} or {error}. Inbound webhooks: selecting the :listen operation (listen) via webhook_key (the webhook key) + provider signing/verification config (webhook_secret, webhook_header_name) blocks the canvas INPUT port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The node sends the auth_token setting in the X-Auth-Token header. The node also sends these headers: X-User-Id set to {user_id}.

Rocket.Chat documents X-Auth-Token and X-User-Id on each request. Posting a message needs a channel or a room and the text.

Operations

post-message

Sends POST to {host}/api/v1/chat.postMessage. Required input: channel. Body fields: channel, text, alias. Body format: application/json.

send-dm

Sends POST to {host}/api/v1/chat.postMessage. Required input: roomId, text. Body fields: roomId, text. Body format: application/json.

list-channels

Sends GET to {host}/api/v1/channels.list. Query fields: count, offset. Body format: application/json.

listen

This operation does not send an HTTP request. An inbound message starts the workflow, and the input port is not used for that call.

Input port: input

This port is required. Send one object. One Rocket.Chat operation. Set operation plus the fields that operation needs. Do not put secrets on this port. Example: {"operation":"post-message"}.

operation
Which official call to run. listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port). Example: first verb.
Required.
Allowed values: post-message, send-dm, list-channels, or listen.

channel
Channel name or channel. Purpose: operation input. Omit when unused.
Optional.
Allowed values: text.

roomId
DM / room id for send-dm. Purpose: operation input. Omit when unused.
Optional.
Allowed values: text.

text
Message text. Purpose: operation input. Omit when unused.
Optional.
Allowed values: text.

alias
Request-body parameter alias for operation: post-message.
Optional.
Allowed values: text.

count
Query-string parameter count for operation: list-channels.
Optional.
Allowed values: a number.

offset
Query-string parameter offset for operation: list-channels.
Optional.
Allowed values: a number.

Output port: output

You receive one object on this port when the node finishes. Result object. Success: {status:'ok', http_status, data}. Inbound webhook events (:listen) emit normalized event data on output. Secrets never appear. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
Present on HTTP success.
Optional.
Allowed values: ok.

http_status
Upstream HTTP status. Example: 200.
Optional.
Allowed values: a number.

data
Parsed JSON body from the provider, or raw text if not JSON. Never contains secrets.
Optional.
Allowed values: an object.

Settings

Operation
Default operation when INPUT omits operation. Selecting listen (:listen role) reveals webhook_key (the webhook key) and provider verification fields (webhook_secret, webhook_header_name), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required.
Default: post-message.
Allowed values: post-message:Post Message, send-dm:Send DM, list-channels:List Channels, or listen:Listen (Incoming):listen.

Auth token
Rocket.Chat personal auth token (X-Auth-Token). StudioQuack secret. Pair with user_id. Never log. Never put on INPUT.
Required.
Allowed values: a secret. Do not put this value on the input port.

host
Rocket.Chat host (no scheme).
Required.
Allowed values: text.

user_id
Rocket.Chat user id sent as header X-User-Id on every authenticated call (with X-Auth-Token). Required. Never put the auth token on INPUT.
Required.
Allowed values: text.

Timeout (seconds)
Connect+read timeout for each official HTTPS call. Positive integer. Default 25. 0/blank becomes 25.
Optional.
Default: 25.
Allowed values: a number.

Webhook Key
Engine Node-scoped API Key binding (the webhook key) routing inbound HTTP webhooks to this node via full URL key (./runtime/message-events/) or X-SQ-WEBHOOK-KEY header (verified alongside the provider's secret header).
Optional.
Allowed values: a webhook key for this environment.

Outgoing Webhook Token
Provider webhook secret verified in constant time against inbound header X-RocketChat-Livechat-Token. Never logged.
Optional.
Allowed values: a secret. Do not put this value on the input port.

Webhook Auth Header Name
HTTP header name carrying the provider webhook secret (default: X-RocketChat-Livechat-Token).
Optional.
Default: X-RocketChat-Livechat-Token.
Allowed values: text.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
