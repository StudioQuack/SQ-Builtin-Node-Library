LEMLIST

What this node is for

Official lemlist REST v2 at https://api.lemlist.com/api. HTTP Basic empty-user + api_key
password. LinkedIn profile URL fields are operator-supplied data only, this node does
not scrape LinkedIn; operator must honor LinkedIn terms.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the API key as the username for HTTP basic authentication.

Calls go to https://api.lemlist.com/api.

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

lead.create
Create lead in a campaign. The node calls POST
https://api.lemlist.com/api/campaigns/{campaign_id}/leads/. Text in braces is filled
from the setting or the input field with that name. Required: campaign_id. The body also
includes email, firstName, lastName, companyName, jobTitle, linkedinUrl, phone,
companyDomain, timezone, and custom_variables when those values are set. The query
string includes deduplicate, linkedinEnrichment, findEmail, verifyEmail, and findPhone.

lead.get
Fetch lead. The node calls GET https://api.lemlist.com/api/leads/{email_or_id}. Text in
braces is filled from the setting or the input field with that name. Required:
email_or_id.

lead.delete
Remove from campaign. The node calls DELETE
https://api.lemlist.com/api/campaigns/{campaign_id}/leads/{email_or_id}. Text in braces
is filled from the setting or the input field with that name. Required: campaign_id and
email_or_id. The query string includes action.

lead.unsubscribe
Permanent unsubscribe. The node calls DELETE
https://api.lemlist.com/api/campaigns/{campaign_id}/leads/{email}. Text in braces is
filled from the setting or the input field with that name. Required: campaign_id and
email.

campaign.list
List campaigns, send version=v2. The node calls GET
https://api.lemlist.com/api/campaigns. The query string includes version, page, and
limit.

campaign.stats
One campaign's stats. The node calls GET
https://api.lemlist.com/api/campaigns/{campaign_id}/stats. Text in braces is filled from
the setting or the input field with that name. Required: campaign_id.

activity.list
Activity history (filter by type/campaign). The node calls GET
https://api.lemlist.com/api/activities. The query string includes campaign_id, type,
limit, and offset.

enrichment.get
Poll a prior enrich job (202 = in progress). The node calls GET
https://api.lemlist.com/api/enrich/{enrichment_id}. Text in braces is filled from the
setting or the input field with that name. Required: enrichment_id.

enrichment.enrichLead
Enrich an existing lead (credits; query flags). The node calls POST
https://api.lemlist.com/api/leads/{lead_id}/enrich. Text in braces is filled from the
setting or the input field with that name. Required: lead_id. The query string includes
findEmail, verifyEmail, linkedinEnrichment, and findPhone.

enrichment.enrichPerson
Find email and phone and LinkedIn from inputs. The node calls POST
https://api.lemlist.com/api/enrich. The query string includes findEmail, verifyEmail,
linkedinEnrichment, findPhone, email, linkedinUrl, firstName, lastName, companyName,
companyDomain, and jobTitle.

team.get
Team info. The node calls GET https://api.lemlist.com/api/team.

team.credits
Remaining enrichment credits. The node calls GET
https://api.lemlist.com/api/team/credits.

unsubscribe.add
Add email or domain. The node calls POST
https://api.lemlist.com/api/v2/unsubscribes/variables/{value}. Text in braces is filled
from the setting or the input field with that name. Required: value.

unsubscribe.delete
Remove from list. The node calls DELETE
https://api.lemlist.com/api/v2/unsubscribes/variables/{value}. Text in braces is filled
from the setting or the input field with that name. Required: value.

unsubscribe.list
List unsubscribes, version=v2 if required. The node calls GET
https://api.lemlist.com/api/v2/unsubscribes/variables. The query string includes limit
and offset.

trigger.listen
Listen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
Per-operation fields. Do not put api_key here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: lead.create (Lead Create), lead.get (Lead Get), lead.delete (Lead
Delete), lead.unsubscribe (Lead Unsubscribe), campaign.list (Campaign List),
campaign.stats (Campaign Stats), activity.list (Activity List), enrichment.get
(Enrichment Get), enrichment.enrichLead (Enrichment EnrichLead), enrichment.enrichPerson
(Enrichment EnrichPerson), team.get (Team Get), team.credits (Team Credits),
unsubscribe.add (Unsubscribe Add), unsubscribe.delete (Unsubscribe Delete),
unsubscribe.list (Unsubscribe List), trigger.listen (Listen (Incoming)). Default is
lead.create.

campaign_id
Campaign id for lead.create and lead.delete and lead.unsubscribe and campaign.stats and
activity.list. Required for lead.create, lead.delete, lead.unsubscribe, and
campaign.stats.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

email
Lead email. lead.create and lead.unsubscribe (with campaign_id) and enrichPerson.
unsubscribe.add and unsubscribe.delete also accept this when value is blank. Required
for lead.unsubscribe.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

email_or_id
Lead email or id for lead.get and lead.delete. Email or lead id. Lead identity. Required
for lead.get and lead.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

firstName
Official firstName for lead.create and enrichPerson. Used when the operation is
lead.create and enrichment.enrichPerson.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

lastName
Official lastName for lead.create and enrichPerson. Used when the operation is
lead.create and enrichment.enrichPerson.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

companyName
Official companyName for lead.create. Used when the operation is lead.create and
enrichment.enrichPerson.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

jobTitle
Official jobTitle for lead.create. Used when the operation is lead.create and
enrichment.enrichPerson.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

linkedinUrl
Official linkedinUrl for lead.create and enrichPerson. Used when the operation is
lead.create and enrichment.enrichPerson.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

phone
Official phone for lead.create. Used when the operation is lead.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

companyDomain
Official companyDomain for lead.create and enrichPerson. Used when the operation is
lead.create and enrichment.enrichPerson.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

timezone
Official timezone for lead.create. Example: America/New_York. Used when the operation is
lead.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

custom_variables
Extra lead variables for lead.create. Extra keys stored as campaign variables. Used when
the operation is lead.create.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

deduplicate
lead.create query deduplicate. Query: skip if email exists in other campaigns. Used when
the operation is lead.create.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

linkedinEnrichment
Query/body: credits. LinkedIn ToS on caller. Used when the operation is lead.create,
enrichment.enrichLead, and enrichment.enrichPerson.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

findEmail
Enrich flag. Used when the operation is lead.create, enrichment.enrichLead, and
enrichment.enrichPerson.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

verifyEmail
Enrich flag. Used when the operation is lead.create, enrichment.enrichLead, and
enrichment.enrichPerson.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

findPhone
Enrich flag. Used when the operation is lead.create, enrichment.enrichLead, and
enrichment.enrichPerson.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

findLinkedin
Legacy alias of linkedinEnrichment for enrichPerson. The wire flag is
linkedinEnrichment.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

value
Unsubscribe variable for unsubscribe.add and unsubscribe.delete: email, domain, LinkedIn
URL, or phone. email or domain fills this when blank. Example: john.doe@example.com.
Required for unsubscribe.add and unsubscribe.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

lead_id
Existing lead for enrichLead. Required for enrichment.enrichLead.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

enrichment_id
Job id for enrichment.get. Job id from enrich response. Required for enrichment.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

version
Send v2 on list endpoints that default to v1. Used when the operation is campaign.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

page
Pagination. Pagination as documented. Used when the operation is campaign.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

limit
Page size. Used when the operation is campaign.list, activity.list, and
unsubscribe.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

offset
Offset. Offset if documented. Used when the operation is activity.list and
unsubscribe.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

type
Activity type filter. Used when the operation is activity.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

domain
Domain for unsubscribe.add and unsubscribe.delete when value and email are blank.
Example: example.com.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

action
lead.delete query action. Typical: remove, delete. Used when the operation is
lead.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

find_email
Legacy alias of findEmail for enrichment.enrichLead and enrichPerson. The wire flag is
the findEmail query parameter.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

find_phone
Legacy alias of findPhone for enrichment.enrichLead and enrichPerson. The wire flag is
the findPhone query parameter.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

linkedin_enrichment
Legacy alias of linkedinEnrichment. The wire flag is the linkedinEnrichment query
parameter.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (provider JSON). Inbound
webhook events ( listen) emit normalized event data on output.

status
Value for this call.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code. Provider status.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON. Do not log emails, phones, or secrets.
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
Allowed values: lead.create (Lead Create), lead.get (Lead Get), lead.delete (Lead
Delete), lead.unsubscribe (Lead Unsubscribe), campaign.list (Campaign List),
campaign.stats (Campaign Stats), activity.list (Activity List), enrichment.get
(Enrichment Get), enrichment.enrichLead (Enrichment EnrichLead), enrichment.enrichPerson
(Enrichment EnrichPerson), team.get (Team Get), team.credits (Team Credits),
unsubscribe.add (Unsubscribe Add), unsubscribe.delete (Unsubscribe Delete),
unsubscribe.list (Unsubscribe List), trigger.listen (Listen (Incoming)). Default is
campaign.list.

API key
Stored as api_key. lemlist integration key. HTTP Basic password with empty username. Do
not put it on the input. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 30.
Enrichment may need the full window.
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
