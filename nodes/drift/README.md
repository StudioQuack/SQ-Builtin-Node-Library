DRIFT

What this node is for
This node uses the official Drift backend at https://driftapi.com (live 2026-08-20). Contacts
are visitors, not seats. Drift REST (Salesloft) . contacts and conversations.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is https://driftapi.com.
The node sends Access token in the Authorization header, after Bearer. A successful call returns
status ok, the HTTP status, and the provider body in data. Listen or trigger operations wait for
an incoming event instead of calling out.

Operations

contact.create
Contact Create. The node sends POST /contacts. Required: email.

contact.get
Contact Get. The node sends GET /contacts/contactId. Required: contactId.

contact.update
Contact Update. The node sends PATCH /contacts/contactId. Required: contactId.

contact.delete
Contact Delete. The node sends DELETE /contacts/contactId. Required: contactId.

contact.customAttributes
Contact CustomAttributes. The node sends GET /contacts/attributes. No extra field is required.

conversation.list
Conversation List. The node sends GET /conversations/list. No extra field is required.

message.send
Message Send. The node sends POST /conversations/conversationId/messages. Required:
conversationId, body.

trigger.listen
Listen (Incoming). This waits for an incoming event and does not call out.

Input port: input
This port is required. Send one object.

operation
Overrides config operation.
Optional. Text.
Allowed values: contact.create (Contact Create), contact.get (Contact Get), contact.update
(Contact Update), contact.delete (Contact Delete), contact.customAttributes (Contact
CustomAttributes), conversation.list (Conversation List), message.send (Message Send),
trigger.listen (Listen (Incoming)).

contactId
Drift contact id. Required for contact.get, contact.update, contact.delete.
Optional. Text.

email
Contact email (PII); required by contact.create. Sent as attributes.email on contact.create /
contact.update. Example: jane@example.com. Required for contact.create.
Optional. Text.

conversationId
Conversation id for message.send. Required for message.send.
Optional. Text.

body
Chat message text for message.send. Official Drift body (the message, not a generic blob).
Example: Thanks for writing in. Required for message.send.
Optional. Text.

externalId
Your system's id for the contact on contact.create, sent as attributes.externalId. Example:
crm-10042. Used by contact.create.
Optional. Text.

name
Contact display name on contact.create / contact.update, sent as attributes.name. Example: Jane
Doe. Used by contact.create, contact.update.
Optional. Text.

attributes
Drift contact attributes object for contact.create / contact.update (Drift nests every contact
field under attributes); email, name and externalId inputs are merged into it. Custom attribute
keys come from contact.customAttributes. Example: {"phone":"+14155550100","company":"Acme"}.
Used by contact.create, contact.update, message.send.
Optional. An object.

limit
Sent with the call as limit. Used by conversation.list.
Optional. A number.

page_token
Sent with the call as page token. Used by conversation.list.
Optional. Text.

statusId
Sent with the call as statusId. Used by conversation.list.
Optional. Text.

type
Message type for message.send (required by Drift). Accepted values: chat, private_note; blank
falls back to chat. Example: private_note. Used by message.send.
Optional. Text.

Output port: output
This port is required. You receive one object.

status
ok on HTTP 2xx.
Optional. Text.

http_status
Upstream status.
Optional. A number.

data
Provider JSON.
Optional. An object.

Settings

Operation
Default verb.
Required. A choice.
Allowed values: contact.create (Contact Create), contact.get (Contact Get), contact.update
(Contact Update), contact.delete (Contact Delete), contact.customAttributes (Contact
CustomAttributes), conversation.list (Conversation List), message.send (Message Send),
trigger.listen (Listen (Incoming)).

Access token
Drift Bearer token (OAuth or PAT). Never log. Store this as a secret. Do not send it on the
input.
Required. A secret.

Timeout (seconds)
Per-request timeout. Default 25.
Optional. A number.

Webhook Key
Identifies the incoming address for this node so an outside service can deliver events here. Use
it with a listen or trigger operation. Do not send this value on the input.
Optional. A webhook binding.
Shown when the operation is trigger.listen.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
