SendGrid

What this node is for

SendGrid v3. Send-email takes flat to/cc/bcc/from/subject/text/html and nests them into personalizations[0] / from.email / content[0] or [1] via bodyMap. Bearer api_key. Never log api_key or message bodies. Inbound webhooks: selecting the :listen operation (listen) via webhook_key (the webhook key) blocks the canvas INPUT port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://api.sendgrid.com. The node sends the api_key setting as a bearer token in the Authorization header.

SendGrid documents mail send as POST /v3/mail/send with a bearer API key. The body needs personalizations and from.

Operations

send-email

Sends POST to /v3/mail/send. Required input: from, to. Body fields: personalizations, to, cc, bcc, from, from_name, subject, content, text, html, text_type, html_type, reply_to, attachments, template_id, categories, send_at, asm, mail_settings, tracking_settings. Body format: application/json.

upsert-contact

Sends PUT to /v3/marketing/contacts. Required input: contacts. Body fields: contacts, list_ids. Body format: application/json.

get-contact

Sends GET to /v3/marketing/contacts/{id}. Required input: id. Body format: application/json.

list-contacts

Sends GET to /v3/marketing/contacts. Body format: application/json.

delete-contact

Sends DELETE to /v3/marketing/contacts. Query fields: ids. Body format: application/json.

create-list

Sends POST to /v3/marketing/lists. Required input: name. Body fields: name. Body format: application/json.

get-list

Sends GET to /v3/marketing/lists/{id}. Required input: id. Body format: application/json.

list-lists

Sends GET to /v3/marketing/lists. Query fields: page_size, page_token. Body format: application/json.

update-list

Sends PATCH to /v3/marketing/lists/{id}. Required input: id. Body fields: name. Body format: application/json.

delete-list

Sends DELETE to /v3/marketing/lists/{id}. Required input: id. Query fields: delete_contacts. Body format: application/json.

listen

This operation does not send an HTTP request. An inbound message starts the workflow, and the input port is not used for that call.

Input port: input

This port is required. Send one object. One SendGrid operation. Set operation plus the fields that operation needs. Do not put secrets on this port. Example: {"operation":"send-email"}.

operation
Which official call to run. listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port). Example: first verb.
Required.
Allowed values: send-email, upsert-contact, get-contact, list-contacts, delete-contact, create-list, get-list, list-lists, update-list, delete-list, or listen.

from
send-email verified sender email. Wired to from.email. Required. Example: ada@example.com.
Optional.
Allowed values: text.

from_name
send-email from display name. Wired to from.name. Example: Ada.
Optional.
Allowed values: text.

to
send-email recipient email. Wired to personalizations[0].to[0].email. Required unless using the personalizations object escape hatch. Example: bob@example.com.
Optional.
Allowed values: text.

cc
send-email CC email. Wired to personalizations[0].cc[0].email. Example: cc@example.com.
Optional.
Allowed values: text.

bcc
send-email BCC email. Wired to personalizations[0].bcc[0].email. Example: bcc@example.com.
Optional.
Allowed values: text.

subject
send-email subject (root). Example: Your receipt.
Optional.
Allowed values: text.

text
send-email plain body. Wired to content[0].value. content[0].type comes from config text_type (default text/plain). HTML-only: set text too or use the content escape hatch. mapping html to content[1] leaves an empty content[0] slot if text is omitted.
Optional.
Allowed values: text.

html
send-email HTML body. Wired to content[1].value. content[1].type comes from config html_type (default text/html).
Optional.
Allowed values: text.

text_type
send-email content[0].type. Config default text/plain. Override only if you need a different MIME type.
Optional.
Default: text/plain.
Allowed values: text.

html_type
send-email content[1].type. Config default text/html.
Optional.
Default: text/html.
Allowed values: text.

content
send-email one content-part object escape hatch {type,value} merged into content[0]. Prefer text/html purpose fields (types from config defaults). Example: {"type":"text/plain","value":"Hi"}.
Optional.
Allowed values: an object.

personalizations
send-email personalizations object escape hatch (first item). Extra keys merge into personalizations[0]; named to/cc/bcc win. For many recipients send this as one personalization object {to:[{email}]}. Example: {"to":[{"email":"bob@example.com"}]}.
Optional.
Allowed values: an object.

id
Contact or list UUID. Purpose: operation input. Omit when unused.
Optional.
Allowed values: text.

ids
Comma-separated contact UUIDs for delete-contact. Purpose: operation input. Omit when unused.
Optional.
Allowed values: text.

name
Marketing list name. Purpose: operation input. Omit when unused.
Optional.
Allowed values: text.

attachments
send-email attachments [{content (base64), filename, type, disposition}]. Do not log content.
Optional.
Allowed values: a list.

contacts
upsert-contact contacts array (required). Each: email (required), first_name, last_name, custom_fields.
Optional.
Allowed values: a list.

list_ids
upsert-contact list_ids to add the contacts to. UUID strings.
Optional.
Allowed values: a list.

page_size
Query-string parameter page_size for operation: list-lists.
Optional.
Allowed values: a number.

page_token
Query-string parameter page_token for operation: list-lists.
Optional.
Allowed values: text.

delete_contacts
Query-string parameter delete_contacts for operation: delete-list.
Optional.
Allowed values: text.

reply_to
send-email reply_to {email, name}.
Optional.
Allowed values: an object.

template_id
Dynamic template id for send-email. When set, content may be omitted; use personalizations.dynamic_template_data.
Optional.
Allowed values: text.

categories
send-email categories (strings, max 10).
Optional.
Allowed values: a list.

send_at
send-email unix send_at (not more than 72h).
Optional.
Allowed values: a number.

asm
send-email ASM group {group_id, groups_to_display}.
Optional.
Allowed values: an object.

mail_settings
send-email mail_settings object.
Optional.
Allowed values: an object.

tracking_settings
send-email tracking_settings object.
Optional.
Allowed values: an object.

Output port: output

You receive one object on this port when the node finishes. Result object. Success: {status:'ok', http_status, data}. Inbound webhook events (:listen) emit normalized event data on output. Secrets never appear. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
Present on HTTP success.
Optional.
Allowed values: ok.

http_status
Upstream HTTP status. Example: 200.
Optional.
Allowed values: a number.

data
Parsed JSON body from the provider, or raw text if not JSON. Never contains secrets.
Optional.
Allowed values: an object.

Settings

Operation
Default operation when INPUT omits operation. Selecting listen (:listen role) reveals webhook_key (the webhook key), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required.
Default: send-email.
Allowed values: send-email:Send Email, upsert-contact:Upsert Contact, get-contact:Get Contact, list-contacts:List Contacts, delete-contact:Delete Contact, create-list:Create List, get-list:Get List, list-lists:List Lists, update-list:Update List, delete-list:Delete List, or listen:Listen (Incoming):listen.

API key
SendGrid API key. Header Authorization: Bearer. StudioQuack secret. Never log. Never put on INPUT.
Required.
Allowed values: a secret. Do not put this value on the input port.

from
Default verified sender email for send-email (from.email) when INPUT omits from.
Optional.
Allowed values: text.

Text type
Default MIME type for send-email content[0]. Official text/plain.
Optional.
Default: text/plain.
Allowed values: text.

Html type
Default MIME type for send-email content[1]. Official text/html.
Optional.
Default: text/html.
Allowed values: text.

Content
send-email one content-part object escape hatch {type,value} merged into content[0]. Prefer text/html purpose fields (types from config defaults). Example: {"type":"text/plain","value":"Hi"}.
Optional.
Allowed values: an object.

Attachments
send-email attachments [{content (base64), filename, type, disposition}]. Do not log content.
Optional.
Allowed values: a list.

From Name
send-email from display name. Wired to from.name. Example: Ada.
Optional.
Allowed values: text.

to
send-email recipient email. Wired to personalizations[0].to[0].email. Required unless using the personalizations object escape hatch. Example: bob@example.com.
Optional.
Allowed values: text.

Text
send-email plain body. Wired to content[0].value. content[0].type comes from config text_type (default text/plain). HTML-only: set text too or use the content escape hatch. mapping html to content[1] leaves an empty content[0] slot if text is omitted.
Optional.
Allowed values: text.

Mail Settings
send-email mail_settings object.
Optional.
Allowed values: an object.

Cc
send-email CC email. Wired to personalizations[0].cc[0].email. Example: cc@example.com.
Optional.
Allowed values: text.

Personalizations
send-email personalizations object escape hatch (first item). Extra keys merge into personalizations[0]; named to/cc/bcc win. For many recipients send this as one personalization object {to:[{email}]}. Example: {"to":[{"email":"bob@example.com"}]}.
Optional.
Allowed values: an object.

Categories
send-email categories (strings, max 10).
Optional.
Allowed values: a list.

Tracking Settings
send-email tracking_settings object.
Optional.
Allowed values: an object.

Html
send-email HTML body. Wired to content[1].value. content[1].type comes from config html_type (default text/html).
Optional.
Allowed values: text.

Subject
send-email subject (root). Example: Your receipt.
Optional.
Allowed values: text.

Reply to
send-email reply_to {email, name}.
Optional.
Allowed values: an object.

Bcc
send-email BCC email. Wired to personalizations[0].bcc[0].email. Example: bcc@example.com.
Optional.
Allowed values: text.

Template ID
Dynamic template id for send-email. When set, content may be omitted; use personalizations.dynamic_template_data.
Optional.
Allowed values: text.

Send At
send-email unix send_at (not more than 72h).
Optional.
Allowed values: a number.

Asm
send-email ASM group {group_id, groups_to_display}.
Optional.
Allowed values: an object.

List Ids
upsert-contact list_ids to add the contacts to. UUID strings.
Optional.
Allowed values: a list.

Contacts
upsert-contact contacts array (required). Each: email (required), first_name, last_name, custom_fields.
Optional.
Allowed values: a list.

ID
Contact or list UUID. Purpose: operation input. Omit when unused.
Optional.
Allowed values: text.

Ids
Comma-separated contact UUIDs for delete-contact. Purpose: operation input. Omit when unused.
Optional.
Allowed values: text.

Name
Marketing list name. Purpose: operation input. Omit when unused.
Optional.
Allowed values: text.

Page Token
Query-string parameter page_token for operation: list-lists.
Optional.
Allowed values: text.

Page Size
Query-string parameter page_size for operation: list-lists.
Optional.
Allowed values: a number.

Delete Contacts
Query-string parameter delete_contacts for operation: delete-list.
Optional.
Allowed values: text.

Timeout (seconds)
Connect+read timeout for each official HTTPS call. Positive integer. Default 25. 0/blank becomes 25.
Optional.
Default: 25.
Allowed values: a number.

Webhook Key
Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional.
Allowed values: a webhook key for this environment.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
