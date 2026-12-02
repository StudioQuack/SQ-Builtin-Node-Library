HUBSPOT

What this node is for

Official HubSpot REST at https://api.hubapi.com. Auth: Service Key or private-app and
static token as Authorization: Bearer. Legacy hapikey query auth is dead, never send
hapikey.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the Access token on the Authorization header, with the prefix Bearer.

Calls go to https://api.hubapi.com.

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
idProperty typically email. The node calls POST
https://api.hubapi.com/crm/objects/2026-03/contacts/batch/upsert. The body also includes
inputs, idProperty, email, firstname, lastname, phone, company, website, and
lifecyclestage when those values are set. The query string includes idProperty. The node
nests 9 named fields into the vendor body shape.

contact.get
Query properties. The node calls GET
https://api.hubapi.com/crm/objects/2026-03/contacts/{contactId}. Text in braces is
filled from the setting or the input field with that name. Required: contactId. The
query string includes properties and idProperty.

contact.list
limit, after. The node calls GET https://api.hubapi.com/crm/objects/2026-03/contacts.
The query string includes limit, after, and properties.

contact.search
Filter groups. The node calls POST
https://api.hubapi.com/crm/objects/2026-03/contacts/search. The body also includes
filterGroups, sorts, query, properties, limit, and after when those values are set.

contact.delete
Contact Delete. The node calls DELETE
https://api.hubapi.com/crm/objects/2026-03/contacts/{contactId}. Text in braces is
filled from the setting or the input field with that name. Required: contactId.

contact.recent
Sort lastmodifieddate DESC (replaces dead v1 recent). The node calls GET
https://api.hubapi.com/crm/objects/2026-03/contacts. The query string includes limit,
after, properties, and sorts.

list.add
Body: JSON array of record id strings. MANUAL/SNAPSHOT only. The node calls PUT
https://api.hubapi.com/crm/lists/2026-03/{listId}/memberships/add-and-remove. Text in
braces is filled from the setting or the input field with that name. Required: listId.
The body also includes recordIdsToAdd when those values are set.

list.remove
Body: JSON array of record ids. The node calls PUT
https://api.hubapi.com/crm/lists/2026-03/{listId}/memberships/add-and-remove. Text in
braces is filled from the setting or the input field with that name. Required: listId.
The body also includes recordIdsToRemove when those values are set.

company.create
Company Create. The node calls POST
https://api.hubapi.com/crm/objects/2026-03/companies. The body also includes properties,
associations, name, domain, city, industry, phone, state, website, and lifecyclestage
when those values are set. The node nests 8 named fields into the vendor body shape.

company.get
Company Get. The node calls GET
https://api.hubapi.com/crm/objects/2026-03/companies/{companyId}. Text in braces is
filled from the setting or the input field with that name. Required: companyId. The
query string includes properties.

company.list
Company List. The node calls GET https://api.hubapi.com/crm/objects/2026-03/companies.
The query string includes limit, after, and properties.

company.search
Company Search. The node calls POST
https://api.hubapi.com/crm/objects/2026-03/companies/search. The body also includes
filterGroups, sorts, query, properties, limit, and after when those values are set.

company.update
Company Update. The node calls PATCH
https://api.hubapi.com/crm/objects/2026-03/companies/{companyId}. Text in braces is
filled from the setting or the input field with that name. Required: companyId. The body
also includes properties, name, domain, city, industry, phone, state, website, and
lifecyclestage when those values are set. The query string includes idProperty. The node
nests 8 named fields into the vendor body shape.

company.delete
Company Delete. The node calls DELETE
https://api.hubapi.com/crm/objects/2026-03/companies/{companyId}. Text in braces is
filled from the setting or the input field with that name. Required: companyId.

company.recent
Company Recent. The node calls GET https://api.hubapi.com/crm/objects/2026-03/companies.
The query string includes limit, after, properties, and sorts.

deal.create
Deal Create. The node calls POST https://api.hubapi.com/crm/objects/2026-03/deals. The
body also includes properties, associations, dealname, amount, dealstage, pipeline, and
closedate when those values are set. Placement: dealname is placed at
properties.dealname, amount is placed at properties.amount, dealstage is placed at
properties.dealstage, pipeline is placed at properties.pipeline, and closedate is placed
at properties.closedate.

deal.get
Deal Get. The node calls GET https://api.hubapi.com/crm/objects/2026-03/deals/{dealId}.
Text in braces is filled from the setting or the input field with that name. Required:
dealId. The query string includes properties.

deal.list
Deal List. The node calls GET https://api.hubapi.com/crm/objects/2026-03/deals. The
query string includes limit, after, and properties.

deal.search
Deal Search. The node calls POST
https://api.hubapi.com/crm/objects/2026-03/deals/search. The body also includes
filterGroups, sorts, query, properties, limit, and after when those values are set.

deal.update
Deal Update. The node calls PATCH
https://api.hubapi.com/crm/objects/2026-03/deals/{dealId}. Text in braces is filled from
the setting or the input field with that name. Required: dealId. The body also includes
properties, dealname, amount, dealstage, pipeline, and closedate when those values are
set. The query string includes idProperty. Placement: dealname is placed at
properties.dealname, amount is placed at properties.amount, dealstage is placed at
properties.dealstage, pipeline is placed at properties.pipeline, and closedate is placed
at properties.closedate.

deal.delete
Deal Delete. The node calls DELETE
https://api.hubapi.com/crm/objects/2026-03/deals/{dealId}. Text in braces is filled from
the setting or the input field with that name. Required: dealId.

deal.recent
Deal Recent. The node calls GET https://api.hubapi.com/crm/objects/2026-03/deals. The
query string includes limit, after, properties, and sorts.

engagement.create
Legacy Engagements v1 retired, use CRM objects. The node calls POST
https://api.hubapi.com/crm/objects/2026-03/notes. The body also includes properties,
associations, hs_note_body, and hs_timestamp when those values are set. Placement:
hs_note_body is placed at properties.hs_note_body and hs_timestamp is placed at
properties.hs_timestamp.

engagement.get
Engagement Get. The node calls GET
https://api.hubapi.com/crm/objects/2026-03/notes/{engagementId}. Text in braces is
filled from the setting or the input field with that name. Required: engagementId. The
query string includes properties.

engagement.list
Engagement List. The node calls GET https://api.hubapi.com/crm/objects/2026-03/notes.
The query string includes limit, after, and properties.

engagement.delete
Engagement Delete. The node calls DELETE
https://api.hubapi.com/crm/objects/2026-03/notes/{engagementId}. Text in braces is
filled from the setting or the input field with that name. Required: engagementId.

ticket.create
Ticket Create. The node calls POST https://api.hubapi.com/crm/objects/2026-03/tickets.
The body also includes properties, associations, subject, content, hs_pipeline,
hs_pipeline_stage, and hs_ticket_priority when those values are set. Placement: subject
is placed at properties.subject, content is placed at properties.content, hs_pipeline is
placed at properties.hs_pipeline, hs_pipeline_stage is placed at
properties.hs_pipeline_stage, and hs_ticket_priority is placed at
properties.hs_ticket_priority.

ticket.get
Ticket Get. The node calls GET
https://api.hubapi.com/crm/objects/2026-03/tickets/{ticketId}. Text in braces is filled
from the setting or the input field with that name. Required: ticketId. The query string
includes properties.

ticket.list
Ticket List. The node calls GET https://api.hubapi.com/crm/objects/2026-03/tickets. The
query string includes limit, after, and properties.

ticket.update
Ticket Update. The node calls PATCH
https://api.hubapi.com/crm/objects/2026-03/tickets/{ticketId}. Text in braces is filled
from the setting or the input field with that name. Required: ticketId. The body also
includes properties, subject, content, hs_pipeline, hs_pipeline_stage, and
hs_ticket_priority when those values are set. The query string includes idProperty.
Placement: subject is placed at properties.subject, content is placed at
properties.content, hs_pipeline is placed at properties.hs_pipeline, hs_pipeline_stage
is placed at properties.hs_pipeline_stage, and hs_ticket_priority is placed at
properties.hs_ticket_priority.

ticket.delete
Ticket Delete. The node calls DELETE
https://api.hubapi.com/crm/objects/2026-03/tickets/{ticketId}. Text in braces is filled
from the setting or the input field with that name. Required: ticketId.

form.getFields
Field definitions (legacy forms v2 still listed). The node calls GET
https://api.hubapi.com/marketing/v3/forms/{formId}. Text in braces is filled from the
setting or the input field with that name. Required: formId.

form.submit
Authenticated submit (higher limits than public CORS URL). The node calls POST
https://api.hsforms.com/submissions/v3/integration/secure/submit/{portalId}/{formId}.
Text in braces is filled from the setting or the input field with that name. Required:
portalId and formId. The body also includes fields, context, and legalConsentOptions
when those values are set. This operation uses its own base address, shown above.

email.send
Transactional add-on + transactional-email scope. The node calls POST
https://api.hubapi.com/marketing/v3/transactional/single-email/send. Required: emailId
and message. The body also includes contactProperties and customProperties when those
values are set.

email.get
Marketing Emails v3. Single-send poll uses transactional status API with statusId from
email.send. The node calls GET https://api.hubapi.com/marketing/v3/emails/{emailId}.
Text in braces is filled from the setting or the input field with that name. Required:
emailId.

workflow.enroll
Contact workflows; scope automation. The node calls POST
https://api.hubapi.com/automation/v2/workflows/{workflowId}/enrollments/contacts/{email}.
Text in braces is filled from the setting or the input field with that name. Required:
workflowId and email.

workflow.unenroll
Workflow Unenroll. The node calls DELETE
https://api.hubapi.com/automation/v2/workflows/{workflowId}/enrollments/contacts/{email}.
Text in braces is filled from the setting or the input field with that name. Required:
workflowId and email.

trigger.listen
Listen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
Per-operation CRM/Marketing fields. Object ids, purpose-oriented company/deal/ticket
properties, or a properties map escape hatch. trigger.listen does not call HTTP.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: contact.upsert (Contact Upsert), contact.get (Contact Get), contact.list
(Contact List), contact.search (Contact Search), contact.delete (Contact Delete),
contact.recent (Contact Recent), list.add (List Add), list.remove (List Remove),
company.create (Company Create), company.get (Company Get), company.list (Company List),
company.search (Company Search), company.update (Company Update), company.delete
(Company Delete), company.recent (Company Recent), deal.create (Deal Create), deal.get
(Deal Get), deal.list (Deal List), deal.search (Deal Search), deal.update (Deal Update),
deal.delete (Deal Delete), deal.recent (Deal Recent), engagement.create (Engagement
Create), engagement.get (Engagement Get), engagement.list (Engagement List),
engagement.delete (Engagement Delete), ticket.create (Ticket Create), ticket.get (Ticket
Get), ticket.list (Ticket List), ticket.update (Ticket Update), ticket.delete (Ticket
Delete), form.getFields (Form GetFields), form.submit (Form Submit), email.send (Email
Send), email.get (Email Get), workflow.enroll (Workflow Enroll), workflow.unenroll
(Workflow Unenroll), trigger.listen (Listen (Incoming)). Default is contact.upsert.

contactId
CRM contact record id (or email when idProperty=email). Required for contact.get and
contact.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

companyId
Company record id. Required for company.get, company.update, and company.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

dealId
Deal record id. Required for deal.get, deal.update, and deal.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

ticketId
Ticket record id. Required for ticket.get, ticket.update, and ticket.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

engagementId
Note/engagement record id (engagements map to CRM notes). Required for engagement.get
and engagement.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

listId
ILS list id for list.add and list.remove (MANUAL or SNAPSHOT lists). Required for
list.add and list.remove.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

formId
Marketing form id (form GUID) for getFields and submit. Example:
0f1e2d3c-4b5a-6978-8a9b-0c1d2e3f4a5b. Required for form.getFields and form.submit.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

portalId
HubSpot account (portal and Hub) id; required by form.submit (path {portalId} of the
authenticated submissions endpoint). Shown in the account menu. Example: 12345678.
Required for form.submit.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

emailId
Marketing/transactional email content id. Required for email.send and email.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

workflowId
Workflow id for enroll/unenroll. Required for workflow.enroll and workflow.unenroll.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

email
Contact email. contact.upsert to inputs[0].id (set idProperty=email); workflow enroll
path. PII. Required for workflow.enroll and workflow.unenroll. On contact.upsert the
node places it at inputs[0].id.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

idProperty
Unique property name. contact.upsert to inputs[0].idProperty (send email when using the
email field as id). Also a GET query. Used when the operation is contact.upsert,
contact.get, company.update, deal.update, and ticket.update. On contact.upsert the node
places it at inputs[0].idProperty.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

properties
CRM properties map escape hatch. company/deal/ticket/engagement create/update merge
purpose fields into properties operations; contact.upsert merges into
inputs[0].properties. Custom properties stay here. On GET/search this is the
comma-separated property-name list. Used by 23 operations, including contact.get,
contact.list, contact.search, and contact.recent.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

associations
Create associations array as documented. { to: { id }, types: [.] } as CRM v3. Usually
contact/deal ids. Used when the operation is company.create, deal.create,
engagement.create, and ticket.create.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

inputs
contact.upsert one batch input object escape hatch merged into inputs[0]. Named
email/firstname/lastname/properties win. Example: {"idProperty":"email",
"id":"ada@example.com", "properties":{"firstname":"Ada"}}. Used when the operation is
contact.upsert. On contact.upsert the node places it at inputs[0].
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

filterGroups
CRM search filterGroups. Used when the operation is contact.search, company.search, and
deal.search.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

sorts
Search sorts or GET sorts (recent). recent: [{ "propertyName": "lastmodifieddate",
"direction": "DESCENDING" }]. Used when the operation is contact.search, contact.recent,
company.search, company.recent, deal.search, and deal.recent.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

query
CRM search query string. Used when the operation is contact.search, company.search, and
deal.search.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

limit
Page size. Used by 11 operations, including contact.list, contact.search,
contact.recent, and company.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

after
Paging cursor. Used by 11 operations, including contact.list, contact.search,
contact.recent, and company.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

recordIdsToAdd
list.add: string ids for memberships/add-and-remove (object body; raw JSON arrays are
not sent by ). Used when the operation is list.add.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

recordIdsToRemove
list.remove: string ids. Used when the operation is list.remove.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

fields
form.submit field values. Authenticated api.hubapi.com Forms API, public hsforms.com
posts are a different host. Used when the operation is form.submit.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

context
Optional form submit context. hutk, ipAddress, pageUri as documented. Used when the
operation is form.submit.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

legalConsentOptions
Form consent payload. Caller owns lawful basis. Used when the operation is form.submit.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

message
email.send envelope { to, from?, cc?, bcc?, replyTo?, sendId? }. Required for
email.send.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

contactProperties
Transactional email contact property overrides. Used when the operation is email.send.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

customProperties
Transactional email custom properties. Used when the operation is email.send.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

name
HubSpot company property name. company.create and company.update. Example: Acme Inc.
Also sendable inside properties. Used when the operation is company.create and
company.update. On company.create the node places it at properties.name. On
company.update the node places it at properties.name.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

domain
HubSpot company property domain, primary unique key. company.create and company.update.
Example: acme.com. Used when the operation is company.create and company.update. On
company.create the node places it at properties.domain. On company.update the node
places it at properties.domain.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

city
HubSpot company property city. company.create and company.update. Example: Cambridge.
Used when the operation is company.create and company.update. On company.create the node
places it at properties.city. On company.update the node places it at properties.city.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

industry
HubSpot company property industry. company.create and company.update. Example: Computer
Software. Used when the operation is company.create and company.update. On
company.create the node places it at properties.industry. On company.update the node
places it at properties.industry.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

phone
Phone. company create/update to properties.phone; contact.upsert to
inputs[0].properties.phone. Used when the operation is contact.upsert, company.create,
and company.update. On contact.upsert the node places it at inputs[0].properties.phone.
On company.create the node places it at properties.phone. On company.update the node
places it at properties.phone.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

state
HubSpot company property state. company.create and company.update. Example:
Massachusetts. Used when the operation is company.create and company.update. On
company.create the node places it at properties.state. On company.update the node places
it at properties.state.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

website
Website. company create/update to properties.website; contact.upsert to
inputs[0].properties.website. Used when the operation is contact.upsert, company.create,
and company.update. On contact.upsert the node places it at
inputs[0].properties.website. On company.create the node places it at
properties.website. On company.update the node places it at properties.website.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

lifecyclestage
Lifecycle stage. company create/update to properties.lifecyclestage; contact.upsert to
inputs[0].properties.lifecyclestage. Used when the operation is contact.upsert,
company.create, and company.update. On contact.upsert the node places it at
inputs[0].properties.lifecyclestage. On company.create the node places it at
properties.lifecyclestage. On company.update the node places it at
properties.lifecyclestage.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

dealname
HubSpot deal property dealname. deal.create and deal.update. Example: Q4 renewal. Used
when the operation is deal.create and deal.update. On deal.create the node places it at
properties.dealname. On deal.update the node places it at properties.dealname.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

amount
HubSpot deal property amount (string number). deal.create and deal.update. Example:
15000. Used when the operation is deal.create and deal.update. On deal.create the node
places it at properties.amount. On deal.update the node places it at properties.amount.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

dealstage
HubSpot deal property dealstage, stage id. deal.create and deal.update. Example:
appointmentscheduled. Used when the operation is deal.create and deal.update. On
deal.create the node places it at properties.dealstage. On deal.update the node places
it at properties.dealstage.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

pipeline
HubSpot deal property pipeline, pipeline id. deal.create and deal.update. Example:
default. Used when the operation is deal.create and deal.update. On deal.create the node
places it at properties.pipeline. On deal.update the node places it at
properties.pipeline.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

closedate
HubSpot deal property closedate as midnight UTC ms or YYYY-MM-DD. deal.create and
deal.update. Example: 2026-12-01. Used when the operation is deal.create and
deal.update. On deal.create the node places it at properties.closedate. On deal.update
the node places it at properties.closedate.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

subject
HubSpot ticket property subject. ticket.create and ticket.update. Example: Cannot log
in. Used when the operation is ticket.create and ticket.update. On ticket.create the
node places it at properties.subject. On ticket.update the node places it at
properties.subject.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

content
HubSpot ticket property content (HTML/text). ticket.create and ticket.update. Used when
the operation is ticket.create and ticket.update. On ticket.create the node places it at
properties.content. On ticket.update the node places it at properties.content.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

hs_pipeline
HubSpot ticket property hs_pipeline, pipeline id. ticket.create and ticket.update. Used
when the operation is ticket.create and ticket.update. On ticket.create the node places
it at properties.hs_pipeline. On ticket.update the node places it at
properties.hs_pipeline.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

hs_pipeline_stage
HubSpot ticket property hs_pipeline_stage, stage id. ticket.create and ticket.update.
Used when the operation is ticket.create and ticket.update. On ticket.create the node
places it at properties.hs_pipeline_stage. On ticket.update the node places it at
properties.hs_pipeline_stage.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

hs_ticket_priority
HubSpot ticket property hs_ticket_priority. ticket.create and ticket.update. Used when
the operation is ticket.create and ticket.update. On ticket.create the node places it at
properties.hs_ticket_priority. On ticket.update the node places it at
properties.hs_ticket_priority.
Optional. The value is text.
Allowed values: LOW, MEDIUM, HIGH. Leave it empty to omit it.

hs_note_body
HubSpot note property hs_note_body. engagement.create. Example: Called the buyer. Used
when the operation is engagement.create. On engagement.create the node places it at
properties.hs_note_body.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

hs_timestamp
HubSpot note property hs_timestamp (ms since epoch). engagement.create. Example:
1735689600000. Used when the operation is engagement.create. On engagement.create the
node places it at properties.hs_timestamp.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

firstname
contact.upsert firstname. Wired to inputs[0].properties.firstname. Used when the
operation is contact.upsert. On contact.upsert the node places it at
inputs[0].properties.firstname.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

lastname
contact.upsert lastname. Wired to inputs[0].properties.lastname. Used when the operation
is contact.upsert. On contact.upsert the node places it at
inputs[0].properties.lastname.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

company
contact.upsert company property (inputs[0].properties.company). Not the companies object
id. Used when the operation is contact.upsert. On contact.upsert the node places it at
inputs[0].properties.company.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data. Inbound project-app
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
Default operation when input.operation is blank. Marketing Hub verbs live here (not a
second node). Selecting trigger.listen reveals webhook_key (the webhook key), blocks the
input port, and compiles as a webhook-triggered Message Start or Activity MESSAGE
Boundary Event.
Required. The value is one of the listed choices.
Allowed values: contact.upsert (Contact Upsert), contact.get (Contact Get), contact.list
(Contact List), contact.search (Contact Search), contact.delete (Contact Delete),
contact.recent (Contact Recent), list.add (List Add), list.remove (List Remove),
company.create (Company Create), company.get (Company Get), company.list (Company List),
company.search (Company Search), company.update (Company Update), company.delete
(Company Delete), company.recent (Company Recent), deal.create (Deal Create), deal.get
(Deal Get), deal.list (Deal List), deal.search (Deal Search), deal.update (Deal Update),
deal.delete (Deal Delete), deal.recent (Deal Recent), engagement.create (Engagement
Create), engagement.get (Engagement Get), engagement.list (Engagement List),
engagement.delete (Engagement Delete), ticket.create (Ticket Create), ticket.get (Ticket
Get), ticket.list (Ticket List), ticket.update (Ticket Update), ticket.delete (Ticket
Delete), form.getFields (Form GetFields), form.submit (Form Submit), email.send (Email
Send), email.get (Email Get), workflow.enroll (Workflow Enroll), workflow.unenroll
(Workflow Unenroll), trigger.listen (Listen (Incoming)). Default is contact.get.

Access token
Stored as access_token. HubSpot Service Key (Settings to Integrations to Service Keys,
public beta 2026-02) or private-app and static token. Sent as Authorization: Bearer. Do
not use hapikey. Service Keys cannot register webhooks, use a project app for
trigger.listen. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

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
