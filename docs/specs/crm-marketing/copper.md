COPPER

What this node is for

Copper Developer API v1 via. API-key auth uses headers X-PW-AccessToken, X-PW-UserEmail,
and X-PW-Application: developer_api
(https://developer.copper.com/introduction/requests.html). access_token is the API key.
Never log tokens.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the Access Token on the X-PW-AccessToken header.

Calls go to https://api.copper.com/developer_api/v1.

Every call also sends X-PW-UserEmail from the User Email setting and X-PW-Application
set to developer_api.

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

company.create
Create company (name required; email_domain unique). The node calls POST
https://api.copper.com/developer_api/v1/companies. The body also includes name,
email_domain, phone_numbers, address, assignee_id, details, tags, and custom_fields when
those values are set.

company.get
Fetch. The node calls GET https://api.copper.com/developer_api/v1/companies/{id}. Text
in braces is filled from the setting or the input field with that name. Required: id.

company.list
Search/page. The node calls POST
https://api.copper.com/developer_api/v1/companies/search. The body also includes
page_size, page_number, sort_by, sort_direction, name, assignee_ids, and tags when those
values are set.

company.update
Update. The node calls PUT https://api.copper.com/developer_api/v1/companies/{id}. Text
in braces is filled from the setting or the input field with that name. Required: id.
The body also includes name, email_domain, phone_numbers, address, assignee_id, details,
tags, and custom_fields when those values are set.

company.delete
Delete. The node calls DELETE https://api.copper.com/developer_api/v1/companies/{id}.
Text in braces is filled from the setting or the input field with that name. Required:
id.

person.create
Create person (name required; email unique). The node calls POST
https://api.copper.com/developer_api/v1/people. The body also includes name, emails,
phone_numbers, address, assignee_id, company_id, details, tags, and custom_fields when
those values are set.

person.get
Fetch. The node calls GET https://api.copper.com/developer_api/v1/people/{id}. Text in
braces is filled from the setting or the input field with that name. Required: id.

person.list
Search/page. The node calls POST https://api.copper.com/developer_api/v1/people/search.
The body also includes page_size, page_number, sort_by, sort_direction, name,
assignee_ids, tags, and emails when those values are set.

person.update
Update. The node calls PUT https://api.copper.com/developer_api/v1/people/{id}. Text in
braces is filled from the setting or the input field with that name. Required: id. The
body also includes name, emails, phone_numbers, address, assignee_id, company_id,
details, tags, and custom_fields when those values are set.

person.delete
Delete. The node calls DELETE https://api.copper.com/developer_api/v1/people/{id}. Text
in braces is filled from the setting or the input field with that name. Required: id.

lead.create
Create lead. The node calls POST https://api.copper.com/developer_api/v1/leads. The body
also includes name, emails, phone_numbers, address, assignee_id, details, tags,
custom_fields, and customer_source_id when those values are set.

lead.get
Fetch. The node calls GET https://api.copper.com/developer_api/v1/leads/{id}. Text in
braces is filled from the setting or the input field with that name. Required: id.

lead.list
Search. The node calls POST https://api.copper.com/developer_api/v1/leads/search. The
body also includes page_size, page_number, sort_by, sort_direction, name, assignee_ids,
and tags when those values are set.

lead.update
Update. The node calls PUT https://api.copper.com/developer_api/v1/leads/{id}. Text in
braces is filled from the setting or the input field with that name. Required: id. The
body also includes name, emails, phone_numbers, address, assignee_id, details, tags, and
custom_fields when those values are set.

lead.delete
Delete. The node calls DELETE https://api.copper.com/developer_api/v1/leads/{id}. Text
in braces is filled from the setting or the input field with that name. Required: id.

opportunity.create
Create opportunity. The node calls POST
https://api.copper.com/developer_api/v1/opportunities. The body also includes name,
primary_contact_id, company_id, pipeline_id, pipeline_stage_id, monetary_value,
assignee_id, details, tags, and custom_fields when those values are set.

opportunity.get
Fetch. The node calls GET https://api.copper.com/developer_api/v1/opportunities/{id}.
Text in braces is filled from the setting or the input field with that name. Required:
id.

opportunity.list
Search. The node calls POST
https://api.copper.com/developer_api/v1/opportunities/search. The body also includes
page_size, page_number, sort_by, sort_direction, name, assignee_ids, and pipeline_ids
when those values are set.

opportunity.update
Update. The node calls PUT https://api.copper.com/developer_api/v1/opportunities/{id}.
Text in braces is filled from the setting or the input field with that name. Required:
id. The body also includes name, pipeline_id, pipeline_stage_id, monetary_value,
assignee_id, details, tags, and custom_fields when those values are set.

opportunity.delete
Delete. The node calls DELETE
https://api.copper.com/developer_api/v1/opportunities/{id}. Text in braces is filled
from the setting or the input field with that name. Required: id.

project.create
Create project. The node calls POST https://api.copper.com/developer_api/v1/projects.
The body also includes name, assignee_id, details, tags, and custom_fields when those
values are set.

project.get
Fetch. The node calls GET https://api.copper.com/developer_api/v1/projects/{id}. Text in
braces is filled from the setting or the input field with that name. Required: id.

project.list
Search. The node calls POST https://api.copper.com/developer_api/v1/projects/search. The
body also includes page_size, page_number, sort_by, sort_direction, name, and
assignee_ids when those values are set.

project.update
Update. The node calls PUT https://api.copper.com/developer_api/v1/projects/{id}. Text
in braces is filled from the setting or the input field with that name. Required: id.
The body also includes name, assignee_id, details, tags, and custom_fields when those
values are set.

project.delete
Delete. The node calls DELETE https://api.copper.com/developer_api/v1/projects/{id}.
Text in braces is filled from the setting or the input field with that name. Required:
id.

task.create
Create task. The node calls POST https://api.copper.com/developer_api/v1/tasks. The body
also includes name, assignee_id, due_date, details, priority, status, related_resource,
and custom_fields when those values are set.

task.get
Fetch. The node calls GET https://api.copper.com/developer_api/v1/tasks/{id}. Text in
braces is filled from the setting or the input field with that name. Required: id.

task.list
Search. The node calls POST https://api.copper.com/developer_api/v1/tasks/search. The
body also includes page_size, page_number, sort_by, sort_direction, name, and
assignee_ids when those values are set.

task.update
Update. The node calls PUT https://api.copper.com/developer_api/v1/tasks/{id}. Text in
braces is filled from the setting or the input field with that name. Required: id. The
body also includes name, assignee_id, due_date, details, priority, status, and
custom_fields when those values are set.

task.delete
Delete. The node calls DELETE https://api.copper.com/developer_api/v1/tasks/{id}. Text
in braces is filled from the setting or the input field with that name. Required: id.

customerSource.list
List lead/customer sources. The node calls GET
https://api.copper.com/developer_api/v1/customer_sources.

user.list
List/search users. The node calls POST
https://api.copper.com/developer_api/v1/users/search. The body also includes page_size
and page_number when those values are set.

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
Allowed values: company.create (Company Create), company.get (Company Get), company.list
(Company List), company.update (Company Update), company.delete (Company Delete),
person.create (Person Create), person.get (Person Get), person.list (Person List),
person.update (Person Update), person.delete (Person Delete), lead.create (Lead Create),
lead.get (Lead Get), lead.list (Lead List), lead.update (Lead Update), lead.delete (Lead
Delete), opportunity.create (Opportunity Create), opportunity.get (Opportunity Get),
opportunity.list (Opportunity List), opportunity.update (Opportunity Update),
opportunity.delete (Opportunity Delete), project.create (Project Create), project.get
(Project Get), project.list (Project List), project.update (Project Update),
project.delete (Project Delete), task.create (Task Create), task.get (Task Get),
task.list (Task List), task.update (Task Update), task.delete (Task Delete),
customerSource.list (CustomerSource List), user.list (User List), trigger.listen (Listen
(Incoming)). Default is company.create.

id
Copper numeric id for get/update/delete. Copper numeric id. Record id. Required for
company.get, company.update, company.delete, person.get, person.update, person.delete,
lead.get, lead.update, lead.delete, opportunity.get, opportunity.update,
opportunity.delete, project.get, project.update, project.delete, task.get, task.update,
and task.delete.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

name
Display name (required on most creates). Used by 18 operations, including
company.create, company.list, company.update, and person.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

emails
[{email, category}]. Unique per person. Minimize. Used when the operation is
person.create, person.list, person.update, lead.create, and lead.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

email_domain
Company unique domain key. Used when the operation is company.create and company.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

phone_numbers
[{number, category}]. Minimize. Used when the operation is company.create,
company.update, person.create, person.update, lead.create, and lead.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

address
street/city/state/postal_code/country. Minimize. Used when the operation is
company.create, company.update, person.create, person.update, lead.create, and
lead.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

assignee_id
Owner user id. Used by 12 operations, including company.create, company.update,
person.create, and person.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

company_id
Related company for a person. Used when the operation is person.create, person.update,
and opportunity.create.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

pipeline_id
Opportunity pipeline. Used when the operation is opportunity.create and
opportunity.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

pipeline_stage_id
Opportunity stage. Used when the operation is opportunity.create and opportunity.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

monetary_value
Opportunity amount. Used when the operation is opportunity.create and
opportunity.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

due_date
Task due date (Unix timestamp). Used when the operation is task.create and task.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

page_size
Search page size (Copper typical max 200). Used by 7 operations, including company.list,
person.list, lead.list, and opportunity.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

page_number
Search page. Used by 7 operations, including company.list, person.list, lead.list, and
opportunity.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

sort_by
Search sort field. Used when the operation is company.list, person.list, lead.list,
opportunity.list, project.list, and task.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

sort_direction
asc, desc. Used when the operation is company.list, person.list, lead.list,
opportunity.list, project.list, and task.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

custom_fields
[{custom_field_definition_id, value}]. No government ids. Used by 12 operations,
including company.create, company.update, person.create, and person.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

tags
Tag string array. Used by 13 operations, including company.create, company.list,
company.update, and person.create.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

details
Request-body parameter details for operations: company.create, company.update,
person.create, person.update, lead.create, lead.update, opportunity.create,
opportunity.update, project.create, project.update, task.create, task.update.
Description. Used by 12 operations, including company.create, company.update,
person.create, and person.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

assignee_ids
Request-body parameter assignee_ids for operations: company.list, person.list,
lead.list, opportunity.list, project.list, task.list. Used when the operation is
company.list, person.list, lead.list, opportunity.list, project.list, and task.list.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

customer_source_id
Request-body parameter customer_source_id for operation: lead.create. Used when the
operation is lead.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

primary_contact_id
Request-body parameter primary_contact_id for operation: opportunity.create. Used when
the operation is opportunity.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

pipeline_ids
Request-body parameter pipeline_ids for operation: opportunity.list. Used when the
operation is opportunity.list.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

priority
Request-body parameter priority for operations: task.create, task.update. Used when the
operation is task.create and task.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

status
Request-body parameter status for operations: task.create, task.update. Used when the
operation is task.create and task.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

related_resource
Request-body parameter related_resource for operation: task.create. Used when the
operation is task.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data. Inbound webhook events (
listen) emit normalized event data on output.

status
Value for this call.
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
Allowed values: company.create (Company Create), company.get (Company Get), company.list
(Company List), company.update (Company Update), company.delete (Company Delete),
person.create (Person Create), person.get (Person Get), person.list (Person List),
person.update (Person Update), person.delete (Person Delete), lead.create (Lead Create),
lead.get (Lead Get), lead.list (Lead List), lead.update (Lead Update), lead.delete (Lead
Delete), opportunity.create (Opportunity Create), opportunity.get (Opportunity Get),
opportunity.list (Opportunity List), opportunity.update (Opportunity Update),
opportunity.delete (Opportunity Delete), project.create (Project Create), project.get
(Project Get), project.list (Project List), project.update (Project Update),
project.delete (Project Delete), task.create (Task Create), task.get (Task Get),
task.list (Task List), task.update (Task Update), task.delete (Task Delete),
customerSource.list (CustomerSource List), user.list (User List), trigger.listen (Listen
(Incoming)). Default is person.get.

Access Token
Stored as access_token. Copper API key sent as X-PW-AccessToken. Do not put it on the
input. System settings to API Keys. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

User Email
Stored as user_email. Email of the token owner, sent as X-PW-UserEmail (required with
API-key auth). Example: 'owner@example.com'.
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
