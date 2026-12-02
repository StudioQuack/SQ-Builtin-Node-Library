Pipedrive

What this node is for

Official Pipedrive REST: v2 for deals/persons/orgs/activities/products/search (v1 twins of those are out of support since 2026-08-01). v1 remains the official surface for notes, files, and leads (no v2). Base https://api.pipedrive.com.

How it works

The node calls https://api.pipedrive.com. The credential is sent as a bearer token and stays on the node. Do not put it on the input. The default wait is 30 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. activity.create sends POST /api/v2/activities. Body fields: subject, type, owner_id, deal_id, lead_id, org_id, project_id, due_date, due_time, duration, busy, done, location, participants, attendees, public_description, priority, outcome, note, fields. activity.get sends GET /api/v2/activities/{id}. Required fields: id. activity.list sends GET /api/v2/activities. Query fields: limit, cursor, deal_id, filter_id, owner_id, person_id, org_id, lead_id, done, sort_by, sort_direction. activity.update sends PATCH /api/v2/activities/{id}. Required fields: id. Body fields: subject, type, owner_id, deal_id, lead_id, org_id, project_id, due_date, due_time, duration, busy, done, location, participants, attendees, public_description, priority, outcome, note, fields. activity.delete sends DELETE /api/v2/activities/{id}. Required fields: id. deal.create sends POST /api/v2/deals. Required fields: title. Body fields: title, owner_id, person_id, org_id, pipeline_id, stage_id, value, currency, status, probability, lost_reason, visible_to, expected_close_date, label_ids, custom_fields, fields. deal.get sends GET /api/v2/deals/{id}. Required fields: id. deal.list sends GET /api/v2/deals. Query fields: limit, cursor, filter_id, owner_id, person_id, org_id, status, sort_by, sort_direction. deal.search sends GET /api/v2/deals/search. Required fields: term. Query fields: term, limit, cursor, person_id, org_id. deal.update sends PATCH /api/v2/deals/{id}. Required fields: id. Body fields: title, owner_id, person_id, org_id, pipeline_id, stage_id, value, currency, status, probability, lost_reason, visible_to, expected_close_date, label_ids, custom_fields, fields. deal.delete sends DELETE /api/v2/deals/{id}. Required fields: id. deal.duplicate sends POST /api/v2/deals/{id}/duplicate. Required fields: id. deal.activity.list sends GET /api/v2/activities. Required fields: deal_id. Query fields: deal_id, limit, cursor. dealProduct.add sends POST /api/v2/deals/{id}/products. Required fields: id, product_id. Body fields: product_id, item_price, quantity, discount, comments, tax. dealProduct.list sends GET /api/v2/deals/{id}/products. Required fields: id. dealProduct.update sends PATCH /api/v2/deals/{id}/products/{product_attachment_id}. Required fields: id, product_attachment_id. Body fields: item_price, quantity, discount, comments. dealProduct.remove sends DELETE /api/v2/deals/{id}/products/{product_attachment_id}. Required fields: id, product_attachment_id. person.create sends POST /api/v2/persons. Required fields: name. Body fields: name, owner_id, org_id, emails, phones, visible_to, label_ids, marketing_status, custom_fields, fields. person.get sends GET /api/v2/persons/{id}. Required fields: id. person.list sends GET /api/v2/persons. Query fields: limit, cursor, filter_id, owner_id, org_id, sort_by, sort_direction. person.search sends GET /api/v2/persons/search. Required fields: term. Query fields: term, limit, cursor. person.update sends PATCH /api/v2/persons/{id}. Required fields: id. Body fields: name, owner_id, org_id, emails, phones, visible_to, label_ids, marketing_status, custom_fields, fields. person.delete sends DELETE /api/v2/persons/{id}. Required fields: id. org.create sends POST /api/v2/organizations. Required fields: name. Body fields: name, owner_id, visible_to, label_ids, address, website, linkedin, industry, annual_revenue, employee_count, custom_fields, fields. org.get sends GET /api/v2/organizations/{id}. Required fields: id. org.list sends GET /api/v2/organizations. Query fields: limit, cursor, filter_id, owner_id, sort_by, sort_direction. org.search sends GET /api/v2/organizations/search. Required fields: term. Query fields: term, limit, cursor. org.update sends PATCH /api/v2/organizations/{id}. Required fields: id. Body fields: name, owner_id, visible_to, label_ids, address, website, linkedin, industry, annual_revenue, employee_count, custom_fields, fields. org.delete sends DELETE /api/v2/organizations/{id}. Required fields: id. lead.create sends POST /api/v1/leads. Required fields: title. Body fields: title, owner_id, label_ids, person_id, organization_id, value, expected_close_date, visible_to, was_seen, origin_id, channel, channel_id, fields. lead.get sends GET /api/v1/leads/{id}. Required fields: id. lead.list sends GET /api/v1/leads. Query fields: limit, start, owner_id. lead.update sends PATCH /api/v1/leads/{id}. Required fields: id. Body fields: title, owner_id, label_ids, person_id, organization_id, value, expected_close_date, visible_to, was_seen, origin_id, channel, channel_id, fields. lead.delete sends DELETE /api/v1/leads/{id}. Required fields: id. note.create sends POST /api/v1/notes. Required fields: content. Body fields: content, deal_id, person_id, org_id, lead_id, project_id, task_id, user_id, pinned_to_deal_flag, pinned_to_person_flag, pinned_to_organization_flag, pinned_to_lead_flag, fields. note.get sends GET /api/v1/notes/{id}. Required fields: id. note.list sends GET /api/v1/notes. Query fields: limit, start, deal_id, person_id, org_id, lead_id. note.update sends PUT /api/v1/notes/{id}. Required fields: id. Body fields: content, deal_id, person_id, org_id, lead_id, project_id, task_id, user_id, pinned_to_deal_flag, pinned_to_person_flag, pinned_to_organization_flag, pinned_to_lead_flag, fields. note.delete sends DELETE /api/v1/notes/{id}. Required fields: id. file.create sends POST /api/v1/files. Required fields: file. Body fields: file, deal_id, person_id, org_id, activity_id. file.get sends GET /api/v1/files/{id}. Required fields: id. file.download sends GET /api/v1/files/{id}/download. Required fields: id. file.delete sends DELETE /api/v1/files/{id}. Required fields: id. product.list sends GET /api/v2/products. Query fields: limit, cursor.

trigger.listen does not call the service over HTTP. It receives an inbound event. Start the workflow from a message event. The input port is not the HTTP request for that run.

Input port: input

This port is required. Per-operation fields. Do not put secrets here. Example keys match api_spec.json required/queryFrom/bodyFrom.

operation

Overrides config operation when non-blank. EXACT: activity.create, activity.get, activity.list, activity.update, activity.delete, deal.create, deal.get, deal.list, deal.search, deal.update, deal.delete, deal.duplicate, deal.activity.list, dealProduct.add, dealProduct.list, dealProduct.update, dealProduct.remove, person.create, person.get, person.list, person.search, person.update, person.delete, org.create, org.get, org.list, org.search, org.update, org.delete, lead.create, lead.get, lead.list, lead.update, lead.delete, note.create, note.get, note.list, note.update, note.delete, file.create, file.get, file.download, file.delete, product.list, trigger.listen. trigger.listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port).
Text. Optional. Default: activity.create.

id

Entity id for get/update/delete and deal-scoped product/file paths.
Text. Optional. Required for activity.get, activity.update, activity.delete, deal.get, deal.update, deal.delete, deal.duplicate, dealProduct.add, dealProduct.list, dealProduct.update, dealProduct.remove, person.get, person.update, person.delete, org.get, org.update, org.delete, lead.get, lead.update, lead.delete, note.get, note.update, note.delete, file.get, file.download, file.delete.

fields

Escape hatch: custom-field hashes merged at the JSON root (bodyMap $) on activity/deal/person/org/lead/note create and update. Named keys (title, name, …) win on conflict. Official v2 custom fields belong in custom_fields. Example: {"hash40":"value"}.
Object. Optional. Used by activity.create, activity.update, deal.create, deal.update, person.create, person.update, org.create, org.update, lead.create, lead.update, note.create, note.update.

subject

Activity subject for activity.create and activity.update. Example: Follow-up call.
Text. Optional. Used by activity.create, activity.update.

type

Activity type key for activity.create/update. EXACT common: call, meeting, task, deadline, email, lunch. Custom types allowed. Example: call.
Text. Optional. Used by activity.create, activity.update.

title

Deal or lead title. Required on deal.create and lead.create. Example: Q4 renewal.
Text. Optional. Required for deal.create, lead.create.

name

Person or organization name. Required on person.create and org.create. Example: Ada Lovelace.
Text. Optional. Required for person.create, org.create.

content

Note HTML for note.create (required) and note.update. Example: Intro call notes. Never log.
Text. Optional. Required for note.create.

owner_id

Owner user id for create/update of activity, deal, person, org, lead; also list filters. Example: 1.
Number. Optional. Used by activity.create, activity.list, activity.update, deal.create, deal.list, deal.update, person.create, person.list, person.update, org.create, org.list, org.update, lead.create, lead.list, lead.update. Default: 0.

lead_id

Lead uuid. activity.create/update and note.create/update body; activity.list / note.list filter. Example: 1d2f3e4a-....
Text. Optional. Used by activity.create, activity.list, activity.update, note.create, note.list, note.update.

project_id

Project id on activity.create/update and note.create/update. Example: 9.
Number. Optional. Used by activity.create, activity.update, note.create, note.update. Default: 0.

task_id

Task id on note.create/update. Example: 3.
Number. Optional. Used by note.create, note.update. Default: 0.

user_id

Note author user id (admin only) on note.create/update. Example: 1.
Number. Optional. Used by note.create, note.update. Default: 0.

pipeline_id

Deal pipeline id for deal.create/update. Example: 1.
Number. Optional. Used by deal.create, deal.update. Default: 0.

stage_id

Deal stage id for deal.create/update. Example: 2.
Number. Optional. Used by deal.create, deal.update. Default: 0.

value

Deal monetary value (number) on deal.create/update, or lead value object {amount, currency} on lead.create/update. Example deal: 15000. Example lead: {"amount":15000,"currency":"USD"}.
Text. Optional. Used by deal.create, deal.update, lead.create, lead.update.

currency

ISO 4217 currency for deal.create/update when value is a number. Example: USD.
Text. Optional. Used by deal.create, deal.update.

status

Deal status for deal.create/update and deal.list filter. EXACT: open, won, lost, deleted. Example: open.
Text. Optional. Used by deal.create, deal.list, deal.update.

probability

Deal win probability 0 100 on deal.create/update. Example: 40.
Number. Optional. Used by deal.create, deal.update. Default: 0.

lost_reason

Reason when deal status is lost. deal.create/update. Example: Budget.
Text. Optional. Used by deal.create, deal.update.

visible_to

Visibility. v2 deals/persons/orgs: integer 1, 3, 5, 7. v1 leads: string "1", "3", "5", "7". 1=owner, 3=group, 7=entire company. Example: 3.
Text. Optional. Used by deal.create, deal.update, person.create, person.update, org.create, org.update, lead.create, lead.update.

expected_close_date

Expected close date YYYY-MM-DD for deal.create/update and lead.create/update. Example: 2026-12-31.
Text. Optional. Used by deal.create, deal.update, lead.create, lead.update.

label_ids

Label ids for deal/person/org/lead create and update. JSON array of integers (or lead-label uuids). Example: [1,2].
List. Optional. Used by deal.create, deal.update, person.create, person.update, org.create, org.update, lead.create, lead.update.

custom_fields

Official v2 custom-field map keyed by 40-char hash. deal/person/org create and update. Clear with null (not []). Example: {"0123…abcd":"Enterprise"}.
Object. Optional. Used by deal.create, deal.update, person.create, person.update, org.create, org.update.

emails

Person emails for person.create/update. [{value, primary, label}]. label: work, home, mobile, other. Example: [{"value":"ada@example.com","primary":true,"label":"work"}].
List. Optional. Used by person.create, person.update.

phones

Person phones for person.create/update. [{value, primary, label}]. Example: [{"value":"+1-202-555-0100","primary":true,"label":"work"}].
List. Optional. Used by person.create, person.update.

marketing_status

Person marketing status when Campaigns is enabled. EXACT: no_consent, unsubscribed, subscribed, archived. person.create/update. Example: subscribed.
Text. Optional. Used by person.create, person.update.

organization_id

Lead organization id (v1 name; not org_id) for lead.create/update. Required on create unless person_id is set. Example: 45.
Number. Optional. Used by lead.create, lead.update. Default: 0.

was_seen

Whether the lead was seen in the UI. lead.create/update. Example: false.
Boolean. Optional. Used by lead.create, lead.update. Default: false.

origin_id

Optional origin discriminator for lead.create/update. Example: inbound-form.
Text. Optional. Used by lead.create, lead.update.

channel

Marketing channel id from deal fields. lead.create/update. Example: 1.
Number. Optional. Used by lead.create, lead.update. Default: 0.

channel_id

Optional channel discriminator. lead.create/update. Example: newsletter-oct.
Text. Optional. Used by lead.create, lead.update.

due_date

Activity due date YYYY-MM-DD. activity.create/update. Example: 2026-11-04.
Text. Optional. Used by activity.create, activity.update.

due_time

Activity due time HH:MM (24h). activity.create/update. Example: 14:30.
Text. Optional. Used by activity.create, activity.update.

duration

Activity duration HH:MM. activity.create/update. Example: 01:00.
Text. Optional. Used by activity.create, activity.update.

busy

Mark assignee busy on the calendar. activity.create/update. Example: true.
Boolean. Optional. Used by activity.create, activity.update. Default: false.

done

Activity done flag; also activity.list filter. Example: false.
Boolean. Optional. Used by activity.create, activity.list, activity.update. Default: false.

location

Activity location {value, country, locality, …}. activity.create/update. Example: {"value":"1 Market St, San Francisco"}.
Object. Optional. Used by activity.create, activity.update.

participants

Activity participants. Use [{person_id, primary:true}] to link a person (v2 does not accept person_id on the activity). activity.create/update. Example: [{"person_id":123,"primary":true}].
List. Optional. Used by activity.create, activity.update.

attendees

Activity attendees [{email, name, status, is_organizer, person_id, user_id}]. activity.create/update.
List. Optional. Used by activity.create, activity.update.

public_description

Public activity description. activity.create/update.
Text. Optional. Used by activity.create, activity.update.

priority

Activity priority id from activity fields. activity.create/update. Example: 1.
Number. Optional. Used by activity.create, activity.update. Default: 0.

outcome

Activity outcome id from activity fields. activity.create/update. Example: 2.
Number. Optional. Used by activity.create, activity.update. Default: 0.

note

Activity note (not the Notes API). activity.create/update. Example: Asked for a proposal.
Text. Optional. Used by activity.create, activity.update.

address

Organization address {value, country, locality, postal_code, …}. org.create/update. Example: {"value":"1 Market St"}.
Object. Optional. Used by org.create, org.update.

website

Organization website. org.create/update. Example: https://example.com.
Text. Optional. Used by org.create, org.update.

linkedin

Organization LinkedIn URL. org.create/update.
Text. Optional. Used by org.create, org.update.

industry

Organization industry id. org.create/update. Example: 1.
Number. Optional. Used by org.create, org.update. Default: 0.

annual_revenue

Organization annual revenue. org.create/update. Example: 5000000.
Number. Optional. Used by org.create, org.update. Default: 0.

employee_count

Organization employee count. org.create/update. Example: 120.
Number. Optional. Used by org.create, org.update. Default: 0.

pinned_to_deal_flag

Pin note to deal. 0 or 1. note.create/update. Requires deal_id.
Number. Optional. Used by note.create, note.update. Default: 0.

pinned_to_person_flag

Pin note to person. 0 or 1. note.create/update. Requires person_id.
Number. Optional. Used by note.create, note.update. Default: 0.

pinned_to_organization_flag

Pin note to org. 0 or 1. note.create/update. Requires org_id.
Number. Optional. Used by note.create, note.update. Default: 0.

pinned_to_lead_flag

Pin note to lead. 0 or 1. note.create/update. Requires lead_id.
Number. Optional. Used by note.create, note.update. Default: 0.

filter_id

Saved filter id for activity/deal/person/org list. Example: 12.
Number. Optional. Used by activity.list, deal.list, person.list, org.list. Default: 0.

sort_by

List sort field. Activities: id, update_time, add_time, due_date. Deals/persons/orgs: id, update_time, add_time. Example: update_time.
Text. Optional. Used by activity.list, deal.list, person.list, org.list.

sort_direction

List sort direction. EXACT: asc, desc. Example: desc.
Text. Optional. Used by activity.list, deal.list, person.list, org.list.

start

v1 pagination offset for lead.list and note.list. Example: 0.
Number. Optional. Used by lead.list, note.list. Default: 0.

discount

Deal-product discount percent for dealProduct.add/update. Example: 10.
Number. Optional. Used by dealProduct.add, dealProduct.update. Default: 0.

comments

Deal-product comments for dealProduct.add/update.
Text. Optional. Used by dealProduct.add, dealProduct.update.

tax

Deal-product tax percent for dealProduct.add. Example: 8.5.
Number. Optional. Used by dealProduct.add. Default: 0.

term

Search term for deal/person/org search.
Text. Optional. Required for deal.search, person.search, org.search.

limit

Page size; cap 500.
Number. Optional. Used by activity.list, deal.list, deal.search, deal.activity.list, person.list, person.search, org.list, org.search, lead.list, note.list, product.list. Default: 0.

cursor

v2 pagination cursor.
Text. Optional. Used by activity.list, deal.list, deal.search, deal.activity.list, person.list, person.search, org.list, org.search, product.list.

deal_id

Deal id. activity.create/update and note.create/update body; activity.list / note.list / deal.activity.list filter. Example: 88.
Text. Optional. Required for deal.activity.list.

person_id

Person id. deal.create/update and lead.create/update body; note.create/update and file.create association; activity.list / note.list / deal.search filter. Activity person link uses participants, not this field. Example: 123.
Text. Optional. Used by activity.list, deal.create, deal.list, deal.search, deal.update, lead.create, lead.update, note.create, note.list, note.update, file.create.

org_id

Organization id. deal/person/activity/note create-update body and list filters. Example: 45.
Text. Optional. Used by activity.create, activity.list, activity.update, deal.create, deal.list, deal.search, deal.update, person.create, person.list, person.update, note.create, note.list, note.update, file.create.

activity_id

file.create association.
Text. Optional. Used by file.create.

product_id

dealProduct.add product id.
Number. Optional. Required for dealProduct.add. Default: 0.

product_attachment_id

dealProduct.update/remove attachment id.
Text. Optional. Required for dealProduct.update, dealProduct.remove.

item_price

Deal product line price.
Number. Optional. Used by dealProduct.add, dealProduct.update. Default: 0.

quantity

Deal product quantity.
Number. Optional. Used by dealProduct.add, dealProduct.update. Default: 0.

file

file.create platform file ref-id. Never inline bytes. this node JSON body cannot do true multipart, see README.
File. Optional. Required for file.create.

Output port: output

This port is required. Success: status=ok, http_status, data (provider JSON). Inbound webhook events (:listen) emit normalized event data on output. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted.

status

Exact 'ok' on HTTP 2xx.
Text. Optional. Used by deal.create, deal.list, deal.update.

http_status

Upstream status code.
Number. Optional. Default: 0.

data

Provider JSON. Size-capped. Never log secrets or raw PII.
Object. Optional.

Settings

Operation

Default operation when input.operation is blank. EXACT: activity.create, activity.get, activity.list, activity.update, activity.delete, deal.create, deal.get, deal.list, deal.search, deal.update, deal.delete, deal.duplicate, deal.activity.list, dealProduct.add, dealProduct.list, dealProduct.update, dealProduct.remove, person.create, person.get, person.list, person.search, person.update, person.delete, org.create, org.get, org.list, org.search, org.update, org.delete, lead.create, lead.get, lead.list, lead.update, lead.delete, note.create, note.get, note.list, note.update, note.delete, file.create, file.get, file.download, file.delete, product.list, trigger.listen. Selecting trigger.listen (:listen role) reveals webhook_key (the webhook key), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Stored as operation. Required. Choice. Default: deal.list. Allowed values: activity.create, activity.get, activity.list, activity.update, activity.delete, deal.create, deal.get, deal.list, deal.search, deal.update, deal.delete, deal.duplicate, deal.activity.list, dealProduct.add, dealProduct.list, dealProduct.update, dealProduct.remove, person.create, person.get, person.list, person.search, person.update, person.delete, org.create, org.get, org.list, org.search, org.update, org.delete, lead.create, lead.get, lead.list, lead.update, lead.delete, note.create, note.get, note.list, note.update, note.delete, file.create, file.get, file.download, file.delete, product.list, trigger.listen.

Access token

OAuth access token minted outside StudioQuack (StudioQuack secret). Authorization: Bearer. Marketplace apps. webhooks:full required for trigger.listen. Never on INPUT. Never log.
Stored as access_token. Required. Secret.

Timeout (seconds)

Per-request HTTP timeout. Positive number; <=0 to 30. Keep below the daemon invoke budget.
Stored as timeout_seconds. Optional. Number. Default: 30.

Webhook Key

Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Stored as webhook_key. Optional. Webhook key.

When the call fails

Success: status=ok, http_status, data (provider JSON). Inbound webhook events (:listen) emit normalized event data on output. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
