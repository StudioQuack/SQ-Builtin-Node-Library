INTERCOM

What this node is for

This node creates and updates Intercom contacts, companies, and conversations. The host depends on the region in settings. Bearer private-app or OAuth access token. Inbound webhooks: selecting the :listen operation (trigger.listen) via webhook_key (the webhook key) hides the input port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

The node calls https://{region}. The access token in settings is sent as a Bearer authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port. Listen operations do not call the provider. An incoming webhook starts the workflow, and the event is on the output port.

contact.create
Sends POST https://{region}/contacts. No input field is required beyond the settings.

contact.get
Sends GET https://{region}/contacts/{id}. You must send id.

contact.list
Sends GET https://{region}/contacts. No input field is required beyond the settings.

contact.update
Sends PUT https://{region}/contacts/{id}. You must send id.

contact.delete
Sends DELETE https://{region}/contacts/{id}. You must send id.

company.create
Sends POST https://{region}/companies. No input field is required beyond the settings.

company.get
Sends GET https://{region}/companies/{id}. You must send id.

company.list
Sends GET https://{region}/companies. No input field is required beyond the settings.

company.update
Sends PUT https://{region}/companies/{id}. You must send id.

company.listUsers
Sends GET https://{region}/companies/{id}/contacts. You must send id.

conversation.create
Sends POST https://{region}/conversations. You must send from and body.

conversation.reply
Sends POST https://{region}/conversations/{conversation_id}/reply. You must send conversation_id and body.

conversation.list
Sends GET https://{region}/conversations. No input field is required beyond the settings.

message.send
Sends POST https://{region}/messages. You must send message_type, body, from, and to.

tag.add
Sends POST https://{region}/contacts/{contact_id}/tags. You must send contact_id and id.

trigger.listen
Incoming webhook. The node does not call the provider. Set the webhook key and the provider secret in settings. The event arrives on the output port.

Input port: input

This port is required. Send one object. Per-operation Intercom JSON keys. Create contact needs email or external_id. trigger.listen does not call HTTP. Do not put access_token here. Example: {"operation":"contact.get","id":"…"}.

operation
Overrides config. EXACT catalog verb including trigger.listen. trigger.listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (hides the input port).
Optional. Text.
Allowed values: contact.create (Contact Create), contact.get (Contact Get), contact.list (Contact List), contact.update (Contact Update), contact.delete (Contact Delete), company.create (Company Create), company.get (Company Get), company.list (Company List), company.update (Company Update), company.listUsers (Company ListUsers), conversation.create (Conversation Create), conversation.reply (Conversation Reply), conversation.list (Conversation List), message.send (Message Send), tag.add (Tag Add), or trigger.listen (Listen (Incoming)).

id
Contact, company, or tag id depending on the operation.
Optional. Text. Required when you run contact.get, contact.update, contact.delete, company.get, company.update, or company.listUsers and 1 more.
Allowed values: Text this field accepts. Leave it empty to omit it.

contact_id
Contact id path for tag.add.
Optional. Text. Required when you run tag.add.
Allowed values: Text this field accepts. Leave it empty to omit it.

role
Contact role. EXACT: user or lead. contact.create / contact.update.
Optional. Text.
Allowed values: user or lead.

email
Contact email for contact.create / contact.update. Example: ada@example.com.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

external_id
Your user id. Official external_id. contact.create / contact.update.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

name
Contact or company name. contact. / company..
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

phone
Contact phone. contact.create / contact.update.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

custom_attributes
Custom attributes map for contact/company create and update.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

unsubscribed_from_emails
Official unsubscribed_from_emails. contact.create / contact.update.
Optional. Yes or no.
Allowed values: Yes or no.

company_id
Your company id. Official company_id for company.create / company.update.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

per_page
Page size for list operations. Example: 20.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

starting_after
Cursor for contact.list / conversation.list.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

page
Page number for company.list.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

from
Intercom from-object escape hatch for conversation.create and message.send. Purpose fields from_type/from_id merge as from.type / from.id via bodyMap. Example: {"type":"user","id":"123"}.
Optional. Object. Required when you run conversation.create or message.send.
Allowed values: One object. Leave it empty to omit it.

body
HTML/plain body for conversation.create, conversation.reply, message.send.
Optional. Text. Required when you run conversation.create, conversation.reply, or message.send.
Allowed values: Text this field accepts. Leave it empty to omit it.

conversation_id
Conversation id path for conversation.reply.
Optional. Text. Required when you run conversation.reply.
Allowed values: Text this field accepts. Leave it empty to omit it.

type
Reply author type for conversation.reply. EXACT: admin or user.
Optional. Text.
Allowed values: admin or user.

admin_id
Admin id for conversation.reply when type=admin.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

message_type
conversation.reply message_type (comment or note) or message.send message_type (inapp or email).
Optional. Text. Required when you run message.send.
Allowed values: Text this field accepts. Leave it empty to omit it.

subject
Email subject for message.send when message_type=email.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

to
Intercom to-object escape hatch for message.send. Purpose fields to_type/to_id merge as to.type / to.id via bodyMap. Example: {"type":"user","id":"456"}.
Optional. Object. Required when you run message.send.
Allowed values: One object. Leave it empty to omit it.

from_type
Sender type on conversation.create / message.send. Nested as from.type. EXACT common: user or lead or admin or contact. Example: user. On conversation.create, the node writes it to from.type. On message.send, the node writes it to from.type.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

from_id
Sender id on conversation.create / message.send. Nested as from.id. Example: 123. On conversation.create, the node writes it to from.id. On message.send, the node writes it to from.id.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

to_type
Recipient type on message.send. Nested as to.type. EXACT common: user or lead or admin or contact. Example: user. On message.send, the node writes it to to.type.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

to_id
Recipient id on message.send. Nested as to.id. Example: 456. On message.send, the node writes it to to.id.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data. Inbound webhook events (:listen, X-Hub-Signature verified) emit normalized event data on output. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

http_status
Upstream status code.
Present when the result includes it. Number.
Allowed values: A number.

data
Provider JSON. Secrets never included.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Default operation when input.operation is blank. Selecting trigger.listen (:listen role) reveals webhook_key (the webhook key), hides the input port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required. Choice. Default is contact.get.
Allowed values: contact.create (Contact Create), contact.get (Contact Get), contact.list (Contact List), contact.update (Contact Update), contact.delete (Contact Delete), company.create (Company Create), company.get (Company Get), company.list (Company List), company.update (Company Update), company.listUsers (Company ListUsers), conversation.create (Conversation Create), conversation.reply (Conversation Reply), conversation.list (Conversation List), message.send (Message Send), tag.add (Tag Add), or trigger.listen (Listen (Incoming)).

Access token
Stored as access_token. Intercom private-app or OAuth access token. Sent as Authorization: Bearer. Never log. Developer Hub. Store this as a secret. Keep it off the input.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Region
Workspace API host without scheme. US: api.intercom.io. EU: api.eu.intercom.io. AU: api.au.intercom.io. Substituted into baseUrl https://{region}.
Required. Choice. Default is api.intercom.io.
Allowed values: api.intercom.io, api.eu.intercom.io, or api.au.intercom.io.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 then 25. Webhooks must be answered in ~5s on ingress.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

Webhook Key
Stored as webhook_key. Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional. Webhook key.
Allowed values: The webhook key issued for this node.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
