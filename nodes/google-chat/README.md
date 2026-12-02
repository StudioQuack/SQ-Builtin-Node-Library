GOOGLE CHAT

What this node is for

This node sends and reads messages in Google Chat, and it looks up spaces and memberships. The Chat app must already be installed in the space, and a Workspace admin must allow it. Chat app must be installed in the space. Inbound webhooks: selecting the :listen operation (listen) via webhook_key (the webhook key) + provider signing/verification config (webhook_secret, webhook_header_name) hides the input port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event); selecting the :send_and_wait operation (send-and-wait) performs the outbound send and waits on correlationKey for the matching inbound webhook reply.

How it works

The node calls https://chat.googleapis.com/v1. The access token in settings is sent as a Bearer authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port. Listen operations do not call the provider. An incoming webhook starts the workflow, and the event is on the output port.

create-message
Sends POST https://chat.googleapis.com/v1/{parent}/messages. You must send parent.

get-message
Sends GET https://chat.googleapis.com/v1/{name}. You must send name.

update-message
Sends PATCH https://chat.googleapis.com/v1/{name}. You must send name.

delete-message
Sends DELETE https://chat.googleapis.com/v1/{name}. You must send name.

list-messages
Sends GET https://chat.googleapis.com/v1/{parent}/messages. You must send parent.

get-membership
Sends GET https://chat.googleapis.com/v1/{name}. You must send name.

list-memberships
Sends GET https://chat.googleapis.com/v1/{parent}/members. You must send parent.

get-space
Sends GET https://chat.googleapis.com/v1/{name}. You must send name.

list-spaces
Sends GET https://chat.googleapis.com/v1/spaces. No input field is required beyond the settings.

send-and-wait
Incoming webhook. The node does not call the provider. Set the webhook key and the provider secret in settings. The event arrives on the output port.

listen
Incoming webhook. The node does not call the provider. Set the webhook key and the provider secret in settings. The event arrives on the output port.

Input port: input

This port is required. Send one object. One Google Chat operation. Set operation plus the fields that operation needs. Do not put secrets on this port. Example: {"operation":"create-message"}.

operation
Which official call to run. EXACT values: create-message or get-message or update-message or delete-message or list-messages or get-membership or list-memberships or get-space or list-spaces or send-and-wait or listen. listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (hides the input port); send-and-wait (:send_and_wait role) sends the outbound message and waits on correlationKey for the matching inbound webhook reply. Example: first verb.
Required. Text.
Allowed values: create-message (Create Message), get-message (Get Message), update-message (Update Message), delete-message (Delete Message), list-messages (List Messages), get-membership (Get Membership), list-memberships (List Memberships), get-space (Get Space), list-spaces (List Spaces), send-and-wait (Send & Wait), or listen (Listen (Incoming)).

parent
Space resource name, e.g. spaces/AAAA. Used as {parent}.
Optional. Text. Required when you run create-message, list-messages, or list-memberships.
Allowed values: Text this field accepts. Leave it empty to omit it.

name
Resource name spaces/{space}/messages/{message} or members/spaces.
Optional. Text. Required when you run get-message, update-message, delete-message, get-membership, or get-space.
Allowed values: Text this field accepts. Leave it empty to omit it.

text
Plain text body.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

updateMask
Field mask for update-message, e.g. text.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

messageReplyOption
The node sends it in the query string for create-message. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

cardsV2
The node sends it in the JSON body for create-message or update-message. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

thread
The node sends it in the JSON body for create-message. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

pageSize
The node sends it in the query string for list-messages, list-memberships, or list-spaces. Leave it blank to omit it.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

pageToken
The token from the previous page. The node sends it in the query string for list-messages, list-memberships, or list-spaces. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

filter
The node sends it in the query string for list-messages, list-memberships, or list-spaces. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

messageId
create-message query messageId (spaces//messages/{id} client-assigned). Example: client-abc.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

requestId
create-message query requestId, idempotency key.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

showDeleted
list-messages showDeleted.
Optional. Yes or no.
Allowed values: Yes or no.

orderBy
list-messages orderBy. Example: createTime DESC.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

showGroups
list-memberships showGroups.
Optional. Yes or no.
Allowed values: Yes or no.

showInvited
list-memberships showInvited.
Optional. Yes or no.
Allowed values: Yes or no.

Output port: output

This port is required. You receive one object. Result object. Success: {status:'ok', http_status, data}. Inbound webhook events (:listen) and matched webhook replies (:send_and_wait) emit normalized event data on output. Secrets never appear. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Present on HTTP success. EXACT: ok.
Present when the result includes it. Text.
Allowed values: ok.

http_status
Upstream HTTP status. Example: 200.
Present when the result includes it. Number.
Allowed values: A number.

data
Parsed JSON body from the provider, or raw text if not JSON. Never contains secrets.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Default operation when input omits operation. EXACT: create-message, get-message, update-message, delete-message, list-messages, get-membership, list-memberships, get-space, list-spaces, send-and-wait, listen. Selecting listen (:listen role) reveals webhook_key (the webhook key) and provider verification fields (webhook_secret, webhook_header_name), hides the input port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event; selecting send-and-wait (:send_and_wait role) reveals the same webhook fields, sends the outbound message, and waits on correlationKey for the matching inbound webhook reply.
Required. Choice. Default is create-message.
Allowed values: create-message (Create Message), get-message (Get Message), update-message (Update Message), delete-message (Delete Message), list-messages (List Messages), get-membership (Get Membership), list-memberships (List Memberships), get-space (Get Space), list-spaces (List Spaces), send-and-wait (Send & Wait), or listen (Listen (Incoming)).

OAuth access token
Stored as access_token. Google OAuth access token or Chat app service-account token. Header Authorization: Bearer. StudioQuack secret. Never log. Never put on input.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Timeout (seconds)
Stored as timeout_seconds. Connect+read timeout for each official HTTPS call. Positive integer. Default 25. 0/blank then 25.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

Webhook Key
Stored as webhook_key. Engine Node-scoped API Key binding (the webhook key) routing inbound HTTP webhooks to this node via full URL key (.../the webhook address for this node webhook key) or X-SQ-WEBHOOK-KEY header (verified alongside the provider's secret header).
Optional. Webhook key.
Allowed values: The webhook key issued for this node.

Chat App Verification Token
Stored as webhook_secret. Provider webhook secret verified in constant time against inbound header Authorization. Never logged.
Optional. Secret text.
Allowed values: Secret text. Keep it in settings.

Webhook Auth Header Name
Stored as webhook_header_name. HTTP header name carrying the provider webhook secret (default: Authorization).
Optional. Text. Default is Authorization.
Allowed values: Text this field accepts. Leave it empty to omit it.

When the call fails

Secrets never appear. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
