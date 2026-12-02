LINE

What this node is for

Use LINE for LINE Messaging API. LINE via the official LINE Messaging API.

How it works

Base https://api.line.me/v2. Messaging API only. The node sends channel_access_token on the
Authorization header, using the prefix Bearer. Calls go to https://api.line.me/v2. Choose the
operation in settings, or send operation on the input to override it for one run. Fill the
fields that operation needs. Secrets stay in settings. Do not put them on the input. The listen
operation is different. The node waits for the vendor to call in, and that callback starts the
workflow. Set the webhook key for that mode.

Operations

push-message
The call is POST /bot/message/push. Required on this operation: to. Body fields: to, messages,
notificationDisabled.

reply-message
The call is POST /bot/message/reply. Required on this operation: replyToken. Body fields:
replyToken, messages, notificationDisabled.

multicast
The call is POST /bot/message/multicast. Required on this operation: to. Body fields: to,
messages, notificationDisabled.

broadcast
The call is POST /bot/message/broadcast. This operation does not mark an extra required field
beyond the credential and the operation name. Body fields: messages, notificationDisabled.

get-profile
The call is GET /bot/profile/{userId}. Required on this operation: userId.

get-content
The call is GET /bot/message/{messageId}/content. Required on this operation: messageId.

listen
This operation waits for an inbound webhook. It does not send an outbound request. Put the
webhook key in settings so the callback is routed to this node. The input port is not what
starts the run.

Input port: input

This port is required. Send one object. One LINE operation. Set operation plus the fields that
operation needs. Do not put secrets on this port. Example: {"operation":"push-message"}.

operation
Which official call to run. Accepted values: push-message or reply-message or multicast or
broadcast or get-profile or get-content or listen. listen (:listen role) is configured on the
node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas input port).
Example: first verb.
Required. Text. The stored default is push-message.
Allowed values: push-message or reply-message or multicast or broadcast or get-profile or
get-content or listen.

to
User, group, or room id for push-message; list of user ids for multicast. Official to.
Optional. Text.
Allowed values: text, as described above.

replyToken
Webhook reply token for reply-message. Official replyToken. Single use.
Optional. Text.
Allowed values: text, as described above.

messages
LINE Messaging API messages [{type, text, …}]. type EXACT typical: text or image or video or
audio or sticker or location or flex. Max 5.
Optional. A list.
Allowed values: a list, as described above.

userId
User id path for get-profile.
Optional. Text.
Allowed values: text, as described above.

messageId
Message id path for get-content.
Optional. Text.
Allowed values: text, as described above.

notificationDisabled
Official notificationDisabled. Suppresses device notification on push/reply/multicast/broadcast.
Optional. Yes or no. The stored default is false.
Allowed values: yes or no, as described above.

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
push-message, reply-message, multicast, broadcast, get-profile, get-content, listen. Selecting
listen (:listen role) reveals webhook_key (the webhook key), blocks the canvas input port, and
starts the workflow when a webhook arrives or Activity MESSAGE Boundary Event.
Required. A choice. The stored default is push-message.
Allowed values: push-message (Push Message), reply-message (Reply Message), multicast,
broadcast, get-profile (Get Profile), get-content (Get Content), listen (Listen (Incoming)).

Channel access token
The stored name is channel_access_token. LINE channel access token. Header Authorization:
Bearer. a secret stored on the node. Never log. Never put on input.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Channel Secret
The stored name is channel_secret. LINE channel secret for listen webhook x-line-signature
verification (a secret stored on the node). Never log. Never put on input.
Optional. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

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
The form shows this when the operation is listen. Use this when the operation is a listen
operation. It routes the inbound call to this node.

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
