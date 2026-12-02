HARVEST

What this node is for

This node manages clients, contacts, projects, time entries, invoices, estimates, and the other Harvest records listed in the operations below. Bearer access_token + Harvest-Account-Id.

How it works

The node calls https://api.harvestapp.com/v2. The access token in settings is sent as a Bearer authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port.

client_create
Sends POST https://api.harvestapp.com/v2/clients. You must send name.

client_get
Sends GET https://api.harvestapp.com/v2/clients/{id}. You must send id.

client_list
Sends GET https://api.harvestapp.com/v2/clients. No input field is required beyond the settings.

client_update
Sends PATCH https://api.harvestapp.com/v2/clients/{id}. You must send id.

client_delete
Sends DELETE https://api.harvestapp.com/v2/clients/{id}. You must send id.

contact_create
Sends POST https://api.harvestapp.com/v2/contacts. You must send client_id and first_name.

contact_get
Sends GET https://api.harvestapp.com/v2/contacts/{id}. You must send id.

contact_list
Sends GET https://api.harvestapp.com/v2/contacts. No input field is required beyond the settings.

contact_update
Sends PATCH https://api.harvestapp.com/v2/contacts/{id}. You must send id.

contact_delete
Sends DELETE https://api.harvestapp.com/v2/contacts/{id}. You must send id.

company_get
Sends GET https://api.harvestapp.com/v2/company. No input field is required beyond the settings.

estimate_create
Sends POST https://api.harvestapp.com/v2/estimates. You must send client_id.

estimate_get
Sends GET https://api.harvestapp.com/v2/estimates/{id}. You must send id.

estimate_list
Sends GET https://api.harvestapp.com/v2/estimates. No input field is required beyond the settings.

estimate_update
Sends PATCH https://api.harvestapp.com/v2/estimates/{id}. You must send id.

estimate_delete
Sends DELETE https://api.harvestapp.com/v2/estimates/{id}. You must send id.

expense_create
Sends POST https://api.harvestapp.com/v2/expenses. You must send project_id, expense_category_id, and spent_date.

expense_get
Sends GET https://api.harvestapp.com/v2/expenses/{id}. You must send id.

expense_list
Sends GET https://api.harvestapp.com/v2/expenses. No input field is required beyond the settings.

expense_update
Sends PATCH https://api.harvestapp.com/v2/expenses/{id}. You must send id.

expense_delete
Sends DELETE https://api.harvestapp.com/v2/expenses/{id}. You must send id.

invoice_create
Sends POST https://api.harvestapp.com/v2/invoices. You must send client_id.

invoice_get
Sends GET https://api.harvestapp.com/v2/invoices/{id}. You must send id.

invoice_list
Sends GET https://api.harvestapp.com/v2/invoices. No input field is required beyond the settings.

invoice_update
Sends PATCH https://api.harvestapp.com/v2/invoices/{id}. You must send id.

invoice_delete
Sends DELETE https://api.harvestapp.com/v2/invoices/{id}. You must send id.

project_create
Sends POST https://api.harvestapp.com/v2/projects. You must send client_id, name, is_billable, bill_by, and budget_by.

project_get
Sends GET https://api.harvestapp.com/v2/projects/{id}. You must send id.

project_list
Sends GET https://api.harvestapp.com/v2/projects. No input field is required beyond the settings.

project_update
Sends PATCH https://api.harvestapp.com/v2/projects/{id}. You must send id.

project_delete
Sends DELETE https://api.harvestapp.com/v2/projects/{id}. You must send id.

task_create
Sends POST https://api.harvestapp.com/v2/tasks. You must send name.

task_get
Sends GET https://api.harvestapp.com/v2/tasks/{id}. You must send id.

task_list
Sends GET https://api.harvestapp.com/v2/tasks. No input field is required beyond the settings.

task_update
Sends PATCH https://api.harvestapp.com/v2/tasks/{id}. You must send id.

task_delete
Sends DELETE https://api.harvestapp.com/v2/tasks/{id}. You must send id.

time_entry_create_duration
Sends POST https://api.harvestapp.com/v2/time_entries. You must send project_id, task_id, and spent_date.

time_entry_create_start_end
Sends POST https://api.harvestapp.com/v2/time_entries. You must send project_id, task_id, and spent_date.

time_entry_get
Sends GET https://api.harvestapp.com/v2/time_entries/{id}. You must send id.

time_entry_list
Sends GET https://api.harvestapp.com/v2/time_entries. No input field is required beyond the settings.

time_entry_update
Sends PATCH https://api.harvestapp.com/v2/time_entries/{id}. You must send id.

time_entry_delete
Sends DELETE https://api.harvestapp.com/v2/time_entries/{id}. You must send id.

time_entry_restart
Sends PATCH https://api.harvestapp.com/v2/time_entries/{id}/restart. You must send id.

time_entry_stop
Sends PATCH https://api.harvestapp.com/v2/time_entries/{id}/stop. You must send id.

user_create
Sends POST https://api.harvestapp.com/v2/users. You must send first_name, last_name, and email.

user_get
Sends GET https://api.harvestapp.com/v2/users/{id}. You must send id.

user_list
Sends GET https://api.harvestapp.com/v2/users. No input field is required beyond the settings.

user_update
Sends PATCH https://api.harvestapp.com/v2/users/{id}. You must send id.

user_delete
Sends DELETE https://api.harvestapp.com/v2/users/{id}. You must send id.

user_me
Sends GET https://api.harvestapp.com/v2/users/me. No input field is required beyond the settings.

Input port: input

This port is required. Send one object. One Harvest official API call. Delivered as the input. Set operation plus the path/query/body fields that operation lists in the operation list. Do not put secrets on this port. Example: {"operation":"client_create"}.

operation
Which official HTTP verb to run. Overrides instance operation when non-blank. EXACT accepted values: 'client_create', 'client_get', 'client_list', 'client_update', 'client_delete', 'contact_create', 'contact_get', 'contact_list', 'contact_update', 'contact_delete', 'company_get', 'estimate_create', 'estimate_get', 'estimate_list', 'estimate_update', 'estimate_delete', 'expense_create', 'expense_get', 'expense_list', 'expense_update', 'expense_delete', 'invoice_create', 'invoice_get', 'invoice_list', 'invoice_update', 'invoice_delete', 'project_create', 'project_get', 'project_list', 'project_update', 'project_delete', 'task_create', 'task_get', 'task_list', 'task_update', 'task_delete', 'time_entry_create_duration', 'time_entry_create_start_end', 'time_entry_get', 'time_entry_list', 'time_entry_update', 'time_entry_delete', 'time_entry_restart', 'time_entry_stop', 'user_create', 'user_get', 'user_list', 'user_update', 'user_delete', 'user_me'. listen/trigger/webhook_listen never open a socket, they return an error telling you to use a workflow message event. Example: 'client_create'.
Optional. Text.
Allowed values: client_create, client_get, client_list, client_update, client_delete, contact_create, contact_get, contact_list, contact_update, contact_delete, company_get, estimate_create, estimate_get, estimate_list, estimate_update, estimate_delete, expense_create, expense_get, expense_list, expense_update, expense_delete, invoice_create, invoice_get, invoice_list, invoice_update, invoice_delete, project_create, project_get, project_list, project_update, project_delete, task_create, task_get, task_list, task_update, task_delete, time_entry_create_duration, time_entry_create_start_end, time_entry_get, time_entry_list, time_entry_update, time_entry_delete, time_entry_restart, time_entry_stop, user_create, user_get, user_list, user_update, user_delete, or user_me.

name
The name of this record. The node sends it in the JSON body for client_create, client_update, project_create, project_update, task_create, or task_update. Leave it blank to omit it.
Optional. Text. Required when you run client_create, project_create, or task_create.
Allowed values: Text this field accepts. Leave it empty to omit it.

is_active
The node sends it in the JSON body for client_create, client_update, project_create, project_update, task_create, or task_update and 1 more, and in the query string for client_list, project_list, task_list, or user_list. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

id
The id of the record this operation addresses. The node sends it in the URL path for client_get, client_update, client_delete, contact_get, contact_update, or contact_delete and 23 more. Leave it blank to omit it.
Optional. Text. Required when you run client_get, client_update, client_delete, contact_get, contact_update, or contact_delete and 23 more.
Allowed values: Text this field accepts. Leave it empty to omit it.

page
Which page to return. The node sends it in the query string for client_list, contact_list, estimate_list, expense_list, invoice_list, or project_list and 3 more. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

client_id
The node sends it in the JSON body for contact_create, estimate_create, invoice_create, or project_create, and in the query string for contact_list, estimate_list, or invoice_list. Leave it blank to omit it.
Optional. Text. Required when you run contact_create, estimate_create, invoice_create, or project_create.
Allowed values: Text this field accepts. Leave it empty to omit it.

first_name
The node sends it in the JSON body for contact_create, contact_update, user_create, or user_update. Leave it blank to omit it.
Optional. Text. Required when you run contact_create or user_create.
Allowed values: Text this field accepts. Leave it empty to omit it.

last_name
The node sends it in the JSON body for contact_create, contact_update, user_create, or user_update. Leave it blank to omit it.
Optional. Text. Required when you run user_create.
Allowed values: Text this field accepts. Leave it empty to omit it.

email
An email address. The node sends it in the JSON body for contact_create, contact_update, user_create, or user_update. Leave it blank to omit it.
Optional. Text. Required when you run user_create.
Allowed values: Text this field accepts. Leave it empty to omit it.

subject
The node sends it in the JSON body for estimate_create, estimate_update, invoice_create, or invoice_update. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

line_items
The node sends it in the JSON body for estimate_create, estimate_update, invoice_create, or invoice_update. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

project_id
The node sends it in the JSON body for expense_create, time_entry_create_duration, or time_entry_create_start_end. Leave it blank to omit it.
Optional. Text. Required when you run expense_create, time_entry_create_duration, or time_entry_create_start_end.
Allowed values: Text this field accepts. Leave it empty to omit it.

expense_category_id
The node sends it in the JSON body for expense_create. Leave it blank to omit it.
Optional. Text. Required when you run expense_create.
Allowed values: Text this field accepts. Leave it empty to omit it.

spent_date
The node sends it in the JSON body for expense_create, time_entry_create_duration, or time_entry_create_start_end. Leave it blank to omit it.
Optional. Text. Required when you run expense_create, time_entry_create_duration, or time_entry_create_start_end.
Allowed values: Text this field accepts. Leave it empty to omit it.

total_cost
The node sends it in the JSON body for expense_create or expense_update. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

from
The node sends it in the query string for expense_list or time_entry_list. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

to
The node sends it in the query string for expense_list or time_entry_list. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

is_billable
The node sends it in the JSON body for project_create or project_update. Leave it blank to omit it.
Optional. Text. Required when you run project_create.
Allowed values: Text this field accepts. Leave it empty to omit it.

billable_by_default
The node sends it in the JSON body for task_create or task_update. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

task_id
The node sends it in the JSON body for time_entry_create_duration or time_entry_create_start_end. Leave it blank to omit it.
Optional. Text. Required when you run time_entry_create_duration or time_entry_create_start_end.
Allowed values: Text this field accepts. Leave it empty to omit it.

hours
The node sends it in the JSON body for time_entry_create_duration or time_entry_update. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

notes
The node sends it in the JSON body for estimate_create, estimate_update, expense_create, expense_update, invoice_create, or invoice_update and 5 more. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

started_time
The node sends it in the JSON body for time_entry_create_start_end or time_entry_update. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

ended_time
The node sends it in the JSON body for time_entry_create_start_end or time_entry_update. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

address
Client.address. client_create / client_update.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

currency
ISO-4217 currency. client/invoice/estimate create/update. Example: USD.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

details
Client.details. client_create / client_update.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

title
Contact.title. contact_create / contact_update.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

phone
Contact.phone. contact_create / contact_update. PII.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

bill_by
Project.bill_by. EXACT: Project or Tasks or People or none. Required on project_create.
Optional. Text. Required when you run project_create.
Allowed values: Project or Tasks or People or none.

budget_by
Project.budget_by. EXACT: project or project_cost or task or task_fees or person or none. Required on project_create.
Optional. Text. Required when you run project_create.
Allowed values: project or project_cost or task or task_fees or person or none.

budget
Project.budget. project_create / project_update.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

hourly_rate
Project.hourly_rate. project_create / project_update.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

issue_date
Invoice/estimate issue_date YYYY-MM-DD.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

due_date
Invoice.due_date YYYY-MM-DD. invoice_create / invoice_update.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

number
Invoice.number. invoice_create / invoice_update.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

user_id
Harvest user_id for time_entry_ and expense_create. Defaults to the token's user when omitted.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

billable
Expense.billable. expense_create / expense_update.
Optional. Yes or no.
Allowed values: Yes or no.

units
Expense.units (quantity). expense_create / expense_update.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

is_contractor
User.is_contractor. user_create.
Optional. Yes or no.
Allowed values: Yes or no.

roles
User.roles string list. user_create. Example: ["Project Manager"].
Optional. List.
Allowed values: A list. Leave it empty to omit it.

default_hourly_rate
Task.default_hourly_rate. task_create / task_update.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Handler result object. Success: status='ok', http_status, data (parsed JSON). Example: {"status":"ok","http_status":200,"data":{}}. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Present on HTTP 2xx. EXACT value: 'ok'. Example: 'ok'.
Present when the result includes it. Text.
Allowed values: 'ok'.

http_status
Provider HTTP status code. Example: 200.
Present when the result includes it. Number.
Allowed values: A number.

data
Parsed JSON body from the official API, or the raw string when not JSON. Example: {}.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Default official API call for this instance when input.operation is blank. EXACT accepted values: client_create, client_get, client_list, client_update, client_delete, contact_create, contact_get, contact_list, contact_update, contact_delete, company_get, estimate_create, estimate_get, estimate_list, estimate_update, estimate_delete, expense_create, expense_get, expense_list, expense_update, expense_delete, invoice_create, invoice_get, invoice_list, invoice_update, invoice_delete, project_create, project_get, project_list, project_update, project_delete, task_create, task_get, task_list, task_update, task_delete, time_entry_create_duration, time_entry_create_start_end, time_entry_get, time_entry_list, time_entry_update, time_entry_delete, time_entry_restart, time_entry_stop, user_create, user_get, user_list, user_update, user_delete, user_me. Default: client_create. Example: client_create.
Required. Choice. Default is client_create.
Allowed values: client_create, client_get, client_list, client_update, client_delete, contact_create, contact_get, contact_list, contact_update, contact_delete, company_get, estimate_create, estimate_get, estimate_list, estimate_update, estimate_delete, expense_create, expense_get, expense_list, expense_update, expense_delete, invoice_create, invoice_get, invoice_list, invoice_update, invoice_delete, project_create, project_get, project_list, project_update, project_delete, task_create, task_get, task_list, task_update, task_delete, time_entry_create_duration, time_entry_create_start_end, time_entry_get, time_entry_list, time_entry_update, time_entry_delete, time_entry_restart, time_entry_stop, user_create, user_get, user_list, user_update, user_delete, or user_me.

Access Token
Provider credential for auth.type=bearer (configKey access_token). REQUIRED secret, StudioQuack secret binding only; never put this on input. Never logged. Example: 'redacted-token'.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Account Id
Stored as account_id. Harvest account id sent as Harvest-Account-Id (required by Harvest API v2). Example: '123456'.
Required. Text.
Allowed values: Text this field accepts.

Timeout (seconds)
Stored as timeout_seconds. Connect+read timeout for the official HTTPS call. Positive integer. Blank/0/negative then 25. Example: 25.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
