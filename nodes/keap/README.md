KEAP

What this node is for

This node creates and updates Keap contacts, companies, notes, and tags. Bearer access_token (customer-supplied; node does not refresh OAuth). access_token is never logged or returned.

How it works

The node calls https://api.infusionsoft.com. The access token in settings is sent as a Bearer authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port. Listen operations do not call the provider. An incoming webhook starts the workflow, and the event is on the output port.

contact.upsert
Sends POST https://api.infusionsoft.com/crm/rest/v2/contacts. You must send email.

contact.get
Sends GET https://api.infusionsoft.com/crm/rest/v2/contacts/{contact_id}. You must send contact_id.

contact.list
Sends GET https://api.infusionsoft.com/crm/rest/v2/contacts. No input field is required beyond the settings.

contact.delete
Sends DELETE https://api.infusionsoft.com/crm/rest/v2/contacts/{contact_id}. You must send contact_id.

company.create
Sends POST https://api.infusionsoft.com/crm/rest/v2/companies. You must send company_name.

company.list
Sends GET https://api.infusionsoft.com/crm/rest/v2/companies. No input field is required beyond the settings.

contactNote.create
Sends POST https://api.infusionsoft.com/crm/rest/v2/contacts/{contact_id}/notes. You must send contact_id and body.

contactNote.get
Sends GET https://api.infusionsoft.com/crm/rest/v2/contacts/{contact_id}/notes/{note_id}. You must send contact_id and note_id.

contactNote.list
Sends GET https://api.infusionsoft.com/crm/rest/v2/contacts/{contact_id}/notes. You must send contact_id.

contactNote.update
Sends PATCH https://api.infusionsoft.com/crm/rest/v2/contacts/{contact_id}/notes/{note_id}. You must send contact_id and note_id.

contactNote.delete
Sends DELETE https://api.infusionsoft.com/crm/rest/v2/contacts/{contact_id}/notes/{note_id}. You must send contact_id and note_id.

contactTag.add
Sends POST https://api.infusionsoft.com/crm/rest/v2/tags/{tag_id}/contacts:applyTags. You must send tag_id and contact_ids.

contactTag.remove
Sends POST https://api.infusionsoft.com/crm/rest/v2/tags/{tag_id}/contacts:removeTags. You must send tag_id and contact_ids.

contactTag.list
Sends GET https://api.infusionsoft.com/crm/rest/v2/tags/{tag_id}/contacts. You must send tag_id.

ecommerce.order.create
Sends POST https://api.infusionsoft.com/crm/rest/v2/orders. You must send contact_id and order_items.

ecommerce.order.get
Sends GET https://api.infusionsoft.com/crm/rest/v2/orders/{order_id}. You must send order_id.

ecommerce.order.list
Sends GET https://api.infusionsoft.com/crm/rest/v2/orders. No input field is required beyond the settings.

ecommerce.order.delete
Sends DELETE https://api.infusionsoft.com/crm/rest/v2/orders/{order_id}. You must send order_id.

ecommerce.product.create
Sends POST https://api.infusionsoft.com/crm/rest/v2/products. You must send product_name.

ecommerce.product.get
Sends GET https://api.infusionsoft.com/crm/rest/v2/products/{product_id}. You must send product_id.

ecommerce.product.list
Sends GET https://api.infusionsoft.com/crm/rest/v2/products. No input field is required beyond the settings.

ecommerce.product.delete
Sends DELETE https://api.infusionsoft.com/crm/rest/v2/products/{product_id}. You must send product_id.

email.send
Sends POST https://api.infusionsoft.com/crm/rest/v2/emails:send. You must send contact_ids, subject, and html_body.

email.listSent
Sends GET https://api.infusionsoft.com/crm/rest/v2/emails. No input field is required beyond the settings.

email.record
Sends POST https://api.infusionsoft.com/crm/rest/v2/emails. You must send contact_id.

file.upload
Sends POST https://api.infusionsoft.com/crm/rest/v2/files. You must send file, file_name, and file_association.

file.list
Sends GET https://api.infusionsoft.com/crm/rest/v2/files. No input field is required beyond the settings.

file.delete
Sends DELETE https://api.infusionsoft.com/crm/rest/v2/files/{file_id}. You must send file_id.

trigger.listen
Incoming webhook. The node does not call the provider. Set the webhook key and the provider secret in settings. The event arrives on the output port.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put access_token here. Nested Keap arrays (email_addresses, phone_numbers, order_items, contact_ids) as documented. file.upload uses type file (ref-id). Example: {"operation":"contact.get","contact_id":"123"}.

operation
Overrides config operation when non-blank. EXACT catalog verbs including trigger.listen. trigger.listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (hides the input port).
Optional. Text.
Allowed values: contact.upsert (Contact Upsert), contact.get (Contact Get), contact.list (Contact List), contact.delete (Contact Delete), company.create (Company Create), company.list (Company List), contactNote.create (ContactNote Create), contactNote.get (ContactNote Get), contactNote.list (ContactNote List), contactNote.update (ContactNote Update), contactNote.delete (ContactNote Delete), contactTag.add (ContactTag Add), contactTag.remove (ContactTag Remove), contactTag.list (ContactTag List), ecommerce.order.create (Ecommerce Order Create), ecommerce.order.get (Ecommerce Order Get), ecommerce.order.list (Ecommerce Order List), ecommerce.order.delete (Ecommerce Order Delete), ecommerce.product.create (Ecommerce Product Create), ecommerce.product.get (Ecommerce Product Get), ecommerce.product.list (Ecommerce Product List), ecommerce.product.delete (Ecommerce Product Delete), email.send (Email Send), email.listSent (Email ListSent), email.record (Email Record), file.upload (File Upload), file.list (File List), file.delete (File Delete), or trigger.listen (Listen (Incoming)).

contact_id
Path id for contact / note / order parent.
Optional. Text. Required when you run contact.get, contact.delete, contactNote.create, contactNote.get, contactNote.list, or contactNote.update and 3 more.
Allowed values: Text this field accepts. Leave it empty to omit it.

given_name
Official given_name for contact.upsert. Example: Ada.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

family_name
Official family_name for contact.upsert.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

email
contact.upsert email. Wired to email_addresses[0].email. field EMAIL1 comes from config email_field. Example: ada@example.com. On contact.upsert, the node writes it to email_addresses[0].email.
Optional. Text. Required when you run contact.upsert.
Allowed values: Text this field accepts. Leave it empty to omit it.

email_field
contact.upsert email_addresses[0].field. EXACT: EMAIL1 or EMAIL2 or EMAIL3. Config default EMAIL1. On contact.upsert, the node writes it to email_addresses[0].field.
Optional. Text.
Allowed values: EMAIL1 or EMAIL2 or EMAIL3.

email_addresses
contact.upsert one email_addresses object escape hatch {email, field, opt_in_reason} merged into [0]. Named email/email_field win. Docs require field (EMAIL1 to EMAIL3). On contact.upsert, the node writes it to email_addresses[0].
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

phone
contact.upsert phone. Wired to phone_numbers[0].number. field PHONE1 comes from config phone_field. On contact.upsert, the node writes it to phone_numbers[0].number.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

phone_field
contact.upsert phone_numbers[0].field. EXACT: PHONE1 or PHONE2 or PHONE3 or PHONE4 or PHONE5. Config default PHONE1. On contact.upsert, the node writes it to phone_numbers[0].field.
Optional. Text.
Allowed values: PHONE1 or PHONE2 or PHONE3 or PHONE4 or PHONE5.

phone_numbers
contact.upsert one phone_numbers object escape hatch {number, field} merged into [0]. Named phone/phone_field win. Docs require field (PHONE1 to PHONE5). On contact.upsert, the node writes it to phone_numbers[0].
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

company_id
Existing company id.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

custom_fields
Extra Contact JSON fields.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

page_size
List page size. Clamp 1 to 1000.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

page_token
Next-page token.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

filter
Provider filter expression.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

company_name
Required for company.create.
Optional. Text. Required when you run company.create.
Allowed values: Text this field accepts. Leave it empty to omit it.

note_id
Note path id.
Optional. Text. Required when you run contactNote.get, contactNote.update, or contactNote.delete.
Allowed values: Text this field accepts. Leave it empty to omit it.

title
Note or order title.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

body
Note body (PII, do not log).
Optional. Text. Required when you run contactNote.create.
Allowed values: Text this field accepts. Leave it empty to omit it.

tag_id
Tag path id.
Optional. Text. Required when you run contactTag.add, contactTag.remove, or contactTag.list.
Allowed values: Text this field accepts. Leave it empty to omit it.

contact_ids
Contact ids for email.send and contactTag.add/remove.
Optional. List. Required when you run contactTag.add, contactTag.remove, or email.send.
Allowed values: A list. Leave it empty to omit it.

order_id
Order path id.
Optional. Text. Required when you run ecommerce.order.get or ecommerce.order.delete.
Allowed values: Text this field accepts. Leave it empty to omit it.

order_date
ISO date as documented.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

order_items
Line items (product id, qty, price).
Optional. List. Required when you run ecommerce.order.create.
Allowed values: A list. Leave it empty to omit it.

order_title
Order title.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

order_type
Order type for ecommerce.order.create (Keap requires it on order creation). EXACT: Online or Offline. Example: Offline.
Optional. Text.
Allowed values: Online or Offline.

product_id
Product path id.
Optional. Text. Required when you run ecommerce.product.get or ecommerce.product.delete.
Allowed values: Text this field accepts. Leave it empty to omit it.

product_name
Required for product.create.
Optional. Text. Required when you run ecommerce.product.create.
Allowed values: Text this field accepts. Leave it empty to omit it.

product_price
Price.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

product_short_desc
Description.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

subject
Email subject for email.send / email.record.
Optional. Text. Required when you run email.send.
Allowed values: Text this field accepts. Leave it empty to omit it.

html_body
HTML body for email.send / email.record. Official html_content is not used; this API accepts html_body on emails:send.
Optional. Text. Required when you run email.send.
Allowed values: Text this field accepts. Leave it empty to omit it.

plain_text_body
Plain text for email.send. Official plain_text_body.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

user_id
Keap user id the email is sent from on email.send (the sender; Keap requires it to send). Find it via GET /crm/rest/v2/users. Example: 1.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

file
File payload for file.upload. Send a stored file reference, not the raw bytes.
Optional. File reference. Required when you run file.upload.
Allowed values: A file reference the product already stores, not the raw file bytes. Leave it empty to omit it.

file_name
Filename for upload.
Optional. Text. Required when you run file.upload.
Allowed values: Text this field accepts. Leave it empty to omit it.

file_association
e.g. CONTACT.
Optional. Text. Required when you run file.upload.
Allowed values: Text this field accepts. Leave it empty to omit it.

is_public
Default false.
Optional. Yes or no.
Allowed values: Yes or no.

file_id
Path id for file.delete.
Optional. Text. Required when you run file.delete.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (provider JSON). Inbound webhook events (:listen) emit normalized event data on output. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

http_status
Upstream status code.
Present when the result includes it. Number.
Allowed values: A number.

data
Provider JSON. Do not log emails, phones, or secrets.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Default operation when input.operation is blank. EXACT catalog verbs. Selecting trigger.listen (:listen role) reveals webhook_key (the webhook key), hides the input port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required. Choice. Default is contact.get.
Allowed values: contact.upsert (Contact Upsert), contact.get (Contact Get), contact.list (Contact List), contact.delete (Contact Delete), company.create (Company Create), company.list (Company List), contactNote.create (ContactNote Create), contactNote.get (ContactNote Get), contactNote.list (ContactNote List), contactNote.update (ContactNote Update), contactNote.delete (ContactNote Delete), contactTag.add (ContactTag Add), contactTag.remove (ContactTag Remove), contactTag.list (ContactTag List), ecommerce.order.create (Ecommerce Order Create), ecommerce.order.get (Ecommerce Order Get), ecommerce.order.list (Ecommerce Order List), ecommerce.order.delete (Ecommerce Order Delete), ecommerce.product.create (Ecommerce Product Create), ecommerce.product.get (Ecommerce Product Get), ecommerce.product.list (Ecommerce Product List), ecommerce.product.delete (Ecommerce Product Delete), email.send (Email Send), email.listSent (Email ListSent), email.record (Email Record), file.upload (File Upload), file.list (File List), file.delete (File Delete), or trigger.listen (Listen (Incoming)).

Access token
Stored as access_token. Keap OAuth access token (StudioQuack secret). Sent as Authorization: Bearer. Never log or place on input. Token URL: https://api.infusionsoft.com/token.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Email field
Stored as email_field. Default email_addresses[0].field for contact.upsert. EXACT EMAIL1 or EMAIL2 or EMAIL3. On contact.upsert, the node writes it to email_addresses[0].field.
Optional. Text. Default is EMAIL1.
Allowed values: Text this field accepts. Leave it empty to omit it.

Phone field
Stored as phone_field. Default phone_numbers[0].field for contact.upsert. EXACT PHONE1 to PHONE5. On contact.upsert, the node writes it to phone_numbers[0].field.
Optional. Text. Default is PHONE1.
Allowed values: Text this field accepts. Leave it empty to omit it.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 then 30. Keep below the daemon invoke budget.
Optional. Number. Default is 30.
Allowed values: A number. Leave it empty to omit it.

Webhook Key
Stored as webhook_key. Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional. Webhook key.
Allowed values: The webhook key issued for this node.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
