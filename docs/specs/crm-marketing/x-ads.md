X ADS

What this node is for

This node is for X Ads. X Ads, Ads API v12 (not organic search).
WARNING: Official X Ads API authentication is OAuth 1.0a request signing (https://docs.x.com/x-ads-api/fundamentals/authentication).
Reads may work with an OAuth 2 bearer where X allows it.
Official X Ads API v12 at https://ads-api.x.com/12.
Separate from organic X/Twitter API v2 search.
Ads conversion identifiers are PII.
This node sends a bearer access token only. Its definition warns that X Ads expects OAuth 1.0a signing, which this node does not do, so writes may return HTTP 401. Reads may work where a bearer token is accepted.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting access_token is sent on the Authorization header as Bearer, then the token.
The base address is https://ads-api.x.com/12.

Operations

account.get
GET https://ads-api.x.com/12/accounts/{account_id}
Required fields: account_id.

campaign.create
POST https://ads-api.x.com/12/accounts/{account_id}/campaigns
Required fields: account_id, name.
Body fields: name, funding_instrument_id, daily_budget_amount_local_micro, total_budget_amount_local_micro, entity_status, start_time, end_time.

campaign.list
GET https://ads-api.x.com/12/accounts/{account_id}/campaigns
Required fields: account_id.
Query fields: campaign_ids, count, cursor, with_deleted, sort_by.

lineItem.create
POST https://ads-api.x.com/12/accounts/{account_id}/line_items
Required fields: account_id, campaign_id.
Body fields: campaign_id, name, product_type, placements, objective, bid_amount_local_micro, entity_status.

lineItem.list
GET https://ads-api.x.com/12/accounts/{account_id}/line_items
Required fields: account_id.
Query fields: line_item_ids, campaign_ids, count, cursor, with_deleted.

promotedTweet.create
POST https://ads-api.x.com/12/accounts/{account_id}/promoted_tweets
Required fields: account_id, line_item_id, tweet_id.
Body fields: line_item_id, tweet_id.

stats.get
GET https://ads-api.x.com/12/stats/accounts/{account_id}
Required fields: account_id, entity, start_time.
Query fields: entity, entity_ids, start_time, end_time, granularity, metric_groups, placement.

targeting.criteria
POST https://ads-api.x.com/12/accounts/{account_id}/targeting_criteria
Required fields: account_id, line_item_id, targeting_type, targeting_value.
Body fields: line_item_id, targeting_type, targeting_value, operator_type.

conversion.upload
POST https://ads-api.x.com/12/measurement/conversions/{pixel_id}
Required fields: pixel_id, conversions.
Body fields: conversions.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.
account_id may come from config.

operation
Optional. Text. Overrides config operation when non-blank.
Allowed values:
account.get
campaign.create
campaign.list
lineItem.create
lineItem.list
promotedTweet.create
stats.get
targeting.criteria
conversion.upload

account_id
Optional. Text. Ads account id (path). Overrides config. Example: 18ce54d4x5t.
Allowed values: text. Leave it empty to omit it.
Required when the operation is account.get, campaign.create, campaign.list, lineItem.create, lineItem.list, promotedTweet.create, stats.get, or targeting.criteria.

name
Optional. Text. Campaign or line-item name. campaign.create / lineItem.create. Example: Spring sale.
Allowed values: text. Leave it empty to omit it.
Required when the operation is campaign.create.
Also sent on lineItem.create as body.

funding_instrument_id
Optional. Text. Funding instrument id. campaign.create. Required by X Ads.
Allowed values: text. Leave it empty to omit it.
Also sent on campaign.create as body.

daily_budget_amount_local_micro
Optional. A number. Daily budget in local micro units (1 unit = 1e6 micros). campaign.create. Example: 10000000 = 10.00.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on campaign.create as body.

campaign_id
Optional. Text. Parent campaign for lineItem.create.
Allowed values: text. Leave it empty to omit it.
Required when the operation is lineItem.create.

line_item_id
Optional. Text. Line item id (promotedTweet.create / targeting.criteria).
Allowed values: text. Leave it empty to omit it.
Required when the operation is promotedTweet.create or targeting.criteria.

tweet_id
Optional. Text. Tweet id for promotedTweet.create.
Allowed values: text. Leave it empty to omit it.
Required when the operation is promotedTweet.create.

entity
Optional. Text. stats.get entity. Example: CAMPAIGN or LINE_ITEM or PROMOTED_TWEET.
Allowed values: text. Leave it empty to omit it.
Required when the operation is stats.get.

entity_ids
Optional. Text. stats.get comma-separated entity ids.
Allowed values: text. Leave it empty to omit it.
Also sent on stats.get as query.

start_time
Optional. Text. stats.get ISO-8601 (whole hours).
Allowed values: text. Leave it empty to omit it.
Required when the operation is stats.get.
Also sent on campaign.create as body.

end_time
Optional. Text. stats.get ISO-8601 (whole hours).
Allowed values: text. Leave it empty to omit it.
Also sent on campaign.create as body, stats.get as query.

granularity
Optional. Text. stats.get granularity as documented.
Allowed values: text. Leave it empty to omit it.
Also sent on stats.get as query.

metric_groups
Optional. Text. stats.get metric groups as documented.
Allowed values: text. Leave it empty to omit it.
Also sent on stats.get as query.

pixel_id
Optional. Text. conversion.upload pixel id.
Allowed values: text. Leave it empty to omit it.
Required when the operation is conversion.upload.

conversions
Optional. An object. conversion.upload events array. Each item: {conversion_time, event_id, identifiers}. Required on conversion.upload.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Required when the operation is conversion.upload.

count
Optional. A number. Page size (max 1000).
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on campaign.list as query, lineItem.list as query.

cursor
Optional. Text. Pagination cursor.
Allowed values: text. Leave it empty to omit it.
Also sent on campaign.list as query, lineItem.list as query.

total_budget_amount_local_micro
Optional. Text. Request-body parameter total_budget_amount_local_micro for operation: campaign.create.
Allowed values: text. Leave it empty to omit it.
Also sent on campaign.create as body.

entity_status
Optional. Text. Request-body parameter entity_status for operations: campaign.create, lineItem.create.
Allowed values: text. Leave it empty to omit it.
Also sent on campaign.create as body, lineItem.create as body.

campaign_ids
Optional. A list. Query-string parameter campaign_ids for operations: campaign.list, lineItem.list.
Allowed values: a list. Leave it empty when you are not setting it.
Also sent on campaign.list as query, lineItem.list as query.

with_deleted
Optional. Text. Query-string parameter with_deleted for operations: campaign.list, lineItem.list.
Allowed values: text. Leave it empty to omit it.
Also sent on campaign.list as query, lineItem.list as query.

sort_by
Optional. Text. Query-string parameter sort_by for operation: campaign.list.
Allowed values: text. Leave it empty to omit it.
Also sent on campaign.list as query.

product_type
Optional. Text. Request-body parameter product_type for operation: lineItem.create.
Allowed values: text. Leave it empty to omit it.
Also sent on lineItem.create as body.

placements
Optional. Text. Request-body parameter placements for operation: lineItem.create.
Allowed values: text. Leave it empty to omit it.
Also sent on lineItem.create as body.

objective
Optional. Text. Request-body parameter objective for operation: lineItem.create.
Allowed values: text. Leave it empty to omit it.
Also sent on lineItem.create as body.

bid_amount_local_micro
Optional. Text. Request-body parameter bid_amount_local_micro for operation: lineItem.create.
Allowed values: text. Leave it empty to omit it.
Also sent on lineItem.create as body.

line_item_ids
Optional. Text. Query-string parameter line_item_ids for operation: lineItem.list.
Allowed values: text. Leave it empty to omit it.
Also sent on lineItem.list as query.

placement
Optional. Text. Query-string parameter placement for operation: stats.get.
Allowed values: text. Leave it empty to omit it.
Also sent on stats.get as query.

targeting_type
Optional. Text. Targeting type for targeting.criteria create (e.g. LOCATION, LANGUAGE, PLATFORM).
Allowed values: text. Leave it empty to omit it.
Required when the operation is targeting.criteria.

targeting_value
Optional. Text. Targeting value for targeting.criteria create.
Allowed values: text. Leave it empty to omit it.
Required when the operation is targeting.criteria.

operator_type
Optional. Text. Operator type for targeting.criteria (e.g. EQ, NE, GTE).
Allowed values: text. Leave it empty to omit it.
Also sent on targeting.criteria as body.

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
Returned when the call succeeds. An object. Provider JSON. May contain PII, never log values.
Allowed values: an object.

Settings

Operation
Required. A choice. Default operation when input.operation is blank.
Allowed values:
account.get
campaign.create
campaign.list
lineItem.create
lineItem.list
promotedTweet.create
stats.get
targeting.criteria
conversion.upload
Default: account.get.

Access token
Required. Secret text. OAuth 2 access token from an Ads API-approved app (StudioQuack secret). Sent as Authorization: Bearer. Never log or place on INPUT.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Ad account id
Optional. Text. Stored name: account_id. Default ads account id. Overridable on INPUT.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Targeting Type
Optional. Text. Targeting type for targeting.criteria create (e.g. LOCATION, LANGUAGE, PLATFORM).
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Targeting Value
Optional. Text. Targeting value for targeting.criteria create.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Operator Type
Optional. Text. Operator type for targeting.criteria (e.g. EQ, NE, GTE).
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Timeout (seconds)
Optional. A number. Stored name: timeout_seconds. Per-request HTTP timeout. Positive number; <=0 → 30. Keep below the daemon invoke budget.
Allowed values: a number.
Default: 30.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
A 401 on a write often means the bearer token was not accepted. This node does not sign OAuth 1.0a requests.
