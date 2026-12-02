EUROSTAT

What this node is for
Operations: query, metadata_get. Docs:
https://ec.europa.eu/eurostat/web/user-guides/data-browser/api-data-access/api-detailed-guidelines/api-statistics.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://ec.europa.eu/eurostat/api/dissemination. The call does not use an authorization header.
A successful call returns status ok, the HTTP status, and the provider body in data. The
Eurostat statistics guide builds a URL as the dissemination host, statistics/1.0/data/, then the
dataset code. format and lang are optional. Filters such as geo and time are optional. Responses
use JSON-stat. This node runs only the operations in its definition.

Operations

query
The node sends GET /statistics/1.0/data/datasetCode?format=JSON. Required: datasetCode.

metadata_get
The node sends GET /sdmx/2.1/dataflow/ESTAT/datasetCode?format=JSON. Required: datasetCode.

Input port: input
This port is required. Send one object.

operation
Which official HTTP operation to run. Accepted values: query, metadata_get. Default: first
listed or instance operation. Example: 'query'.
Optional. Text.
Allowed values: query, metadata_get.

datasetCode
Sent with the call as datasetCode. Required for query, metadata_get.
Optional. Text.

geo
Sent with the call as geo. Used by query.
Optional. Text.

geoLevel
query only: aggregate, country, nuts1, nuts2, nuts3, city. Used by query.
Optional. Text.

lang
Response language: EN, FR, DE (case-insensitive). Default upstream is EN. Used by query,
metadata_get.
Optional. Text.

time
query: single TIME_PERIOD (e.g. 2022, 2015-Q4, 2015-02). Not a range . use
sinceTimePeriod/untilTimePeriod instead. Used by query.
Optional. Text.

sinceTimePeriod
query range start (same format as time). Pair with untilTimePeriod; do not combine with time or
lastTimePeriod. Used by query.
Optional. Text.

untilTimePeriod
query range end (same format as time). Pair with sinceTimePeriod. Used by query.
Optional. Text.

lastTimePeriod
query: return the N most recent periods (positive integer). Do not combine with time or
since/until. Used by query.
Optional. A number.

precision
query decimal precision. Official precision. Used by query.
Optional. A number.

Output port: output
This port is required. You receive one object.

status
Exact ok on HTTP 2xx.
Optional. Text.

http_status
Provider HTTP status code.
Optional. A number.

data
Parsed JSON body (or raw text if not JSON). Never includes the API secret.
Optional. An object.

Settings

Operation
Default operation when input.operation is omitted. Accepted values: query, metadata_get.
Required. A choice.
Allowed values: query, metadata_get.

Timeout Seconds
Connect+read timeout seconds. Default 45. Keep under the engine sandbox request budget.
Optional. A number.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
