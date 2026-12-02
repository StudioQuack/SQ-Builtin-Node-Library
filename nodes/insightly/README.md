INSIGHTLY

What this node is for

This node creates and updates contacts, organisations, and leads in Insightly. The API key is sent as basic authentication. The host includes the pod in your Insightly address. Configure the webhook URL in Insightly System Settings. Inbound webhooks: selecting the :listen operation (trigger.listen) via webhook_key (the webhook key) hides the input port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

The node calls https://api. The username and secret in settings are sent as basic authentication. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port. Listen operations do not call the provider. An incoming webhook starts the workflow, and the event is on the output port.

contact.create
Sends POST https://api/.{pod}.insightly.com/v3.1/Contacts. You must send pod and FIRST_NAME.

contact.get
Sends GET https://api/.{pod}.insightly.com/v3.1/Contacts/{id}. You must send pod and id.

contact.list
Sends GET https://api/.{pod}.insightly.com/v3.1/Contacts. You must send pod.

contact.update
Sends PUT https://api/.{pod}.insightly.com/v3.1/Contacts/{id}. You must send pod and id.

contact.delete
Sends DELETE https://api/.{pod}.insightly.com/v3.1/Contacts/{id}. You must send pod and id.

organisation.create
Sends POST https://api/.{pod}.insightly.com/v3.1/Organisations. You must send pod and ORGANISATION_NAME.

organisation.get
Sends GET https://api/.{pod}.insightly.com/v3.1/Organisations/{id}. You must send pod and id.

organisation.list
Sends GET https://api/.{pod}.insightly.com/v3.1/Organisations. You must send pod.

organisation.update
Sends PUT https://api/.{pod}.insightly.com/v3.1/Organisations/{id}. You must send pod and id.

organisation.delete
Sends DELETE https://api/.{pod}.insightly.com/v3.1/Organisations/{id}. You must send pod and id.

lead.create
Sends POST https://api/.{pod}.insightly.com/v3.1/Leads. You must send pod and LAST_NAME.

lead.get
Sends GET https://api/.{pod}.insightly.com/v3.1/Leads/{id}. You must send pod and id.

lead.list
Sends GET https://api/.{pod}.insightly.com/v3.1/Leads. You must send pod.

lead.update
Sends PUT https://api/.{pod}.insightly.com/v3.1/Leads/{id}. You must send pod and id.

lead.delete
Sends DELETE https://api/.{pod}.insightly.com/v3.1/Leads/{id}. You must send pod and id.

opportunity.create
Sends POST https://api/.{pod}.insightly.com/v3.1/Opportunities. You must send pod, OPPORTUNITY_NAME, and OPPORTUNITY_STATE.

opportunity.get
Sends GET https://api/.{pod}.insightly.com/v3.1/Opportunities/{id}. You must send pod and id.

opportunity.list
Sends GET https://api/.{pod}.insightly.com/v3.1/Opportunities. You must send pod.

opportunity.update
Sends PUT https://api/.{pod}.insightly.com/v3.1/Opportunities/{id}. You must send pod and id.

opportunity.delete
Sends DELETE https://api/.{pod}.insightly.com/v3.1/Opportunities/{id}. You must send pod and id.

project.create
Sends POST https://api/.{pod}.insightly.com/v3.1/Projects. You must send pod, PROJECT_NAME, and STATUS.

project.get
Sends GET https://api/.{pod}.insightly.com/v3.1/Projects/{id}. You must send pod and id.

task.create
Sends POST https://api/.{pod}.insightly.com/v3.1/Tasks. You must send pod and TITLE.

task.get
Sends GET https://api/.{pod}.insightly.com/v3.1/Tasks/{id}. You must send pod and id.

task.list
Sends GET https://api/.{pod}.insightly.com/v3.1/Tasks. You must send pod.

note.create
Sends POST https://api/.{pod}.insightly.com/v3.1/Notes. You must send pod, TITLE, and BODY.

event.create
Sends POST https://api/.{pod}.insightly.com/v3.1/Events. You must send pod, TITLE, START_DATE_UTC, and END_DATE_UTC.

customField.list
Sends GET https://api/.{pod}.insightly.com/v3.1/CustomFields. You must send pod.

trigger.listen
Incoming webhook. The node does not call the provider. Set the webhook key and the provider secret in settings. The event arrives on the output port.

Input port: input

This port is required. Send one object. Insightly v3.1 fields using official names (FIRST_NAME, ORGANISATION_NAME, …). Create/update send only the wired body fields (not the whole input). Do not put api_key here. Example: {"operation":"contact.create","FIRST_NAME":"Ada","LAST_NAME":"Lovelace"}.

operation
Overrides config. EXACT catalog verb including trigger.listen. trigger.listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (hides the input port).
Optional. Text.
Allowed values: contact.create (Contact Create), contact.get (Contact Get), contact.list (Contact List), contact.update (Contact Update), contact.delete (Contact Delete), organisation.create (Organisation Create), organisation.get (Organisation Get), organisation.list (Organisation List), organisation.update (Organisation Update), organisation.delete (Organisation Delete), lead.create (Lead Create), lead.get (Lead Get), lead.list (Lead List), lead.update (Lead Update), lead.delete (Lead Delete), opportunity.create (Opportunity Create), opportunity.get (Opportunity Get), opportunity.list (Opportunity List), opportunity.update (Opportunity Update), opportunity.delete (Opportunity Delete), project.create (Project Create), project.get (Project Get), task.create (Task Create), task.get (Task Get), task.list (Task List), note.create (Note Create), event.create (Event Create), customField.list (CustomField List), or trigger.listen (Listen (Incoming)).

id
Record integer id for get/update/delete. On contact.update, the node writes it to CONTACT_ID. On organisation.update, the node writes it to ORGANISATION_ID. On lead.update, the node writes it to LEAD_ID. On opportunity.update, the node writes it to OPPORTUNITY_ID.
Optional. Text. Required when you run contact.get, contact.update, contact.delete, organisation.get, organisation.update, or organisation.delete and 8 more.
Allowed values: Text this field accepts. Leave it empty to omit it.

pod
Overrides config pod (^[a-z0-9]+$). Host label only, e.g. na1.
Optional. Text. Required when you run contact.create, contact.get, contact.list, contact.update, contact.delete, or organisation.create and 22 more.
Allowed values: Text this field accepts. Leave it empty to omit it.

top
List page size 1 to 500 (Insightly max 500).
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

skip
List offset.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

count_total
Request X-Total-Count when documented.
Optional. Yes or no.
Allowed values: Yes or no.

field_name
Optional list filter field (Search).
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

field_value
With field_name.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

updated_after_utc
ISO-8601 yyyy-mm-ddThh:mm:ssZ.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

FIRST_NAME
Insightly FIRST_NAME. contact.create/update, lead.create/update. Example: Ada. PII.
Optional. Text. Required when you run contact.create.
Allowed values: Text this field accepts. Leave it empty to omit it.

LAST_NAME
Insightly LAST_NAME. Required on lead.create. contact/lead create/update. Example: Lovelace. PII.
Optional. Text. Required when you run lead.create.
Allowed values: Text this field accepts. Leave it empty to omit it.

EMAIL_ADDRESS
Insightly EMAIL_ADDRESS. contact/lead create/update. Example: ada@example.com. PII.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

PHONE
Insightly PHONE. contact/organisation/lead create/update. Example: +1-555-0100. PII.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

TITLE
Job title (contact/lead) or record title (task/note/event). Example: Engineer.
Optional. Text. Required when you run task.create, note.create, or event.create.
Allowed values: Text this field accepts. Leave it empty to omit it.

ORGANISATION_ID
Insightly ORGANISATION_ID integer. contact/opportunity create/update. Example: 123456.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

ORGANISATION_NAME
Insightly ORGANISATION_NAME. organisation.create/update and lead.create/update. Example: Acme.
Optional. Text. Required when you run organisation.create.
Allowed values: Text this field accepts. Leave it empty to omit it.

BACKGROUND
Insightly BACKGROUND notes. contact/organisation/lead create/update.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

IMAGE_URL
Insightly IMAGE_URL for a contact photo. contact.create/update.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

WEBSITE
Insightly WEBSITE. organisation.create/update. Example: https://acme.com.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

ADDRESS_BILLING_STREET
Insightly ADDRESS_BILLING_STREET. organisation.create/update.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

ADDRESS_BILLING_CITY
Insightly ADDRESS_BILLING_CITY. organisation.create/update.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

ADDRESS_BILLING_STATE
Insightly ADDRESS_BILLING_STATE. organisation.create/update.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

ADDRESS_BILLING_POSTCODE
Insightly ADDRESS_BILLING_POSTCODE. organisation.create/update.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

ADDRESS_BILLING_COUNTRY
Insightly ADDRESS_BILLING_COUNTRY. organisation.create/update.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

LEAD_STATUS_ID
Insightly LEAD_STATUS_ID. lead.create/update.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

LEAD_SOURCE_ID
Insightly LEAD_SOURCE_ID. lead.create/update.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

OPPORTUNITY_NAME
Insightly OPPORTUNITY_NAME. Required on opportunity.create. Example: Q4 deal.
Optional. Text. Required when you run opportunity.create.
Allowed values: Text this field accepts. Leave it empty to omit it.

OPPORTUNITY_STATE
Insightly OPPORTUNITY_STATE. EXACT: Open or Suspended or Abandoned or Lost or Won. Required on opportunity.create.
Optional. Text. Required when you run opportunity.create.
Allowed values: Open or Suspended or Abandoned or Lost or Won.

OPPORTUNITY_DETAILS
Insightly OPPORTUNITY_DETAILS. opportunity.create/update.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

BID_AMOUNT
Insightly BID_AMOUNT. opportunity.create/update. Example: 15000.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

BID_CURRENCY
Insightly BID_CURRENCY ISO code. opportunity.create/update. Example: USD.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

PROBABILITY
Insightly PROBABILITY 0 to 100. opportunity.create/update. Example: 40.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

FORECAST_CLOSE_DATE
Insightly FORECAST_CLOSE_DATE (UTC date). opportunity.create/update. Example: 2026-12-01.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

PROJECT_NAME
Insightly PROJECT_NAME. Required on project.create.
Optional. Text. Required when you run project.create.
Allowed values: Text this field accepts. Leave it empty to omit it.

STATUS
Insightly STATUS. project.create (Not Started or In Progress or Deferred or Cancelled or Completed) or task.create (NOT STARTED or IN PROGRESS or COMPLETED or WAITING or DEFERRED).
Optional. Text. Required when you run project.create.
Allowed values: Text this field accepts. Leave it empty to omit it.

PROJECT_DETAILS
Insightly PROJECT_DETAILS. project.create.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

OPPORTUNITY_ID
Insightly OPPORTUNITY_ID. project.create.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

DUE_DATE
Insightly DUE_DATE (UTC). task.create. Example: 2026-12-01 17:00:00.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

DETAILS
Insightly DETAILS. task.create / event.create.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

COMPLETED
Insightly COMPLETED. task.create.
Optional. Yes or no.
Allowed values: Yes or no.

PRIORITY
Insightly PRIORITY 1 (low) to 3 (high). task.create. Example: 2.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

PUBLICLY_VISIBLE
Insightly PUBLICLY_VISIBLE. task.create.
Optional. Yes or no.
Allowed values: Yes or no.

BODY
Insightly BODY. Required on note.create.
Optional. Text. Required when you run note.create.
Allowed values: Text this field accepts. Leave it empty to omit it.

OWNER_USER_ID
Insightly OWNER_USER_ID. note.create.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

LOCATION
Insightly LOCATION. event.create. Example: 10 Main St.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

START_DATE_UTC
Insightly START_DATE_UTC. Required on event.create. Example: 2026-12-01 15:00:00.
Optional. Text. Required when you run event.create.
Allowed values: Text this field accepts. Leave it empty to omit it.

END_DATE_UTC
Insightly END_DATE_UTC. Required on event.create. Example: 2026-12-01 16:00:00.
Optional. Text. Required when you run event.create.
Allowed values: Text this field accepts. Leave it empty to omit it.

ALL_DAY
Insightly ALL_DAY. event.create.
Optional. Yes or no.
Allowed values: Yes or no.

CUSTOMFIELDS
Insightly CUSTOMFIELDS array [{CUSTOM_FIELD_ID, FIELD_VALUE}]. Escape hatch for custom fields on create/update.
Optional. List.
Allowed values: A list. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (record or list). Inbound webhook events (:listen) emit normalized event data on output. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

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
Required. Choice. Default is contact.list.
Allowed values: contact.create (Contact Create), contact.get (Contact Get), contact.list (Contact List), contact.update (Contact Update), contact.delete (Contact Delete), organisation.create (Organisation Create), organisation.get (Organisation Get), organisation.list (Organisation List), organisation.update (Organisation Update), organisation.delete (Organisation Delete), lead.create (Lead Create), lead.get (Lead Get), lead.list (Lead List), lead.update (Lead Update), lead.delete (Lead Delete), opportunity.create (Opportunity Create), opportunity.get (Opportunity Get), opportunity.list (Opportunity List), opportunity.update (Opportunity Update), opportunity.delete (Opportunity Delete), project.create (Project Create), project.get (Project Get), task.create (Task Create), task.get (Task Get), task.list (Task List), note.create (Note Create), event.create (Event Create), customField.list (CustomField List), or trigger.listen (Listen (Incoming)).

API key
Insightly user API key. Official contract: HTTP Basic username = key, password empty (Base64 of key:). the connector Basic encodes {api_key}:{api_key} because empty password is not representable. Never log. User Settings then API. Store this as a secret. Keep it off the input.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Pod
Regional pod host label only (e.g. na1). Interpolated into https://api.{pod}.insightly.com/v3.1/. Shown under User Settings next to the API key.
Required. Text. Default is na1.
Allowed values: Text this field accepts.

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
