GOOGLE ANALYTICS

What this node is for
This node uses the official Google Analytics Data API v1beta (analyticsdata.googleapis.com) plus
Admin v1beta accountSummaries (analyticsadmin.googleapis.com). GA4 only . GA4 Data API v1beta +
Admin v1beta.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address comes from the settings
and the operation. The node sends OAuth access token in the Authorization header, after Bearer.
A successful call returns status ok, the HTTP status, and the provider body in data. The vendor
runReport call is POST https://analyticsdata.googleapis.com/v1beta/properties/PROPERTY:runReport
with a bearer token. The body uses date ranges, dimensions, and metrics. This node only runs the
operations in its definition. The Data API is for Google Analytics properties, not legacy
Universal Analytics.

Operations

report.run
The node sends POST analyticsdata.googleapis.com/v1beta/properties/propertyId:runReport.
Required: propertyId, dateRanges, metrics.

report.realtime
The node sends POST analyticsdata.googleapis.com/v1beta/properties/propertyId:runRealtimeReport.
Required: propertyId, metrics.

metadata.get
The node sends GET analyticsdata.googleapis.com/v1beta/properties/propertyId/metadata. Required:
propertyId.

property.list
The node sends GET analyticsadmin.googleapis.com/v1beta/accountSummaries. No extra field is
required.

Input port: input
This port is required. Send one object.

operation
Overrides config operation when non-blank. Accepted values: 'report.run', 'report.realtime',
'metadata.get', 'property.list'. userActivity.search is not offered (UA).
Optional. Text.
Allowed values: report.run, report.realtime, metadata.get, property.list.

propertyId
Numeric GA4 property id. Path becomes properties/{propertyId}. Use 0 on metadata.get for
universal metadata only. No UA- or ga: ids. Required for report.run, report.realtime,
metadata.get. If you set this, it overrides the setting with the same name.
Optional. Text.

dateRanges
report.run: [{ startDate, endDate }] YYYY-MM-DD or NdaysAgo. Required for report.run.
Optional. A list.

dimensions
[{ name }] . max 9 on report.run. Used by report.run, report.realtime.
Optional. A list.

metrics
[{ name }] . at least one for report.run / report.realtime. Required for report.run,
report.realtime.
Optional. A list.

limit
Row cap. Default 10000; API max 250000 . cap at 10000 in this node. Used by report.run,
report.realtime.
Optional. A number.

offset
Pagination offset for report.run. Used by report.run.
Optional. A number.

minuteRanges
report.realtime: [{ startMinutesAgo, endMinutesAgo }]; max 2 ranges. Used by report.realtime.
Optional. A list.

returnPropertyQuota
Include remaining quota object. Used by report.run, report.realtime.
Optional. Yes or no.

pageSize
Admin page size for property.list (cap 200). Used by property.list.
Optional. A number.

pageToken
Admin next page for property.list. Used by property.list.
Optional. Text.

dimensionFilter
Sent with the call as dimensionFilter. Used by report.run, report.realtime.
Optional. Text.

metricFilter
Sent with the call as metricFilter. Used by report.run, report.realtime.
Optional. Text.

orderBys
Sent with the call as orderBys. Used by report.run, report.realtime.
Optional. Text.

keepEmptyRows
Sent with the call as keepEmptyRows. Used by report.run.
Optional. Text.

currencyCode
Sent with the call as currencyCode. Used by report.run.
Optional. Text.

metricAggregations
RunReportRequest.metricAggregations. Accepted values: TOTAL, MINIMUM, MAXIMUM, COUNT. report.run
/ report.realtime. Used by report.run, report.realtime.
Optional. A list.

cohortSpec
RunReportRequest.cohortSpec. report.run only. See GA4 cohortSpec. Used by report.run.
Optional. An object.

comparisons
RunReportRequest.comparisons. report.run. Used by report.run.
Optional. A list.

Output port: output
This port is required. You receive one object.

status
Exact 'ok' on HTTP 2xx.
Optional. Text.

http_status
Upstream status code.
Optional. A number.

data
Provider JSON. Minimize logging of row values.
Optional. An object.

Settings

Operation
Default operation when input.operation is blank. Accepted values: report.run, report.realtime,
metadata.get, property.list.
Required. A choice.
Allowed values: report.run, report.realtime, metadata.get, property.list.

OAuth access token
Google OAuth access token (StudioQuack secret). Scope
https://www.googleapis.com/auth/analytics.readonly (reports) or analytics / analytics.edit
(admin list). Customer supplies a current token. Never log or place on INPUT. Store this as a
secret. Do not send it on the input.
Required. A secret.

Property id
Default numeric GA4 property id when INPUT omits propertyId. The input value overrides this when
both are set.
Optional. Text.

Timeout (seconds)
Per-request HTTP timeout. Positive number; 0 or less becomes 60. Keep below the engine invoke
budget.
Optional. A number.
Default: 60.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
