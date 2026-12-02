Pardot

What this node is for

Official Salesforce Account Engagement (Pardot) REST v5 at https://pi.pardot.com/api/v5. SEPARATE from the StudioQuack salesforce node (no Account/Contact/Opportunity SOQL). Auth: Bearer access_token (pardot_api scope).

How it works

The node calls https://pi.pardot.com/api/v5. The credential is sent as a bearer token and stays on the node. Do not put it on the input. The default wait is 30 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. prospect.create sends POST /objects/prospects. Required fields: email. Body fields: email, first_name, last_name, campaign_id, company, jobTitle, phone, website, city, state, zip, country, source, score, addressOne, addressTwo, annualRevenue, comments, department, employees, fax, industry, isDoNotCall, isDoNotEmail, isReviewed, isStarred, notes, optedOut, prospectAccountId, salesforceId, salesforceOwnerId, salutation, territory, userId, yearsInBusiness, profileId, fields. prospect.upsert sends POST /objects/prospects/do/upsertLatestByEmail. Required fields: email. Body fields: email, first_name, last_name, campaign_id, company, jobTitle, phone, website, city, state, zip, country, source, score, addressOne, addressTwo, annualRevenue, comments, department, employees, fax, industry, isDoNotCall, isDoNotEmail, isReviewed, isStarred, notes, optedOut, prospectAccountId, salesforceId, salesforceOwnerId, salutation, territory, userId, yearsInBusiness, profileId, fields, secondaryDeletedSearch, secondary_deleted_search. prospect.get sends GET /objects/prospects/{id}. Required fields: id. Query fields: fields. prospect.update sends PATCH /objects/prospects/{id}. Required fields: id. Body fields: first_name, last_name, campaign_id, company, jobTitle, phone, website, city, state, zip, country, source, score, addressOne, addressTwo, annualRevenue, comments, department, employees, fax, industry, isDoNotCall, isDoNotEmail, isReviewed, isStarred, notes, optedOut, prospectAccountId, salesforceId, salesforceOwnerId, salutation, territory, userId, yearsInBusiness, profileId, fields, email. prospect.delete sends DELETE /objects/prospects/{id}. Required fields: id. list.membership.add sends POST /objects/list-memberships. Required fields: list_id, prospect_id. Body fields: list_id, prospect_id. list.membership.remove sends DELETE /objects/list-memberships/{membership_id}. Required fields: membership_id. campaign.list sends GET /objects/campaigns. Query fields: fields, limit, offset. email.send sends POST /objects/emails. Required fields: campaign_id, prospect_id, name, subject. Body fields: name, subject, textMessage, campaign_id, prospect_id, html_message, senderOptions. visitor.get sends GET /objects/visitors/{id}. Required fields: id. Query fields: fields. form.get sends GET /objects/forms/{id}. Required fields: id. Query fields: fields.

trigger.listen does not call the service over HTTP. It receives an inbound event. Start the workflow from a message event. The input port is not the HTTP request for that run.

Every request also sends Pardot-Business-Unit-Id.

Input port: input

This port is required. Per-operation fields. Do not put secrets here. Example keys match api_spec.json required/queryFrom/bodyFrom.

operation

Overrides config operation when non-blank. EXACT: prospect.create, prospect.upsert, prospect.get, prospect.update, prospect.delete, list.membership.add, list.membership.remove, campaign.list, email.send, visitor.get, form.get, trigger.listen.
Text. Optional. Default: prospect.create.

id

Account Engagement integer id (not email) for get/update/delete/visitor/form.
Text. Optional. Required for prospect.get, prospect.update, prospect.delete, visitor.get, form.get.

email

Prospect email (PII). Required on prospect.create and prospect.upsert. Optional on prospect.update. Example: ada@example.com.
Text. Optional. Required for prospect.create, prospect.upsert.

first_name

Alias of firstName (bodyMap). prospect.create/upsert/update.
Text. Optional. Used by prospect.create, prospect.upsert, prospect.update.

last_name

Alias of lastName (bodyMap). prospect.create/upsert/update.
Text. Optional. Used by prospect.create, prospect.upsert, prospect.update.

fields

GET query: comma-delimited v5 field names to return (default id). Create/upsert/update escape hatch for custom fields (API names ending in __c) or extra root properties. Prefer named INPUT keys. Example query: id,email,firstName. Used by prospect.create/upsert/get/update, visitor.get, form.get, campaign.list.
Object. Optional. Used by prospect.create, prospect.upsert, prospect.get, prospect.update, campaign.list, visitor.get, form.get.

company

Prospect company. prospect.create/upsert/update. Example: Acme.
Text. Optional. Used by prospect.create, prospect.upsert, prospect.update.

jobTitle

Prospect job title (v5 jobTitle). prospect.create/upsert/update. Example: CTO.
Text. Optional. Used by prospect.create, prospect.upsert, prospect.update.

phone

Prospect phone (PII). prospect.create/upsert/update. Example: +1-202-555-0100.
Text. Optional. Used by prospect.create, prospect.upsert, prospect.update.

website

Prospect website URL. prospect.create/upsert/update. Example: https://example.com.
Text. Optional. Used by prospect.create, prospect.upsert, prospect.update.

city

Prospect city. prospect.create/upsert/update. Example: Austin.
Text. Optional. Used by prospect.create, prospect.upsert, prospect.update.

state

Prospect US state. prospect.create/upsert/update. Example: TX.
Text. Optional. Used by prospect.create, prospect.upsert, prospect.update.

zip

Prospect postal code. prospect.create/upsert/update. Example: 78701.
Text. Optional. Used by prospect.create, prospect.upsert, prospect.update.

country

Prospect country. prospect.create/upsert/update. Example: United States.
Text. Optional. Used by prospect.create, prospect.upsert, prospect.update.

source

Prospect source. prospect.create/upsert/update. Example: webinar.
Text. Optional. Used by prospect.create, prospect.upsert, prospect.update.

score

Prospect score. prospect.create/upsert/update. Example: 50.
Number. Optional. Used by prospect.create, prospect.upsert, prospect.update. Default: 0.

addressOne

Address line 1. prospect.create/upsert/update.
Text. Optional. Used by prospect.create, prospect.upsert, prospect.update.

addressTwo

Address line 2. prospect.create/upsert/update.
Text. Optional. Used by prospect.create, prospect.upsert, prospect.update.

annualRevenue

Annual revenue (string in v5). prospect.create/upsert/update. Example: 1000000.
Text. Optional. Used by prospect.create, prospect.upsert, prospect.update.

comments

Comments about the prospect. prospect.create/upsert/update.
Text. Optional. Used by prospect.create, prospect.upsert, prospect.update.

department

Prospect department. prospect.create/upsert/update.
Text. Optional. Used by prospect.create, prospect.upsert, prospect.update.

employees

Number of employees (string). prospect.create/upsert/update.
Text. Optional. Used by prospect.create, prospect.upsert, prospect.update.

fax

Fax number. prospect.create/upsert/update.
Text. Optional. Used by prospect.create, prospect.upsert, prospect.update.

industry

Prospect industry. prospect.create/upsert/update.
Text. Optional. Used by prospect.create, prospect.upsert, prospect.update.

isDoNotCall

Do-not-call flag. prospect.create/upsert/update. Example: false.
Boolean. Optional. Used by prospect.create, prospect.upsert, prospect.update. Default: false.

isDoNotEmail

Do-not-email flag. prospect.create/upsert/update. Example: false.
Boolean. Optional. Used by prospect.create, prospect.upsert, prospect.update. Default: false.

isReviewed

Reviewed flag. prospect.create/upsert/update.
Boolean. Optional. Used by prospect.create, prospect.upsert, prospect.update. Default: false.

isStarred

Starred flag. prospect.create/upsert/update.
Boolean. Optional. Used by prospect.create, prospect.upsert, prospect.update. Default: false.

notes

Notes about the prospect. prospect.create/upsert/update.
Text. Optional. Used by prospect.create, prospect.upsert, prospect.update.

optedOut

Opted out of marketing. prospect.create/upsert/update. Example: false.
Boolean. Optional. Used by prospect.create, prospect.upsert, prospect.update. Default: false.

prospectAccountId

Prospect account id (no CRM connector). prospect.create/upsert/update.
Number. Optional. Used by prospect.create, prospect.upsert, prospect.update. Default: 0.

salesforceId

Salesforce id of the prospect (unique). prospect.create/upsert/update.
Text. Optional. Used by prospect.create, prospect.upsert, prospect.update.

salesforceOwnerId

Salesforce owner user id. Mutually exclusive with userId. Assign ability required.
Number. Optional. Used by prospect.create, prospect.upsert, prospect.update. Default: 0.

salutation

Formal prefix. prospect.create/upsert/update. Example: Dr.
Text. Optional. Used by prospect.create, prospect.upsert, prospect.update.

territory

Prospect territory. prospect.create/upsert/update.
Text. Optional. Used by prospect.create, prospect.upsert, prospect.update.

userId

Assigned AE user id. Mutually exclusive with salesforceOwnerId. Assign ability required.
Number. Optional. Used by prospect.create, prospect.upsert, prospect.update. Default: 0.

yearsInBusiness

Years in business (string). prospect.create/upsert/update.
Text. Optional. Used by prospect.create, prospect.upsert, prospect.update.

profileId

Account Engagement profile id. prospect.create/upsert/update.
Number. Optional. Used by prospect.create, prospect.upsert, prospect.update. Default: 0.

textMessage

Plain-text email body for email.send (v5 textMessage). Never log.
Text. Optional. Used by email.send.

list_id

Static list id for membership.add.
Number. Optional. Required for list.membership.add. Default: 0.

prospect_id

Prospect id for membership.add / email.send.
Number. Optional. Required for list.membership.add, email.send. Default: 0.

membership_id

List membership id for remove.
Number. Optional. Required for list.membership.remove. Default: 0.

campaign_id

Alias of campaignId (bodyMap). Also required on email.send.
Number. Optional. Required for email.send. Default: 0.

name

Email name in AE.
Text. Optional. Required for email.send.

subject

Email subject.
Text. Optional. Required for email.send.

html_message

Alias of htmlMessage (bodyMap) for email.send.
Text. Optional. Used by email.send.

limit

campaign.list page size.
Number. Optional. Used by campaign.list. Default: 0.

offset

campaign.list offset.
Number. Optional. Used by campaign.list. Default: 0.

secondaryDeletedSearch

prospect.upsert: when true, also search deleted prospects. Boolean as string true, false. Example: false.
Text. Optional. Used by prospect.upsert.

secondary_deleted_search

Request-body parameter secondary_deleted_search for operation: prospect.upsert.
Text. Optional. Used by prospect.upsert.

senderOptions

Sender options for email.send (v4 from_email+from_name or from_user_id; optional in v5). Example: {"from_email":"a@b.com","from_name":"Sales"}.
Object. Optional. Used by email.send.

Output port: output

This port is required. Success: status=ok, http_status, data (provider JSON). Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted.

status

Exact 'ok' on HTTP 2xx.
Text. Optional.

http_status

Upstream status code.
Number. Optional. Default: 0.

data

Provider JSON. Size-capped. Never log secrets or raw PII.
Object. Optional.

Settings

Operation

Default operation when input.operation is blank. EXACT: prospect.create, prospect.upsert, prospect.get, prospect.update, prospect.delete, list.membership.add, list.membership.remove, campaign.list, email.send, visitor.get, form.get, trigger.listen.
Stored as operation. Required. Choice. Default: prospect.get. Allowed values: prospect.create, prospect.upsert, prospect.get, prospect.update, prospect.delete, list.membership.add, list.membership.remove, campaign.list, email.send, visitor.get, form.get, trigger.listen.

Access token

Salesforce access token with pardot_api (StudioQuack secret). OAuth access token minted outside StudioQuack. Authorization: Bearer. Never on INPUT. Never log.
Stored as access_token. Required. Secret.

Business unit id

Pardot-Business-Unit-Id (Setup to Business Unit Setup). Sent on every call as that header. Required by AE (error 89 if missing).
Stored as business_unit_id. Required. Text.

Pardot version

5 (default). Paths are /api/v5. v4 fallback is not dual-stacked in this node.
Stored as pardot_version. Optional. Choice. Default: 5. Allowed values: 5, 4.

Environment

prod to pi.pardot.com (this spec). sandbox to pi.demo.pardot.com is not interpolated by this node.
Stored as env. Optional. Choice. Default: prod. Allowed values: prod, sandbox.

Senderoptions

Sender options for email.send (v4 from_email+from_name or from_user_id; optional in v5). Example: {"from_email":"a@b.com","from_name":"Sales"}.
Stored as senderOptions. Optional. Object. Default: {}.

Timeout (seconds)

Per-request HTTP timeout. Positive number; <=0 to 30. Keep below the daemon invoke budget.
Stored as timeout_seconds. Optional. Number. Default: 30.

When the call fails

Success: status=ok, http_status, data (provider JSON). Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
