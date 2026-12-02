DISCORD

What this node is for
Discord via the official Discord API v10. Base https://discord.com/api/v10. Discord . Discord
API v10.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://discord.com/api/v10. The node sends Bot token in the Authorization header, after Bot. A
successful call returns status ok, the HTTP status, and the provider body in data. Listen or
trigger operations wait for an incoming event instead of calling out. Incoming events are
signed. The node checks that signature before it accepts the event. The provider first sends a
challenge that this node answers.

Operations

send-message
The node sends POST /channels/channel_id/messages. Required: channel_id. Content type
application/json.

send-webhook
The node sends POST /webhooks/webhook_id/webhook_token. Required: webhook_id, webhook_token.
Content type application/json.

get-message
The node sends GET /channels/channel_id/messages/message_id. Required: channel_id, message_id.
Content type application/json.

list-messages
The node sends GET /channels/channel_id/messages. Required: channel_id. Content type
application/json.

delete-message
The node sends DELETE /channels/channel_id/messages/message_id. Required: channel_id,
message_id. Content type application/json.

add-reaction
The node sends PUT /channels/channel_id/messages/message_id/reactions/emoji/@me. Required:
channel_id, message_id, emoji. Content type application/json.

create-channel
The node sends POST /guilds/guild_id/channels. Required: guild_id, name. Content type
application/json.

get-channel
The node sends GET /channels/channel_id. Required: channel_id. Content type application/json.

list-channels
The node sends GET /guilds/guild_id/channels. Required: guild_id. Content type application/json.

update-channel
The node sends PATCH /channels/channel_id. Required: channel_id. Content type application/json.

delete-channel
The node sends DELETE /channels/channel_id. Required: channel_id. Content type application/json.

list-members
The node sends GET /guilds/guild_id/members. Required: guild_id. Content type application/json.

add-role
The node sends PUT /guilds/guild_id/members/user_id/roles/role_id. Required: guild_id, user_id,
role_id. Content type application/json.

remove-role
The node sends DELETE /guilds/guild_id/members/user_id/roles/role_id. Required: guild_id,
user_id, role_id. Content type application/json.

send-and-wait
Send & Wait. This waits for an incoming event and does not call out.

listen
Listen (Incoming). This waits for an incoming event and does not call out.

Input port: input
This port is required. Send one object.

operation
Which official call to run. Accepted values: send-message, send-webhook, get-message,
list-messages, delete-message, add-reaction, create-channel, get-channel, list-channels,
update-channel, delete-channel, list-members, add-role, remove-role, send-and-wait, listen.
Example: first verb.
Required. Text.
Allowed values: send-message (Send Message), send-webhook (Send Webhook), get-message (Get
Message), list-messages (List Messages), delete-message (Delete Message), add-reaction (Add
Reaction), create-channel (Create Channel), get-channel (Get Channel), list-channels (List
Channels), update-channel (Update Channel), delete-channel (Delete Channel), list-members (List
Members), add-role (Add Role), remove-role (Remove Role), send-and-wait (Send & Wait), listen
(Listen (Incoming)).

channel_id
Snowflake channel id. Purpose: operation input. Omit when unused. Required for send-message,
get-message, list-messages, delete-message, add-reaction, get-channel, update-channel,
delete-channel.
Optional. Text.

message_id
Snowflake message id. Purpose: operation input. Omit when unused. Required for get-message,
delete-message, add-reaction.
Optional. Text.

guild_id
Snowflake guild id. Purpose: operation input. Omit when unused. Required for create-channel,
list-channels, list-members, add-role, remove-role.
Optional. Text.

user_id
Snowflake user id for role ops. Purpose: operation input. Omit when unused. Required for
add-role, remove-role.
Optional. Text.

role_id
Snowflake role id. Purpose: operation input. Omit when unused. Required for add-role,
remove-role.
Optional. Text.

webhook_id
Incoming webhook id (send-webhook only). Purpose: operation input. Omit when unused. Required
for send-webhook.
Optional. Text.

webhook_token
Incoming webhook token. Treat as secret if supplied per invoke; prefer config. Purpose:
operation input. Omit when unused. Required for send-webhook.
Optional. Text.

content
Message text for send-message / send-webhook. Official Discord content (not a generic blob). Max
2000. Example: Hello. Used by send-message, send-webhook.
Optional. Text.

emoji
URL-encoded emoji for add-reaction (name:id or unicode). Purpose: operation input. Omit when
unused. Required for add-reaction.
Optional. Text.

embeds
Discord embed objects for send-message / send-webhook. Used by send-message, send-webhook.
Optional. A list.

sticker_ids
Sent with the call as sticker ids. Used by send-message.
Optional. A list.

message_reference
send-message reply reference {message_id, channel_id, guild_id, fail_if_not_exists}. Used by
send-message.
Optional. An object.

username
Sent with the call as username. Used by send-webhook.
Optional. Text.

avatar_url
Sent with the call as avatar url. Used by send-webhook.
Optional. Text.

around
Sent with the call as around. Used by list-messages.
Optional. Text.

before
Sent with the call as before. Used by list-messages.
Optional. Text.

after
Sent with the call as after. Used by list-messages, list-members.
Optional. Text.

limit
Sent with the call as limit. Used by list-messages, list-members.
Optional. A number.

name
Sent with the call as name. Required for create-channel.
Optional. Text.

type
Sent with the call as type. Used by create-channel.
Optional. Text.

parent_id
Sent with the call as parent id. Used by create-channel, update-channel.
Optional. Text.

topic
Sent with the call as topic. Used by create-channel, update-channel.
Optional. Text.

tts
send-message / send-webhook tts. Used by send-message, send-webhook.
Optional. Yes or no.

flags
send-message flags bitfield (e.g. 4096 suppress notifications). Used by send-message.
Optional. A number.

nonce
send-message nonce for idempotency. Used by send-message.
Optional. Text.

Output port: output
This port is required. You receive one object.

status
Present on HTTP success. Accepted values: ok.
Optional. Text.

http_status
Upstream HTTP status. Example: 200.
Optional. A number.

data
Parsed JSON body from the provider, or raw text if not JSON. Never contains secrets.
Optional. An object.

Settings

Operation
Default operation when INPUT omits operation. Accepted values: send-message, send-webhook,
get-message, list-messages, delete-message, add-reaction, create-channel, get-channel,
list-channels, update-channel, delete-channel, list-members, add-role, remove-role,
send-and-wait, listen.
Required. A choice.
Allowed values: send-message (Send Message), send-webhook (Send Webhook), get-message (Get
Message), list-messages (List Messages), delete-message (Delete Message), add-reaction (Add
Reaction), create-channel (Create Channel), get-channel (Get Channel), list-channels (List
Channels), update-channel (Update Channel), delete-channel (Delete Channel), list-members (List
Members), add-role (Add Role), remove-role (Remove Role), send-and-wait (Send & Wait), listen
(Listen (Incoming)).

Bot token
Discord bot token. Sent as Authorization: Bot . StudioQuack secret. Never a user/selfbot token.
Never log. Never put on INPUT. Store this as a secret. Do not send it on the input.
Required. A secret.

Timeout (seconds)
Connect+read timeout for each official HTTPS call. Positive integer. Default 25. 0/blank becomes
25.
Optional. A number.

Webhook Key
Identifies the incoming address for this node so an outside service can deliver events here. Use
it with a listen or trigger operation. Do not send this value on the input.
Optional. A webhook binding.
Shown when the operation is one of: send-and-wait, listen.

Application Public Key (Ed25519 Hex)
Discord Application Public Key (64-char hex) for Ed25519 verification of X-Signature-Ed25519 +
X-Signature-Timestamp on HTTP Interactions.
Optional. Text.
Shown when the operation is one of: send-and-wait, listen.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
