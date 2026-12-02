X ADS

What this node is for

WARNING: Official X Ads API authentication is OAuth 1.0a request signing
(https://docs.x.com/x-ads-api/fundamentals/authentication). Reads may work with an OAuth
2 bearer where X allows it. Official X Ads API v12 at https://ads-api.x.com/12. Separate
from organic X/Twitter API v2 search. Ads conversion identifiers are PII. Never log
tokens. Customer owns the X Ads account.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://ads-api.x.com/12. The Access token setting is sent as an
Authorization Bearer token. On success the output has status ok, the HTTP status, and
data with the parsed body. Leave optional fields blank when you are not using them. Keep
credentials in the settings.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

account.get

GET https://ads-api.x.com/12/accounts/{account_id}. Requires account_id. Path fields:
account_id.

campaign.create

POST https://ads-api.x.com/12/accounts/{account_id}/campaigns. Requires account_id and
name. Path fields: account_id. Body fields: name, funding_instrument_id,
daily_budget_amount_local_micro, total_budget_amount_local_micro, entity_status,
start_time, and end_time.

campaign.list

GET https://ads-api.x.com/12/accounts/{account_id}/campaigns. Requires account_id. Path
fields: account_id. Query fields: campaign_ids, count, cursor, with_deleted, and
sort_by.

lineItem.create

POST https://ads-api.x.com/12/accounts/{account_id}/line_items. Requires account_id and
campaign_id. Path fields: account_id. Body fields: campaign_id, name, product_type,
placements, objective, bid_amount_local_micro, and entity_status.

lineItem.list

GET https://ads-api.x.com/12/accounts/{account_id}/line_items. Requires account_id. Path
fields: account_id. Query fields: line_item_ids, campaign_ids, count, cursor, and
with_deleted.

promotedTweet.create

POST https://ads-api.x.com/12/accounts/{account_id}/promoted_tweets. Requires
account_id, line_item_id, and tweet_id. Path fields: account_id. Body fields:
line_item_id and tweet_id.

stats.get

GET https://ads-api.x.com/12/stats/accounts/{account_id}. Requires account_id, entity,
and start_time. Path fields: account_id. Query fields: entity, entity_ids, start_time,
end_time, granularity, metric_groups, and placement.

targeting.criteria

POST https://ads-api.x.com/12/accounts/{account_id}/targeting_criteria. Requires
account_id, line_item_id, targeting_type, and targeting_value. Path fields: account_id.
Body fields: line_item_id, targeting_type, targeting_value, and operator_type.

conversion.upload

POST https://ads-api.x.com/12/measurement/conversions/{pixel_id}. Requires pixel_id and
conversions. Path fields: pixel_id. Body fields: conversions.

Input port: input

This port is required. Send one object. Do not put secrets on this port. Per-operation
fields. account_id may come from config. Do not put access_token here. This is the Ads
API, not organic tweet search. Example: {"operation":"campaign.list"}.

operation

Overrides config operation when non-blank. Accepted values: account.get or
campaign.create or campaign.list or lineItem.create or lineItem.list or
promotedTweet.create or stats.get or targeting.criteria or conversion.upload. Optional.
Allowed values: account.get, campaign.create, campaign.list, lineItem.create, lineItem.list, promotedTweet.create, stats.get, targeting.criteria, and conversion.upload.

account_id

Ads account id (path). Overrides config. Example: 18ce54d4x5t.
https://developer.x.com/en/docs/x-ads-api Optional here. Required for account.get,
campaign.create, campaign.list, lineItem.create, lineItem.list, promotedTweet.create,
stats.get, and targeting.criteria.
Allowed values: text.

name

Campaign or line-item name. campaign.create / lineItem.create. Example: Spring sale.
Optional here. Required for campaign.create.
Allowed values: text.

funding_instrument_id

Funding instrument id. campaign.create. Required by X Ads. Optional.
Allowed values: text.

daily_budget_amount_local_micro

Daily budget in local micro units (1 unit = 1e6 micros). campaign.create. Example:
10000000 = 10.00. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

campaign_id

Parent campaign for lineItem.create. Optional here. Required for lineItem.create.
Allowed values: text.

line_item_id

Line item id (promotedTweet.create / targeting.criteria). Optional here. Required for
promotedTweet.create and targeting.criteria.
Allowed values: text.

tweet_id

Tweet id for promotedTweet.create. Optional here. Required for promotedTweet.create.
Allowed values: text.

entity

stats.get entity. Example: CAMPAIGN or LINE_ITEM or PROMOTED_TWEET. Optional here.
Required for stats.get.
Allowed values: CAMPAIGN, LINE_ITEM, and PROMOTED_TWEET.

entity_ids

stats.get comma-separated entity ids. Optional.
Allowed values: text.

start_time

stats.get ISO-8601 (whole hours). Optional here. Required for stats.get.
Allowed values: text.

end_time

stats.get ISO-8601 (whole hours). Optional.
Allowed values: text.

granularity

stats.get granularity as documented. Optional.
Allowed values: text.

metric_groups

stats.get metric groups as documented. Optional.
Allowed values: text.

pixel_id

conversion.upload pixel id. Optional here. Required for conversion.upload.
Allowed values: text.

conversions

conversion.upload events array. Each item: {conversion_time, event_id, identifiers}.
Required on conversion.upload. Optional here. Required for conversion.upload.
Allowed values: an object.

count

Page size (max 1000). Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

cursor

Pagination cursor. Optional.
Allowed values: text.

total_budget_amount_local_micro

Total budget amount local micro. Campaign.create can send it in the JSON body. Optional.
Allowed values: text.

entity_status

Entity status. Campaign.create can send it in the JSON body. lineItem.create can send it
in the JSON body. Optional.
Allowed values: text.

campaign_ids

Campaign ids. Campaign.list can send it as a query parameter. lineItem.list can send it
as a query parameter. Optional.
Allowed values: a list.

with_deleted

With deleted. Campaign.list can send it as a query parameter. lineItem.list can send it
as a query parameter. Optional.
Allowed values: text.

sort_by

Sort by. Campaign.list can send it as a query parameter. Optional.
Allowed values: text.

product_type

Product type. LineItem.create can send it in the JSON body. Optional.
Allowed values: text.

placements

Placements. LineItem.create can send it in the JSON body. Optional.
Allowed values: text.

objective

Objective. LineItem.create can send it in the JSON body. Optional.
Allowed values: text.

bid_amount_local_micro

Bid amount local micro. LineItem.create can send it in the JSON body. Optional.
Allowed values: text.

line_item_ids

Line item ids. LineItem.list can send it as a query parameter. Optional.
Allowed values: text.

placement

Placement. Stats.get can send it as a query parameter. Optional.
Allowed values: text.

targeting_type

Targeting type for targeting.criteria create (e.g. LOCATION, LANGUAGE, PLATFORM).
Optional here. Required for targeting.criteria.
Allowed values: text.

targeting_value

Targeting value for targeting.criteria create. Optional here. Required for
targeting.criteria.
Allowed values: text.

operator_type

Operator type for targeting.criteria (e.g. EQ, NE, GTE). Optional.
Allowed values: text.

Output port: output

The node returns one object on this port. Success: status=ok, http_status, data
(provider JSON). Errors raise a workflow error for the error boundary event
(INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets
are redacted.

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

Default operation when input.operation is blank. Accepted values: account.get or
campaign.create or campaign.list or lineItem.create or lineItem.list or
promotedTweet.create or stats.get or targeting.criteria or conversion.upload. Required.
Allowed values: account.get, campaign.create, campaign.list, lineItem.create, lineItem.list, promotedTweet.create, stats.get, targeting.criteria, and conversion.upload.
Default: account.get.

Access token

OAuth 2 access token from an Ads API-approved app (StudioQuack secret). Sent as
Authorization: Bearer. Never log or place on INPUT. Store this as a credential. Do not
send it on the input. Required.
Allowed values: a secret.

Ad account id

Default ads account id. Overridable on INPUT. Optional here. Required for account.get,
campaign.create, campaign.list, lineItem.create, lineItem.list, promotedTweet.create,
stats.get, and targeting.criteria.
Allowed values: text.

Targeting Type

Targeting type for targeting.criteria create (e.g. LOCATION, LANGUAGE, PLATFORM).
Optional here. Required for targeting.criteria.
Allowed values: text.

Targeting Value

Targeting value for targeting.criteria create. Optional here. Required for
targeting.criteria.
Allowed values: text.

Operator Type

Operator type for targeting.criteria (e.g. EQ, NE, GTE). Optional.
Allowed values: text.

Timeout (seconds)

Per-request HTTP timeout. Positive number; =0 → 30. Keep below the daemon invoke budget.
Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 30.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Success: status=ok,
http_status, data (provider JSON). Errors raise a workflow error for the error boundary
event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED);
secrets are redacted.
