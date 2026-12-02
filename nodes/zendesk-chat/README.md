ZENDESK CHAT

What this node is for

Zendesk Chat via the official Zendesk Sunshine Conversations API. Base
https://api.smooch.io/v2.
https://developer.zendesk.com/api-reference/conversations/introduction/. This is Zendesk
Messaging / Sunshine Conversations, not the Support ticketing API (other category). The
Zendesk Chat product sunsets 2028-01-31 (announced 2026-08-04:
https://support.zendesk.com/hc/en-us/articles/4408843026714). Legacy Chat REST is
retired; this host is api.smooch.io/v2. OUTPUT is {status,http_status,data} or {error}.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://api.smooch.io/v2. The call uses HTTP basic authentication. The
username is Auth username. The password is API secret. On success the output has status
ok, the HTTP status, and data with the parsed body. Leave optional fields blank when you
are not using them. Keep credentials in the settings. A listen or trigger operation does
not call the vendor. The input port is not used. Set the webhook key. The event starts a
message event. Zendesk's current messaging quickstart posts to
https://{subdomain}.zendesk.com/sc/v2/apps/{app_id}/conversations/{conversation_id}/messages
and uses basic auth or a JWT. This node calls https://api.smooch.io/v2 and uses basic
auth with the key id as the username and the secret as the password. The node is what
runs.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

send-message

POST https://api.smooch.io/v2/apps/{app_id}/conversations/{conversation_id}/messages.
Requires conversation_id. Path fields: app_id and conversation_id. Body fields: author,
text, and type. Field placement: text is sent as content.text and type is sent as
content.type.

get-conversation

GET https://api.smooch.io/v2/apps/{app_id}/conversations/{conversation_id}. Requires
conversation_id. Path fields: app_id and conversation_id.

list-conversations

GET https://api.smooch.io/v2/apps/{app_id}/conversations. No input field is marked
required. Path fields: app_id. Query fields: filter and page[size].

update-visitor

PATCH https://api.smooch.io/v2/apps/{app_id}/users/{user_id}. Requires user_id. Path
fields: app_id and user_id. Body fields: givenName, surname, and email.

list-agents

GET https://api.smooch.io/v2/apps/{app_id}/integrations. No input field is marked
required. Path fields: app_id.

listen

This choice does not call the vendor. It receives an inbound webhook and the workflow
starts from a message event. The input port is not used on that path. Set the webhook
key so the engine can route the call.

Input port: input

This port is required. Send one object. Do not put secrets on this port. One Zendesk
Chat operation. Set operation plus the fields that operation needs. Do not put secrets
on this port. Example: {"operation":"send-message"}.

operation

Which official call to run. Accepted values: send-message or get-conversation or
list-conversations or update-visitor or list-agents or listen. Example: first verb.
Required.
Allowed values: send-message, get-conversation, list-conversations, update-visitor, list-agents, and listen.

conversation_id

Conversation id. Send-message requires it in the URL path. get-conversation requires it
in the URL path. Optional here. Required for send-message and get-conversation.
Allowed values: text.

user_id

User id. Update-visitor requires it in the URL path. Optional here. Required for
update-visitor.
Allowed values: text.

author

Message author {type, userId?}. send-message. Example: {"type":"business"}. Optional.
Allowed values: text.

filter

Filter. List-conversations can send it as a query parameter. Optional.
Allowed values: text.

page[size]

Page[size]. List-conversations can send it as a query parameter. Optional.
Allowed values: text.

givenName

GivenName. Update-visitor can send it in the JSON body. Optional.
Allowed values: text.

surname

Surname. Update-visitor can send it in the JSON body. Optional.
Allowed values: text.

email

Email. Update-visitor can send it in the JSON body. Optional.
Allowed values: text.

text

Message text for send-message. Nested as content.text. Example: Hello.
https://developer.zendesk.com/api-reference/conversations/conversations-api/messages/
Optional.
Allowed values: text.

type

Sunshine content type for send-message. Accepted values: text or image or file or
location or carousel or list or form or formResponse. Nested as content.type. Default
text. Optional.
Allowed values: text, image, file, location, carousel, list, form, and formResponse.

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

Default operation when INPUT omits operation. Accepted values: send-message,
get-conversation, list-conversations, update-visitor, list-agents, listen. Required.
Allowed values: send-message, get-conversation, list-conversations, update-visitor, list-agents, and listen.
Default: send-message.

API secret

Sunshine key id + secret (HTTP Basic). StudioQuack secret. Never log. Never put on
INPUT. Store this as a credential. Do not send it on the input. Required.
Allowed values: a secret.

Auth username

Sunshine Conversations / Zendesk Messaging key id (HTTP Basic username / JWT kid). Not
the secret; pair with the password config. Never log the secret. Required.
Allowed values: text.

app_id

Sunshine Conversations app id. Path {appId}. Required.
Allowed values: text.

Conversation ID

Conversation ID. Send-message requires it in the URL path. get-conversation requires it
in the URL path. Optional here. Required for send-message and get-conversation.
Allowed values: text.

Author

Message author {type, userId?}. send-message. Example: {"type":"business"}. Optional.
Allowed values: text.

Type

Sunshine content type for send-message. Accepted values: text or image or file or
location or carousel or list or form or formResponse. Nested as content.type. Default
text. Optional.
Allowed values: text, image, file, location, carousel, list, form, and formResponse.

Text

Message text for send-message. Nested as content.text. Example: Hello.
https://developer.zendesk.com/api-reference/conversations/conversations-api/messages/
Optional.
Allowed values: text.

Page[size]

Page[size]. List-conversations can send it as a query parameter. Optional.
Allowed values: text.

Filter

Filter. List-conversations can send it as a query parameter. Optional.
Allowed values: text.

User ID

User ID. Update-visitor requires it in the URL path. Optional here. Required for
update-visitor.
Allowed values: text.

Givenname

GivenName. Update-visitor can send it in the JSON body. Optional.
Allowed values: text.

Email

Email. Update-visitor can send it in the JSON body. Optional.
Allowed values: text.

Surname

Surname. Update-visitor can send it in the JSON body. Optional.
Allowed values: text.

Timeout (seconds)

Connect+read timeout for each official HTTPS call. Positive integer. Default 25. 0/blank
→ 25. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

Webhook Key

Webhook key. The engine uses this key to route an inbound webhook to this node.
Optional.
Allowed values: a webhook key.

Sunshine Webhook API Key

Provider webhook secret verified in constant time against inbound header X-API-Key.
Never logged. Store this as a credential. Do not send it on the input. Optional.
Allowed values: a secret.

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
