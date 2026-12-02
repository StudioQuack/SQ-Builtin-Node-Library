Snapchat Ads

What this node is for

Official Snap Marketing API v1 at plus CAPI v3. Create ops take official campaigns/adsquads/ads/creatives arrays. Conversion.upload takes data[] + test_event_code. Bearer access_token (CAPI also accepts query access_token). Never log tokens or user_data.

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://adsapi.snapchat.com/v1. The node sends the access_token setting as a bearer token in the Authorization header.

Snapchat documents the Marketing API at adsapi.snapchat.com/v1 with a bearer access token.

Operations

organization.list

Sends GET to /me/organizations. Query fields: with_ad_accounts.

campaign.create

Sends POST to /adaccounts/{ad_account_id}/campaigns. Required input: ad_account_id, name. Body fields: campaigns, name, status, objective, start_time, daily_budget_micro.

campaign.list

Sends GET to /adaccounts/{ad_account_id}/campaigns. Required input: ad_account_id. Query fields: limit, cursor.

adsquad.create

Sends POST to /adaccounts/{ad_account_id}/adsquads. Required input: ad_account_id, name, campaign_id. Body fields: adsquads, name, status, campaign_id, type, bid_micro, daily_budget_micro.

adsquad.list

Sends GET to /adaccounts/{ad_account_id}/adsquads. Required input: ad_account_id. Query fields: limit, cursor.

ad.create

Sends POST to /adaccounts/{ad_account_id}/ads. Required input: ad_account_id, name, ad_squad_id, creative_id. Body fields: ads, name, status, ad_squad_id, creative_id, type.

ad.list

Sends GET to /adaccounts/{ad_account_id}/ads. Required input: ad_account_id. Query fields: limit, cursor.

creative.create

Sends POST to /adaccounts/{ad_account_id}/creatives. Required input: ad_account_id, name, type. Body fields: creatives, name, type, brand_name, headline, call_to_action, top_snap_media_id, shareable.

stats.get

Sends GET to /{entity_type}/{entity_id}/stats. Required input: entity_type, entity_id. Query fields: granularity, start_time, end_time, fields.

conversion.upload

Sends POST to /v3/{pixel_id}/events. Required input: pixel_id, data. Body fields: data, test_event_code. Query fields: access_token.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets (access_token) here. Example: {"operation":"campaign.list"}.

operation
Overrides config operation when non-blank.
Optional.
Allowed values: organization.list, campaign.create, campaign.list, adsquad.create, adsquad.list, ad.create, ad.list, creative.create, stats.get, or conversion.upload.

ad_account_id
Ad account UUID. Required for campaign/adsquad/ad/creative ops unless set in config.
Optional.
Allowed values: text.

campaigns
One campaign object escape hatch merged into campaigns[0]. Named purpose fields win.
Optional.
Allowed values: an object.

adsquads
One adsquad object escape hatch merged into adsquads[0]. Named purpose fields win.
Optional.
Allowed values: an object.

ads
One ad object escape hatch merged into ads[0]. Named purpose fields win.
Optional.
Allowed values: an object.

creatives
One creative object escape hatch merged into creatives[0]. Named purpose fields win.
Optional.
Allowed values: an object.

entity_type
stats.get path entity.
Optional.
Allowed values: ads, adsquads, campaigns, or adaccounts.

entity_id
stats.get entity UUID.
Optional.
Allowed values: text.

granularity
stats.get TOTAL or DAY or HOUR or LIFETIME as documented.
Optional.
Allowed values: text.

start_time
campaign.create start_time ISO-8601. Wired to campaigns[0].start_time. Also stats.get query.
Optional.
Allowed values: text.

end_time
stats.get ISO-8601 end.
Optional.
Allowed values: text.

fields
stats.get comma-separated metrics.
Optional.
Allowed values: text.

limit
List page size (cursor pagination).
Optional.
Allowed values: a number.

cursor
List cursor from the previous page.
Optional.
Allowed values: text.

with_ad_accounts
organization.list query with_ad_accounts=true to include ad accounts.
Optional.
Allowed values: text.

pixel_id
CAPI v3 asset/pixel id for conversion.upload path /v3/{pixel_id}/events. Required.
Optional.
Allowed values: text.

data
CAPI v3 events array for conversion.upload (required). Each event: event_name (PURCHASE or PAGE_VIEW or …), event_time (epoch sec/ms), action_source (WEB or OFFLINE or MOBILE_APP), event_source_url, event_id, user_data (hashed em/ph, client_ip_address, client_user_agent), custom_data (currency, value). Hash identifiers; do not log. Example: [{"event_name":"PURCHASE","event_time":1705508777,"action_source":"WEB","user_data":{"em":[""]}}].
Optional.
Allowed values: a list.

test_event_code
Top-level CAPI v3 test_event_code for conversion.upload. Any string, e.g. datahash. Omit for production.
Optional.
Allowed values: text.

name
Create-op name. campaign.create becomes campaigns[0].name; adsquad.create becomes adsquads[0].name; ad.create becomes ads[0].name; creative.create becomes creatives[0].name.
Optional.
Allowed values: text.

status
Create-op status. Wired to campaigns[0]/adsquads[0]/ads[0].status.
Optional.
Allowed values: ACTIVE or PAUSED.

objective
campaign.create objective. Wired to campaigns[0].objective.
Optional.
Allowed values: AWARENESS, CONSIDERATION, CONVERSIONS, or SALES.

daily_budget_micro
campaign.create / adsquad.create daily_budget_micro (micro-currency).
Optional.
Allowed values: a number.

campaign_id
adsquad.create campaign_id. Wired to adsquads[0].campaign_id.
Optional.
Allowed values: text.

type
adsquad/ad/creative type. adsquads[0].type / ads[0].type / creatives[0].type (SNAP_AD or APP_INSTALL or …).
Optional.
Allowed values: text.

bid_micro
adsquad.create bid_micro. Wired to adsquads[0].bid_micro.
Optional.
Allowed values: a number.

ad_squad_id
ad.create ad_squad_id. Wired to ads[0].ad_squad_id.
Optional.
Allowed values: text.

creative_id
ad.create creative_id. Wired to ads[0].creative_id.
Optional.
Allowed values: text.

brand_name
creative.create brand_name. Wired to creatives[0].brand_name.
Optional.
Allowed values: text.

headline
creative.create headline. Wired to creatives[0].headline.
Optional.
Allowed values: text.

call_to_action
creative.create call_to_action. Wired to creatives[0].call_to_action.
Optional.
Allowed values: text.

top_snap_media_id
creative.create top_snap_media_id. Wired to creatives[0].top_snap_media_id.
Optional.
Allowed values: text.

shareable
creative.create shareable. Wired to creatives[0].shareable.
Optional.
Allowed values: true or false.

Output port: output

You receive one object on this port when the node finishes. Success: status=ok, http_status, data (provider JSON). Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
This is the status value.
Optional.
Allowed values: ok' on HTTP 2xx.

http_status
Upstream status code.
Optional.
Allowed values: a number.

data
Provider JSON. PII may be present. do not log bodies.
Optional.
Allowed values: an object.

Settings

Operation
Default operation when input.operation is blank.
Required.
Default: campaign.list.
Allowed values: organization.list, campaign.create, campaign.list, adsquad.create, adsquad.list, ad.create, ad.list, creative.create, stats.get, or conversion.upload.

Access token
Snap OAuth access token (StudioQuack secret). Sent as Authorization: Bearer. Refresh outside this node (~60 minutes). Never log or place on INPUT.
Required.
Allowed values: a secret. Do not put this value on the input port.

Ad account id
Default ad account UUID for campaign/adsquad/ad/creative paths when input.ad_account_id is blank.
Optional.
Allowed values: text.

Timeout (seconds)
Per-request HTTP timeout. Positive number; =0 uses api_spec default. Keep below the daemon invoke budget.
Optional.
Default: 30.
Allowed values: a number.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
