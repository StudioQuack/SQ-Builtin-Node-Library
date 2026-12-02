MICROSOFT DYNAMICS 365

What this node is for

Use Microsoft Dynamics 365 for Dataverse Web API v9.2, Dynamics 365 Sales tables.
Creates/updates post official logical names (name, emailaddress1, firstname, …) at the JSON
root; lookups use _bind to @odata.bind.

How it works

The node sends access_token on the Authorization header, using the prefix Bearer. You set the
service address on the node. The catalog leaves the host blank or fills it from settings. Every
call also sends OData-MaxVersion set to 4.0, OData-Version set to 4.0, Accept set to
application/json, Prefer set to return=representation. Choose the operation in settings, or send
operation on the input to override it for one run. Fill the fields that operation needs. Secrets
stay in settings. Do not put them on the input. The listen operation is different. The node
waits for the vendor to call in, and that callback starts the workflow. Set the webhook key for
that mode.

Operations

account.create
The call is POST /accounts. Required on this operation: org_host. The body is built from the
input fields for this operation.

account.get
The call is GET /accounts({id}). Required on this operation: org_host, id. Query fields:
$select.

account.list
The call is GET /accounts. Required on this operation: org_host. Query fields: $select, $filter,
$orderby, $top.

account.update
The call is PATCH /accounts({id}). Required on this operation: org_host, id. The body is built
from the input fields for this operation.

account.delete
The call is DELETE /accounts({id}). Required on this operation: org_host, id.

contact.create
The call is POST /contacts. Required on this operation: org_host. The body is built from the
input fields for this operation.

contact.get
The call is GET /contacts({id}). Required on this operation: org_host, id. Query fields:
$select.

contact.list
The call is GET /contacts. Required on this operation: org_host. Query fields: $select, $filter,
$orderby, $top.

contact.update
The call is PATCH /contacts({id}). Required on this operation: org_host, id. The body is built
from the input fields for this operation.

contact.delete
The call is DELETE /contacts({id}). Required on this operation: org_host, id.

lead.create
The call is POST /leads. Required on this operation: org_host. The body is built from the input
fields for this operation.

lead.get
The call is GET /leads({id}). Required on this operation: org_host, id. Query fields: $select.

lead.list
The call is GET /leads. Required on this operation: org_host. Query fields: $select, $filter,
$orderby, $top.

lead.update
The call is PATCH /leads({id}). Required on this operation: org_host, id. The body is built from
the input fields for this operation.

lead.convert
The call is POST /leads({id})/Microsoft.Dynamics.CRM.QualifyLead. Required on this operation:
org_host, id. Body fields: CreateAccount, CreateContact, CreateOpportunity, Status,
create_account, create_contact, create_opportunity, status.

opportunity.create
The call is POST /opportunities. Required on this operation: org_host. The body is built from
the input fields for this operation.

opportunity.get
The call is GET /opportunities({id}). Required on this operation: org_host, id. Query fields:
$select.

opportunity.list
The call is GET /opportunities. Required on this operation: org_host. Query fields: $select,
$filter, $orderby, $top.

opportunity.update
The call is PATCH /opportunities({id}). Required on this operation: org_host, id. The body is
built from the input fields for this operation.

opportunity.delete
The call is DELETE /opportunities({id}). Required on this operation: org_host, id.

incident.create
The call is POST /incidents. Required on this operation: org_host. The body is built from the
input fields for this operation.

incident.get
The call is GET /incidents({id}). Required on this operation: org_host, id. Query fields:
$select.

incident.list
The call is GET /incidents. Required on this operation: org_host. Query fields: $select,
$filter, $orderby, $top.

incident.update
The call is PATCH /incidents({id}). Required on this operation: org_host, id. The body is built
from the input fields for this operation.

activity.create
The call is POST /{activity_set}. Required on this operation: org_host, activity_set. The body
is built from the input fields for this operation.

whoami
The call is GET /WhoAmI. Required on this operation: org_host.

fetchXml.query
The call is GET /{entity_set}. Required on this operation: org_host, entity_set, fetch_xml.
Query fields: fetch_xml.

trigger.listen
This operation waits for an inbound webhook. It does not send an outbound request. Put the
webhook key in settings so the callback is routed to this node. The input port is not what
starts the run.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here.

operation
Overrides settings operation when non-blank. Accepted values: account.create or account.get or
account.list or account.update or account.delete or contact.create or contact.get or
contact.list or contact.update or contact.delete or lead.create or lead.get or lead.list or
lead.update or lead.convert or opportunity.create or opportunity.get or opportunity.list or
opportunity.update or opportunity.delete or incident.create or incident.get or incident.list or
incident.update or activity.create or whoami or fetchXml.query or trigger.listen. trigger.listen
(:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks
(blocks the canvas input port).
Optional. Text. The stored default is account.create.
Allowed values: account.

org_host
Dataverse hostname only (no scheme). Example: contoso.crm.dynamics.com. All HTTP operations;
also a settings default.
Optional. Text.
Allowed values: text, as described above.

id
Entity GUID (braces optional) for get/update/delete/convert. Path accounts({id}) etc. Example:
11bb11bb-cc22-dd33-eefrom 44 to 55ff55ff55ff.
Optional. Text.
Allowed values: text, as described above.

fields
Escape-hatch column map sent as JSON key fields (Dataverse ignores unknown keys, prefer the
purpose fields which are posted at the JSON root). Extra custom columns go here only if you
accept that wrap.
Optional. An object.
Allowed values: an object, as described above.

activity_set
activity.create entity set. Accepted values: tasks or emails or phonecalls or appointments.
Optional. Text.
Allowed values: tasks or emails or phonecalls or appointments.

entity_set
fetchXml.query entity-set name. Example: accounts.
Optional. Text.
Allowed values: text, as described above.

fetch_xml
FetchXML query for fetchXml.query. Wired as query fetchXml. Example: fetch...</fetch>.
Optional. Text.
Allowed values: text, as described above.

CreateAccount
QualifyLead CreateAccount. lead.convert. Official PascalCase body field.
Optional. Yes or no. The stored default is false.
Allowed values: yes or no, as described above.

CreateContact
QualifyLead CreateContact. lead.convert.
Optional. Yes or no. The stored default is false.
Allowed values: yes or no, as described above.

CreateOpportunity
QualifyLead CreateOpportunity. lead.convert.
Optional. Yes or no. The stored default is false.
Allowed values: yes or no, as described above.

Status
QualifyLead Status option-set. lead.convert. Typical 3 = Qualified.
Optional. A number.
Allowed values: a number, as described above.

create_account
Legacy alias for lead.convert (kept). Prefer CreateAccount.
Optional. Text.
Allowed values: text, as described above.

create_contact
Legacy alias for lead.convert (kept). Prefer CreateContact.
Optional. Text.
Allowed values: text, as described above.

create_opportunity
Legacy alias for lead.convert (kept). Prefer CreateOpportunity.
Optional. Text.
Allowed values: text, as described above.

status
Legacy alias for lead.convert Status (kept). Prefer Status.
Optional. Text.
Allowed values: text, as described above.

$select
OData $select for get/list. Comma-separated logical names. Example: name,emailaddress1.
Optional. Text.
Allowed values: text, as described above.

$filter
OData $filter for list. Example: name eq 'Contoso'.
Optional. Text.
Allowed values: text, as described above.

$orderby
OData $orderby for list. Example: createdon desc.
Optional. Text.
Allowed values: text, as described above.

$top
OData $top page size for list. Example: 20.
Optional. Text.
Allowed values: text, as described above.

name
account.name / opportunity.name. Official logical name. Example: Contoso Ltd. Used by
account.create/update, opportunity.create/update.
Optional. Text.
Allowed values: text, as described above.

telephone1
Primary phone. Official telephone1. account/contact/lead create and update. Example: +from 1 to
425-from 555 to 0100.
Optional. Text.
Allowed values: text, as described above.

emailaddress1
Primary email. Official emailaddress1. account/contact/lead create and update. Example:
ada@contoso.com.
Optional. Text.
Allowed values: text, as described above.

websiteurl
Website URL. Official websiteurl. account create/update. Example: https://contoso.com.
Optional. Text.
Allowed values: text, as described above.

address1_line1
Street line 1. Official address1_line1. account/contact/lead create and update.
Optional. Text.
Allowed values: text, as described above.

address1_city
City. Official address1_city.
Optional. Text.
Allowed values: text, as described above.

address1_stateorprovince
State or province. Official address1_stateorprovince. Example: WA.
Optional. Text.
Allowed values: text, as described above.

address1_postalcode
Postal code. Official address1_postalcode.
Optional. Text.
Allowed values: text, as described above.

address1_country
Country. Official address1_country. Example: United States.
Optional. Text.
Allowed values: text, as described above.

description
Description / notes. Official description. account/contact/lead/opportunity/incident/activity.
Optional. Text.
Allowed values: text, as described above.

firstname
Contact/lead first name. Official firstname. Example: Ada.
Optional. Text.
Allowed values: text, as described above.

lastname
Contact/lead last name. Official lastname. Example: Lovelace.
Optional. Text.
Allowed values: text, as described above.

jobtitle
Contact/lead job title. Official jobtitle.
Optional. Text.
Allowed values: text, as described above.

mobilephone
Mobile phone. Official mobilephone. contact/lead.
Optional. Text.
Allowed values: text, as described above.

uma.s@example.org
Contact parent customer lookup. Official @odata.bind URL. Example: /accounts(guid).
contact.create/update.
Optional. Text.
Allowed values: text, as described above.

companyname
Lead company name. Official companyname. lead.create/update.
Optional. Text.
Allowed values: text, as described above.

subject
Lead topic or activity subject. Official subject. lead.
Optional. Text.
Allowed values: text, as described above.

estimatedvalue
Opportunity estimated value. Official estimatedvalue. Example: 25000.
Optional. A number.
Allowed values: a number, as described above.

estimatedclosedate
Opportunity estimated close date YYYY-MM-DD. Official estimatedclosedate.
Optional. Text.
Allowed values: text, as described above.

diana.k@example.org
Opportunity parent account lookup. Official @odata.bind URL. Example: /accounts(guid).
Optional. Text.
Allowed values: text, as described above.

yosef.c@example.com
Opportunity parent contact lookup. Official @odata.bind URL. Example: /contacts(guid).
Optional. Text.
Allowed values: text, as described above.

title
Case title. Official title. incident.create/update. Example: Cannot sign in.
Optional. Text.
Allowed values: text, as described above.

nathan.k@example.net
Case customer lookup. Official @odata.bind URL. Example: /contacts(guid) or /accounts(guid).
Optional. Text.
Allowed values: text, as described above.

prioritycode
Case priority option-set. Official prioritycode. Typical: 1 High, 2 Normal, 3 Low.
Optional. A number.
Allowed values: a number, as described above.

scheduledend
Activity due datetime. Official scheduledend. activity.create. Example: 2026-11-01T17:00:00Z.
Optional. Text.
Allowed values: text, as described above.

carol.w@example.org
Activity regarding lookup. Official @odata.bind URL. Example: /accounts(guid).
Optional. Text.
Allowed values: text, as described above.

Output port: output

You receive one object on this port. Success: status=ok, http_status, data (provider JSON).
Inbound webhook events (:listen) emit normalized event data on output. A failed call raises an
error the workflow can catch on an error boundary.

status
Exact 'ok' on HTTP 2xx.
Optional. Text.
Allowed values: text, as described above.

http_status
Upstream status code.
Optional. A number.
Allowed values: a number, as described above.

data
Provider JSON. Size-capped. Never log secrets or raw PII.
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. Default operation when input.operation is blank. Accepted values:
account.create or account.get or account.list or account.update or account.delete or
contact.create or contact.get or contact.list or contact.update or contact.delete or lead.create
or lead.get or lead.list or lead.update or lead.convert or opportunity.create or opportunity.get
or opportunity.list or opportunity.update or opportunity.delete or incident.create or
incident.get or incident.list or incident.update or activity.create or whoami or fetchXml.query
or trigger.listen. Selecting trigger.listen (:listen role) reveals webhook_key (the webhook key)
and provider verification fields (webhook_secret, webhook_header_name), blocks the canvas input
port, and starts the workflow when a webhook arrives or Activity MESSAGE Boundary Event.
Required. A choice. The stored default is whoami.
Allowed values: account.create (Account Create), account.get (Account Get), account.list
(Account List), account.update (Account Update), account.delete (Account Delete), contact.create
(Contact Create), contact.get (Contact Get), contact.list (Contact List), contact.update
(Contact Update), contact.delete (Contact Delete), lead.create (Lead Create), lead.get (Lead
Get), lead.list (Lead List), lead.update (Lead Update), lead.convert (Lead Convert),
opportunity.create (Opportunity Create), opportunity.get (Opportunity Get), opportunity.list
(Opportunity List), opportunity.update (Opportunity Update), opportunity.delete (Opportunity
Delete), incident.create (Incident Create), incident.get (Incident Get), incident.list (Incident
List), incident.update (Incident Update), activity.create (Activity Create), whoami,
fetchXml.query (FetchXml Query), trigger.listen (Listen (Incoming)).

Access token
The stored name is access_token. Entra Bearer (a secret stored on the node). Scope
{orgUrl}/.default. Never on input. Never log.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Organization host
The stored name is org_host. Dataverse hostname only, no scheme or path. Documented pattern:
{org}.crm.dynamics.com or {org}.api.crm.dynamics.com (plus published sovereign hosts). HTTPS is
applied by the spec (baseUrl https: + //{org_host}/api/data/v9.2). Reject IP literals in the
operator runbook.
Required. Text.
Allowed values: text, as described above.

API version
The stored name is api_version. Dataverse Web API version path segment, e.g. v9.2. Interpolated
into baseUrl /api/data/{api_version}.
Optional. Text. The stored default is v9.2.
Allowed values: text, as described above.

Timeout (seconds)
The stored name is timeout_seconds. Per-request HTTP timeout. Positive number; <=0 becomes 30.
Keep below the daemon invoke budget.
Optional. A number. The stored default is 30.
Allowed values: a number, as described above.

Webhook Key
The stored name is webhook_key. Engine Node-scoped API Key binding (the webhook key) routing
inbound HTTP webhooks to this node via full URL key (.../runtime/message-events/apiKey) or
X-SQ-WEBHOOK-KEY header (verified alongside the provider's secret header).
Optional. A webhook key.
Allowed values: a webhook key, as described above.
The form shows this when the operation is trigger.listen. Use this when the operation is a
listen operation. It routes the inbound call to this node.

Dataverse Webhook Key Header
The stored name is webhook_secret. Provider webhook secret verified in constant time against
inbound header X-Dataverse-Token. Never logged.
Optional. A secret.
Allowed values: a secret, as described above.
The form shows this when the operation is trigger.listen. This is a secret. Keep it in settings.
Do not send it on the input, and do not expect it in the output.

Webhook Auth Header Name
The stored name is webhook_header_name. HTTP header name carrying the provider webhook secret
(default: X-Dataverse-Token).
Optional. Text. The stored default is X-Dataverse-Token.
Allowed values: text, as described above.
The form shows this when the operation is trigger.listen.

When the call fails

On success, status is ok. data is the payload when the operation returns one. http_status is
present when the call used HTTP, and it is absent for work that stays inside the workflow. A
failed call raises an error the workflow can catch on an error boundary. Look for INVALID_INPUT
when a required field is missing or a value is not allowed, AUTH_FAILED when the credential was
rejected, RATE_LIMITED when the service is throttling, HTTP_ followed by the status when the
service returned an error status, REQUEST_FAILED when the call could not be completed. The error
does not include secrets. Check the operation, the required fields for that operation, the
credential, and the identifiers the call needs, such as an id or a host. If the service returns
a message inside data, read that message before you retry. If the status is unauthorized or
forbidden, replace the credential in settings. Do not paste it into the input.
