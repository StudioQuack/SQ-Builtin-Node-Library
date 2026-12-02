DISCORD

What this node is for
Discord via the official Discord API v10. Base https://discord.com/api/v10.

How it works
Docs: https://discord.com/developers/docs/reference. Canonical messaging node;
social-media.md is discovery only, same folder nodes/discord. Incoming webhooks are
send-only (send-webhook). Supports Discord HTTP Interactions webhooks (Gateway
WebSockets are not opened). Privileged intents required for list-members. No user-token
selfbots. this node (api_spec.json). OUTPUT is {status,http_status,data}. Failures raise
a BPMN error. Inbound webhooks: selecting the :listen operation (listen) via webhook_key
($webhookKeyRef) + provider signing/verification config (public_key) blocks the canvas
INPUT port and compiles as a webhook-triggered Message Start (or binds to any Activity's
MESSAGE Boundary Event); selecting the :send_and_wait operation (send-and-wait) performs
the outbound send and waits on correlationKey for the matching inbound webhook reply.
The usual host is https://discord.com/api/v10. The bot_token setting is sent in the
Authorization header with the prefix Bot. If timeout_seconds is empty, the call waits 25
seconds. Each operation does one call. The public Discord create-message method is POST
/channels/{channel_id}/messages with a bot token. This node sends the token in the
Authorization header with the Bot prefix, and it also exposes the other operations
listed here.

send-message
Sends POST https://discord.com/api/v10/channels/{channel_id}/messages. This call needs
channel_id.

send-webhook
Sends POST https://discord.com/api/v10/webhooks/{webhook_id}/{webhook_token}. This call
needs webhook_id, webhook_token.

get-message
Sends GET https://discord.com/api/v10/channels/{channel_id}/messages/{message_id}. This
call needs channel_id, message_id.

list-messages
Sends GET https://discord.com/api/v10/channels/{channel_id}/messages. This call needs
channel_id.

delete-message
Sends DELETE https://discord.com/api/v10/channels/{channel_id}/messages/{message_id}.
This call needs channel_id, message_id.

add-reaction
Sends PUT
https://discord.com/api/v10/channels/{channel_id}/messages/{message_id}/reactions/{emoji}/@me.
This call needs channel_id, message_id, emoji.

create-channel
Sends POST https://discord.com/api/v10/guilds/{guild_id}/channels. This call needs
guild_id, name.

get-channel
Sends GET https://discord.com/api/v10/channels/{channel_id}. This call needs channel_id.

list-channels
Sends GET https://discord.com/api/v10/guilds/{guild_id}/channels. This call needs
guild_id.

update-channel
Sends PATCH https://discord.com/api/v10/channels/{channel_id}. This call needs
channel_id.

delete-channel
Sends DELETE https://discord.com/api/v10/channels/{channel_id}. This call needs
channel_id.

list-members
Sends GET https://discord.com/api/v10/guilds/{guild_id}/members. This call needs
guild_id.

add-role
Sends PUT
https://discord.com/api/v10/guilds/{guild_id}/members/{user_id}/roles/{role_id}. This
call needs guild_id, user_id, role_id.

remove-role
Sends DELETE
https://discord.com/api/v10/guilds/{guild_id}/members/{user_id}/roles/{role_id}. This
call needs guild_id, user_id, role_id.

send-and-wait
send-and-wait waits for an inbound event. It does not send an outbound HTTP call. Use it
when the workflow should start or resume from that event.

listen
listen waits for an inbound event. It does not send an outbound HTTP call. Use it when
the workflow should start or resume from that event.

Input port: input
This port is required. One Discord operation. Set operation plus the fields that
operation needs. Do not put secrets on this port. Example: {"operation":"send-message"}.

operation
Which official call to run. EXACT values: send-message, send-webhook, get-message,
list-messages, delete-message, add-reaction, create-channel, get-channel, list-channels,
update-channel, delete-channel, list-members, add-role, remove-role, send-and-wait,
listen. listen (:listen role) is configured on the node via webhook_key ($webhookKeyRef)
for inbound webhooks (blocks the canvas INPUT port); send-and-wait (:send_and_wait role)
sends the outbound message and waits on correlationKey for the matching inbound webhook
reply. Example: first verb.
This field is required. The default is send-message.
Allowed values: any text.

channel_id
Snowflake channel id. Purpose: operation input. Omit when unused.
This field is optional.
Allowed values: any text.

message_id
Snowflake message id. Purpose: operation input. Omit when unused.
This field is optional.
Allowed values: any text.

guild_id
Snowflake guild id. Purpose: operation input. Omit when unused.
This field is optional.
Allowed values: any text.

user_id
Snowflake user id for role ops. Purpose: operation input. Omit when unused.
This field is optional.
Allowed values: any text.

role_id
Snowflake role id. Purpose: operation input. Omit when unused.
This field is optional.
Allowed values: any text.

webhook_id
Incoming webhook id (send-webhook only). Purpose: operation input. Omit when unused.
This field is optional.
Allowed values: any text.

webhook_token
Incoming webhook token. Treat as secret if supplied per invoke; prefer config. Purpose:
operation input. Omit when unused.
This field is optional.
Allowed values: any text.

content
Message text for send-message / send-webhook. Official Discord content (not a generic
blob). Max 2000. Example: Hello.
This field is optional.
Allowed values: any text.

emoji
URL-encoded emoji for add-reaction (name:id or unicode). Purpose: operation input. Omit
when unused.
This field is optional.
Allowed values: any text.

embeds
Discord embed objects for send-message / send-webhook.
This field is optional. The default is an empty list.
Allowed values: a list.

sticker_ids
Request-body parameter sticker_ids for operation: send-message.
This field is optional.
Allowed values: a list.

message_reference
send-message reply reference {message_id, channel_id, guild_id, fail_if_not_exists}.
This field is optional. The default is an empty object.
Allowed values: an object.

username
Request-body parameter username for operation: send-webhook.
This field is optional.
Allowed values: any text.

avatar_url
Request-body parameter avatar_url for operation: send-webhook.
This field is optional.
Allowed values: any text.

around
Query-string parameter around for operation: list-messages.
This field is optional.
Allowed values: any text.

before
Query-string parameter before for operation: list-messages.
This field is optional.
Allowed values: any text.

after
Query-string parameter after for operations: list-messages, list-members.
This field is optional.
Allowed values: any text.

limit
Query-string parameter limit for operations: list-messages, list-members.
This field is optional.
Allowed values: a number.

name
Request-body parameter name for operations: create-channel, update-channel. Required by:
create-channel.
This field is optional.
Allowed values: any text.

type
Request-body parameter type for operation: create-channel.
This field is optional.
Allowed values: any text.

parent_id
Request-body parameter parent_id for operations: create-channel, update-channel.
This field is optional.
Allowed values: any text.

topic
Request-body parameter topic for operations: create-channel, update-channel.
This field is optional.
Allowed values: any text.

tts
send-message / send-webhook tts.
This field is optional. The default is false.
Allowed values: yes or no.

flags
send-message flags bitfield (e.g. 4096 suppress notifications).
This field is optional. The default is 0.
Allowed values: a number.

nonce
send-message nonce for idempotency.
This field is optional.
Allowed values: any text.

Output port: output
This port is required. Result object. Success: {status:'ok', http_status, data}. Inbound
webhook events (:listen) and matched webhook replies (:send_and_wait) emit normalized
event data on output. Secrets never appear. Errors raise a BPMN error for the error
boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_status, REQUEST_FAILED);
secrets are redacted.

status
Present on HTTP success. EXACT: ok.
This field is optional.
Allowed values: any text.

http_status
Upstream HTTP status. Example: 200.
This field is optional. The default is 0.
Allowed values: a number.

data
Parsed JSON body from the provider, or raw text if not JSON. Never contains secrets.
This field is optional. The default is an empty object.
Allowed values: an object.

Settings

Operation
Default operation when INPUT omits operation. EXACT: send-message, send-webhook,
get-message, list-messages, delete-message, add-reaction, create-channel, get-channel,
list-channels, update-channel, delete-channel, list-members, add-role, remove-role,
send-and-wait, listen. Selecting listen (:listen role) reveals webhook_key
($webhookKeyRef) and provider verification fields (public_key), blocks the canvas INPUT
port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary
Event; selecting send-and-wait (:send_and_wait role) reveals the same webhook fields,
sends the outbound message, and waits on correlationKey for the matching inbound webhook
reply.
This setting is required. The default is send-message.
Allowed values: send-message (Send Message), send-webhook (Send Webhook), get-message
(Get Message), list-messages (List Messages), delete-message (Delete Message),
add-reaction (Add Reaction), create-channel (Create Channel), get-channel (Get Channel),
list-channels (List Channels), update-channel (Update Channel), delete-channel (Delete
Channel), list-members (List Members), add-role (Add Role), remove-role (Remove Role),
send-and-wait (Send & Wait), or listen (Listen (Incoming)), which waits for an inbound
event.

Bot token
Stored name: bot_token. Discord bot token. Sent as Authorization: Bot <token>.
StudioQuack secret. Never a user/selfbot token. Never log. Never put on INPUT.
This setting is required.
Allowed values: a secret value.

Timeout (seconds)
Stored name: timeout_seconds. Connect+read timeout for each official HTTPS call.
Positive integer. Default 25. 0/blank → 25.
This setting is optional. The default is 25.
Allowed values: a number.

Webhook Key
Stored name: webhook_key. Engine Webhook API Key binding ($webhookKeyRef) routing
inbound HTTP webhooks to this node. Keep it as a secret. Do not put it on the input.
This setting is optional.
Allowed values: a webhook key from this product.

Application Public Key (Ed25519 Hex)
Stored name: public_key. Discord Application Public Key (64-char hex) for Ed25519
verification of X-Signature-Ed25519 + X-Signature-Timestamp on HTTP Interactions.
This setting is optional.
Allowed values: any text.

When the call fails
When the call fails, read the output and the run error. A success includes status. The
vendor body is in data when the call succeeds. Check every required setting, every
required input field, the host, and the credential. A rate limit or an HTTP error from
the vendor stops the call. The error text should not contain the secret.
