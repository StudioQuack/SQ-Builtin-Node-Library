KEAP

What this node is for

Official Keap REST v2 at https://api.infusionsoft.com. Bearer access_token
(customer-supplied; node does not refresh OAuth). Contacts/emails are PII.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the Access token on the Authorization header, with the prefix Bearer.

Calls go to https://api.infusionsoft.com.

Timeout (seconds) limits how long the node waits. A blank or non-positive value uses 30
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

contact.upsert
Create contact (email in email_addresses[]). Duplicate handling is Keap-side; prefer
get-by-email then PATCH when the operator needs strict upsert. The node calls POST
https://api.infusionsoft.com/crm/rest/v2/contacts. Required: email. The body also
includes given_name, family_name, email_field, email_addresses, phone, phone_field,
phone_numbers, company_id, and custom_fields when those values are set. Placement:
email_addresses is placed at email_addresses[0], email is placed at
email_addresses[0].email, email_field is placed at email_addresses[0].field,
phone_numbers is placed at phone_numbers[0], phone is placed at phone_numbers[0].number,
and phone_field is placed at phone_numbers[0].field.

contact.get
Fetch one contact. The node calls GET
https://api.infusionsoft.com/crm/rest/v2/contacts/{contact_id}. Text in braces is filled
from the setting or the input field with that name. Required: contact_id.

contact.list
Page contacts (page_size, page_token, filter). The node calls GET
https://api.infusionsoft.com/crm/rest/v2/contacts. The query string includes page_size,
page_token, and filter.

contact.delete
Delete contact. The node calls DELETE
https://api.infusionsoft.com/crm/rest/v2/contacts/{contact_id}. Text in braces is filled
from the setting or the input field with that name. Required: contact_id.

company.create
Create company. The node calls POST https://api.infusionsoft.com/crm/rest/v2/companies.
Required: company_name. The body also includes email when those values are set.

company.list
Page companies. The node calls GET https://api.infusionsoft.com/crm/rest/v2/companies.
The query string includes page_size, page_token, and filter.

contactNote.create
Add note. The node calls POST
https://api.infusionsoft.com/crm/rest/v2/contacts/{contact_id}/notes. Text in braces is
filled from the setting or the input field with that name. Required: contact_id and
body. The body also includes title when those values are set.

contactNote.get
Fetch one note. The node calls GET
https://api.infusionsoft.com/crm/rest/v2/contacts/{contact_id}/notes/{note_id}. Text in
braces is filled from the setting or the input field with that name. Required:
contact_id and note_id.

contactNote.list
List notes. The node calls GET
https://api.infusionsoft.com/crm/rest/v2/contacts/{contact_id}/notes. Text in braces is
filled from the setting or the input field with that name. Required: contact_id. The
query string includes page_size and page_token.

contactNote.update
Update note. The node calls PATCH
https://api.infusionsoft.com/crm/rest/v2/contacts/{contact_id}/notes/{note_id}. Text in
braces is filled from the setting or the input field with that name. Required:
contact_id and note_id. The body also includes title and body when those values are set.

contactNote.delete
Delete note. The node calls DELETE
https://api.infusionsoft.com/crm/rest/v2/contacts/{contact_id}/notes/{note_id}. Text in
braces is filled from the setting or the input field with that name. Required:
contact_id and note_id.

contactTag.add
Apply tag to contact ids. The node calls POST
https://api.infusionsoft.com/crm/rest/v2/tags/{tag_id}/contacts:applyTags. Text in
braces is filled from the setting or the input field with that name. Required: tag_id
and contact_ids.

contactTag.remove
Remove tag from contact ids. The node calls POST
https://api.infusionsoft.com/crm/rest/v2/tags/{tag_id}/contacts:removeTags. Text in
braces is filled from the setting or the input field with that name. Required: tag_id
and contact_ids.

contactTag.list
Contacts that have the tag. The node calls GET
https://api.infusionsoft.com/crm/rest/v2/tags/{tag_id}/contacts. Text in braces is
filled from the setting or the input field with that name. Required: tag_id. The query
string includes page_size and page_token.

ecommerce.order.create
Create order. The node calls POST https://api.infusionsoft.com/crm/rest/v2/orders.
Required: contact_id and order_items. The body also includes order_date, order_title,
and order_type when those values are set.

ecommerce.order.get
Fetch order. The node calls GET
https://api.infusionsoft.com/crm/rest/v2/orders/{order_id}. Text in braces is filled
from the setting or the input field with that name. Required: order_id.

ecommerce.order.list
Page orders. The node calls GET https://api.infusionsoft.com/crm/rest/v2/orders. The
query string includes page_size, page_token, and filter.

ecommerce.order.delete
Delete order. The node calls DELETE
https://api.infusionsoft.com/crm/rest/v2/orders/{order_id}. Text in braces is filled
from the setting or the input field with that name. Required: order_id.

ecommerce.product.create
Create product. The node calls POST https://api.infusionsoft.com/crm/rest/v2/products.
Required: product_name. The body also includes product_price and product_short_desc when
those values are set.

ecommerce.product.get
Fetch product. The node calls GET
https://api.infusionsoft.com/crm/rest/v2/products/{product_id}. Text in braces is filled
from the setting or the input field with that name. Required: product_id.

ecommerce.product.list
Page products. The node calls GET https://api.infusionsoft.com/crm/rest/v2/products. The
query string includes page_size, page_token, and filter.

ecommerce.product.delete
Delete product. The node calls DELETE
https://api.infusionsoft.com/crm/rest/v2/products/{product_id}. Text in braces is filled
from the setting or the input field with that name. Required: product_id.

email.send
Send email to contacts (consent required). The node calls POST
https://api.infusionsoft.com/crm/rest/v2/emails:send. Required: contact_ids, subject,
and html_body. The body also includes plain_text_body and user_id when those values are
set.

email.listSent
List recorded emails. The node calls GET
https://api.infusionsoft.com/crm/rest/v2/emails. The query string includes page_size,
page_token, and filter.

email.record
Record an email without sending. The node calls POST
https://api.infusionsoft.com/crm/rest/v2/emails. Required: contact_id. The body also
includes subject and html_body when those values are set.

file.upload
Multipart create file. The node calls POST
https://api.infusionsoft.com/crm/rest/v2/files. Required: file, file_name, and
file_association. The body also includes contact_id and is_public when those values are
set. The body is form fields.

file.list
List files. The node calls GET https://api.infusionsoft.com/crm/rest/v2/files. The query
string includes page_size, page_token, and filter.

file.delete
Delete file. The node calls DELETE
https://api.infusionsoft.com/crm/rest/v2/files/{file_id}. Text in braces is filled from
the setting or the input field with that name. Required: file_id.

trigger.listen
Listen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
Per-operation fields. Do not put access_token here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: contact.upsert (Contact Upsert), contact.get (Contact Get), contact.list
(Contact List), contact.delete (Contact Delete), company.create (Company Create),
company.list (Company List), contactNote.create (ContactNote Create), contactNote.get
(ContactNote Get), contactNote.list (ContactNote List), contactNote.update (ContactNote
Update), contactNote.delete (ContactNote Delete), contactTag.add (ContactTag Add),
contactTag.remove (ContactTag Remove), contactTag.list (ContactTag List),
ecommerce.order.create (Ecommerce Order Create), ecommerce.order.get (Ecommerce Order
Get), ecommerce.order.list (Ecommerce Order List), ecommerce.order.delete (Ecommerce
Order Delete), ecommerce.product.create (Ecommerce Product Create),
ecommerce.product.get (Ecommerce Product Get), ecommerce.product.list (Ecommerce Product
List), ecommerce.product.delete (Ecommerce Product Delete), email.send (Email Send),
email.listSent (Email ListSent), email.record (Email Record), file.upload (File Upload),
file.list (File List), file.delete (File Delete), trigger.listen (Listen (Incoming)).
Default is contact.upsert.

contact_id
Path id for contact and note and order parent. Path id. Parent contact. Order contact.
Contact. Required for contact.get, contact.delete, contactNote.create, contactNote.get,
contactNote.list, contactNote.update, contactNote.delete, ecommerce.order.create, and
email.record.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

given_name
Official given_name for contact.upsert. Example: Ada. Used when the operation is
contact.upsert.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

family_name
Official family_name for contact.upsert. Used when the operation is contact.upsert.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

email
contact.upsert email. Wired to email_addresses[0].email. field EMAIL1 comes from config
email_field. Example: ada@example.com. Required for contact.upsert. On contact.upsert
the node places it at email_addresses[0].email.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

email_field
contact.upsert email_addresses[0].field. Config default EMAIL1. Used when the operation
is contact.upsert. On contact.upsert the node places it at email_addresses[0].field.
Optional. The value is text.
Allowed values: EMAIL1, EMAIL2, EMAIL3. Default is EMAIL1.

email_addresses
contact.upsert one email_addresses object escape hatch {email, field, opt_in_reason}
merged into [0]. Named email/email_field win. Docs require field (EMAIL1, EMAIL3). Used
when the operation is contact.upsert. On contact.upsert the node places it at
email_addresses[0].
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

phone
contact.upsert phone. Wired to phone_numbers[0].number. field PHONE1 comes from config
phone_field. Used when the operation is contact.upsert. On contact.upsert the node
places it at phone_numbers[0].number.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

phone_field
contact.upsert phone_numbers[0].field. Config default PHONE1. Used when the operation is
contact.upsert. On contact.upsert the node places it at phone_numbers[0].field.
Optional. The value is text.
Allowed values: PHONE1, PHONE2, PHONE3, PHONE4, PHONE5. Default is PHONE1.

phone_numbers
contact.upsert one phone_numbers object escape hatch {number, field} merged into [0].
Named phone/phone_field win. Docs require field (PHONE1, PHONE5). Used when the
operation is contact.upsert. On contact.upsert the node places it at phone_numbers[0].
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

company_id
Existing company id. Used when the operation is contact.upsert.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

custom_fields
Extra Contact JSON fields. Extra JSON fields Keap documents for Contact. Used when the
operation is contact.upsert.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

page_size
List page size. Clamp 1, 1000. Default 50; clamp 1, 1000. Pagination. Used by 8
operations, including contact.list, company.list, contactNote.list, and contactTag.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

page_token
Next-page token. Next-page token from prior response. Pagination. Used by 8 operations,
including contact.list, company.list, contactNote.list, and contactTag.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

filter
Provider filter expression. Provider filter expression when documented. Used when the
operation is contact.list, company.list, ecommerce.order.list, ecommerce.product.list,
email.listSent, and file.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

company_name
Required for company.create. Company name.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

note_id
Note path id. Required for contactNote.get, contactNote.update, and contactNote.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

title
Note or order title. Note title. Update only. Used when the operation is
contactNote.create and contactNote.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

body
Note body (PII, do not log). Note body (PII possible, do not log). Update only. Required
for contactNote.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

tag_id
Tag path id. Required for contactTag.add, contactTag.remove, and contactTag.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

contact_ids
Contact ids for email.send and contactTag.add/remove. Required for contactTag.add,
contactTag.remove, and email.send.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

order_id
Order path id. Required for ecommerce.order.get and ecommerce.order.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

order_date
ISO date as documented. Used when the operation is ecommerce.order.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

order_items
Line items (product id, qty, price). Line items (product id, qty, price) per v2 Order
schema. Required for ecommerce.order.create.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

order_title
Order title. Used when the operation is ecommerce.order.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

order_type
Order type for ecommerce.order.create (Keap requires it on order creation). Example:
Offline. Used when the operation is ecommerce.order.create.
Optional. The value is text.
Allowed values: Online, Offline. Leave it empty to omit it.

product_id
Product path id. Required for ecommerce.product.get and ecommerce.product.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

product_name
Required for product.create. Required for ecommerce.product.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

product_price
Price. Used when the operation is ecommerce.product.create.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

product_short_desc
Description. Used when the operation is ecommerce.product.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

subject
Email subject for email.send and email.record. Required for email.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

html_body
HTML body for email.send and email.record. Official html_content is not used; this API
accepts html_body on emails:send. Required for email.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

plain_text_body
Plain text for email.send. Official plain_text_body. Used when the operation is
email.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

user_id
Keap user id the email is sent from on email.send (the sender; Keap requires it to
send). Find it via GET /crm/rest/v2/users. Example: 1. Used when the operation is
email.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

file
File payload for file.upload. Platform file ref-id (never inline bytes). Stored ref-id
of uploaded bytes if the engine materializes a copy; otherwise provider file id in id.
Required for file.upload.
Optional. The value is a file.
Allowed values: a file. Leave it empty to omit it.

file_name
Filename for upload. Required for file.upload.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

file_association
e.g. CONTACT. Required for file.upload.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

is_public
Default false. Used when the operation is file.upload.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

file_id
Path id for file.delete. Required for file.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (provider JSON). Inbound
webhook events ( listen) emit normalized event data on output.

status
Value for this call.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code. Provider status.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON. Do not log emails, phones, or secrets.
Returned with the result. The value is an object.
Allowed values: an object.

Settings

Settings stay on the node. A secret is not returned on the output and should not be sent
on the input.

Operation
Default operation when input.operation is blank. Selecting trigger.listen reveals
webhook_key (the webhook key), blocks the input port, and compiles as a
webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required. The value is one of the listed choices.
Allowed values: contact.upsert (Contact Upsert), contact.get (Contact Get), contact.list
(Contact List), contact.delete (Contact Delete), company.create (Company Create),
company.list (Company List), contactNote.create (ContactNote Create), contactNote.get
(ContactNote Get), contactNote.list (ContactNote List), contactNote.update (ContactNote
Update), contactNote.delete (ContactNote Delete), contactTag.add (ContactTag Add),
contactTag.remove (ContactTag Remove), contactTag.list (ContactTag List),
ecommerce.order.create (Ecommerce Order Create), ecommerce.order.get (Ecommerce Order
Get), ecommerce.order.list (Ecommerce Order List), ecommerce.order.delete (Ecommerce
Order Delete), ecommerce.product.create (Ecommerce Product Create),
ecommerce.product.get (Ecommerce Product Get), ecommerce.product.list (Ecommerce Product
List), ecommerce.product.delete (Ecommerce Product Delete), email.send (Email Send),
email.listSent (Email ListSent), email.record (Email Record), file.upload (File Upload),
file.list (File List), file.delete (File Delete), trigger.listen (Listen (Incoming)).
Default is contact.get.

Access token
Stored as access_token. Keap OAuth access token. Sent as Authorization: Bearer. Do not
put it on the input. Token URL: https://api.infusionsoft.com/token. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Email field
Stored as email_field. Default email_addresses[0].field for contact.upsert.
Optional. The value is text.
Allowed values: EMAIL1, EMAIL2, EMAIL3. Default is EMAIL1.

Phone field
Stored as phone_field. Default phone_numbers[0].field for contact.upsert.
Optional. The value is text.
Allowed values: PHONE1, PHONE5. Default is PHONE1.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 30.
Optional. The value is a number.
Allowed values: a number. Default is 30.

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
