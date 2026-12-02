INTERCOM

What this node is for
Official Intercom REST. this node.

How it works
Bearer private-app or OAuth access token. baseUrl is https://{region} (api.intercom.io /
api.eu.intercom.io / api.au.intercom.io,
https://developers.intercom.com/docs/build-an-integration/learn-more/rest-apis).
extraHeaders send Intercom-Version: 2.16
(https://developers.intercom.com/docs/references/introduction). Legacy /users and /leads
collections are retired. Customer owns the workspace. Conversations are PII. Never log
access_token. Inbound webhooks: selecting the :listen operation (trigger.listen) via
webhook_key ($webhookKeyRef) blocks the canvas INPUT port and compiles as a
webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event). The
host comes from the settings, because the definition does not fix a single address. The
access_token setting is sent in the Authorization header as a bearer token. If
timeout_seconds is empty, the call waits 25 seconds. Each operation does one call. The
public Intercom reference that was open is REST API version 2.18. This node calls the
contact, company, conversation, message, and tag operations listed here, on the regional
host in the settings.

contact.create
Sends POST /contacts. This call has no required input fields of its own.

contact.get
Sends GET /contacts/{id}. This call needs id.

contact.list
Sends GET /contacts. This call has no required input fields of its own.

contact.update
Sends PUT /contacts/{id}. This call needs id.

contact.delete
Sends DELETE /contacts/{id}. This call needs id.

company.create
Sends POST /companies. This call has no required input fields of its own.

company.get
Sends GET /companies/{id}. This call needs id.

company.list
Sends GET /companies. This call has no required input fields of its own.

company.update
Sends PUT /companies/{id}. This call needs id.

company.listUsers
Sends GET /companies/{id}/contacts. This call needs id.

conversation.create
Sends POST /conversations. This call needs from, body.

conversation.reply
Sends POST /conversations/{conversation_id}/reply. This call needs conversation_id,
body.

conversation.list
Sends GET /conversations. This call has no required input fields of its own.

message.send
Sends POST /messages. This call needs message_type, body, from, to.

tag.add
Sends POST /contacts/{contact_id}/tags. This call needs contact_id, id.

trigger.listen
trigger.listen waits for an inbound event. It does not send an outbound HTTP call. Use
it when the workflow should start or resume from that event.

Input port: input
This port is required. Per-operation Intercom JSON keys. Create contact needs email or
external_id. trigger.listen does not call HTTP. Do not put access_token here. Example:
{"operation":"contact.get","id":"…"}.

operation
Overrides config. EXACT catalog verb including trigger.listen. trigger.listen (:listen
role) is configured on the node via webhook_key ($webhookKeyRef) for inbound webhooks
(blocks the canvas INPUT port).
This field is optional. The default is contact.create.
Allowed values: any text.

id
Contact, company, or tag id depending on the operation.
This field is optional.
Allowed values: any text.

contact_id
Contact id path for tag.add.
This field is optional.
Allowed values: any text.

role
Contact role. EXACT: user, lead. contact.create / contact.update.
This field is optional.
Allowed values: any text.

email
Contact email for contact.create / contact.update. Example: ada@example.com.
This field is optional.
Allowed values: any text.

external_id
Your user id. Official external_id. contact.create / contact.update.
This field is optional.
Allowed values: any text.

name
Contact or company name. contact.any / company.any.
This field is optional.
Allowed values: any text.

phone
Contact phone. contact.create / contact.update.
This field is optional.
Allowed values: any text.

custom_attributes
Custom attributes map for contact/company create and update.
This field is optional. The default is an empty object.
Allowed values: an object.

unsubscribed_from_emails
Official unsubscribed_from_emails. contact.create / contact.update.
This field is optional. The default is false.
Allowed values: yes or no.

company_id
Your company id. Official company_id for company.create / company.update.
This field is optional.
Allowed values: any text.

per_page
Page size for list operations. Example: 20.
This field is optional. The default is 0.
Allowed values: a number.

starting_after
Cursor for contact.list / conversation.list.
This field is optional.
Allowed values: any text.

page
Page number for company.list.
This field is optional. The default is 0.
Allowed values: a number.

from
Intercom from-object escape hatch for conversation.create and message.send. Purpose
fields from_type/from_id merge as from.type / from.id via bodyMap. Example:
{"type":"user","id":"123"}.
This field is optional. The default is an empty object.
Allowed values: an object.

body
HTML/plain body for conversation.create, conversation.reply, message.send.
This field is optional.
Allowed values: any text.

conversation_id
Conversation id path for conversation.reply.
This field is optional.
Allowed values: any text.

type
Reply author type for conversation.reply. EXACT: admin, user.
This field is optional.
Allowed values: any text.

admin_id
Admin id for conversation.reply when type=admin.
This field is optional.
Allowed values: any text.

message_type
conversation.reply message_type (comment, note) or message.send message_type (inapp,
email).
This field is optional.
Allowed values: any text.

subject
Email subject for message.send when message_type=email.
This field is optional.
Allowed values: any text.

to
Intercom to-object escape hatch for message.send. Purpose fields to_type/to_id merge as
to.type / to.id via bodyMap. Example: {"type":"user","id":"456"}.
This field is optional. The default is an empty object.
Allowed values: an object.

from_type
Sender type on conversation.create / message.send. Nested as from.type. EXACT common:
user, lead, admin, contact. Example: user.
This field is optional.
Allowed values: any text.

from_id
Sender id on conversation.create / message.send. Nested as from.id. Example: 123.
This field is optional.
Allowed values: any text.

to_type
Recipient type on message.send. Nested as to.type. EXACT common: user, lead, admin,
contact. Example: user.
This field is optional.
Allowed values: any text.

to_id
Recipient id on message.send. Nested as to.id. Example: 456.
This field is optional.
Allowed values: any text.

Output port: output
This port is required. Success: status=ok, http_status, data. Inbound webhook events
(:listen, X-Hub-Signature verified) emit normalized event data on output. Errors raise a
BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED,
HTTP_status, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
This field is optional.
Allowed values: any text.

http_status
Upstream status code.
This field is optional. The default is 0.
Allowed values: a number.

data
Provider JSON. Secrets never included.
This field is optional. The default is an empty object.
Allowed values: an object.

Settings

Operation
Default operation when input.operation is blank. Selecting trigger.listen (:listen role)
reveals webhook_key ($webhookKeyRef), blocks the canvas INPUT port, and compiles as a
webhook-triggered Message Start or Activity MESSAGE Boundary Event.
This setting is required. The default is contact.get.
Allowed values: contact.create (Contact Create), contact.get (Contact Get), contact.list
(Contact List), contact.update (Contact Update), contact.delete (Contact Delete),
company.create (Company Create), company.get (Company Get), company.list (Company List),
company.update (Company Update), company.listUsers (Company ListUsers),
conversation.create (Conversation Create), conversation.reply (Conversation Reply),
conversation.list (Conversation List), message.send (Message Send), tag.add (Tag Add),
or trigger.listen (Listen (Incoming)), which waits for an inbound event.

Access token
Stored name: access_token. Intercom private-app or OAuth access token. Sent as
Authorization: Bearer. Never log. Developer Hub. Keep it as a secret. Do not put it on
the input.
This setting is required.
Allowed values: a secret value.

Region
Workspace API host without scheme. US: api.intercom.io. EU: api.eu.intercom.io. AU:
api.au.intercom.io. Substituted into baseUrl https://{region}.
This setting is required. The default is api.intercom.io.
Allowed values: api.intercom.io, api.eu.intercom.io, or api.au.intercom.io.

Timeout (seconds)
Stored name: timeout_seconds. Per-request HTTP timeout. Positive number; <=0 → 25.
Webhooks must be answered in ~5s on ingress.
This setting is optional. The default is 25.
Allowed values: a number.

Webhook Key
Stored name: webhook_key. Engine Webhook API Key binding ($webhookKeyRef) routing
inbound HTTP webhooks to this node. Keep it as a secret. Do not put it on the input.
This setting is optional.
Allowed values: a webhook key from this product.

When the call fails
When the call fails, read the output and the run error. A success includes status. The
vendor body is in data when the call succeeds. Check every required setting, every
required input field, the host, and the credential. A rate limit or an HTTP error from
the vendor stops the call. The error text should not contain the secret.
