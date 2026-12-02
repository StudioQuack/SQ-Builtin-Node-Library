TIKTOK ADS

What this node is for

This node is for TikTok Ads. TikTok Ads, Marketing API v1.3.
TikTok Marketing API v1.3 at https://business-api.tiktok.com.
Docs: https://business-api.tiktok.com/portal/docs.
Campaign/adgroup/ad use official named fields.
pixel.track uses event_source + data[].
Header Access-Token.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting access_token is sent on the Access-Token header.
The base address is https://business-api.tiktok.com.
Choosing trigger.listen waits for an incoming webhook and does not use the input port.

Operations

advertiser.list
GET https://business-api.tiktok.com/open_api/v1.3/oauth2/advertiser/get/
Required fields: none.
Query fields: app_id, secret.

campaign.create
POST https://business-api.tiktok.com/open_api/v1.3/campaign/create/
Required fields: advertiser_id, campaign_name, objective_type.
Body fields: advertiser_id, campaign_name, objective_type, budget_mode, budget, operation_status.

campaign.get
GET https://business-api.tiktok.com/open_api/v1.3/campaign/get/
Required fields: advertiser_id.
Query fields: advertiser_id, filtering, fields, page, page_size.

campaign.list
GET https://business-api.tiktok.com/open_api/v1.3/campaign/get/
Required fields: advertiser_id.
Query fields: advertiser_id, filtering, fields, page, page_size.

adgroup.create
POST https://business-api.tiktok.com/open_api/v1.3/adgroup/create/
Required fields: advertiser_id, campaign_id, adgroup_name.
Body fields: advertiser_id, campaign_id, adgroup_name, placement_type, budget, bid_type, optimization_goal, location_ids, billing_event, schedule_type, schedule_start_time.

adgroup.list
GET https://business-api.tiktok.com/open_api/v1.3/adgroup/get/
Required fields: advertiser_id.
Query fields: advertiser_id, filtering, fields, page, page_size.

ad.create
POST https://business-api.tiktok.com/open_api/v1.3/ad/create/
Required fields: advertiser_id, adgroup_id, ad_name, creatives.
Body fields: advertiser_id, adgroup_id, ad_name, creatives, tracking_pixel_id.

ad.list
GET https://business-api.tiktok.com/open_api/v1.3/ad/get/
Required fields: advertiser_id.
Query fields: advertiser_id, filtering, fields, page, page_size.

report.get
GET https://business-api.tiktok.com/open_api/v1.3/report/integrated/get/
Required fields: advertiser_id, report_type, data_level, dimensions, metrics, start_date, end_date.
Query fields: advertiser_id, report_type, data_level, dimensions, metrics, start_date, end_date, page, page_size.

pixel.track
POST https://business-api.tiktok.com/open_api/v1.3/event/track/
Required fields: event_source, event_source_id, event.
Body fields: event_source, event_source_id, data, test_event_code, partner_name, event, event_time, event_id, user, properties, page.
data is sent as data[0].
event is sent as data[0].event.
event_time is sent as data[0].event_time.
event_id is sent as data[0].event_id.
user is sent as data[0].user.
properties is sent as data[0].properties.
page is sent as data[0].page.

lead.list
POST https://business-api.tiktok.com/open_api/v1.3/page/lead/task/
Required fields: advertiser_id.
Body fields: advertiser_id, library_id, ad_id, page_id.

trigger.listen
This operation waits for an incoming webhook. It does not call the vendor when the workflow reaches the node.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.
advertiser_id may come from config.

operation
Optional. Text. Overrides config operation when non-blank.
Allowed values:
advertiser.list (Advertiser List)
campaign.create (Campaign Create)
campaign.get (Campaign Get)
campaign.list (Campaign List)
adgroup.create (Adgroup Create)
adgroup.list (Adgroup List)
ad.create (Ad Create)
ad.list (Ad List)
report.get (Report Get)
pixel.track (Pixel Track)
lead.list (Lead List)
trigger.listen (Listen (Incoming))

advertiser_id
Optional. Text. Advertiser id (string in v1.3). GET query can use config advertiser_id. POST body fields (create / pixel.track / lead.list) must be on INPUT.
Allowed values: text. Leave it empty to omit it.
Required when the operation is campaign.create, campaign.get, campaign.list, adgroup.create, adgroup.list, ad.create, ad.list, report.get, or lead.list.

campaign_id
Optional. Text. Parent campaign id for adgroup.create.
Allowed values: text. Leave it empty to omit it.
Required when the operation is adgroup.create.

adgroup_id
Optional. Text. Parent ad group id for ad.create.
Allowed values: text. Leave it empty to omit it.
Required when the operation is ad.create.

campaign_name
Optional. Text. Name for campaign.create.
Allowed values: text. Leave it empty to omit it.
Required when the operation is campaign.create.

adgroup_name
Optional. Text. Name for adgroup.create.
Allowed values: text. Leave it empty to omit it.
Required when the operation is adgroup.create.

ad_name
Optional. Text. Name for ad.create.
Allowed values: text. Leave it empty to omit it.
Required when the operation is ad.create.

objective_type
Optional. Text. Campaign objective. Example: TRAFFIC or LEAD_GENERATION or WEB_CONVERSIONS.
Allowed values: text. Leave it empty to omit it.
Required when the operation is campaign.create.

budget_mode
Optional. Text. Budget mode as documented for the objective.
Allowed values: text. Leave it empty to omit it.
Also sent on campaign.create as body.

budget
Optional. A number. Campaign or ad-group budget when required.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on campaign.create as body, adgroup.create as body.

creatives
Optional. An object. Creative payload for ad.create as /ad/create/ documents.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Required when the operation is ad.create.

filtering
Optional. An object. Provider filter object (ids, status) for list/get.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on campaign.get as query, campaign.list as query, adgroup.list as query, ad.list as query.

page
Optional. An object. pixel.track page object {url, referrer}. Wired to data[0].page.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on campaign.get as query, campaign.list as query, adgroup.list as query, ad.list as query, report.get as query, pixel.track as body.

page_size
Optional. A number. Page size; clamp to documented max.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on campaign.get as query, campaign.list as query, adgroup.list as query, ad.list as query, report.get as query.

report_type
Optional. Text. report.get. Example: BASIC.
Allowed values: text. Leave it empty to omit it.
Required when the operation is report.get.

data_level
Optional. Text. report.get. Example: AUCTION_CAMPAIGN or AUCTION_ADGROUP or AUCTION_AD.
Allowed values: text. Leave it empty to omit it.
Required when the operation is report.get.

dimensions
Optional. An object. report.get dimension list.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Required when the operation is report.get.

metrics
Optional. An object. report.get metric list.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Required when the operation is report.get.

start_date
Optional. Text. report.get YYYY-MM-DD.
Allowed values: text. Leave it empty to omit it.
Required when the operation is report.get.

end_date
Optional. Text. report.get YYYY-MM-DD.
Allowed values: text. Leave it empty to omit it.
Required when the operation is report.get.

event_source
Optional. Text. pixel.track event_source. web or app or offline or crm. Required.
Allowed values: text. Leave it empty to omit it.
Required when the operation is pixel.track.

event_source_id
Optional. Text. pixel.track pixel/app id. Required.
Allowed values: text. Leave it empty to omit it.
Required when the operation is pixel.track.

data
Optional. An object. pixel.track one event object escape hatch merged into data[0]. Named event/event_time/event_id/user/properties/page win. Example: {"event":"CompletePayment","event_time":1710000000}.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on pixel.track as body.

ad_id
Optional. Text. lead.list Instant Form ad id.
Allowed values: text. Leave it empty to omit it.
Also sent on lead.list as body.

page_id
Optional. Text. lead.list Instant Form page id.
Allowed values: text. Leave it empty to omit it.
Also sent on lead.list as body.

app_id
Optional. Text. Optional developer app id for advertiser.list query.
Allowed values: text. Leave it empty to omit it.
Also sent on advertiser.list as query.

operation_status
Optional. Text. Request-body parameter operation_status for operation: campaign.create.
Allowed values: text. Leave it empty to omit it.
Also sent on campaign.create as body.

fields
Optional. An object. Query-string parameter fields for operations: campaign.get, campaign.list, adgroup.list, ad.list.
Allowed values: an object. Leave it empty when you are not setting it.
Also sent on campaign.get as query, campaign.list as query, adgroup.list as query, ad.list as query.

placement_type
Optional. Text. Request-body parameter placement_type for operation: adgroup.create.
Allowed values: text. Leave it empty to omit it.
Also sent on adgroup.create as body.

bid_type
Optional. Text. Request-body parameter bid_type for operation: adgroup.create.
Allowed values: text. Leave it empty to omit it.
Also sent on adgroup.create as body.

optimization_goal
Optional. Text. Request-body parameter optimization_goal for operation: adgroup.create.
Allowed values: text. Leave it empty to omit it.
Also sent on adgroup.create as body.

location_ids
Optional. A list. Request-body parameter location_ids for operation: adgroup.create.
Allowed values: a list. Leave it empty when you are not setting it.
Also sent on adgroup.create as body.

tracking_pixel_id
Optional. Text. Request-body parameter tracking_pixel_id for operation: ad.create.
Allowed values: text. Leave it empty to omit it.
Also sent on ad.create as body.

test_event_code
Optional. Text. pixel.track test_event_code from Events Manager test tab. Omit for production.
Allowed values: text. Leave it empty to omit it.
Also sent on pixel.track as body.

library_id
Optional. Text. Request-body parameter library_id for operation: lead.list.
Allowed values: text. Leave it empty to omit it.
Also sent on lead.list as body.

partner_name
Optional. Text. pixel.track partner_name when sending via a partner integration.
Allowed values: text. Leave it empty to omit it.
Also sent on pixel.track as body.

event
Optional. Text. pixel.track Events API event name. Wired to data[0].event. Example: CompletePayment or PlaceAnOrder or ViewContent.
Allowed values: text. Leave it empty to omit it.
Required when the operation is pixel.track.

event_time
Optional. A number. pixel.track unix seconds. Wired to data[0].event_time.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on pixel.track as body.

event_id
Optional. Text. pixel.track dedup id. Wired to data[0].event_id.
Allowed values: text. Leave it empty to omit it.
Also sent on pixel.track as body.

user
Optional. An object. pixel.track user object (hashed email/phone, ip, user_agent, and similar values). Wired to data[0].user. Never log.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on pixel.track as body.

properties
Optional. An object. pixel.track event properties {currency, value, and similar values}. Wired to data[0].properties.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on pixel.track as body.

billing_event
Optional. Text. Billing event for adgroup.create (e.g. CPC, CPM, OCPM).
Allowed values: text. Leave it empty to omit it.
Also sent on adgroup.create as body.

schedule_type
Optional. Text. Schedule type for adgroup.create (e.g. SCHEDULE_FROM_NOW, SCHEDULE_START_END).
Allowed values: text. Leave it empty to omit it.
Also sent on adgroup.create as body.

schedule_start_time
Optional. Text. Schedule start time for adgroup.create (UTC). Example: 2026-01-01 00:00:00.
Allowed values: text. Leave it empty to omit it.
Also sent on adgroup.create as body.

Output port: output

This port is required. You receive one object when the call succeeds.
Success: status=ok, http_status, data (provider JSON).
Inbound webhook events (:listen) emit normalized event data on output.

status
Returned when the call succeeds. Text. The node passes this value through.
Allowed values: ok' on HTTP 2xx.

http_status
Returned when the call succeeds. A number. Upstream status code.
Allowed values: a number.

data
Returned when the call succeeds. An object. Provider JSON. May contain PII, never log values.
Allowed values: an object.

Settings

Operation
Required. A choice. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values:
advertiser.list (Advertiser List)
campaign.create (Campaign Create)
campaign.get (Campaign Get)
campaign.list (Campaign List)
adgroup.create (Adgroup Create)
adgroup.list (Adgroup List)
ad.create (Ad Create)
ad.list (Ad List)
report.get (Report Get)
pixel.track (Pixel Track)
lead.list (Lead List)
trigger.listen (Listen (Incoming))
Default: advertiser.list.
Choosing trigger.listen waits for an incoming webhook and does not use the input port.

Access token
Required. Secret text. TikTok Marketing API access token (StudioQuack secret). Sent as header Access-Token. Never log or place on INPUT. Developer portal: https://business-api.tiktok.com/portal/docs.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Advertiser id
Optional. Text. Default advertiser_id (v1.3 string). Overridable on INPUT.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Billing Event
Optional. Text. Billing event for adgroup.create (e.g. CPC, CPM, OCPM).
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Schedule Type
Optional. Text. Schedule type for adgroup.create (e.g. SCHEDULE_FROM_NOW, SCHEDULE_START_END).
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Schedule Start Time
Optional. Text. Schedule start time for adgroup.create (UTC). Example: 2026-01-01 00:00:00.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Secret
Optional. Secret text. TikTok app secret for advertiser.list (/oauth2/advertiser/get requires app_id+secret). StudioQuack secret. Never log. Never put on INPUT.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Timeout (seconds)
Optional. A number. Stored name: timeout_seconds. Per-request HTTP timeout. Positive number; <=0 → 30. Keep below the daemon invoke budget.
Allowed values: a number.
Default: 30.

Webhook Key
Optional. A webhook key. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values: a webhook key from this environment.
Default: empty.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
