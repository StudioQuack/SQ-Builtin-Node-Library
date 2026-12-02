WEBEX

What this node is for

Webex via the official Webex REST API v1. Base https://webexapis.com/v1.
https://developer.webex.com/docs/api/v1/messages. Bot vs user tokens differ (bots cannot
list all rooms). OUTPUT is {status,http_status,data} or {error}.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://webexapis.com/v1. The Webex token setting is sent as an Authorization
Bearer token. On success the output has status ok, the HTTP status, and data with the
parsed body. Leave optional fields blank when you are not using them. Keep credentials
in the settings. A listen or trigger operation does not call the vendor. The input port
is not used. Set the webhook key. The event starts a message event.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

create-message

POST https://webexapis.com/v1/messages. No input field is marked required. Body fields:
roomId, toPersonEmail, toPersonId, text, markdown, and files.

get-message

GET https://webexapis.com/v1/messages/{messageId}. Requires messageId. Path fields:
messageId.

list-messages

GET https://webexapis.com/v1/messages. No input field is marked required. Query fields:
roomId and max.

update-message

PUT https://webexapis.com/v1/messages/{messageId}. Requires messageId and roomId. Path
fields: messageId. Body fields: roomId, text, and markdown.

delete-message

DELETE https://webexapis.com/v1/messages/{messageId}. Requires messageId. Path fields:
messageId.

create-meeting

POST https://webexapis.com/v1/meetings. Requires title, start, and end. Body fields:
title, start, end, and timezone.

get-meeting

GET https://webexapis.com/v1/meetings/{meetingId}. Requires meetingId. Path fields:
meetingId.

list-meetings

GET https://webexapis.com/v1/meetings. No input field is marked required. Query fields:
from, to, and max.

update-meeting

PUT https://webexapis.com/v1/meetings/{meetingId}. Requires meetingId. Path fields:
meetingId. Body fields: title, start, and end.

delete-meeting

DELETE https://webexapis.com/v1/meetings/{meetingId}. Requires meetingId. Path fields:
meetingId.

listen

This choice does not call the vendor. It receives an inbound webhook and the workflow
starts from a message event. The input port is not used on that path. Set the webhook
key so the engine can route the call.

Input port: input

This port is required. Send one object. Do not put secrets on this port. One Webex
operation. Set operation plus the fields that operation needs. Do not put secrets on
this port. Example: {"operation":"create-message"}.

operation

Which official call to run. Accepted values: create-message or get-message or
list-messages or update-message or delete-message or create-meeting or get-meeting or
list-meetings or update-meeting or delete-meeting or listen. Example: first verb.
Required.
Allowed values: create-message, get-message, list-messages, update-message, delete-message, create-meeting, get-meeting, list-meetings, update-meeting, delete-meeting, and listen.

roomId

Space id. Required by update-message and list-messages; also destination for
create-message. Example: Y2lzY29zcGFyazovL3VzL1JPT00v… Optional here. Required for
update-message.
Allowed values: text.

messageId

MessageId. Get-message requires it in the URL path. update-message requires it in the
URL path. delete-message requires it in the URL path. Optional here. Required for
get-message, update-message, and delete-message.
Allowed values: text.

meetingId

MeetingId. Get-meeting requires it in the URL path. update-meeting requires it in the
URL path. delete-meeting requires it in the URL path. Optional here. Required for
get-meeting, update-meeting, and delete-meeting.
Allowed values: text.

text

Plain text. create-message / update-message. Required unless markdown or files is set.
Optional.
Allowed values: text.

toPersonEmail

ToPersonEmail. Create-message can send it in the JSON body. Optional.
Allowed values: text.

toPersonId

ToPersonId. Create-message can send it in the JSON body. Optional.
Allowed values: text.

markdown

Markdown. Create-message can send it in the JSON body. update-message can send it in the
JSON body. Optional.
Allowed values: text.

max

Max. List-messages can send it as a query parameter. list-meetings can send it as a
query parameter. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

title

Meeting title, required by create-meeting (also update-meeting). Example: Weekly sync.
Optional here. Required for create-meeting.
Allowed values: text.

start

Meeting start, ISO 8601 date-time, required by create-meeting (also update-meeting).
Example: 2026-12-01T10:00:00Z. Optional here. Required for create-meeting.
Allowed values: text.

end

Meeting end, ISO 8601 date-time after start, required by create-meeting (also
update-meeting). Example: 2026-12-01T11:00:00Z. Optional here. Required for
create-meeting.
Allowed values: text.

timezone

Timezone. Create-meeting can send it in the JSON body. Optional.
Allowed values: text.

from

From. List-meetings can send it as a query parameter. Optional.
Allowed values: text.

to

To. List-meetings can send it as a query parameter. Optional.
Allowed values: text.

files

Public file URLs for create-message. Example: ["https://example.com/a.png"].
https://developer.webex.com/docs/api/v1/messages/create-a-message Optional.
Allowed values: a list.

Output port: output

The node returns one object on this port. Result object. Success: {status:'ok',
http_status, data}. Inbound webhook events (:listen) emit normalized event data on
output. Secrets never appear. Errors raise a workflow error for the error boundary event
(INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets
are redacted.

status

Present on HTTP success. Accepted values: ok. Optional.
Allowed values: text.

http_status

Upstream HTTP status. Example: 200. Optional.
Allowed values: a number.

data

Parsed JSON body from the provider, or raw text if not JSON. Never contains secrets.
Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Default operation when INPUT omits operation. Accepted values: create-message,
get-message, list-messages, update-message, delete-message, create-meeting, get-meeting,
list-meetings, update-meeting, delete-meeting, listen. Required.
Allowed values: create-message, get-message, list-messages, update-message, delete-message, create-meeting, get-meeting, list-meetings, update-meeting, delete-meeting, and listen.
Default: create-message.

Webex token

Webex bot token or OAuth user token. Header Authorization: Bearer. StudioQuack secret.
Never log. Never put on INPUT. Store this as a credential. Do not send it on the input.
Required.
Allowed values: a secret.

Timeout (seconds)

Connect+read timeout for each official HTTPS call. Positive integer. Default 25. 0/blank
→ 25. Optional.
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
times out, raise the timeout setting or send a smaller request. Result object. Success:
{status:'ok', http_status, data}. Inbound webhook events (:listen) emit normalized event
data on output. Secrets never appear. Errors raise a workflow error for the error
boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code,
REQUEST_FAILED); secrets are redacted.
