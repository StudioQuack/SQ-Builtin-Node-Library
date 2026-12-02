LINKEDIN ADS

What this node is for

Use LinkedIn Ads for LinkedIn Marketing API 202608, ad accounts, campaigns, creatives,
conversions. NOT social share.

How it works

Bearer oauth_access_token. Leads are PII. The node sends oauth_access_token on the Authorization
header, using the prefix Bearer. Calls go to https://api.linkedin.com/rest. Every call also
sends Linkedin-Version set to 202608, X-Restli-Protocol-Version set to 2.0.0. Choose the
operation in settings, or send operation on the input to override it for one run. Fill the
fields that operation needs. Secrets stay in settings. Do not put them on the input. The listen
operation is different. The node waits for the vendor to call in, and that callback starts the
workflow. Set the webhook key for that mode. The vendor versioning page lists November 2026,
header value 202611, as the latest version. This node sends Linkedin-Version 202608 on every
call. The product sends 202608 even when the vendor page shows a newer version.

Operations

account.list
The call is GET /adAccounts. This operation does not mark an extra required field beyond the
credential and the operation name. Query fields: count, start, q.

campaign.create
The call is POST /adAccounts/{ad_account_id}/adCampaigns. Required on this operation:
ad_account_id, name, type, campaignGroup, costType, runSchedule, targetingCriteria. Body fields:
name, type, campaignGroup, costType, runSchedule, targetingCriteria, unitCost, objectiveType,
locale.

campaign.get
The call is GET /adAccounts/{ad_account_id}/adCampaigns/{campaign_id}. Required on this
operation: ad_account_id, campaign_id.

campaign.list
The call is GET /adAccounts/{ad_account_id}/adCampaigns. Required on this operation:
ad_account_id. Query fields: count, start, q.

campaign.update
The call is POST /adAccounts/{ad_account_id}/adCampaigns/{campaign_id}. Required on this
operation: ad_account_id, campaign_id, patch. Body fields: patch.

creative.create
The call is POST /adAccounts/{ad_account_id}/creatives. Required on this operation:
ad_account_id, campaign, content. Body fields: campaign, status, content.

creative.list
The call is GET /adAccounts/{ad_account_id}/creatives. Required on this operation:
ad_account_id. Query fields: count, start.

analytics.get
The call is GET /adAnalytics. Required on this operation: q, pivot, timeGranularity. Query
fields: q, pivot, timeGranularity, fields, accounts, campaigns, dateRange.

audience.create
The call is POST /dmpSegments. Required on this operation: name, type, account, sourcePlatform.
Body fields: name, type, account, sourcePlatform, destinations.

leadForm.list
The call is GET /leadForms. Required on this operation: owner. Query fields: q, owner, count,
start.

lead.get
The call is GET /leadFormResponses. Required on this operation: account. Query fields: q,
account, form, count, start.

conversion.upload
The call is POST /conversionEvents. Required on this operation: conversion,
conversionHappenedAt, user. Body fields: conversion, conversionHappenedAt, user, eventId.

trigger.lead
This operation waits for an inbound webhook. It does not send an outbound request. Put the
webhook key in settings so the callback is routed to this node. The input port is not what
starts the run.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put oauth_access_token
here. ad_account_id may come from settings. Example: {"operation":"account.list"}.

operation
Overrides settings. EXACT Marketing API verbs including trigger.lead. trigger.lead (:listen
role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks
the canvas input port).
Optional. Text. The stored default is account.list.
Allowed values: text, as described above.

ad_account_id
Sponsored account URN or id. Path adAccounts/{ad_account_id}. Also settings. Example: 123456.
Optional. Text.
Allowed values: text, as described above.

count
Page size.
Optional. A number.
Allowed values: a number, as described above.

start
Offset.
Optional. A number.
Allowed values: a number, as described above.

q
Rest.li finder (e.g. analytics).
Optional. Text.
Allowed values: text, as described above.

name
Campaign or audience name. campaign.create / audience.create.
Optional. Text.
Allowed values: text, as described above.

type
Campaign type on campaign.create (SPONSORED_UPDATES, TEXT_AD, …) or DMP segment content type on
audience.create (USER or COMPANY or USER_LIST_UPLOAD or COMPANY_LIST_UPLOAD). Example: USER.
Optional. Text.
Allowed values: text, as described above.

campaignGroup
Campaign group URN for campaign.create. Official campaignGroup.
Optional. Text.
Allowed values: text, as described above.

costType
campaign.create costType. EXACT typical: CPM or CPC or CPV.
Optional. Text.
Allowed values: text, as described above.

runSchedule
Official runSchedule {start, end} epoch ms for campaign.create.
Optional. An object.
Allowed values: an object, as described above.

targetingCriteria
Official targetingCriteria for campaign.create.
Optional. An object.
Allowed values: an object, as described above.

unitCost
Official unitCost {amount, currencyCode} for campaign.create.
Optional. An object.
Allowed values: an object, as described above.

objectiveType
campaign.create objectiveType. Example: WEBSITE_VISIT or BRAND_AWARENESS.
Optional. Text.
Allowed values: text, as described above.

locale
Official locale {country, language} for campaign.create.
Optional. An object.
Allowed values: an object, as described above.

campaign_id
Campaign id path for campaign.get / campaign.update.
Optional. Text.
Allowed values: text, as described above.

patch
Rest.li patch {patch: {$set: …}} for campaign.update.
Optional. An object.
Allowed values: an object, as described above.

campaign
Creative campaign URN for creative.create.
Optional. Text.
Allowed values: text, as described above.

status
Status: campaign status, or the creative intendedStatus on creative.create. Accepted values:
ACTIVE or PAUSED or DRAFT. Example: ACTIVE.
Optional. Text.
Allowed values: ACTIVE or PAUSED or DRAFT.

content
Creative content for creative.create (Creatives API; replaces the retired adCreativesV2
variables). Reference an existing post/share or inline ad content. Example:
{"reference":"urn:li:share:7012345678901234567"}.
Optional. An object.
Allowed values: an object, as described above.

pivot
Analytics pivot e.g. CAMPAIGN.
Optional. Text.
Allowed values: text, as described above.

timeGranularity
DAILY / MONTHLY.
Optional. Text.
Allowed values: text, as described above.

fields
Metric names (max 20).
Optional. Text.
Allowed values: text, as described above.

accounts
Account URNs for analytics.
Optional. Text.
Allowed values: text, as described above.

campaigns
Campaign URNs for analytics.
Optional. Text.
Allowed values: text, as described above.

dateRange
Analytics date range as the API documents.
Optional. Text.
Allowed values: text, as described above.

account
urn:li:sponsoredAccount:… (leads/audience).
Optional. Text.
Allowed values: text, as described above.

sourcePlatform
Where audience profiles come from, required by audience.create (POST /dmpSegments). Accepted
values: DIRECT_API or AGENCY_API or PARTNER_API or LIST_UPLOAD (LIST_UPLOAD with _LIST_UPLOAD
types). Example: DIRECT_API.
Optional. Text.
Allowed values: DIRECT_API or AGENCY_API or PARTNER_API or LIST_UPLOAD (LIST_UPLOAD with
_LIST_UPLOAD types).

destinations
DMP destinations.
Optional. An object.
Allowed values: an object, as described above.

owner
Lead form owner URN.
Optional. Text.
Allowed values: text, as described above.

form
urn:li:adForm:…
Optional. Text.
Allowed values: text, as described above.

conversion
Conversion URN for conversion.upload.
Optional. Text.
Allowed values: text, as described above.

conversionHappenedAt
Event time epoch ms for conversion.upload.
Optional. A number.
Allowed values: a number, as described above.

user
User identifiers for conversion.upload. Official user.
Optional. An object.
Allowed values: an object, as described above.

eventId
Idempotency id for conversion.upload.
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
The stored name is operation. Default operation when input.operation is blank. EXACT ads verbs.
Selecting trigger.lead (:listen role) reveals webhook_key (the webhook key), blocks the canvas
input port, and starts the workflow when a webhook arrives or Activity MESSAGE Boundary Event.
Required. A choice. The stored default is account.list.
Allowed values: account.list (Account List), campaign.create (Campaign Create), campaign.get
(Campaign Get), campaign.list (Campaign List), campaign.update (Campaign Update),
creative.create (Creative Create), creative.list (Creative List), analytics.get (Analytics Get),
audience.create (Audience Create), leadForm.list (LeadForm List), lead.get (Lead Get),
conversion.upload (Conversion Upload), trigger.lead (Lead (Incoming)).

Access token
The stored name is oauth_access_token. LinkedIn member access token with ads scopes (a secret
stored on the node). Sent as Authorization: Bearer. Never log or place on input. Engine must
send Linkedin-Version: 202608.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Ad account id
The stored name is ad_account_id. Numeric sponsored account id used in paths when input omits
it.
Optional. Text.
Allowed values: text, as described above.

Timeout (seconds)
The stored name is timeout_seconds. Per-request HTTP timeout. Positive number; <=0 becomes 30.
Analytics may need more.
Optional. A number. The stored default is 30.
Allowed values: a number, as described above.

Webhook Key
The stored name is webhook_key. Engine Webhook API Key binding (the webhook key) routing inbound
HTTP webhooks to this node.
Optional. A webhook key.
Allowed values: a webhook key, as described above.
The form shows this when the operation is trigger.lead. Use this when the operation is a listen
operation. It routes the inbound call to this node.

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
