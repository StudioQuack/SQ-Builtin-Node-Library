HUBSPOT

What this node is for

This node creates, reads, searches, and deletes HubSpot CRM records, including contacts, companies, deals, tickets, notes, and list memberships. The paths use HubSpot's 2026-03 object API, which matches the current official reference. Auth: Service Key or private-app / static token as Authorization: Bearer. Legacy hapikey query auth is dead, never send hapikey.

How it works

The node calls https://api.hubapi.com. The access token in settings is sent as a Bearer authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port. Listen operations do not call the provider. An incoming webhook starts the workflow, and the event is on the output port.

contact.upsert
Sends POST https://api.hubapi.com/crm/objects/2026-03/contacts/batch/upsert. No input field is required beyond the settings.

contact.get
Sends GET https://api.hubapi.com/crm/objects/2026-03/contacts/{contactId}. You must send contactId.

contact.list
Sends GET https://api.hubapi.com/crm/objects/2026-03/contacts. No input field is required beyond the settings.

contact.search
Sends POST https://api.hubapi.com/crm/objects/2026-03/contacts/search. No input field is required beyond the settings.

contact.delete
Sends DELETE https://api.hubapi.com/crm/objects/2026-03/contacts/{contactId}. You must send contactId.

contact.recent
Sends GET https://api.hubapi.com/crm/objects/2026-03/contacts. No input field is required beyond the settings.

list.add
Sends PUT https://api.hubapi.com/crm/lists/2026-03/{listId}/memberships/add-and-remove. You must send listId.

list.remove
Sends PUT https://api.hubapi.com/crm/lists/2026-03/{listId}/memberships/add-and-remove. You must send listId.

company.create
Sends POST https://api.hubapi.com/crm/objects/2026-03/companies. No input field is required beyond the settings.

company.get
Sends GET https://api.hubapi.com/crm/objects/2026-03/companies/{companyId}. You must send companyId.

company.list
Sends GET https://api.hubapi.com/crm/objects/2026-03/companies. No input field is required beyond the settings.

company.search
Sends POST https://api.hubapi.com/crm/objects/2026-03/companies/search. No input field is required beyond the settings.

company.update
Sends PATCH https://api.hubapi.com/crm/objects/2026-03/companies/{companyId}. You must send companyId.

company.delete
Sends DELETE https://api.hubapi.com/crm/objects/2026-03/companies/{companyId}. You must send companyId.

company.recent
Sends GET https://api.hubapi.com/crm/objects/2026-03/companies. No input field is required beyond the settings.

deal.create
Sends POST https://api.hubapi.com/crm/objects/2026-03/deals. No input field is required beyond the settings.

deal.get
Sends GET https://api.hubapi.com/crm/objects/2026-03/deals/{dealId}. You must send dealId.

deal.list
Sends GET https://api.hubapi.com/crm/objects/2026-03/deals. No input field is required beyond the settings.

deal.search
Sends POST https://api.hubapi.com/crm/objects/2026-03/deals/search. No input field is required beyond the settings.

deal.update
Sends PATCH https://api.hubapi.com/crm/objects/2026-03/deals/{dealId}. You must send dealId.

deal.delete
Sends DELETE https://api.hubapi.com/crm/objects/2026-03/deals/{dealId}. You must send dealId.

deal.recent
Sends GET https://api.hubapi.com/crm/objects/2026-03/deals. No input field is required beyond the settings.

engagement.create
Sends POST https://api.hubapi.com/crm/objects/2026-03/notes. No input field is required beyond the settings.

engagement.get
Sends GET https://api.hubapi.com/crm/objects/2026-03/notes/{engagementId}. You must send engagementId.

engagement.list
Sends GET https://api.hubapi.com/crm/objects/2026-03/notes. No input field is required beyond the settings.

engagement.delete
Sends DELETE https://api.hubapi.com/crm/objects/2026-03/notes/{engagementId}. You must send engagementId.

ticket.create
Sends POST https://api.hubapi.com/crm/objects/2026-03/tickets. No input field is required beyond the settings.

ticket.get
Sends GET https://api.hubapi.com/crm/objects/2026-03/tickets/{ticketId}. You must send ticketId.

ticket.list
Sends GET https://api.hubapi.com/crm/objects/2026-03/tickets. No input field is required beyond the settings.

ticket.update
Sends PATCH https://api.hubapi.com/crm/objects/2026-03/tickets/{ticketId}. You must send ticketId.

ticket.delete
Sends DELETE https://api.hubapi.com/crm/objects/2026-03/tickets/{ticketId}. You must send ticketId.

form.getFields
Sends GET https://api.hubapi.com/marketing/v3/forms/{formId}. You must send formId.

form.submit
Sends POST https://api.hubapi.com/submissions/v3/integration/secure/submit/{portalId}/{formId}. You must send portalId and formId.

email.send
Sends POST https://api.hubapi.com/marketing/v3/transactional/single-email/send. You must send emailId and message.

email.get
Sends GET https://api.hubapi.com/marketing/v3/emails/{emailId}. You must send emailId.

workflow.enroll
Sends POST https://api.hubapi.com/automation/v2/workflows/{workflowId}/enrollments/contacts/{email}. You must send workflowId and email.

workflow.unenroll
Sends DELETE https://api.hubapi.com/automation/v2/workflows/{workflowId}/enrollments/contacts/{email}. You must send workflowId and email.

trigger.listen
Incoming webhook. The node does not call the provider. Set the webhook key and the provider secret in settings. The event arrives on the output port.

Input port: input

This port is required. Send one object. Per-operation CRM/Marketing fields. Object ids, purpose-oriented company/deal/ticket properties, or a properties map escape hatch. trigger.listen does not call HTTP. Do not put access_token here. Example: {"operation":"company.update","companyId":"123","name":"Acme","domain":"acme.com"}.

operation
Overrides config. EXACT catalog verb including trigger.listen. trigger.listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (hides the input port).
Optional. Text.
Allowed values: contact.upsert (Contact Upsert), contact.get (Contact Get), contact.list (Contact List), contact.search (Contact Search), contact.delete (Contact Delete), contact.recent (Contact Recent), list.add (List Add), list.remove (List Remove), company.create (Company Create), company.get (Company Get), company.list (Company List), company.search (Company Search), company.update (Company Update), company.delete (Company Delete), company.recent (Company Recent), deal.create (Deal Create), deal.get (Deal Get), deal.list (Deal List), deal.search (Deal Search), deal.update (Deal Update), deal.delete (Deal Delete), deal.recent (Deal Recent), engagement.create (Engagement Create), engagement.get (Engagement Get), engagement.list (Engagement List), engagement.delete (Engagement Delete), ticket.create (Ticket Create), ticket.get (Ticket Get), ticket.list (Ticket List), ticket.update (Ticket Update), ticket.delete (Ticket Delete), form.getFields (Form GetFields), form.submit (Form Submit), email.send (Email Send), email.get (Email Get), workflow.enroll (Workflow Enroll), workflow.unenroll (Workflow Unenroll), or trigger.listen (Listen (Incoming)).

contactId
CRM contact record id (or email when idProperty=email).
Optional. Text. Required when you run contact.get or contact.delete.
Allowed values: Text this field accepts. Leave it empty to omit it.

companyId
Company record id.
Optional. Text. Required when you run company.get, company.update, or company.delete.
Allowed values: Text this field accepts. Leave it empty to omit it.

dealId
Deal record id.
Optional. Text. Required when you run deal.get, deal.update, or deal.delete.
Allowed values: Text this field accepts. Leave it empty to omit it.

ticketId
Ticket record id.
Optional. Text. Required when you run ticket.get, ticket.update, or ticket.delete.
Allowed values: Text this field accepts. Leave it empty to omit it.

engagementId
Note/engagement record id (engagements map to CRM notes).
Optional. Text. Required when you run engagement.get or engagement.delete.
Allowed values: Text this field accepts. Leave it empty to omit it.

listId
ILS list id for list.add / list.remove (MANUAL or SNAPSHOT lists).
Optional. Text. Required when you run list.add or list.remove.
Allowed values: Text this field accepts. Leave it empty to omit it.

formId
Marketing form id (form GUID) for getFields / submit. Example: 0f1e2d3c-4b5a-6978-8a9b-0c1d2e3f4a5b.
Optional. Text. Required when you run form.getFields or form.submit.
Allowed values: Text this field accepts. Leave it empty to omit it.

portalId
HubSpot account (portal / Hub) id; required by form.submit (path {portalId} of the authenticated submissions endpoint). Shown in the account menu. Example: 12345678.
Optional. Text. Required when you run form.submit.
Allowed values: Text this field accepts. Leave it empty to omit it.

emailId
Marketing/transactional email content id.
Optional. Text. Required when you run email.send or email.get.
Allowed values: Text this field accepts. Leave it empty to omit it.

workflowId
Workflow id for enroll/unenroll.
Optional. Text. Required when you run workflow.enroll or workflow.unenroll.
Allowed values: Text this field accepts. Leave it empty to omit it.

email
Contact email. contact.upsert then inputs[0].id (set idProperty=email); workflow enroll path. PII. On contact.upsert, the node writes it to id on the first item in inputs.
Optional. Text. Required when you run workflow.enroll or workflow.unenroll.
Allowed values: Text this field accepts. Leave it empty to omit it.

idProperty
Unique property name. contact.upsert then inputs[0].idProperty (send email when using the email field as id). Also a GET query. On contact.upsert, the node writes it to idProperty on the first item in inputs.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

properties
CRM properties map escape hatch. company/deal/ticket/engagement create/update merge purpose fields into properties.; contact.upsert merges into inputs[0].properties. Custom properties stay here. On GET/search this is the comma-separated property-name list.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

associations
Create associations array as documented.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

inputs
contact.upsert one batch input object escape hatch merged into inputs[0]. Named email/firstname/lastname/properties win. Example: {"idProperty":"email","id":"ada@example.com","properties":{"firstname":"Ada"}}. On contact.upsert, the node writes it to the first item in inputs.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

filterGroups
CRM search filterGroups.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

sorts
Search sorts or GET sorts (recent).
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

query
CRM search query string.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

limit
Page size.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

after
Paging cursor.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

recordIdsToAdd
list.add: string ids for memberships/add-and-remove (object body; raw JSON arrays are not sent by the connector).
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

recordIdsToRemove
list.remove: string ids.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

fields
form.submit field values. Authenticated api.hubapi.com Forms API, public hsforms.com posts are a different host.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

context
Optional form submit context.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

legalConsentOptions
Form consent payload. Caller owns lawful basis.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

message
email.send envelope { to, from?, cc?, bcc?, replyTo?, sendId? }.
Optional. Object. Required when you run email.send.
Allowed values: One object. Leave it empty to omit it.

contactProperties
Transactional email contact property overrides.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

customProperties
Transactional email custom properties.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

name
HubSpot company property name. company.create / company.update. Example: Acme Inc. Also sendable inside properties. On company.create, the node writes it to properties.name. On company.update, the node writes it to properties.name.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

domain
HubSpot company property domain, primary unique key. company.create / company.update. Example: acme.com. On company.create, the node writes it to properties.domain. On company.update, the node writes it to properties.domain.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

city
HubSpot company property city. company.create / company.update. Example: Cambridge. On company.create, the node writes it to properties.city. On company.update, the node writes it to properties.city.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

industry
HubSpot company property industry. company.create / company.update. Example: Computer Software. On company.create, the node writes it to properties.industry. On company.update, the node writes it to properties.industry.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

phone
Phone. company create/update then properties.phone; contact.upsert then inputs[0].properties.phone. On contact.upsert, the node writes it to the phone property on the first item in inputs. On company.create, the node writes it to properties.phone. On company.update, the node writes it to properties.phone.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

state
HubSpot company property state. company.create / company.update. Example: Massachusetts. On company.create, the node writes it to properties.state. On company.update, the node writes it to properties.state.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

website
Website. company create/update then properties.website; contact.upsert then inputs[0].properties.website. On contact.upsert, the node writes it to the website property on the first item in inputs. On company.create, the node writes it to properties.website. On company.update, the node writes it to properties.website.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

lifecyclestage
Lifecycle stage. company create/update then properties.lifecyclestage; contact.upsert then inputs[0].properties.lifecyclestage. On contact.upsert, the node writes it to the lifecyclestage property on the first item in inputs. On company.create, the node writes it to properties.lifecyclestage. On company.update, the node writes it to properties.lifecyclestage.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

dealname
HubSpot deal property dealname. deal.create / deal.update. Example: Q4 renewal. On deal.create, the node writes it to properties.dealname. On deal.update, the node writes it to properties.dealname.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

amount
HubSpot deal property amount (string number). deal.create / deal.update. Example: 15000. On deal.create, the node writes it to properties.amount. On deal.update, the node writes it to properties.amount.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

dealstage
HubSpot deal property dealstage, stage id. deal.create / deal.update. Example: appointmentscheduled. On deal.create, the node writes it to properties.dealstage. On deal.update, the node writes it to properties.dealstage.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

pipeline
HubSpot deal property pipeline, pipeline id. deal.create / deal.update. Example: default. On deal.create, the node writes it to properties.pipeline. On deal.update, the node writes it to properties.pipeline.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

closedate
HubSpot deal property closedate as midnight UTC ms or YYYY-MM-DD. deal.create / deal.update. Example: 2026-12-01. On deal.create, the node writes it to properties.closedate. On deal.update, the node writes it to properties.closedate.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

subject
HubSpot ticket property subject. ticket.create / ticket.update. Example: Cannot log in. On ticket.create, the node writes it to properties.subject. On ticket.update, the node writes it to properties.subject.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

content
HubSpot ticket property content (HTML/text). ticket.create / ticket.update. On ticket.create, the node writes it to properties.content. On ticket.update, the node writes it to properties.content.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

hs_pipeline
HubSpot ticket property hs_pipeline, pipeline id. ticket.create / ticket.update. On ticket.create, the node writes it to properties.hs_pipeline. On ticket.update, the node writes it to properties.hs_pipeline.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

hs_pipeline_stage
HubSpot ticket property hs_pipeline_stage, stage id. ticket.create / ticket.update. On ticket.create, the node writes it to properties.hs_pipeline_stage. On ticket.update, the node writes it to properties.hs_pipeline_stage.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

hs_ticket_priority
HubSpot ticket property hs_ticket_priority. EXACT: LOW or MEDIUM or HIGH. ticket.create / ticket.update. On ticket.create, the node writes it to properties.hs_ticket_priority. On ticket.update, the node writes it to properties.hs_ticket_priority.
Optional. Text.
Allowed values: LOW or MEDIUM or HIGH.

hs_note_body
HubSpot note property hs_note_body. engagement.create. Example: Called the buyer. On engagement.create, the node writes it to properties.hs_note_body.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

hs_timestamp
HubSpot note property hs_timestamp (ms since epoch). engagement.create. Example: 1735689600000. On engagement.create, the node writes it to properties.hs_timestamp.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

firstname
contact.upsert firstname. Wired to inputs[0].properties.firstname. On contact.upsert, the node writes it to the firstname property on the first item in inputs.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

lastname
contact.upsert lastname. Wired to inputs[0].properties.lastname. On contact.upsert, the node writes it to the lastname property on the first item in inputs.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

company
contact.upsert company property (inputs[0].properties.company). Not the companies object id. On contact.upsert, the node writes it to the company property on the first item in inputs.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data. Inbound project-app webhook events (:listen) emit normalized event data on output. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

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
Default operation when input.operation is blank. Marketing Hub verbs live here (not a second node). Selecting trigger.listen (:listen role) reveals webhook_key (the webhook key), hides the input port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required. Choice. Default is contact.get.
Allowed values: contact.upsert (Contact Upsert), contact.get (Contact Get), contact.list (Contact List), contact.search (Contact Search), contact.delete (Contact Delete), contact.recent (Contact Recent), list.add (List Add), list.remove (List Remove), company.create (Company Create), company.get (Company Get), company.list (Company List), company.search (Company Search), company.update (Company Update), company.delete (Company Delete), company.recent (Company Recent), deal.create (Deal Create), deal.get (Deal Get), deal.list (Deal List), deal.search (Deal Search), deal.update (Deal Update), deal.delete (Deal Delete), deal.recent (Deal Recent), engagement.create (Engagement Create), engagement.get (Engagement Get), engagement.list (Engagement List), engagement.delete (Engagement Delete), ticket.create (Ticket Create), ticket.get (Ticket Get), ticket.list (Ticket List), ticket.update (Ticket Update), ticket.delete (Ticket Delete), form.getFields (Form GetFields), form.submit (Form Submit), email.send (Email Send), email.get (Email Get), workflow.enroll (Workflow Enroll), workflow.unenroll (Workflow Unenroll), or trigger.listen (Listen (Incoming)).

Access token
Stored as access_token. HubSpot Service Key (Settings then Integrations then Service Keys, public beta 2026-02) or private-app / static token. Sent as Authorization: Bearer. Do not use hapikey. Service Keys cannot register webhooks, use a project app for trigger.listen. Never log. Store this as a secret. Keep it off the input.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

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
