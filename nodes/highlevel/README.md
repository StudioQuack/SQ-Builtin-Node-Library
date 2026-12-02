HIGHLEVEL

What this node is for

This node creates and updates contacts, opportunities, and tasks in HighLevel (LeadConnector). Bearer location PIT or OAuth location access token. Inbound webhooks: selecting the :listen operation (trigger.listen) via webhook_key (the webhook key) hides the input port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

The node calls https://services.leadconnectorhq.com. The access token in settings is sent as a Bearer authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port. Listen operations do not call the provider. An incoming webhook starts the workflow, and the event is on the output port.

contact.upsert
Sends POST https://services.leadconnectorhq.com/contacts/upsert. You must send locationId.

contact.get
Sends GET https://services.leadconnectorhq.com/contacts/{contactId}. You must send contactId.

contact.list
Sends POST https://services.leadconnectorhq.com/contacts/search. You must send locationId.

contact.update
Sends PUT https://services.leadconnectorhq.com/contacts/{contactId}. You must send contactId.

contact.delete
Sends DELETE https://services.leadconnectorhq.com/contacts/{contactId}. You must send contactId.

opportunity.create
Sends POST https://services.leadconnectorhq.com/opportunities/. You must send locationId, contactId, pipelineId, and pipelineStageId.

opportunity.get
Sends GET https://services.leadconnectorhq.com/opportunities/{id}. You must send id.

opportunity.list
Sends GET https://services.leadconnectorhq.com/opportunities/search. You must send locationId.

opportunity.update
Sends PUT https://services.leadconnectorhq.com/opportunities/{id}. You must send id.

opportunity.delete
Sends DELETE https://services.leadconnectorhq.com/opportunities/{id}. You must send id.

task.create
Sends POST https://services.leadconnectorhq.com/contacts/{contactId}/tasks. You must send contactId and title.

task.get
Sends GET https://services.leadconnectorhq.com/contacts/{contactId}/tasks/{taskId}. You must send contactId and taskId.

task.list
Sends GET https://services.leadconnectorhq.com/contacts/{contactId}/tasks. You must send contactId.

task.update
Sends PUT https://services.leadconnectorhq.com/contacts/{contactId}/tasks/{taskId}. You must send contactId and taskId.

task.delete
Sends DELETE https://services.leadconnectorhq.com/contacts/{contactId}/tasks/{taskId}. You must send contactId and taskId.

calendar.freeSlots
Sends GET https://services.leadconnectorhq.com/calendars/{calendarId}/free-slots. You must send calendarId, startDate, and endDate.

calendar.book
Sends POST https://services.leadconnectorhq.com/calendars/events/appointments. You must send calendarId, locationId, contactId, and startTime.

trigger.listen
Incoming webhook. The node does not call the provider. Set the webhook key and the provider secret in settings. The event arrives on the output port.

Input port: input

This port is required. Send one object. Per-operation fields using HighLevel JSON keys (locationId, contactId, firstName, …). Config locationId fills body/query when input locationId is blank. trigger.listen does not call HTTP. Do not put access_token here. Example: {"operation":"contact.upsert","email":"ada@example.com"}.

operation
Overrides config operation when non-blank. EXACT catalog verbs including trigger.listen. trigger.listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (hides the input port).
Optional. Text.
Allowed values: contact.upsert (Contact Upsert), contact.get (Contact Get), contact.list (Contact List), contact.update (Contact Update), contact.delete (Contact Delete), opportunity.create (Opportunity Create), opportunity.get (Opportunity Get), opportunity.list (Opportunity List), opportunity.update (Opportunity Update), opportunity.delete (Opportunity Delete), task.create (Task Create), task.get (Task Get), task.list (Task List), task.update (Task Update), task.delete (Task Delete), calendar.freeSlots (Calendar FreeSlots), calendar.book (Calendar Book), or trigger.listen (Listen (Incoming)).

locationId
Sub-account id. Required on upsert/list/create/book. Copy from config.
Optional. Text. Required when you run contact.upsert, contact.list, opportunity.create, opportunity.list, or calendar.book.
Allowed values: Text this field accepts. Leave it empty to omit it.

contactId
Contact id for get/update/delete/tasks/book.
Optional. Text. Required when you run contact.get, contact.update, contact.delete, opportunity.create, task.create, or task.get and 4 more.
Allowed values: Text this field accepts. Leave it empty to omit it.

email
Contact email (upsert duplicate-match key). PII, minimize.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

phone
Contact phone (upsert duplicate-match key).
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

firstName
Given name.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

lastName
Family name.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

name
Full name if not split.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

tags
Tag array. Upsert overwrites all tags if sent.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

customFields
Array { id, field_value } as documented.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

createNewIfDuplicateAllowed
Maps HighLevel createNewIfDuplicateAllowed.
Optional. Yes or no.
Allowed values: Yes or no.

dnd
Do-not-disturb flag.
Optional. Yes or no.
Allowed values: Yes or no.

source
Lead source string.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

assignedTo
User id.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

id
Opportunity id for get/update/delete.
Optional. Text. Required when you run opportunity.get, opportunity.update, or opportunity.delete.
Allowed values: Text this field accepts. Leave it empty to omit it.

pipelineId
Opportunity pipeline id.
Optional. Text. Required when you run opportunity.create.
Allowed values: Text this field accepts. Leave it empty to omit it.

pipelineStageId
Opportunity stage id.
Optional. Text. Required when you run opportunity.create.
Allowed values: Text this field accepts. Leave it empty to omit it.

monetaryValue
Opportunity value.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

status
Opportunity status as documented.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

query
contact.list search query.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

page
contact.list page.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

pageLimit
contact.list page size.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

filters
Official search filters only.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

taskId
Task id for get/update/delete.
Optional. Text. Required when you run task.get, task.update, or task.delete.
Allowed values: Text this field accepts. Leave it empty to omit it.

title
Task or appointment title.
Optional. Text. Required when you run task.create.
Allowed values: Text this field accepts. Leave it empty to omit it.

dueDate
Task due date.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

completed
Task completed flag.
Optional. Yes or no.
Allowed values: Yes or no.

calendarId
Calendar id for free-slots and book.
Optional. Text. Required when you run calendar.freeSlots or calendar.book.
Allowed values: Text this field accepts. Leave it empty to omit it.

startDate
calendar.freeSlots start (epoch or YYYY-MM-DD as documented).
Optional. Text. Required when you run calendar.freeSlots.
Allowed values: Text this field accepts. Leave it empty to omit it.

endDate
calendar.freeSlots end.
Optional. Text. Required when you run calendar.freeSlots.
Allowed values: Text this field accepts. Leave it empty to omit it.

timezone
IANA timezone for free-slots.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

userId
Optional user filter for free-slots.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

startTime
calendar.book ISO-8601 start.
Optional. Text. Required when you run calendar.book.
Allowed values: Text this field accepts. Leave it empty to omit it.

endTime
calendar.book ISO-8601 end.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

appointmentStatus
e.g. confirmed.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

assignedUserId
calendar.book assignee.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

q
Free text to search for. The node sends it in the query string for opportunity.list. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

address1
contact.upsert / contact.update address1. Example: 10 Main St.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

city
contact.upsert / contact.update city.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

state
contact.upsert / contact.update state.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

postalCode
contact.upsert / contact.update postalCode.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

website
contact.upsert / contact.update website.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

companyName
contact.upsert / contact.update companyName.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (provider JSON). Inbound webhook events (:listen) emit normalized event data on output. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

http_status
Upstream status code.
Present when the result includes it. Number.
Allowed values: A number.

data
Provider JSON. Secrets never included.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Default operation when input.operation is blank. Selecting trigger.listen (:listen role) reveals webhook_key (the webhook key), hides the input port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required. Choice. Default is contact.upsert.
Allowed values: contact.upsert (Contact Upsert), contact.get (Contact Get), contact.list (Contact List), contact.update (Contact Update), contact.delete (Contact Delete), opportunity.create (Opportunity Create), opportunity.get (Opportunity Get), opportunity.list (Opportunity List), opportunity.update (Opportunity Update), opportunity.delete (Opportunity Delete), task.create (Task Create), task.get (Task Get), task.list (Task List), task.update (Task Update), task.delete (Task Delete), calendar.freeSlots (Calendar FreeSlots), calendar.book (Calendar Book), or trigger.listen (Listen (Incoming)).

Access token
Stored as access_token. Location-scoped Private Integration Token (pit-…) or OAuth location access token. Sent as Authorization: Bearer. Agency tokens must not write contacts. Never log. Dashboard: HighLevel Marketplace / Private Integrations. Store this as a secret. Keep it off the input.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Location ID
Default sub-account id. the connector sends it as JSON/query locationId when input locationId is blank (contact.upsert/list, opportunity.create/list, calendar.book).
Optional. Text. Required when you run contact.upsert, contact.list, opportunity.create, opportunity.list, or calendar.book.
Allowed values: Text this field accepts. Leave it empty to omit it.

API Version header
Stored as api_version. HighLevel Version header sent via extraHeaders. Current named version is v3 (https://marketplace.gohighlevel.com/docs/ghl/contacts/get-contact/). Date version 2021-07-28 remains documented as legacy.
Optional. Text. Default is v3.
Allowed values: Text this field accepts. Leave it empty to omit it.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 then 25.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

Webhook Key
Stored as webhook_key. Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional. Webhook key.
Allowed values: The webhook key issued for this node.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
