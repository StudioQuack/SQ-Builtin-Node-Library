FRESHWORKS CRM

What this node is for

Official Freshsales and Freshworks CRM REST (unversioned) at
https://{bundleAlias}.{hostSuffix}/crm/sales/api. Auth: Authorization: Token token=.
List endpoints need a saved view_id.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the API key on the Authorization header, with the prefix Token token=.

The vendor address starts from https://{bundleAlias}.{hostSuffix}. Fill the braced name
from the matching setting. Use HTTPS.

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

Inbound calls are checked against the shared secret in settings. The secret is read from
the x-freshworks-token header.

Operations

contact.create
Create contact (email or mobile or twitter required). The node calls POST
https://{bundleAlias}.{hostSuffix}/crm/sales/api/contacts. Text in braces is filled from
the setting or the input field with that name. Required: bundleAlias and contact.

contact.get
View contact. The node calls GET
https://{bundleAlias}.{hostSuffix}/crm/sales/api/contacts/{id}. Text in braces is filled
from the setting or the input field with that name. Required: bundleAlias and id. The
query string includes include.

contact.list
List contacts in a view (page). The node calls GET
https://{bundleAlias}.{hostSuffix}/crm/sales/api/contacts/view/{view_id}. Text in braces
is filled from the setting or the input field with that name. Required: bundleAlias and
view_id. The query string includes page.

contact.update
Update contact. The node calls PUT
https://{bundleAlias}.{hostSuffix}/crm/sales/api/contacts/{id}. Text in braces is filled
from the setting or the input field with that name. Required: bundleAlias, id, and
contact.

contact.delete
Delete contact. The node calls DELETE
https://{bundleAlias}.{hostSuffix}/crm/sales/api/contacts/{id}. Text in braces is filled
from the setting or the input field with that name. Required: bundleAlias and id.

account.create
Create account. The node calls POST
https://{bundleAlias}.{hostSuffix}/crm/sales/api/sales_accounts. Text in braces is
filled from the setting or the input field with that name. Required: bundleAlias and
sales_account.

account.get
View account. The node calls GET
https://{bundleAlias}.{hostSuffix}/crm/sales/api/sales_accounts/{id}. Text in braces is
filled from the setting or the input field with that name. Required: bundleAlias and id.
The query string includes include.

account.list
List accounts in a view. The node calls GET
https://{bundleAlias}.{hostSuffix}/crm/sales/api/sales_accounts/view/{view_id}. Text in
braces is filled from the setting or the input field with that name. Required:
bundleAlias and view_id. The query string includes page.

account.update
Update account. The node calls PUT
https://{bundleAlias}.{hostSuffix}/crm/sales/api/sales_accounts/{id}. Text in braces is
filled from the setting or the input field with that name. Required: bundleAlias, id,
and sales_account.

account.delete
Delete account. The node calls DELETE
https://{bundleAlias}.{hostSuffix}/crm/sales/api/sales_accounts/{id}. Text in braces is
filled from the setting or the input field with that name. Required: bundleAlias and id.

deal.create
Create deal. The node calls POST https://{bundleAlias}.{hostSuffix}/crm/sales/api/deals.
Text in braces is filled from the setting or the input field with that name. Required:
bundleAlias and deal.

deal.get
View deal. The node calls GET
https://{bundleAlias}.{hostSuffix}/crm/sales/api/deals/{id}. Text in braces is filled
from the setting or the input field with that name. Required: bundleAlias and id. The
query string includes include.

deal.list
List deals in a view. The node calls GET
https://{bundleAlias}.{hostSuffix}/crm/sales/api/deals/view/{view_id}. Text in braces is
filled from the setting or the input field with that name. Required: bundleAlias and
view_id. The query string includes page.

deal.update
Update deal. The node calls PUT
https://{bundleAlias}.{hostSuffix}/crm/sales/api/deals/{id}. Text in braces is filled
from the setting or the input field with that name. Required: bundleAlias, id, and deal.

deal.delete
Delete deal. The node calls DELETE
https://{bundleAlias}.{hostSuffix}/crm/sales/api/deals/{id}. Text in braces is filled
from the setting or the input field with that name. Required: bundleAlias and id.

appointment.create
Create appointment. The node calls POST
https://{bundleAlias}.{hostSuffix}/crm/sales/api/appointments. Text in braces is filled
from the setting or the input field with that name. Required: bundleAlias and
appointment.

appointment.get
View appointment. The node calls GET
https://{bundleAlias}.{hostSuffix}/crm/sales/api/appointments/{id}. Text in braces is
filled from the setting or the input field with that name. Required: bundleAlias and id.

appointment.list
List appointments. The node calls GET
https://{bundleAlias}.{hostSuffix}/crm/sales/api/appointments. Text in braces is filled
from the setting or the input field with that name. Required: bundleAlias. The query
string includes filter and page.

appointment.update
Update appointment. The node calls PUT
https://{bundleAlias}.{hostSuffix}/crm/sales/api/appointments/{id}. Text in braces is
filled from the setting or the input field with that name. Required: bundleAlias, id,
and appointment.

appointment.delete
Delete appointment. The node calls DELETE
https://{bundleAlias}.{hostSuffix}/crm/sales/api/appointments/{id}. Text in braces is
filled from the setting or the input field with that name. Required: bundleAlias and id.

task.create
Create task. The node calls POST https://{bundleAlias}.{hostSuffix}/crm/sales/api/tasks.
Text in braces is filled from the setting or the input field with that name. Required:
bundleAlias and task.

task.get
View task. The node calls GET
https://{bundleAlias}.{hostSuffix}/crm/sales/api/tasks/{id}. Text in braces is filled
from the setting or the input field with that name. Required: bundleAlias and id.

task.list
List tasks. The node calls GET https://{bundleAlias}.{hostSuffix}/crm/sales/api/tasks.
Text in braces is filled from the setting or the input field with that name. Required:
bundleAlias. The query string includes filter and page.

task.update
Update task. The node calls PUT
https://{bundleAlias}.{hostSuffix}/crm/sales/api/tasks/{id}. Text in braces is filled
from the setting or the input field with that name. Required: bundleAlias, id, and task.

task.delete
Delete task. The node calls DELETE
https://{bundleAlias}.{hostSuffix}/crm/sales/api/tasks/{id}. Text in braces is filled
from the setting or the input field with that name. Required: bundleAlias and id.

note.create
Note on contact/account/deal. The node calls POST
https://{bundleAlias}.{hostSuffix}/crm/sales/api/notes. Text in braces is filled from
the setting or the input field with that name. Required: bundleAlias and note.

note.update
Update note. The node calls PUT
https://{bundleAlias}.{hostSuffix}/crm/sales/api/notes/{id}. Text in braces is filled
from the setting or the input field with that name. Required: bundleAlias, id, and note.

note.delete
Delete note. The node calls DELETE
https://{bundleAlias}.{hostSuffix}/crm/sales/api/notes/{id}. Text in braces is filled
from the setting or the input field with that name. Required: bundleAlias and id.

salesActivity.get
View sales activity. The node calls GET
https://{bundleAlias}.{hostSuffix}/crm/sales/api/sales_activities/{id}. Text in braces
is filled from the setting or the input field with that name. Required: bundleAlias and
id.

salesActivity.list
List sales activities. The node calls GET
https://{bundleAlias}.{hostSuffix}/crm/sales/api/sales_activities. Text in braces is
filled from the setting or the input field with that name. Required: bundleAlias. The
query string includes page and filter.

trigger.listen
Listen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
Per-operation fields. JSON wrappers: contact, sales_account, deal, appointment, task,
note.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: contact.create (Contact Create), contact.get (Contact Get), contact.list
(Contact List), contact.update (Contact Update), contact.delete (Contact Delete),
account.create (Account Create), account.get (Account Get), account.list (Account List),
account.update (Account Update), account.delete (Account Delete), deal.create (Deal
Create), deal.get (Deal Get), deal.list (Deal List), deal.update (Deal Update),
deal.delete (Deal Delete), appointment.create (Appointment Create), appointment.get
(Appointment Get), appointment.list (Appointment List), appointment.update (Appointment
Update), appointment.delete (Appointment Delete), task.create (Task Create), task.get
(Task Get), task.list (Task List), task.update (Task Update), task.delete (Task Delete),
note.create (Note Create), note.update (Note Update), note.delete (Note Delete),
salesActivity.get (SalesActivity Get), salesActivity.list (SalesActivity List),
trigger.listen (Listen (Incoming)). Default is contact.create.

id
Record id for get/update/delete. Contact id. Record id. Required for contact.get,
contact.update, contact.delete, account.get, account.update, account.delete, deal.get,
deal.update, deal.delete, appointment.get, appointment.update, appointment.delete,
task.get, task.update, task.delete, note.update, note.delete, and salesActivity.get.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

view_id
Saved filter/view id required for contact.list and account.list and deal.list (not a
bare collection GET). Required for contact.list, account.list, and deal.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

page
1-based page. Default 25 rows/page on list views. Used when the operation is
contact.list, account.list, deal.list, appointment.list, task.list, and
salesActivity.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

include
Embed, e.g. owner on get. Used when the operation is contact.get, account.get, and
deal.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

filter
Official list query filter= for appointment.list and task.list and salesActivity.list.
Used when the operation is appointment.list, task.list, and salesActivity.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

contact
contact.create and contact.update official {contact:{first_name, last_name, email,.}}
wrapper. Keep as the API object. Required for contact.create and contact.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

sales_account
account operations official {sales_account:{name,.}} wrapper. Required for
account.create and account.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

deal
deal operations official {deal:{name, amount,.}} wrapper. Required for deal.create and
deal.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

appointment
Official wrapper for appointment.create and appointment.update. title required. Required
for appointment.create and appointment.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

task
Official wrapper for task.create and task.update. title required. Required for
task.create and task.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

note
Official wrapper for note.create and note.update. description + targetable_type +
targetable_id on create. Required for note.create and note.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data. Inbound webhook events (
listen) emit normalized event data on output.

status
HTTP status. manual_workflow_webhook.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON (PII, do not log).
Returned with the result. The value is an object.
Allowed values: an object.

Settings

Settings stay on the node. A secret is not returned on the output and should not be sent
on the input.

Operation
Default operation when input.operation is blank. Selecting trigger.listen reveals
webhook_key (the webhook key) and provider verification fields (webhook_secret,
webhook_header_name), blocks the input port, and compiles as a webhook-triggered Message
Start or Activity MESSAGE Boundary Event.
Required. The value is one of the listed choices.
Allowed values: contact.create (Contact Create), contact.get (Contact Get), contact.list
(Contact List), contact.update (Contact Update), contact.delete (Contact Delete),
account.create (Account Create), account.get (Account Get), account.list (Account List),
account.update (Account Update), account.delete (Account Delete), deal.create (Deal
Create), deal.get (Deal Get), deal.list (Deal List), deal.update (Deal Update),
deal.delete (Deal Delete), appointment.create (Appointment Create), appointment.get
(Appointment Get), appointment.list (Appointment List), appointment.update (Appointment
Update), appointment.delete (Appointment Delete), task.create (Task Create), task.get
(Task Get), task.list (Task List), task.update (Task Update), task.delete (Task Delete),
note.create (Note Create), note.update (Note Update), note.delete (Note Delete),
salesActivity.get (SalesActivity Get), salesActivity.list (SalesActivity List),
trigger.listen (Listen (Incoming)). Default is contact.get.

API key
Stored as apiKey. Per-user key from Profile to API Settings. Sent as Authorization:
Token token=. Do not put it on the input. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Host suffix
Stored as hostSuffix. myfreshworks.com (default) or legacy freshworks.com.
Optional. The value is one of the listed choices.
Allowed values: myfreshworks.com and freshworks.com. Default is myfreshworks.com.

Bundle alias
Stored as bundleAlias. Freshworks bundle alias and subdomain only (acme in
acme.myfreshworks.com). Substituted as baseUrl host. Hostname only, no scheme, no IPs.
Profile to API Settings.
Required. The value is text.
Allowed values: text. There is no default.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 25.
Optional. The value is a number.
Allowed values: a number. Default is 25.

Webhook Key
Stored as webhook_key. The webhook key that routes an inbound call to this node.
Optional. The value is a webhook key.
Allowed values: a webhook key. Leave it empty to omit it.

Workflow Webhook Secret
Stored as webhook_secret. Provider webhook secret verified in constant time against
inbound header X-Freshworks-Token. Never logged.
Optional. The value is a secret.
Allowed values: a secret. Leave it empty to omit it.

Webhook Auth Header Name
Stored as webhook_header_name. HTTP header name carrying the provider webhook secret
(default: X-Freshworks-Token).
Optional. The value is text.
Allowed values: text. Default is X-Freshworks-Token.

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
