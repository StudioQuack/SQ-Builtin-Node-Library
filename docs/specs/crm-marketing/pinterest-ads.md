PINTEREST ADS

What this node is for

Official Pinterest API v5 (only supported version; v3 retired) at
https://api.pinterest.com/v5. Ads under the same /v5 host with ads scopes. Organic Pins
belong in Social, not this node.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the Access token on the Authorization header, with the prefix Bearer.

Calls go to https://api.pinterest.com/v5.

Timeout (seconds) limits how long the node waits. A blank or non-positive value uses 30
seconds.

Send one object on the input with the fields that operation needs. Leave out fields you
are not using. Do not put secrets on the input.

A successful call returns status, http_status, and data. status is ok. http_status is
the vendor status code. data is the vendor body. JSON is parsed into an object. Any
other body is returned as text.

Operations

adAccount.list
List ad accounts the token can access. The node calls GET
https://api.pinterest.com/v5/ad_accounts. The query string includes page_size and
bookmark.

campaign.create
Create campaigns (array body as v5). The node calls POST
https://api.pinterest.com/v5/ad_accounts/{ad_account_id}/campaigns. Text in braces is
filled from the setting or the input field with that name. Required: ad_account_id and
campaigns.

campaign.list
List/filter campaigns. The node calls GET
https://api.pinterest.com/v5/ad_accounts/{ad_account_id}/campaigns. Text in braces is
filled from the setting or the input field with that name. Required: ad_account_id. The
query string includes page_size, bookmark, entity_statuses, and campaign_ids.

adGroup.create
Create ad groups. The node calls POST
https://api.pinterest.com/v5/ad_accounts/{ad_account_id}/ad_groups. Text in braces is
filled from the setting or the input field with that name. Required: ad_account_id and
ad_groups.

adGroup.list
List ad groups. The node calls GET
https://api.pinterest.com/v5/ad_accounts/{ad_account_id}/ad_groups. Text in braces is
filled from the setting or the input field with that name. Required: ad_account_id. The
query string includes page_size, bookmark, entity_statuses, campaign_ids, and
ad_group_ids.

ad.create
Create ads. The node calls POST
https://api.pinterest.com/v5/ad_accounts/{ad_account_id}/ads. Text in braces is filled
from the setting or the input field with that name. Required: ad_account_id and ads.

ad.list
List ads. The node calls GET
https://api.pinterest.com/v5/ad_accounts/{ad_account_id}/ads. Text in braces is filled
from the setting or the input field with that name. Required: ad_account_id. The query
string includes page_size, bookmark, entity_statuses, campaign_ids, ad_group_ids, and
ad_ids.

analytics.get
Campaign analytics (also ad-group/ad variants via level). The node calls GET
https://api.pinterest.com/v5/ad_accounts/{ad_account_id}/campaigns/analytics. Text in
braces is filled from the setting or the input field with that name. Required:
ad_account_id, start_date, end_date, columns, and granularity. The query string includes
start_date, end_date, granularity, columns, click_window_days, engagement_window_days,
view_window_days, and conversion_report_time.

audience.create
Small customer list (customer_lists/create). The node calls POST
https://api.pinterest.com/v5/ad_accounts/{ad_account_id}/customer_lists. Text in braces
is filled from the setting or the input field with that name. Required: ad_account_id,
name, list_type, and records.

conversion.upload
Conversion API events. The node calls POST
https://api.pinterest.com/v5/ad_accounts/{ad_account_id}/events. Text in braces is
filled from the setting or the input field with that name. Required: ad_account_id,
event_name, action_source, and event_time. The body also includes data, event_id,
user_data, custom_data, and event_source_url when those values are set. The query string
includes test. The node nests 8 named fields into the vendor body shape.

Input port: input

This port is required. Send one object.
Per-operation fields. Do not put secrets here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: adAccount.list, campaign.create, campaign.list, adGroup.create,
adGroup.list, ad.create, ad.list, analytics.get, audience.create, conversion.upload.
Default is adAccount.list.

ad_account_id
Overrides config. Path /ad_accounts/{ad_account_id}/. Required for campaign.create,
campaign.list, adGroup.create, adGroup.list, ad.create, ad.list, analytics.get,
audience.create, and conversion.upload.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

campaigns
campaign.create official array of CampaignCreateRequest. Each item: name (required),
objective_type (AWARENESS, CONSIDERATION, WEB_CONVERSION, CATALOG_SALES, WEB_SESSIONS,
VIDEO_COMPLETION), status (ACTIVE, PAUSED), daily_spend_cap and lifetime_spend_cap in
microcurrency, start_time, end_time, tracking_urls. Example: [{"name":"Q4",
"objective_type":"WEB_CONVERSION", "status":"ACTIVE"}]. Required for campaign.create.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

ad_groups
adGroup.create official array. Each item: name, campaign_id, billable_event
(CLICKTHROUGH, IMPRESSION, VIDEO_V_50_MRC), bid_in_micro_currency,
budget_in_micro_currency, budget_type (DAILY, CBO_ADGROUP), targeting_spec, start_time,
end_time, status. Example: [{"name":"US", "campaign_id":"123",
"billable_event":"CLICKTHROUGH"}]. Required for adGroup.create.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

ads
ad.create official array of AdsCreateRequest. Each item: ad_group_id, creative_type,
pin_id, name, status (ACTIVE, PAUSED, ARCHIVED), destination_url, tracking_urls,
collection_items_destination_url_template, customizable_cta_type. Example:
[{"ad_group_id":"456", "pin_id":"789", "creative_type":"REGULAR"}]. Required for
ad.create.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

page_size
List page size; cap 100. Used when the operation is adAccount.list, campaign.list,
adGroup.list, and ad.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

bookmark
Pagination bookmark. One page per node run. Cursor. Next page. Used when the operation
is adAccount.list, campaign.list, adGroup.list, and ad.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

start_date
analytics.get YYYY-MM-DD UTC. YYYY-MM-DD UTC; not more than 90 days back (non-HOUR).
Required for analytics.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

end_date
analytics.get YYYY-MM-DD. at most 90 days after start. Required for analytics.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

columns
analytics.get required metric list. Common: SPEND_IN_DOLLAR, IMPRESSION_1,
CLICKTHROUGH_1, ENGAGEMENT_1, TOTAL_CONVERSIONS. Sent as the columns query value.
Example: ["SPEND_IN_DOLLAR", "IMPRESSION_1"]. Required for analytics.get.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

granularity
analytics.get required. Example: DAY. Required for analytics.get.
Optional. The value is text.
Allowed values: TOTAL, DAY, HOUR, WEEK, MONTH. Leave it empty to omit it.

name
audience.create list name. Required for audience.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

list_type
audience.create customer-list type. Records must already be SHA-256 hashed. Example:
EMAIL. Required for audience.create.
Optional. The value is text.
Allowed values: EMAIL, MAID, LR_ID, PINTEREST_USER_ID. Leave it empty to omit it.

records
Hashed identifiers only. Never raw emails. Large lists: split; async jobs out of v1.
Required for audience.create.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

data
conversion.upload one event object escape hatch merged into data[0]. Named
event_name/action_source/event_time/. win. Used when the operation is conversion.upload.
On conversion.upload the node places it at data[0].
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

test
conversion.upload query. true = validate without recording. Send true. Example: true.
Used when the operation is conversion.upload.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

entity_statuses
List filter. Comma-separated ACTIVE, PAUSED, ARCHIVED. campaign.list and adGroup.list
and ad.list. Example: ACTIVE, PAUSED. Used when the operation is campaign.list,
adGroup.list, and ad.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

campaign_ids
Comma-separated campaign ids filter for campaign.list and adGroup.list and ad.list.
Example: 111, 222. Used when the operation is campaign.list, adGroup.list, and ad.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

ad_group_ids
Comma-separated ad group ids filter for adGroup.list and ad.list. Example: 333. Used
when the operation is adGroup.list and ad.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

ad_ids
Comma-separated ad ids filter for ad.list. Example: 444. Used when the operation is
ad.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

click_window_days
analytics.get attribution click window. Example: 30. Used when the operation is
analytics.get.
Optional. The value is a number.
Allowed values: 0, 1, 7, 14, 30, 60. Leave it empty to omit it.

engagement_window_days
analytics.get engagement window. Example: 30. Used when the operation is analytics.get.
Optional. The value is a number.
Allowed values: 0, 1, 7, 14, 30, 60. Leave it empty to omit it.

view_window_days
analytics.get view window. Example: 1. Used when the operation is analytics.get.
Optional. The value is a number.
Allowed values: 0, 1, 7, 14, 30, 60. Leave it empty to omit it.

conversion_report_time
analytics.get. Example: TIME_OF_AD_ACTION. Used when the operation is analytics.get.
Optional. The value is text.
Allowed values: TIME_OF_AD_ACTION, TIME_OF_CONVERSION. Leave it empty to omit it.

event_name
conversion.upload event_name. Wired to data[0].event_name. checkout, add_to_cart,
page_visit, signup, watch_video, lead, search, view_category, custom. Required for
conversion.upload. On conversion.upload the node places it at data[0].event_name.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

action_source
conversion.upload action_source. Wired to data[0].action_source. Required for
conversion.upload. On conversion.upload the node places it at data[0].action_source.
Optional. The value is text.
Allowed values: web, app_android, app_ios, offline. Leave it empty to omit it.

event_time
conversion.upload unix seconds. Wired to data[0].event_time. Required for
conversion.upload. On conversion.upload the node places it at data[0].event_time.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

event_id
conversion.upload dedup id. Wired to data[0].event_id. Used when the operation is
conversion.upload. On conversion.upload the node places it at data[0].event_id.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

user_data
conversion.upload user_data. Wired to data[0].user_data. SHA-256 em and hashed_maids or
IP+UA. Used when the operation is conversion.upload. On conversion.upload the node
places it at data[0].user_data.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

custom_data
conversion.upload custom_data {value, currency, order_id, content_ids,.}. Wired to
data[0].custom_data. Used when the operation is conversion.upload. On conversion.upload
the node places it at data[0].custom_data.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

event_source_url
conversion.upload page URL. Wired to data[0].event_source_url. Used when the operation
is conversion.upload. On conversion.upload the node places it at
data[0].event_source_url.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (provider JSON).

status
Value for this call.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code.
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
Default operation when input.operation is blank.
Required. The value is one of the listed choices.
Allowed values: adAccount.list, campaign.create, campaign.list, adGroup.create,
adGroup.list, ad.create, ad.list, analytics.get, audience.create, conversion.upload.
Default is adAccount.list.

Access token
Stored as access_token. OAuth access token minted outside this node (or conversion
access token). Never on INPUT. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Ad account id
Stored as ad_account_id. Advertiser and ad account id. Path param when INPUT omits it.
Required for all ops except adAccount.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 30.
Optional. The value is a number.
Allowed values: a number. Default is 30.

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
