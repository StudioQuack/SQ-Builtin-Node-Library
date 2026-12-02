CONSTANT CONTACT

What this node is for

Official Constant Contact V3 REST at https://api.cc.email/v3. OAuth access token as Bearer (customer supplies the token).

How it works

Use it for Constant Contact V3 REST. contacts, lists, email campaigns. Calls go to https://api.cc.email/v3. The node sends an Authorization Bearer header using the access_token setting. Store that value as a secret. It is never logged. Pick an operation, then send the fields that operation needs. trigger.listen does not call the service. It waits for a workflow message on a message start, catch, or boundary event. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

contact.create
POST /contacts. Also sends email_address, first_name, last_name, job_title, company_name, create_source, list_memberships, and custom_fields.

contact.get
GET /contacts/{contact_id}. Requires contact_id. Query fields: include.

contact.list
GET /contacts. Query fields: status, updated_after, lists, limit, cursor, and include.

contact.update
PUT /contacts/{contact_id}. Requires contact_id and update_source. Also sends email_address, first_name, last_name, job_title, company_name, list_memberships, and custom_fields.

contact.delete
DELETE /contacts/{contact_id}. Requires contact_id.

list.create
POST /contact_lists. Also sends name and description.

list.add
POST /activities/add_list_memberships. Also sends source and list_ids.

campaign.create
POST /emails. Also sends name and email_campaign_activities.

campaign.get
GET /emails/{campaign_id}. Requires campaign_id.

campaign.schedule
POST /emails/activities/{campaign_activity_id}/schedules. Requires campaign_activity_id. Also sends scheduled_date.

email.send
POST /emails/activities/{campaign_activity_id}/tests. Requires campaign_activity_id. Also sends email_addresses.

trigger.listen
This does not call the service. It waits for a workflow message. Use a message start event, a message catch event, or a message boundary event.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here.

operation
Overrides config operation when non-blank. EXACT: contact.create, contact.get, contact.list, contact.update, contact.delete, list.create, list.add, campaign.create, campaign.get, campaign.schedule, email.send, trigger.listen.
Optional.
Allowed values: text.

contact_id
Contact UUID for get/update/delete.
Optional on the form. Required for contact.get, contact.update, and contact.delete.
Allowed values: text.

email_address
Primary email object or address per current POST /contacts schema. Minimize.
Optional.
Also sent on contact.create and contact.update.
Allowed values: text.

first_name
Given name.
Optional.
Also sent on contact.create and contact.update.
Allowed values: text.

last_name
Family name.
Optional.
Also sent on contact.create and contact.update.
Allowed values: text.

create_source
contact.create source (e.g. Account).
Optional.
Also sent on contact.create.
Allowed values: text.

list_memberships
Up to 50 list UUIDs.
Optional.
Also sent on contact.create and contact.update.
Allowed values: an object.

include
Contact subresources (custom_fields,list_memberships,…). Minimize.
Optional.
Also sent on contact.get and contact.list.
Allowed values: text.

status
contact.list filter (active, unsubscribed, …).
Optional.
Also sent on contact.list.
Allowed values: text.

updated_after
ISO-8601. Use for polling; V3 has no contact-open webhooks.
Optional.
Also sent on contact.list.
Allowed values: text.

cursor
Next-page token from _links.next.
Optional.
Also sent on contact.list.
Allowed values: text.

limit
Page size.
Optional.
Also sent on contact.list.
Allowed values: a number.

name
List or campaign name.
Optional.
Also sent on list.create and campaign.create.
Allowed values: text.

source
list.add bulk source object (contact ids / list ids) per current activity schema.
Optional.
Also sent on list.add.
Allowed values: an object.

list_ids
Destination list UUIDs for list.add.
Optional.
Also sent on list.add.
Allowed values: an object.

campaign_id
Email campaign UUID.
Optional on the form. Required for campaign.get.
Allowed values: text.

campaign_activity_id
Campaign activity UUID for schedule/test-send.
Optional on the form. Required for campaign.schedule and email.send.
Allowed values: text.

scheduled_date
ISO-8601 UTC send time.
Optional.
Also sent on campaign.schedule.
Allowed values: text.

email_addresses
email.send test recipients (personal addresses only). Not production send.
Optional.
Also sent on email.send.
Allowed values: an object.

email_campaign_activities
campaign.create activities (from, subject, html) per POST /emails.
Optional.
Also sent on campaign.create.
Allowed values: an object.

job_title
job_title goes in the request body for contact.create, contact.update.
Optional.
Also sent on contact.create and contact.update.
Allowed values: text.

company_name
company_name goes in the request body for contact.create, contact.update.
Optional.
Also sent on contact.create and contact.update.
Allowed values: text.

custom_fields
custom_fields goes in the request body for contact.create, contact.update.
Optional.
Also sent on contact.create and contact.update.
Allowed values: an object.

lists
lists goes on the query string for contact.list.
Optional.
Also sent on contact.list.
Allowed values: text.

update_source
Who is updating the contact on contact.update; required by the PUT /contacts/{contact_id} endpoint. EXACT: Account, Contact. Example: Account.
Optional on the form. Required for contact.update.
Allowed values: text.

description
description goes in the request body for list.create.
Optional.
Also sent on list.create.
Allowed values: text.

Output port: output

You receive this object when the call succeeds. Success: status=ok, http_status, data. Inbound webhook events (:listen) emit normalized event data on output.

status
Exact 'ok' on HTTP 2xx.
Optional.
Also sent on contact.list.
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
Default operation when input.operation is blank. EXACT: contact.create, contact.get, contact.list, contact.update, contact.delete, list.create, list.add, campaign.create, campaign.get, campaign.schedule, email.send, trigger.listen.
Required.
Default: contact.create.
Allowed values: contact.create:Contact Create, contact.get:Contact Get, contact.list:Contact List, contact.update:Contact Update, contact.delete:Contact Delete, list.create:List Create, list.add:List Add, campaign.create:Campaign Create, campaign.get:Campaign Get, campaign.schedule:Campaign Schedule, email.send:Email Send, trigger.listen:Listen (Incoming):listen.

Access Token
Constant Contact V3 OAuth access token. Bearer. Refresh via authz.constantcontact.com outside this node.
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
