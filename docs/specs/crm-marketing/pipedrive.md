PIPEDRIVE

What this node is for

Official Pipedrive REST: v2 for deals/persons/orgs/activities/products/search (v1 twins
of those are out of support since 2026-08-01). v1 remains the official surface for
notes, files, and leads (no v2). Auth: OAuth Bearer access_token minted outside this
node. Inbound webhooks require OAuth scope webhooks:full.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the Access token on the Authorization header, with the prefix Bearer.

Calls go to https://api.pipedrive.com.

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

Operations

activity.create
Create activity. The node calls POST https://api.pipedrive.com/api/v2/activities. The
body also includes subject, type, owner_id, deal_id, lead_id, org_id, project_id,
due_date, due_time, duration, busy, done, location, participants, attendees,
public_description, priority, outcome, note, and fields when those values are set.
Placement: fields is placed at the root of the JSON body.

activity.get
Get. The node calls GET https://api.pipedrive.com/api/v2/activities/{id}. Text in braces
is filled from the setting or the input field with that name. Required: id.

activity.list
List. The node calls GET https://api.pipedrive.com/api/v2/activities. The query string
includes limit, cursor, deal_id, filter_id, owner_id, person_id, org_id, lead_id, done,
sort_by, and sort_direction.

activity.update
Update. The node calls PATCH https://api.pipedrive.com/api/v2/activities/{id}. Text in
braces is filled from the setting or the input field with that name. Required: id. The
body also includes subject, type, owner_id, deal_id, lead_id, org_id, project_id,
due_date, due_time, duration, busy, done, location, participants, attendees,
public_description, priority, outcome, note, and fields when those values are set.
Placement: fields is placed at the root of the JSON body.

activity.delete
Delete. The node calls DELETE https://api.pipedrive.com/api/v2/activities/{id}. Text in
braces is filled from the setting or the input field with that name. Required: id.

deal.create
Create deal. The node calls POST https://api.pipedrive.com/api/v2/deals. Required:
title. The body also includes owner_id, person_id, org_id, pipeline_id, stage_id, value,
currency, status, probability, lost_reason, visible_to, expected_close_date, label_ids,
custom_fields, and fields when those values are set. Placement: fields is placed at the
root of the JSON body.

deal.get
Get. The node calls GET https://api.pipedrive.com/api/v2/deals/{id}. Text in braces is
filled from the setting or the input field with that name. Required: id.

deal.list
List. The node calls GET https://api.pipedrive.com/api/v2/deals. The query string
includes limit, cursor, filter_id, owner_id, person_id, org_id, status, sort_by, and
sort_direction.

deal.search
Search. The node calls GET https://api.pipedrive.com/api/v2/deals/search. Required:
term. The query string includes term, limit, cursor, person_id, and org_id.

deal.update
Update. The node calls PATCH https://api.pipedrive.com/api/v2/deals/{id}. Text in braces
is filled from the setting or the input field with that name. Required: id. The body
also includes title, owner_id, person_id, org_id, pipeline_id, stage_id, value,
currency, status, probability, lost_reason, visible_to, expected_close_date, label_ids,
custom_fields, and fields when those values are set. Placement: fields is placed at the
root of the JSON body.

deal.delete
Delete. The node calls DELETE https://api.pipedrive.com/api/v2/deals/{id}. Text in
braces is filled from the setting or the input field with that name. Required: id.

deal.duplicate
Duplicate (v1 only, no v2 equivalent as of 2026-08; Pipedrive staff: keep v1 until v2
ships). The node calls POST https://api.pipedrive.com/api/v2/deals/{id}/duplicate. Text
in braces is filled from the setting or the input field with that name. Required: id.

deal.activity.list
Activities for a deal. The node calls GET https://api.pipedrive.com/api/v2/activities.
Required: deal_id. The query string includes deal_id, limit, and cursor.

dealProduct.add
Attach product. The node calls POST
https://api.pipedrive.com/api/v2/deals/{id}/products. Text in braces is filled from the
setting or the input field with that name. Required: id and product_id. The body also
includes item_price, quantity, discount, comments, and tax when those values are set.

dealProduct.list
List deal products. The node calls GET
https://api.pipedrive.com/api/v2/deals/{id}/products. Text in braces is filled from the
setting or the input field with that name. Required: id.

dealProduct.update
Update. The node calls PATCH
https://api.pipedrive.com/api/v2/deals/{id}/products/{product_attachment_id}. Text in
braces is filled from the setting or the input field with that name. Required: id and
product_attachment_id. The body also includes item_price, quantity, discount, and
comments when those values are set.

dealProduct.remove
Remove. The node calls DELETE
https://api.pipedrive.com/api/v2/deals/{id}/products/{product_attachment_id}. Text in
braces is filled from the setting or the input field with that name. Required: id and
product_attachment_id.

person.create
Create person. The node calls POST https://api.pipedrive.com/api/v2/persons. Required:
name. The body also includes owner_id, org_id, emails, phones, visible_to, label_ids,
marketing_status, custom_fields, and fields when those values are set. Placement: fields
is placed at the root of the JSON body.

person.get
Get. The node calls GET https://api.pipedrive.com/api/v2/persons/{id}. Text in braces is
filled from the setting or the input field with that name. Required: id.

person.list
List. The node calls GET https://api.pipedrive.com/api/v2/persons. The query string
includes limit, cursor, filter_id, owner_id, org_id, sort_by, and sort_direction.

person.search
Search. The node calls GET https://api.pipedrive.com/api/v2/persons/search. Required:
term. The query string includes term, limit, and cursor.

person.update
Update. The node calls PATCH https://api.pipedrive.com/api/v2/persons/{id}. Text in
braces is filled from the setting or the input field with that name. Required: id. The
body also includes name, owner_id, org_id, emails, phones, visible_to, label_ids,
marketing_status, custom_fields, and fields when those values are set. Placement: fields
is placed at the root of the JSON body.

person.delete
Delete. The node calls DELETE https://api.pipedrive.com/api/v2/persons/{id}. Text in
braces is filled from the setting or the input field with that name. Required: id.

org.create
Create org. The node calls POST https://api.pipedrive.com/api/v2/organizations.
Required: name. The body also includes owner_id, visible_to, label_ids, address,
website, linkedin, industry, annual_revenue, employee_count, custom_fields, and fields
when those values are set. Placement: fields is placed at the root of the JSON body.

org.get
Get. The node calls GET https://api.pipedrive.com/api/v2/organizations/{id}. Text in
braces is filled from the setting or the input field with that name. Required: id.

org.list
List. The node calls GET https://api.pipedrive.com/api/v2/organizations. The query
string includes limit, cursor, filter_id, owner_id, sort_by, and sort_direction.

org.search
Search. The node calls GET https://api.pipedrive.com/api/v2/organizations/search.
Required: term. The query string includes term, limit, and cursor.

org.update
Update. The node calls PATCH https://api.pipedrive.com/api/v2/organizations/{id}. Text
in braces is filled from the setting or the input field with that name. Required: id.
The body also includes name, owner_id, visible_to, label_ids, address, website,
linkedin, industry, annual_revenue, employee_count, custom_fields, and fields when those
values are set. Placement: fields is placed at the root of the JSON body.

org.delete
Delete. The node calls DELETE https://api.pipedrive.com/api/v2/organizations/{id}. Text
in braces is filled from the setting or the input field with that name. Required: id.

lead.create
Leads Inbox (v1). The node calls POST https://api.pipedrive.com/api/v1/leads. Required:
title. The body also includes owner_id, label_ids, person_id, organization_id, value,
expected_close_date, visible_to, was_seen, origin_id, channel, channel_id, and fields
when those values are set. Placement: fields is placed at the root of the JSON body.

lead.get
Get. The node calls GET https://api.pipedrive.com/api/v1/leads/{id}. Text in braces is
filled from the setting or the input field with that name. Required: id.

lead.list
List. The node calls GET https://api.pipedrive.com/api/v1/leads. The query string
includes limit, start, and owner_id.

lead.update
Update lead (v1 PATCH). The node calls PATCH
https://api.pipedrive.com/api/v1/leads/{id}. Text in braces is filled from the setting
or the input field with that name. Required: id. The body also includes title, owner_id,
label_ids, person_id, organization_id, value, expected_close_date, visible_to, was_seen,
origin_id, channel, channel_id, and fields when those values are set. Placement: fields
is placed at the root of the JSON body.

lead.delete
Delete. The node calls DELETE https://api.pipedrive.com/api/v1/leads/{id}. Text in
braces is filled from the setting or the input field with that name. Required: id.

note.create
Notes remain v1. The node calls POST https://api.pipedrive.com/api/v1/notes. Required:
content. The body also includes deal_id, person_id, org_id, lead_id, project_id,
task_id, user_id, pinned_to_deal_flag, pinned_to_person_flag,
pinned_to_organization_flag, pinned_to_lead_flag, and fields when those values are set.
Placement: fields is placed at the root of the JSON body.

note.get
Get. The node calls GET https://api.pipedrive.com/api/v1/notes/{id}. Text in braces is
filled from the setting or the input field with that name. Required: id.

note.list
List. The node calls GET https://api.pipedrive.com/api/v1/notes. The query string
includes limit, start, deal_id, person_id, org_id, and lead_id.

note.update
Update. The node calls PUT https://api.pipedrive.com/api/v1/notes/{id}. Text in braces
is filled from the setting or the input field with that name. Required: id. The body
also includes content, deal_id, person_id, org_id, lead_id, project_id, task_id,
user_id, pinned_to_deal_flag, pinned_to_person_flag, pinned_to_organization_flag,
pinned_to_lead_flag, and fields when those values are set. Placement: fields is placed
at the root of the JSON body.

note.delete
Delete. The node calls DELETE https://api.pipedrive.com/api/v1/notes/{id}. Text in
braces is filled from the setting or the input field with that name. Required: id.

file.create
Multipart; input type file. The node calls POST https://api.pipedrive.com/api/v1/files.
Required: file. The body also includes deal_id, person_id, org_id, and activity_id when
those values are set. The body is form fields.

file.get
Metadata. The node calls GET https://api.pipedrive.com/api/v1/files/{id}. Text in braces
is filled from the setting or the input field with that name. Required: id.

file.download
Bytes to platform file ref. The node calls GET
https://api.pipedrive.com/api/v1/files/{id}/download. Text in braces is filled from the
setting or the input field with that name. Required: id.

file.delete
Delete. The node calls DELETE https://api.pipedrive.com/api/v1/files/{id}. Text in
braces is filled from the setting or the input field with that name. Required: id.

product.list
Products. The node calls GET https://api.pipedrive.com/api/v2/products. The query string
includes limit and cursor.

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
Allowed values: activity.create (Activity Create), activity.get (Activity Get),
activity.list (Activity List), activity.update (Activity Update), activity.delete
(Activity Delete), deal.create (Deal Create), deal.get (Deal Get), deal.list (Deal
List), deal.search (Deal Search), deal.update (Deal Update), deal.delete (Deal Delete),
deal.duplicate (Deal Duplicate), deal.activity.list (Deal Activity List),
dealProduct.add (DealProduct Add), dealProduct.list (DealProduct List),
dealProduct.update (DealProduct Update), dealProduct.remove (DealProduct Remove),
person.create (Person Create), person.get (Person Get), person.list (Person List),
person.search (Person Search), person.update (Person Update), person.delete (Person
Delete), org.create (Org Create), org.get (Org Get), org.list (Org List), org.search
(Org Search), org.update (Org Update), org.delete (Org Delete), lead.create (Lead
Create), lead.get (Lead Get), lead.list (Lead List), lead.update (Lead Update),
lead.delete (Lead Delete), note.create (Note Create), note.get (Note Get), note.list
(Note List), note.update (Note Update), note.delete (Note Delete), file.create (File
Create), file.get (File Get), file.download (File Download), file.delete (File Delete),
product.list (Product List), trigger.listen (Listen (Incoming)). Default is
activity.create.

id
Entity id for get/update/delete and deal-scoped product/file paths. Required for
activity.get, activity.update, activity.delete, deal.get, deal.update, deal.delete,
deal.duplicate, dealProduct.add, dealProduct.list, dealProduct.update,
dealProduct.remove, person.get, person.update, person.delete, org.get, org.update,
org.delete, lead.get, lead.update, lead.delete, note.get, note.update, note.delete,
file.get, file.download, and file.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

fields
Escape hatch: custom-field hashes merged at the JSON root (bodyMap $) on
activity/deal/person/org/lead/note create and update. Named keys (title, name,.) win on
conflict. Official v2 custom fields belong in custom_fields. Example:
{"hash40":"value"}. Used by 12 operations, including activity.create, activity.update,
deal.create, and deal.update. On activity.create the node places it at the root of the
JSON body. On activity.update the node places it at the root of the JSON body. On
deal.create the node places it at the root of the JSON body.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

subject
Activity subject for activity.create and activity.update. Example: Follow-up call. Used
when the operation is activity.create and activity.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

type
Activity type key for activity.create/update. Custom types allowed. Example: call. Used
when the operation is activity.create and activity.update.
Optional. The value is text.
Allowed values: common: call, meeting, task, deadline, email, lunch. Leave it empty to
omit it.

title
Deal or lead title. Required on deal.create and lead.create. Example: Q4 renewal.
Required for deal.create and lead.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

name
Person or organization name. Required on person.create and org.create. Example: Ada
Lovelace. Required for person.create and org.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

content
Note HTML for note.create (required) and note.update. Example: Intro call notes.
Required for note.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

owner_id
Owner user id for create/update of activity, deal, person, org, lead; also list filters.
Example: 1. Used by 15 operations, including activity.create, activity.list,
activity.update, and deal.create.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

lead_id
Lead uuid. activity.create/update and note.create/update body; activity.list and
note.list filter. Example: 1d2f3e4a-. Used when the operation is activity.create,
activity.list, activity.update, note.create, note.list, and note.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

project_id
Project id on activity.create/update and note.create/update. Example: 9. Used when the
operation is activity.create, activity.update, note.create, and note.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

task_id
Task id on note.create/update. Example: 3. Used when the operation is note.create and
note.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

user_id
Note author user id (admin only) on note.create/update. Example: 1. Used when the
operation is note.create and note.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

pipeline_id
Deal pipeline id for deal.create/update. Example: 1. Used when the operation is
deal.create and deal.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

stage_id
Deal stage id for deal.create/update. Example: 2. Used when the operation is deal.create
and deal.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

value
Deal monetary value (number) on deal.create/update, or lead value object {amount,
currency} on lead.create/update. Example deal: 15000. Example lead: {"amount":15000,
"currency":"USD"}. Used when the operation is deal.create, deal.update, lead.create, and
lead.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

currency
ISO 4217 currency for deal.create/update when value is a number. Example: USD. Used when
the operation is deal.create and deal.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

status
Deal status for deal.create/update and deal.list filter. Example: open. Used when the
operation is deal.create, deal.list, and deal.update.
Optional. The value is text.
Allowed values: open, won, lost, deleted. Leave it empty to omit it.

probability
Deal win probability 0, 100 on deal.create/update. Example: 40. Used when the operation
is deal.create and deal.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

lost_reason
Reason when deal status is lost. deal.create/update. Example: Budget. Used when the
operation is deal.create and deal.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

visible_to
Visibility. v2 deals/persons/orgs: integer 1, 3, 5, 7. v1 leads: string "1", "3", "5",
"7". 1=owner, 3=group, 7=entire company. Example: 3. Used by 8 operations, including
deal.create, deal.update, person.create, and person.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

expected_close_date
Expected close date YYYY-MM-DD for deal.create/update and lead.create/update. Example:
2026-12-31. Used when the operation is deal.create, deal.update, lead.create, and
lead.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

label_ids
Label ids for deal/person/org/lead create and update. JSON array of integers (or
lead-label uuids). Example: [1, 2]. Used by 8 operations, including deal.create,
deal.update, person.create, and person.update.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

custom_fields
Official v2 custom-field map keyed by 40-char hash. deal/person/org create and update.
Clear with null (not []). Example: {"0123.abcd":"Enterprise"}. Used when the operation
is deal.create, deal.update, person.create, person.update, org.create, and org.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

emails
Person emails for person.create/update. [{value, primary, label}]. label: work, home,
mobile, other. Example: [{"value":"ada@example.com", "primary":true, "label":"work"}].
Used when the operation is person.create and person.update.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

phones
Person phones for person.create/update. [{value, primary, label}]. Example:
[{"value":"+1-202-555-0100", "primary":true, "label":"work"}]. Used when the operation
is person.create and person.update.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

marketing_status
Person marketing status when Campaigns is enabled. person.create/update. Example:
subscribed. Used when the operation is person.create and person.update.
Optional. The value is text.
Allowed values: no_consent, unsubscribed, subscribed, archived. Leave it empty to omit
it.

organization_id
Lead organization id (v1 name; not org_id) for lead.create/update. Required on create
unless person_id is set. Example: 45. Used when the operation is lead.create and
lead.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

was_seen
Whether the lead was seen in the UI. lead.create/update. Example: false. Used when the
operation is lead.create and lead.update.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

origin_id
Optional origin discriminator for lead.create/update. Example: inbound-form. Used when
the operation is lead.create and lead.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

channel
Marketing channel id from deal fields. lead.create/update. Example: 1. Used when the
operation is lead.create and lead.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

channel_id
Optional channel discriminator. lead.create/update. Example: newsletter-oct. Used when
the operation is lead.create and lead.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

due_date
Activity due date YYYY-MM-DD. activity.create/update. Example: 2026-11-04. Used when the
operation is activity.create and activity.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

due_time
Activity due time HH:MM (24h). activity.create/update. Example: 14:30. Used when the
operation is activity.create and activity.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

duration
Activity duration HH:MM. activity.create/update. Example: 01:00. Used when the operation
is activity.create and activity.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

busy
Mark assignee busy on the calendar. activity.create/update. Example: true. Used when the
operation is activity.create and activity.update.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

done
Activity done flag; also activity.list filter. Example: false. Used when the operation
is activity.create, activity.list, and activity.update.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

location
Activity location {value, country, locality,.}. activity.create/update. Example:
{"value":"1 Market St, San Francisco"}. Used when the operation is activity.create and
activity.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

participants
Activity participants. Use [{person_id, primary:true}] to link a person (v2 does not
accept person_id on the activity). activity.create/update. Example: [{"person_id":123,
"primary":true}]. Used when the operation is activity.create and activity.update.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

attendees
Activity attendees [{email, name, status, is_organizer, person_id, user_id}].
activity.create/update. Used when the operation is activity.create and activity.update.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

public_description
Public activity description. activity.create/update. Used when the operation is
activity.create and activity.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

priority
Activity priority id from activity fields. activity.create/update. Example: 1. Used when
the operation is activity.create and activity.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

outcome
Activity outcome id from activity fields. activity.create/update. Example: 2. Used when
the operation is activity.create and activity.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

note
Activity note (not the Notes API). activity.create/update. Example: Asked for a
proposal. Used when the operation is activity.create and activity.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

address
Organization address {value, country, locality, postal_code,.}. org.create/update.
Example: {"value":"1 Market St"}. Used when the operation is org.create and org.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

website
Organization website. org.create/update. Example: https://example.com. Used when the
operation is org.create and org.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

linkedin
Organization LinkedIn URL. org.create/update. Used when the operation is org.create and
org.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

industry
Organization industry id. org.create/update. Example: 1. Used when the operation is
org.create and org.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

annual_revenue
Organization annual revenue. org.create/update. Example: 5000000. Used when the
operation is org.create and org.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

employee_count
Organization employee count. org.create/update. Example: 120. Used when the operation is
org.create and org.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

pinned_to_deal_flag
Pin note to deal. 0 or 1. note.create/update. Requires deal_id. Used when the operation
is note.create and note.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

pinned_to_person_flag
Pin note to person. 0 or 1. note.create/update. Requires person_id. Used when the
operation is note.create and note.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

pinned_to_organization_flag
Pin note to org. 0 or 1. note.create/update. Requires org_id. Used when the operation is
note.create and note.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

pinned_to_lead_flag
Pin note to lead. 0 or 1. note.create/update. Requires lead_id. Used when the operation
is note.create and note.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

filter_id
Saved filter id for activity/deal/person/org list. Example: 12. Used when the operation
is activity.list, deal.list, person.list, and org.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

sort_by
List sort field. Activities: id, update_time, add_time, due_date. Deals/persons/orgs:
id, update_time, add_time. Example: update_time. Used when the operation is
activity.list, deal.list, person.list, and org.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

sort_direction
List sort direction. Example: desc. Used when the operation is activity.list, deal.list,
person.list, and org.list.
Optional. The value is text.
Allowed values: asc, desc. Leave it empty to omit it.

start
v1 pagination offset for lead.list and note.list. Example: 0. Used when the operation is
lead.list and note.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

discount
Deal-product discount percent for dealProduct.add/update. Example: 10. Used when the
operation is dealProduct.add and dealProduct.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

comments
Deal-product comments for dealProduct.add/update. Used when the operation is
dealProduct.add and dealProduct.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

tax
Deal-product tax percent for dealProduct.add. Example: 8.5. Used when the operation is
dealProduct.add.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

term
Search term for deal/person/org search. Required for deal.search, person.search, and
org.search.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

limit
Page size; cap 500. Cap 500 (v2 cursor cursor and limit). Used by 11 operations,
including activity.list, deal.list, deal.search, and deal.activity.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

cursor
v2 pagination cursor. Used by 9 operations, including activity.list, deal.list,
deal.search, and deal.activity.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

deal_id
Deal id. activity.create/update and note.create/update body; activity.list and note.list
and deal.activity.list filter. Example: 88. Required for deal.activity.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

person_id
Person id. deal.create/update and lead.create/update body; note.create/update and
file.create association; activity.list and note.list and deal.search filter. Activity
person link uses participants, not this field. Example: 123. Used by 11 operations,
including activity.list, deal.create, deal.list, and deal.search.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

org_id
Organization id. deal/person/activity/note create-update body and list filters. Example:
45. Used by 14 operations, including activity.create, activity.list, activity.update,
and deal.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

activity_id
file.create association. Used when the operation is file.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

product_id
dealProduct.add product id. Required for dealProduct.add.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

product_attachment_id
dealProduct.update/remove attachment id. Required for dealProduct.update and
dealProduct.remove.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

item_price
Deal product line price. Used when the operation is dealProduct.add and
dealProduct.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

quantity
Deal product quantity. Used when the operation is dealProduct.add and
dealProduct.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

file
file.create platform file ref-id. Never inline bytes. JSON body cannot do true
multipart, see README. Required for file.create.
Optional. The value is a file.
Allowed values: a file. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (provider JSON). Inbound
webhook events ( listen) emit normalized event data on output.

status
Value for this call.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code. 401 missing webhooks:full on trigger.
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
webhook_key (the webhook key), blocks the input port, and compiles as a
webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required. The value is one of the listed choices.
Allowed values: activity.create (Activity Create), activity.get (Activity Get),
activity.list (Activity List), activity.update (Activity Update), activity.delete
(Activity Delete), deal.create (Deal Create), deal.get (Deal Get), deal.list (Deal
List), deal.search (Deal Search), deal.update (Deal Update), deal.delete (Deal Delete),
deal.duplicate (Deal Duplicate), deal.activity.list (Deal Activity List),
dealProduct.add (DealProduct Add), dealProduct.list (DealProduct List),
dealProduct.update (DealProduct Update), dealProduct.remove (DealProduct Remove),
person.create (Person Create), person.get (Person Get), person.list (Person List),
person.search (Person Search), person.update (Person Update), person.delete (Person
Delete), org.create (Org Create), org.get (Org Get), org.list (Org List), org.search
(Org Search), org.update (Org Update), org.delete (Org Delete), lead.create (Lead
Create), lead.get (Lead Get), lead.list (Lead List), lead.update (Lead Update),
lead.delete (Lead Delete), note.create (Note Create), note.get (Note Get), note.list
(Note List), note.update (Note Update), note.delete (Note Delete), file.create (File
Create), file.get (File Get), file.download (File Download), file.delete (File Delete),
product.list (Product List), trigger.listen (Listen (Incoming)). Default is deal.list.

Access token
Stored as access_token. OAuth access token minted outside this node. Authorization:
Bearer. Marketplace apps. webhooks:full required for trigger.listen. Never on INPUT.
This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 30.
Optional. The value is a number.
Allowed values: a number. Default is 30.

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
