MICROSOFT DYNAMICS 365

What this node is for

Official Microsoft Dataverse Web API v9.2 (OData 4.0) for Dynamics 365 Sales.
Creates/updates post official logical names (name, emailaddress1, firstname,.) at the
JSON root; lookups use _bind to @odata.bind. Inbound webhooks: selecting the listen
operation (trigger.listen) via webhook_key (the webhook key) + provider
signing/verification config (webhook_secret, webhook_header_name) blocks the input port
and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE
Boundary Event).

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the Access token on the Authorization header, with the prefix Bearer.

The vendor address starts from https://{org_host}/api/data/{api_version}. Fill the
braced name from the matching setting. Use HTTPS.

Every call also sends OData-MaxVersion set to 4.0, OData-Version set to 4.0, Accept set
to application/json, and Prefer set to return=representation.

Timeout (seconds) limits how long the node waits. A blank or non-positive value uses 30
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
the x-dataverse-token header.

Operations

account.create
Create account. The node calls POST https://{org_host}/api/data/{api_version}/accounts.
Text in braces is filled from the setting or the input field with that name. Required:
org_host. The body also includes fields, name, telephone1, emailaddress1, websiteurl,
address1_line1, address1_city, address1_stateorprovince, address1_postalcode,
address1_country, description, firstname, lastname, jobtitle, mobilephone,
uma.s@example.org, companyname, subject, estimatedvalue, estimatedclosedate,
diana.k@example.org, yosef.c@example.com, title, nathan.k@example.net, prioritycode,
scheduledend, and carol.w@example.org when those values are set.

account.get
Retrieve. The node calls GET https://{org_host}/api/data/{api_version}/accounts({id}).
Text in braces is filled from the setting or the input field with that name. Required:
org_host and id. The query string includes $select.

account.list
$select, $filter, $top, paging. The node calls GET
https://{org_host}/api/data/{api_version}/accounts. Text in braces is filled from the
setting or the input field with that name. Required: org_host. The query string includes
$select, $filter, $orderby, and $top.

account.update
Update selected columns. The node calls PATCH
https://{org_host}/api/data/{api_version}/accounts({id}). Text in braces is filled from
the setting or the input field with that name. Required: org_host and id. The body also
includes fields, name, telephone1, emailaddress1, websiteurl, address1_line1,
address1_city, address1_stateorprovince, address1_postalcode, address1_country,
description, firstname, lastname, jobtitle, mobilephone, uma.s@example.org, companyname,
subject, estimatedvalue, estimatedclosedate, diana.k@example.org, yosef.c@example.com,
title, nathan.k@example.net, prioritycode, scheduledend, and carol.w@example.org when
those values are set.

account.delete
Delete. The node calls DELETE https://{org_host}/api/data/{api_version}/accounts({id}).
Text in braces is filled from the setting or the input field with that name. Required:
org_host and id.

contact.create
Create contact. The node calls POST https://{org_host}/api/data/{api_version}/contacts.
Text in braces is filled from the setting or the input field with that name. Required:
org_host. The body also includes fields, name, telephone1, emailaddress1, websiteurl,
address1_line1, address1_city, address1_stateorprovince, address1_postalcode,
address1_country, description, firstname, lastname, jobtitle, mobilephone,
uma.s@example.org, companyname, subject, estimatedvalue, estimatedclosedate,
diana.k@example.org, yosef.c@example.com, title, nathan.k@example.net, prioritycode,
scheduledend, and carol.w@example.org when those values are set.

contact.get
Retrieve. The node calls GET https://{org_host}/api/data/{api_version}/contacts({id}).
Text in braces is filled from the setting or the input field with that name. Required:
org_host and id. The query string includes $select.

contact.list
List/filter. The node calls GET https://{org_host}/api/data/{api_version}/contacts. Text
in braces is filled from the setting or the input field with that name. Required:
org_host. The query string includes $select, $filter, $orderby, and $top.

contact.update
Update. The node calls PATCH https://{org_host}/api/data/{api_version}/contacts({id}).
Text in braces is filled from the setting or the input field with that name. Required:
org_host and id. The body also includes fields, name, telephone1, emailaddress1,
websiteurl, address1_line1, address1_city, address1_stateorprovince,
address1_postalcode, address1_country, description, firstname, lastname, jobtitle,
mobilephone, uma.s@example.org, companyname, subject, estimatedvalue,
estimatedclosedate, diana.k@example.org, yosef.c@example.com, title,
nathan.k@example.net, prioritycode, scheduledend, and carol.w@example.org when those
values are set.

contact.delete
Delete. The node calls DELETE https://{org_host}/api/data/{api_version}/contacts({id}).
Text in braces is filled from the setting or the input field with that name. Required:
org_host and id.

lead.create
Create lead. The node calls POST https://{org_host}/api/data/{api_version}/leads. Text
in braces is filled from the setting or the input field with that name. Required:
org_host. The body also includes fields, name, telephone1, emailaddress1, websiteurl,
address1_line1, address1_city, address1_stateorprovince, address1_postalcode,
address1_country, description, firstname, lastname, jobtitle, mobilephone,
uma.s@example.org, companyname, subject, estimatedvalue, estimatedclosedate,
diana.k@example.org, yosef.c@example.com, title, nathan.k@example.net, prioritycode,
scheduledend, and carol.w@example.org when those values are set.

lead.get
Retrieve. The node calls GET https://{org_host}/api/data/{api_version}/leads({id}). Text
in braces is filled from the setting or the input field with that name. Required:
org_host and id. The query string includes $select.

lead.list
List/filter. The node calls GET https://{org_host}/api/data/{api_version}/leads. Text in
braces is filled from the setting or the input field with that name. Required: org_host.
The query string includes $select, $filter, $orderby, and $top.

lead.update
Update. The node calls PATCH https://{org_host}/api/data/{api_version}/leads({id}). Text
in braces is filled from the setting or the input field with that name. Required:
org_host and id. The body also includes fields, name, telephone1, emailaddress1,
websiteurl, address1_line1, address1_city, address1_stateorprovince,
address1_postalcode, address1_country, description, firstname, lastname, jobtitle,
mobilephone, uma.s@example.org, companyname, subject, estimatedvalue,
estimatedclosedate, diana.k@example.org, yosef.c@example.com, title,
nathan.k@example.net, prioritycode, scheduledend, and carol.w@example.org when those
values are set.

lead.convert
Qualify lead (account/contact/opportunity). Action listed on lead entity; Web API name
QualifyLead per QualifyLeadRequest. Dedicated qualifylead HTML 404'd 2026-08-20. The
node calls POST
https://{org_host}/api/data/{api_version}/leads({id})/Microsoft.Dynamics.CRM.QualifyLead.
Text in braces is filled from the setting or the input field with that name. Required:
org_host and id. The body also includes CreateAccount, CreateContact, CreateOpportunity,
Status, create_account, create_contact, create_opportunity, and status when those values
are set.

opportunity.create
Create. The node calls POST https://{org_host}/api/data/{api_version}/opportunities.
Text in braces is filled from the setting or the input field with that name. Required:
org_host. The body also includes fields, name, telephone1, emailaddress1, websiteurl,
address1_line1, address1_city, address1_stateorprovince, address1_postalcode,
address1_country, description, firstname, lastname, jobtitle, mobilephone,
uma.s@example.org, companyname, subject, estimatedvalue, estimatedclosedate,
diana.k@example.org, yosef.c@example.com, title, nathan.k@example.net, prioritycode,
scheduledend, and carol.w@example.org when those values are set.

opportunity.get
Retrieve. The node calls GET
https://{org_host}/api/data/{api_version}/opportunities({id}). Text in braces is filled
from the setting or the input field with that name. Required: org_host and id. The query
string includes $select.

opportunity.list
List. The node calls GET https://{org_host}/api/data/{api_version}/opportunities. Text
in braces is filled from the setting or the input field with that name. Required:
org_host. The query string includes $select, $filter, $orderby, and $top.

opportunity.update
Update. The node calls PATCH
https://{org_host}/api/data/{api_version}/opportunities({id}). Text in braces is filled
from the setting or the input field with that name. Required: org_host and id. The body
also includes fields, name, telephone1, emailaddress1, websiteurl, address1_line1,
address1_city, address1_stateorprovince, address1_postalcode, address1_country,
description, firstname, lastname, jobtitle, mobilephone, uma.s@example.org, companyname,
subject, estimatedvalue, estimatedclosedate, diana.k@example.org, yosef.c@example.com,
title, nathan.k@example.net, prioritycode, scheduledend, and carol.w@example.org when
those values are set.

opportunity.delete
Delete. The node calls DELETE
https://{org_host}/api/data/{api_version}/opportunities({id}). Text in braces is filled
from the setting or the input field with that name. Required: org_host and id.

incident.create
Case. The node calls POST https://{org_host}/api/data/{api_version}/incidents. Text in
braces is filled from the setting or the input field with that name. Required: org_host.
The body also includes fields, name, telephone1, emailaddress1, websiteurl,
address1_line1, address1_city, address1_stateorprovince, address1_postalcode,
address1_country, description, firstname, lastname, jobtitle, mobilephone,
uma.s@example.org, companyname, subject, estimatedvalue, estimatedclosedate,
diana.k@example.org, yosef.c@example.com, title, nathan.k@example.net, prioritycode,
scheduledend, and carol.w@example.org when those values are set.

incident.get
Retrieve. The node calls GET https://{org_host}/api/data/{api_version}/incidents({id}).
Text in braces is filled from the setting or the input field with that name. Required:
org_host and id. The query string includes $select.

incident.list
List. The node calls GET https://{org_host}/api/data/{api_version}/incidents. Text in
braces is filled from the setting or the input field with that name. Required: org_host.
The query string includes $select, $filter, $orderby, and $top.

incident.update
Update. The node calls PATCH https://{org_host}/api/data/{api_version}/incidents({id}).
Text in braces is filled from the setting or the input field with that name. Required:
org_host and id. The body also includes fields, name, telephone1, emailaddress1,
websiteurl, address1_line1, address1_city, address1_stateorprovince,
address1_postalcode, address1_country, description, firstname, lastname, jobtitle,
mobilephone, uma.s@example.org, companyname, subject, estimatedvalue,
estimatedclosedate, diana.k@example.org, yosef.c@example.com, title,
nathan.k@example.net, prioritycode, scheduledend, and carol.w@example.org when those
values are set.

activity.create
task and email and phonecall and appointment via activity_set. The node calls POST
https://{org_host}/api/data/{api_version}/{activity_set}. Text in braces is filled from
the setting or the input field with that name. Required: org_host and activity_set. The
body also includes fields, name, telephone1, emailaddress1, websiteurl, address1_line1,
address1_city, address1_stateorprovince, address1_postalcode, address1_country,
description, firstname, lastname, jobtitle, mobilephone, uma.s@example.org, companyname,
subject, estimatedvalue, estimatedclosedate, diana.k@example.org, yosef.c@example.com,
title, nathan.k@example.net, prioritycode, scheduledend, and carol.w@example.org when
those values are set.

whoami
Calling user and org ids. The node calls GET
https://{org_host}/api/data/{api_version}/WhoAmI. Text in braces is filled from the
setting or the input field with that name. Required: org_host.

fetchXml.query
Complex query (URL-encoded FetchXML). The node calls GET
https://{org_host}/api/data/{api_version}/{entity_set}. Text in braces is filled from
the setting or the input field with that name. Required: org_host, entity_set, and
fetch_xml. The query string includes fetch_xml.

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
Allowed values: account.create (Account Create), account.get (Account Get), account.list
(Account List), account.update (Account Update), account.delete (Account Delete),
contact.create (Contact Create), contact.get (Contact Get), contact.list (Contact List),
contact.update (Contact Update), contact.delete (Contact Delete), lead.create (Lead
Create), lead.get (Lead Get), lead.list (Lead List), lead.update (Lead Update),
lead.convert (Lead Convert), opportunity.create (Opportunity Create), opportunity.get
(Opportunity Get), opportunity.list (Opportunity List), opportunity.update (Opportunity
Update), opportunity.delete (Opportunity Delete), incident.create (Incident Create),
incident.get (Incident Get), incident.list (Incident List), incident.update (Incident
Update), activity.create (Activity Create), whoami, fetchXml.query (FetchXml Query),
trigger.listen (Listen (Incoming)). Default is account.create.

org_host
Dataverse hostname only (no scheme). Example: contoso.crm.dynamics.com. All HTTP
operations; also a config default. Required for account.create, account.get,
account.list, account.update, account.delete, contact.create, contact.get, contact.list,
contact.update, contact.delete, lead.create, lead.get, lead.list, lead.update,
lead.convert, opportunity.create, opportunity.get, opportunity.list, opportunity.update,
opportunity.delete, incident.create, incident.get, incident.list, incident.update,
activity.create, whoami, and fetchXml.query.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

id
Entity GUID (braces optional) for get/update/delete/convert. Path accounts({id}) etc.
Example: 11bb11bb-cc22-dd33-ee44-55ff55ff55ff. Required for account.get, account.update,
account.delete, contact.get, contact.update, contact.delete, lead.get, lead.update,
lead.convert, opportunity.get, opportunity.update, opportunity.delete, incident.get, and
incident.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

fields
Escape-hatch column map sent as JSON key fields (Dataverse ignores unknown keys, prefer
the purpose fields which are posted at the JSON root). Extra custom columns go here only
if you accept that wrap. Used by 11 operations, including account.create,
account.update, contact.create, and contact.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

activity_set
activity.create entity set. appointments. Required for activity.create.
Optional. The value is text.
Allowed values: tasks, emails, phonecalls, appointments. Leave it empty to omit it.

entity_set
fetchXml.query entity-set name. Example: accounts. Required for fetchXml.query.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

fetch_xml
FetchXML query for fetchXml.query. Wired as query fetchXml. Example:. Required for
fetchXml.query. On fetchXml.query the node places it on the query fetchXml.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

CreateAccount
QualifyLead CreateAccount. lead.convert. Official PascalCase body field. Used when the
operation is lead.convert.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

CreateContact
QualifyLead CreateContact. lead.convert. Used when the operation is lead.convert.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

CreateOpportunity
QualifyLead CreateOpportunity. lead.convert. Used when the operation is lead.convert.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

Status
QualifyLead Status option-set. lead.convert. Typical 3 = Qualified. Used when the
operation is lead.convert.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

create_account
Legacy alias for lead.convert (kept). Prefer CreateAccount. Used when the operation is
lead.convert.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

create_contact
Legacy alias for lead.convert (kept). Prefer CreateContact. Used when the operation is
lead.convert.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

create_opportunity
Legacy alias for lead.convert (kept). Prefer CreateOpportunity. Used when the operation
is lead.convert.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

status
Legacy alias for lead.convert Status (kept). Prefer Status. Used when the operation is
lead.convert.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

$select
OData $select for get/list. Comma-separated logical names. Example: name, emailaddress1.
Used by 10 operations, including account.get, account.list, contact.get, and
contact.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

$filter
OData $filter for list. Example: name eq 'Contoso'. Used when the operation is
account.list, contact.list, lead.list, opportunity.list, and incident.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

$orderby
OData $orderby for list. Example: createdon desc. Used when the operation is
account.list, contact.list, lead.list, opportunity.list, and incident.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

$top
OData $top page size for list. Example: 20. Used when the operation is account.list,
contact.list, lead.list, opportunity.list, and incident.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

name
account.name and opportunity.name. Official logical name. Example: Contoso Ltd. Used by
account.create/update, opportunity.create/update. Used by 11 operations, including
account.create, account.update, contact.create, and contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

telephone1
Primary phone. Official telephone1. account/contact/lead create and update. Example:
+1-425-555-0100. Used by 11 operations, including account.create, account.update,
contact.create, and contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

emailaddress1
Primary email. Official emailaddress1. account/contact/lead create and update. Example:
ada@contoso.com. Used by 11 operations, including account.create, account.update,
contact.create, and contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

websiteurl
Website URL. Official websiteurl. account create/update. Example: https://contoso.com.
Used by 11 operations, including account.create, account.update, contact.create, and
contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

address1_line1
Street line 1. Official address1_line1. account/contact/lead create and update. Used by
11 operations, including account.create, account.update, contact.create, and
contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

address1_city
City. Official address1_city. Used by 11 operations, including account.create,
account.update, contact.create, and contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

address1_stateorprovince
State or province. Official address1_stateorprovince. Example: WA. Used by 11
operations, including account.create, account.update, contact.create, and
contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

address1_postalcode
Postal code. Official address1_postalcode. Used by 11 operations, including
account.create, account.update, contact.create, and contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

address1_country
Country. Official address1_country. Example: United States. Used by 11 operations,
including account.create, account.update, contact.create, and contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

description
Description and notes. Official description.
account/contact/lead/opportunity/incident/activity. Used by 11 operations, including
account.create, account.update, contact.create, and contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

firstname
Contact/lead first name. Official firstname. Example: Ada. Used by 11 operations,
including account.create, account.update, contact.create, and contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

lastname
Contact/lead last name. Official lastname. Example: Lovelace. Used by 11 operations,
including account.create, account.update, contact.create, and contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

jobtitle
Contact/lead job title. Official jobtitle. Used by 11 operations, including
account.create, account.update, contact.create, and contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

mobilephone
Mobile phone. Official mobilephone. contact/lead. Used by 11 operations, including
account.create, account.update, contact.create, and contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

uma.s@example.org
Contact parent customer lookup. Official @odata.bind URL. Example: /accounts(guid).
contact.create/update. Used by 11 operations, including account.create, account.update,
contact.create, and contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

companyname
Lead company name. Official companyname. lead.create/update. Used by 11 operations,
including account.create, account.update, contact.create, and contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

subject
Lead topic or activity subject. Official subject. lead operations and activity.create.
Used by 11 operations, including account.create, account.update, contact.create, and
contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

estimatedvalue
Opportunity estimated value. Official estimatedvalue. Example: 25000. Used by 11
operations, including account.create, account.update, contact.create, and
contact.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

estimatedclosedate
Opportunity estimated close date YYYY-MM-DD. Official estimatedclosedate. Used by 11
operations, including account.create, account.update, contact.create, and
contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

diana.k@example.org
Opportunity parent account lookup. Official @odata.bind URL. Example: /accounts(guid).
Used by 11 operations, including account.create, account.update, contact.create, and
contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

yosef.c@example.com
Opportunity parent contact lookup. Official @odata.bind URL. Example: /contacts(guid).
Used by 11 operations, including account.create, account.update, contact.create, and
contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

title
Case title. Official title. incident.create/update. Example: Cannot sign in. Used by 11
operations, including account.create, account.update, contact.create, and
contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

nathan.k@example.net
Case customer lookup. Official @odata.bind URL. Example: /contacts(guid) or
/accounts(guid). Used by 11 operations, including account.create, account.update,
contact.create, and contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

prioritycode
Case priority option-set. Official prioritycode. Typical: 1 High, 2 Normal, 3 Low. Used
by 11 operations, including account.create, account.update, contact.create, and
contact.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

scheduledend
Activity due datetime. Official scheduledend. activity.create. Example:
2026-11-01T17:00:00Z. Used by 11 operations, including account.create, account.update,
contact.create, and contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

carol.w@example.org
Activity regarding lookup. Official @odata.bind URL. Example: /accounts(guid). Used by
11 operations, including account.create, account.update, contact.create, and
contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (provider JSON). Inbound
webhook events ( listen) emit normalized event data on output.

status
Qualify statuscode; default 3. ok.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON. Size-capped. Never log secrets or raw PII.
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
Allowed values: account.create (Account Create), account.get (Account Get), account.list
(Account List), account.update (Account Update), account.delete (Account Delete),
contact.create (Contact Create), contact.get (Contact Get), contact.list (Contact List),
contact.update (Contact Update), contact.delete (Contact Delete), lead.create (Lead
Create), lead.get (Lead Get), lead.list (Lead List), lead.update (Lead Update),
lead.convert (Lead Convert), opportunity.create (Opportunity Create), opportunity.get
(Opportunity Get), opportunity.list (Opportunity List), opportunity.update (Opportunity
Update), opportunity.delete (Opportunity Delete), incident.create (Incident Create),
incident.get (Incident Get), incident.list (Incident List), incident.update (Incident
Update), activity.create (Activity Create), whoami, fetchXml.query (FetchXml Query),
trigger.listen (Listen (Incoming)). Default is whoami.

Access token
Stored as access_token. Entra Bearer. OAuth access token minted outside this node. Scope
{orgUrl}/.default. Never on INPUT. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Organization host
Stored as org_host. Dataverse hostname only, no scheme or path. Documented pattern:
{org}.crm.dynamics.com or {org}.api.crm.dynamics.com (plus published sovereign hosts).
HTTPS is applied by the spec (baseUrl https: + //{org_host}/api/data/v9.2). Reject IP
literals in the operator runbook.
Required. The value is text.
Allowed values: text. There is no default.

API version
Stored as api_version. Dataverse Web API version path segment, e.g. v9.2. Interpolated
into baseUrl /api/data/{api_version}.
Optional. The value is text.
Allowed values: text. Default is v9.2.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 30.
Optional. The value is a number.
Allowed values: a number. Default is 30.

Webhook Key
Stored as webhook_key. The webhook key that routes an inbound call to this node.
Optional. The value is a webhook key.
Allowed values: a webhook key. Leave it empty to omit it.

Dataverse Webhook Key Header
Stored as webhook_secret. Provider webhook secret verified in constant time against
inbound header X-Dataverse-Token. Never logged.
Optional. The value is a secret.
Allowed values: a secret. Leave it empty to omit it.

Webhook Auth Header Name
Stored as webhook_header_name. HTTP header name carrying the provider webhook secret
(default: X-Dataverse-Token).
Optional. The value is text.
Allowed values: text. Default is X-Dataverse-Token.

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
