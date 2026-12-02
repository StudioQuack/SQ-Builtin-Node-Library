BREVO

What this node is for

Official Brevo REST API v3 at https://api.brevo.com/v3. Header api-key.

How it works

Use it for Brevo REST API v3. contacts, lists, transactional send. Calls go to https://api.brevo.com/v3. The node sends the header api-key set to the api_key setting, with no scheme added in front. Store it as a secret. It is never logged. Pick an operation, then send the fields that operation needs. trigger.listen does not call the service. It waits for a workflow message on a message start, catch, or boundary event. Brevo's current API docs say every v3 call goes to https://api.brevo.com/v3 and sends the key in the api-key header. JSON calls also send content-type application/json. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

contact.create
POST /contacts. Also sends email, ext_id, attributes, listIds, emailBlacklisted, smsBlacklisted, and updateEnabled.

contact.upsert
POST /contacts. Also sends email, ext_id, attributes, listIds, emailBlacklisted, smsBlacklisted, and updateEnabled.

contact.get
GET /contacts/{identifier}. Requires identifier.

contact.list
GET /contacts. Query fields: limit, offset, modifiedSince, and sort.

contact.update
PUT /contacts/{identifier}. Requires identifier. Also sends attributes, listIds, unlinkListIds, emailBlacklisted, and smsBlacklisted.

contact.delete
DELETE /contacts/{identifier}. Requires identifier.

contactAttribute.create
POST /contacts/attributes/{attributeCategory}/{attributeName}. Requires attributeCategory and attributeName. Also sends type, enumeration, value, and multiCategoryOptions.

contactAttribute.getAll
GET /contacts/attributes.

contactAttribute.update
PUT /contacts/attributes/{attributeCategory}/{attributeName}. Requires attributeCategory and attributeName. Also sends value, enumeration, and multiCategoryOptions.

contactAttribute.delete
DELETE /contacts/attributes/{attributeCategory}/{attributeName}. Requires attributeCategory and attributeName.

email.send
POST /smtp/email. Also sends sender, to, subject, htmlContent, textContent, replyTo, and tags.

email.sendTemplate
POST /smtp/email. Also sends templateId, to, params, and sender.

sender.create
POST /senders. Also sends name and email.

sender.list
GET /senders.

sender.delete
DELETE /senders/{senderId}. Requires senderId.

list.add
POST /contacts/lists/{listId}/contacts/add. Requires listId. Also sends emails and ids.

campaign.send
POST /emailCampaigns/{campaignId}/sendNow. Requires campaignId. Also sends _empty.

trigger.listen
This does not call the service. It waits for a workflow message. Use a message start event, a message catch event, or a message boundary event.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here.

operation
Overrides config operation when non-blank. EXACT: contact.create, contact.upsert, contact.get, contact.list, contact.update, contact.delete, contactAttribute.create, contactAttribute.getAll, contactAttribute.update, contactAttribute.delete, email.send, email.sendTemplate, sender.create, sender.list, sender.delete, list.add, campaign.send, trigger.listen.
Optional.
Allowed values: text.

identifier
Email or numeric contact id for get/update/delete. Path-encoded. Example: ada@example.com.
Optional on the form. Required for contact.get, contact.update, and contact.delete.
Allowed values: text.

email
Contact email for create/upsert. Minimize: this address only.
Optional.
Also sent on contact.create, contact.upsert, and sender.create.
Allowed values: text.

updateEnabled
For contact.upsert set true so POST /contacts updates an existing row. For contact.create leave false/omit.
Optional.
Also sent on contact.create and contact.upsert.
Allowed values: true or false.

attributes
Capitalized Brevo attribute map already defined in the account (FNAME, SMS, …). No government ids.
Optional.
Also sent on contact.create, contact.upsert, and contact.update.
Allowed values: an object.

listIds
List id array for create/update/add.
Optional.
Also sent on contact.create, contact.upsert, and contact.update.
Allowed values: an object.

listId
Target list id for list.add.
Optional on the form. Required for list.add.
Allowed values: text.

senderId
Sender id for sender.delete.
Optional on the form. Required for sender.delete.
Allowed values: text.

campaignId
Existing email campaign id for campaign.send.
Optional on the form. Required for campaign.send.
Allowed values: text.

templateId
Brevo template id for email.sendTemplate.
Optional.
Also sent on email.sendTemplate.
Allowed values: a number.

to
Recipients [{email, name?}]. Transactional only to consented addresses.
Optional.
Also sent on email.send and email.sendTemplate.
Allowed values: an object.

htmlContent
HTML body for email.send (or textContent).
Optional.
Also sent on email.send.
Allowed values: text.

attributeCategory
Attribute ops: normal, transactional, category, calculated, global.
Optional on the form. Required for contactAttribute.create, contactAttribute.update, and contactAttribute.delete.
Allowed values: text.

attributeName
Attribute name in the path.
Optional on the form. Required for contactAttribute.create, contactAttribute.update, and contactAttribute.delete.
Allowed values: text.

limit
contact.list page size (provider max 1000).
Optional.
Also sent on contact.list.
Allowed values: a number.

offset
contact.list offset.
Optional.
Also sent on contact.list.
Allowed values: a number.

ext_id
ext_id goes in the request body for contact.create, contact.upsert.
Optional.
Also sent on contact.create and contact.upsert.
Allowed values: text.

emailBlacklisted
emailBlacklisted goes in the request body for contact.create, contact.upsert, contact.update.
Optional.
Also sent on contact.create, contact.upsert, and contact.update.
Allowed values: text.

smsBlacklisted
smsBlacklisted goes in the request body for contact.create, contact.upsert, contact.update.
Optional.
Also sent on contact.create, contact.upsert, and contact.update.
Allowed values: text.

modifiedSince
modifiedSince goes on the query string for contact.list.
Optional.
Also sent on contact.list.
Allowed values: text.

sort
sort goes on the query string for contact.list.
Optional.
Also sent on contact.list.
Allowed values: text.

unlinkListIds
unlinkListIds goes in the request body for contact.update.
Optional.
Also sent on contact.update.
Allowed values: a list.

type
type goes in the request body for contactAttribute.create.
Optional.
Also sent on contactAttribute.create.
Allowed values: text.

enumeration
enumeration goes in the request body for contactAttribute.create, contactAttribute.update.
Optional.
Also sent on contactAttribute.create and contactAttribute.update.
Allowed values: text.

value
Attribute value / formula for contactAttribute.create and contactAttribute.update; use only when attributeCategory is calculated or global (required for those categories on create). Example: SUM[ORDER_AMOUNT].
Optional.
Also sent on contactAttribute.create and contactAttribute.update.
Allowed values: text.

multiCategoryOptions
Options of a multiple-choice attribute for contactAttribute.create / contactAttribute.update; use only when attributeCategory is normal and type is multiple-choice (required for that case on create). Each option max 200 characters. Example: ["USA","INDIA"].
Optional.
Also sent on contactAttribute.create and contactAttribute.update.
Allowed values: a list.

sender
sender goes in the request body for email.send, email.sendTemplate.
Optional.
Also sent on email.send and email.sendTemplate.
Allowed values: text.

subject
subject goes in the request body for email.send.
Optional.
Also sent on email.send.
Allowed values: text.

textContent
textContent goes in the request body for email.send.
Optional.
Also sent on email.send.
Allowed values: text.

replyTo
replyTo goes in the request body for email.send.
Optional.
Also sent on email.send.
Allowed values: text.

tags
tags goes in the request body for email.send.
Optional.
Also sent on email.send.
Allowed values: text.

params
params goes in the request body for email.sendTemplate.
Optional.
Also sent on email.sendTemplate.
Allowed values: an object.

name
name goes in the request body for sender.create.
Optional.
Also sent on sender.create.
Allowed values: text.

emails
emails goes in the request body for list.add.
Optional.
Also sent on list.add.
Allowed values: an object.

ids
ids goes in the request body for list.add.
Optional.
Also sent on list.add.
Allowed values: text.

Output port: output

You receive this object when the call succeeds. Success: status=ok, http_status, data. Inbound webhook events (:listen) emit normalized event data on output.

status
Exact 'ok' on HTTP 2xx.
Optional.
Allowed values: text.

http_status
Upstream status code.
Optional.
Allowed values: a number.

data
Provider JSON. Log ids only. bodies may contain PII.
Optional.
Allowed values: an object.

Settings

Operation
Default operation when input.operation is blank. EXACT: contact.create, contact.upsert, contact.get, contact.list, contact.update, contact.delete, contactAttribute.create, contactAttribute.getAll, contactAttribute.update, contactAttribute.delete, email.send, email.sendTemplate, sender.create, sender.list, sender.delete, list.add, campaign.send, trigger.listen.
Required.
Default: contact.upsert.
Allowed values: contact.create:Contact Create, contact.upsert:Contact Upsert, contact.get:Contact Get, contact.list:Contact List, contact.update:Contact Update, contact.delete:Contact Delete, contactAttribute.create:ContactAttribute Create, contactAttribute.getAll:ContactAttribute GetAll, contactAttribute.update:ContactAttribute Update, contactAttribute.delete:ContactAttribute Delete, email.send:Email Send, email.sendTemplate:Email SendTemplate, sender.create:Sender Create, sender.list:Sender List, sender.delete:Sender Delete, list.add:List Add, campaign.send:Campaign Send, trigger.listen:Listen (Incoming):listen.

Api Key
Brevo API key. Sent as header api-key (not Authorization). Never log or place on INPUT.
Required.
Allowed values: a secret value. It is never logged.

Ext ID
ext_id goes in the request body for contact.create, contact.upsert.
Optional.
Allowed values: text.

Listids
List id array for create/update/add.
Optional.
Allowed values: an object.

Attributes
Capitalized Brevo attribute map already defined in the account (FNAME, SMS, …). No government ids.
Optional.
Allowed values: an object.

Smsblacklisted
smsBlacklisted goes in the request body for contact.create, contact.upsert, contact.update.
Optional.
Allowed values: text.

Email
Contact email for create/upsert. Minimize: this address only.
Optional.
Allowed values: text.

Updateenabled
For contact.upsert set true so POST /contacts updates an existing row. For contact.create leave false/omit.
Optional.
Allowed values: true or false.

Emailblacklisted
emailBlacklisted goes in the request body for contact.create, contact.upsert, contact.update.
Optional.
Allowed values: text.

Identifier
Email or numeric contact id for get/update/delete. Path-encoded. Example: ada@example.com.
Optional.
Allowed values: text.

Limit
contact.list page size (provider max 1000).
Optional.
Allowed values: a number.

Modifiedsince
modifiedSince goes on the query string for contact.list.
Optional.
Allowed values: text.

Offset
contact.list offset.
Optional.
Allowed values: a number.

Sort
sort goes on the query string for contact.list.
Optional.
Allowed values: text.

Unlinklistids
unlinkListIds goes in the request body for contact.update.
Optional.
Allowed values: a list.

Attributename
Attribute name in the path.
Optional.
Allowed values: text.

Attributecategory
Attribute ops: normal, transactional, category, calculated, global.
Optional.
Allowed values: text.

Enumeration
enumeration goes in the request body for contactAttribute.create, contactAttribute.update.
Optional.
Allowed values: text.

Type
type goes in the request body for contactAttribute.create.
Optional.
Allowed values: text.

Value
value goes in the request body for contactAttribute.update.
Optional.
Allowed values: text.

Tags
tags goes in the request body for email.send.
Optional.
Allowed values: text.

Subject
subject goes in the request body for email.send.
Optional.
Allowed values: text.

Htmlcontent
HTML body for email.send (or textContent).
Optional.
Allowed values: text.

Sender
sender goes in the request body for email.send, email.sendTemplate.
Optional.
Allowed values: text.

to
Recipients [{email, name?}]. Transactional only to consented addresses.
Optional.
Allowed values: an object.

Replyto
replyTo goes in the request body for email.send.
Optional.
Allowed values: text.

Textcontent
textContent goes in the request body for email.send.
Optional.
Allowed values: text.

Templateid
Brevo template id for email.sendTemplate.
Optional.
Allowed values: a number.

Params
params goes in the request body for email.sendTemplate.
Optional.
Allowed values: an object.

Name
name goes in the request body for sender.create.
Optional.
Allowed values: text.

Senderid
Sender id for sender.delete.
Optional.
Allowed values: text.

Ids
ids goes in the request body for list.add.
Optional.
Allowed values: text.

Emails
emails goes in the request body for list.add.
Optional.
Allowed values: an object.

Listid
Target list id for list.add.
Optional.
Allowed values: text.

Campaignid
Existing email campaign id for campaign.send.
Optional.
Allowed values: text.

Timeout (seconds)
Per-request HTTP timeout. Positive number; 0 or less to 25. Keep below the daemon invoke budget.
Optional.
Default: 25.
Allowed values: a number.

Webhook Key
A setting for this node.
Optional.
Allowed values: text.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later. The message operation does not use HTTP, so an HTTP status does not apply to it.
