BREVO

What this node is for

Official Brevo REST API v3 at https://api.brevo.com/v3. Header api-key. Contacts,
attributes, senders, list membership, transactional SMTP, marketing send-now.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the Api Key on the api-key header.

Calls go to https://api.brevo.com/v3.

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
Create a contact (updateEnabled false). The node calls POST
https://api.brevo.com/v3/contacts. The body also includes email, ext_id, attributes,
listIds, emailBlacklisted, smsBlacklisted, and updateEnabled when those values are set.

contact.upsert
Same path with updateEnabled: true. The node calls POST
https://api.brevo.com/v3/contacts. The body also includes email, ext_id, attributes,
listIds, emailBlacklisted, smsBlacklisted, and updateEnabled when those values are set.

contact.get
Fetch by email or contact id. The node calls GET
https://api.brevo.com/v3/contacts/{identifier}. Text in braces is filled from the
setting or the input field with that name. Required: identifier.

contact.list
Page contacts (limit, offset, modifiedSince). The node calls GET
https://api.brevo.com/v3/contacts. The query string includes limit, offset,
modifiedSince, and sort.

contact.update
Patch attributes and list membership. The node calls PUT
https://api.brevo.com/v3/contacts/{identifier}. Text in braces is filled from the
setting or the input field with that name. Required: identifier. The body also includes
attributes, listIds, unlinkListIds, emailBlacklisted, and smsBlacklisted when those
values are set.

contact.delete
Remove a contact. The node calls DELETE https://api.brevo.com/v3/contacts/{identifier}.
Text in braces is filled from the setting or the input field with that name. Required:
identifier.

contactAttribute.create
Define a contact attribute. The node calls POST
https://api.brevo.com/v3/contacts/attributes/{attributeCategory}/{attributeName}. Text
in braces is filled from the setting or the input field with that name. Required:
attributeCategory and attributeName. The body also includes type, enumeration, value,
and multiCategoryOptions when those values are set.

contactAttribute.getAll
List attribute definitions. The node calls GET
https://api.brevo.com/v3/contacts/attributes.

contactAttribute.update
Rename/type-safe update of definition. The node calls PUT
https://api.brevo.com/v3/contacts/attributes/{attributeCategory}/{attributeName}. Text
in braces is filled from the setting or the input field with that name. Required:
attributeCategory and attributeName. The body also includes value, enumeration, and
multiCategoryOptions when those values are set.

contactAttribute.delete
Drop a definition. The node calls DELETE
https://api.brevo.com/v3/contacts/attributes/{attributeCategory}/{attributeName}. Text
in braces is filled from the setting or the input field with that name. Required:
attributeCategory and attributeName.

email.send
Transactional email (inline HTML/text). The node calls POST
https://api.brevo.com/v3/smtp/email. The body also includes sender, to, subject,
htmlContent, textContent, replyTo, and tags when those values are set.

email.sendTemplate
Same path with templateId + params. The node calls POST
https://api.brevo.com/v3/smtp/email. The body also includes templateId, to, params, and
sender when those values are set.

sender.create
Add a sender identity. The node calls POST https://api.brevo.com/v3/senders. The body
also includes name and email when those values are set.

sender.list
List senders. The node calls GET https://api.brevo.com/v3/senders.

sender.delete
Remove a sender. The node calls DELETE https://api.brevo.com/v3/senders/{senderId}. Text
in braces is filled from the setting or the input field with that name. Required:
senderId.

list.add
Add existing contacts to a list. The node calls POST
https://api.brevo.com/v3/contacts/lists/{listId}/contacts/add. Text in braces is filled
from the setting or the input field with that name. Required: listId. The body also
includes emails and ids when those values are set.

campaign.send
Send an existing marketing campaign now. The node calls POST
https://api.brevo.com/v3/emailCampaigns/{campaignId}/sendNow. Text in braces is filled
from the setting or the input field with that name. Required: campaignId. The body also
includes _empty when those values are set.

trigger.listen
Listen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
Per-operation fields. Do not put secrets here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: contact.create (Contact Create), contact.upsert (Contact Upsert),
contact.get (Contact Get), contact.list (Contact List), contact.update (Contact Update),
contact.delete (Contact Delete), contactAttribute.create (ContactAttribute Create),
contactAttribute.getAll (ContactAttribute GetAll), contactAttribute.update
(ContactAttribute Update), contactAttribute.delete (ContactAttribute Delete), email.send
(Email Send), email.sendTemplate (Email SendTemplate), sender.create (Sender Create),
sender.list (Sender List), sender.delete (Sender Delete), list.add (List Add),
campaign.send (Campaign Send), trigger.listen (Listen (Incoming)). Default is
contact.create.

identifier
Email or numeric contact id for get/update/delete. Path-encoded. Example:
ada@example.com. Required for contact.get, contact.update, and contact.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

email
Contact email for create/upsert. Minimize: this address only. Used when the operation is
contact.create, contact.upsert, and sender.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

updateEnabled
For contact.upsert set true so POST /contacts updates an existing row. For
contact.create leave false/omit. Used when the operation is contact.create and
contact.upsert.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

attributes
Capitalized Brevo attribute map already defined in the account (FNAME, SMS,.). No
government ids. Used when the operation is contact.create, contact.upsert, and
contact.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

listIds
List id array for create/update/add. Used when the operation is contact.create,
contact.upsert, and contact.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

listId
Target list id for list.add. Required for list.add.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

senderId
Sender id for sender.delete. Required for sender.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

campaignId
Existing email campaign id for campaign.send. Required for campaign.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

templateId
Brevo template id for email.sendTemplate. Used when the operation is email.sendTemplate.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

to
Recipients [{email, name?}]. Transactional only to consented addresses. Used when the
operation is email.send and email.sendTemplate.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

htmlContent
HTML body for email.send (or textContent). Used when the operation is email.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

attributeCategory
Attribute ops: normal, transactional, category, calculated, global. Required for
contactAttribute.create, contactAttribute.update, and contactAttribute.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

attributeName
Attribute name in the path. Required for contactAttribute.create,
contactAttribute.update, and contactAttribute.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

limit
contact.list page size (provider max 1000). Page size (Brevo max 1000). Used when the
operation is contact.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

offset
contact.list offset. Used when the operation is contact.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

ext_id
Request-body parameter ext_id for operations: contact.create, contact.upsert. Used when
the operation is contact.create and contact.upsert.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

emailBlacklisted
Request-body parameter emailBlacklisted for operations: contact.create, contact.upsert,
contact.update. Email suppression. Used when the operation is contact.create,
contact.upsert, and contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

smsBlacklisted
Request-body parameter smsBlacklisted for operations: contact.create, contact.upsert,
contact.update. SMS suppression. Used when the operation is contact.create,
contact.upsert, and contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

modifiedSince
Query-string parameter modifiedSince for operation: contact.list. Used when the
operation is contact.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

sort
Query-string parameter sort for operation: contact.list. Used when the operation is
contact.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

unlinkListIds
Request-body parameter unlinkListIds for operation: contact.update. Used when the
operation is contact.update.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

type
Request-body parameter type for operation: contactAttribute.create. e.g. text, date,
float, boolean, category. Used when the operation is contactAttribute.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

enumeration
Request-body parameter enumeration for operations: contactAttribute.create,
contactAttribute.update. Used when the operation is contactAttribute.create and
contactAttribute.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

value
Attribute value and formula for contactAttribute.create and contactAttribute.update; use
only when attributeCategory is calculated or global (required for those categories on
create). Example: SUM[ORDER_AMOUNT]. Used when the operation is contactAttribute.create
and contactAttribute.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

multiCategoryOptions
Options of a multiple-choice attribute for contactAttribute.create and
contactAttribute.update; use only when attributeCategory is normal and type is
multiple-choice (required for that case on create). Each option max 200 characters.
Example: ["USA", "INDIA"]. Used when the operation is contactAttribute.create and
contactAttribute.update.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

sender
Request-body parameter sender for operations: email.send, email.sendTemplate. Used when
the operation is email.send and email.sendTemplate.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

subject
Request-body parameter subject for operation: email.send. Used when the operation is
email.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

textContent
Request-body parameter textContent for operation: email.send. Used when the operation is
email.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

replyTo
Request-body parameter replyTo for operation: email.send. Used when the operation is
email.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

tags
Request-body parameter tags for operation: email.send. Used when the operation is
email.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

params
Request-body parameter params for operation: email.sendTemplate. Template variables.
Used when the operation is email.sendTemplate.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

name
Request-body parameter name for operation: sender.create. Used when the operation is
sender.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

emails
Request-body parameter emails for operation: list.add. Used when the operation is
list.add.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

ids
Request-body parameter ids for operation: list.add. Used when the operation is list.add.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data. Inbound webhook events (
listen) emit normalized event data on output.

status
Created. OK. No body. Scheduled now; 402 if credits insufficient.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON. Log ids only, bodies may contain PII.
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
Allowed values: contact.create (Contact Create), contact.upsert (Contact Upsert),
contact.get (Contact Get), contact.list (Contact List), contact.update (Contact Update),
contact.delete (Contact Delete), contactAttribute.create (ContactAttribute Create),
contactAttribute.getAll (ContactAttribute GetAll), contactAttribute.update
(ContactAttribute Update), contactAttribute.delete (ContactAttribute Delete), email.send
(Email Send), email.sendTemplate (Email SendTemplate), sender.create (Sender Create),
sender.list (Sender List), sender.delete (Sender Delete), list.add (List Add),
campaign.send (Campaign Send), trigger.listen (Listen (Incoming)). Default is
contact.upsert.

Api Key
Stored as api_key. Brevo API key. Sent as header api-key (not Authorization). Do not put
it on the input. Dashboard: SMTP & API to API keys. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Ext ID
Stored as ext_id. Request-body parameter ext_id for operations: contact.create,
contact.upsert.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Listids
List id array for create/update/add.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

Attributes
Capitalized Brevo attribute map already defined in the account (FNAME, SMS,.). No
government ids.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

Smsblacklisted
Request-body parameter smsBlacklisted for operations: contact.create, contact.upsert,
contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Email
Contact email for create/upsert. Minimize: this address only.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Updateenabled
For contact.upsert set true so POST /contacts updates an existing row. For
contact.create leave false/omit.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

Emailblacklisted
Request-body parameter emailBlacklisted for operations: contact.create, contact.upsert,
contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Identifier
Email or numeric contact id for get/update/delete. Path-encoded. Example:
ada@example.com.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Limit
contact.list page size (provider max 1000).
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

Modifiedsince
Query-string parameter modifiedSince for operation: contact.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Offset
contact.list offset.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

Sort
Query-string parameter sort for operation: contact.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Unlinklistids
Request-body parameter unlinkListIds for operation: contact.update.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

Attributename
Attribute name in the path.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Attributecategory
Attribute ops: normal, transactional, category, calculated, global.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Enumeration
Request-body parameter enumeration for operations: contactAttribute.create,
contactAttribute.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Type
Request-body parameter type for operation: contactAttribute.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Value
Request-body parameter value for operation: contactAttribute.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Tags
Request-body parameter tags for operation: email.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Subject
Request-body parameter subject for operation: email.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Htmlcontent
HTML body for email.send (or textContent).
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Sender
Request-body parameter sender for operations: email.send, email.sendTemplate.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

to
Recipients [{email, name?}]. Transactional only to consented addresses.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

Replyto
Request-body parameter replyTo for operation: email.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Textcontent
Request-body parameter textContent for operation: email.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Templateid
Brevo template id for email.sendTemplate.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

Params
Request-body parameter params for operation: email.sendTemplate.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

Name
Request-body parameter name for operation: sender.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Senderid
Sender id for sender.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Ids
Request-body parameter ids for operation: list.add.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Emails
Request-body parameter emails for operation: list.add.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

Listid
Target list id for list.add.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Campaignid
Existing email campaign id for campaign.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 25.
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
