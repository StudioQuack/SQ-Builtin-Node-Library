MATRIX

What this node is for

Use Matrix for Matrix Client-Server API v1.19. Matrix via the official Matrix Client-Server API
v1.19.

How it works

Base https://. Endpoint paths remain /_matrix/client/v3 (spec version ≠ HTTP path version). The
node sends access_token on the Authorization header, using the prefix Bearer. You set the
service address on the node. The catalog leaves the host blank or fills it from settings. Choose
the operation in settings, or send operation on the input to override it for one run. Fill the
fields that operation needs. Secrets stay in settings. Do not put them on the input. The listen
operation is different. The node waits for the vendor to call in, and that callback starts the
workflow. Set the webhook key for that mode.

Operations

get-account
The call is GET {homeserver}/_matrix/client/v3/account/whoami. This operation does not mark an
extra required field beyond the credential and the operation name.

get-event
The call is GET {homeserver}/_matrix/client/v3/rooms/{roomId}/event/{eventId}. Required on this
operation: roomId, eventId.

send-message
The call is PUT {homeserver}/_matrix/client/v3/rooms/{roomId}/send/m.room.message/{txnId}.
Required on this operation: roomId, txnId. Body fields: msgtype, body.

list-messages
The call is GET {homeserver}/_matrix/client/v3/rooms/{roomId}/messages. Required on this
operation: roomId, dir. Query fields: from, dir, limit.

send-media
The call is POST {homeserver}/_matrix/media/v3/upload. This operation does not mark an extra
required field beyond the credential and the operation name. Query fields: filename.

create-room
The call is POST {homeserver}/_matrix/client/v3/createRoom. This operation does not mark an
extra required field beyond the credential and the operation name. Body fields: name, topic,
preset, invite.

invite-room
The call is POST {homeserver}/_matrix/client/v3/rooms/{roomId}/invite. Required on this
operation: roomId, user_id. Body fields: user_id.

join-room
The call is POST {homeserver}/_matrix/client/v3/join/{roomIdOrAlias}. Required on this
operation: roomIdOrAlias.

kick-room
The call is POST {homeserver}/_matrix/client/v3/rooms/{roomId}/kick. Required on this operation:
roomId, user_id. Body fields: user_id, reason.

leave-room
The call is POST {homeserver}/_matrix/client/v3/rooms/{roomId}/leave. Required on this
operation: roomId.

list-members
The call is GET {homeserver}/_matrix/client/v3/rooms/{roomId}/members. Required on this
operation: roomId.

listen
This operation waits for an inbound webhook. It does not send an outbound request. Put the
webhook key in settings so the callback is routed to this node. The input port is not what
starts the run.

Input port: input

This port is required. Send one object. One Matrix operation. Set operation plus the fields that
operation needs. Do not put secrets on this port. File payloads are type file. Example:
{"operation":"get-account"}.

operation
Which official call to run. Accepted values: get-account or get-event or send-message or
list-messages or send-media or create-room or invite-room or join-room or kick-room or
leave-room or list-members or listen. listen / send-and-wait are kind:ingress, the handler does
not open a socket; use a BPMN message start/catch/boundary event. Example: first verb.
Required. Text. The stored default is get-account.
Allowed values: get-account or get-event or send-message or list-messages or send-media or
create-room or invite-room or join-room or kick-room or leave-room or list-members or listen.

roomId
Room id !opaque:server for send-message, list-messages, get-event,
invite/kick/leave/list-members. Example: !abc:matrix.org.
Optional. Text.
Allowed values: text, as described above.

eventId
Event id for get-event. Example: $abc.
Optional. Text.
Allowed values: text, as described above.

txnId
Transaction id path for send-message (client-generated unique). Example: txn-172.
Optional. Text.
Allowed values: text, as described above.

body
Message body for send-message. Official body.
Optional. Text.
Allowed values: text, as described above.

msgtype
Message type for send-message. EXACT typical: m.text or m.notice or m.emote. Example: m.text.
Optional. Text.
Allowed values: text, as described above.

user_id
Matrix user id for invite-room / kick-room. Example: @bob:matrix.org.
Optional. Text.
Allowed values: text, as described above.

from
Pagination token for list-messages.
Optional. Text.
Allowed values: text, as described above.

dir
Pagination direction, required by list-messages (query dir). Accepted values: b (backwards,
newest first) or f (forwards). Example: b.
Optional. Text.
Allowed values: b (backwards, newest first) or f (forwards).

limit
list-messages page size. Example: 30.
Optional. A number.
Allowed values: a number, as described above.

filename
filename query for send-media. Example: photo.jpg.
Optional. Text.
Allowed values: text, as described above.

name
Room name for create-room.
Optional. Text.
Allowed values: text, as described above.

topic
Room topic for create-room.
Optional. Text.
Allowed values: text, as described above.

preset
create-room preset. Accepted values: private_chat or public_chat or trusted_private_chat.
Optional. Text.
Allowed values: private_chat or public_chat or trusted_private_chat.

invite
User ids to invite on create-room. Example: ["@ada:matrix.org"].
Optional. A list.
Allowed values: a list, as described above.

roomIdOrAlias
Room id or alias:server for join-room.
Optional. Text.
Allowed values: text, as described above.

reason
Kick reason for kick-room.
Optional. Text.
Allowed values: text, as described above.

Output port: output

You receive one object on this port. Result object. Success: {status:'ok', http_status, data}.
Ingress operations return a message telling the operator to use a BPMN message event. Secrets
never appear. A failed call raises an error the workflow can catch on an error boundary.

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
get-account, get-event, send-message, list-messages, send-media, create-room, invite-room,
join-room, kick-room, leave-room, list-members, listen. listen/send-and-wait instruct the
operator to use BPMN message events.
Required. A choice. The stored default is get-account.
Allowed values: get-account, get-event, send-message, list-messages, send-media, create-room,
invite-room, join-room, kick-room, leave-room, list-members, listen.

Access token
The stored name is access_token. Matrix access token. Header Authorization: Bearer. a secret
stored on the node. Never log. Never put on input.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

homeserver
The stored name is homeserver. Homeserver host only (no scheme), e.g. matrix.example.com. Path
prefix.
Required. Text.
Allowed values: text, as described above.

Timeout (seconds)
The stored name is timeout_seconds. Connect+read timeout for each official HTTPS call. Positive
integer. Default 25. 0/blank becomes 25.
Optional. A number. The stored default is 25.
Allowed values: a number, as described above.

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
