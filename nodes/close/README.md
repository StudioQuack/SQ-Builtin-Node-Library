CLOSE

What this node is for

Official Close REST API v1 at https://api.close.com/api/v1. API key as HTTP Basic (key = username).

How it works

Use it for Close REST API v1. leads, contacts, opportunities, activities. Calls go to https://api.close.com/api/v1. The node sends HTTP Basic authentication using the credentials in the settings. The password or API key is a secret and is never logged. Pick an operation. This node has 26 calls. The names are listed on the Operation setting. Each field below says which calls use it. trigger.listen does not call the service. It waits for a workflow message on a message start, catch, or boundary event. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here.

operation
Overrides config operation when non-blank. EXACT: lead.create, lead.get, lead.list, lead.update, lead.delete, contact.create, contact.get, contact.list, contact.update, opportunity.create, opportunity.get, opportunity.list, opportunity.update, call.create, call.get, email.create, sms.create, task.create, task.get, activity.list, customActivity.create, customObject.create, customObject.update, membership.add, membership.remove, trigger.listen.
Optional.
Allowed values: text.

id
Resource id (lead_…, cont_…, oppo_…, task_…, membership). Required for get/update/delete.
Optional on the form. Required for lead.get, lead.update, lead.delete, contact.get, contact.update, opportunity.get, and 5 more.
Allowed values: text.

name
Display name: lead/company or contact name, and the required custom object instance name on customObject.create. Example: Acme Corp.
Optional on the form. Required for customObject.create.
Also sent on lead.create, lead.update, contact.create, contact.update, and customObject.create.
Allowed values: text.

lead_id
Parent lead id for contact/opportunity/activity/task create.
Optional on the form. Required for email.create and customObject.create.
Also sent on contact.create, contact.list, contact.update, opportunity.create, opportunity.list, call.create, and 7 more.
Allowed values: text.

query
lead.list search/filter string.
Optional.
Also sent on lead.list.
Allowed values: text.

_skip
List offset. Prefer date windows over deep skip.
Optional.
Also sent on lead.list, contact.list, opportunity.list, and activity.list.
Allowed values: a number.

_limit
Page size (respect per-resource max).
Optional.
Also sent on lead.list, contact.list, opportunity.list, and activity.list.
Allowed values: a number.

_fields
Comma-separated projection. Prefer this to cut PII.
Optional.
Also sent on lead.get, lead.list, contact.get, contact.list, opportunity.get, opportunity.list, call.get, and activity.list.
Allowed values: text.

emails
Contact emails [{email, type}]. Minimize.
Optional.
Also sent on contact.create and contact.update.
Allowed values: an object.

phones
Contact phones [{phone, type}]. Minimize.
Optional.
Also sent on contact.create and contact.update.
Allowed values: an object.

status_id
Lead or opportunity status id.
Optional.
Also sent on lead.create, lead.update, opportunity.create, and opportunity.update.
Allowed values: text.

value
Opportunity amount (minor units per Close).
Optional.
Also sent on opportunity.create and opportunity.update.
Allowed values: a number.

direction
call.create: inbound, outbound.
Optional.
Also sent on call.create.
Allowed values: text.

status
Required by email.create and sms.create. EXACT: inbox, draft, scheduled, outbox, sent, error; outbox sends immediately. Example: outbox.
Optional on the form. Required for email.create and sms.create.
Allowed values: text.

text
SMS or task text (PII). Do not log.
Optional.
Also sent on sms.create and task.create.
Allowed values: text.

custom_activity_type_id
customActivity.create type id.
Optional.
Also sent on customActivity.create.
Allowed values: text.

role_id
Required by membership.add. EXACT: superuser, user, restricteduser, or a custom role id. Manage Organization permission required.
Optional on the form. Required for membership.add.
Allowed values: text.

url
url goes in the request body for lead.create, lead.update.
Optional.
Also sent on lead.create and lead.update.
Allowed values: text.

description
description goes in the request body for lead.create, lead.update.
Optional.
Also sent on lead.create and lead.update.
Allowed values: text.

contacts
contacts goes in the request body for lead.create.
Optional.
Also sent on lead.create.
Allowed values: text.

title
title goes in the request body for contact.create, contact.update.
Optional.
Also sent on contact.create and contact.update.
Allowed values: text.

value_period
value_period goes in the request body for opportunity.create, opportunity.update.
Optional.
Also sent on opportunity.create and opportunity.update.
Allowed values: text.

note
note goes in the request body for opportunity.create, opportunity.update, call.create.
Optional.
Also sent on opportunity.create, opportunity.update, and call.create.
Allowed values: an object.

duration
duration goes in the request body for call.create.
Optional.
Also sent on call.create.
Allowed values: text.

phone
phone goes in the request body for call.create.
Optional.
Also sent on call.create.
Allowed values: text.

contact_id
contact_id goes in the request body for email.create.
Optional.
Also sent on email.create.
Allowed values: text.

subject
Email subject for email.create (needed when sending; omit only with template_id). Example: Following up on our call.
Optional.
Also sent on email.create.
Allowed values: text.

body_html
HTML body for email.create; send body_html and/or body_text, or omit both to render template_id. Example: p Hi Jane, /p.
Optional.
Also sent on email.create.
Allowed values: text.

body_text
Plain-text body for email.create; send body_text and/or body_html (or rely on template_id). Example: Hi Jane, thanks for your time today.
Optional.
Also sent on email.create.
Allowed values: text.

sender
Sender for email.create in the form "Name" address; required by Close for status inbox, scheduled, outbox or error. Example: "John Smith" john@example.com.
Optional.
Also sent on email.create.
Allowed values: text.

to
Recipient email addresses for email.create (needed to send an outbox/scheduled email). Example: ["jane@example.com"].
Optional.
Also sent on email.create.
Allowed values: a list.

local_phone
Sending phone number (E.164) for sms.create; must be an internal Close phone number. Required to send unless caller_id_mode is auto. Example: +14155550100.
Optional.
Also sent on sms.create.
Allowed values: text.

remote_phone
Recipient phone number (E.164) for sms.create; needed to send an SMS. Example: +14155550123.
Optional.
Also sent on sms.create.
Allowed values: text.

date
date goes in the request body for task.create.
Optional.
Also sent on task.create.
Allowed values: text.

assigned_to
assigned_to goes in the request body for task.create.
Optional.
Also sent on task.create.
Allowed values: a list.

_type
_type goes on the query string for activity.list.
Optional.
Also sent on activity.list.
Allowed values: text.

custom_fields
custom_fields goes in the request body for customActivity.create, customObject.create, customObject.update.
Optional.
Also sent on customActivity.create, customObject.create, and customObject.update.
Allowed values: an object.

custom_object_type_id
Custom Object type id for customObject.create (required); determines which custom fields apply. Example: cotype_3OOaHjBnmpsgJ3jYBnsWdw.
Optional on the form. Required for customObject.create.
Allowed values: text.

email
Email address of the user to add on membership.add (required, with role_id); must belong to a verified organization domain. Example: new.rep@example.com.
Optional on the form. Required for membership.add.
Allowed values: text.

Output port: output

You receive this object when the call succeeds. Success: status=ok, http_status, data. Inbound webhook events (:listen) emit normalized event data on output.

status
Exact 'ok' on HTTP 2xx.
Optional on the form. Required for email.create and sms.create.
Allowed values: text.

http_status
Upstream status code.
Optional.
Allowed values: a number.

data
Provider JSON. Log ids only. bodies may contain PII.
Optional.
Allowed values: an object.

Settings

Operation
Default operation when input.operation is blank. EXACT: lead.create, lead.get, lead.list, lead.update, lead.delete, contact.create, contact.get, contact.list, contact.update, opportunity.create, opportunity.get, opportunity.list, opportunity.update, call.create, call.get, email.create, sms.create, task.create, task.get, activity.list, customActivity.create, customObject.create, customObject.update, membership.add, membership.remove, trigger.listen.
Required.
Default: lead.get.
Allowed values: lead.create:Lead Create, lead.get:Lead Get, lead.list:Lead List, lead.update:Lead Update, lead.delete:Lead Delete, contact.create:Contact Create, contact.get:Contact Get, contact.list:Contact List, contact.update:Contact Update, opportunity.create:Opportunity Create, opportunity.get:Opportunity Get, opportunity.list:Opportunity List, opportunity.update:Opportunity Update, call.create:Call Create, call.get:Call Get, email.create:Email Create, sms.create:SMS Create, task.create:Task Create, task.get:Task Get, activity.list:Activity List, customActivity.create:CustomActivity Create, customObject.create:CustomObject Create, customObject.update:CustomObject Update, membership.add:Membership Add, membership.remove:Membership Remove, trigger.listen:Listen (Incoming):listen.

Api Key
Close API key (Settings to Developer to API Keys). HTTP Basic username. Never log or place on INPUT.
Required.
Allowed values: a secret value. It is never logged.

Timeout (seconds)
Per-request HTTP timeout. Positive number; 0 or less to 25. Keep below the daemon invoke budget.
Optional.
Default: 25.
Allowed values: a number.

Webhook Key
A setting for this node.
Optional.
Allowed values: text.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later. The message operation does not use HTTP, so an HTTP status does not apply to it.
