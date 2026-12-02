FRESHWORKS CRM

What this node is for
This node uses the official Freshsales / Freshworks CRM REST (unversioned) at
https://{bundleAlias}.{hostSuffix}/crm/sales/api. Auth: Authorization: Token token=. Freshworks
CRM (Freshsales) REST . contacts, accounts, deals.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is filled from your
settings. The pattern is https://bundleAlias.hostSuffix. The node sends API key in the
Authorization header, after Token token=. A successful call returns status ok, the HTTP status,
and the provider body in data. Listen or trigger operations wait for an incoming event instead
of calling out. Incoming events must include the shared secret in the x-freshworks-token header.

Operations

contact.create
Contact Create. The node sends POST /crm/sales/api/contacts. Required: bundleAlias, contact.

contact.get
Contact Get. The node sends GET /crm/sales/api/contacts/id. Required: bundleAlias, id.

contact.list
Contact List. The node sends GET /crm/sales/api/contacts/view/view_id. Required: bundleAlias,
view_id.

contact.update
Contact Update. The node sends PUT /crm/sales/api/contacts/id. Required: bundleAlias, id,
contact.

contact.delete
Contact Delete. The node sends DELETE /crm/sales/api/contacts/id. Required: bundleAlias, id.

account.create
Account Create. The node sends POST /crm/sales/api/sales_accounts. Required: bundleAlias,
sales_account.

account.get
Account Get. The node sends GET /crm/sales/api/sales_accounts/id. Required: bundleAlias, id.

account.list
Account List. The node sends GET /crm/sales/api/sales_accounts/view/view_id. Required:
bundleAlias, view_id.

account.update
Account Update. The node sends PUT /crm/sales/api/sales_accounts/id. Required: bundleAlias, id,
sales_account.

account.delete
Account Delete. The node sends DELETE /crm/sales/api/sales_accounts/id. Required: bundleAlias,
id.

deal.create
Deal Create. The node sends POST /crm/sales/api/deals. Required: bundleAlias, deal.

deal.get
Deal Get. The node sends GET /crm/sales/api/deals/id. Required: bundleAlias, id.

deal.list
Deal List. The node sends GET /crm/sales/api/deals/view/view_id. Required: bundleAlias, view_id.

deal.update
Deal Update. The node sends PUT /crm/sales/api/deals/id. Required: bundleAlias, id, deal.

deal.delete
Deal Delete. The node sends DELETE /crm/sales/api/deals/id. Required: bundleAlias, id.

appointment.create
Appointment Create. The node sends POST /crm/sales/api/appointments. Required: bundleAlias,
appointment.

appointment.get
Appointment Get. The node sends GET /crm/sales/api/appointments/id. Required: bundleAlias, id.

appointment.list
Appointment List. The node sends GET /crm/sales/api/appointments. Required: bundleAlias.

appointment.update
Appointment Update. The node sends PUT /crm/sales/api/appointments/id. Required: bundleAlias,
id, appointment.

appointment.delete
Appointment Delete. The node sends DELETE /crm/sales/api/appointments/id. Required: bundleAlias,
id.

task.create
Task Create. The node sends POST /crm/sales/api/tasks. Required: bundleAlias, task.

task.get
Task Get. The node sends GET /crm/sales/api/tasks/id. Required: bundleAlias, id.

task.list
Task List. The node sends GET /crm/sales/api/tasks. Required: bundleAlias.

task.update
Task Update. The node sends PUT /crm/sales/api/tasks/id. Required: bundleAlias, id, task.

task.delete
Task Delete. The node sends DELETE /crm/sales/api/tasks/id. Required: bundleAlias, id.

note.create
Note Create. The node sends POST /crm/sales/api/notes. Required: bundleAlias, note.

note.update
Note Update. The node sends PUT /crm/sales/api/notes/id. Required: bundleAlias, id, note.

note.delete
Note Delete. The node sends DELETE /crm/sales/api/notes/id. Required: bundleAlias, id.

salesActivity.get
SalesActivity Get. The node sends GET /crm/sales/api/sales_activities/id. Required: bundleAlias,
id.

salesActivity.list
SalesActivity List. The node sends GET /crm/sales/api/sales_activities. Required: bundleAlias.

trigger.listen
Listen (Incoming). This waits for an incoming event and does not call out.

Input port: input
This port is required. Send one object.

operation
Overrides config operation when non-blank. Accepted catalog verbs: contact.any account.any
deal.any appointment.any task.any note.any salesActivity.get, salesActivity.list,
trigger.listen.
Optional. Text.
Allowed values: contact.create (Contact Create), contact.get (Contact Get), contact.list
(Contact List), contact.update (Contact Update), contact.delete (Contact Delete), account.create
(Account Create), account.get (Account Get), account.list (Account List), account.update
(Account Update), account.delete (Account Delete), deal.create (Deal Create), deal.get (Deal
Get), deal.list (Deal List), deal.update (Deal Update), deal.delete (Deal Delete),
appointment.create (Appointment Create), appointment.get (Appointment Get), appointment.list
(Appointment List), appointment.update (Appointment Update), appointment.delete (Appointment
Delete), task.create (Task Create), task.get (Task Get), task.list (Task List), task.update
(Task Update), task.delete (Task Delete), note.create (Note Create), note.update (Note Update),
note.delete (Note Delete), salesActivity.get (SalesActivity Get), salesActivity.list
(SalesActivity List), trigger.listen (Listen (Incoming)).

id
Record id for get/update/delete. Required for contact.get, contact.update, contact.delete,
account.get, account.update, account.delete, deal.get, deal.update, deal.delete,
appointment.get, appointment.update, appointment.delete, task.get, task.update, task.delete,
note.update, note.delete, salesActivity.get.
Optional. A number.

view_id
Saved filter/view id required for contact.list / account.list / deal.list (not a bare collection
GET). Required for contact.list, account.list, deal.list.
Optional. A number.

page
1-based page. Default 25 rows/page on list views. Used by contact.list, account.list, deal.list,
appointment.list, task.list, salesActivity.list.
Optional. A number.

include
Embed, e.g. owner on get. Used by contact.get, account.get, deal.get.
Optional. Text.

filter
Official list query filter= for appointment.list / task.list / salesActivity.list. Used by
appointment.list, task.list, salesActivity.list.
Optional. Text.

contact
contact.create / contact.update official {contact:{first_name, last_name, email, ...}} wrapper.
Keep as the API object. Required for contact.create, contact.update.
Optional. An object.

sales_account
account.any official {sales_account:{name, ...}} wrapper. Required for account.create,
account.update.
Optional. An object.

deal
deal.any official {deal:{name, amount, ...}} wrapper. Required for deal.create, deal.update.
Optional. An object.

appointment
Official wrapper for appointment.create / appointment.update. title required. Required for
appointment.create, appointment.update.
Optional. An object.

task
Official wrapper for task.create / task.update. title required. Required for task.create,
task.update.
Optional. An object.

note
Official wrapper for note.create / note.update. description + targetable_type + targetable_id on
create. Required for note.create, note.update.
Optional. An object.

Output port: output
This port is required. You receive one object.

status
Exact 'ok' on HTTP 2xx.
Optional. Text.

http_status
Upstream status code.
Optional. A number.

data
Provider JSON (PII . do not log).
Optional. An object.

Settings

Operation
Default operation when input.operation is blank.
Required. A choice.
Allowed values: contact.create (Contact Create), contact.get (Contact Get), contact.list
(Contact List), contact.update (Contact Update), contact.delete (Contact Delete), account.create
(Account Create), account.get (Account Get), account.list (Account List), account.update
(Account Update), account.delete (Account Delete), deal.create (Deal Create), deal.get (Deal
Get), deal.list (Deal List), deal.update (Deal Update), deal.delete (Deal Delete),
appointment.create (Appointment Create), appointment.get (Appointment Get), appointment.list
(Appointment List), appointment.update (Appointment Update), appointment.delete (Appointment
Delete), task.create (Task Create), task.get (Task Get), task.list (Task List), task.update
(Task Update), task.delete (Task Delete), note.create (Note Create), note.update (Note Update),
note.delete (Note Delete), salesActivity.get (SalesActivity Get), salesActivity.list
(SalesActivity List), trigger.listen (Listen (Incoming)).

API key
Per-user key from Profile becomes API Settings (StudioQuack secret). Sent as Authorization:
Token token=. Never log or place on INPUT. Store this as a secret. Do not send it on the input.
Required. A secret.

Host suffix
myfreshworks.com (default) or legacy freshworks.com.
Optional. A choice.
Allowed values: myfreshworks.com, freshworks.com.

Bundle alias
Freshworks bundle alias / subdomain only (acme in acme.myfreshworks.com). Substituted as baseUrl
host. Hostname only . no scheme, no IPs. Profile becomes API Settings.
Required. Text.

Timeout (seconds)
Per-request HTTP timeout. Positive number; 0 or less becomes 25. Keep below the engine invoke
budget.
Optional. A number.
Default: 25.

Webhook Key
Identifies the incoming address for this node so an outside service can deliver events here. Use
it with a listen or trigger operation. Do not send this value on the input.
Optional. A webhook binding.
Shown when the operation is trigger.listen.

Workflow Webhook Secret
Provider webhook secret verified in constant time against inbound header X-Freshworks-Token.
Never logged. Store this as a secret. Do not send it on the input.
Optional. A secret.
Shown when the operation is trigger.listen.

Webhook Auth Header Name
HTTP header name carrying the provider webhook secret (default: X-Freshworks-Token).
Optional. Text.
Shown when the operation is trigger.listen.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
