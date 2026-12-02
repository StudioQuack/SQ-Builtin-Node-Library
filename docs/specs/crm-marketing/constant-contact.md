CONSTANT CONTACT

What this node is for

Official Constant Contact V3 REST at https://api.cc.email/v3. OAuth access token as
Bearer (customer supplies the token). API-key auth is retired. email.send is campaign
activity test-send; production send is campaign.schedule.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the Access Token on the Authorization header, with the prefix Bearer.

Calls go to https://api.cc.email/v3.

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

contact.create
Create contact (email and/or SMS channel). The node calls POST
https://api.cc.email/v3/contacts. The body also includes email_address, first_name,
last_name, job_title, company_name, create_source, list_memberships, and custom_fields
when those values are set.

contact.get
Fetch one. The node calls GET https://api.cc.email/v3/contacts/{contact_id}. Text in
braces is filled from the setting or the input field with that name. Required:
contact_id. The query string includes include.

contact.list
Filter/page (status, updated_after, lists, limit, cursor). The node calls GET
https://api.cc.email/v3/contacts. The query string includes status, updated_after,
lists, limit, cursor, and include.

contact.update
Full replace-style update per schema. The node calls PUT
https://api.cc.email/v3/contacts/{contact_id}. Text in braces is filled from the setting
or the input field with that name. Required: contact_id and update_source. The body also
includes email_address, first_name, last_name, job_title, company_name,
list_memberships, and custom_fields when those values are set.

contact.delete
Delete (V3 contact delete semantics). The node calls DELETE
https://api.cc.email/v3/contacts/{contact_id}. Text in braces is filled from the setting
or the input field with that name. Required: contact_id.

list.create
Create a list (max 1000 lists/account). The node calls POST
https://api.cc.email/v3/contact_lists. The body also includes name and description when
those values are set.

list.add
Bulk add contacts to lists (async activity). The node calls POST
https://api.cc.email/v3/activities/add_list_memberships. The body also includes source
and list_ids when those values are set.

campaign.create
Create email campaign. The node calls POST https://api.cc.email/v3/emails. The body also
includes name and email_campaign_activities when those values are set.

campaign.get
Campaign details. The node calls GET https://api.cc.email/v3/emails/{campaign_id}. Text
in braces is filled from the setting or the input field with that name. Required:
campaign_id.

campaign.schedule
Schedule (or send-at) a campaign activity. The node calls POST
https://api.cc.email/v3/emails/activities/{campaign_activity_id}/schedules. Text in
braces is filled from the setting or the input field with that name. Required:
campaign_activity_id. The body also includes scheduled_date when those values are set.

email.send
Test/preview send to specified addresses. The node calls POST
https://api.cc.email/v3/emails/activities/{campaign_activity_id}/tests. Text in braces
is filled from the setting or the input field with that name. Required:
campaign_activity_id. The body also includes email_addresses when those values are set.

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
Allowed values: contact.create (Contact Create), contact.get (Contact Get), contact.list
(Contact List), contact.update (Contact Update), contact.delete (Contact Delete),
list.create (List Create), list.add (List Add), campaign.create (Campaign Create),
campaign.get (Campaign Get), campaign.schedule (Campaign Schedule), email.send (Email
Send), trigger.listen (Listen (Incoming)). Default is contact.create.

contact_id
Contact UUID for get/update/delete. Required for contact.get, contact.update, and
contact.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

email_address
Primary email object or address per current POST /contacts schema. Minimize. Used when
the operation is contact.create and contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

first_name
Given name. Used when the operation is contact.create and contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

last_name
Family name. Used when the operation is contact.create and contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

create_source
contact.create source (e.g. Account). Used when the operation is contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

list_memberships
Up to 50 list UUIDs. Used when the operation is contact.create and contact.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

include
Contact subresources (custom_fields, list_memberships,.). Minimize. Used when the
operation is contact.get and contact.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

status
contact.list filter (active, unsubscribed,.). Used when the operation is contact.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

updated_after
ISO-8601. Use for polling; V3 has no contact-open webhooks. Used when the operation is
contact.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

cursor
Next-page token from _links.next. Used when the operation is contact.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

limit
Page size. Used when the operation is contact.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

name
List or campaign name. Used when the operation is list.create and campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

source
list.add bulk source object (contact ids and list ids) per current activity schema. Used
when the operation is list.add.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

list_ids
Destination list UUIDs for list.add. Used when the operation is list.add.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

campaign_id
Email campaign UUID. Required for campaign.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

campaign_activity_id
Campaign activity UUID for schedule/test-send. Required for campaign.schedule and
email.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

scheduled_date
ISO-8601 UTC send time. Used when the operation is campaign.schedule.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

email_addresses
email.send test recipients (personal addresses only). Not production send. Used when the
operation is email.send.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

email_campaign_activities
campaign.create activities (from, subject, html) per POST /emails. Used when the
operation is campaign.create.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

job_title
Request-body parameter job_title for operations: contact.create, contact.update. Used
when the operation is contact.create and contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

company_name
Request-body parameter company_name for operations: contact.create, contact.update. Used
when the operation is contact.create and contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

custom_fields
Request-body parameter custom_fields for operations: contact.create, contact.update.
Used when the operation is contact.create and contact.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

lists
Query-string parameter lists for operation: contact.list. Used when the operation is
contact.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

update_source
Who is updating the contact on contact.update; required by the PUT
/contacts/{contact_id} endpoint. Example: Account. Required for contact.update.
Optional. The value is text.
Allowed values: Account, Contact. Leave it empty to omit it.

description
Request-body parameter description for operation: list.create. Used when the operation
is list.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data. Inbound webhook events (
listen) emit normalized event data on output.

status
e.g. active, unsubscribed. No JSON body. Test queued.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON. Log ids only, bodies may contain PII.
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
Allowed values: contact.create (Contact Create), contact.get (Contact Get), contact.list
(Contact List), contact.update (Contact Update), contact.delete (Contact Delete),
list.create (List Create), list.add (List Add), campaign.create (Campaign Create),
campaign.get (Campaign Get), campaign.schedule (Campaign Schedule), email.send (Email
Send), trigger.listen (Listen (Incoming)). Default is contact.create.

Access Token
Stored as access_token. Constant Contact V3 OAuth access token. Bearer. Refresh via
authz.constantcontact.com outside this node. Do not put it on the input. This is a
secret.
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
