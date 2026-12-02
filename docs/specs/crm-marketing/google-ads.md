GOOGLE ADS

What this node is for

Official Google Ads API v25 REST at https://googleads.googleapis.com/v25. Auth: OAuth
access token as Bearer (customer supplies a current token). extraHeaders send
developer-token from config developerToken and login-customer-id from config
loginCustomerId (blank MCC id omitted). Reads use GAQL via GoogleAdsService.Search and
SearchStream.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the OAuth access token on the Authorization header, with the prefix
Bearer.

Calls go to https://googleads.googleapis.com/v25.

Every call also sends developer-token from the Developer token setting and
login-customer-id from the Login customer id setting.

Timeout (seconds) limits how long the node waits. A blank or non-positive value uses 60
seconds.

Send one object on the input with the fields that operation needs. Leave out fields you
are not using. Do not put secrets on the input.

A successful call returns status, http_status, and data. status is ok. http_status is
the vendor status code. data is the vendor body. JSON is parsed into an object. Any
other body is returned as text.

Operations

customer.list
List customer resource names the token can access. The node calls GET
https://googleads.googleapis.com/v25/customers:listAccessibleCustomers.

campaign.get
One campaign via GAQL. The node calls POST
https://googleads.googleapis.com/v25/customers/{customerId}/googleAds:search. Text in
braces is filled from the setting or the input field with that name. Required:
customerId and query. The body also includes pageSize and pageToken when those values
are set.

campaign.list
Campaigns via GAQL. The node calls POST
https://googleads.googleapis.com/v25/customers/{customerId}/googleAds:search. Text in
braces is filled from the setting or the input field with that name. Required:
customerId and query. The body also includes pageSize and pageToken when those values
are set.

campaign.mutate
Create/update/remove campaigns. The node calls POST
https://googleads.googleapis.com/v25/customers/{customerId}/campaigns:mutate. Text in
braces is filled from the setting or the input field with that name. Required:
customerId and operations. The body also includes partialFailure and validateOnly when
those values are set.

adGroup.list
Ad groups via GAQL. The node calls POST
https://googleads.googleapis.com/v25/customers/{customerId}/googleAds:search. Text in
braces is filled from the setting or the input field with that name. Required:
customerId and query. The body also includes pageSize and pageToken when those values
are set.

ad.list
Ads via GAQL. The node calls POST
https://googleads.googleapis.com/v25/customers/{customerId}/googleAds:search. Text in
braces is filled from the setting or the input field with that name. Required:
customerId and query. The body also includes pageSize and pageToken when those values
are set.

report.query
Reporting GAQL (metrics). The node calls POST
https://googleads.googleapis.com/v25/customers/{customerId}/googleAds:searchStream. Text
in braces is filled from the setting or the input field with that name. Required:
customerId and query. The body also includes pageSize when those values are set.

conversion.upload
Offline click conversions. The node calls POST
https://googleads.googleapis.com/v25/customers/{customerId}:uploadClickConversions. Text
in braces is filled from the setting or the input field with that name. Required:
customerId and conversions. The body also includes partialFailure and validateOnly when
those values are set.

audience.mutate
User list create/update/remove. The node calls POST
https://googleads.googleapis.com/v25/customers/{customerId}/userLists:mutate. Text in
braces is filled from the setting or the input field with that name. Required:
customerId and operations. The body also includes partialFailure when those values are
set.

Input port: input

This port is required. Send one object.
Per-operation fields. Search ops require GAQL in query (allowlist FROM campaign,
ad_group, ad_group_ad, customer).

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: customer.list, campaign.get, campaign.list, campaign.mutate,
adGroup.list, ad.list, report.query, conversion.upload, audience.mutate. Default is
customer.list.

customerId
Target 10-digit customer id (no dashes). Required on all ops except customer.list. Falls
back to config. Required for campaign.get, campaign.list, campaign.mutate, adGroup.list,
ad.list, report.query, conversion.upload, and audience.mutate.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

campaignId
Campaign resource id for campaign.get (Google Ads has no Get RPC; use to build GAQL
WHERE campaign.id =.). Example: 1234567890.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

query
GAQL for campaign.get/list, adGroup.list, ad.list, report.query. Google Ads has no Get
RPC, so campaign.get must filter by id in the query. Example (list): SELECT campaign.id,
campaign.name FROM campaign. Example (get): SELECT campaign.id, campaign.name,
campaign.status FROM campaign WHERE campaign.id = 1234567890. Required for campaign.get,
campaign.list, adGroup.list, ad.list, and report.query.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

operations
Google Ads mutate operations list (campaign.mutate, audience.mutate). Official
operations[]. Required for campaign.mutate and audience.mutate.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

conversions
uploadClickConversions conversions [{gclid, conversionAction, conversionDateTime,
conversionValue, currencyCode}]. Required for conversion.upload.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

partialFailure
Allow mixed success on mutate and conversion.upload. Recommended true for uploads. Used
when the operation is campaign.mutate, conversion.upload, and audience.mutate.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

pageSize
Search page size. SearchStream may ignore. Search page size (SearchStream may ignore).
Used when the operation is campaign.get, campaign.list, adGroup.list, ad.list, and
report.query.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

pageToken
Search next-page token. Next page. Pagination. Used when the operation is campaign.get,
campaign.list, adGroup.list, and ad.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

validateOnly
When true, campaign.mutate and conversion.upload and audience.mutate validate without
executing. Used when the operation is campaign.mutate and conversion.upload.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (GoogleAdsRow JSON).

status
HTTP status.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON (camelCase GoogleAdsRow and mutate results).
Returned with the result. The value is an object.
Allowed values: an object.

Settings

Settings stay on the node. A secret is not returned on the output and should not be sent
on the input.

Operation
Default operation when input.operation is blank. No trigger.listen (Google Ads has no
official campaign webhook).
Required. The value is one of the listed choices.
Allowed values: customer.list, campaign.get, campaign.list, campaign.mutate,
adGroup.list, ad.list, report.query, conversion.upload, audience.mutate. Default is
campaign.list.

OAuth access token
Stored as access_token. Google OAuth access token. Scope
https://www.googleapis.com/auth/adwords. Sent as Authorization: Bearer. Customer
supplies a current token (engine does not refresh). Do not put it on the input. This is
a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Developer token
Stored as developerToken. Google Ads API Center developer-token (22-char). Sent as
header developer-token on every call. Optional after the 2026-09-09 sunset (servers
ignore it); still accepted. Test tokens cannot touch production accounts. This is a
secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Login customer id
Stored as loginCustomerId. MCC manager id for header login-customer-id (10-digit, no
dashes). Sent when set; omitted when blank.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Customer id
Stored as customerId. Default 10-digit target customer id when INPUT omits customerId.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Campaign Id
Stored as campaignId. Default campaign id for campaign.get when INPUT omits campaignId.
Example: 1234567890.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 60
(searchStream).
Optional. The value is a number.
Allowed values: a number. Default is 60.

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
