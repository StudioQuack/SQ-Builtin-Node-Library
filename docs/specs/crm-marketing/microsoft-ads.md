MICROSOFT ADS

What this node is for

Official Microsoft Advertising REST v13 (Campaign Management + Reporting). SOAP is not
used (full deprecation 2027-01-31). Auth: OAuth Bearer access_token. extraHeaders send
DeveloperToken, CustomerId, CustomerAccountId from config developer_token and
customer_id and account_id.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the Access token on the Authorization header, with the prefix Bearer.

Calls go to https://campaign.api.bingads.microsoft.com/CampaignManagement/v13.

Every call also sends DeveloperToken from the Developer token setting, CustomerId from
the Customer id setting, and CustomerAccountId from the Account id setting.

Timeout (seconds) limits how long the node waits. A blank or non-positive value uses 45
seconds.

Send one object on the input with the fields that operation needs. Leave out fields you
are not using. Do not put secrets on the input.

A successful call returns status, http_status, and data. status is ok. http_status is
the vendor status code. data is the vendor body. JSON is parsed into an object. Any
other body is returned as text.

Operations

campaign.get
Up to 100 campaign ids. The node calls POST
https://campaign.api.bingads.microsoft.com/CampaignManagement/v13/Campaigns/QueryByIds.
Required: account_id and CampaignIds. The body also includes CampaignType and
ReturnAdditionalFields when those values are set. Placement: account_id is placed at
AccountId.

campaign.list
All campaigns of types in CampaignType (default Search). The node calls POST
https://campaign.api.bingads.microsoft.com/CampaignManagement/v13/Campaigns/QueryByAccountId.
Required: account_id. The body also includes CampaignType and ReturnAdditionalFields
when those values are set. Placement: account_id is placed at AccountId.

campaign.mutate
The node calls POST
https://campaign.api.bingads.microsoft.com/CampaignManagement/v13/Campaigns. Required:
account_id and Campaigns. Placement: account_id is placed at AccountId.

adGroup.list
Ad groups in a campaign. The node calls POST
https://campaign.api.bingads.microsoft.com/CampaignManagement/v13/AdGroups/QueryByCampaignId.
Required: CampaignId. The body also includes ReturnAdditionalFields when those values
are set.

ad.list
Ads in an ad group (AdGroupId + AdTypes). The node calls POST
https://campaign.api.bingads.microsoft.com/CampaignManagement/v13/Ads/QueryByAdGroupId.
Required: AdGroupId and AdTypes. The body also includes ReturnAdditionalFields when
those values are set.

report.submit
Queue async report (e.g. CampaignPerformance). The node calls POST
https://reporting.api.bingads.microsoft.com/Reporting/v13/GenerateReport/Submit.
Required: ReportRequest. This operation uses its own base address, shown above.

report.poll
Poll ReportRequestId; download URL when Success. The node calls POST
https://reporting.api.bingads.microsoft.com/Reporting/v13/GenerateReport/Poll. Required:
ReportRequestId. This operation uses its own base address, shown above.

conversion.upload
Offline conversions (max 1000 and request). The node calls POST
https://campaign.api.bingads.microsoft.com/CampaignManagement/v13/OfflineConversions/Apply.
Required: OfflineConversions.

audience.mutate
The node calls POST
https://campaign.api.bingads.microsoft.com/CampaignManagement/v13/Audiences. Required:
Audiences.

Input port: input

This port is required. Send one object.
Per-operation Campaign Management / Reporting REST JSON fields (PascalCase provider
keys). Do not put secrets here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: campaign.get, campaign.list, campaign.mutate, adGroup.list, ad.list,
report.submit, report.poll, conversion.upload, audience.mutate. Leave it empty to omit
it.

CampaignIds
campaign.get: long campaign ids, max 100. QueryByIds body key. Required for
campaign.get.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

CampaignType
Space-delimited flags e.g. Search Shopping. Default Search when omitted. campaign.get
and campaign.list. Used when the operation is campaign.get and campaign.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

ReturnAdditionalFields
Optional additional field flags for campaign.get, campaign.list, adGroup.list, ad.list.
Used when the operation is campaign.get, campaign.list, adGroup.list, and ad.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Campaigns
campaign.mutate (POST /Campaigns = AddCampaigns): Campaign objects (Name, BudgetType,
DailyBudget, CampaignType,.). Max 100. Required for campaign.mutate.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

CampaignId
adGroup.list: parent campaign id. QueryByCampaignId body key. Required for adGroup.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

AdGroupId
ad.list: parent ad group id. QueryByAdGroupId body key. Required for ad.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

AdTypes
ad.list: ad type enums e.g. ResponsiveSearch. Required for ad.list.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

ReportRequest
report.submit: derived report request (Type e.g. CampaignPerformanceReportRequest,
Aggregation, Columns, Time, Scope). Required for report.submit. One submit per node run.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

ReportRequestId
report.poll: id from report.submit. Valid at most 1 day. One poll per node run. Do not
download the report file here. Required for report.poll.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

OfflineConversions
conversion.upload: ConversionName, ConversionTime UTC, MicrosoftClickId or hashed email.
Max 1000. Required for conversion.upload.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

Audiences
audience.mutate (POST /Audiences = AddAudiences): RemarketingList JSON. Max 100.
CustomAudience and InMarketAudience and SimilarRemarketingList cannot be added. Required
for audience.mutate.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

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
Allowed values: campaign.get, campaign.list, campaign.mutate, adGroup.list, ad.list,
report.submit, report.poll, conversion.upload, audience.mutate. Default is
campaign.list.

Access token
Stored as access_token. Entra (or documented IdP) OAuth access token. Authorization:
Bearer. Refresh outside the hot path. Never on INPUT. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Developer token
Stored as developer_token. Production developer token from ads.microsoft.com
DevSettings. Sent as header DeveloperToken on every call. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Client ID
Stored as client_id. Entra app (or documented OAuth client) id. Not a secret. Token
refresh only; not sent on Advertising REST calls.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Client secret
Stored as client_secret. OAuth client secret. Token refresh only; not sent on
Advertising REST calls.
Optional. The value is a secret.
Allowed values: a secret. Leave it empty to omit it.

Tenant
Entra tenant for work accounts. Default common. Token refresh only; not sent on
Advertising REST calls.
Optional. The value is text.
Allowed values: text. Default is common.

Customer id
Stored as customer_id. Manager account. Sent as header CustomerId on every call. Put
AccountId on INPUT for QueryByAccountId and AddCampaigns bodies.
Required. The value is text.
Allowed values: text. There is no default.

Account id
Stored as account_id. Ad account. Sent as header CustomerAccountId on every call. Also
send INPUT AccountId when the REST body requires it.
Required. The value is text.
Allowed values: text. There is no default.

Environment
prod uses campaign.api.bingads.microsoft.com and reporting.api.bingads.microsoft.com.
Sandbox hosts are not rewritten from this flag, spec paths are production.
Optional. The value is one of the listed choices.
Allowed values: prod and sandbox. Default is prod.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 45.
Optional. The value is a number.
Allowed values: a number. Default is 45.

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
