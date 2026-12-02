META ADS

What this node is for

Official Meta Marketing API + Graph API v26.0 at https://graph.facebook.com/v26.0.
Pinned to the version the Marketing API versioning page documents as current as of
2026-08-22 (https://developers.facebook.com/docs/marketing-api/overview/versioning/).
Paid ads + Lead Ads only.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the Access token on the Authorization header, with the prefix Bearer.

Calls go to https://graph.facebook.com/v26.0.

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

Inbound calls are checked with the verification settings. A new subscription sends a
challenge request. The node answers it when the verify token matches the setting.

Meta documents the Marketing API on the Graph API. Campaigns, ad sets, and ads belong to
an ad account. Published examples may show a different Graph version. This node calls
the version in its base address.

Operations

campaign.create
Create campaign (name, objective/buying_type, status, special_ad_categories). The node
calls POST https://graph.facebook.com/v26.0/act_{ad_account_id}/campaigns. Text in
braces is filled from the setting or the input field with that name. Required:
ad_account_id, name, and special_ad_categories. The body also includes objective,
status, and buying_type when those values are set.

campaign.get
Read one campaign. The node calls GET https://graph.facebook.com/v26.0/{id}. Text in
braces is filled from the setting or the input field with that name. Required: id. The
query string includes fields.

campaign.list
Page campaigns (fields, limit, after). The node calls GET
https://graph.facebook.com/v26.0/act_{ad_account_id}/campaigns. Text in braces is filled
from the setting or the input field with that name. Required: ad_account_id. The query
string includes fields, limit, and after.

campaign.update
Update name/status/budget fields documented on Campaign. The node calls POST
https://graph.facebook.com/v26.0/{id}. Text in braces is filled from the setting or the
input field with that name. Required: id. The body also includes name and status when
those values are set.

adset.create
Create ad set (budget, targeting, campaign_id, optimization_goal). The node calls POST
https://graph.facebook.com/v26.0/act_{ad_account_id}/adsets. Text in braces is filled
from the setting or the input field with that name. Required: ad_account_id, name,
campaign_id, billing_event, optimization_goal, and targeting. The body also includes
daily_budget, lifetime_budget, start_time, status, and promoted_object when those values
are set.

adset.get
Read one ad set. The node calls GET https://graph.facebook.com/v26.0/{id}. Text in
braces is filled from the setting or the input field with that name. Required: id. The
query string includes fields.

adset.list
Page ad sets. The node calls GET
https://graph.facebook.com/v26.0/act_{ad_account_id}/adsets. Text in braces is filled
from the setting or the input field with that name. Required: ad_account_id. The query
string includes fields, limit, and after.

ad.create
Create ad (adset_id, creative, status). The node calls POST
https://graph.facebook.com/v26.0/act_{ad_account_id}/ads. Text in braces is filled from
the setting or the input field with that name. Required: ad_account_id, name, adset_id,
and creative. The body also includes status when those values are set.

ad.get
Read one ad. The node calls GET https://graph.facebook.com/v26.0/{id}. Text in braces is
filled from the setting or the input field with that name. Required: id. The query
string includes fields.

insights.get
Insights on campaign, ad set, ad, or act_{act_id}. The node calls GET
https://graph.facebook.com/v26.0/{object_id}/insights. Text in braces is filled from the
setting or the input field with that name. Required: object_id. The query string
includes fields, level, and limit.

audience.create
Create empty custom audience (then users via a later task; hashed PII only). The node
calls POST https://graph.facebook.com/v26.0/act_{ad_account_id}/customaudiences. Text in
braces is filled from the setting or the input field with that name. Required:
ad_account_id and name. The body also includes subtype, description, and
customer_file_source when those values are set.

leadForm.list
List Instant Forms on the Page. The node calls GET
https://graph.facebook.com/v26.0/{page_id}/leadgen_forms. Text in braces is filled from
the setting or the input field with that name. Required: page_id. The query string
includes fields, limit, and after.

lead.get
Retrieve one lead (fields=created_time, id, ad_id, form_id, field_data). The node calls
GET https://graph.facebook.com/v26.0/{id}. Text in braces is filled from the setting or
the input field with that name. Required: id. The query string includes fields.

customConversion.create
Create custom conversion. The node calls POST
https://graph.facebook.com/v26.0/act_{ad_account_id}/customconversions. Text in braces
is filled from the setting or the input field with that name. Required: ad_account_id,
name, event_source_id, and rule.

trigger.leadgen
Leadgen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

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
Allowed values: campaign.create (Campaign Create), campaign.get (Campaign Get),
campaign.list (Campaign List), campaign.update (Campaign Update), adset.create (Adset
Create), adset.get (Adset Get), adset.list (Adset List), ad.create (Ad Create), ad.get
(Ad Get), insights.get (Insights Get), audience.create (Audience Create), leadForm.list
(LeadForm List), lead.get (Lead Get), customConversion.create (CustomConversion Create),
trigger.leadgen (Leadgen (Incoming)), trigger.listen (Listen (Incoming)). Default is
campaign.create.

id
Graph object id for get/update/insights/lead. Required for campaign.get,
campaign.update, adset.get, ad.get, and lead.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

ad_account_id
Ad account id without act_ prefix. Path act_{ad_account_id}. Also config. Example:
123456789. Required for campaign.create, campaign.list, adset.create, adset.list,
ad.create, audience.create, and customConversion.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

page_id
Page id for leadForm.list. Also config. Page that owns Instant Forms and leadgen.
Overrides config page_id. Required for leadForm.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

object_id
Insights object id (act_., campaign, adset, ad). Required for insights.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

name
Campaign and adset and ad and audience and conversion name. Required for
campaign.create, adset.create, ad.create, audience.create, and customConversion.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

objective
campaign.create objective. Typical: OUTCOME_TRAFFIC, OUTCOME_AWARENESS,
OUTCOME_ENGAGEMENT, OUTCOME_LEADS, OUTCOME_SALES. Used when the operation is
campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

status
ACTIVE, PAUSED, DELETED, ARCHIVED for campaign/adset/ad. Used when the operation is
campaign.create, campaign.update, adset.create, and ad.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

special_ad_categories
Required on campaign.create. Use [] when none. Official special_ad_categories. Required
for campaign.create.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

buying_type
campaign.create buying_type. Typical: AUCTION. Used when the operation is
campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

campaign_id
Campaign id for adset.create. Parent campaign. Required for adset.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

adset_id
Ad set id for ad.create. Parent ad set. Required for ad.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

daily_budget
Ad set daily budget in cents. Official daily_budget. Used when the operation is
adset.create.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

lifetime_budget
Ad set lifetime budget in cents. Used when the operation is adset.create.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

billing_event
adset.create billing_event. Typical: IMPRESSIONS, LINK_CLICKS. Required for
adset.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

optimization_goal
adset.create optimization_goal. Typical: REACH, LINK_CLICKS, LANDING_PAGE_VIEWS,
CONVERSATIONS. Required for adset.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

targeting
Official targeting {geo_locations, age_min, age_max,.} for adset.create. Required for
adset.create.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

start_time
ISO-8601 ad set start. Used when the operation is adset.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

promoted_object
Lead ads promoted object (Page and form). Page and form promoted object. Used when the
operation is adset.create.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

creative
Ad creative {creative_id} or spec for ad.create. Required for ad.create.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

fields
Comma-separated fields for get/list/insights/lead. Used by 8 operations, including
campaign.get, campaign.list, adset.get, and adset.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

limit
Page size; cap 100. Cap 100. Used when the operation is campaign.list, adset.list,
insights.get, and leadForm.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

after
Graph cursor. Used when the operation is campaign.list, adset.list, and leadForm.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

level
insights level. campaign and adset and ad. Used when the operation is insights.get.
Optional. The value is text.
Allowed values: account, campaign, adset, ad. Leave it empty to omit it.

subtype
audience.create e.g. CUSTOM. Do not upload raw emails. Used when the operation is
audience.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

description
audience.create internal description. Used when the operation is audience.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

customer_file_source
As Custom Audience docs. Hashed identifiers only in later ops. Used when the operation
is audience.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

event_source_id
Pixel or page id for customConversion.create. Required for customConversion.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

rule
customConversion.create rule JSON string. Event rule JSON as documented. Required for
customConversion.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (provider JSON). Inbound
webhook events ( listen) emit normalized event data on output.

status
PAUSED recommended on create. ACTIVE and PAUSED and DELETED and ARCHIVED. Default
PAUSED. ok.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code. Graph status.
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
Default operation when input.operation is blank. Selecting trigger.leadgen and
trigger.listen reveals webhook_key (the webhook key) and provider verification fields
(app_secret, verify_token), blocks the input port, and compiles as a webhook-triggered
Message Start or Activity MESSAGE Boundary Event.
Required. The value is one of the listed choices.
Allowed values: campaign.create (Campaign Create), campaign.get (Campaign Get),
campaign.list (Campaign List), campaign.update (Campaign Update), adset.create (Adset
Create), adset.get (Adset Get), adset.list (Adset List), ad.create (Ad Create), ad.get
(Ad Get), insights.get (Insights Get), audience.create (Audience Create), leadForm.list
(LeadForm List), lead.get (Lead Get), customConversion.create (CustomConversion Create),
trigger.leadgen (Leadgen (Incoming)), trigger.listen (Listen (Incoming)). Default is
campaign.list.

Access token
Stored as access_token. User, System User, or Page token. OAuth access token minted
outside this node. Sent as Authorization: Bearer. Do not put it on the input. This is a
secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Ad account id
Stored as ad_account_id. Numeric ad account id WITHOUT the act_ prefix (path
/act_{ad_account_id}/.). Used as path param when INPUT omits it.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Page id
Stored as page_id. Page that owns Instant Forms and leadgen. Path param for
leadForm.list when INPUT omits page_id.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 30.
Optional. The value is a number.
Allowed values: a number. Default is 30.

Webhook Key
Stored as webhook_key. The webhook key that routes an inbound call to this node.
Optional. The value is a webhook key.
Allowed values: a webhook key. Leave it empty to omit it.

Meta App Secret
Stored as app_secret. Meta App Secret for constant-time X-Hub-Signature-256 HMAC-SHA256
verification. Never logged.
Optional. The value is a secret.
Allowed values: a secret. Leave it empty to omit it.

Webhook Verify Token
Stored as verify_token. Shared verify token checked during Meta GET hub.mode=subscribe
handshake. Never logged. This is a secret.
Optional. The value is a secret.
Allowed values: a secret. Leave it empty to omit it.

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
