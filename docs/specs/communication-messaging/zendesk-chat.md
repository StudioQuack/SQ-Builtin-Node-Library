ZENDESK CHAT

What this node is for

Zendesk Chat uses the Zendesk Sunshine Conversations API. This is Zendesk Messaging and
Sunshine Conversations, not the Support ticketing API (other category). The Zendesk Chat
product sunsets 2028-01-31 (announced 2026-08-04:
https://support.zendesk.com/hc/en-us/articles/4408843026714).

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node uses HTTP basic authentication. The username is the Auth username. The password is
API secret.

Calls go to https://api.smooch.io/v2.

Timeout (seconds) limits how long the node waits. A blank or non-positive value uses 25
seconds.

Send one object on the input with the fields that operation needs. Leave out fields you
are not using. Do not put secrets on the input.

A successful call returns status, http_status, and data. status is ok. http_status is
the vendor status code. data is the vendor body. JSON is parsed into an object. Any
other body is returned as text.

A listen operation does not call the vendor. Selecting it blocks the input port. The
inbound event is returned on the output. The workflow starts from a message start or a
message boundary event.

Inbound calls are checked against the shared secret in settings. The secret is read from
the x-api-key header.

Operations

send-message
Business message into a conversation. The node calls POST
https://api.smooch.io/v2/apps/{app_id}/conversations/{conversation_id}/messages. Text in
braces is filled from the setting or the input field with that name. Required:
conversation_id. The body also includes author, text, and type when those values are
set. Placement: text is placed at content.text and type is placed at content.type. The
body is JSON.

get-conversation
Fetch one conversation. The node calls GET
https://api.smooch.io/v2/apps/{app_id}/conversations/{conversation_id}. Text in braces
is filled from the setting or the input field with that name. Required: conversation_id.

list-conversations
List; typically filter[userId]=. The node calls GET
https://api.smooch.io/v2/apps/{app_id}/conversations. Text in braces is filled from the
setting or the input field with that name. The query string includes filter and
page[size].

update-visitor
Update Visitor. The node calls PATCH
https://api.smooch.io/v2/apps/{app_id}/users/{user_id}. Text in braces is filled from
the setting or the input field with that name. Required: user_id. The body also includes
givenName, surname, and email when those values are set. The body is JSON.

list-agents
List Agents. The node calls GET https://api.smooch.io/v2/apps/{app_id}/integrations.
Text in braces is filled from the setting or the input field with that name.

listen
Listen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
One Zendesk Chat operation. Set operation plus the fields that operation needs.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: send-message (Send Message), get-conversation (Get Conversation),
list-conversations (List Conversations), update-visitor (Update Visitor), list-agents
(List Agents), and listen (Listen (Incoming)). Default is send-message.

conversation_id
Sunshine conversation id. Target conversation. Conversation id. Id. Required for
send-message and get-conversation.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

user_id
User id for update-visitor. Query filter[userId]. User id or externalId (path
userIdOrExternalId). User id or external id. Required for update-visitor.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

author
Message author {type, userId?}. send-message. Example: {"type":"business"}. Used when
the operation is send-message.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

filter
Query-string parameter filter for operation: list-conversations. Used when the operation
is list-conversations.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

page[size]
Query-string parameter page[size] for operation: list-conversations. Used when the
operation is list-conversations.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

givenName
Request-body parameter givenName for operation: update-visitor. Used when the operation
is update-visitor.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

surname
Request-body parameter surname for operation: update-visitor. Used when the operation is
update-visitor.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

email
Request-body parameter email for operation: update-visitor. Profile email. Used when the
operation is update-visitor.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

text
Message text for send-message. Nested as content.text. Example: Hello.
https://developer.zendesk.com/api-reference/conversations/conversations-api/messages/.
Used when the operation is send-message. On send-message the node places it at
content.text.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

type
Sunshine content type for send-message. Nested as content.type. Default text. Used when
the operation is send-message. On send-message the node places it at content.type.
Optional. The value is text.
Allowed values: text, image, file, location, carousel, list, form, formResponse. Leave
it empty to omit it.

Output port: output

You receive one object. Result object. Success: {status:'ok', http_status, data}.

status
Present on HTTP success.
Returned with the result. The value is text.
Allowed values: ok.

http_status
Upstream HTTP status. Example: 200.
Returned with the result. The value is a number.
Allowed values: a number.

data
Parsed JSON body from the provider, or raw text if not JSON. Never contains secrets.
Returned with the result. The value is an object.
Allowed values: an object.

Settings

Settings stay on the node. A secret is not returned on the output and should not be sent
on the input.

Operation
Default operation when INPUT omits operation. Selecting listen reveals webhook_key (the
webhook key) and provider verification fields (webhook_secret), blocks the input port,
and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required. The value is one of the listed choices.
Allowed values: send-message (Send Message), get-conversation (Get Conversation),
list-conversations (List Conversations), update-visitor (Update Visitor), list-agents
(List Agents), and listen (Listen (Incoming)). Default is send-message.

API secret
Stored as api_secret. Sunshine key id + secret (HTTP Basic). Do not put it on the input.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Auth username
Stored as api_key_id. Sunshine Conversations and Zendesk Messaging key id (HTTP Basic
username and JWT kid). Not the secret; pair with the password config. Never log the
secret.
Required. The value is text.
Allowed values: text. There is no default.

app_id
Sunshine Conversations app id. Path {appId}.
Required. The value is text.
Allowed values: text. There is no default.

Conversation ID
Stored as conversation_id. Sunshine conversation id.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Author
Message author {type, userId?}. send-message. Example: {"type":"business"}.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Type
Sunshine content type for send-message. Nested as content.type. Default text.
Optional. The value is text.
Allowed values: text, image, file, location, carousel, list, form, formResponse. Leave
it empty to omit it.

Text
Message text for send-message. Nested as content.text. Example: Hello.
https://developer.zendesk.com/api-reference/conversations/conversations-api/messages/.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Page[size]
Query-string parameter page[size] for operation: list-conversations.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Filter
Query-string parameter filter for operation: list-conversations.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

User ID
Stored as user_id. User id for update-visitor.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Givenname
Request-body parameter givenName for operation: update-visitor.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Email
Request-body parameter email for operation: update-visitor.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Surname
Request-body parameter surname for operation: update-visitor.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Timeout (seconds)
Stored as timeout_seconds. Connect+read timeout for each official HTTPS call. Positive
integer. Default 25. Blank or 0 uses 25.
Optional. The value is a number.
Allowed values: a number. Default is 25.

Webhook Key
Stored as webhook_key. The webhook key that routes an inbound call to this node.
Optional. The value is a webhook key.
Allowed values: a webhook key. Leave it empty to omit it.

Sunshine Webhook API Key
Stored as webhook_secret. Provider webhook secret verified in constant time against
inbound header X-API-Key. Never logged.
Optional. The value is a secret.
Allowed values: a secret. Leave it empty to omit it.

When the call fails

The output does not include secret settings. A failure is a workflow error you can catch
with an error boundary event.

Invalid input means a required value is missing or a value is not one this node accepts.
The node does not call the vendor.

Authentication failed means the vendor rejected the credential. Check the secret
settings, the account permissions, and the host.

Rate limited means the vendor is throttling the account. Wait, then try again.

An HTTP error means the vendor returned an error status. The error name includes that
status, such as HTTP_400, HTTP_401, or HTTP_422. Read the vendor message to see which
field it rejected.

Request failed means the call did not finish. Check the timeout setting, the address,
and that the vendor can be reached.

A listen operation fails closed when the shared secret or signature does not match. The
event is not delivered.
