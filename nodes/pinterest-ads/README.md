Pinterest Ads

What this node is for

Official Pinterest API v5 (only supported version; v3 retired) at https://api.pinterest.com/v5. Ads under the same /v5 host with ads scopes. Organic Pins belong in Social, not this node.

How it works

The node calls https://api.pinterest.com/v5. The credential is sent as a bearer token and stays on the node. Do not put it on the input. The default wait is 30 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. adAccount.list sends GET /ad_accounts. Query fields: page_size, bookmark. campaign.create sends POST /ad_accounts/{ad_account_id}/campaigns. Required fields: ad_account_id, campaigns. Body fields: campaigns. campaign.list sends GET /ad_accounts/{ad_account_id}/campaigns. Required fields: ad_account_id. Query fields: page_size, bookmark, entity_statuses, campaign_ids. adGroup.create sends POST /ad_accounts/{ad_account_id}/ad_groups. Required fields: ad_account_id, ad_groups. Body fields: ad_groups. adGroup.list sends GET /ad_accounts/{ad_account_id}/ad_groups. Required fields: ad_account_id. Query fields: page_size, bookmark, entity_statuses, campaign_ids, ad_group_ids. ad.create sends POST /ad_accounts/{ad_account_id}/ads. Required fields: ad_account_id, ads. Body fields: ads. ad.list sends GET /ad_accounts/{ad_account_id}/ads. Required fields: ad_account_id. Query fields: page_size, bookmark, entity_statuses, campaign_ids, ad_group_ids, ad_ids. analytics.get sends GET /ad_accounts/{ad_account_id}/campaigns/analytics. Required fields: ad_account_id, start_date, end_date, columns, granularity. Query fields: start_date, end_date, granularity, columns, click_window_days, engagement_window_days, view_window_days, conversion_report_time. audience.create sends POST /ad_accounts/{ad_account_id}/customer_lists. Required fields: ad_account_id, name, list_type, records. Body fields: name, list_type, records. conversion.upload sends POST /ad_accounts/{ad_account_id}/events. Required fields: ad_account_id, event_name, action_source, event_time. Query fields: test. Body fields: data, event_name, action_source, event_time, event_id, user_data, custom_data, event_source_url.

Input port: input

This port is required. Per-operation fields. Do not put secrets here. Example keys match api_spec.json required/queryFrom/bodyFrom.

operation

Overrides config operation when non-blank. EXACT: adAccount.list, campaign.create, campaign.list, adGroup.create, adGroup.list, ad.create, ad.list, analytics.get, audience.create, conversion.upload.
Text. Optional. Default: adAccount.list.

ad_account_id

Overrides config. Path /ad_accounts/{ad_account_id}/…
Text. Optional. Required for campaign.create, campaign.list, adGroup.create, adGroup.list, ad.create, ad.list, analytics.get, audience.create, conversion.upload.

campaigns

campaign.create official array of CampaignCreateRequest. Each item: name (required), objective_type (AWARENESS, CONSIDERATION, WEB_CONVERSION, CATALOG_SALES, WEB_SESSIONS, VIDEO_COMPLETION), status (ACTIVE, PAUSED), daily_spend_cap / lifetime_spend_cap in microcurrency, start_time, end_time, tracking_urls. Example: [{"name":"Q4","objective_type":"WEB_CONVERSION","status":"ACTIVE"}].
List. Optional. Required for campaign.create.

ad_groups

adGroup.create official array. Each item: name, campaign_id, billable_event (CLICKTHROUGH, IMPRESSION, VIDEO_V_50_MRC), bid_in_micro_currency, budget_in_micro_currency, budget_type (DAILY, CBO_ADGROUP), targeting_spec, start_time, end_time, status. Example: [{"name":"US","campaign_id":"123","billable_event":"CLICKTHROUGH"}].
List. Optional. Required for adGroup.create.

ads

ad.create official array of AdsCreateRequest. Each item: ad_group_id, creative_type, pin_id, name, status (ACTIVE, PAUSED, ARCHIVED), destination_url, tracking_urls, collection_items_destination_url_template, customizable_cta_type. Example: [{"ad_group_id":"456","pin_id":"789","creative_type":"REGULAR"}].
List. Optional. Required for ad.create.

page_size

List page size; cap 100.
Number. Optional. Used by adAccount.list, campaign.list, adGroup.list, ad.list. Default: 0.

bookmark

Pagination bookmark. One page per node run.
Text. Optional. Used by adAccount.list, campaign.list, adGroup.list, ad.list.

start_date

analytics.get YYYY-MM-DD UTC.
Text. Optional. Required for analytics.get.

end_date

analytics.get YYYY-MM-DD. ≤ 90 days after start.
Text. Optional. Required for analytics.get.

columns

analytics.get required metric list. Common: SPEND_IN_DOLLAR, IMPRESSION_1, CLICKTHROUGH_1, ENGAGEMENT_1, TOTAL_CONVERSIONS. Sent as the columns query value. Example: ["SPEND_IN_DOLLAR","IMPRESSION_1"].
List. Optional. Required for analytics.get.

granularity

analytics.get required. EXACT: TOTAL, DAY, HOUR, WEEK, MONTH. Example: DAY.
Text. Optional. Required for analytics.get.

name

audience.create list name.
Text. Optional. Required for audience.create.

list_type

audience.create customer-list type. EXACT: EMAIL, MAID, LR_ID, PINTEREST_USER_ID. Records must already be SHA-256 hashed. Example: EMAIL.
Text. Optional. Required for audience.create.

records

Hashed identifiers only. Never raw emails. Large lists: split; async jobs out of v1.
List. Optional. Required for audience.create.

data

conversion.upload one event object escape hatch merged into data[0]. Named event_name/action_source/event_time/… win.
Object. Optional. Used by conversion.upload.

test

conversion.upload query. true = validate without recording. Send true. Example: true.
Text. Optional. Used by conversion.upload.

entity_statuses

List filter. Comma-separated ACTIVE,PAUSED,ARCHIVED. campaign.list / adGroup.list / ad.list. Example: ACTIVE,PAUSED.
Text. Optional. Used by campaign.list, adGroup.list, ad.list.

campaign_ids

Comma-separated campaign ids filter for campaign.list / adGroup.list / ad.list. Example: 111,222.
Text. Optional. Used by campaign.list, adGroup.list, ad.list.

ad_group_ids

Comma-separated ad group ids filter for adGroup.list / ad.list. Example: 333.
Text. Optional. Used by adGroup.list, ad.list.

ad_ids

Comma-separated ad ids filter for ad.list. Example: 444.
Text. Optional. Used by ad.list.

click_window_days

analytics.get attribution click window. EXACT: 0, 1, 7, 14, 30, 60. Example: 30.
Number. Optional. Used by analytics.get. Default: 0.

engagement_window_days

analytics.get engagement window. EXACT: 0, 1, 7, 14, 30, 60. Example: 30.
Number. Optional. Used by analytics.get. Default: 0.

view_window_days

analytics.get view window. EXACT: 0, 1, 7, 14, 30, 60. Example: 1.
Number. Optional. Used by analytics.get. Default: 0.

conversion_report_time

analytics.get. EXACT: TIME_OF_AD_ACTION, TIME_OF_CONVERSION. Example: TIME_OF_AD_ACTION.
Text. Optional. Used by analytics.get.

event_name

conversion.upload event_name. Wired to data[0].event_name. checkout, add_to_cart, page_visit, signup, watch_video, lead, search, view_category, custom.
Text. Optional. Required for conversion.upload.

action_source

conversion.upload action_source. Wired to data[0].action_source. EXACT: web, app_android, app_ios, offline.
Text. Optional. Required for conversion.upload.

event_time

conversion.upload unix seconds. Wired to data[0].event_time.
Number. Optional. Required for conversion.upload. Default: 0.

event_id

conversion.upload dedup id. Wired to data[0].event_id.
Text. Optional. Used by conversion.upload.

user_data

conversion.upload user_data. Wired to data[0].user_data. SHA-256 em / hashed_maids or IP+UA. Never log.
Object. Optional. Used by conversion.upload.

custom_data

conversion.upload custom_data {value, currency, order_id, content_ids, …}. Wired to data[0].custom_data.
Object. Optional. Used by conversion.upload.

event_source_url

conversion.upload page URL. Wired to data[0].event_source_url.
Text. Optional. Used by conversion.upload.

Output port: output

This port is required. Success: status=ok, http_status, data (provider JSON). Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted.

status

Exact 'ok' on HTTP 2xx.
Text. Optional.

http_status

Upstream status code.
Number. Optional. Default: 0.

data

Provider JSON. Size-capped. Never log secrets or raw PII.
Object. Optional. Used by conversion.upload.

Settings

Operation

Default operation when input.operation is blank. EXACT: adAccount.list, campaign.create, campaign.list, adGroup.create, adGroup.list, ad.create, ad.list, analytics.get, audience.create, conversion.upload.
Stored as operation. Required. Choice. Default: adAccount.list. Allowed values: adAccount.list, campaign.create, campaign.list, adGroup.create, adGroup.list, ad.create, ad.list, analytics.get, audience.create, conversion.upload.

Access token

OAuth access token minted outside StudioQuack (or conversion access token). Never on INPUT. Never log.
Stored as access_token. Required. Secret.

Ad account id

Advertiser / ad account id. Path param when INPUT omits it. Required for all ops except adAccount.list.
Stored as ad_account_id. Optional. Text.

Timeout (seconds)

Per-request HTTP timeout. Positive number; <=0 to 30. Keep below the daemon invoke budget.
Stored as timeout_seconds. Optional. Number. Default: 30.

When the call fails

Success: status=ok, http_status, data (provider JSON). Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
