LINKEDIN ADS

What this node is for

Official LinkedIn Marketing API on https://api.linkedin.com/rest/. NOT social share.
Bearer oauth_access_token. extraHeaders send Linkedin-Version: 202608 and
X-Restli-Protocol-Version: 2.0.0
(https://learn.microsoft.com/en-us/linkedin/marketing/versioning?view=li-lms-2026-08).

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the Access token on the Authorization header, with the prefix Bearer.

Calls go to https://api.linkedin.com/rest.

Every call also sends Linkedin-Version set to 202608 and X-Restli-Protocol-Version set
to 2.0.0.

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

account.list
List ad accounts the member can access. The node calls GET
https://api.linkedin.com/rest/adAccounts. The query string includes count, start, and q.

campaign.create
Create campaign. The node calls POST
https://api.linkedin.com/rest/adAccounts/{ad_account_id}/adCampaigns. Text in braces is
filled from the setting or the input field with that name. Required: ad_account_id,
name, type, campaignGroup, costType, runSchedule, and targetingCriteria. The body also
includes unitCost, objectiveType, and locale when those values are set.

campaign.get
Fetch one campaign. The node calls GET
https://api.linkedin.com/rest/adAccounts/{ad_account_id}/adCampaigns/{campaign_id}. Text
in braces is filled from the setting or the input field with that name. Required:
ad_account_id and campaign_id.

campaign.list
List/search campaigns. The node calls GET
https://api.linkedin.com/rest/adAccounts/{ad_account_id}/adCampaigns. Text in braces is
filled from the setting or the input field with that name. Required: ad_account_id. The
query string includes count, start, and q.

campaign.update
Partial update (Rest.li). The node calls POST
https://api.linkedin.com/rest/adAccounts/{ad_account_id}/adCampaigns/{campaign_id}. Text
in braces is filled from the setting or the input field with that name. Required:
ad_account_id, campaign_id, and patch.

creative.create
Create creative. The node calls POST
https://api.linkedin.com/rest/adAccounts/{ad_account_id}/creatives. Text in braces is
filled from the setting or the input field with that name. Required: ad_account_id,
campaign, and content. The body also includes status when those values are set.
Placement: status is placed at intendedStatus.

creative.list
List creatives. The node calls GET
https://api.linkedin.com/rest/adAccounts/{ad_account_id}/creatives. Text in braces is
filled from the setting or the input field with that name. Required: ad_account_id. The
query string includes count and start.

analytics.get
Spend/impressions/clicks. Use query tunneling if URL > max. The node calls GET
https://api.linkedin.com/rest/adAnalytics. Required: q, pivot, and timeGranularity. The
query string includes q, pivot, timeGranularity, fields, accounts, campaigns, and
dateRange.

audience.create
Empty DMP segment (rw_dmp_segments, Audiences program, not auto-granted with ads). Max
1, 000 segments/account. The node calls POST https://api.linkedin.com/rest/dmpSegments.
Required: name, type, account, and sourcePlatform. The body also includes destinations
when those values are set.

leadForm.list
List forms (Advertising API; not lead responses). The node calls GET
https://api.linkedin.com/rest/leadForms. Required: owner. The query string includes q,
owner, count, and start.

lead.get
Fetch submissions, Lead Sync permission required. The node calls GET
https://api.linkedin.com/rest/leadFormResponses. Required: account. The query string
includes q, account, form, count, and start.

conversion.upload
Conversions API. The node calls POST https://api.linkedin.com/rest/conversionEvents.
Required: conversion, conversionHappenedAt, and user. The body also includes eventId
when those values are set.

trigger.lead
Lead (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
Per-operation fields. Do not put oauth_access_token here. ad_account_id may come from
config.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: account.list (Account List), campaign.create (Campaign Create),
campaign.get (Campaign Get), campaign.list (Campaign List), campaign.update (Campaign
Update), creative.create (Creative Create), creative.list (Creative List), analytics.get
(Analytics Get), audience.create (Audience Create), leadForm.list (LeadForm List),
lead.get (Lead Get), conversion.upload (Conversion Upload), trigger.lead (Lead
(Incoming)). Default is account.list.

ad_account_id
Sponsored account URN or id. Path adAccounts/{ad_account_id}. Also config. Example:
123456. Required for campaign.create, campaign.get, campaign.list, campaign.update,
creative.create, and creative.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

count
Page size. Used when the operation is account.list, campaign.list, creative.list,
leadForm.list, and lead.get.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

start
Offset. Used when the operation is account.list, campaign.list, creative.list,
leadForm.list, and lead.get.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

q
Rest.li finder (e.g. analytics). Required for analytics.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

name
Campaign or audience name. campaign.create and audience.create. Required for
campaign.create and audience.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

type
Campaign type on campaign.create (SPONSORED_UPDATES, TEXT_AD,.) or DMP segment content
type on audience.create (USER, COMPANY, USER_LIST_UPLOAD, COMPANY_LIST_UPLOAD). Example:
USER. Required for campaign.create and audience.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

campaignGroup
Campaign group URN for campaign.create. Official campaignGroup. Required for
campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

costType
campaign.create costType. Required for campaign.create.
Optional. The value is text.
Allowed values: typical: CPM, CPC, CPV. Leave it empty to omit it.

runSchedule
Official runSchedule {start, end} epoch ms for campaign.create. Required for
campaign.create.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

targetingCriteria
Official targetingCriteria for campaign.create. Required for campaign.create.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

unitCost
Official unitCost {amount, currencyCode} for campaign.create. Used when the operation is
campaign.create.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

objectiveType
campaign.create objectiveType. Example: WEBSITE_VISIT, BRAND_AWARENESS. Used when the
operation is campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

locale
Official locale {country, language} for campaign.create. Used when the operation is
campaign.create.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

campaign_id
Campaign id path for campaign.get and campaign.update. Required for campaign.get and
campaign.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

patch
Rest.li patch {patch: {$set:.}} for campaign.update. Required for campaign.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

campaign
Creative campaign URN for creative.create. urn:li:sponsoredCampaign:. Required for
creative.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

status
Status: campaign status, or the creative intendedStatus on creative.create. Example:
ACTIVE. Used when the operation is creative.create. On creative.create the node places
it at intendedStatus.
Optional. The value is text.
Allowed values: ACTIVE, PAUSED, DRAFT. Leave it empty to omit it.

content
Creative content for creative.create (Creatives API; replaces the retired adCreativesV2
variables). Reference an existing post/share or inline ad content. Example:
{"reference":"urn:li:share:7012345678901234567"}. Required for creative.create.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

pivot
Analytics pivot e.g. CAMPAIGN. e.g. CAMPAIGN and CREATIVE. Required for analytics.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

timeGranularity
DAILY and MONTHLY. Required for analytics.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

fields
Metric names (max 20). Default may be impressions+clicks only. Used when the operation
is analytics.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

accounts
Account URNs for analytics. Used when the operation is analytics.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

campaigns
Campaign URNs for analytics. Used when the operation is analytics.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

dateRange
Analytics date range as the API documents. Used when the operation is analytics.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

account
urn:li:sponsoredAccount:. (leads/audience). Required for audience.create and lead.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

sourcePlatform
Where audience profiles come from, required by audience.create (POST /dmpSegments).
Example: DIRECT_API. Required for audience.create.
Optional. The value is text.
Allowed values: DIRECT_API, AGENCY_API, PARTNER_API, LIST_UPLOAD (LIST_UPLOAD with
_LIST_UPLOAD types). Leave it empty to omit it.

destinations
DMP destinations. Used when the operation is audience.create.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

owner
Lead form owner URN. Organization or ad account URN as required by Lead Forms finder.
Organization and account URN for notifications. Required for leadForm.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

form
urn:li:adForm:. Used when the operation is lead.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

conversion
Conversion URN for conversion.upload. Conversion URN and rule. Required for
conversion.upload.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

conversionHappenedAt
Event time epoch ms for conversion.upload. Required for conversion.upload.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

user
User identifiers for conversion.upload. Official user. Required for conversion.upload.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

eventId
Idempotency id for conversion.upload. Used when the operation is conversion.upload.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (provider JSON). Inbound
webhook events ( listen) emit normalized event data on output.

status
ACTIVE and PAUSED. ok.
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
Default operation when input.operation is blank. Selecting trigger.lead reveals
webhook_key (the webhook key), blocks the input port, and compiles as a
webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required. The value is one of the listed choices.
Allowed values: account.list (Account List), campaign.create (Campaign Create),
campaign.get (Campaign Get), campaign.list (Campaign List), campaign.update (Campaign
Update), creative.create (Creative Create), creative.list (Creative List), analytics.get
(Analytics Get), audience.create (Audience Create), leadForm.list (LeadForm List),
lead.get (Lead Get), conversion.upload (Conversion Upload), trigger.lead (Lead
(Incoming)). Default is account.list.

Access token
Stored as oauth_access_token. LinkedIn member access token with ads scopes. Sent as
Authorization: Bearer. Do not put it on the input. Engine must send Linkedin-Version:
202608. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Ad account id
Stored as ad_account_id. Numeric sponsored account id used in paths when input omits it.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 30.
Analytics may need more.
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
