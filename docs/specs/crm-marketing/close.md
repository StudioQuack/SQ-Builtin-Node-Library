CLOSE

What this node is for

Official Close REST API v1 at https://api.close.com/api/v1. API key as HTTP Basic (key =
username). Trailing slashes required.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the Api Key as the username for HTTP basic authentication.

Calls go to https://api.close.com/api/v1.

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

lead.create
Create a lead (company). The node calls POST https://api.close.com/api/v1/lead/. The
body also includes name, url, description, status_id, and contacts when those values are
set.

lead.get
Fetch one lead. The node calls GET https://api.close.com/api/v1/lead/{id}/. Text in
braces is filled from the setting or the input field with that name. Required: id. The
query string includes _fields.

lead.list
List/filter (_skip, _limit, _fields). The node calls GET
https://api.close.com/api/v1/lead/. The query string includes query, _skip, _limit, and
_fields.

lead.update
Partial update. The node calls PUT https://api.close.com/api/v1/lead/{id}/. Text in
braces is filled from the setting or the input field with that name. Required: id. The
body also includes name, url, description, and status_id when those values are set.

lead.delete
Delete. The node calls DELETE https://api.close.com/api/v1/lead/{id}/. Text in braces is
filled from the setting or the input field with that name. Required: id.

contact.create
Person on a lead. The node calls POST https://api.close.com/api/v1/contact/. The body
also includes lead_id, name, emails, phones, and title when those values are set.

contact.get
Fetch contact. The node calls GET https://api.close.com/api/v1/contact/{id}/. Text in
braces is filled from the setting or the input field with that name. Required: id. The
query string includes _fields.

contact.list
List contacts. The node calls GET https://api.close.com/api/v1/contact/. The query
string includes lead_id, _skip, _limit, and _fields.

contact.update
Partial update. The node calls PUT https://api.close.com/api/v1/contact/{id}/. Text in
braces is filled from the setting or the input field with that name. Required: id. The
body also includes name, emails, phones, title, and lead_id when those values are set.

opportunity.create
Deal on a lead. The node calls POST https://api.close.com/api/v1/opportunity/. The body
also includes lead_id, status_id, value, value_period, and note when those values are
set.

opportunity.get
Fetch. The node calls GET https://api.close.com/api/v1/opportunity/{id}/. Text in braces
is filled from the setting or the input field with that name. Required: id. The query
string includes _fields.

opportunity.list
List. The node calls GET https://api.close.com/api/v1/opportunity/. The query string
includes lead_id, _skip, _limit, and _fields.

opportunity.update
Partial update. The node calls PUT https://api.close.com/api/v1/opportunity/{id}/. Text
in braces is filled from the setting or the input field with that name. Required: id.
The body also includes status_id, value, value_period, and note when those values are
set.

call.create
Log an external call. The node calls POST https://api.close.com/api/v1/activity/call/.
The body also includes lead_id, direction, duration, note, and phone when those values
are set.

call.get
Fetch call activity. The node calls GET
https://api.close.com/api/v1/activity/call/{id}/. Text in braces is filled from the
setting or the input field with that name. Required: id. The query string includes
_fields.

email.create
Create/send email activity. The node calls POST
https://api.close.com/api/v1/activity/email/. Required: lead_id and status. The body
also includes contact_id, sender, subject, body_text, body_html, and to when those
values are set.

sms.create
Create SMS activity. The node calls POST https://api.close.com/api/v1/activity/sms/.
Required: status. The body also includes lead_id, text, local_phone, and remote_phone
when those values are set.

task.create
Create task. The node calls POST https://api.close.com/api/v1/task/. The body also
includes lead_id, text, date, and assigned_to when those values are set.

task.get
Fetch task. The node calls GET https://api.close.com/api/v1/task/{id}/. Text in braces
is filled from the setting or the input field with that name. Required: id.

activity.list
Mixed activity feed (_type, lead filter). The node calls GET
https://api.close.com/api/v1/activity/. The query string includes _type, lead_id, _skip,
_limit, and _fields.

customActivity.create
Instance of a custom activity type. The node calls POST
https://api.close.com/api/v1/activity/custom/. The body also includes lead_id,
custom_activity_type_id, and custom_fields when those values are set.

customObject.create
Custom object instance. The node calls POST https://api.close.com/api/v1/custom_object/.
Required: custom_object_type_id, lead_id, and name. The body also includes custom_fields
when those values are set.

customObject.update
Update instance. The node calls PUT https://api.close.com/api/v1/custom_object/{id}/.
Text in braces is filled from the setting or the input field with that name. Required:
id. The body also includes custom_fields and lead_id when those values are set.

membership.add
Add user to org (OAuth + Manage Organization; not API-key). The node calls POST
https://api.close.com/api/v1/membership/. Required: email and role_id.

membership.remove
Remove membership. The node calls DELETE https://api.close.com/api/v1/membership/{id}/.
Text in braces is filled from the setting or the input field with that name. Required:
id.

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
Allowed values: lead.create (Lead Create), lead.get (Lead Get), lead.list (Lead List),
lead.update (Lead Update), lead.delete (Lead Delete), contact.create (Contact Create),
contact.get (Contact Get), contact.list (Contact List), contact.update (Contact Update),
opportunity.create (Opportunity Create), opportunity.get (Opportunity Get),
opportunity.list (Opportunity List), opportunity.update (Opportunity Update),
call.create (Call Create), call.get (Call Get), email.create (Email Create), sms.create
(SMS Create), task.create (Task Create), task.get (Task Get), activity.list (Activity
List), customActivity.create (CustomActivity Create), customObject.create (CustomObject
Create), customObject.update (CustomObject Update), membership.add (Membership Add),
membership.remove (Membership Remove), trigger.listen (Listen (Incoming)). Default is
lead.create.

id
Resource id (lead_., cont_., oppo_., task_., membership). Required for
get/update/delete. Required for lead.get, lead.update, lead.delete, contact.get,
contact.update, opportunity.get, opportunity.update, call.get, task.get,
customObject.update, and membership.remove.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

name
Display name: lead/company or contact name, and the required custom object instance name
on customObject.create. Example: Acme Corp. Required for customObject.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

lead_id
Parent lead id for contact/opportunity/activity/task create. Required for email.create
and customObject.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

query
lead.list search/filter string. Search/filter (query or JSON body per Close filter
docs). Used when the operation is lead.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

_skip
List offset. Prefer date windows over deep skip. Used when the operation is lead.list,
contact.list, opportunity.list, and activity.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

_limit
Page size (respect per-resource max). Used when the operation is lead.list,
contact.list, opportunity.list, and activity.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

_fields
Comma-separated projection. Prefer this to cut PII. Used by 8 operations, including
lead.get, lead.list, contact.get, and contact.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

emails
Contact emails [{email, type}]. Minimize. Used when the operation is contact.create and
contact.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

phones
Contact phones [{phone, type}]. Minimize. Used when the operation is contact.create and
contact.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

status_id
Lead or opportunity status id. Used when the operation is lead.create, lead.update,
opportunity.create, and opportunity.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

value
Opportunity amount (minor units per Close). Used when the operation is
opportunity.create and opportunity.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

direction
call.create: inbound, outbound. inbound and outbound. Used when the operation is
call.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

status
Required by email.create and sms.create. Example: outbox. Required for email.create and
sms.create.
Optional. The value is text.
Allowed values: inbox, draft, scheduled, outbox, sent, error; outbox sends immediately.
Leave it empty to omit it.

text
SMS or task text (PII). Do not log. SMS body (PII). Task text. Used when the operation
is sms.create and task.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

custom_activity_type_id
customActivity.create type id. Used when the operation is customActivity.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

role_id
Required by membership.add. Manage Organization permission required. Example: user.
Required for membership.add.
Optional. The value is text.
Allowed values: superuser, user, restricteduser, or a custom role id. Leave it empty to
omit it.

url
Request-body parameter url for operations: lead.create, lead.update. Website. HTTPS
ingress. Used when the operation is lead.create and lead.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

description
Request-body parameter description for operations: lead.create, lead.update. Used when
the operation is lead.create and lead.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

contacts
Request-body parameter contacts for operation: lead.create. Used when the operation is
lead.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

title
Request-body parameter title for operations: contact.create, contact.update. Used when
the operation is contact.create and contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

value_period
Request-body parameter value_period for operations: opportunity.create,
opportunity.update. Used when the operation is opportunity.create and
opportunity.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

note
Request-body parameter note for operations: opportunity.create, opportunity.update,
call.create. Internal note. Disposition note, do not log. Used when the operation is
opportunity.create, opportunity.update, and call.create.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

duration
Request-body parameter duration for operation: call.create. Used when the operation is
call.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

phone
Request-body parameter phone for operation: call.create. Number (PII). Used when the
operation is call.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

contact_id
Request-body parameter contact_id for operation: email.create. Used when the operation
is email.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

subject
Email subject for email.create (needed when sending; omit only with template_id).
Example: Following up on our call. Used when the operation is email.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

body_html
HTML body for email.create; send body_html and/or body_text, or omit both to render
template_id. Example: Hi Jane,. Used when the operation is email.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

body_text
Plain-text body for email.create; send body_text and/or body_html (or rely on
template_id). Example: Hi Jane, thanks for your time today. Used when the operation is
email.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

sender
Sender for email.create in the form "Name" ; required by Close for status inbox,
scheduled, outbox or error. Example: "John Smith". Used when the operation is
email.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

to
Recipient email addresses for email.create (needed to send an outbox/scheduled email).
Example: ["jane@example.com"]. Used when the operation is email.create.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

local_phone
Sending phone number (E.164) for sms.create; must be an internal Close phone number.
Required to send unless caller_id_mode is auto. Example: +14155550100. Used when the
operation is sms.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

remote_phone
Recipient phone number (E.164) for sms.create; needed to send an SMS. Example:
+14155550123. Used when the operation is sms.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

date
Request-body parameter date for operation: task.create. Used when the operation is
task.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

assigned_to
Request-body parameter assigned_to for operation: task.create. Used when the operation
is task.create.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

_type
Query-string parameter _type for operation: activity.list. Used when the operation is
activity.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

custom_fields
Request-body parameter custom_fields for operations: customActivity.create,
customObject.create, customObject.update. Used when the operation is
customActivity.create, customObject.create, and customObject.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

custom_object_type_id
Custom Object type id for customObject.create (required); determines which custom fields
apply. Example: cotype_3OOaHjBnmpsgJ3jYBnsWdw. Required for customObject.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

email
Email address of the user to add on membership.add (required, with role_id); must belong
to a verified organization domain. Example: new.rep@example.com. Required for
membership.add.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data. Inbound webhook events (
listen) emit normalized event data on output.

status
e.g. draft and outbox and sent per current Emails reference. Per current SMS reference.
Deleted.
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
Allowed values: lead.create (Lead Create), lead.get (Lead Get), lead.list (Lead List),
lead.update (Lead Update), lead.delete (Lead Delete), contact.create (Contact Create),
contact.get (Contact Get), contact.list (Contact List), contact.update (Contact Update),
opportunity.create (Opportunity Create), opportunity.get (Opportunity Get),
opportunity.list (Opportunity List), opportunity.update (Opportunity Update),
call.create (Call Create), call.get (Call Get), email.create (Email Create), sms.create
(SMS Create), task.create (Task Create), task.get (Task Get), activity.list (Activity
List), customActivity.create (CustomActivity Create), customObject.create (CustomObject
Create), customObject.update (CustomObject Update), membership.add (Membership Add),
membership.remove (Membership Remove), trigger.listen (Listen (Incoming)). Default is
lead.get.

Api Key
Stored as api_key. Close API key (Settings to Developer to API Keys). HTTP Basic
username. Do not put it on the input. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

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
