MICROSOFT ADS

What this node is for

Use Microsoft Ads for Microsoft Advertising API v13 REST, campaigns, reports, conversions. Hosts
campaign.api.bingads.microsoft.com and reporting.api.bingads.microsoft.com.

How it works

SOAP is not used (full deprecation 2027-01-31). Auth: OAuth Bearer access_token. The node sends
access_token on the Authorization header, using the prefix Bearer. Calls go to
https://campaign.api.bingads.microsoft.com/CampaignManagement/v13. Every call also sends
DeveloperToken set to the developer_token setting, CustomerId set to the customer_id setting,
CustomerAccountId set to the account_id setting. Choose the operation in settings, or send
operation on the input to override it for one run. Fill the fields that operation needs. Secrets
stay in settings. Do not put them on the input.

Operations

campaign.get
The call is POST /Campaigns/QueryByIds. Required on this operation: account_id, CampaignIds.
Body fields: account_id, CampaignIds, CampaignType, ReturnAdditionalFields.

campaign.list
The call is POST /Campaigns/QueryByAccountId. Required on this operation: account_id. Body
fields: account_id, CampaignType, ReturnAdditionalFields.

campaign.mutate
The call is POST /Campaigns. Required on this operation: account_id, Campaigns. Body fields:
account_id, Campaigns.

adGroup.list
The call is POST /AdGroups/QueryByCampaignId. Required on this operation: CampaignId. Body
fields: CampaignId, ReturnAdditionalFields.

ad.list
The call is POST /Ads/QueryByAdGroupId. Required on this operation: AdGroupId, AdTypes. Body
fields: AdGroupId, AdTypes, ReturnAdditionalFields.

report.submit
The call is POST /GenerateReport/Submit. Required on this operation: ReportRequest. Body fields:
ReportRequest.

report.poll
The call is POST /GenerateReport/Poll. Required on this operation: ReportRequestId. Body fields:
ReportRequestId.

conversion.upload
The call is POST /OfflineConversions/Apply. Required on this operation: OfflineConversions. Body
fields: OfflineConversions.

audience.mutate
The call is POST /Audiences. Required on this operation: Audiences. Body fields: Audiences.

Input port: input

This port is required. Send one object. Per-operation Campaign Management / Reporting REST JSON
fields (PascalCase provider keys). Do not put secrets here. input operation overrides settings.
Required: campaign.get=AccountId+CampaignIds; campaign.list=AccountId;
campaign.mutate=AccountId+Campaigns; adGroup.list=CampaignId; ad.list=AdGroupId+AdTypes;
report.submit=ReportRequest; report.poll=ReportRequestId; conversion.upload=OfflineConversions;
audience.mutate=Audiences.

operation
Overrides settings operation when non-blank. Accepted values: campaign.get or campaign.list or
campaign.mutate or adGroup.list or ad.list or report.submit or report.poll or conversion.upload
or audience.mutate.
Optional. Text.
Allowed values: campaign.

CampaignIds
campaign.get: long campaign ids, max 100. QueryByIds body key.
Optional. A list.
Allowed values: a list, as described above.

CampaignType
Space-delimited flags e.g. Search Shopping. Default Search when omitted. campaign.get /
campaign.list.
Optional. Text.
Allowed values: text, as described above.

ReturnAdditionalFields
Optional additional field flags for campaign.get, campaign.list, adGroup.list, ad.list.
Optional. Text.
Allowed values: text, as described above.

Campaigns
campaign.mutate (POST /Campaigns = AddCampaigns): Campaign objects (Name, BudgetType,
DailyBudget, CampaignType, …). Max 100.
Optional. A list.
Allowed values: a list, as described above.

CampaignId
adGroup.list: parent campaign id. QueryByCampaignId body key. Required for adGroup.list.
Optional. Text.
Allowed values: text, as described above.

AdGroupId
ad.list: parent ad group id. QueryByAdGroupId body key. Required for ad.list.
Optional. Text.
Allowed values: text, as described above.

AdTypes
ad.list: ad type enums e.g. ResponsiveSearch. Required for ad.list.
Optional. A list.
Allowed values: a list, as described above.

ReportRequest
report.submit: derived report request (Type e.g. CampaignPerformanceReportRequest, Aggregation,
Columns, Time, Scope). Required for report.submit. One submit per node run.
Optional. An object.
Allowed values: an object, as described above.

ReportRequestId
report.poll: id from report.submit. Valid ≤ 1 day. One poll per node run. Do not download the
report file here.
Optional. Text.
Allowed values: text, as described above.

OfflineConversions
conversion.upload: ConversionName, ConversionTime UTC, MicrosoftClickId or hashed email. Max
1000. Never log.
Optional. A list.
Allowed values: a list, as described above.

Audiences
audience.mutate (POST /Audiences = AddAudiences): RemarketingList JSON. Max 100. CustomAudience
/ InMarketAudience / SimilarRemarketingList cannot be added.
Optional. A list.
Allowed values: a list, as described above.

Output port: output

You receive one object on this port. Success: status=ok, http_status, data (provider JSON). A
failed call raises an error the workflow can catch on an error boundary.

status
Exact 'ok' on HTTP 2xx.
Optional. Text.
Allowed values: text, as described above.

http_status
Upstream status code.
Optional. A number.
Allowed values: a number, as described above.

data
Provider JSON. Size-capped. Never log secrets or raw PII.
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. Default operation when input.operation is blank. Accepted values:
campaign.get or campaign.list or campaign.mutate or adGroup.list or ad.list or report.submit or
report.poll or conversion.upload or audience.mutate.
Required. A choice. The stored default is campaign.list.
Allowed values: campaign.get, campaign.list, campaign.mutate, adGroup.list, ad.list,
report.submit, report.poll, conversion.upload, audience.mutate.

Access token
The stored name is access_token. Entra (or documented IdP) OAuth access token (a secret stored
on the node). Authorization: Bearer. Refresh outside the hot path. Never on input.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Developer token
The stored name is developer_token. Production developer token from ads.microsoft.com
DevSettings (a secret stored on the node). Sent as header DeveloperToken on every call. Never
log.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Client ID
The stored name is client_id. Entra app (or documented OAuth client) id. Not a secret. Token
refresh only; not sent on Advertising REST calls.
Optional. Text.
Allowed values: text, as described above.

Client secret
The stored name is client_secret. OAuth client secret (a secret stored on the node). Token
refresh only; not sent on Advertising REST calls. Never log.
Optional. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Tenant
The stored name is tenant. Entra tenant for work accounts. Default common. Token refresh only;
not sent on Advertising REST calls.
Optional. Text. The stored default is common.
Allowed values: text, as described above.

Customer id
The stored name is customer_id. Manager account. Sent as header CustomerId on every call. Put
AccountId on input for QueryByAccountId / AddCampaigns bodies.
Required. Text.
Allowed values: text, as described above.

Account id
The stored name is account_id. Ad account. Sent as header CustomerAccountId on every call. Also
send input AccountId when the REST body requires it.
Required. Text.
Allowed values: text, as described above.

Environment
The stored name is environment. prod uses campaign.api.bingads.microsoft.com and
reporting.api.bingads.microsoft.com. Sandbox hosts are not rewritten from this flag, spec paths
are production.
Optional. A choice. The stored default is prod.
Allowed values: prod, sandbox.

Timeout (seconds)
The stored name is timeout_seconds. Per-request HTTP timeout. Positive number; <=0 becomes 45.
Keep below the daemon invoke budget.
Optional. A number. The stored default is 45.
Allowed values: a number, as described above.

When the call fails

On success, status is ok. data is the payload when the operation returns one. http_status is
present when the call used HTTP, and it is absent for work that stays inside the workflow. A
failed call raises an error the workflow can catch on an error boundary. Look for INVALID_INPUT
when a required field is missing or a value is not allowed, AUTH_FAILED when the credential was
rejected, RATE_LIMITED when the service is throttling, HTTP_ followed by the status when the
service returned an error status, REQUEST_FAILED when the call could not be completed. The error
does not include secrets. Check the operation, the required fields for that operation, the
credential, and the identifiers the call needs, such as an id or a host. If the service returns
a message inside data, read that message before you retry. If the status is unauthorized or
forbidden, replace the credential in settings. Do not paste it into the input.
