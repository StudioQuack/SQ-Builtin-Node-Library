DRIFT

What this node is for

Official Drift backend at https://driftapi.com (live 2026-08-20). Contacts are visitors,
not seats. Configure the app Events URL for inbound webhooks.

How it works

Choose the operation in the settings or send it on the input. The input value is the one
that runs when it is present.

The node sends the Access token on the Authorization header, with the prefix Bearer.

Calls go to https://driftapi.com.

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

Operations

contact.create
Create; required attributes.email. The node calls POST https://driftapi.com/contacts.
Required: email. The body also includes attributes, externalId, and name when those
values are set. Placement: email is placed at attributes.email, name is placed at
attributes.name, and externalId is placed at attributes.externalId.

contact.get
By id (one) or email (list). The node calls GET
https://driftapi.com/contacts/{contactId}. Text in braces is filled from the setting or
the input field with that name. Required: contactId.

contact.update
Patch attributes. The node calls PATCH https://driftapi.com/contacts/{contactId}. Text
in braces is filled from the setting or the input field with that name. Required:
contactId. The body also includes attributes, name, and email when those values are set.
Placement: name is placed at attributes.name and email is placed at attributes.email.

contact.delete
Delete contact. The node calls DELETE https://driftapi.com/contacts/{contactId}. Text in
braces is filled from the setting or the input field with that name. Required:
contactId.

contact.customAttributes
Attribute schema (all_contact_read scope). The node calls GET
https://driftapi.com/contacts/attributes.

conversation.list
Page conversations (limit at most 100, page_token, statusId). The node calls GET
https://driftapi.com/conversations/list. The query string includes limit, page_token,
and statusId.

message.send
Chat or private note. The node calls POST
https://driftapi.com/conversations/{conversationId}/messages. Text in braces is filled
from the setting or the input field with that name. Required: conversationId and body.
The body also includes type and attributes when those values are set. The node always
sends type to chat.

trigger.listen
Listen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
Per-operation fields. No tokens.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional. The value is text.
Allowed values: contact.create (Contact Create), contact.get (Contact Get),
contact.update (Contact Update), contact.delete (Contact Delete),
contact.customAttributes (Contact CustomAttributes), conversation.list (Conversation
List), message.send (Message Send), and trigger.listen (Listen (Incoming)). Default is
contact.create.

contactId
Drift contact id. Contact id. Required for contact.get, contact.update, and
contact.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

email
Contact email (PII); required by contact.create. Sent as attributes.email on
contact.create and contact.update. Example: jane@example.com. Required for
contact.create. On contact.create the node places it at attributes.email. On
contact.update the node places it at attributes.email.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

conversationId
Conversation id for message.send. Required for message.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

body
Chat message text for message.send. Official Drift body (the message, not a generic
blob). Example: Thanks for writing in. Required for message.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

externalId
Your system's id for the contact on contact.create, sent as attributes.externalId.
Example: crm-10042. Used when the operation is contact.create. On contact.create the
node places it at attributes.externalId.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

name
Contact display name on contact.create and contact.update, sent as attributes.name.
Example: Jane Doe. Used when the operation is contact.create and contact.update. On
contact.create the node places it at attributes.name. On contact.update the node places
it at attributes.name.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

attributes
Drift contact attributes object for contact.create and contact.update (Drift nests every
contact field under attributes); email, name and externalId inputs are merged into it.
Custom attribute keys come from contact.customAttributes. Example:
{"phone":"+14155550100", "company":"Acme"}. Used when the operation is contact.create,
contact.update, and message.send.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

limit
Query-string parameter limit for operation: conversation.list. Used when the operation
is conversation.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

page_token
Query-string parameter page_token for operation: conversation.list. Used when the
operation is conversation.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

statusId
Query-string parameter statusId for operation: conversation.list. Used when the
operation is conversation.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

type
Message type for message.send (required by Drift). Example: private_note. Used when the
operation is message.send.
Optional. The value is text.
Allowed values: chat, private_note; blank falls back to chat. Leave it empty to omit it.

Output port: output

You receive one object. status=ok + data. Inbound webhook events ( listen) emit
normalized event data on output.

status
ok on HTTP 2xx. Deleted. ready.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON. Contact wrapper, log id only. Message, do not log HTML.
Returned with the result. The value is an object.
Allowed values: an object.

Settings

Settings stay on the node. A secret is not returned on the output and should not be sent
on the input.

Operation
Default verb. Selecting trigger.listen reveals webhook_key (the webhook key), blocks the
input port, and compiles as a webhook-triggered Message Start or Activity MESSAGE
Boundary Event.
Required. The value is one of the listed choices.
Allowed values: contact.create (Contact Create), contact.get (Contact Get),
contact.update (Contact Update), contact.delete (Contact Delete),
contact.customAttributes (Contact CustomAttributes), conversation.list (Conversation
List), message.send (Message Send), and trigger.listen (Listen (Incoming)). Default is
contact.get.

Access token
Stored as accessToken. Drift Bearer token (OAuth or PAT). This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Timeout (seconds)
Stored as timeout_seconds. Per-request timeout. Default 25.
Optional. The value is a number.
Allowed values: a number. Default is 25.

Webhook Key
Stored as webhook_key. The webhook key that routes an inbound call to this node.
Optional. The value is a webhook key.
Allowed values: a webhook key. Leave it empty to omit it.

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
