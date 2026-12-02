Ahrefs

What this node is for

Ahrefs, SEO research (API v3). Official Ahrefs API v3 at https://api.ahrefs.com (docs.ahrefs.com OpenAPI 3.0.0). Bearer api_token. v2 is fully deprecated.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting api_token is sent as Authorization Bearer. The service address starts at https://api.ahrefs.com. Site Explorer overview is GET /v3/site-explorer/metrics (no /overview path). Backlinks are GET /v3/site-explorer/all-backlinks. Batch Analysis is POST /v3/batch-analysis/batch-analysis. Paid Lite+ plans consume API units (minimum 50 per billable request).

The calls you can run

siteExplorer.overview
Siteexplorer.overview. Method GET. Path /v3/site-explorer/metrics. The call requires target and date. Query fields: target, date, mode, protocol, country, volume_mode, traffic_mode, and output.

siteExplorer.backlinks
Siteexplorer.backlinks. Method GET. Path /v3/site-explorer/all-backlinks. The call requires target and select. Query fields: target, mode, protocol, select, limit, where, order_by, and output.

keywordsExplorer.overview
Keywordsexplorer.overview. Method GET. Path /v3/keywords-explorer/overview. The call requires country and select. Query fields: keywords, keyword, country, select, limit, and output.

rankTracker.overview
Ranktracker.overview. Method GET. Path /v3/rank-tracker/overview. The call requires project_id, select, date, and device. Query fields: project_id, select, date, device, and output.

serpOverview
Serpoverview. Method GET. Path /v3/serp-overview/serp-overview. The call requires keyword, country, and select. Query fields: keyword, country, select, limit, and output.

batchAnalysis
Batchanalysis. Method POST. Path /v3/batch-analysis/batch-analysis. The call requires targets and select. Body fields: targets, select, order_by, country, volume_mode, top_countries, and output.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here. Set operation to override config.

operation
When this is not empty, it overrides the setting. Accepted catalog verb.
Optional.
Allowed values: siteExplorer.overview, siteExplorer.backlinks, keywordsExplorer.overview, rankTracker.overview, serpOverview, or batchAnalysis. Default is siteExplorer.overview.

target
Domain, URL, or prefix as the endpoint documents. Example: example.com.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

date
YYYY-MM-DD report date; required by siteExplorer.overview (/site-explorer/metrics) and rankTracker.overview (/rank-tracker/overview). Example: 2026-11-01.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

mode
Target mode: domain, prefix, exact.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

protocol
Site Explorer protocol: both, http, https.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

select
Comma-separated columns. Required by several Site Explorer / Keywords Explorer ops.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

limit
Row limit. Example: 100.
Optional.
Allowed values: a number. Default is 0.

where
Per-operation field where. Omit when unused. Never put secrets here.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

order_by
Per-operation field order_by. Omit when unused. Never put secrets here.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

output
Per-operation field output. Omit when unused. Never put secrets here.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

keywords
Keyword or list for Keywords Explorer overview.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

keyword
SERP query.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

country
Per-operation field country. Omit when unused. Never put secrets here.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

project_id
Rank Tracker project id.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

device
Ranking device for rankTracker.overview (required there).  Example: desktop.
Optional.
Allowed values: desktop or mobile. Leave it empty when you do not need it.

targets
Up to 100 targets for batchAnalysis.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

volume_mode
Query-string/request-body parameter volume_mode for operations: siteExplorer.overview, batchAnalysis.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

traffic_mode
Query-string parameter traffic_mode for operation: siteExplorer.overview.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

top_countries
Request-body parameter top_countries for operation: batchAnalysis.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (provider JSON). A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Upstream status code.
Optional.
Allowed values: a number. Default is 0.

data
Provider JSON body. Minimize retained PII.
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Default operation when input.operation is blank. Accepted values: siteExplorer.overview, siteExplorer.backlinks, keywordsExplorer.overview, rankTracker.overview, serpOverview, batchAnalysis.
Required.
Allowed values: siteExplorer.overview, siteExplorer.backlinks, keywordsExplorer.overview, rankTracker.overview, serpOverview, or batchAnalysis. Default is siteExplorer.overview.

Api Token
Ahrefs v3 API token. Bearer. Never log.
Required.
Allowed values: the secret value.

Timeout Seconds
Per-request HTTP timeout. Positive number; <=0 to 25. Keep below the daemon invoke budget.
Optional.
Allowed values: a number. Default is 25.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
