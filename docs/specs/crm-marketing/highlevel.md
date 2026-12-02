HIGHLEVEL

What this node is for

Official HighLevel (LeadConnector) Public API at https://services.leadconnectorhq.com.
Bearer location PIT or OAuth location access token. API v1 reached end-of-support
2025-12-31, not called. extraHeaders send Version: v3 (current named version;
https://marketplace.gohighlevel.com/docs/ghl/contacts/get-contact/).

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the Access token on the Authorization header, with the prefix Bearer.

Calls go to https://services.leadconnectorhq.com.

Every call also sends Version from the API Version header setting.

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

contact.upsert
Create/update per location duplicate settings (locationId required). The node calls POST
https://services.leadconnectorhq.com/contacts/upsert. Required: locationId. The body
also includes email, phone, firstName, lastName, name, tags, customFields,
createNewIfDuplicateAllowed, dnd, source, assignedTo, address1, city, state, postalCode,
website, and companyName when those values are set.

contact.get
Contact Get. The node calls GET
https://services.leadconnectorhq.com/contacts/{contactId}. Text in braces is filled from
the setting or the input field with that name. Required: contactId.

contact.list
Search/list. Legacy GET /contacts/ is deprecated. The node calls POST
https://services.leadconnectorhq.com/contacts/search. Required: locationId. The body
also includes query, page, pageLimit, and filters when those values are set.

contact.update
Contact Update. The node calls PUT
https://services.leadconnectorhq.com/contacts/{contactId}. Text in braces is filled from
the setting or the input field with that name. Required: contactId. The body also
includes firstName, lastName, name, email, phone, tags, customFields, dnd, source,
assignedTo, address1, city, state, postalCode, website, and companyName when those
values are set.

contact.delete
Contact Delete. The node calls DELETE
https://services.leadconnectorhq.com/contacts/{contactId}. Text in braces is filled from
the setting or the input field with that name. Required: contactId.

opportunity.create
Pipeline deal. The node calls POST https://services.leadconnectorhq.com/opportunities/.
Required: locationId, contactId, pipelineId, and pipelineStageId. The body also includes
name, monetaryValue, and status when those values are set.

opportunity.get
Opportunity Get. The node calls GET
https://services.leadconnectorhq.com/opportunities/{id}. Text in braces is filled from
the setting or the input field with that name. Required: id.

opportunity.list
Query filters. The node calls GET
https://services.leadconnectorhq.com/opportunities/search. Required: locationId. The
query string includes locationId, q, status, pipelineId, and pipelineStageId.

opportunity.update
Opportunity Update. The node calls PUT
https://services.leadconnectorhq.com/opportunities/{id}. Text in braces is filled from
the setting or the input field with that name. Required: id. The body also includes
name, monetaryValue, status, pipelineId, and pipelineStageId when those values are set.

opportunity.delete
Opportunity Delete. The node calls DELETE
https://services.leadconnectorhq.com/opportunities/{id}. Text in braces is filled from
the setting or the input field with that name. Required: id.

task.create
Contact task. The node calls POST
https://services.leadconnectorhq.com/contacts/{contactId}/tasks. Text in braces is
filled from the setting or the input field with that name. Required: contactId and
title. The body also includes dueDate, completed, and assignedTo when those values are
set.

task.get
Task Get. The node calls GET
https://services.leadconnectorhq.com/contacts/{contactId}/tasks/{taskId}. Text in braces
is filled from the setting or the input field with that name. Required: contactId and
taskId.

task.list
Task List. The node calls GET
https://services.leadconnectorhq.com/contacts/{contactId}/tasks. Text in braces is
filled from the setting or the input field with that name. Required: contactId.

task.update
Task Update. The node calls PUT
https://services.leadconnectorhq.com/contacts/{contactId}/tasks/{taskId}. Text in braces
is filled from the setting or the input field with that name. Required: contactId and
taskId. The body also includes title, dueDate, completed, and assignedTo when those
values are set.

task.delete
Task Delete. The node calls DELETE
https://services.leadconnectorhq.com/contacts/{contactId}/tasks/{taskId}. Text in braces
is filled from the setting or the input field with that name. Required: contactId and
taskId.

calendar.freeSlots
Availability. The node calls GET
https://services.leadconnectorhq.com/calendars/{calendarId}/free-slots. Text in braces
is filled from the setting or the input field with that name. Required: calendarId,
startDate, and endDate. The query string includes startDate, endDate, timezone, and
userId.

calendar.book
Book slot. The node calls POST
https://services.leadconnectorhq.com/calendars/events/appointments. Required:
calendarId, locationId, contactId, and startTime. The body also includes endTime, title,
appointmentStatus, and assignedUserId when those values are set.

trigger.listen
Listen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
Per-operation fields using HighLevel JSON keys (locationId, contactId, firstName,.).
Config locationId fills body/query when INPUT locationId is blank. trigger.listen does
not call HTTP.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: contact.upsert (Contact Upsert), contact.get (Contact Get), contact.list
(Contact List), contact.update (Contact Update), contact.delete (Contact Delete),
opportunity.create (Opportunity Create), opportunity.get (Opportunity Get),
opportunity.list (Opportunity List), opportunity.update (Opportunity Update),
opportunity.delete (Opportunity Delete), task.create (Task Create), task.get (Task Get),
task.list (Task List), task.update (Task Update), task.delete (Task Delete),
calendar.freeSlots (Calendar FreeSlots), calendar.book (Calendar Book), trigger.listen
(Listen (Incoming)). Default is contact.upsert.

locationId
Sub-account id. Required on upsert/list/create/book. Copy from config. Required for
contact.upsert, contact.list, opportunity.create, opportunity.list, and calendar.book.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

contactId
Contact id for get/update/delete/tasks/book. Required for contact.get, contact.update,
contact.delete, opportunity.create, task.create, task.get, task.list, task.update,
task.delete, and calendar.book.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

email
Contact email (upsert duplicate-match key). PII, minimize. Used when the operation is
contact.upsert and contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

phone
Contact phone (upsert duplicate-match key). Used when the operation is contact.upsert
and contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

firstName
Given name. Used when the operation is contact.upsert and contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

lastName
Family name. Used when the operation is contact.upsert and contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

name
Full name if not split. Used when the operation is contact.upsert, contact.update,
opportunity.create, and opportunity.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

tags
Tag array. Upsert overwrites all tags if sent. Used when the operation is contact.upsert
and contact.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

customFields
Array { id, field_value } as documented. Used when the operation is contact.upsert and
contact.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

createNewIfDuplicateAllowed
Maps HighLevel createNewIfDuplicateAllowed. Used when the operation is contact.upsert.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

dnd
Do-not-disturb flag. Used when the operation is contact.upsert and contact.update.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

source
Lead source string. Used when the operation is contact.upsert and contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

assignedTo
User id. Used when the operation is contact.upsert, contact.update, task.create, and
task.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

id
Opportunity id for get/update/delete. Required for opportunity.get, opportunity.update,
and opportunity.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

pipelineId
Opportunity pipeline id. Required for opportunity.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

pipelineStageId
Opportunity stage id. Required for opportunity.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

monetaryValue
Opportunity value. Used when the operation is opportunity.create and opportunity.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

status
Opportunity status as documented. Used when the operation is opportunity.create,
opportunity.list, and opportunity.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

query
contact.list search query. Used when the operation is contact.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

page
contact.list page. Used when the operation is contact.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

pageLimit
contact.list page size. Used when the operation is contact.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

filters
Official search filters only. Used when the operation is contact.list.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

taskId
Task id for get/update/delete. Required for task.get, task.update, and task.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

title
Task or appointment title. Required for task.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

dueDate
Task due date. Used when the operation is task.create and task.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

completed
Task completed flag. Used when the operation is task.create and task.update.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

calendarId
Calendar id for free-slots and book. Required for calendar.freeSlots and calendar.book.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

startDate
calendar.freeSlots start (epoch or YYYY-MM-DD as documented). Required for
calendar.freeSlots.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

endDate
calendar.freeSlots end. Required for calendar.freeSlots.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

timezone
IANA timezone for free-slots. Used when the operation is calendar.freeSlots.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

userId
Optional user filter for free-slots. Used when the operation is calendar.freeSlots.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

startTime
calendar.book ISO-8601 start. Required for calendar.book.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

endTime
calendar.book ISO-8601 end. Used when the operation is calendar.book.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

appointmentStatus
e.g. confirmed. Used when the operation is calendar.book.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

assignedUserId
calendar.book assignee. Used when the operation is calendar.book.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

q
Query-string parameter q for operation: opportunity.list. Used when the operation is
opportunity.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

address1
contact.upsert and contact.update address1. Example: 10 Main St. Used when the operation
is contact.upsert and contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

city
contact.upsert and contact.update city. Used when the operation is contact.upsert and
contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

state
contact.upsert and contact.update state. Used when the operation is contact.upsert and
contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

postalCode
contact.upsert and contact.update postalCode. Used when the operation is contact.upsert
and contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

website
contact.upsert and contact.update website. Used when the operation is contact.upsert and
contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

companyName
contact.upsert and contact.update companyName. Used when the operation is contact.upsert
and contact.update.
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
Upstream status code.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON. Secrets never included.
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
(Contact List), contact.update (Contact Update), contact.delete (Contact Delete),
opportunity.create (Opportunity Create), opportunity.get (Opportunity Get),
opportunity.list (Opportunity List), opportunity.update (Opportunity Update),
opportunity.delete (Opportunity Delete), task.create (Task Create), task.get (Task Get),
task.list (Task List), task.update (Task Update), task.delete (Task Delete),
calendar.freeSlots (Calendar FreeSlots), calendar.book (Calendar Book), trigger.listen
(Listen (Incoming)). Default is contact.upsert.

Access token
Stored as access_token. Location-scoped Private Integration Token (pit-.) or OAuth
location access token. Sent as Authorization: Bearer. Agency tokens must not write
contacts. Dashboard: HighLevel Marketplace and Private Integrations. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Location ID
Stored as locationId. Default sub-account id. sends it as JSON/query locationId when
INPUT locationId is blank (contact.upsert/list, opportunity.create/list, calendar.book).
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

API Version header
Stored as api_version. HighLevel Version header sent via extraHeaders. Current named
version is v3 (https://marketplace.gohighlevel.com/docs/ghl/contacts/get-contact/). Date
version 2021-07-28 remains documented as legacy.
Optional. The value is text.
Allowed values: text. Default is v3.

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
