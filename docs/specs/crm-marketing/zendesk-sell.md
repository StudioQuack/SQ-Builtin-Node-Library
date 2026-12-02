ZENDESK SELL

What this node is for

This node is for Zendesk Sell. Zendesk Sell, Sales CRM API v2 (not Support).
Official Zendesk Sell (Sales CRM, formerly Base) REST API v2 at https://api.getbase.com/v2.
Not Zendesk Support.
Bearer OAuth access token (or dashboard personal token) from a Sell OAuth app.
Leads, contacts, and deals are PII.
Customer owns the Sell account.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting access_token is sent on the Authorization header as Bearer, then the token.
The base address is https://api.getbase.com/v2.
Choosing trigger.listen waits for an incoming webhook and does not use the input port.

Operations

lead.create
POST https://api.getbase.com/v2/leads
Required fields: none.
Body fields: first_name, last_name, organization_name, email, phone, mobile, fax, title, description, industry, website, twitter, facebook, linkedin, skype, owner_id, status, source_id, address, tags, custom_fields.
first_name is sent as data.first_name.
last_name is sent as data.last_name.
organization_name is sent as data.organization_name.
email is sent as data.email.
phone is sent as data.phone.
mobile is sent as data.mobile.
fax is sent as data.fax.
title is sent as data.title.
description is sent as data.description.
industry is sent as data.industry.
website is sent as data.website.
twitter is sent as data.twitter.
facebook is sent as data.facebook.
linkedin is sent as data.linkedin.
skype is sent as data.skype.
owner_id is sent as data.owner_id.
status is sent as data.status.
source_id is sent as data.source_id.
address is sent as data.address.
tags is sent as data.tags.
custom_fields is sent as data.custom_fields.

lead.get
GET https://api.getbase.com/v2/leads/{id}
Required fields: id.

lead.list
GET https://api.getbase.com/v2/leads
Required fields: none.
Query fields: page, per_page, sort_by, ids, owner_id, email, status.

lead.update
PUT https://api.getbase.com/v2/leads/{id}
Required fields: id.
Body fields: first_name, last_name, organization_name, email, phone, mobile, fax, title, description, industry, website, twitter, facebook, linkedin, skype, owner_id, status, source_id, address, tags, custom_fields.
first_name is sent as data.first_name.
last_name is sent as data.last_name.
organization_name is sent as data.organization_name.
email is sent as data.email.
phone is sent as data.phone.
mobile is sent as data.mobile.
fax is sent as data.fax.
title is sent as data.title.
description is sent as data.description.
industry is sent as data.industry.
website is sent as data.website.
twitter is sent as data.twitter.
facebook is sent as data.facebook.
linkedin is sent as data.linkedin.
skype is sent as data.skype.
owner_id is sent as data.owner_id.
status is sent as data.status.
source_id is sent as data.source_id.
address is sent as data.address.
tags is sent as data.tags.
custom_fields is sent as data.custom_fields.

contact.create
POST https://api.getbase.com/v2/contacts
Required fields: none.
Body fields: name, first_name, last_name, email, phone, mobile, fax, title, description, industry, website, twitter, facebook, linkedin, skype, owner_id, is_organization, parent_organization_id, customer_status, prospect_status, address, tags, custom_fields.
name is sent as data.name.
first_name is sent as data.first_name.
last_name is sent as data.last_name.
email is sent as data.email.
phone is sent as data.phone.
mobile is sent as data.mobile.
fax is sent as data.fax.
title is sent as data.title.
description is sent as data.description.
industry is sent as data.industry.
website is sent as data.website.
twitter is sent as data.twitter.
facebook is sent as data.facebook.
linkedin is sent as data.linkedin.
skype is sent as data.skype.
owner_id is sent as data.owner_id.
is_organization is sent as data.is_organization.
parent_organization_id is sent as data.parent_organization_id.
customer_status is sent as data.customer_status.
prospect_status is sent as data.prospect_status.
address is sent as data.address.
tags is sent as data.tags.
custom_fields is sent as data.custom_fields.

contact.get
GET https://api.getbase.com/v2/contacts/{id}
Required fields: id.

contact.list
GET https://api.getbase.com/v2/contacts
Required fields: none.
Query fields: page, per_page, sort_by, ids, owner_id, email.

contact.update
PUT https://api.getbase.com/v2/contacts/{id}
Required fields: id.
Body fields: name, first_name, last_name, email, phone, mobile, fax, title, description, industry, website, twitter, facebook, linkedin, skype, owner_id, is_organization, parent_organization_id, customer_status, prospect_status, address, tags, custom_fields.
name is sent as data.name.
first_name is sent as data.first_name.
last_name is sent as data.last_name.
email is sent as data.email.
phone is sent as data.phone.
mobile is sent as data.mobile.
fax is sent as data.fax.
title is sent as data.title.
description is sent as data.description.
industry is sent as data.industry.
website is sent as data.website.
twitter is sent as data.twitter.
facebook is sent as data.facebook.
linkedin is sent as data.linkedin.
skype is sent as data.skype.
owner_id is sent as data.owner_id.
is_organization is sent as data.is_organization.
parent_organization_id is sent as data.parent_organization_id.
customer_status is sent as data.customer_status.
prospect_status is sent as data.prospect_status.
address is sent as data.address.
tags is sent as data.tags.
custom_fields is sent as data.custom_fields.

deal.create
POST https://api.getbase.com/v2/deals
Required fields: none.
Body fields: name, contact_id, value, currency, owner_id, hot, stage_id, source_id, estimated_close_date, customized_win_likelihood, loss_reason_id, tags, custom_fields.
name is sent as data.name.
contact_id is sent as data.contact_id.
value is sent as data.value.
currency is sent as data.currency.
owner_id is sent as data.owner_id.
hot is sent as data.hot.
stage_id is sent as data.stage_id.
source_id is sent as data.source_id.
estimated_close_date is sent as data.estimated_close_date.
customized_win_likelihood is sent as data.customized_win_likelihood.
loss_reason_id is sent as data.loss_reason_id.
tags is sent as data.tags.
custom_fields is sent as data.custom_fields.

deal.get
GET https://api.getbase.com/v2/deals/{id}
Required fields: id.

deal.list
GET https://api.getbase.com/v2/deals
Required fields: none.
Query fields: page, per_page, sort_by, ids, owner_id, stage_id.

deal.update
PUT https://api.getbase.com/v2/deals/{id}
Required fields: id.
Body fields: name, contact_id, value, currency, owner_id, hot, stage_id, source_id, estimated_close_date, customized_win_likelihood, loss_reason_id, tags, custom_fields.
name is sent as data.name.
contact_id is sent as data.contact_id.
value is sent as data.value.
currency is sent as data.currency.
owner_id is sent as data.owner_id.
hot is sent as data.hot.
stage_id is sent as data.stage_id.
source_id is sent as data.source_id.
estimated_close_date is sent as data.estimated_close_date.
customized_win_likelihood is sent as data.customized_win_likelihood.
loss_reason_id is sent as data.loss_reason_id.
tags is sent as data.tags.
custom_fields is sent as data.custom_fields.

deal.delete
DELETE https://api.getbase.com/v2/deals/{id}
Required fields: id.

note.create
POST https://api.getbase.com/v2/notes
Required fields: none.
Body fields: resource_type, resource_id, content, is_important, tags, type.
resource_type is sent as data.resource_type.
resource_id is sent as data.resource_id.
content is sent as data.content.
is_important is sent as data.is_important.
tags is sent as data.tags.
type is sent as data.type.

task.create
POST https://api.getbase.com/v2/tasks
Required fields: none.
Body fields: content, due_date, owner_id, resource_type, resource_id, completed, remind_at.
content is sent as data.content.
due_date is sent as data.due_date.
owner_id is sent as data.owner_id.
resource_type is sent as data.resource_type.
resource_id is sent as data.resource_id.
completed is sent as data.completed.
remind_at is sent as data.remind_at.

task.get
GET https://api.getbase.com/v2/tasks/{id}
Required fields: id.

pipeline.list
GET https://api.getbase.com/v2/pipelines
Required fields: none.

stage.list
GET https://api.getbase.com/v2/stages
Required fields: none.
Query fields: pipeline_id, page, per_page.

trigger.listen
This operation waits for an incoming webhook. It does not call the vendor when the workflow reaches the node.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.
Create/update take first_name, last_name, organization_name, name, email, phone, contact_id, value, content, resource_type, and similar values (nested as fields under data).

operation
Optional. Text. Overrides config operation when non-blank.
Allowed values:
lead.create (Lead Create)
lead.get (Lead Get)
lead.list (Lead List)
lead.update (Lead Update)
contact.create (Contact Create)
contact.get (Contact Get)
contact.list (Contact List)
contact.update (Contact Update)
deal.create (Deal Create)
deal.get (Deal Get)
deal.list (Deal List)
deal.update (Deal Update)
deal.delete (Deal Delete)
note.create (Note Create)
task.create (Task Create)
task.get (Task Get)
pipeline.list (Pipeline List)
stage.list (Stage List)
trigger.listen (Listen (Incoming))

id
Optional. Text. Record id for get/update/delete path {id}.
Allowed values: text. Leave it empty to omit it.
Required when the operation is lead.get, lead.update, contact.get, contact.update, deal.get, deal.update, deal.delete, or task.get.

page
Optional. A number. List page. Starts at 1.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on lead.list as query, contact.list as query, deal.list as query, stage.list as query.

per_page
Optional. A number. List page size. Default 25; max 100.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on lead.list as query, contact.list as query, deal.list as query, stage.list as query.

sort_by
Optional. Text. List sort field. Append:desc for descending.
Allowed values: text. Leave it empty to omit it.
Also sent on lead.list as query, contact.list as query, deal.list as query.

ids
Optional. Text. Comma-separated ids filter.
Allowed values: text. Leave it empty to omit it.
Also sent on lead.list as query, contact.list as query, deal.list as query.

owner_id
Optional. Text. Owner user id. List filter on lead/contact/deal.list; also create/update body (data.owner_id). Example: 1.
Allowed values: text. Leave it empty to omit it.
Also sent on:
lead.create as body
lead.list as query
lead.update as body
contact.create as body
contact.list as query
contact.update as body
deal.create as body
deal.list as query
deal.update as body
task.create as body

email
Optional. Text. List filter on lead.list / contact.list; also lead/contact create/update body (data.email). PII, do not log. Example: mark@designservices.com.
Allowed values: text. Leave it empty to omit it.
Also sent on lead.create as body, lead.list as query, lead.update as body, contact.create as body, contact.list as query, contact.update as body.

status
Optional. Text. Lead status. lead.list filter and lead.create/update body (data.status). Example: Unqualified.
Allowed values: text. Leave it empty to omit it.
Also sent on lead.create as body, lead.list as query, lead.update as body.

stage_id
Optional. Text. Deal stage id. deal.list filter and deal.create/update body (data.stage_id). Example: 1.
Allowed values: text. Leave it empty to omit it.
Also sent on deal.create as body, deal.list as query, deal.update as body.

pipeline_id
Optional. Text. stage.list pipeline filter.
Allowed values: text. Leave it empty to omit it.
Also sent on stage.list as query.

first_name
Optional. Text. Given name. lead.create/update (individual); contact.create/update when is_organization=false. Example: Mark.
Allowed values: text. Leave it empty to omit it.
Also sent on lead.create as body, lead.update as body, contact.create as body, contact.update as body.

last_name
Optional. Text. Family name. Required on lead.create when organization_name is empty; required on contact.create when is_organization=false. Example: Johnson.
Allowed values: text. Leave it empty to omit it.
Also sent on lead.create as body, lead.update as body, contact.create as body, contact.update as body.

organization_name
Optional. Text. Organization name. Required on lead.create when last_name is empty. Example: Design Services Company.
Allowed values: text. Leave it empty to omit it.
Also sent on lead.create as body, lead.update as body.

name
Optional. Text. Contact organization name (contact.create when is_organization=true) or deal name (deal.create required). Example: Website Redesign. Nested as data.name.
Allowed values: text. Leave it empty to omit it.
Also sent on contact.create as body, contact.update as body, deal.create as body, deal.update as body.

phone
Optional. Text. lead/contact create/update. PII, do not log. Example: from 508 to 778-6516.
Allowed values: text. Leave it empty to omit it.
Also sent on lead.create as body, lead.update as body, contact.create as body, contact.update as body.

mobile
Optional. Text. Mobile phone. lead/contact create/update. Example: from 508 to 778-6516.
Allowed values: text. Leave it empty to omit it.
Also sent on lead.create as body, lead.update as body, contact.create as body, contact.update as body.

fax
Optional. Text. lead/contact create/update. Example: +from 44 to 208-1234567. Nested as data.fax.
Allowed values: text. Leave it empty to omit it.
Also sent on lead.create as body, lead.update as body, contact.create as body, contact.update as body.

title
Optional. Text. Job title. lead/contact create/update. Example: CEO.
Allowed values: text. Leave it empty to omit it.
Also sent on lead.create as body, lead.update as body, contact.create as body, contact.update as body.

description
Optional. Text. lead/contact create/update. Example: I know him via Tom. Nested as data.description.
Allowed values: text. Leave it empty to omit it.
Also sent on lead.create as body, lead.update as body, contact.create as body, contact.update as body.

industry
Optional. Text. Industry. lead/contact create/update. Example: Design Services.
Allowed values: text. Leave it empty to omit it.
Also sent on lead.create as body, lead.update as body, contact.create as body, contact.update as body.

website
Optional. Text. Website. lead/contact create/update. Example: designservices.com.
Allowed values: text. Leave it empty to omit it.
Also sent on lead.create as body, lead.update as body, contact.create as body, contact.update as body.

twitter
Optional. Text. Twitter handle. lead/contact create/update. Example: mjohnson.
Allowed values: text. Leave it empty to omit it.
Also sent on lead.create as body, lead.update as body, contact.create as body, contact.update as body.

facebook
Optional. Text. Facebook handle. lead/contact create/update. Nested as data.facebook.
Allowed values: text. Leave it empty to omit it.
Also sent on lead.create as body, lead.update as body, contact.create as body, contact.update as body.

linkedin
Optional. Text. LinkedIn handle. lead/contact create/update. Nested as data.linkedin.
Allowed values: text. Leave it empty to omit it.
Also sent on lead.create as body, lead.update as body, contact.create as body, contact.update as body.

skype
Optional. Text. Skype handle. lead/contact create/update. Nested as data.skype.
Allowed values: text. Leave it empty to omit it.
Also sent on lead.create as body, lead.update as body, contact.create as body, contact.update as body.

source_id
Optional. A number. Source id. lead/deal create/update. Example: 10.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on lead.create as body, lead.update as body, deal.create as body, deal.update as body.

address
Optional. An object. Address {line1,city,postal_code,state,country}. lead/contact create/update. Nested as data.address.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on lead.create as body, lead.update as body, contact.create as body, contact.update as body.

tags
Optional. A list. Tag names. JSON array of strings. lead/contact/deal/note create/update.
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Also sent on lead.create as body, lead.update as body, contact.create as body, contact.update as body, deal.create as body, deal.update as body, note.create as body.

custom_fields
Optional. An object. Custom field map. lead/contact/deal create/update. Example: {"known_via":"tom"}.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on lead.create as body, lead.update as body, contact.create as body, contact.update as body, deal.create as body, deal.update as body.

is_organization
Optional. Yes or no. contact.create only. true = organization (requires name); false = individual (requires last_name). Cannot change later.
Allowed values: yes or no.
Stored default: no.
Also sent on contact.create as body, contact.update as body.

parent_organization_id
Optional. A number. Parent organization contact id. contact.create/update when is_organization=true. Nested as data.parent_organization_id.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on contact.create as body, contact.update as body.

customer_status
Optional. Text. contact.create/update. Example: none or current. Nested as data.customer_status.
Allowed values: text. Leave it empty to omit it.
Also sent on contact.create as body, contact.update as body.

prospect_status
Optional. Text. contact.create/update. Example: none or current. Nested as data.prospect_status.
Allowed values: text. Leave it empty to omit it.
Also sent on contact.create as body, contact.update as body.

contact_id
Optional. A number. Deal contact id. Required on deal.create. Example: 1.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on deal.create as body, deal.update as body.

value
Optional. A number. Deal value. Prefer two decimal places. deal.create/update.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on deal.create as body, deal.update as body.

currency
Optional. Text. ISO 4217 currency for deal.create/update. Default account currency. Example: USD.
Allowed values: text. Leave it empty to omit it.
Also sent on deal.create as body, deal.update as body.

hot
Optional. Yes or no. Deal hot flag. deal.create/update. Nested as data.hot.
Allowed values: yes or no.
Stored default: no.
Also sent on deal.create as body, deal.update as body.

estimated_close_date
Optional. Text. Deal estimated close date YYYY-MM-DD. deal.create/update. Example: 2024-12-31.
Allowed values: text. Leave it empty to omit it.
Also sent on deal.create as body, deal.update as body.

customized_win_likelihood
Optional. A number. Deal win likelihood 0-100. deal.create/update. Nested as data.customized_win_likelihood.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on deal.create as body, deal.update as body.

loss_reason_id
Optional. A number. Deal loss reason id. deal.create/update. Nested as data.loss_reason_id.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on deal.create as body, deal.update as body.

resource_type
Optional. Text. note.create / task.create attachment. Example: lead. Nested as data.resource_type.
Allowed values: lead, contact, or deal.
Also sent on note.create as body, task.create as body.

resource_id
Optional. A number. Id of the lead/contact/deal the note or task attaches to. Required on note.create. Example: 1.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on note.create as body, task.create as body.

content
Optional. Text. Note or task text. Required on note.create and task.create. Example: Contact Tom.
Allowed values: text. Leave it empty to omit it.
Also sent on note.create as body, task.create as body.

is_important
Optional. Yes or no. Star the note. note.create. Nested as data.is_important.
Allowed values: yes or no.
Stored default: no.
Also sent on note.create as body.

type
Optional. Text. Note permission type. note.create. Example: regular.
Allowed values: regular or restricted.
Also sent on note.create as body.

due_date
Optional. Text. Task due datetime UTC ISO8601. task.create. Example: 2014-09-27T16:32:56Z.
Allowed values: text. Leave it empty to omit it.
Also sent on task.create as body.

remind_at
Optional. Text. Task reminder datetime UTC ISO8601; must be before due_date. task.create. Nested as data.remind_at.
Allowed values: text. Leave it empty to omit it.
Also sent on task.create as body.

completed
Optional. Yes or no. Task completed flag. task.create. Nested as data.completed.
Allowed values: yes or no.
Stored default: no.
Also sent on task.create as body.

Output port: output

This port is required. You receive one object when the call succeeds.
Success: status=ok, http_status, data (provider JSON).
Inbound webhook events (:listen) emit normalized event data on output.

status
Returned when the call succeeds. Text. The node passes this value through.
Allowed values: ok' on HTTP 2xx.

http_status
Returned when the call succeeds. A number. Upstream status code.
Allowed values: a number.

data
Returned when the call succeeds. An object. Provider JSON. May contain PII, never log values.
Allowed values: an object.

Settings

Operation
Required. A choice. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values:
lead.create (Lead Create)
lead.get (Lead Get)
lead.list (Lead List)
lead.update (Lead Update)
contact.create (Contact Create)
contact.get (Contact Get)
contact.list (Contact List)
contact.update (Contact Update)
deal.create (Deal Create)
deal.get (Deal Get)
deal.list (Deal List)
deal.update (Deal Update)
deal.delete (Deal Delete)
note.create (Note Create)
task.create (Task Create)
task.get (Task Get)
pipeline.list (Pipeline List)
stage.list (Stage List)
trigger.listen (Listen (Incoming))
Default: lead.list.
Choosing trigger.listen waits for an incoming webhook and does not use the input port.

Access token
Required. Secret text. Sell OAuth access token or dashboard personal token (StudioQuack secret). Sent as Authorization: Bearer. Separate OAuth app from Zendesk Support. Never log or place on INPUT.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Twitter
Optional. Text. Twitter handle. lead/contact create/update. Example: mjohnson. Nested as data.twitter.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Skype
Optional. Text. Skype handle. lead/contact create/update. Nested as data.skype.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Address
Optional. An object. Address {line1,city,postal_code,state,country}. lead/contact create/update. Nested as data.address.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Industry
Optional. Text. Industry. lead/contact create/update. Example: Design Services. Nested as data.industry.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Website
Optional. Text. Website. lead/contact create/update. Example: designservices.com. Nested as data.website.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Phone
Optional. Text. lead/contact create/update. PII, do not log. Example: from 508 to 778-6516. Nested as data.phone.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Last Name
Optional. Text. Family name. Required on lead.create when organization_name is empty; required on contact.create when is_organization=false. Example: Johnson. Nested as data.last_name.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Custom Fields
Optional. An object. Custom field map. lead/contact/deal create/update. Example: {"known_via":"tom"}. Nested as data.custom_fields.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Organization Name
Optional. Text. Organization name. Required on lead.create when last_name is empty. Example: Design Services Company. Nested as data.organization_name.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Source ID
Optional. A number. Source id. lead/deal create/update. Example: 10. Nested as data.source_id.
Allowed values: a number.
Default: empty.

Linkedin
Optional. Text. LinkedIn handle. lead/contact create/update. Nested as data.linkedin.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Owner ID
Optional. Text. Owner user id. List filter on lead/contact/deal.list; also create/update body (data.owner_id). Example: 1.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Tags
Optional. A list. Tag names. JSON array of strings. lead/contact/deal/note create/update. Example: ["important"].
Allowed values: text, unless the description above names a tighter set.
Default: empty.

First Name
Optional. Text. Given name. lead.create/update (individual); contact.create/update when is_organization=false. Example: Mark. Nested as data.first_name.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Mobile
Optional. Text. Mobile phone. lead/contact create/update. Example: from 508 to 778-6516. Nested as data.mobile.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Status
Optional. Text. Lead status. lead.list filter and lead.create/update body (data.status). Example: Unqualified.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Title
Optional. Text. Job title. lead/contact create/update. Example: CEO. Nested as data.title.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Facebook
Optional. Text. Facebook handle. lead/contact create/update. Nested as data.facebook.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Description
Optional. Text. lead/contact create/update. Example: I know him via Tom. Nested as data.description.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Email
Optional. Text. List filter on lead.list / contact.list; also lead/contact create/update body (data.email). PII, do not log. Example: mark@designservices.com.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Fax
Optional. Text. lead/contact create/update. Example: +from 44 to 208-1234567. Nested as data.fax.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

ID
Optional. Text. Record id for get/update/delete path {id}.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Page
Optional. A number. List page. Starts at 1.
Allowed values: a number.
Default: empty.

Per Page
Optional. A number. List page size. Default 25; max 100.
Allowed values: a number.
Default: empty.

Sort By
Optional. Text. List sort field. Append:desc for descending.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Ids
Optional. Text. Comma-separated ids filter.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Prospect Status
Optional. Text. contact.create/update. Example: none or current. Nested as data.prospect_status.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Name
Optional. Text. Contact organization name (contact.create when is_organization=true) or deal name (deal.create required). Example: Website Redesign. Nested as data.name.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Parent Organization ID
Optional. A number. Parent organization contact id. contact.create/update when is_organization=true. Nested as data.parent_organization_id.
Allowed values: a number.
Default: empty.

Is Organization
Optional. Yes or no. contact.create only. true = organization (requires name); false = individual (requires last_name). Cannot change later. Nested as data.is_organization.
Allowed values: yes or no.
Default: empty.

Customer Status
Optional. Text. contact.create/update. Example: none or current. Nested as data.customer_status.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Currency
Optional. Text. ISO 4217 currency for deal.create/update. Default account currency. Example: USD. Nested as data.currency.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Stage ID
Optional. Text. Deal stage id. deal.list filter and deal.create/update body (data.stage_id). Example: 1.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Contact ID
Optional. A number. Deal contact id. Required on deal.create. Example: 1. Nested as data.contact_id.
Allowed values: a number.
Default: empty.

Customized Win Likelihood
Optional. A number. Deal win likelihood 0-100. deal.create/update. Nested as data.customized_win_likelihood.
Allowed values: a number.
Default: empty.

Hot
Optional. Yes or no. Deal hot flag. deal.create/update. Nested as data.hot.
Allowed values: yes or no.
Default: empty.

Loss Reason ID
Optional. A number. Deal loss reason id. deal.create/update. Nested as data.loss_reason_id.
Allowed values: a number.
Default: empty.

Estimated Close Date
Optional. Text. Deal estimated close date YYYY-MM-DD. deal.create/update. Example: 2024-12-31. Nested as data.estimated_close_date.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Value
Optional. A number. Deal value. Prefer two decimal places. deal.create/update. Example: 1000.
Allowed values: a number.
Default: empty.

Content
Optional. Text. Note or task text. Required on note.create and task.create. Example: Contact Tom. Nested as data.content.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Is Important
Optional. Yes or no. Star the note. note.create. Nested as data.is_important.
Allowed values: yes or no.
Default: empty.

Resource Type
Optional. Text. note.create / task.create attachment. Example: lead. Nested as data.resource_type.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Resource ID
Optional. A number. Id of the lead/contact/deal the note or task attaches to. Required on note.create. Example: 1. Nested as data.resource_id.
Allowed values: a number.
Default: empty.

Type
Optional. Text. Note permission type. note.create. Example: regular. Nested as data.type.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Due Date
Optional. Text. Task due datetime UTC ISO8601. task.create. Example: 2014-09-27T16:32:56Z. Nested as data.due_date.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Completed
Optional. Yes or no. Task completed flag. task.create. Nested as data.completed.
Allowed values: yes or no.
Default: empty.

Remind At
Optional. Text. Task reminder datetime UTC ISO8601; must be before due_date. task.create. Nested as data.remind_at.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Pipeline ID
Optional. Text. stage.list pipeline filter.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Timeout (seconds)
Optional. A number. Stored name: timeout_seconds. Per-request HTTP timeout. Positive number; <=0 → 25. Keep below the daemon invoke budget.
Allowed values: a number.
Default: 25.

Webhook Key
Optional. A webhook key. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values: a webhook key from this environment.
Default: empty.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
