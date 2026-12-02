MATTERMOST

What this node is for

Use Mattermost for Mattermost REST API v4. Mattermost via the official Mattermost REST API v4.

How it works

Base https://. Customer-hosted. The node sends access_token on the Authorization header, using
the prefix Bearer. You set the service address on the node. The catalog leaves the host blank or
fills it from settings. Choose the operation in settings, or send operation on the input to
override it for one run. Fill the fields that operation needs. Secrets stay in settings. Do not
put them on the input. The listen operation is different. The node waits for the vendor to call
in, and that callback starts the workflow. Set the webhook key for that mode.

Operations

create-channel
The call is POST {host}/api/v4/channels. Required on this operation: team_id, name,
display_name, type. Body fields: team_id, name, display_name, type.

add-channel-member
The call is POST {host}/api/v4/channels/{channel_id}/members. Required on this operation:
channel_id, user_id. Body fields: user_id.

delete-channel
The call is DELETE {host}/api/v4/channels/{channel_id}. Required on this operation: channel_id.

restore-channel
The call is POST {host}/api/v4/channels/{channel_id}/restore. Required on this operation:
channel_id.

search-channel
The call is POST {host}/api/v4/channels/search. Required on this operation: term. Body fields:
term, team_id.

get-channel-stats
The call is GET {host}/api/v4/channels/{channel_id}/stats. Required on this operation:
channel_id.

list-channel-members
The call is GET {host}/api/v4/channels/{channel_id}/members. Required on this operation:
channel_id.

post-message
The call is POST {host}/api/v4/posts. Required on this operation: channel_id. Body fields:
channel_id, message, root_id.

post-ephemeral
The call is POST {host}/api/v4/posts/ephemeral. This operation does not mark an extra required
field beyond the credential and the operation name. Body fields: user_id, post.

delete-post
The call is DELETE {host}/api/v4/posts/{post_id}. Required on this operation: post_id.

add-reaction
The call is POST {host}/api/v4/reactions. Required on this operation: user_id, post_id,
emoji_name. Body fields: user_id, post_id, emoji_name.

remove-reaction
The call is DELETE {host}/api/v4/users/{user_id}/posts/{post_id}/reactions/{emoji_name}.
Required on this operation: user_id, post_id, emoji_name.

list-reactions
The call is GET {host}/api/v4/posts/{post_id}/reactions. Required on this operation: post_id.

create-user
The call is POST {host}/api/v4/users. Required on this operation: email, username. Body fields:
email, username, password.

deactivate-user
The call is DELETE {host}/api/v4/users/{user_id}. Required on this operation: user_id.

list-users
The call is GET {host}/api/v4/users. This operation does not mark an extra required field beyond
the credential and the operation name. Query fields: page, per_page.

get-user-by-email
The call is GET {host}/api/v4/users/email/{email}. Required on this operation: email.

get-user
The call is GET {host}/api/v4/users/{user_id}. Required on this operation: user_id.

invite-user
The call is POST {host}/api/v4/teams/{team_id}/invite/email. Required on this operation:
team_id. Body fields: emails.

listen
This operation waits for an inbound webhook. It does not send an outbound request. Put the
webhook key in settings so the callback is routed to this node. The input port is not what
starts the run.

Input port: input

This port is required. Send one object. One Mattermost operation. Set operation plus the fields
that operation needs. Do not put secrets on this port. File payloads are type file. Example:
{"operation":"create-channel"}.

operation
Which official call to run. Accepted values: create-channel or add-channel-member or
delete-channel or restore-channel or search-channel or get-channel-stats or list-channel-members
or post-message or post-ephemeral or delete-post or add-reaction or remove-reaction or
list-reactions or create-user or deactivate-user or list-users or get-user-by-email or get-user
or invite-user or listen. listen (:listen role) is configured on the node via webhook_key (the
webhook key) for inbound webhooks (blocks the canvas input port). Example: first verb.
Required. Text. The stored default is create-channel.
Allowed values: create-channel or add-channel-member or delete-channel or restore-channel or
search-channel or get-channel-stats or list-channel-members or post-message or post-ephemeral or
delete-post or add-reaction or remove-reaction or list-reactions or create-user or
deactivate-user or list-users or get-user-by-email or get-user or invite-user or listen.

channel_id
Channel id for members/stats/post-message/list. Official channel_id.
Optional. Text.
Allowed values: text, as described above.

post_id
Post id for delete-post / reactions.
Optional. Text.
Allowed values: text, as described above.

user_id
User id for add-channel-member / post-ephemeral / reactions / deactivate / get-user.
Optional. Text.
Allowed values: text, as described above.

team_id
Team id for create-channel / search-channel / invite-user.
Optional. Text.
Allowed values: text, as described above.

message
Post text for post-message. Official message.
Optional. Text.
Allowed values: text, as described above.

email
User email: required by create-user; path value for get-user-by-email. Example:
jdoe@example.com.
Optional. Text.
Allowed values: text, as described above.

name
Channel URL handle, required by create-channel (lowercase letters, digits, dashes). Example:
town-square-2.
Optional. Text.
Allowed values: text, as described above.

display_name
Channel display name, required by create-channel. Example: Release Planning.
Optional. Text.
Allowed values: text, as described above.

type
Channel type, required by create-channel. Accepted values: O (public) or P (private). Example:
O.
Optional. Text.
Allowed values: O (public) or P (private).

term
Search term, required by search-channel (matches channel name/display name). Example: release.
Optional. Text.
Allowed values: text, as described above.

root_id
Thread root post id for post-message. Official root_id.
Optional. Text.
Allowed values: text, as described above.

post
Ephemeral post object {channel_id, message} for post-ephemeral.
Optional. An object.
Allowed values: an object, as described above.

emoji_name
Emoji name without colons, required by add-reaction / remove-reaction. Example: +1.
Optional. Text.
Allowed values: text, as described above.

username
Unique username, required by create-user. Example: jdoe.
Optional. Text.
Allowed values: text, as described above.

password
Initial password for create-user (required unless the user signs in via SSO/auth_service). Never
log. Example: <set-at-runtime>.
Optional. Text.
Allowed values: text, as described above.

page
list-users page.
Optional. A number.
Allowed values: a number, as described above.

per_page
list-users page size.
Optional. A number.
Allowed values: a number, as described above.

emails
Invite emails for invite-user.
Optional. A list.
Allowed values: a list, as described above.

Output port: output

You receive one object on this port. Result object. Success: {status:'ok', http_status, data}.
Inbound webhook events (:listen) emit normalized event data on output. Secrets never appear. A
failed call raises an error the workflow can catch on an error boundary.

status
Present on HTTP success. Accepted values: ok.
Optional. Text.
Allowed values: ok.

http_status
Upstream HTTP status. Example: 200.
Optional. A number.
Allowed values: a number, as described above.

data
Parsed JSON body from the provider, or raw text if not JSON. Never contains secrets.
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. Default operation when input omits operation. Accepted values:
create-channel, add-channel-member, delete-channel, restore-channel, search-channel,
get-channel-stats, list-channel-members, post-message, post-ephemeral, delete-post,
add-reaction, remove-reaction, list-reactions, create-user, deactivate-user, list-users,
get-user-by-email, get-user, invite-user, listen. Selecting listen (:listen role) reveals
webhook_key (the webhook key) and provider verification fields (webhook_secret,
webhook_header_name), blocks the canvas input port, and starts the workflow when a webhook
arrives or Activity MESSAGE Boundary Event.
Required. A choice. The stored default is create-channel.
Allowed values: create-channel (Create Channel), add-channel-member (Add Channel Member),
delete-channel (Delete Channel), restore-channel (Restore Channel), search-channel (Search
Channel), get-channel-stats (Get Channel Stats), list-channel-members (List Channel Members),
post-message (Post Message), post-ephemeral (Post Ephemeral), delete-post (Delete Post),
add-reaction (Add Reaction), remove-reaction (Remove Reaction), list-reactions (List Reactions),
create-user (Create User), deactivate-user (Deactivate User), list-users (List Users),
get-user-by-email (Get User By Email), get-user (Get User), invite-user (Invite User), listen
(Listen (Incoming)).

Personal access token
The stored name is access_token. Mattermost PAT or session token. Header Authorization: Bearer.
a secret stored on the node. Never log. Never put on input.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

host
The stored name is host. Mattermost host (no scheme), e.g. chat.example.com. Path prefix.
Required. Text.
Allowed values: text, as described above.

Timeout (seconds)
The stored name is timeout_seconds. Connect+read timeout for each official HTTPS call. Positive
integer. Default 25. 0/blank becomes 25.
Optional. A number. The stored default is 25.
Allowed values: a number, as described above.

Webhook Key
The stored name is webhook_key. Engine Node-scoped API Key binding (the webhook key) routing
inbound HTTP webhooks to this node via full URL key (.../runtime/message-events/apiKey) or
X-SQ-WEBHOOK-KEY header (verified alongside the provider's secret header).
Optional. A webhook key.
Allowed values: a webhook key, as described above.
The form shows this when the operation is listen. Use this when the operation is a listen
operation. It routes the inbound call to this node.

Outgoing Webhook Token
The stored name is webhook_secret. Provider webhook secret verified in constant time against
inbound header X-Mattermost-Token. Never logged.
Optional. A secret.
Allowed values: a secret, as described above.
The form shows this when the operation is listen. This is a secret. Keep it in settings. Do not
send it on the input, and do not expect it in the output.

Webhook Auth Header Name
The stored name is webhook_header_name. HTTP header name carrying the provider webhook secret
(default: X-Mattermost-Token).
Optional. Text. The stored default is X-Mattermost-Token.
Allowed values: text, as described above.
The form shows this when the operation is listen.

When the call fails

On success, status is ok. data is the payload when the operation returns one. http_status is
present when the call used HTTP, and it is absent for work that stays inside the workflow. A
failed call raises an error the workflow can catch on an error boundary. Look for INVALID_INPUT
when a required field is missing or a value is not allowed, AUTH_FAILED when the credential was
rejected, RATE_LIMITED when the service is throttling, HTTP_ followed by the status when the
service returned an error status, REQUEST_FAILED when the call could not be completed. The error
does not include secrets. Check the operation, the required fields for that operation, the
credential, and the identifiers the call needs, such as an id or a host. If the service returns
a message inside data, read that message before you retry. If the status is unauthorized or
forbidden, replace the credential in settings. Do not paste it into the input.
