PARDOT

What this node is for

Official Salesforce Account Engagement (Pardot) REST v5 at https://pi.pardot.com/api/v5.
SEPARATE from the StudioQuack salesforce node (no Account/Contact/Opportunity SOQL).
Auth: Bearer access_token (pardot_api scope).

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the Access token on the Authorization header, with the prefix Bearer.

Calls go to https://pi.pardot.com/api/v5.

Every call also sends Pardot-Business-Unit-Id from the Business unit id setting.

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

Account Engagement, formerly Pardot, documents version 5 as the preferred API.
Production uses https://pi.pardot.com. Demo, developer, and sandbox orgs use
https://pi.demo.pardot.com. This node calls https://pi.pardot.com/api/v5, so use it with
a production business unit.

Operations

prospect.create
Create prospect (email required). The node calls POST
https://pi.pardot.com/api/v5/objects/prospects. Required: email. The body also includes
first_name, last_name, campaign_id, company, jobTitle, phone, website, city, state, zip,
country, source, score, addressOne, addressTwo, annualRevenue, comments, department,
employees, fax, industry, isDoNotCall, isDoNotEmail, isReviewed, isStarred, notes,
optedOut, prospectAccountId, salesforceId, salesforceOwnerId, salutation, territory,
userId, yearsInBusiness, profileId, and fields when those values are set.

prospect.upsert
Upsert most recently updated prospect by email. The node calls POST
https://pi.pardot.com/api/v5/objects/prospects/do/upsertLatestByEmail. Required: email.
The body also includes first_name, last_name, campaign_id, company, jobTitle, phone,
website, city, state, zip, country, source, score, addressOne, addressTwo,
annualRevenue, comments, department, employees, fax, industry, isDoNotCall,
isDoNotEmail, isReviewed, isStarred, notes, optedOut, prospectAccountId, salesforceId,
salesforceOwnerId, salutation, territory, userId, yearsInBusiness, profileId, fields,
secondaryDeletedSearch, and secondary_deleted_search when those values are set.

prospect.get
Read by AE id (not email on v5 update/delete). The node calls GET
https://pi.pardot.com/api/v5/objects/prospects/{id}. Text in braces is filled from the
setting or the input field with that name. Required: id. The query string includes
fields.

prospect.update
Update by id. The node calls PATCH https://pi.pardot.com/api/v5/objects/prospects/{id}.
Text in braces is filled from the setting or the input field with that name. Required:
id. The body also includes first_name, last_name, campaign_id, company, jobTitle, phone,
website, city, state, zip, country, source, score, addressOne, addressTwo,
annualRevenue, comments, department, employees, fax, industry, isDoNotCall,
isDoNotEmail, isReviewed, isStarred, notes, optedOut, prospectAccountId, salesforceId,
salesforceOwnerId, salutation, territory, userId, yearsInBusiness, profileId, fields,
and email when those values are set.

prospect.delete
Delete by id. The node calls DELETE https://pi.pardot.com/api/v5/objects/prospects/{id}.
Text in braces is filled from the setting or the input field with that name. Required:
id.

list.membership.add
Add prospect to static list. The node calls POST
https://pi.pardot.com/api/v5/objects/list-memberships. Required: list_id and
prospect_id.

list.membership.remove
Remove membership (or PATCH opted-out as documented). The node calls DELETE
https://pi.pardot.com/api/v5/objects/list-memberships/{membership_id}. Text in braces is
filled from the setting or the input field with that name. Required: membership_id.

campaign.list
List AE campaigns (marketing campaigns, not Salesforce Campaign). The node calls GET
https://pi.pardot.com/api/v5/objects/campaigns. The query string includes fields, limit,
and offset.

email.send
One-to-one email (Marketing > Emails > Send One-to-one). The node calls POST
https://pi.pardot.com/api/v5/objects/emails. Required: campaign_id, prospect_id, name,
and subject. The body also includes textMessage, html_message, and senderOptions when
those values are set.

visitor.get
Read visitor. The node calls GET https://pi.pardot.com/api/v5/objects/visitors/{id}.
Text in braces is filled from the setting or the input field with that name. Required:
id. The query string includes fields.

form.get
Read form. The node calls GET https://pi.pardot.com/api/v5/objects/forms/{id}. Text in
braces is filled from the setting or the input field with that name. Required: id. The
query string includes fields.

trigger.listen
trigger.listen. This operation does not call the vendor. An inbound event arrives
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
Allowed values: prospect.create, prospect.upsert, prospect.get, prospect.update,
prospect.delete, list.membership.add, list.membership.remove, campaign.list, email.send,
visitor.get, form.get, trigger.listen. Default is prospect.create.

id
Account Engagement integer id (not email) for get/update/delete/visitor/form. Required
for prospect.get, prospect.update, prospect.delete, visitor.get, and form.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

email
Prospect email (PII). Required on prospect.create and prospect.upsert. Optional on
prospect.update. Example: ada@example.com. Required for prospect.create and
prospect.upsert.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

first_name
Alias of firstName (bodyMap). prospect.create/upsert/update. Used when the operation is
prospect.create, prospect.upsert, and prospect.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

last_name
Alias of lastName (bodyMap). prospect.create/upsert/update. Used when the operation is
prospect.create, prospect.upsert, and prospect.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

fields
GET query: comma-delimited v5 field names to return (default id). Create/upsert/update
escape hatch for custom fields (API names ending in __c) or extra root properties.
Prefer named INPUT keys. Example query: id, email, firstName. Used by
prospect.create/upsert/get/update, visitor.get, form.get, campaign.list. Used by 7
operations, including prospect.create, prospect.upsert, prospect.get, and
prospect.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

company
Prospect company. prospect.create/upsert/update. Example: Acme. Used when the operation
is prospect.create, prospect.upsert, and prospect.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

jobTitle
Prospect job title (v5 jobTitle). prospect.create/upsert/update. Example: CTO. Used when
the operation is prospect.create, prospect.upsert, and prospect.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

phone
Prospect phone (PII). prospect.create/upsert/update. Example: +1-202-555-0100. Used when
the operation is prospect.create, prospect.upsert, and prospect.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

website
Prospect website URL. prospect.create/upsert/update. Example: https://example.com. Used
when the operation is prospect.create, prospect.upsert, and prospect.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

city
Prospect city. prospect.create/upsert/update. Example: Austin. Used when the operation
is prospect.create, prospect.upsert, and prospect.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

state
Prospect US state. prospect.create/upsert/update. Example: TX. Used when the operation
is prospect.create, prospect.upsert, and prospect.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

zip
Prospect postal code. prospect.create/upsert/update. Example: 78701. Used when the
operation is prospect.create, prospect.upsert, and prospect.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

country
Prospect country. prospect.create/upsert/update. Example: United States. Used when the
operation is prospect.create, prospect.upsert, and prospect.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

source
Prospect source. prospect.create/upsert/update. Example: webinar. Used when the
operation is prospect.create, prospect.upsert, and prospect.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

score
Prospect score. prospect.create/upsert/update. Example: 50. Used when the operation is
prospect.create, prospect.upsert, and prospect.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

addressOne
Address line 1. prospect.create/upsert/update. Used when the operation is
prospect.create, prospect.upsert, and prospect.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

addressTwo
Address line 2. prospect.create/upsert/update. Used when the operation is
prospect.create, prospect.upsert, and prospect.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

annualRevenue
Annual revenue (string in v5). prospect.create/upsert/update. Example: 1000000. Used
when the operation is prospect.create, prospect.upsert, and prospect.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

comments
Comments about the prospect. prospect.create/upsert/update. Used when the operation is
prospect.create, prospect.upsert, and prospect.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

department
Prospect department. prospect.create/upsert/update. Used when the operation is
prospect.create, prospect.upsert, and prospect.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

employees
Number of employees (string). prospect.create/upsert/update. Used when the operation is
prospect.create, prospect.upsert, and prospect.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

fax
Fax number. prospect.create/upsert/update. Used when the operation is prospect.create,
prospect.upsert, and prospect.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

industry
Prospect industry. prospect.create/upsert/update. Used when the operation is
prospect.create, prospect.upsert, and prospect.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

isDoNotCall
Do-not-call flag. prospect.create/upsert/update. Example: false. Used when the operation
is prospect.create, prospect.upsert, and prospect.update.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

isDoNotEmail
Do-not-email flag. prospect.create/upsert/update. Example: false. Used when the
operation is prospect.create, prospect.upsert, and prospect.update.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

isReviewed
Reviewed flag. prospect.create/upsert/update. Used when the operation is
prospect.create, prospect.upsert, and prospect.update.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

isStarred
Starred flag. prospect.create/upsert/update. Used when the operation is prospect.create,
prospect.upsert, and prospect.update.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

notes
Notes about the prospect. prospect.create/upsert/update. Used when the operation is
prospect.create, prospect.upsert, and prospect.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

optedOut
Opted out of marketing. prospect.create/upsert/update. Example: false. Used when the
operation is prospect.create, prospect.upsert, and prospect.update.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

prospectAccountId
Prospect account id (no CRM connector). prospect.create/upsert/update. Used when the
operation is prospect.create, prospect.upsert, and prospect.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

salesforceId
Salesforce id of the prospect (unique). prospect.create/upsert/update. Used when the
operation is prospect.create, prospect.upsert, and prospect.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

salesforceOwnerId
Salesforce owner user id. Mutually exclusive with userId. Assign ability required. Used
when the operation is prospect.create, prospect.upsert, and prospect.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

salutation
Formal prefix. prospect.create/upsert/update. Example: Dr. Used when the operation is
prospect.create, prospect.upsert, and prospect.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

territory
Prospect territory. prospect.create/upsert/update. Used when the operation is
prospect.create, prospect.upsert, and prospect.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

userId
Assigned AE user id. Mutually exclusive with salesforceOwnerId. Assign ability required.
Used when the operation is prospect.create, prospect.upsert, and prospect.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

yearsInBusiness
Years in business (string). prospect.create/upsert/update. Used when the operation is
prospect.create, prospect.upsert, and prospect.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

profileId
Account Engagement profile id. prospect.create/upsert/update. Used when the operation is
prospect.create, prospect.upsert, and prospect.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

textMessage
Plain-text email body for email.send (v5 textMessage). Used when the operation is
email.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

list_id
Static list id for membership.add. Required for list.membership.add.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

prospect_id
Prospect id for membership.add and email.send. Prospect id. JSON prospectId. Required
for list.membership.add and email.send.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

membership_id
List membership id for remove. List membership id from create/query. Required for
list.membership.remove.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

campaign_id
Alias of campaignId (bodyMap). Also required on email.send. Required for email.send.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

name
Email name in AE. Required for email.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

subject
Email subject. JSON subject. Required for email.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

html_message
Alias of htmlMessage (bodyMap) for email.send. Used when the operation is email.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

limit
campaign.list page size. Used when the operation is campaign.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

offset
campaign.list offset. Used when the operation is campaign.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

secondaryDeletedSearch
prospect.upsert: when true, also search deleted prospects. Boolean as string true,
false. Example: false. Used when the operation is prospect.upsert.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

secondary_deleted_search
Request-body parameter secondary_deleted_search for operation: prospect.upsert. Search
deleted when AMPSEA. Used when the operation is prospect.upsert.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

senderOptions
Sender options for email.send (v4 from_email+from_name or from_user_id; optional in v5).
Example: {"from_email":"a@b.com", "from_name":"Sales"}. Used when the operation is
email.send.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (provider JSON).

status
Value for this call.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code.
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
Default operation when input.operation is blank.
Required. The value is one of the listed choices.
Allowed values: prospect.create, prospect.upsert, prospect.get, prospect.update,
prospect.delete, list.membership.add, list.membership.remove, campaign.list, email.send,
visitor.get, form.get, trigger.listen. Default is prospect.get.

Access token
Stored as access_token. Salesforce access token with pardot_api. OAuth access token
minted outside this node. Authorization: Bearer. Never on INPUT. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Business unit id
Stored as business_unit_id. Pardot-Business-Unit-Id (Setup to Business Unit Setup). Sent
on every call as that header. Required by AE (error 89 if missing).
Required. The value is text.
Allowed values: text. There is no default.

Pardot version
Stored as pardot_version. 5 (default). Paths are /api/v5. v4 fallback is not
dual-stacked in.
Optional. The value is one of the listed choices.
Allowed values: 5 and 4. Default is 5.

Environment
Stored as env. prod to pi.pardot.com (this spec). sandbox to pi.demo.pardot.com is not
interpolated by.
Optional. The value is one of the listed choices.
Allowed values: prod and sandbox. Default is prod.

Senderoptions
Sender options for email.send (v4 from_email+from_name or from_user_id; optional in v5).
Example: {"from_email":"a@b.com", "from_name":"Sales"}.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 30.
Optional. The value is a number.
Allowed values: a number. Default is 30.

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
