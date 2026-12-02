SNAPCHAT ADS

What this node is for

This node is for Snapchat Ads. Snap Marketing API v1, campaigns, ads, stats, conversions.
Official Snap Marketing API v1 at https://adsapi.snapchat.com/v1 plus CAPI v3 at https://tr.snapchat.com.
Docs: https://developers.snap.com/marketing-api/home.
https://developers.snap.com/marketing-api/Conversions-API/Parameters.
Create operations take official campaigns/adsquads/ads/creatives arrays.
conversion.upload takes data[] + test_event_code.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting access_token is sent on the Authorization header as Bearer, then the token.
The base address is https://adsapi.snapchat.com/v1.

Operations

organization.list
GET https://adsapi.snapchat.com/v1/me/organizations
Required fields: none.
Query fields: with_ad_accounts.

campaign.create
POST https://adsapi.snapchat.com/v1/adaccounts/{ad_account_id}/campaigns
Required fields: ad_account_id, name.
Body fields: campaigns, name, status, objective, start_time, daily_budget_micro.
campaigns is sent as campaigns[0].
name is sent as campaigns[0].name.
status is sent as campaigns[0].status.
objective is sent as campaigns[0].objective.
start_time is sent as campaigns[0].start_time.
daily_budget_micro is sent as campaigns[0].daily_budget_micro.

campaign.list
GET https://adsapi.snapchat.com/v1/adaccounts/{ad_account_id}/campaigns
Required fields: ad_account_id.
Query fields: limit, cursor.

adsquad.create
POST https://adsapi.snapchat.com/v1/adaccounts/{ad_account_id}/adsquads
Required fields: ad_account_id, name, campaign_id.
Body fields: adsquads, name, status, campaign_id, type, bid_micro, daily_budget_micro.
adsquads is sent as adsquads[0].
name is sent as adsquads[0].name.
status is sent as adsquads[0].status.
campaign_id is sent as adsquads[0].campaign_id.
type is sent as adsquads[0].type.
bid_micro is sent as adsquads[0].bid_micro.
daily_budget_micro is sent as adsquads[0].daily_budget_micro.

adsquad.list
GET https://adsapi.snapchat.com/v1/adaccounts/{ad_account_id}/adsquads
Required fields: ad_account_id.
Query fields: limit, cursor.

ad.create
POST https://adsapi.snapchat.com/v1/adaccounts/{ad_account_id}/ads
Required fields: ad_account_id, name, ad_squad_id, creative_id.
Body fields: ads, name, status, ad_squad_id, creative_id, type.
ads is sent as ads[0].
name is sent as ads[0].name.
status is sent as ads[0].status.
ad_squad_id is sent as ads[0].ad_squad_id.
creative_id is sent as ads[0].creative_id.
type is sent as ads[0].type.

ad.list
GET https://adsapi.snapchat.com/v1/adaccounts/{ad_account_id}/ads
Required fields: ad_account_id.
Query fields: limit, cursor.

creative.create
POST https://adsapi.snapchat.com/v1/adaccounts/{ad_account_id}/creatives
Required fields: ad_account_id, name, type.
Body fields: creatives, name, type, brand_name, headline, call_to_action, top_snap_media_id, shareable.
creatives is sent as creatives[0].
name is sent as creatives[0].name.
type is sent as creatives[0].type.
brand_name is sent as creatives[0].brand_name.
headline is sent as creatives[0].headline.
call_to_action is sent as creatives[0].call_to_action.
top_snap_media_id is sent as creatives[0].top_snap_media_id.
shareable is sent as creatives[0].shareable.

stats.get
GET https://adsapi.snapchat.com/v1/{entity_type}/{entity_id}/stats
Required fields: entity_type, entity_id.
Query fields: granularity, start_time, end_time, fields.

conversion.upload
POST https://tr.snapchat.com/v3/{pixel_id}/events
Required fields: pixel_id, data.
Query fields: access_token.
Body fields: data, test_event_code.
This operation uses its own base address, shown above.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.

operation
Optional. Text. Overrides config operation when non-blank.
Allowed values:
organization.list
campaign.create
campaign.list
adsquad.create
adsquad.list
ad.create
ad.list
creative.create
stats.get
conversion.upload

ad_account_id
Optional. Text. Ad account UUID. Required for campaign/adsquad/ad/creative operations unless set in config.
Allowed values: text. Leave it empty to omit it.
Required when the operation is campaign.create, campaign.list, adsquad.create, adsquad.list, ad.create, ad.list, or creative.create.

campaigns
Optional. An object. One campaign object escape hatch merged into campaigns[0]. Named purpose fields win.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on campaign.create as body.

adsquads
Optional. An object. One adsquad object escape hatch merged into adsquads[0]. Named purpose fields win.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on adsquad.create as body.

ads
Optional. An object. One ad object escape hatch merged into ads[0]. Named purpose fields win.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on ad.create as body.

creatives
Optional. An object. One creative object escape hatch merged into creatives[0]. Named purpose fields win.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on creative.create as body.

entity_type
Optional. Text. stats.get path entity.
Allowed values: ads, adsquads, campaigns, or adaccounts.
Required when the operation is stats.get.

entity_id
Optional. Text. stats.get entity UUID.
Allowed values: text. Leave it empty to omit it.
Required when the operation is stats.get.

granularity
Optional. Text. stats.get TOTAL or DAY or HOUR or LIFETIME as documented.
Allowed values: text. Leave it empty to omit it.
Also sent on stats.get as query.

start_time
Optional. Text. campaign.create start_time ISO-8601. Wired to campaigns[0].start_time. Also stats.get query.
Allowed values: text. Leave it empty to omit it.
Also sent on campaign.create as body, stats.get as query.

end_time
Optional. Text. stats.get ISO-8601 end.
Allowed values: text. Leave it empty to omit it.
Also sent on stats.get as query.

fields
Optional. Text. stats.get comma-separated metrics.
Allowed values: text. Leave it empty to omit it.
Also sent on stats.get as query.

limit
Optional. A number. List page size (cursor pagination).
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on campaign.list as query, adsquad.list as query, ad.list as query.

cursor
Optional. Text. List cursor from the previous page.
Allowed values: text. Leave it empty to omit it.
Also sent on campaign.list as query, adsquad.list as query, ad.list as query.

with_ad_accounts
Optional. Text. organization.list query with_ad_accounts=true to include ad accounts.
Allowed values: text. Leave it empty to omit it.
Also sent on organization.list as query.

pixel_id
Optional. Text. CAPI v3 asset/pixel id for conversion.upload path /v3/{pixel_id}/events. Required.
Allowed values: text. Leave it empty to omit it.
Required when the operation is conversion.upload.

data
Optional. A list. CAPI v3 events array for conversion.upload (required). Each event: event_name (PURCHASE or PAGE_VIEW), event_time (epoch sec/ms), action_source (WEB or OFFLINE or MOBILE_APP), event_source_url, event_id, user_data (hashed em/ph, client_ip_address, client_user_agent), custom_data (currency, value). Hash identifiers; do not log.
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Required when the operation is conversion.upload.

test_event_code
Optional. Text. Top-level CAPI v3 test_event_code for conversion.upload. Any string, e.g. datahash.
Allowed values: text. Leave it empty to omit it.
Also sent on conversion.upload as body.

name
Optional. Text. Create-op name. campaign.create → campaigns[0].name; adsquad.create → adsquads[0].name; ad.create → ads[0].name; creative.create → creatives[0].name.
Allowed values: text. Leave it empty to omit it.
Required when the operation is campaign.create, adsquad.create, ad.create, or creative.create.

status
Optional. Text. Create-op status. Wired to campaigns[0]/adsquads[0]/ads[0].status.
Allowed values: PAUSED.
Also sent on campaign.create as body, adsquad.create as body, ad.create as body.

objective
Optional. Text. campaign.create objective. Wired to campaigns[0].objective.
Allowed values: CONSIDERATION, CONVERSIONS, or SALES.
Also sent on campaign.create as body.

daily_budget_micro
Optional. A number. campaign.create / adsquad.create daily_budget_micro (micro-currency).
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on campaign.create as body, adsquad.create as body.

campaign_id
Optional. Text. adsquad.create campaign_id. Wired to adsquads[0].campaign_id.
Allowed values: text. Leave it empty to omit it.
Required when the operation is adsquad.create.

type
Optional. Text. adsquad/ad/creative type. adsquads[0].type / ads[0].type / creatives[0].type (SNAP_AD or APP_INSTALL).
Allowed values: text. Leave it empty to omit it.
Required when the operation is creative.create.
Also sent on adsquad.create as body, ad.create as body.

bid_micro
Optional. A number. adsquad.create bid_micro. Wired to adsquads[0].bid_micro.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on adsquad.create as body.

ad_squad_id
Optional. Text. ad.create ad_squad_id. Wired to ads[0].ad_squad_id.
Allowed values: text. Leave it empty to omit it.
Required when the operation is ad.create.

creative_id
Optional. Text. ad.create creative_id. Wired to ads[0].creative_id.
Allowed values: text. Leave it empty to omit it.
Required when the operation is ad.create.

brand_name
Optional. Text. creative.create brand_name. Wired to creatives[0].brand_name.
Allowed values: text. Leave it empty to omit it.
Also sent on creative.create as body.

headline
Optional. Text. creative.create headline. Wired to creatives[0].headline.
Allowed values: text. Leave it empty to omit it.
Also sent on creative.create as body.

call_to_action
Optional. Text. creative.create call_to_action. Wired to creatives[0].call_to_action.
Allowed values: text. Leave it empty to omit it.
Also sent on creative.create as body.

top_snap_media_id
Optional. Text. creative.create top_snap_media_id. Wired to creatives[0].top_snap_media_id.
Allowed values: text. Leave it empty to omit it.
Also sent on creative.create as body.

shareable
Optional. Yes or no. creative.create shareable. Wired to creatives[0].shareable.
Allowed values: yes or no.
Stored default: no.
Also sent on creative.create as body.

Output port: output

This port is required. You receive one object when the call succeeds.
Success: status=ok, http_status, data (provider JSON).

status
Returned when the call succeeds. Text. The node passes this value through.
Allowed values: ok' on HTTP 2xx.

http_status
Returned when the call succeeds. A number. Upstream status code.
Allowed values: a number.

data
Returned when the call succeeds. An object. Provider JSON. PII may be present, do not log bodies.
Allowed values: an object.

Settings

Operation
Required. A choice. Default operation when input.operation is blank.
Allowed values:
organization.list
campaign.create
campaign.list
adsquad.create
adsquad.list
ad.create
ad.list
creative.create
stats.get
conversion.upload
Default: campaign.list.

Access token
Required. Secret text. Snap OAuth access token (StudioQuack secret). Sent as Authorization: Bearer. Refresh outside this node (~60 minutes). Never log or place on INPUT.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Ad account id
Optional. Text. Default ad account UUID for campaign/adsquad/ad/creative paths when input.ad_account_id is blank.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Timeout (seconds)
Optional. A number. Stored name: timeout_seconds. Per-request HTTP timeout. Keep below the daemon invoke budget.
Allowed values: a number.
Default: 30.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
