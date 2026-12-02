AHREFS

What this node is for

Official Ahrefs API v3 at https://api.ahrefs.com (docs.ahrefs.com OpenAPI 3.0.0). Bearer
api_token. v2 is fully deprecated. Site Explorer overview is GET
/v3/site-explorer/metrics (no /overview path).

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the Api Token on the Authorization header, with the prefix Bearer.

Calls go to https://api.ahrefs.com.

Timeout Seconds limits how long the node waits. A blank or non-positive value uses 25
seconds.

Send one object on the input with the fields that operation needs. Leave out fields you
are not using. Do not put secrets on the input.

A successful call returns status, http_status, and data. status is ok. http_status is
the vendor status code. data is the vendor body. JSON is parsed into an object. Any
other body is returned as text.

Operations

siteExplorer.overview
Overview metrics for a target (select required). Optional sibling: /domain-rating when
only DR is needed. The node calls GET https://api.ahrefs.com/v3/site-explorer/metrics.
Required: target and date. The query string includes target, date, mode, protocol,
country, volume_mode, traffic_mode, and output.

siteExplorer.backlinks
Backlink rows (select required). Not /backlinks. The node calls GET
https://api.ahrefs.com/v3/site-explorer/all-backlinks. Required: target and select. The
query string includes target, mode, protocol, select, limit, where, order_by, and
output.

keywordsExplorer.overview
Keyword metrics. The node calls GET
https://api.ahrefs.com/v3/keywords-explorer/overview. Required: country and select. The
query string includes keywords, keyword, country, select, limit, and output.

rankTracker.overview
Rank Tracker project overview (0 API units). The node calls GET
https://api.ahrefs.com/v3/rank-tracker/overview. Required: project_id, select, date, and
device. The query string includes project_id, select, date, device, and output.

serpOverview
SERP positions (select, keyword, country required). The node calls GET
https://api.ahrefs.com/v3/serp-overview/serp-overview. Required: keyword, country, and
select. The query string includes keyword, country, select, limit, and output.

batchAnalysis
JSON body: select + targets (1, 100), each target { url, mode, protocol }. The node
calls POST https://api.ahrefs.com/v3/batch-analysis/batch-analysis. Required: targets
and select. The body also includes order_by, country, volume_mode, top_countries, and
output when those values are set.

Input port: input

This port is required. Send one object.
Per-operation fields. Do not put secrets here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: siteExplorer.overview, siteExplorer.backlinks,
keywordsExplorer.overview, rankTracker.overview, serpOverview, and batchAnalysis.
Default is siteExplorer.overview.

target
Domain, URL, or prefix as the endpoint documents. Example: example.com. Required for
siteExplorer.overview and siteExplorer.backlinks.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

date
YYYY-MM-DD report date; required by siteExplorer.overview (/site-explorer/metrics) and
rankTracker.overview (/rank-tracker/overview). Example: 2026-11-01. Required for
siteExplorer.overview and rankTracker.overview.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

mode
Target mode: domain, prefix. Used when the operation is siteExplorer.overview and
siteExplorer.backlinks.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

protocol
Site Explorer protocol: both, http, https. Used when the operation is
siteExplorer.overview and siteExplorer.backlinks.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

select
Comma-separated columns. Required by several Site Explorer and Keywords Explorer ops.
Required for siteExplorer.backlinks, keywordsExplorer.overview, rankTracker.overview,
serpOverview, and batchAnalysis.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

limit
Row limit. Example: 100. Row cap; plan max rows (Help Center 2026-06-18): Lite 100,
Standard 250, Advanced 500, Enterprise unlimited. Default 1000 on this path. Used when
the operation is siteExplorer.backlinks, keywordsExplorer.overview, and serpOverview.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

where
Per-operation field where. Never put secrets here. Used when the operation is
siteExplorer.backlinks.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

order_by
Per-operation field order_by. Never put secrets here. Used when the operation is
siteExplorer.backlinks and batchAnalysis.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

output
Per-operation field output. Never put secrets here. Used when the operation is
siteExplorer.overview, siteExplorer.backlinks, keywordsExplorer.overview,
rankTracker.overview, serpOverview, and batchAnalysis.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

keywords
Keyword or list for Keywords Explorer overview. Used when the operation is
keywordsExplorer.overview.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

keyword
SERP query. Required for serpOverview.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

country
Per-operation field country. Never put secrets here. Required for
keywordsExplorer.overview and serpOverview.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

project_id
Rank Tracker project id. Required for rankTracker.overview.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

device
Ranking device for rankTracker.overview (required there). Example: desktop. Required for
rankTracker.overview.
Optional. The value is text.
Allowed values: desktop, mobile. Leave it empty to omit it.

targets
Up to 100 targets for batchAnalysis. Required for batchAnalysis.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

volume_mode
Query-string/request-body parameter volume_mode for operations: siteExplorer.overview,
batchAnalysis. Used when the operation is siteExplorer.overview and batchAnalysis.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

traffic_mode
Query-string parameter traffic_mode for operation: siteExplorer.overview. Used when the
operation is siteExplorer.overview.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

top_countries
Request-body parameter top_countries for operation: batchAnalysis. Used when the
operation is batchAnalysis.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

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
Provider JSON body. Minimize retained PII.
Returned with the result. The value is an object.
Allowed values: an object.

Settings

Settings stay on the node. A secret is not returned on the output and should not be sent
on the input.

Operation
Default operation when input.operation is blank.
Required. The value is one of the listed choices.
Allowed values: siteExplorer.overview, siteExplorer.backlinks,
keywordsExplorer.overview, rankTracker.overview, serpOverview, and batchAnalysis.
Default is siteExplorer.overview.

Api Token
Stored as api_token. Ahrefs v3 API token. Bearer. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Timeout Seconds
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 25.
Optional. The value is a number.
Allowed values: a number. Default is 25.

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
