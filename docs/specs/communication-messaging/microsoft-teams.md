MICROSOFT TEAMS

What this node is for
Microsoft Teams via the official Microsoft Graph v1.0 Teams. Base
https://graph.microsoft.com/v1.0.

How it works
Docs: https://learn.microsoft.com/en-us/graph/api/resources/teams-api-overview. Graph
v1.0. Sending channel/chat messages requires delegated ChannelMessage.Send /
ChatMessage.Send. Planner update-task/delete-task send If-Match: {if_match} from INPUT
if_match (the task @odata.etag from get-task). this node (api_spec.json). OUTPUT is
{status,http_status,data}. Attachments use type file (ref-id). Inbound webhooks:
selecting the :listen operation (listen) via webhook_key ($webhookKeyRef) + provider
signing/verification secret (client_state) blocks the canvas INPUT port and compiles as
a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event);
selecting the :send_and_wait operation (send-and-wait) performs the outbound send and
waits on correlationKey for the matching inbound webhook reply. The usual host is
https://graph.microsoft.com/v1.0. The access_token setting is sent in the Authorization
header as a bearer token. If timeout_seconds is empty, the call waits 25 seconds. Each
operation does one call. The public Teams overview also covers calls, meetings,
presence, shifts, and tags. This node runs the channel, chat, and member operations
listed here.

create-channel
Sends POST https://graph.microsoft.com/v1.0/teams/{team_id}/channels. This call needs
team_id, displayName.

get-channel
Sends GET https://graph.microsoft.com/v1.0/teams/{team_id}/channels/{channel_id}. This
call needs team_id, channel_id.

list-channels
Sends GET https://graph.microsoft.com/v1.0/teams/{team_id}/channels. This call needs
team_id.

update-channel
Sends PATCH https://graph.microsoft.com/v1.0/teams/{team_id}/channels/{channel_id}. This
call needs team_id, channel_id.

delete-channel
Sends DELETE https://graph.microsoft.com/v1.0/teams/{team_id}/channels/{channel_id}.
This call needs team_id, channel_id.

create-channel-message
Sends POST
https://graph.microsoft.com/v1.0/teams/{team_id}/channels/{channel_id}/messages. This
call needs team_id, channel_id, body.

list-channel-messages
Sends GET
https://graph.microsoft.com/v1.0/teams/{team_id}/channels/{channel_id}/messages. This
call needs team_id, channel_id.

create-chat-message
Sends POST https://graph.microsoft.com/v1.0/chats/{chat_id}/messages. This call needs
chat_id, body.

get-chat-message
Sends GET https://graph.microsoft.com/v1.0/chats/{chat_id}/messages/{message_id}. This
call needs chat_id, message_id.

list-chat-messages
Sends GET https://graph.microsoft.com/v1.0/chats/{chat_id}/messages. This call needs
chat_id.

create-task
Sends POST https://graph.microsoft.com/v1.0/planner/tasks. This call needs planId,
title.

get-task
Sends GET https://graph.microsoft.com/v1.0/planner/tasks/{id}. This call needs id.

list-tasks
Sends GET https://graph.microsoft.com/v1.0/planner/plans/{planId}/tasks. This call needs
planId.

update-task
Sends PATCH https://graph.microsoft.com/v1.0/planner/tasks/{id}. This call needs id,
if_match.

delete-task
Sends DELETE https://graph.microsoft.com/v1.0/planner/tasks/{id}. This call needs id,
if_match.

send-and-wait
send-and-wait waits for an inbound event. It does not send an outbound HTTP call. Use it
when the workflow should start or resume from that event.

listen
listen waits for an inbound event. It does not send an outbound HTTP call. Use it when
the workflow should start or resume from that event.

Input port: input
This port is required. One Microsoft Teams operation. Set operation plus the fields that
operation needs. Do not put secrets on this port. File payloads are type file. Example:
{"operation":"create-channel"}.

operation
Which official call to run. EXACT values: create-channel, get-channel, list-channels,
update-channel, delete-channel, create-channel-message, list-channel-messages,
create-chat-message, get-chat-message, list-chat-messages, create-task, get-task,
list-tasks, update-task, delete-task, send-and-wait, listen. listen (:listen role) is
configured on the node via webhook_key ($webhookKeyRef) for inbound webhooks (blocks the
canvas INPUT port); send-and-wait (:send_and_wait role) sends the outbound message and
waits on correlationKey for the matching inbound webhook reply. Example: first verb.
This field is required. The default is create-channel.
Allowed values: any text.

team_id
Team id. Purpose: operation input. Omit when unused.
This field is optional.
Allowed values: any text.

channel_id
Channel id. Purpose: operation input. Omit when unused.
This field is optional.
Allowed values: any text.

chat_id
Chat id (does not create the chat). Purpose: operation input. Omit when unused.
This field is optional.
Allowed values: any text.

message_id
Chat message id. Purpose: operation input. Omit when unused.
This field is optional.
Allowed values: any text.

displayName
Channel display name. Purpose: operation input. Omit when unused.
This field is optional.
Allowed values: any text.

planId
Planner plan id. Purpose: operation input. Omit when unused.
This field is optional.
Allowed values: any text.

title
Task title. Purpose: operation input. Omit when unused.
This field is optional.
Allowed values: any text.

id
Planner task id. Purpose: operation input. Omit when unused.
This field is optional.
Allowed values: any text.

if_match
Planner concurrency token for update-task and delete-task. Pass the task @odata.etag
from get-task as-is (including W/"..."). Sent as If-Match. A 412 means the etag is
stale, GET again. Purpose: operation input.
This field is optional.
Allowed values: any text.

description
Request-body parameter description for operations: create-channel, update-channel.
This field is optional.
Allowed values: any text.

membershipType
create-channel only. EXACT: standard, private, unknownFutureValue. Default standard.
This field is optional.
Allowed values: any text.

body
Graph chatMessage.body {contentType, content}, required by create-channel-message and
create-chat-message. contentType EXACT: text, html. Example:
{"contentType":"html","content":"<p>Hi</p>"}.
This field is optional. The default is an empty object.
Allowed values: an object.

subject
Channel-message subject (create-channel-message). Chat messages ignore subject. Example:
Standup notes.
This field is optional.
Allowed values: any text.

bucketId
Request-body parameter bucketId for operation: create-task.
This field is optional.
Allowed values: any text.

assignments
Planner assignments map for create-task / update-task. Keys are user ids; value
{"@odata.type":"microsoft.graph.plannerAssignment","orderHint":" !"}.
This field is optional. The default is an empty object.
Allowed values: an object.

percentComplete
Planner percentComplete 0 to 100 for update-task. Example: 50.
This field is optional. The default is 0.
Allowed values: a number.

$top
Page size for list-channel-messages and list-chat-messages. Positive integer, Graph max
50. Example: 20.
This field is optional. The default is 0.
Allowed values: a number.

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
Default operation when INPUT omits operation. EXACT: create-channel, get-channel,
list-channels, update-channel, delete-channel, create-channel-message,
list-channel-messages, create-chat-message, get-chat-message, list-chat-messages,
create-task, get-task, list-tasks, update-task, delete-task, send-and-wait, listen.
Selecting listen (:listen role) reveals webhook_key ($webhookKeyRef) and provider
verification fields (client_state), blocks the canvas INPUT port, and compiles as a
webhook-triggered Message Start or Activity MESSAGE Boundary Event; selecting
send-and-wait (:send_and_wait role) reveals the same webhook fields, sends the outbound
message, and waits on correlationKey for the matching inbound webhook reply.
This setting is required. The default is create-channel.
Allowed values: create-channel (Create Channel), get-channel (Get Channel),
list-channels (List Channels), update-channel (Update Channel), delete-channel (Delete
Channel), create-channel-message (Create Channel Message), list-channel-messages (List
Channel Messages), create-chat-message (Create Chat Message), get-chat-message (Get Chat
Message), list-chat-messages (List Chat Messages), create-task (Create Task), get-task
(Get Task), list-tasks (List Tasks), update-task (Update Task), delete-task (Delete
Task), send-and-wait (Send & Wait), or listen (Listen (Incoming)), which waits for an
inbound event.

Graph access token
Stored name: access_token. Microsoft Graph access token. Header Authorization: Bearer.
StudioQuack secret. Never log. Never put on INPUT.
This setting is required.
Allowed values: a secret value.

team_id
Default team id when input omits team_id.
This setting is optional.
Allowed values: any text.

chat_id
Default chat id when input omits chat_id.
This setting is optional.
Allowed values: any text.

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

Graph Client State
Stored name: client_state. Microsoft Graph subscription clientState verified in constant
time against inbound notification value[any].clientState. Never logged. Keep it as a
secret. Do not put it on the input.
This setting is optional.
Allowed values: a secret value.

When the call fails
When the call fails, read the output and the run error. A success includes status. The
vendor body is in data when the call succeeds. Check every required setting, every
required input field, the host, and the credential. A rate limit or an HTTP error from
the vendor stops the call. The error text should not contain the secret.
