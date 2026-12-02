META ADS

What this node is for

Use Meta Ads for Meta Marketing API v26.0, campaigns, ads, insights, Lead Ads. Pinned to the
version the Marketing API versioning page documents as current as of 2026-08-22
(https://developers.facebook.com/docs/marketing-api/overview/versioning/).

How it works

Paid ads + Lead Ads only. Never log access_token. The node sends access_token on the
Authorization header, using the prefix Bearer. Calls go to https://graph.facebook.com/v26.0.
Choose the operation in settings, or send operation on the input to override it for one run.
Fill the fields that operation needs. Secrets stay in settings. Do not put them on the input.
The listen operation is different. The node waits for the vendor to call in, and that callback
starts the workflow. Set the webhook key for that mode.

Operations

campaign.create
The call is POST /act_{ad_account_id}/campaigns. Required on this operation: ad_account_id,
name, special_ad_categories. Body fields: name, objective, status, special_ad_categories,
buying_type.

campaign.get
The call is GET /{id}. Required on this operation: id. Query fields: fields.

campaign.list
The call is GET /act_{ad_account_id}/campaigns. Required on this operation: ad_account_id. Query
fields: fields, limit, after.

campaign.update
The call is POST /{id}. Required on this operation: id. Body fields: name, status.

adset.create
The call is POST /act_{ad_account_id}/adsets. Required on this operation: ad_account_id, name,
campaign_id, billing_event, optimization_goal, targeting. Body fields: name, campaign_id,
daily_budget, lifetime_budget, billing_event, optimization_goal, targeting, start_time, status,
promoted_object.

adset.get
The call is GET /{id}. Required on this operation: id. Query fields: fields.

adset.list
The call is GET /act_{ad_account_id}/adsets. Required on this operation: ad_account_id. Query
fields: fields, limit, after.

ad.create
The call is POST /act_{ad_account_id}/ads. Required on this operation: ad_account_id, name,
adset_id, creative. Body fields: name, adset_id, creative, status.

ad.get
The call is GET /{id}. Required on this operation: id. Query fields: fields.

insights.get
The call is GET /{object_id}/insights. Required on this operation: object_id. Query fields:
fields, level, limit.

audience.create
The call is POST /act_{ad_account_id}/customaudiences. Required on this operation:
ad_account_id, name. Body fields: name, subtype, description, customer_file_source.

leadForm.list
The call is GET /{page_id}/leadgen_forms. Required on this operation: page_id. Query fields:
fields, limit, after.

lead.get
The call is GET /{id}. Required on this operation: id. Query fields: fields.

customConversion.create
The call is POST /act_{ad_account_id}/customconversions. Required on this operation:
ad_account_id, name, event_source_id, rule. Body fields: name, event_source_id, rule.

trigger.leadgen
This operation waits for an inbound webhook. It does not send an outbound request. Put the
webhook key in settings so the callback is routed to this node. The input port is not what
starts the run.

trigger.listen
This operation waits for an inbound webhook. It does not send an outbound request. Put the
webhook key in settings so the callback is routed to this node. The input port is not what
starts the run.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here.

operation
Overrides settings operation when non-blank. Accepted values: campaign.create or campaign.get or
campaign.list or campaign.update or adset.create or adset.get or adset.list or ad.create or
ad.get or insights.get or audience.create or leadForm.list or lead.get or
customConversion.create or trigger.leadgen or trigger.listen. trigger.leadgen / trigger.listen
(:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks
(blocks the canvas input port).
Optional. Text. The stored default is campaign.create.
Allowed values: campaign.

id
Graph object id for get/update/insights/lead.
Optional. Text.
Allowed values: text, as described above.

ad_account_id
Ad account id without act_ prefix. Path act_{ad_account_id}. Also settings. Example: 123456789.
Optional. Text.
Allowed values: text, as described above.

page_id
Page id for leadForm.list. Also settings.
Optional. Text.
Allowed values: text, as described above.

object_id
Insights object id (act_…, campaign, adset, ad).
Optional. Text.
Allowed values: text, as described above.

name
Campaign / adset / ad / audience / conversion name.
Optional. Text.
Allowed values: text, as described above.

objective
campaign.create objective. Typical: OUTCOME_TRAFFIC or OUTCOME_AWARENESS or OUTCOME_ENGAGEMENT
or OUTCOME_LEADS or OUTCOME_SALES.
Optional. Text.
Allowed values: text, as described above.

status
ACTIVE or PAUSED or DELETED or ARCHIVED for campaign/adset/ad.
Optional. Text.
Allowed values: text, as described above.

special_ad_categories
Required on campaign.create. Use [] when none. Official special_ad_categories.
Optional. A list.
Allowed values: a list, as described above.

buying_type
campaign.create buying_type. Typical: AUCTION.
Optional. Text.
Allowed values: text, as described above.

campaign_id
Campaign id for adset.create.
Optional. Text.
Allowed values: text, as described above.

adset_id
Ad set id for ad.create.
Optional. Text.
Allowed values: text, as described above.

daily_budget
Ad set daily budget in cents. Official daily_budget.
Optional. A number.
Allowed values: a number, as described above.

lifetime_budget
Ad set lifetime budget in cents.
Optional. A number.
Allowed values: a number, as described above.

billing_event
adset.create billing_event. Typical: IMPRESSIONS or LINK_CLICKS.
Optional. Text.
Allowed values: text, as described above.

optimization_goal
adset.create optimization_goal. Typical: REACH or LINK_CLICKS or LANDING_PAGE_VIEWS or
CONVERSATIONS.
Optional. Text.
Allowed values: text, as described above.

targeting
Official targeting {geo_locations, age_min, age_max, …} for adset.create.
Optional. An object.
Allowed values: an object, as described above.

start_time
ISO-8601 ad set start.
Optional. Text.
Allowed values: text, as described above.

promoted_object
Lead ads promoted object (Page / form).
Optional. An object.
Allowed values: an object, as described above.

creative
Ad creative {creative_id} or spec for ad.create.
Optional. An object.
Allowed values: an object, as described above.

fields
Comma-separated fields for get/list/insights/lead.
Optional. Text.
Allowed values: text, as described above.

limit
Page size; cap 100.
Optional. A number.
Allowed values: a number, as described above.

after
Graph cursor.
Optional. Text.
Allowed values: text, as described above.

level
insights level. Accepted values: account or campaign or adset or ad.
Optional. Text.
Allowed values: account or campaign or adset or ad.

subtype
audience.create e.g. CUSTOM. Do not upload raw emails.
Optional. Text.
Allowed values: text, as described above.

description
audience.create internal description.
Optional. Text.
Allowed values: text, as described above.

customer_file_source
As Custom Audience docs. Hashed identifiers only in later ops.
Optional. Text.
Allowed values: text, as described above.

event_source_id
Pixel or page id for customConversion.create.
Optional. Text.
Allowed values: text, as described above.

rule
customConversion.create rule JSON string.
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
Provider JSON. Size-capped. Never log secrets or raw PII.
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. Default operation when input.operation is blank. Accepted values:
campaign.create or campaign.get or campaign.list or campaign.update or adset.create or adset.get
or adset.list or ad.create or ad.get or insights.get or audience.create or leadForm.list or
lead.get or customConversion.create or trigger.leadgen or trigger.listen. Selecting
trigger.leadgen / trigger.listen (:listen role) reveals webhook_key (the webhook key) and
provider verification fields (app_secret, verify_token), blocks the canvas input port, and
starts the workflow when a webhook arrives or Activity MESSAGE Boundary Event.
Required. A choice. The stored default is campaign.list.
Allowed values: campaign.create (Campaign Create), campaign.get (Campaign Get), campaign.list
(Campaign List), campaign.update (Campaign Update), adset.create (Adset Create), adset.get
(Adset Get), adset.list (Adset List), ad.create (Ad Create), ad.get (Ad Get), insights.get
(Insights Get), audience.create (Audience Create), leadForm.list (LeadForm List), lead.get (Lead
Get), customConversion.create (CustomConversion Create), trigger.leadgen (Leadgen (Incoming)),
trigger.listen (Listen (Incoming)).

Access token
The stored name is access_token. User, System User, or Page token (a secret stored on the node).
Sent as Authorization: Bearer. Never log or place on input.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Ad account id
The stored name is ad_account_id. Numeric ad account id WITHOUT the act_ prefix (path
/act_{ad_account_id}/…). Used as path param when input omits it.
Optional. Text.
Allowed values: text, as described above.

Page id
The stored name is page_id. Page that owns Instant Forms / leadgen. Path param for leadForm.list
when input omits page_id.
Optional. Text.
Allowed values: text, as described above.

Timeout (seconds)
The stored name is timeout_seconds. Per-request HTTP timeout. Positive number; <=0 becomes 30.
Keep below the daemon invoke budget.
Optional. A number. The stored default is 30.
Allowed values: a number, as described above.

Webhook Key
The stored name is webhook_key. Engine Webhook API Key binding (the webhook key) routing inbound
HTTP webhooks to this node.
Optional. A webhook key.
Allowed values: a webhook key, as described above.
The form shows this when the operation is trigger.leadgen, trigger.listen. Use this when the
operation is a listen operation. It routes the inbound call to this node.

Meta App Secret
The stored name is app_secret. Meta App Secret for constant-time X-Hub-Signature-256 HMAC-SHA256
verification. Never logged.
Optional. A secret.
Allowed values: a secret, as described above.
The form shows this when the operation is trigger.leadgen, trigger.listen. This is a secret.
Keep it in settings. Do not send it on the input, and do not expect it in the output.

Webhook Verify Token
The stored name is verify_token. Shared verify token checked during Meta GET hub.mode=subscribe
handshake. Never logged.
Optional. A secret.
Allowed values: a secret, as described above.
The form shows this when the operation is trigger.leadgen, trigger.listen. This is a secret.
Keep it in settings. Do not send it on the input, and do not expect it in the output.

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
