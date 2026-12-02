LEMLIST

What this node is for

Use Lemlist for REST v2, campaigns, leads, enrichment. HTTP Basic empty-user + api_key password.

How it works

LinkedIn profile URL fields are operator-supplied data only, this node does not scrape LinkedIn;
operator must honor LinkedIn terms. Customer owns the lemlist account. The node signs the call
with HTTP Basic authentication using api_key. Calls go to https://api.lemlist.com/api. Choose
the operation in settings, or send operation on the input to override it for one run. Fill the
fields that operation needs. Secrets stay in settings. Do not put them on the input. The listen
operation is different. The node waits for the vendor to call in, and that callback starts the
workflow. Set the webhook key for that mode.

Operations

lead.create
The call is POST /campaigns/{campaign_id}/leads/. Required on this operation: campaign_id. Query
fields: deduplicate, linkedinEnrichment, findEmail, verifyEmail, findPhone. Body fields: email,
firstName, lastName, companyName, jobTitle, linkedinUrl, phone, companyDomain, timezone,
custom_variables.

lead.get
The call is GET /leads/{email_or_id}. Required on this operation: email_or_id.

lead.delete
The call is DELETE /campaigns/{campaign_id}/leads/{email_or_id}. Required on this operation:
campaign_id, email_or_id. Query fields: action.

lead.unsubscribe
The call is DELETE /campaigns/{campaign_id}/leads/{email}. Required on this operation:
campaign_id, email.

campaign.list
The call is GET /campaigns. This operation does not mark an extra required field beyond the
credential and the operation name. Query fields: version, page, limit.

campaign.stats
The call is GET /campaigns/{campaign_id}/stats. Required on this operation: campaign_id.

activity.list
The call is GET /activities. This operation does not mark an extra required field beyond the
credential and the operation name. Query fields: campaign_id, type, limit, offset.

enrichment.get
The call is GET /enrich/{enrichment_id}. Required on this operation: enrichment_id.

enrichment.enrichLead
The call is POST /leads/{lead_id}/enrich. Required on this operation: lead_id. Query fields:
findEmail, verifyEmail, linkedinEnrichment, findPhone.

enrichment.enrichPerson
The call is POST /enrich. This operation does not mark an extra required field beyond the
credential and the operation name. Query fields: findEmail, verifyEmail, linkedinEnrichment,
findPhone, email, linkedinUrl, firstName, lastName, companyName, companyDomain, jobTitle.

team.get
The call is GET /team. This operation does not mark an extra required field beyond the
credential and the operation name.

team.credits
The call is GET /team/credits. This operation does not mark an extra required field beyond the
credential and the operation name.

unsubscribe.add
The call is POST /v2/unsubscribes/variables/{value}. Required on this operation: value.

unsubscribe.delete
The call is DELETE /v2/unsubscribes/variables/{value}. Required on this operation: value.

unsubscribe.list
The call is GET /v2/unsubscribes/variables. This operation does not mark an extra required field
beyond the credential and the operation name. Query fields: limit, offset.

trigger.listen
This operation waits for an inbound webhook. It does not send an outbound request. Put the
webhook key in settings so the callback is routed to this node. The input port is not what
starts the run.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put api_key here. Send
version=v2 on campaign.list. Example: {"operation":"campaign.list","version":"v2"}.

operation
Overrides settings operation when non-blank. Use one of the operation names this node accepts,
including trigger.listen. trigger.listen (:listen role) is configured on the node via
webhook_key (the webhook key) for inbound webhooks (blocks the canvas input port).
Optional. Text. The stored default is lead.create.
Allowed values: text, as described above.

campaign_id
Campaign id for lead.create / lead.delete / lead.unsubscribe / campaign.stats / activity.list.
Optional. Text.
Allowed values: text, as described above.

email
Lead email. lead.create / lead.unsubscribe (with campaign_id) / enrichPerson. unsubscribe.add
and unsubscribe.delete also accept this when value is blank.
Optional. Text.
Allowed values: text, as described above.

email_or_id
Lead email or id for lead.get / lead.delete.
Optional. Text.
Allowed values: text, as described above.

firstName
Official firstName for lead.create / enrichPerson.
Optional. Text.
Allowed values: text, as described above.

lastName
Official lastName for lead.create / enrichPerson.
Optional. Text.
Allowed values: text, as described above.

companyName
Official companyName for lead.create.
Optional. Text.
Allowed values: text, as described above.

jobTitle
Official jobTitle for lead.create.
Optional. Text.
Allowed values: text, as described above.

linkedinUrl
Official linkedinUrl for lead.create / enrichPerson.
Optional. Text.
Allowed values: text, as described above.

phone
Official phone for lead.create.
Optional. Text.
Allowed values: text, as described above.

companyDomain
Official companyDomain for lead.create / enrichPerson.
Optional. Text.
Allowed values: text, as described above.

timezone
Official timezone for lead.create. Example: America/New_York.
Optional. Text.
Allowed values: text, as described above.

custom_variables
Extra lead variables for lead.create.
Optional. An object.
Allowed values: an object, as described above.

deduplicate
lead.create query deduplicate.
Optional. Yes or no. The stored default is false.
Allowed values: yes or no, as described above.

linkedinEnrichment
Query/body: credits. LinkedIn ToS on caller.
Optional. Yes or no. The stored default is false.
Allowed values: yes or no, as described above.

findEmail
Enrich flag.
Optional. Yes or no. The stored default is false.
Allowed values: yes or no, as described above.

verifyEmail
Enrich flag.
Optional. Yes or no. The stored default is false.
Allowed values: yes or no, as described above.

findPhone
Enrich flag.
Optional. Yes or no. The stored default is false.
Allowed values: yes or no, as described above.

findLinkedin
Legacy alias of linkedinEnrichment for enrichPerson. The wire flag is linkedinEnrichment.
Optional. Yes or no. The stored default is false.
Allowed values: yes or no, as described above.

value
Unsubscribe variable for unsubscribe.add / unsubscribe.delete: email, domain, LinkedIn URL, or
phone. email or domain fills this when blank. Example: john.doe@example.com.
Optional. Text.
Allowed values: text, as described above.

lead_id
Existing lead for enrichLead.
Optional. Text.
Allowed values: text, as described above.

enrichment_id
Job id for enrichment.get.
Optional. Text.
Allowed values: text, as described above.

version
Send v2 on list endpoints that default to v1.
Optional. Text.
Allowed values: text, as described above.

page
Pagination.
Optional. A number.
Allowed values: a number, as described above.

limit
Page size.
Optional. A number.
Allowed values: a number, as described above.

offset
Offset.
Optional. A number.
Allowed values: a number, as described above.

type
Activity type filter.
Optional. Text.
Allowed values: text, as described above.

domain
Domain for unsubscribe.add / unsubscribe.delete when value and email are blank. Example:
example.com.
Optional. Text.
Allowed values: text, as described above.

action
lead.delete query action. Typical: remove or delete.
Optional. Text.
Allowed values: text, as described above.

find_email
Legacy alias of findEmail for enrichment.enrichLead / enrichPerson. The wire flag is the
findEmail query parameter.
Optional. Text.
Allowed values: text, as described above.

find_phone
Legacy alias of findPhone for enrichment.enrichLead / enrichPerson. The wire flag is the
findPhone query parameter.
Optional. Text.
Allowed values: text, as described above.

linkedin_enrichment
Legacy alias of linkedinEnrichment. The wire flag is the linkedinEnrichment query parameter.
Optional. Text.
Allowed values: text, as described above.

Output port: output

You receive one object on this port. Success: status=ok, http_status, data (provider JSON).
Inbound webhook events (:listen) emit normalized event data on output. A failed call raises an
error the workflow can catch on an error boundary.

status
Exact 'ok' on HTTP 2xx.
Optional. Text.
Allowed values: text, as described above.

http_status
Upstream status code.
Optional. A number.
Allowed values: a number, as described above.

data
Provider JSON. Do not log emails, phones, or secrets.
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. Default operation when input.operation is blank. EXACT lemlist
verbs. Selecting trigger.listen (:listen role) reveals webhook_key (the webhook key), blocks the
canvas input port, and starts the workflow when a webhook arrives or Activity MESSAGE Boundary
Event.
Required. A choice. The stored default is campaign.list.
Allowed values: lead.create (Lead Create), lead.get (Lead Get), lead.delete (Lead Delete),
lead.unsubscribe (Lead Unsubscribe), campaign.list (Campaign List), campaign.stats (Campaign
Stats), activity.list (Activity List), enrichment.get (Enrichment Get), enrichment.enrichLead
(Enrichment EnrichLead), enrichment.enrichPerson (Enrichment EnrichPerson), team.get (Team Get),
team.credits (Team Credits), unsubscribe.add (Unsubscribe Add), unsubscribe.delete (Unsubscribe
Delete), unsubscribe.list (Unsubscribe List), trigger.listen (Listen (Incoming)).

API key
The stored name is api_key. lemlist integration key (a secret stored on the node). HTTP Basic
password with empty username. Never log or place on input.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Timeout (seconds)
The stored name is timeout_seconds. Per-request HTTP timeout. Positive number; <=0 becomes 30.
Enrichment may need the full window.
Optional. A number. The stored default is 30.
Allowed values: a number, as described above.

Webhook Key
The stored name is webhook_key. Engine Webhook API Key binding (the webhook key) routing inbound
HTTP webhooks to this node.
Optional. A webhook key.
Allowed values: a webhook key, as described above.
The form shows this when the operation is trigger.listen. Use this when the operation is a
listen operation. It routes the inbound call to this node.

When the call fails

On success, status is ok. data is the payload when the operation returns one. http_status is
present when the call used HTTP, and it is absent for work that stays inside the workflow. A
failed call raises an error the workflow can catch on an error boundary. Look for INVALID_INPUT
when a required field is missing or a value is not allowed, AUTH_FAILED when the credential was
rejected, RATE_LIMITED when the service is throttling, HTTP_ followed by the status when the
service returned an error status, REQUEST_FAILED when the call could not be completed. The error
does not include secrets. Check the operation, the required fields for that operation, the
credential, and the identifiers the call needs, such as an id or a host. If the service returns
a message inside data, read that message before you retry. If the status is unauthorized or
forbidden, replace the credential in settings. Do not paste it into the input.
