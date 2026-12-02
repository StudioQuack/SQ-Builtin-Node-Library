SENDGRID

What this node is for

SendGrid v3 at https://api.sendgrid.com. Bearer api_key. Never log api_key or message
bodies.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the API key on the Authorization header, with the prefix Bearer.

Calls go to https://api.sendgrid.com.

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

send-email
Transactional send. HTTP 202 with empty body on success. The node calls POST
https://api.sendgrid.com/v3/mail/send. Required: from and to. The body also includes
personalizations, cc, bcc, from_name, subject, content, text, html, text_type,
html_type, reply_to, attachments, template_id, categories, send_at, asm, mail_settings,
and tracking_settings when those values are set. The node nests 11 named fields into the
vendor body shape. The body is JSON.

upsert-contact
Insert or update up to 30 000 contacts and 6 MB. Async job_id. The node calls PUT
https://api.sendgrid.com/v3/marketing/contacts. Required: contacts. The body also
includes list_ids when those values are set. The body is JSON.

get-contact
Fetch by email and phone_number_id and external_id and anonymous_id (up to 100). The
node calls GET https://api.sendgrid.com/v3/marketing/contacts/{id}. Text in braces is
filled from the setting or the input field with that name. Required: id.

list-contacts
Up to 50 most recently uploaded contacts. Pagination is retired. The node calls GET
https://api.sendgrid.com/v3/marketing/contacts.

delete-contact
Delete by comma-separated contact UUIDs. Async job. The node calls DELETE
https://api.sendgrid.com/v3/marketing/contacts. The query string includes ids.

create-list
Create a static Marketing list. The node calls POST
https://api.sendgrid.com/v3/marketing/lists. Required: name. The body is JSON.

get-list
List metadata; optional contact_sample. The node calls GET
https://api.sendgrid.com/v3/marketing/lists/{id}. Text in braces is filled from the
setting or the input field with that name. Required: id.

list-lists
Page of lists (page_size, page_token). The node calls GET
https://api.sendgrid.com/v3/marketing/lists. The query string includes page_size and
page_token.

update-list
Rename a list. The node calls PATCH https://api.sendgrid.com/v3/marketing/lists/{id}.
Text in braces is filled from the setting or the input field with that name. Required:
id. The body also includes name when those values are set. The body is JSON.

delete-list
Delete list; delete_contacts=true also deletes members. The node calls DELETE
https://api.sendgrid.com/v3/marketing/lists/{id}. Text in braces is filled from the
setting or the input field with that name. Required: id. The query string includes
delete_contacts.

listen
Listen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
One SendGrid operation. Set operation plus the fields that operation needs.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: send-email (Send Email), upsert-contact (Upsert Contact), get-contact
(Get Contact), list-contacts (List Contacts), delete-contact (Delete Contact),
create-list (Create List), get-list (Get List), list-lists (List Lists), update-list
(Update List), delete-list (Delete List), listen (Listen (Incoming)). Default is
send-email.

from
send-email verified sender email. Wired to from.email. Required. Example:
ada@example.com. Required for send-email. On send-email the node places it at
from.email.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

from_name
send-email from display name. Wired to from.name. Example: Ada. Used when the operation
is send-email. On send-email the node places it at from.name.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

to
send-email recipient email. Wired to personalizations[0].to[0].email. Required unless
using the personalizations object escape hatch. Example: bob@example.com. Required for
send-email. On send-email the node places it at personalizations[0].to[0].email.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

cc
send-email CC email. Wired to personalizations[0].cc[0].email. Example: cc@example.com.
Used when the operation is send-email. On send-email the node places it at
personalizations[0].cc[0].email.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

bcc
send-email BCC email. Wired to personalizations[0].bcc[0].email. Example:
bcc@example.com. Used when the operation is send-email. On send-email the node places it
at personalizations[0].bcc[0].email.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

subject
send-email subject (root). Example: Your receipt. Used when the operation is send-email.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

text
send-email plain body. Wired to content[0].value. content[0].type comes from config
text_type (default text/plain). HTML-only: set text too or use the content escape hatch,
mapping html to content[1] leaves an empty content[0] slot if text is omitted. Used when
the operation is send-email. On send-email the node places it at content[0].value.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

html
send-email HTML body. Wired to content[1].value. content[1].type comes from config
html_type (default text/html). Used when the operation is send-email. On send-email the
node places it at content[1].value.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

text_type
send-email content[0].type. Config default text/plain. Override only if you need a
different MIME type. Used when the operation is send-email. On send-email the node
places it at content[0].type.
Optional. The value is text.
Allowed values: text. Default is text/plain.

html_type
send-email content[1].type. Config default text/html. Used when the operation is
send-email. On send-email the node places it at content[1].type.
Optional. The value is text.
Allowed values: text. Default is text/html.

content
send-email one content-part object escape hatch {type, value} merged into content[0].
Prefer text/html purpose fields (types from config defaults). Example:
{"type":"text/plain", "value":"Hi"}. Used when the operation is send-email. On
send-email the node places it at content[0].
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

personalizations
send-email personalizations object escape hatch (first item). Extra keys merge into
personalizations[0]; named to/cc/bcc win. For many recipients send this as one
personalization object {to:[{email}]}. Example: {"to":[{"email":"bob@example.com"}]}.
Used when the operation is send-email. On send-email the node places it at
personalizations[0].
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

id
Contact or list UUID. Required for get-contact, get-list, update-list, and delete-list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

ids
Comma-separated contact UUIDs for delete-contact. Used when the operation is
delete-contact.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

name
Marketing list name. Required for create-list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

attachments
send-email attachments [{content (base64), filename, type, disposition}]. Do not log
content. Used when the operation is send-email.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

contacts
upsert-contact contacts array (required). Each: email (required), first_name, last_name,
custom_fields. Required for upsert-contact.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

list_ids
upsert-contact list_ids to add the contacts to. UUID strings. Used when the operation is
upsert-contact.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

page_size
Query-string parameter page_size for operation: list-lists. Used when the operation is
list-lists.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

page_token
Query-string parameter page_token for operation: list-lists. Used when the operation is
list-lists.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

delete_contacts
Query-string parameter delete_contacts for operation: delete-list. Used when the
operation is delete-list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

reply_to
send-email reply_to {email, name}. Used when the operation is send-email.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

template_id
Dynamic template id for send-email. When set, content may be omitted; use
personalizations.dynamic_template_data. Used when the operation is send-email.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

categories
send-email categories (strings, max 10). Used when the operation is send-email.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

send_at
send-email unix send_at (not more than 72h). Unix send-at. Used when the operation is
send-email.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

asm
send-email ASM group {group_id, groups_to_display}. Used when the operation is
send-email.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

mail_settings
send-email mail_settings object. Used when the operation is send-email.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

tracking_settings
send-email tracking_settings object. Used when the operation is send-email.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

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
webhook key), blocks the input port, and compiles as a webhook-triggered Message Start
or Activity MESSAGE Boundary Event.
Required. The value is one of the listed choices.
Allowed values: send-email (Send Email), upsert-contact (Upsert Contact), get-contact
(Get Contact), list-contacts (List Contacts), delete-contact (Delete Contact),
create-list (Create List), get-list (Get List), list-lists (List Lists), update-list
(Update List), delete-list (Delete List), listen (Listen (Incoming)). Default is
send-email.

API key
Stored as api_key. SendGrid API key. Header Authorization: Bearer. Do not put it on the
input. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

from
Default verified sender email for send-email (from.email) when INPUT omits from.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Text type
Stored as text_type. Default MIME type for send-email content[0]. Official text/plain.
Optional. The value is text.
Allowed values: text. Default is text/plain.

Html type
Stored as html_type. Default MIME type for send-email content[1]. Official text/html.
Optional. The value is text.
Allowed values: text. Default is text/html.

Content
send-email one content-part object escape hatch {type, value} merged into content[0].
Prefer text/html purpose fields (types from config defaults). Example:
{"type":"text/plain", "value":"Hi"}.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

Attachments
send-email attachments [{content (base64), filename, type, disposition}]. Do not log
content.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

From Name
Stored as from_name. send-email from display name. Wired to from.name. Example: Ada.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

to
send-email recipient email. Wired to personalizations[0].to[0].email. Required unless
using the personalizations object escape hatch. Example: bob@example.com.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Text
send-email plain body. Wired to content[0].value. content[0].type comes from config
text_type (default text/plain). HTML-only: set text too or use the content escape hatch,
mapping html to content[1] leaves an empty content[0] slot if text is omitted.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Mail Settings
Stored as mail_settings. send-email mail_settings object.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

Cc
send-email CC email. Wired to personalizations[0].cc[0].email. Example: cc@example.com.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Personalizations
send-email personalizations object escape hatch (first item). Extra keys merge into
personalizations[0]; named to/cc/bcc win. For many recipients send this as one
personalization object {to:[{email}]}. Example: {"to":[{"email":"bob@example.com"}]}.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

Categories
send-email categories (strings, max 10).
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

Tracking Settings
Stored as tracking_settings. send-email tracking_settings object.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

Html
send-email HTML body. Wired to content[1].value. content[1].type comes from config
html_type (default text/html).
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Subject
send-email subject (root). Example: Your receipt.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Reply to
Stored as reply_to. send-email reply_to {email, name}.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

Bcc
send-email BCC email. Wired to personalizations[0].bcc[0].email. Example:
bcc@example.com.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Template ID
Stored as template_id. Dynamic template id for send-email. When set, content may be
omitted; use personalizations.dynamic_template_data.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Send At
Stored as send_at. send-email unix send_at (not more than 72h).
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

Asm
send-email ASM group {group_id, groups_to_display}.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

List Ids
Stored as list_ids. upsert-contact list_ids to add the contacts to. UUID strings.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

Contacts
upsert-contact contacts array (required). Each: email (required), first_name, last_name,
custom_fields.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

ID
Contact or list UUID.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Ids
Comma-separated contact UUIDs for delete-contact.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Name
Marketing list name.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Page Token
Stored as page_token. Query-string parameter page_token for operation: list-lists.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Page Size
Stored as page_size. Query-string parameter page_size for operation: list-lists.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

Delete Contacts
Stored as delete_contacts. Query-string parameter delete_contacts for operation:
delete-list.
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
