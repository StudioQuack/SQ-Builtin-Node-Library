ATTIO

What this node is for

Official Attio REST API v2 (OpenAPI 2.0.0) at https://api.attio.com. Bearer workspace
token (single-workspace API key). Prefer OAuth for multi-workspace apps, engine auth is
Bearer only. person.upsert and company.upsert are PUT upsert-by-matching-attribute.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the Api Key on the Authorization header, with the prefix Bearer.

Calls go to https://api.attio.com.

Timeout Seconds limits how long the node waits. A blank or non-positive value uses 25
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

record.create
Create; throws on unique-attribute conflict. The node calls POST
https://api.attio.com/v2/objects/{object}/records. Text in braces is filled from the
setting or the input field with that name. Required: object and data. The body also
includes values when those values are set. Placement: values is placed at data.values.
The body is JSON.

record.get
One record. The node calls GET
https://api.attio.com/v2/objects/{object}/records/{record_id}. Text in braces is filled
from the setting or the input field with that name. Required: object and record_id.

record.update
Append multiselect; use PUT to overwrite multiselect. The node calls PATCH
https://api.attio.com/v2/objects/{object}/records/{record_id}. Text in braces is filled
from the setting or the input field with that name. Required: object and record_id. The
body also includes data and values when those values are set. Placement: values is
placed at data.values. The body is JSON.

record.search
Filter/sort query or cross-object search. The node calls POST
https://api.attio.com/v2/objects/{object}/records/query. Text in braces is filled from
the setting or the input field with that name. Required: object. The body also includes
filter, sorts, limit, and offset when those values are set. The body is JSON.

record.delete
Delete. The node calls DELETE
https://api.attio.com/v2/objects/{object}/records/{record_id}. Text in braces is filled
from the setting or the input field with that name. Required: object and record_id.

person.upsert
Match on email_addresses (or configured unique attr). The node calls PUT
https://api.attio.com/v2/objects/people/records. Required: data. The body also includes
email and name when those values are set. The query string includes matching_attribute.
Placement: email is placed at data.values.email_addresses[0] and name is placed at
data.values.name. The body is JSON.

company.upsert
Match on domains. The node calls PUT https://api.attio.com/v2/objects/companies/records.
Required: data. The body also includes name and domains when those values are set. The
query string includes matching_attribute. Placement: name is placed at data.values.name
and domains is placed at data.values.domains. The body is JSON.

list.create
Create a list (workspace_access and member access rules apply). The node calls POST
https://api.attio.com/v2/lists. Required: data. The body also includes name,
parent_object, and api_slug when those values are set. Placement: name is placed at
data.name, parent_object is placed at data.parent_object, and api_slug is placed at
data.api_slug. The body is JSON.

list.entry.create
Add a parent record to a list. The node calls POST
https://api.attio.com/v2/lists/{list}/entries. Text in braces is filled from the setting
or the input field with that name. Required: list. The body also includes data,
parent_record_id, parent_object, and entry_values when those values are set. Placement:
parent_record_id is placed at data.parent_record_id, parent_object is placed at
data.parent_object, and entry_values is placed at data.entry_values. The body is JSON.

list.entry.update
Update entry attributes. The node calls PATCH
https://api.attio.com/v2/lists/{list}/entries/{entry_id}. Text in braces is filled from
the setting or the input field with that name. Required: list and entry_id. The body
also includes data, parent_record_id, parent_object, and entry_values when those values
are set. Placement: parent_record_id is placed at data.parent_record_id, parent_object
is placed at data.parent_object, and entry_values is placed at data.entry_values. The
body is JSON.

list.entry.delete
Remove from list. The node calls DELETE
https://api.attio.com/v2/lists/{list}/entries/{entry_id}. Text in braces is filled from
the setting or the input field with that name. Required: list and entry_id.

list.entry.search
Filter/sort entries. The node calls POST
https://api.attio.com/v2/lists/{list}/entries/query. Text in braces is filled from the
setting or the input field with that name. Required: list. The body also includes
filter, sorts, limit, and offset when those values are set. The body is JSON.

attribute.create
Create an attribute. The node calls POST
https://api.attio.com/v2/objects/{object}/attributes. Text in braces is filled from the
setting or the input field with that name. Required: object. The body also includes
data, title, api_slug, and type when those values are set. Placement: title is placed at
data.title, api_slug is placed at data.api_slug, and type is placed at data.type. The
body is JSON.

attribute.archive
Set is_archived: true (no attribute DELETE in v2 index). The node calls POST
https://api.attio.com/v2/objects/{object}/attributes/{attribute_id}/archive. Text in
braces is filled from the setting or the input field with that name. Required: object
and attribute_id.

selectOption.create
Add a select option. The node calls POST
https://api.attio.com/v2/objects/{object}/attributes/{attribute_id}/options. Text in
braces is filled from the setting or the input field with that name. Required: object
and attribute_id. The body also includes data and title when those values are set.
Placement: title is placed at data.title. The body is JSON.

task.create
Create a task. The node calls POST https://api.attio.com/v2/tasks. Required: data. The
body also includes content, format, deadline_at, is_completed, and assignees when those
values are set. Placement: content is placed at data.content, format is placed at
data.format, deadline_at is placed at data.deadline_at, is_completed is placed at
data.is_completed, and assignees is placed at data.assignees. The body is JSON.

task.update
deadline_at, is_completed, linked_records, assignees only. The node calls PATCH
https://api.attio.com/v2/tasks/{task_id}. Text in braces is filled from the setting or
the input field with that name. Required: task_id. The body also includes data, content,
format, deadline_at, is_completed, and assignees when those values are set. Placement:
content is placed at data.content, format is placed at data.format, deadline_at is
placed at data.deadline_at, is_completed is placed at data.is_completed, and assignees
is placed at data.assignees. The body is JSON.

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
Allowed values: record.create (Record Create), record.get (Record Get), record.update
(Record Update), record.search (Record Search), record.delete (Record Delete),
person.upsert (Person Upsert), company.upsert (Company Upsert), list.create (List
Create), list.entry.create (List Entry Create), list.entry.update (List Entry Update),
list.entry.delete (List Entry Delete), list.entry.search (List Entry Search),
attribute.create (Attribute Create), attribute.archive (Attribute Archive),
selectOption.create (SelectOption Create), task.create (Task Create), task.update (Task
Update), trigger.listen (Listen (Incoming)). Default is record.create.

object
Object slug or id for record operations, attribute operations, selectOption.create.
Example: people. Required for record.create, record.get, record.update, record.search,
record.delete, attribute.create, attribute.archive, and selectOption.create.
Optional. The value is text.
Allowed values: common: people, companies, deals, or a custom slug. Leave it empty to
omit it.

data
Attio data envelope escape hatch. Purpose fields merge into data and data.values via
bodyMap and win on conflict. Custom attributes stay in values or here. Example:
{"values":{"job_title":["Engineer"]}}. Required for record.create, person.upsert,
company.upsert, list.create, and task.create.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

values
Record attribute map for record.create/update. Nested as data.values. Keys are attribute
slugs. On person/company upsert use email/name/domains (or the data escape hatch),
values is not sent on those ops. Example: {"email_addresses":["ada@example.com"]}. Used
when the operation is record.create and record.update. On record.create the node places
it at data.values. On record.update the node places it at data.values.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

email
Person email on person.upsert. Nested as data.values.email_addresses[0] (Attio accepts a
string). Example: ada@example.com. Used when the operation is person.upsert. On
person.upsert the node places it at data.values.email_addresses[0].
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

name
Person/company name (data.values.name) on person.upsert and company.upsert, or list name
(data.name) on list.create. Example: Ada Lovelace. Used when the operation is
person.upsert, company.upsert, and list.create. On person.upsert the node places it at
data.values.name. On company.upsert the node places it at data.values.name. On
list.create the node places it at data.name.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

domains
Company domains on company.upsert. Nested as data.values.domains. Example:
["example.com"]. Used when the operation is company.upsert. On company.upsert the node
places it at data.values.domains.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

parent_object
List parent object slug on list.create and list.entry.create/update. Nested as
data.parent_object. Example: people. Used when the operation is list.create,
list.entry.create, and list.entry.update. On list.create the node places it at
data.parent_object. On list.entry.create the node places it at data.parent_object. On
list.entry.update the node places it at data.parent_object.
Optional. The value is text.
Allowed values: common: people, companies, deals. Leave it empty to omit it.

api_slug
API slug on list.create or attribute.create. Nested as data.api_slug. Example:
hot_leads. Used when the operation is list.create and attribute.create. On list.create
the node places it at data.api_slug. On attribute.create the node places it at
data.api_slug.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

parent_record_id
Parent record UUID on list.entry.create/update. Nested as data.parent_record_id.
Example: 0f8c3e2a-. Used when the operation is list.entry.create and list.entry.update.
On list.entry.create the node places it at data.parent_record_id. On list.entry.update
the node places it at data.parent_record_id.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

entry_values
List-entry attribute values on list.entry.create/update. Nested as data.entry_values.
Example: {"stage":["Qualified"]}. Used when the operation is list.entry.create and
list.entry.update. On list.entry.create the node places it at data.entry_values. On
list.entry.update the node places it at data.entry_values.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

title
Attribute or select-option title on attribute.create and selectOption.create. Nested as
data.title. Example: Industry. Used when the operation is attribute.create and
selectOption.create. On attribute.create the node places it at data.title. On
selectOption.create the node places it at data.title.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

type
Attribute type on attribute.create. Nested as data.type. Example: text. Used when the
operation is attribute.create. On attribute.create the node places it at data.type.
Optional. The value is text.
Allowed values: common: text, number, date, timestamp, checkbox, email-address, domain,
select. Leave it empty to omit it.

content
Task text on task.create/update (max 2000). Nested as data.content. Example: Follow up
Monday. Used when the operation is task.create and task.update. On task.create the node
places it at data.content. On task.update the node places it at data.content.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

format
Task content format on task.create/update. Nested as data.format. Example: plaintext.
Used when the operation is task.create and task.update. On task.create the node places
it at data.format. On task.update the node places it at data.format.
Optional. The value is text.
Allowed values: plaintext, markdown. Leave it empty to omit it.

deadline_at
Task deadline ISO-8601 on task.create/update. Nested as data.deadline_at. Example:
2026-12-01T17:00:00.000Z. Used when the operation is task.create and task.update. On
task.create the node places it at data.deadline_at. On task.update the node places it at
data.deadline_at.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

is_completed
Task completed flag on task.create/update. Nested as data.is_completed. Example: false.
Used when the operation is task.create and task.update. On task.create the node places
it at data.is_completed. On task.update the node places it at data.is_completed.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

assignees
Task actor array on task.create/update. Nested as data.assignees. Example:
[{"referenced_actor_type":"workspace-member", "referenced_actor_id":"."}]. Used when the
operation is task.create and task.update. On task.create the node places it at
data.assignees. On task.update the node places it at data.assignees.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

record_id
Record UUID for record.get/update/delete. Example: 0f8c3e2a-. Required for record.get,
record.update, and record.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

filter
Attio filter object for record.search and list.entry.search. Example:
{"email_addresses":{"email_address":{"eq":"ada@example.com"}}}. Used when the operation
is record.search and list.entry.search.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

sorts
Sort array for record.search and list.entry.search. Example: [{"attribute":"created_at",
"direction":"desc"}]. Used when the operation is record.search and list.entry.search.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

limit
Page size for record.search and list.entry.search. Positive integer, Attio caps apply.
Example: 50. Used when the operation is record.search and list.entry.search.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

offset
Offset for record.search and list.entry.search. Example: 0. Used when the operation is
record.search and list.entry.search.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

matching_attribute
Unique attribute slug used as the upsert match query on person.upsert and
company.upsert. Example: email_addresses. Used when the operation is person.upsert and
company.upsert.
Optional. The value is text.
Allowed values: common: email_addresses, domains. Leave it empty to omit it.

list
List id or slug for list.entry operations. Example: hot_leads. Required for
list.entry.create, list.entry.update, list.entry.delete, and list.entry.search.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

entry_id
List entry UUID for list.entry.update/delete. Example: 0f8c3e2a-. Required for
list.entry.update and list.entry.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

attribute_id
Attribute id or slug for attribute.archive and selectOption.create. Example: industry.
Required for attribute.archive and selectOption.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

task_id
Task UUID for task.update. Allowed body fields: deadline_at, is_completed,
linked_records, assignees, content, format. Required for task.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (provider JSON). Inbound
webhook events ( listen) emit normalized event data on output.

status
HTTP status.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON body. Minimize retained PII. Records or entries.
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
Allowed values: record.create (Record Create), record.get (Record Get), record.update
(Record Update), record.search (Record Search), record.delete (Record Delete),
person.upsert (Person Upsert), company.upsert (Company Upsert), list.create (List
Create), list.entry.create (List Entry Create), list.entry.update (List Entry Update),
list.entry.delete (List Entry Delete), list.entry.search (List Entry Search),
attribute.create (Attribute Create), attribute.archive (Attribute Archive),
selectOption.create (SelectOption Create), task.create (Task Create), task.update (Task
Update), trigger.listen (Listen (Incoming)). Default is record.create.

Api Key
Stored as api_key. Workspace API token (developer settings) or OAuth access token.
Authorization: Bearer. Admin API keys are 64 characters, partial copy causes HTTP 401.
This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Timeout Seconds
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
