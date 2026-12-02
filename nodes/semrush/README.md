SEMrush

What this node is for

Official Semrush Analytics v3 + Backlinks v4 + Trends v3 + Projects Position Tracking at this node. Auth: query key. Calls consume API units. Customer owns the account. Do not republish raw datasets. Key is never logged or returned.

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://api.semrush.com. The node sends the key setting as the query parameter key.

Semrush v4 documentation sends the API key in an Authorization header. This node sends the key as a query parameter. The node is what the product accepts.

Operations

domain.overview

Sends GET to /?type=domain_rank. Required input: domain. Query fields: domain, database, display_limit, display_offset, display_date, export_columns, display_sort, display_filter.

domain.organic

Sends GET to /?type=domain_organic. Required input: domain. Query fields: domain, database, display_limit, display_offset, display_date, export_columns, display_sort, display_filter.

domain.adwords

Sends GET to /?type=domain_adwords. Required input: domain. Query fields: domain, database, display_limit, display_offset, display_date, export_columns, display_sort, display_filter.

phrase.this

Sends GET to /?type=phrase_this. Required input: phrase. Query fields: phrase, database, display_limit, display_offset, display_date, export_columns, display_sort, display_filter.

backlinks.overview

Sends GET to /apis/v4/backlinks/v1/overview. Required input: target, target_type. Query fields: target, target_type, export_columns.

traffic.summary

Sends GET to /analytics/ta/api/v3/summary. Required input: targets. Query fields: targets, display_date, country, export_columns.

project.keyword.add

Sends PUT to /management/v1/projects/{campaign_id}/keywords. Required input: campaign_id. Body fields: phrase, keywords, database, project_id.

project.positionTracking.enable

Sends POST to /management/v1/projects/{project_id}/tracking/enable. Required input: project_id. Body fields: url, tracking_url_type, location_id, database, phrase.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets (key) here. Example: {"operation":"domain.overview"}.

operation
Overrides config operation when non-blank.
Optional.
Allowed values: domain.overview, domain.organic, domain.adwords, phrase.this, backlinks.overview, traffic.summary, project.keyword.add, or project.positionTracking.enable.

domain
Hostname without scheme. Required for domain.
Optional.
Allowed values: text.

phrase
Keyword for phrase.this / project.keyword.add.
Optional.
Allowed values: text.

database
Regional DB code (us, uk, …). Required for one-DB overview/organic/adwords/phrase.
Optional.
Allowed values: text.

display_limit
Analytics display_limit (rows) on domain. / phrase.this. Example: 10.
Optional.
Allowed values: a number.

display_offset
Analytics display_offset on domain. / phrase.this.
Optional.
Allowed values: a number.

display_date
Historical date. Analytics YYYYMM15 (often 5× units). Trends YYYY-MM-01.
Optional.
Allowed values: text.

export_columns
Comma-separated column codes.
Optional.
Allowed values: text.

display_sort
Official sort token.
Optional.
Allowed values: text.

display_filter
Official filter expression.
Optional.
Allowed values: text.

target
backlinks.overview domain or URL (max 2000 chars).
Optional.
Allowed values: text.

target_type
backlinks.overview: ROOT_DOMAIN or SUBDOMAIN or SUBFOLDER or PAGE.
Optional.
Allowed values: text.

targets
traffic.summary comma-separated domains (max 200).
Optional.
Allowed values: text.

country
traffic.summary country filter.
Optional.
Allowed values: text.

project_id
Semrush project id for positionTracking.enable.
Optional.
Allowed values: text.

campaign_id
Position Tracking campaign id (projectId_campaignNumber) for project.keyword.add.
Optional.
Allowed values: text.

keywords
Keyword strings for project.keyword.add. Official body keywords[]. Example: ["studioquack","workflow automation"].
Optional.
Allowed values: a list.

url
Tracking URL for project.positionTracking.enable.
Optional.
Allowed values: text.

tracking_url_type
Official tracking URL type for enable.
Optional.
Allowed values: text.

location_id
Location id for position tracking enable.
Optional.
Allowed values: text.

Output port: output

You receive one object on this port when the node finishes. Success: status=ok, http_status, data (provider JSON). Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
This is the status value.
Optional.
Allowed values: ok' on HTTP 2xx.

http_status
Upstream status code.
Optional.
Allowed values: a number.

data
Provider JSON. PII may be present. do not log bodies.
Optional.
Allowed values: an object.

Settings

Operation
Default operation when input.operation is blank.
Required.
Default: domain.overview.
Allowed values: domain.overview, domain.organic, domain.adwords, phrase.this, backlinks.overview, traffic.summary, project.keyword.add, or project.positionTracking.enable.

API key
Semrush API key (StudioQuack secret). Sent as query key=. Never log or place on INPUT. Profile becomes API keys.
Required.
Allowed values: a secret. Do not put this value on the input port.

Database
Regional DB code sent as query database when input.database is blank (e.g. us, uk).
Optional.
Default: us.
Allowed values: text.

Timeout (seconds)
Per-request HTTP timeout. Positive number; =0 uses api_spec default. Keep below the daemon invoke budget.
Optional.
Default: 60.
Allowed values: a number.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
