TIKTOK ADS

What this node is for

TikTok Marketing API v1.3 at https://business-api.tiktok.com.
https://business-api.tiktok.com/portal/docs. Campaign/adgroup/ad use official named
fields. pixel.track uses event_source + data[]. Header Access-Token. Never log
access_token or event user PII.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://business-api.tiktok.com. The Access token setting is sent in the
Access-Token header. On success the output has status ok, the HTTP status, and data with
the parsed body. Leave optional fields blank when you are not using them. Keep
credentials in the settings. A listen or trigger operation does not call the vendor. The
input port is not used. Set the webhook key. The event starts a message event. The
access token is sent in the Access-Token header. TikTok says that from 1 January 2027
the campaign, ad group, and ad create endpoints stop accepting some legacy manual-flow
campaigns for Sales, App Promotion, and Lead Generation. This node still calls the
Marketing API v1.3 paths listed below.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

advertiser.list

GET https://business-api.tiktok.com/open_api/v1.3/oauth2/advertiser/get/. No input field
is marked required. Query fields: app_id and secret.

campaign.create

POST https://business-api.tiktok.com/open_api/v1.3/campaign/create/. Requires
advertiser_id, campaign_name, and objective_type. Body fields: advertiser_id,
campaign_name, objective_type, budget_mode, budget, and operation_status.

campaign.get

GET https://business-api.tiktok.com/open_api/v1.3/campaign/get/. Requires advertiser_id.
Query fields: advertiser_id, filtering, fields, page, and page_size.

campaign.list

GET https://business-api.tiktok.com/open_api/v1.3/campaign/get/. Requires advertiser_id.
Query fields: advertiser_id, filtering, fields, page, and page_size.

adgroup.create

POST https://business-api.tiktok.com/open_api/v1.3/adgroup/create/. Requires
advertiser_id, campaign_id, and adgroup_name. Body fields: advertiser_id, campaign_id,
adgroup_name, placement_type, budget, bid_type, optimization_goal, location_ids,
billing_event, schedule_type, and schedule_start_time.

adgroup.list

GET https://business-api.tiktok.com/open_api/v1.3/adgroup/get/. Requires advertiser_id.
Query fields: advertiser_id, filtering, fields, page, and page_size.

ad.create

POST https://business-api.tiktok.com/open_api/v1.3/ad/create/. Requires advertiser_id,
adgroup_id, ad_name, and creatives. Body fields: advertiser_id, adgroup_id, ad_name,
creatives, and tracking_pixel_id.

ad.list

GET https://business-api.tiktok.com/open_api/v1.3/ad/get/. Requires advertiser_id. Query
fields: advertiser_id, filtering, fields, page, and page_size.

report.get

GET https://business-api.tiktok.com/open_api/v1.3/report/integrated/get/. Requires
advertiser_id, report_type, data_level, dimensions, metrics, start_date, and end_date.
Query fields: advertiser_id, report_type, data_level, dimensions, metrics, start_date,
end_date, page, and page_size.

pixel.track

POST https://business-api.tiktok.com/open_api/v1.3/event/track/. Requires event_source,
event_source_id, and event. Body fields: event_source, event_source_id, data,
test_event_code, partner_name, event, event_time, event_id, user, properties, and page.
Field placement: data is sent as data[0], event is sent as data[0].event, event_time is
sent as data[0].event_time, event_id is sent as data[0].event_id, user is sent as
data[0].user, properties is sent as data[0].properties, and page is sent as
data[0].page.

lead.list

POST https://business-api.tiktok.com/open_api/v1.3/page/lead/task/. Requires
advertiser_id. Body fields: advertiser_id, library_id, ad_id, and page_id.

trigger.listen

This choice does not call the vendor. It receives an inbound webhook and the workflow
starts from a message event. The input port is not used on that path. Set the webhook
key so the engine can route the call.

Input port: input

This port is required. Send one object. Do not put secrets on this port. Per-operation
fields. advertiser_id may come from config. Do not put access_token here. Example:
{"operation":"campaign.list","advertiser_id":"123"}.

operation

Overrides config operation when non-blank. Accepted values: advertiser.list or
campaign.create or campaign.get or campaign.list or adgroup.create or adgroup.list or
ad.create or ad.list or report.get or pixel.track or lead.list or trigger.listen.
Optional.
Allowed values: advertiser.list, campaign.create, campaign.get, campaign.list, adgroup.create, adgroup.list, ad.create, ad.list, report.get, pixel.track, lead.list, and trigger.listen.

advertiser_id

Advertiser id (string in v1.3). GET query can use config advertiser_id. POST body fields
(create / pixel.track / lead.list) must be on INPUT. Optional here. Required for
campaign.create, campaign.get, campaign.list, adgroup.create, adgroup.list, ad.create,
ad.list, and report.get.
Allowed values: text.

campaign_id

Parent campaign id for adgroup.create. Optional here. Required for adgroup.create.
Allowed values: text.

adgroup_id

Parent ad group id for ad.create. Optional here. Required for ad.create.
Allowed values: text.

campaign_name

Name for campaign.create. Optional here. Required for campaign.create.
Allowed values: text.

adgroup_name

Name for adgroup.create. Optional here. Required for adgroup.create.
Allowed values: text.

ad_name

Name for ad.create. Optional here. Required for ad.create.
Allowed values: text.

objective_type

Campaign objective. Example: TRAFFIC or LEAD_GENERATION or WEB_CONVERSIONS. Optional
here. Required for campaign.create.
Allowed values: TRAFFIC, LEAD_GENERATION, and WEB_CONVERSIONS.

budget_mode

Budget mode as documented for the objective. Optional.
Allowed values: text.

budget

Campaign or ad-group budget when required. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

creatives

Creative payload for ad.create as /ad/create/ documents. Optional here. Required for
ad.create.
Allowed values: an object.

filtering

Provider filter object (ids, status) for list/get. Optional.
Allowed values: an object.

page

pixel.track page object {url, referrer}. Wired to data[0].page. Optional.
Allowed values: an object.

page_size

Page size; clamp to documented max. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

report_type

report.get. Example: BASIC. Optional here. Required for report.get.
Allowed values: text.

data_level

report.get. Example: AUCTION_CAMPAIGN or AUCTION_ADGROUP or AUCTION_AD. Optional here.
Required for report.get.
Allowed values: AUCTION_CAMPAIGN, AUCTION_ADGROUP, and AUCTION_AD.

dimensions

report.get dimension list. Optional here. Required for report.get.
Allowed values: an object.

metrics

report.get metric list. Optional here. Required for report.get.
Allowed values: an object.

start_date

report.get YYYY-MM-DD. Optional here. Required for report.get.
Allowed values: text.

end_date

report.get YYYY-MM-DD. Optional here. Required for report.get.
Allowed values: text.

event_source

pixel.track event_source. web or app or offline or crm. Required. Optional here.
Required for pixel.track.
Allowed values: pixel.track, app, offline, and crm.

event_source_id

pixel.track pixel/app id. Required. Optional here. Required for pixel.track.
Allowed values: text.

data

pixel.track one event object escape hatch merged into data[0]. Named
event/event_time/event_id/user/properties/page win. Example:
{"event":"CompletePayment","event_time":1710000000}. Optional.
Allowed values: an object.

ad_id

lead.list Instant Form ad id. Optional.
Allowed values: text.

page_id

lead.list Instant Form page id. Optional.
Allowed values: text.

app_id

Optional developer app id for advertiser.list query. Optional.
Allowed values: text.

operation_status

Operation status. Campaign.create can send it in the JSON body. Optional.
Allowed values: text.

fields

Fields. Campaign.get can send it as a query parameter. campaign.list can send it as a
query parameter. adgroup.list can send it as a query parameter. ad.list can send it as a
query parameter. Optional.
Allowed values: an object.

placement_type

Placement type. Adgroup.create can send it in the JSON body. Optional.
Allowed values: text.

bid_type

Bid type. Adgroup.create can send it in the JSON body. Optional.
Allowed values: text.

optimization_goal

Optimization goal. Adgroup.create can send it in the JSON body. Optional.
Allowed values: text.

location_ids

Location ids. Adgroup.create can send it in the JSON body. Optional.
Allowed values: a list.

tracking_pixel_id

Tracking pixel id. Ad.create can send it in the JSON body. Optional.
Allowed values: text.

test_event_code

pixel.track test_event_code from Events Manager test tab. Omit for production. Optional.
Allowed values: text.

library_id

Library id. Lead.list can send it in the JSON body. Optional.
Allowed values: text.

partner_name

pixel.track partner_name when sending via a partner integration. Optional.
Allowed values: text.

event

pixel.track Events API event name. Wired to data[0].event. Example: CompletePayment or
PlaceAnOrder or ViewContent. Optional here. Required for pixel.track.
Allowed values: CompletePayment, PlaceAnOrder, and ViewContent.

event_time

pixel.track unix seconds. Wired to data[0].event_time. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

event_id

pixel.track dedup id. Wired to data[0].event_id. Optional.
Allowed values: text.

user

pixel.track user object (hashed email/phone, ip, user_agent, …). Wired to data[0].user.
Never log. Optional.
Allowed values: an object.

properties

pixel.track event properties {currency, value, …}. Wired to data[0].properties.
Optional.
Allowed values: an object.

billing_event

Billing event for adgroup.create (e.g. CPC, CPM, OCPM). Optional.
Allowed values: text.

schedule_type

Schedule type for adgroup.create (e.g. SCHEDULE_FROM_NOW, SCHEDULE_START_END). Optional.
Allowed values: text.

schedule_start_time

Schedule start time for adgroup.create (UTC). Example: 2026-01-01 00:00:00. Optional.
Allowed values: text.

Output port: output

The node returns one object on this port. Success: status=ok, http_status, data
(provider JSON). Inbound webhook events (:listen) emit normalized event data on output.
Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED,
RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets are redacted.

status

Exact 'ok' on HTTP 2xx. Optional.
Allowed values: ok.

http_status

Upstream status code. Optional.
Allowed values: a number.

data

Provider JSON. May contain PII, never log values. Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Default operation when input.operation is blank. Accepted values: advertiser.list or
campaign.create or campaign.get or campaign.list or adgroup.create or adgroup.list or
ad.create or ad.list or report.get or pixel.track or lead.list or trigger.listen.
Required.
Allowed values: advertiser.list, campaign.create, campaign.get, campaign.list, adgroup.create, adgroup.list, ad.create, ad.list, report.get, pixel.track, lead.list, and trigger.listen.
Default: advertiser.list.

Access token

TikTok Marketing API access token (StudioQuack secret). Sent as header Access-Token.
Never log or place on INPUT. Developer portal:
https://business-api.tiktok.com/portal/docs Store this as a credential. Do not send it
on the input. Required.
Allowed values: a secret.

Advertiser id

Default advertiser_id (v1.3 string). Overridable on INPUT. Optional here. Required for
campaign.create, campaign.get, campaign.list, adgroup.create, adgroup.list, ad.create,
ad.list, and report.get.
Allowed values: text.

Billing Event

Billing event for adgroup.create (e.g. CPC, CPM, OCPM). Optional.
Allowed values: text.

Schedule Type

Schedule type for adgroup.create (e.g. SCHEDULE_FROM_NOW, SCHEDULE_START_END). Optional.
Allowed values: text.

Schedule Start Time

Schedule start time for adgroup.create (UTC). Example: 2026-01-01 00:00:00. Optional.
Allowed values: text.

Secret

TikTok app secret for advertiser.list (/oauth2/advertiser/get requires app_id+secret).
StudioQuack secret. Never log. Never put on INPUT. Store this as a credential. Do not
send it on the input. Optional.
Allowed values: a secret.

Timeout (seconds)

Per-request HTTP timeout. Positive number; =0 → 30. Keep below the daemon invoke budget.
Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 30.

Webhook Key

Webhook key. The engine uses this key to route an inbound webhook to this node.
Optional.
Allowed values: a webhook key.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Success: status=ok,
http_status, data (provider JSON). Inbound webhook events (:listen) emit normalized
event data on output. Errors raise a workflow error for the error boundary event
(INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets
are redacted.
