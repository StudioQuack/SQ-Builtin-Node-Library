INSIGHTLY

What this node is for

Official Insightly REST v3.1 at https://api.{pod}.insightly.com/v3.1/. HTTP Basic with
the API key as username (pod from User Settings). JSON only.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the API key as HTTP basic credentials.

Calls go to https://api.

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
Create contact. The node calls POST https://api/.{pod}.insightly.com/v3.1/Contacts. Text
in braces is filled from the setting or the input field with that name. Required: pod
and FIRST_NAME. The body also includes LAST_NAME, EMAIL_ADDRESS, PHONE, TITLE,
ORGANISATION_ID, BACKGROUND, IMAGE_URL, and CUSTOMFIELDS when those values are set.

contact.get
One contact. The node calls GET https://api/.{pod}.insightly.com/v3.1/Contacts/{id}.
Text in braces is filled from the setting or the input field with that name. Required:
pod and id.

contact.list
Page with top/skip (default 100, max 500). The node calls GET
https://api/.{pod}.insightly.com/v3.1/Contacts. Text in braces is filled from the
setting or the input field with that name. Required: pod. The query string includes top,
skip, count_total, field_name, field_value, and updated_after_utc.

contact.update
Partial update; optional If-Match ETag. The node calls PUT
https://api/.{pod}.insightly.com/v3.1/Contacts/{id}. Text in braces is filled from the
setting or the input field with that name. Required: pod and id. The body also includes
FIRST_NAME, LAST_NAME, EMAIL_ADDRESS, PHONE, TITLE, ORGANISATION_ID, BACKGROUND,
IMAGE_URL, and CUSTOMFIELDS when those values are set. Placement: id is placed at
CONTACT_ID.

contact.delete
Delete. The node calls DELETE https://api/.{pod}.insightly.com/v3.1/Contacts/{id}. Text
in braces is filled from the setting or the input field with that name. Required: pod
and id.

organisation.create
Organisation Create. The node calls POST
https://api/.{pod}.insightly.com/v3.1/Organisations. Text in braces is filled from the
setting or the input field with that name. Required: pod and ORGANISATION_NAME. The body
also includes PHONE, WEBSITE, ADDRESS_BILLING_STREET, ADDRESS_BILLING_CITY,
ADDRESS_BILLING_STATE, ADDRESS_BILLING_POSTCODE, ADDRESS_BILLING_COUNTRY, BACKGROUND,
and CUSTOMFIELDS when those values are set.

organisation.get
Organisation Get. The node calls GET
https://api/.{pod}.insightly.com/v3.1/Organisations/{id}. Text in braces is filled from
the setting or the input field with that name. Required: pod and id.

organisation.list
Organisation List. The node calls GET
https://api/.{pod}.insightly.com/v3.1/Organisations. Text in braces is filled from the
setting or the input field with that name. Required: pod. The query string includes top,
skip, count_total, field_name, field_value, and updated_after_utc.

organisation.update
Organisation Update. The node calls PUT
https://api/.{pod}.insightly.com/v3.1/Organisations/{id}. Text in braces is filled from
the setting or the input field with that name. Required: pod and id. The body also
includes ORGANISATION_NAME, PHONE, WEBSITE, ADDRESS_BILLING_STREET,
ADDRESS_BILLING_CITY, ADDRESS_BILLING_STATE, ADDRESS_BILLING_POSTCODE,
ADDRESS_BILLING_COUNTRY, BACKGROUND, and CUSTOMFIELDS when those values are set.
Placement: id is placed at ORGANISATION_ID.

organisation.delete
Organisation Delete. The node calls DELETE
https://api/.{pod}.insightly.com/v3.1/Organisations/{id}. Text in braces is filled from
the setting or the input field with that name. Required: pod and id.

lead.create
Lead Create. The node calls POST https://api/.{pod}.insightly.com/v3.1/Leads. Text in
braces is filled from the setting or the input field with that name. Required: pod and
LAST_NAME. The body also includes FIRST_NAME, EMAIL_ADDRESS, PHONE, TITLE,
ORGANISATION_NAME, LEAD_STATUS_ID, LEAD_SOURCE_ID, BACKGROUND, and CUSTOMFIELDS when
those values are set.

lead.get
Lead Get. The node calls GET https://api/.{pod}.insightly.com/v3.1/Leads/{id}. Text in
braces is filled from the setting or the input field with that name. Required: pod and
id.

lead.list
Lead List. The node calls GET https://api/.{pod}.insightly.com/v3.1/Leads. Text in
braces is filled from the setting or the input field with that name. Required: pod. The
query string includes top, skip, count_total, field_name, field_value, and
updated_after_utc.

lead.update
Lead Update. The node calls PUT https://api/.{pod}.insightly.com/v3.1/Leads/{id}. Text
in braces is filled from the setting or the input field with that name. Required: pod
and id. The body also includes FIRST_NAME, LAST_NAME, EMAIL_ADDRESS, PHONE, TITLE,
ORGANISATION_NAME, LEAD_STATUS_ID, LEAD_SOURCE_ID, BACKGROUND, and CUSTOMFIELDS when
those values are set. Placement: id is placed at LEAD_ID.

lead.delete
Lead Delete. The node calls DELETE https://api/.{pod}.insightly.com/v3.1/Leads/{id}.
Text in braces is filled from the setting or the input field with that name. Required:
pod and id.

opportunity.create
Opportunity Create. The node calls POST
https://api/.{pod}.insightly.com/v3.1/Opportunities. Text in braces is filled from the
setting or the input field with that name. Required: pod, OPPORTUNITY_NAME, and
OPPORTUNITY_STATE. The body also includes OPPORTUNITY_DETAILS, BID_AMOUNT, BID_CURRENCY,
PROBABILITY, FORECAST_CLOSE_DATE, ORGANISATION_ID, and CUSTOMFIELDS when those values
are set.

opportunity.get
Opportunity Get. The node calls GET
https://api/.{pod}.insightly.com/v3.1/Opportunities/{id}. Text in braces is filled from
the setting or the input field with that name. Required: pod and id.

opportunity.list
Opportunity List. The node calls GET
https://api/.{pod}.insightly.com/v3.1/Opportunities. Text in braces is filled from the
setting or the input field with that name. Required: pod. The query string includes top,
skip, count_total, field_name, field_value, and updated_after_utc.

opportunity.update
Opportunity Update. The node calls PUT
https://api/.{pod}.insightly.com/v3.1/Opportunities/{id}. Text in braces is filled from
the setting or the input field with that name. Required: pod and id. The body also
includes OPPORTUNITY_NAME, OPPORTUNITY_STATE, OPPORTUNITY_DETAILS, BID_AMOUNT,
BID_CURRENCY, PROBABILITY, FORECAST_CLOSE_DATE, ORGANISATION_ID, and CUSTOMFIELDS when
those values are set. Placement: id is placed at OPPORTUNITY_ID.

opportunity.delete
Opportunity Delete. The node calls DELETE
https://api/.{pod}.insightly.com/v3.1/Opportunities/{id}. Text in braces is filled from
the setting or the input field with that name. Required: pod and id.

project.create
Project Create. The node calls POST https://api/.{pod}.insightly.com/v3.1/Projects. Text
in braces is filled from the setting or the input field with that name. Required: pod,
PROJECT_NAME, and STATUS. The body also includes PROJECT_DETAILS, OPPORTUNITY_ID, and
CUSTOMFIELDS when those values are set.

project.get
Project Get. The node calls GET https://api/.{pod}.insightly.com/v3.1/Projects/{id}.
Text in braces is filled from the setting or the input field with that name. Required:
pod and id.

task.create
Task Create. The node calls POST https://api/.{pod}.insightly.com/v3.1/Tasks. Text in
braces is filled from the setting or the input field with that name. Required: pod and
TITLE. The body also includes STATUS, DUE_DATE, DETAILS, COMPLETED, PRIORITY,
PUBLICLY_VISIBLE, and CUSTOMFIELDS when those values are set.

task.get
Task Get. The node calls GET https://api/.{pod}.insightly.com/v3.1/Tasks/{id}. Text in
braces is filled from the setting or the input field with that name. Required: pod and
id.

task.list
Task List. The node calls GET https://api/.{pod}.insightly.com/v3.1/Tasks. Text in
braces is filled from the setting or the input field with that name. Required: pod. The
query string includes top, skip, and count_total.

note.create
Note Create. The node calls POST https://api/.{pod}.insightly.com/v3.1/Notes. Text in
braces is filled from the setting or the input field with that name. Required: pod,
TITLE, and BODY. The body also includes OWNER_USER_ID when those values are set.

event.create
Calendar events. The node calls POST https://api/.{pod}.insightly.com/v3.1/Events. Text
in braces is filled from the setting or the input field with that name. Required: pod,
TITLE, START_DATE_UTC, and END_DATE_UTC. The body also includes LOCATION, DETAILS, and
ALL_DAY when those values are set.

customField.list
FIELD_NAME lookup before writes. The node calls GET
https://api/.{pod}.insightly.com/v3.1/CustomFields. Text in braces is filled from the
setting or the input field with that name. Required: pod.

trigger.listen
Listen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
Insightly v3.1 fields using official names (FIRST_NAME, ORGANISATION_NAME,.).
Create/update send only the wired body fields (not the whole input).

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: contact.create (Contact Create), contact.get (Contact Get), contact.list
(Contact List), contact.update (Contact Update), contact.delete (Contact Delete),
organisation.create (Organisation Create), organisation.get (Organisation Get),
organisation.list (Organisation List), organisation.update (Organisation Update),
organisation.delete (Organisation Delete), lead.create (Lead Create), lead.get (Lead
Get), lead.list (Lead List), lead.update (Lead Update), lead.delete (Lead Delete),
opportunity.create (Opportunity Create), opportunity.get (Opportunity Get),
opportunity.list (Opportunity List), opportunity.update (Opportunity Update),
opportunity.delete (Opportunity Delete), project.create (Project Create), project.get
(Project Get), task.create (Task Create), task.get (Task Get), task.list (Task List),
note.create (Note Create), event.create (Event Create), customField.list (CustomField
List), trigger.listen (Listen (Incoming)). Default is contact.create.

id
Record integer id for get/update/delete. Required for contact.get, contact.update,
contact.delete, organisation.get, organisation.update, organisation.delete, lead.get,
lead.update, lead.delete, opportunity.get, opportunity.update, opportunity.delete,
project.get, and task.get. On contact.update the node places it at CONTACT_ID. On
organisation.update the node places it at ORGANISATION_ID. On lead.update the node
places it at LEAD_ID.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

pod
Overrides config pod (^[a-z0-9]+$). Host label only, e.g. na1. Required for
contact.create, contact.get, contact.list, contact.update, contact.delete,
organisation.create, organisation.get, organisation.list, organisation.update,
organisation.delete, lead.create, lead.get, lead.list, lead.update, lead.delete,
opportunity.create, opportunity.get, opportunity.list, opportunity.update,
opportunity.delete, project.create, project.get, task.create, task.get, task.list,
note.create, event.create, and customField.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

top
List page size 1, 500 (Insightly max 500). Used when the operation is contact.list,
organisation.list, lead.list, opportunity.list, and task.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

skip
List offset. Used when the operation is contact.list, organisation.list, lead.list,
opportunity.list, and task.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

count_total
Request X-Total-Count when documented. Adds X-Total-Count. Used when the operation is
contact.list, organisation.list, lead.list, opportunity.list, and task.list.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

field_name
Optional list filter field (Search). Switches to /Search. Used when the operation is
contact.list, organisation.list, lead.list, and opportunity.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

field_value
With field_name. Used when the operation is contact.list, organisation.list, lead.list,
and opportunity.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

updated_after_utc
ISO-8601 yyyy-mm-ddThh:mm:ssZ. Used when the operation is contact.list,
organisation.list, lead.list, and opportunity.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

FIRST_NAME
Insightly FIRST_NAME. contact.create/update, lead.create/update. Example: Ada. PII.
Required for contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

LAST_NAME
Insightly LAST_NAME. Required on lead.create. contact/lead create/update. Example:
Lovelace. PII. Required for lead.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

EMAIL_ADDRESS
Insightly EMAIL_ADDRESS. contact/lead create/update. Example: ada@example.com. PII. Used
when the operation is contact.create, contact.update, lead.create, and lead.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

PHONE
Insightly PHONE. contact/organisation/lead create/update. Example: +1-555-0100. PII.
Used when the operation is contact.create, contact.update, organisation.create,
organisation.update, lead.create, and lead.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

TITLE
Job title (contact/lead) or record title (task/note/event). Example: Engineer. Required
for task.create, note.create, and event.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

ORGANISATION_ID
Insightly ORGANISATION_ID integer. contact/opportunity create/update. Example: 123456.
Used when the operation is contact.create, contact.update, opportunity.create, and
opportunity.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

ORGANISATION_NAME
Insightly ORGANISATION_NAME. organisation.create/update and lead.create/update. Example:
Acme. Required for organisation.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

BACKGROUND
Insightly BACKGROUND notes. contact/organisation/lead create/update. Used when the
operation is contact.create, contact.update, organisation.create, organisation.update,
lead.create, and lead.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

IMAGE_URL
Insightly IMAGE_URL for a contact photo. contact.create/update. Used when the operation
is contact.create and contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

WEBSITE
Insightly WEBSITE. organisation.create/update. Example: https://acme.com. Used when the
operation is organisation.create and organisation.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

ADDRESS_BILLING_STREET
Insightly ADDRESS_BILLING_STREET. organisation.create/update. Used when the operation is
organisation.create and organisation.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

ADDRESS_BILLING_CITY
Insightly ADDRESS_BILLING_CITY. organisation.create/update. Used when the operation is
organisation.create and organisation.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

ADDRESS_BILLING_STATE
Insightly ADDRESS_BILLING_STATE. organisation.create/update. Used when the operation is
organisation.create and organisation.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

ADDRESS_BILLING_POSTCODE
Insightly ADDRESS_BILLING_POSTCODE. organisation.create/update. Used when the operation
is organisation.create and organisation.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

ADDRESS_BILLING_COUNTRY
Insightly ADDRESS_BILLING_COUNTRY. organisation.create/update. Used when the operation
is organisation.create and organisation.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

LEAD_STATUS_ID
Insightly LEAD_STATUS_ID. lead.create/update. Used when the operation is lead.create and
lead.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

LEAD_SOURCE_ID
Insightly LEAD_SOURCE_ID. lead.create/update. Used when the operation is lead.create and
lead.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

OPPORTUNITY_NAME
Insightly OPPORTUNITY_NAME. Required on opportunity.create. Example: Q4 deal. Required
for opportunity.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

OPPORTUNITY_STATE
Insightly OPPORTUNITY_STATE. Required on opportunity.create. Required for
opportunity.create.
Optional. The value is text.
Allowed values: Open, Suspended, Abandoned, Lost, Won. Leave it empty to omit it.

OPPORTUNITY_DETAILS
Insightly OPPORTUNITY_DETAILS. opportunity.create/update. Used when the operation is
opportunity.create and opportunity.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

BID_AMOUNT
Insightly BID_AMOUNT. opportunity.create/update. Example: 15000. Used when the operation
is opportunity.create and opportunity.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

BID_CURRENCY
Insightly BID_CURRENCY ISO code. opportunity.create/update. Example: USD. Used when the
operation is opportunity.create and opportunity.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

PROBABILITY
Insightly PROBABILITY 0, 100. opportunity.create/update. Example: 40. Used when the
operation is opportunity.create and opportunity.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

FORECAST_CLOSE_DATE
Insightly FORECAST_CLOSE_DATE (UTC date). opportunity.create/update. Example:
2026-12-01. Used when the operation is opportunity.create and opportunity.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

PROJECT_NAME
Insightly PROJECT_NAME. Required on project.create. Required for project.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

STATUS
Insightly STATUS. project.create (Not Started, In Progress, Deferred, Cancelled,
Completed) or task.create (NOT STARTED, IN PROGRESS, COMPLETED, WAITING, DEFERRED).
Required for project.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

PROJECT_DETAILS
Insightly PROJECT_DETAILS. project.create. Used when the operation is project.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

OPPORTUNITY_ID
Insightly OPPORTUNITY_ID. project.create. Used when the operation is project.create.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

DUE_DATE
Insightly DUE_DATE (UTC). task.create. Example: 2026-12-01 17:00:00. Used when the
operation is task.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

DETAILS
Insightly DETAILS. task.create and event.create. Used when the operation is task.create
and event.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

COMPLETED
Insightly COMPLETED. task.create. Used when the operation is task.create.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

PRIORITY
Insightly PRIORITY 1 (low), 3 (high). task.create. Example: 2. Used when the operation
is task.create.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

PUBLICLY_VISIBLE
Insightly PUBLICLY_VISIBLE. task.create. Used when the operation is task.create.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

BODY
Insightly BODY. Required on note.create. Required for note.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

OWNER_USER_ID
Insightly OWNER_USER_ID. note.create. Used when the operation is note.create.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

LOCATION
Insightly LOCATION. event.create. Example: 10 Main St. Used when the operation is
event.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

START_DATE_UTC
Insightly START_DATE_UTC. Required on event.create. Example: 2026-12-01 15:00:00.
Required for event.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

END_DATE_UTC
Insightly END_DATE_UTC. Required on event.create. Example: 2026-12-01 16:00:00. Required
for event.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

ALL_DAY
Insightly ALL_DAY. event.create. Used when the operation is event.create.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

CUSTOMFIELDS
Insightly CUSTOMFIELDS array [{CUSTOM_FIELD_ID, FIELD_VALUE}]. Escape hatch for custom
fields on create/update. Used by 10 operations, including contact.create,
contact.update, organisation.create, and organisation.update.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (record or list). Inbound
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
Allowed values: contact.create (Contact Create), contact.get (Contact Get), contact.list
(Contact List), contact.update (Contact Update), contact.delete (Contact Delete),
organisation.create (Organisation Create), organisation.get (Organisation Get),
organisation.list (Organisation List), organisation.update (Organisation Update),
organisation.delete (Organisation Delete), lead.create (Lead Create), lead.get (Lead
Get), lead.list (Lead List), lead.update (Lead Update), lead.delete (Lead Delete),
opportunity.create (Opportunity Create), opportunity.get (Opportunity Get),
opportunity.list (Opportunity List), opportunity.update (Opportunity Update),
opportunity.delete (Opportunity Delete), project.create (Project Create), project.get
(Project Get), task.create (Task Create), task.get (Task Get), task.list (Task List),
note.create (Note Create), event.create (Event Create), customField.list (CustomField
List), trigger.listen (Listen (Incoming)). Default is contact.list.

API key
Stored as api_key. Insightly user API key. Official contract: HTTP Basic username = key,
password empty (Base64 of key:). Basic encodes {api_key}:{api_key} because empty
password is not representable. User Settings to API. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Pod
Regional pod host label only (e.g. na1). Interpolated into
https://api.{pod}.insightly.com/v3.1/. Shown under User Settings next to the API key.
Required. The value is text.
Allowed values: text. Default is na1.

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
