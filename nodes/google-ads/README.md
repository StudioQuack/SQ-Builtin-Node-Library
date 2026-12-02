GOOGLE ADS

What this node is for
This node uses the official Google Ads API v25 REST at https://googleads.googleapis.com/v25.
Auth: OAuth access token as Bearer (customer supplies a current token). Google Ads API v25 .
GAQL search, mutate, conversions.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://googleads.googleapis.com/v25. The node sends OAuth access token in the Authorization
header, after Bearer. Every call also sends developer-token set to {developerToken},
login-customer-id set to {loginCustomerId}. A successful call returns status ok, the HTTP
status, and the provider body in data.

Operations

customer.list
The node sends GET /customers:listAccessibleCustomers. No extra field is required.

campaign.get
The node sends POST /customers/customerId/googleAds:search. Required: customerId, query.

campaign.list
The node sends POST /customers/customerId/googleAds:search. Required: customerId, query.

campaign.mutate
The node sends POST /customers/customerId/campaigns:mutate. Required: customerId, operations.

adGroup.list
The node sends POST /customers/customerId/googleAds:search. Required: customerId, query.

ad.list
The node sends POST /customers/customerId/googleAds:search. Required: customerId, query.

report.query
The node sends POST /customers/customerId/googleAds:searchStream. Required: customerId, query.

conversion.upload
The node sends POST /customers/customerId:uploadClickConversions. Required: customerId,
conversions.

audience.mutate
The node sends POST /customers/customerId/userLists:mutate. Required: customerId, operations.

Input port: input
This port is required. Send one object.

operation
Overrides config operation when non-blank. Accepted values: 'customer.list', 'campaign.get',
'campaign.list', 'campaign.mutate', 'adGroup.list', 'ad.list', 'report.query',
'conversion.upload', 'audience.mutate'. No trigger.listen.
Optional. Text.
Allowed values: customer.list, campaign.get, campaign.list, campaign.mutate, adGroup.list,
ad.list, report.query, conversion.upload, audience.mutate.

customerId
Target 10-digit customer id (no dashes). Required on all ops except customer.list. Falls back to
config. Required for campaign.get, campaign.list, campaign.mutate, adGroup.list, ad.list,
report.query, conversion.upload, audience.mutate. If you set this, it overrides the setting with
the same name.
Optional. Text.

campaignId
Campaign resource id for campaign.get (Google Ads has no Get RPC; use to build GAQL WHERE
campaign.id = …). Example: 1234567890. If you set this, it overrides the setting with the same
name.
Optional. Text.

query
GAQL for campaign.get/list, adGroup.list, ad.list, report.query. Google Ads has no Get RPC, so
campaign.get must filter by id in the query. Example (list): SELECT campaign.id, campaign.name
FROM campaign. Example (get): SELECT campaign.id, campaign.name, campaign.status FROM campaign
WHERE campaign.id = 1234567890. Required for campaign.get, campaign.list, adGroup.list, ad.list,
report.query.
Optional. Text.

operations
Google Ads mutate operations list (campaign.mutate, audience.mutate). Official operations[].
Required for campaign.mutate, audience.mutate.
Optional. A list.

conversions
uploadClickConversions conversions [{gclid, conversionAction, conversionDateTime,
conversionValue, currencyCode}]. Required for conversion.upload.
Optional. A list.

partialFailure
Allow mixed success on mutate / conversion.upload. Recommended true for uploads. Used by
campaign.mutate, conversion.upload, audience.mutate.
Optional. Yes or no.

pageSize
Search page size. SearchStream may ignore. Used by campaign.get, campaign.list, adGroup.list,
ad.list, report.query.
Optional. A number.

pageToken
Search next-page token. Used by campaign.get, campaign.list, adGroup.list, ad.list.
Optional. Text.

validateOnly
When true, campaign.mutate / conversion.upload / audience.mutate validate without executing.
Used by campaign.mutate, conversion.upload.
Optional. Yes or no.

Output port: output
This port is required. You receive one object.

status
Exact 'ok' on HTTP 2xx.
Optional. Text.

http_status
Upstream status code.
Optional. A number.

data
Provider JSON (camelCase GoogleAdsRow / mutate results).
Optional. An object.

Settings

Operation
Default operation when input.operation is blank. No trigger.listen (Google Ads has no official
campaign webhook).
Required. A choice.
Allowed values: customer.list, campaign.get, campaign.list, campaign.mutate, adGroup.list,
ad.list, report.query, conversion.upload, audience.mutate.

OAuth access token
Google OAuth access token (StudioQuack secret). Scope https://www.googleapis.com/auth/adwords.
Sent as Authorization: Bearer. Customer supplies a current token (engine does not refresh).
Never log or place on INPUT. Store this as a secret. Do not send it on the input.
Required. A secret.

Developer token
Google Ads API Center developer-token (22-char). Sent as header developer-token on every call.
Optional after the 2026-09-09 sunset (servers ignore it); still accepted. Test tokens cannot
touch production accounts. Store this as a secret. Do not send it on the input.
Required. A secret.

Login customer id
MCC manager id for header login-customer-id (10-digit, no dashes). Sent when set; omitted when
blank.
Optional. Text.

Customer id
Default 10-digit target customer id when INPUT omits customerId. The input value overrides this
when both are set.
Optional. Text.

Campaign Id
Default campaign id for campaign.get when INPUT omits campaignId. Example: 1234567890. The input
value overrides this when both are set.
Optional. Text.

Timeout (seconds)
Per-request HTTP timeout. Positive number; 0 or less becomes 60 (searchStream). Keep below the
engine invoke budget.
Optional. A number.
Default: 60.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
