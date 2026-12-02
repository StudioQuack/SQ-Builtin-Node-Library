GOOGLE CHAT

What this node is for
Google Chat via the official Google Chat API v1. Base https://chat.googleapis.com/v1.

How it works
Docs: https://developers.google.com/workspace/chat/api/reference/rest. Chat app must be
installed in the space. Workspace admin allow-list. Customer-level preview subscriptions
are out of v1. this node (api_spec.json). OUTPUT is {status,http_status,data} or
{error}. Inbound webhooks: selecting the :listen operation (listen) via webhook_key
($webhookKeyRef) + provider signing/verification config (webhook_secret,
webhook_header_name) blocks the canvas INPUT port and compiles as a webhook-triggered
Message Start (or binds to any Activity's MESSAGE Boundary Event); selecting the
:send_and_wait operation (send-and-wait) performs the outbound send and waits on
correlationKey for the matching inbound webhook reply. The usual host is
https://chat.googleapis.com/v1. The access_token setting is sent in the Authorization
header as a bearer token. If timeout_seconds is empty, the call waits 25 seconds. Each
operation does one call. The public Google Chat API also covers custom emoji, space
events, read state, and user availability. This node runs the operations listed here.

create-message
Sends POST https://chat.googleapis.com/v1/{parent}/messages. This call needs parent.

get-message
Sends GET https://chat.googleapis.com/v1/{name}. This call needs name.

update-message
Sends PATCH https://chat.googleapis.com/v1/{name}. This call needs name.

delete-message
Sends DELETE https://chat.googleapis.com/v1/{name}. This call needs name.

list-messages
Sends GET https://chat.googleapis.com/v1/{parent}/messages. This call needs parent.

get-membership
Sends GET https://chat.googleapis.com/v1/{name}. This call needs name.

list-memberships
Sends GET https://chat.googleapis.com/v1/{parent}/members. This call needs parent.

get-space
Sends GET https://chat.googleapis.com/v1/{name}. This call needs name.

list-spaces
Sends GET https://chat.googleapis.com/v1/spaces. This call has no required input fields
of its own.

send-and-wait
send-and-wait waits for an inbound event. It does not send an outbound HTTP call. Use it
when the workflow should start or resume from that event.

listen
listen waits for an inbound event. It does not send an outbound HTTP call. Use it when
the workflow should start or resume from that event.

Input port: input
This port is required. One Google Chat operation. Set operation plus the fields that
operation needs. Do not put secrets on this port. Example:
{"operation":"create-message"}.

operation
Which official call to run. EXACT values: create-message, get-message, update-message,
delete-message, list-messages, get-membership, list-memberships, get-space, list-spaces,
send-and-wait, listen. listen (:listen role) is configured on the node via webhook_key
($webhookKeyRef) for inbound webhooks (blocks the canvas INPUT port); send-and-wait
(:send_and_wait role) sends the outbound message and waits on correlationKey for the
matching inbound webhook reply. Example: first verb.
This field is required. The default is create-message.
Allowed values: any text.

parent
Space resource name, e.g. spaces/AAAA. Used as {parent}. Purpose: operation input. Omit
when unused.
This field is optional.
Allowed values: any text.

name
Resource name spaces/{space}/messages/{message} or members/spaces. Purpose: operation
input. Omit when unused.
This field is optional.
Allowed values: any text.

text
Plain text body. Purpose: operation input. Omit when unused.
This field is optional.
Allowed values: any text.

updateMask
Field mask for update-message, e.g. text. Purpose: operation input. Omit when unused.
This field is optional.
Allowed values: any text.

messageReplyOption
Query-string parameter messageReplyOption for operation: create-message.
This field is optional.
Allowed values: any text.

cardsV2
Request-body parameter cardsV2 for operations: create-message, update-message.
This field is optional.
Allowed values: any text.

thread
Request-body parameter thread for operation: create-message.
This field is optional.
Allowed values: any text.

pageSize
Query-string parameter pageSize for operations: list-messages, list-memberships,
list-spaces.
This field is optional.
Allowed values: a number.

pageToken
Query-string parameter pageToken for operations: list-messages, list-memberships,
list-spaces.
This field is optional.
Allowed values: any text.

filter
Query-string parameter filter for operation: list-spaces.
This field is optional.
Allowed values: any text.

messageId
create-message query messageId (spaces/any/messages/{id} client-assigned). Example:
client-abc.
This field is optional.
Allowed values: any text.

requestId
create-message query requestId, idempotency key.
This field is optional.
Allowed values: any text.

showDeleted
list-messages showDeleted.
This field is optional. The default is false.
Allowed values: yes or no.

orderBy
list-messages orderBy. Example: createTime DESC.
This field is optional.
Allowed values: any text.

showGroups
list-memberships showGroups.
This field is optional. The default is false.
Allowed values: yes or no.

showInvited
list-memberships showInvited.
This field is optional. The default is false.
Allowed values: yes or no.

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
Default operation when INPUT omits operation. EXACT: create-message, get-message,
update-message, delete-message, list-messages, get-membership, list-memberships,
get-space, list-spaces, send-and-wait, listen. Selecting listen (:listen role) reveals
webhook_key ($webhookKeyRef) and provider verification fields (webhook_secret,
webhook_header_name), blocks the canvas INPUT port, and compiles as a webhook-triggered
Message Start or Activity MESSAGE Boundary Event; selecting send-and-wait
(:send_and_wait role) reveals the same webhook fields, sends the outbound message, and
waits on correlationKey for the matching inbound webhook reply.
This setting is required. The default is create-message.
Allowed values: create-message (Create Message), get-message (Get Message),
update-message (Update Message), delete-message (Delete Message), list-messages (List
Messages), get-membership (Get Membership), list-memberships (List Memberships),
get-space (Get Space), list-spaces (List Spaces), send-and-wait (Send & Wait), or listen
(Listen (Incoming)), which waits for an inbound event.

OAuth access token
Stored name: access_token. Google OAuth access token or Chat app service-account token.
Header Authorization: Bearer. StudioQuack secret. Never log. Never put on INPUT.
This setting is required.
Allowed values: a secret value.

Timeout (seconds)
Stored name: timeout_seconds. Connect+read timeout for each official HTTPS call.
Positive integer. Default 25. 0/blank → 25.
This setting is optional. The default is 25.
Allowed values: a number.

Webhook Key
Stored name: webhook_key. Engine Node-scoped API Key binding ($webhookKeyRef) routing
inbound HTTP webhooks to this node via full URL key
(.../runtime/message-events/<apiKey>) or X-SQ-WEBHOOK-KEY header (verified alongside the
provider's secret header).
This setting is optional.
Allowed values: a webhook key from this product.

Chat App Verification Token
Stored name: webhook_secret. Provider webhook secret verified in constant time against
inbound header Authorization. Never logged.
This setting is optional.
Allowed values: a secret value.

Webhook Auth Header Name
Stored name: webhook_header_name. HTTP header name carrying the provider webhook secret
(default: Authorization).
This setting is optional. The default is Authorization.
Allowed values: any text.

When the call fails
When the call fails, read the output and the run error. A success includes status. The
vendor body is in data when the call succeeds. Check every required setting, every
required input field, the host, and the credential. A rate limit or an HTTP error from
the vendor stops the call. The error text should not contain the secret.
