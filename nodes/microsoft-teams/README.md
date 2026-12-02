MICROSOFT TEAMS

What this node is for

Use Microsoft Teams for Microsoft Graph v1.0 Teams. Microsoft Teams via the official Microsoft
Graph v1.0 Teams.

How it works

Base https://graph.microsoft.com/v1.0. Graph v1.0. The node sends access_token on the
Authorization header, using the prefix Bearer. Calls go to https://graph.microsoft.com/v1.0.
Choose the operation in settings, or send operation on the input to override it for one run.
Fill the fields that operation needs. Secrets stay in settings. Do not put them on the input.
The listen operation is different. The node waits for the vendor to call in, and that callback
starts the workflow. Set the webhook key for that mode.

Operations

create-channel
The call is POST /teams/{team_id}/channels. Required on this operation: team_id, displayName.
Body fields: displayName, description, membershipType.

get-channel
The call is GET /teams/{team_id}/channels/{channel_id}. Required on this operation: team_id,
channel_id.

list-channels
The call is GET /teams/{team_id}/channels. Required on this operation: team_id.

update-channel
The call is PATCH /teams/{team_id}/channels/{channel_id}. Required on this operation: team_id,
channel_id. Body fields: displayName, description.

delete-channel
The call is DELETE /teams/{team_id}/channels/{channel_id}. Required on this operation: team_id,
channel_id.

create-channel-message
The call is POST /teams/{team_id}/channels/{channel_id}/messages. Required on this operation:
team_id, channel_id, body. Body fields: body, subject.

list-channel-messages
The call is GET /teams/{team_id}/channels/{channel_id}/messages. Required on this operation:
team_id, channel_id. Query fields: $top.

create-chat-message
The call is POST /chats/{chat_id}/messages. Required on this operation: chat_id, body. Body
fields: body.

get-chat-message
The call is GET /chats/{chat_id}/messages/{message_id}. Required on this operation: chat_id,
message_id.

list-chat-messages
The call is GET /chats/{chat_id}/messages. Required on this operation: chat_id. Query fields:
$top.

create-task
The call is POST /planner/tasks. Required on this operation: planId, title. Body fields: planId,
bucketId, title, assignments.

get-task
The call is GET /planner/tasks/{id}. Required on this operation: id.

list-tasks
The call is GET /planner/plans/{planId}/tasks. Required on this operation: planId.

update-task
The call is PATCH /planner/tasks/{id}. Required on this operation: id, if_match. Body fields:
title, percentComplete, assignments.

delete-task
The call is DELETE /planner/tasks/{id}. Required on this operation: id, if_match.

send-and-wait
This operation waits for an inbound webhook. It does not send an outbound request. Put the
webhook key in settings so the callback is routed to this node. The input port is not what
starts the run.

listen
This operation waits for an inbound webhook. It does not send an outbound request. Put the
webhook key in settings so the callback is routed to this node. The input port is not what
starts the run.

Input port: input

This port is required. Send one object. One Microsoft Teams operation. Set operation plus the
fields that operation needs. Do not put secrets on this port. File payloads are type file.
Example: {"operation":"create-channel"}.

operation
Which official call to run. Accepted values: create-channel or get-channel or list-channels or
update-channel or delete-channel or create-channel-message or list-channel-messages or
create-chat-message or get-chat-message or list-chat-messages or create-task or get-task or
list-tasks or update-task or delete-task or send-and-wait or listen. listen (:listen role) is
configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas
input port); send-and-wait (:send_and_wait role) sends the outbound message and waits on
correlationKey for the matching inbound webhook reply. Example: first verb.
Required. Text. The stored default is create-channel.
Allowed values: create-channel or get-channel or list-channels or update-channel or
delete-channel or create-channel-message or list-channel-messages or create-chat-message or
get-chat-message or list-chat-messages or create-task or get-task or list-tasks or update-task
or delete-task or send-and-wait or listen.

team_id
Team id. operation input. Omit when unused.
Optional. Text.
Allowed values: text, as described above.

channel_id
Channel id. operation input. Omit when unused.
Optional. Text.
Allowed values: text, as described above.

chat_id
Chat id (does not create the chat). operation input. Omit when unused.
Optional. Text.
Allowed values: text, as described above.

message_id
Chat message id. operation input. Omit when unused.
Optional. Text.
Allowed values: text, as described above.

displayName
Channel display name. operation input. Omit when unused.
Optional. Text.
Allowed values: text, as described above.

planId
Planner plan id. operation input. Omit when unused.
Optional. Text.
Allowed values: text, as described above.

title
Task title. operation input. Omit when unused.
Optional. Text.
Allowed values: text, as described above.

id
Planner task id. operation input. Omit when unused.
Optional. Text.
Allowed values: text, as described above.

if_match
Planner concurrency token for update-task and delete-task. Pass the task @odata.etag from
get-task as-is (including W/"..."). Sent as If-Match. A 412 means the etag is stale, GET again.
operation input.
Optional. Text.
Allowed values: text, as described above.

description
Request-body parameter description for operations: create-channel, update-channel.
Optional. Text.
Allowed values: text, as described above.

membershipType
create-channel only. Accepted values: standard or private or unknownFutureValue. Default
standard.
Optional. Text.
Allowed values: standard or private or unknownFutureValue.

body
Graph chatMessage.body {contentType, content}, required by create-channel-message and
create-chat-message. contentType Accepted values: text or html. Example:
{"contentType":"html","content":"pHi"}.
Optional. An object.
Allowed values: text or html.

subject
Channel-message subject (create-channel-message). Chat messages ignore subject. Example: Standup
notes.
Optional. Text.
Allowed values: text, as described above.

bucketId
Request-body parameter bucketId for operation: create-task.
Optional. Text.
Allowed values: text, as described above.

assignments
Planner assignments map for create-task / update-task. Keys are user ids; value
{"@odata.type":"microsoft.graph.plannerAssignment","orderHint":" !"}.
Optional. An object.
Allowed values: an object, as described above.

percentComplete
Planner percentComplete 0 to 100 for update-task. Example: 50.
Optional. A number.
Allowed values: a number, as described above.

$top
Page size for list-channel-messages and list-chat-messages. Positive integer, Graph max 50.
Example: 20.
Optional. A number.
Allowed values: a number, as described above.

Output port: output

You receive one object on this port. Result object. Success: {status:'ok', http_status, data}.
Inbound webhook events (:listen) and matched webhook replies (:send_and_wait) emit normalized
event data on output. Secrets never appear. A failed call raises an error the workflow can catch
on an error boundary.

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
create-channel, get-channel, list-channels, update-channel, delete-channel,
create-channel-message, list-channel-messages, create-chat-message, get-chat-message,
list-chat-messages, create-task, get-task, list-tasks, update-task, delete-task, send-and-wait,
listen. Selecting listen (:listen role) reveals webhook_key (the webhook key) and provider
verification fields (client_state), blocks the canvas input port, and starts the workflow when a
webhook arrives or Activity MESSAGE Boundary Event; selecting send-and-wait (:send_and_wait
role) reveals the same webhook fields, sends the outbound message, and waits on correlationKey
for the matching inbound webhook reply.
Required. A choice. The stored default is create-channel.
Allowed values: create-channel (Create Channel), get-channel (Get Channel), list-channels (List
Channels), update-channel (Update Channel), delete-channel (Delete Channel),
create-channel-message (Create Channel Message), list-channel-messages (List Channel Messages),
create-chat-message (Create Chat Message), get-chat-message (Get Chat Message),
list-chat-messages (List Chat Messages), create-task (Create Task), get-task (Get Task),
list-tasks (List Tasks), update-task (Update Task), delete-task (Delete Task), send-and-wait
(Send & Wait:send_and_wait), listen (Listen (Incoming)).

Graph access token
The stored name is access_token. Microsoft Graph access token. Header Authorization: Bearer. a
secret stored on the node. Never log. Never put on input.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

team_id
The stored name is team_id. Default team id when input omits team_id.
Optional. Text.
Allowed values: text, as described above.

chat_id
The stored name is chat_id. Default chat id when input omits chat_id.
Optional. Text.
Allowed values: text, as described above.

Timeout (seconds)
The stored name is timeout_seconds. Connect+read timeout for each official HTTPS call. Positive
integer. Default 25. 0/blank becomes 25.
Optional. A number. The stored default is 25.
Allowed values: a number, as described above.

Webhook Key
The stored name is webhook_key. Engine Webhook API Key binding (the webhook key) routing inbound
HTTP webhooks to this node.
Optional. A webhook key.
Allowed values: a webhook key, as described above.
The form shows this when the operation is send-and-wait, listen. Use this when the operation is
a listen operation. It routes the inbound call to this node.

Graph Client State
The stored name is client_state. Microsoft Graph subscription clientState verified in constant
time against inbound notification value[].clientState. Never logged.
Optional. A secret.
Allowed values: a secret, as described above.
The form shows this when the operation is send-and-wait, listen. This is a secret. Keep it in
settings. Do not send it on the input, and do not expect it in the output.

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
