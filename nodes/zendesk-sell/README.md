ZENDESK SELL

What this node is for

Official Zendesk Sell (Sales CRM, formerly Base) REST API v2 at
https://api.getbase.com/v2. Not Zendesk Support. Bearer OAuth access token (or dashboard
personal token) from a Sell OAuth app. Leads, contacts, and deals are PII. Customer owns
the Sell account. Minimize; never log access_token, emails, or phones.
https://developer.zendesk.com/api-reference/sales-crm/introduction/

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://api.getbase.com/v2. The Access token setting is sent as an
Authorization Bearer token. On success the output has status ok, the HTTP status, and
data with the parsed body. Leave optional fields blank when you are not using them. Keep
credentials in the settings. A listen or trigger operation does not call the vendor. The
input port is not used. Set the webhook key. The event starts a message event.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

lead.create

POST https://api.getbase.com/v2/leads. No input field is marked required. Body fields:
first_name, last_name, organization_name, email, phone, mobile, fax, title, description,
industry, website, twitter, facebook, linkedin, skype, owner_id, status, source_id,
address, tags, and custom_fields. Field placement: first_name is sent as
data.first_name, last_name is sent as data.last_name, organization_name is sent as
data.organization_name, email is sent as data.email, phone is sent as data.phone, mobile
is sent as data.mobile, fax is sent as data.fax, title is sent as data.title,
description is sent as data.description, industry is sent as data.industry, website is
sent as data.website, twitter is sent as data.twitter, facebook is sent as
data.facebook, linkedin is sent as data.linkedin, skype is sent as data.skype, owner_id
is sent as data.owner_id, status is sent as data.status, source_id is sent as
data.source_id, address is sent as data.address, tags is sent as data.tags, and
custom_fields is sent as data.custom_fields.

lead.get

GET https://api.getbase.com/v2/leads/{id}. Requires id. Path fields: id.

lead.list

GET https://api.getbase.com/v2/leads. No input field is marked required. Query fields:
page, per_page, sort_by, ids, owner_id, email, and status.

lead.update

PUT https://api.getbase.com/v2/leads/{id}. Requires id. Path fields: id. Body fields:
first_name, last_name, organization_name, email, phone, mobile, fax, title, description,
industry, website, twitter, facebook, linkedin, skype, owner_id, status, source_id,
address, tags, and custom_fields. Field placement: first_name is sent as
data.first_name, last_name is sent as data.last_name, organization_name is sent as
data.organization_name, email is sent as data.email, phone is sent as data.phone, mobile
is sent as data.mobile, fax is sent as data.fax, title is sent as data.title,
description is sent as data.description, industry is sent as data.industry, website is
sent as data.website, twitter is sent as data.twitter, facebook is sent as
data.facebook, linkedin is sent as data.linkedin, skype is sent as data.skype, owner_id
is sent as data.owner_id, status is sent as data.status, source_id is sent as
data.source_id, address is sent as data.address, tags is sent as data.tags, and
custom_fields is sent as data.custom_fields.

contact.create

POST https://api.getbase.com/v2/contacts. No input field is marked required. Body
fields: name, first_name, last_name, email, phone, mobile, fax, title, description,
industry, website, twitter, facebook, linkedin, skype, owner_id, is_organization,
parent_organization_id, customer_status, prospect_status, address, tags, and
custom_fields. Field placement: name is sent as data.name, first_name is sent as
data.first_name, last_name is sent as data.last_name, email is sent as data.email, phone
is sent as data.phone, mobile is sent as data.mobile, fax is sent as data.fax, title is
sent as data.title, description is sent as data.description, industry is sent as
data.industry, website is sent as data.website, twitter is sent as data.twitter,
facebook is sent as data.facebook, linkedin is sent as data.linkedin, skype is sent as
data.skype, owner_id is sent as data.owner_id, is_organization is sent as
data.is_organization, parent_organization_id is sent as data.parent_organization_id,
customer_status is sent as data.customer_status, prospect_status is sent as
data.prospect_status, address is sent as data.address, tags is sent as data.tags, and
custom_fields is sent as data.custom_fields.

contact.get

GET https://api.getbase.com/v2/contacts/{id}. Requires id. Path fields: id.

contact.list

GET https://api.getbase.com/v2/contacts. No input field is marked required. Query
fields: page, per_page, sort_by, ids, owner_id, and email.

contact.update

PUT https://api.getbase.com/v2/contacts/{id}. Requires id. Path fields: id. Body fields:
name, first_name, last_name, email, phone, mobile, fax, title, description, industry,
website, twitter, facebook, linkedin, skype, owner_id, is_organization,
parent_organization_id, customer_status, prospect_status, address, tags, and
custom_fields. Field placement: name is sent as data.name, first_name is sent as
data.first_name, last_name is sent as data.last_name, email is sent as data.email, phone
is sent as data.phone, mobile is sent as data.mobile, fax is sent as data.fax, title is
sent as data.title, description is sent as data.description, industry is sent as
data.industry, website is sent as data.website, twitter is sent as data.twitter,
facebook is sent as data.facebook, linkedin is sent as data.linkedin, skype is sent as
data.skype, owner_id is sent as data.owner_id, is_organization is sent as
data.is_organization, parent_organization_id is sent as data.parent_organization_id,
customer_status is sent as data.customer_status, prospect_status is sent as
data.prospect_status, address is sent as data.address, tags is sent as data.tags, and
custom_fields is sent as data.custom_fields.

deal.create

POST https://api.getbase.com/v2/deals. No input field is marked required. Body fields:
name, contact_id, value, currency, owner_id, hot, stage_id, source_id,
estimated_close_date, customized_win_likelihood, loss_reason_id, tags, and
custom_fields. Field placement: name is sent as data.name, contact_id is sent as
data.contact_id, value is sent as data.value, currency is sent as data.currency,
owner_id is sent as data.owner_id, hot is sent as data.hot, stage_id is sent as
data.stage_id, source_id is sent as data.source_id, estimated_close_date is sent as
data.estimated_close_date, customized_win_likelihood is sent as
data.customized_win_likelihood, loss_reason_id is sent as data.loss_reason_id, tags is
sent as data.tags, and custom_fields is sent as data.custom_fields.

deal.get

GET https://api.getbase.com/v2/deals/{id}. Requires id. Path fields: id.

deal.list

GET https://api.getbase.com/v2/deals. No input field is marked required. Query fields:
page, per_page, sort_by, ids, owner_id, and stage_id.

deal.update

PUT https://api.getbase.com/v2/deals/{id}. Requires id. Path fields: id. Body fields:
name, contact_id, value, currency, owner_id, hot, stage_id, source_id,
estimated_close_date, customized_win_likelihood, loss_reason_id, tags, and
custom_fields. Field placement: name is sent as data.name, contact_id is sent as
data.contact_id, value is sent as data.value, currency is sent as data.currency,
owner_id is sent as data.owner_id, hot is sent as data.hot, stage_id is sent as
data.stage_id, source_id is sent as data.source_id, estimated_close_date is sent as
data.estimated_close_date, customized_win_likelihood is sent as
data.customized_win_likelihood, loss_reason_id is sent as data.loss_reason_id, tags is
sent as data.tags, and custom_fields is sent as data.custom_fields.

deal.delete

DELETE https://api.getbase.com/v2/deals/{id}. Requires id. Path fields: id.

note.create

POST https://api.getbase.com/v2/notes. No input field is marked required. Body fields:
resource_type, resource_id, content, is_important, tags, and type. Field placement:
resource_type is sent as data.resource_type, resource_id is sent as data.resource_id,
content is sent as data.content, is_important is sent as data.is_important, tags is sent
as data.tags, and type is sent as data.type.

task.create

POST https://api.getbase.com/v2/tasks. No input field is marked required. Body fields:
content, due_date, owner_id, resource_type, resource_id, completed, and remind_at. Field
placement: content is sent as data.content, due_date is sent as data.due_date, owner_id
is sent as data.owner_id, resource_type is sent as data.resource_type, resource_id is
sent as data.resource_id, completed is sent as data.completed, and remind_at is sent as
data.remind_at.

task.get

GET https://api.getbase.com/v2/tasks/{id}. Requires id. Path fields: id.

pipeline.list

GET https://api.getbase.com/v2/pipelines. No input field is marked required.

stage.list

GET https://api.getbase.com/v2/stages. No input field is marked required. Query fields:
pipeline_id, page, and per_page.

trigger.listen

This choice does not call the vendor. It receives an inbound webhook and the workflow
starts from a message event. The input port is not used on that path. Set the webhook
key so the engine can route the call.

Input port: input

This port is required. Send one object. Do not put secrets on this port. Per-operation
fields. Create/update take first_name, last_name, organization_name, name, email, phone,
contact_id, value, content, resource_type, … (nested as data.). Do not put access_token
here. Example: {"operation":"lead.create","last_name":"Ada"}.

operation

Overrides config operation when non-blank. Accepted values: lead.create or lead.get or
lead.list or lead.update or contact.create or contact.get or contact.list or
contact.update or deal.create or deal.get or deal.list or deal.update or deal.delete or
note.create or task.create or task.get or pipeline.list or stage.list or trigger.listen.
Optional.
Allowed values: lead.create, lead.get, lead.list, lead.update, contact.create, contact.get, contact.list, contact.update, deal.create, deal.get, deal.list, deal.update, deal.delete, note.create, task.create, task.get, pipeline.list, stage.list, and trigger.listen.

id

Record id for get/update/delete path {id}. Optional here. Required for lead.get,
lead.update, contact.get, contact.update, deal.get, deal.update, deal.delete, and
task.get.
Allowed values: text.

page

List page. Starts at 1. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

per_page

List page size. Default 25; max 100. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

sort_by

List sort field. Append:desc for descending. Optional.
Allowed values: text.

ids

Comma-separated ids filter. Optional.
Allowed values: text.

owner_id

Owner user id. List filter on lead/contact/deal.list; also create/update body
(data.owner_id). Example: 1. Optional.
Allowed values: text.

email

Email. List filter on lead.list / contact.list; also lead/contact create/update body
(data.email). PII, do not log. Example: mark@designservices.com. Optional.
Allowed values: text.

status

Lead status. lead.list filter and lead.create/update body (data.status). Example:
Unqualified. Optional.
Allowed values: text.

stage_id

Deal stage id. deal.list filter and deal.create/update body (data.stage_id). Example: 1.
Optional.
Allowed values: text.

pipeline_id

stage.list pipeline filter. Optional.
Allowed values: text.

first_name

Given name. lead.create/update (individual); contact.create/update when
is_organization=false. Example: Mark. Nested as data.first_name.
https://developer.zendesk.com/api-reference/sales-crm/resources/leads/ Optional.
Allowed values: text.

last_name

Family name. Required on lead.create when organization_name is empty; required on
contact.create when is_organization=false. Example: Johnson. Nested as data.last_name.
Optional.
Allowed values: text.

organization_name

Organization name. Required on lead.create when last_name is empty. Example: Design
Services Company. Nested as data.organization_name. Optional.
Allowed values: text.

name

Contact organization name (contact.create when is_organization=true) or deal name
(deal.create required). Example: Website Redesign. Nested as data.name. Optional.
Allowed values: text.

phone

Phone. lead/contact create/update. PII, do not log. Example: 508-778-6516. Nested as
data.phone. Optional.
Allowed values: text.

mobile

Mobile phone. lead/contact create/update. Example: 508-778-6516. Nested as data.mobile.
Optional.
Allowed values: text.

fax

Fax. lead/contact create/update. Example: +44-208-1234567. Nested as data.fax. Optional.
Allowed values: text.

title

Job title. lead/contact create/update. Example: CEO. Nested as data.title. Optional.
Allowed values: text.

description

Notes. lead/contact create/update. Example: I know him via Tom. Nested as
data.description. Optional.
Allowed values: text.

industry

Industry. lead/contact create/update. Example: Design Services. Nested as data.industry.
Optional.
Allowed values: text.

website

Website. lead/contact create/update. Example: designservices.com. Nested as
data.website. Optional.
Allowed values: text.

twitter

Twitter handle. lead/contact create/update. Example: mjohnson. Nested as data.twitter.
Optional.
Allowed values: text.

facebook

Facebook handle. lead/contact create/update. Nested as data.facebook. Optional.
Allowed values: text.

linkedin

LinkedIn handle. lead/contact create/update. Nested as data.linkedin. Optional.
Allowed values: text.

skype

Skype handle. lead/contact create/update. Nested as data.skype. Optional.
Allowed values: text.

source_id

Source id. lead/deal create/update. Example: 10. Nested as data.source_id. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

address

Address {line1,city,postal_code,state,country}. lead/contact create/update. Nested as
data.address. Optional.
Allowed values: an object.

tags

Tag names. JSON array of strings. lead/contact/deal/note create/update. Example:
["important"]. Nested as data.tags. Optional.
Allowed values: a list.

custom_fields

Custom field map. lead/contact/deal create/update. Example: {"known_via":"tom"}. Nested
as data.custom_fields. Optional.
Allowed values: an object.

is_organization

contact.create only. true = organization (requires name); false = individual (requires
last_name). Cannot change later. Nested as data.is_organization. Optional.
Allowed values: true or false.

parent_organization_id

Parent organization contact id. contact.create/update when is_organization=true. Nested
as data.parent_organization_id. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

customer_status

contact.create/update. Example: none or current. Nested as data.customer_status.
Optional.
Allowed values: none and current.

prospect_status

contact.create/update. Example: none or current. Nested as data.prospect_status.
Optional.
Allowed values: none and current.

contact_id

Deal contact id. Required on deal.create. Example: 1. Nested as data.contact_id.
Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

value

Deal value. Prefer two decimal places. deal.create/update. Example: 1000. Nested as
data.value. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

currency

ISO 4217 currency for deal.create/update. Default account currency. Example: USD. Nested
as data.currency. Optional.
Allowed values: text.

hot

Deal hot flag. deal.create/update. Nested as data.hot. Optional.
Allowed values: true or false.

estimated_close_date

Deal estimated close date YYYY-MM-DD. deal.create/update. Example: 2024-12-31. Nested as
data.estimated_close_date. Optional.
Allowed values: text.

customized_win_likelihood

Deal win likelihood 0-100. deal.create/update. Nested as data.customized_win_likelihood.
Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

loss_reason_id

Deal loss reason id. deal.create/update. Nested as data.loss_reason_id. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

resource_type

note.create / task.create attachment. Accepted values: lead or contact or deal. Example:
lead. Nested as data.resource_type. Optional.
Allowed values: lead, contact, and deal.

resource_id

Id of the lead/contact/deal the note or task attaches to. Required on note.create.
Example: 1. Nested as data.resource_id. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

content

Note or task text. Required on note.create and task.create. Example: Contact Tom. Nested
as data.content. Optional.
Allowed values: text.

is_important

Star the note. note.create. Nested as data.is_important. Optional.
Allowed values: true or false.

type

Note permission type. Accepted values: regular or restricted. note.create. Example:
regular. Nested as data.type. Optional.
Allowed values: regular and restricted.

due_date

Task due datetime UTC ISO8601. task.create. Example: 2014-09-27T16:32:56Z. Nested as
data.due_date. Optional.
Allowed values: text.

remind_at

Task reminder datetime UTC ISO8601; must be before due_date. task.create. Nested as
data.remind_at. Optional.
Allowed values: text.

completed

Task completed flag. task.create. Nested as data.completed. Optional.
Allowed values: true or false.

Output port: output

The node returns one object on this port. Success: status=ok, http_status, data
(provider JSON). Inbound webhook events (:listen) emit normalized event data on output.
Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED,
RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets are redacted.

status

Exact 'ok' on HTTP 2xx. Optional.
Allowed values: ok.

http_status

Upstream status code. Optional.
Allowed values: a number.

data

Provider JSON. May contain PII, never log values. Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Default operation when input.operation is blank. Accepted values: lead.create or
lead.get or lead.list or lead.update or contact.create or contact.get or contact.list or
contact.update or deal.create or deal.get or deal.list or deal.update or deal.delete or
note.create or task.create or task.get or pipeline.list or stage.list or trigger.listen.
Required.
Allowed values: lead.create, lead.get, lead.list, lead.update, contact.create, contact.get, contact.list, contact.update, deal.create, deal.get, deal.list, deal.update, deal.delete, note.create, task.create, task.get, pipeline.list, stage.list, and trigger.listen.
Default: lead.list.

Access token

Sell OAuth access token or dashboard personal token (StudioQuack secret). Sent as
Authorization: Bearer. Separate OAuth app from Zendesk Support. Never log or place on
INPUT. Store this as a credential. Do not send it on the input. Required.
Allowed values: a secret.

Twitter

Twitter handle. lead/contact create/update. Example: mjohnson. Nested as data.twitter.
Optional.
Allowed values: text.

Skype

Skype handle. lead/contact create/update. Nested as data.skype. Optional.
Allowed values: text.

Address

Address {line1,city,postal_code,state,country}. lead/contact create/update. Nested as
data.address. Optional.
Allowed values: an object.

Industry

Industry. lead/contact create/update. Example: Design Services. Nested as data.industry.
Optional.
Allowed values: text.

Website

Website. lead/contact create/update. Example: designservices.com. Nested as
data.website. Optional.
Allowed values: text.

Phone

Phone. lead/contact create/update. PII, do not log. Example: 508-778-6516. Nested as
data.phone. Optional.
Allowed values: text.

Last Name

Family name. Required on lead.create when organization_name is empty; required on
contact.create when is_organization=false. Example: Johnson. Nested as data.last_name.
Optional.
Allowed values: text.

Custom Fields

Custom field map. lead/contact/deal create/update. Example: {"known_via":"tom"}. Nested
as data.custom_fields. Optional.
Allowed values: an object.

Organization Name

Organization name. Required on lead.create when last_name is empty. Example: Design
Services Company. Nested as data.organization_name. Optional.
Allowed values: text.

Source ID

Source id. lead/deal create/update. Example: 10. Nested as data.source_id. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

Linkedin

LinkedIn handle. lead/contact create/update. Nested as data.linkedin. Optional.
Allowed values: text.

Owner ID

Owner user id. List filter on lead/contact/deal.list; also create/update body
(data.owner_id). Example: 1. Optional.
Allowed values: text.

Tags

Tag names. JSON array of strings. lead/contact/deal/note create/update. Example:
["important"]. Nested as data.tags. Optional.
Allowed values: a list.

First Name

Given name. lead.create/update (individual); contact.create/update when
is_organization=false. Example: Mark. Nested as data.first_name.
https://developer.zendesk.com/api-reference/sales-crm/resources/leads/ Optional.
Allowed values: text.

Mobile

Mobile phone. lead/contact create/update. Example: 508-778-6516. Nested as data.mobile.
Optional.
Allowed values: text.

Status

Lead status. lead.list filter and lead.create/update body (data.status). Example:
Unqualified. Optional.
Allowed values: text.

Title

Job title. lead/contact create/update. Example: CEO. Nested as data.title. Optional.
Allowed values: text.

Facebook

Facebook handle. lead/contact create/update. Nested as data.facebook. Optional.
Allowed values: text.

Description

Notes. lead/contact create/update. Example: I know him via Tom. Nested as
data.description. Optional.
Allowed values: text.

Email

Email. List filter on lead.list / contact.list; also lead/contact create/update body
(data.email). PII, do not log. Example: mark@designservices.com. Optional.
Allowed values: text.

Fax

Fax. lead/contact create/update. Example: +44-208-1234567. Nested as data.fax. Optional.
Allowed values: text.

ID

Record id for get/update/delete path {id}. Optional here. Required for lead.get,
lead.update, contact.get, contact.update, deal.get, deal.update, deal.delete, and
task.get.
Allowed values: text.

Page

List page. Starts at 1. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

Per Page

List page size. Default 25; max 100. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

Sort By

List sort field. Append:desc for descending. Optional.
Allowed values: text.

Ids

Comma-separated ids filter. Optional.
Allowed values: text.

Prospect Status

contact.create/update. Example: none or current. Nested as data.prospect_status.
Optional.
Allowed values: none and current.

Name

Contact organization name (contact.create when is_organization=true) or deal name
(deal.create required). Example: Website Redesign. Nested as data.name. Optional.
Allowed values: text.

Parent Organization ID

Parent organization contact id. contact.create/update when is_organization=true. Nested
as data.parent_organization_id. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

Is Organization

contact.create only. true = organization (requires name); false = individual (requires
last_name). Cannot change later. Nested as data.is_organization. Optional.
Allowed values: true or false.

Customer Status

contact.create/update. Example: none or current. Nested as data.customer_status.
Optional.
Allowed values: none and current.

Currency

ISO 4217 currency for deal.create/update. Default account currency. Example: USD. Nested
as data.currency. Optional.
Allowed values: text.

Stage ID

Deal stage id. deal.list filter and deal.create/update body (data.stage_id). Example: 1.
Optional.
Allowed values: text.

Contact ID

Deal contact id. Required on deal.create. Example: 1. Nested as data.contact_id.
Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

Customized Win Likelihood

Deal win likelihood 0-100. deal.create/update. Nested as data.customized_win_likelihood.
Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

Hot

Deal hot flag. deal.create/update. Nested as data.hot. Optional.
Allowed values: true or false.

Loss Reason ID

Deal loss reason id. deal.create/update. Nested as data.loss_reason_id. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

Estimated Close Date

Deal estimated close date YYYY-MM-DD. deal.create/update. Example: 2024-12-31. Nested as
data.estimated_close_date. Optional.
Allowed values: text.

Value

Deal value. Prefer two decimal places. deal.create/update. Example: 1000. Nested as
data.value. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

Content

Note or task text. Required on note.create and task.create. Example: Contact Tom. Nested
as data.content. Optional.
Allowed values: text.

Is Important

Star the note. note.create. Nested as data.is_important. Optional.
Allowed values: true or false.

Resource Type

note.create / task.create attachment. Accepted values: lead or contact or deal. Example:
lead. Nested as data.resource_type. Optional.
Allowed values: lead, contact, and deal.

Resource ID

Id of the lead/contact/deal the note or task attaches to. Required on note.create.
Example: 1. Nested as data.resource_id. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

Type

Note permission type. Accepted values: regular or restricted. note.create. Example:
regular. Nested as data.type. Optional.
Allowed values: regular and restricted.

Due Date

Task due datetime UTC ISO8601. task.create. Example: 2014-09-27T16:32:56Z. Nested as
data.due_date. Optional.
Allowed values: text.

Completed

Task completed flag. task.create. Nested as data.completed. Optional.
Allowed values: true or false.

Remind At

Task reminder datetime UTC ISO8601; must be before due_date. task.create. Nested as
data.remind_at. Optional.
Allowed values: text.

Pipeline ID

stage.list pipeline filter. Optional.
Allowed values: text.

Timeout (seconds)

Per-request HTTP timeout. Positive number; =0 → 25. Keep below the daemon invoke budget.
Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

Webhook Key

Webhook key. The engine uses this key to route an inbound webhook to this node.
Optional.
Allowed values: a webhook key.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Success: status=ok,
http_status, data (provider JSON). Inbound webhook events (:listen) emit normalized
event data on output. Errors raise a workflow error for the error boundary event
(INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets
are redacted.
