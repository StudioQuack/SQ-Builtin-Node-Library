GOOGLE ANALYTICS

What this node is for

Official Google Analytics Data API v1beta (analyticsdata.googleapis.com) plus Admin
v1beta accountSummaries (analyticsadmin.googleapis.com). GA4 only, Universal Analytics
is dead; userActivity.search is omitted. Auth: OAuth access token as Bearer (customer
supplies a current token).

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the OAuth access token on the Authorization header, with the prefix
Bearer.

Calls go to https://.

Timeout (seconds) limits how long the node waits. A blank or non-positive value uses 60
seconds.

Send one object on the input with the fields that operation needs. Leave out fields you
are not using. Do not put secrets on the input.

A successful call returns status, http_status, and data. status is ok. http_status is
the vendor status code. data is the vendor body. JSON is parsed into an object. Any
other body is returned as text.

Operations

report.run
Standard dimension/metric report. The node calls POST
https:/analyticsdata.googleapis.com/v1beta/properties/{propertyId}:runReport. Text in
braces is filled from the setting or the input field with that name. Required:
propertyId, dateRanges, and metrics. The body also includes dimensions, dimensionFilter,
metricFilter, limit, offset, orderBys, keepEmptyRows, returnPropertyQuota, currencyCode,
metricAggregations, cohortSpec, and comparisons when those values are set.

report.realtime
Last 30 min (60 min on 360). The node calls POST
https:/analyticsdata.googleapis.com/v1beta/properties/{propertyId}:runRealtimeReport.
Text in braces is filled from the setting or the input field with that name. Required:
propertyId and metrics. The body also includes dimensions, minuteRanges, limit,
returnPropertyQuota, dimensionFilter, metricFilter, orderBys, and metricAggregations
when those values are set.

metadata.get
Dimensions/metrics catalog. The node calls GET
https:/analyticsdata.googleapis.com/v1beta/properties/{propertyId}/metadata. Text in
braces is filled from the setting or the input field with that name. Required:
propertyId.

property.list
List account/property summaries. The node calls GET
https:/analyticsadmin.googleapis.com/v1beta/accountSummaries. The query string includes
pageSize and pageToken.

Input port: input

This port is required. Send one object.
Per-operation fields. propertyId is numeric GA4 id (no properties/ prefix). Do not put
access_token here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: report.run, report.realtime, metadata.get, and property.list. Default is
report.run.

propertyId
Numeric GA4 property id. Path becomes properties/{propertyId}. Use 0 on metadata.get for
universal metadata only. No UA- or ga: ids. Required for report.run, report.realtime,
and metadata.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

dateRanges
report.run: [{ startDate, endDate }] YYYY-MM-DD or NdaysAgo. Required for report.run.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

dimensions
[{ name }], max 9 on report.run. Used when the operation is report.run and
report.realtime.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

metrics
[{ name }], at least one for report.run and report.realtime. Required for report.run and
report.realtime.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

limit
Row cap. Default 10000; API max 250000, cap at 10000 in this node. Used when the
operation is report.run and report.realtime.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

offset
Pagination offset for report.run. Used when the operation is report.run.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

minuteRanges
report.realtime: [{ startMinutesAgo, endMinutesAgo }]; max 2 ranges. Used when the
operation is report.realtime.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

returnPropertyQuota
Include remaining quota object. Include quota object. Realtime quota. Used when the
operation is report.run and report.realtime.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

pageSize
Admin page size for property.list (cap 200). Admin page size (cap 200). Used when the
operation is property.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

pageToken
Admin next page for property.list. Used when the operation is property.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

dimensionFilter
Request-body parameter dimensionFilter for operation: report.run. Used when the
operation is report.run and report.realtime.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

metricFilter
Request-body parameter metricFilter for operation: report.run. Used when the operation
is report.run and report.realtime.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

orderBys
Request-body parameter orderBys for operation: report.run. Used when the operation is
report.run and report.realtime.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

keepEmptyRows
Request-body parameter keepEmptyRows for operation: report.run. Include zero rows. Used
when the operation is report.run.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

currencyCode
Request-body parameter currencyCode for operation: report.run. Used when the operation
is report.run.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

metricAggregations
RunReportRequest.metricAggregations. report.run and report.realtime. Used when the
operation is report.run and report.realtime.
Optional. The value is a list.
Allowed values: TOTAL, MINIMUM, MAXIMUM, COUNT. Leave it empty to omit it.

cohortSpec
RunReportRequest.cohortSpec. report.run only. See GA4 cohortSpec. Used when the
operation is report.run.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

comparisons
RunReportRequest.comparisons. report.run. Used when the operation is report.run.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (rows / metadata /
accountSummaries).

status
HTTP status.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON. Minimize logging of row values.
Returned with the result. The value is an object.
Allowed values: an object.

Settings

Settings stay on the node. A secret is not returned on the output and should not be sent
on the input.

Operation
Default operation when input.operation is blank.
Required. The value is one of the listed choices.
Allowed values: report.run, report.realtime, metadata.get, and property.list. Default is
report.run.

OAuth access token
Stored as access_token. Google OAuth access token. Scope
https://www.googleapis.com/auth/analytics.readonly (reports) or analytics and
analytics.edit (admin list). Customer supplies a current token. Do not put it on the
input. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Property id
Stored as propertyId. Default numeric GA4 property id when INPUT omits propertyId.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 60.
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
