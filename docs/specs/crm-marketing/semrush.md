SEMRUSH

What this node is for

Official Semrush Analytics v3 + Backlinks v4 + Trends v3 + Projects Position Tracking at
https://api.semrush.com. Auth: query key. Calls consume API units.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the API key as a query parameter named key.

Calls go to https://api.semrush.com.

Timeout (seconds) limits how long the node waits. A blank or non-positive value uses 60
seconds.

Send one object on the input with the fields that operation needs. Leave out fields you
are not using. Do not put secrets on the input.

A successful call returns status, http_status, and data. status is ok. http_status is
the vendor status code. data is the vendor body. JSON is parsed into an object. Any
other body is returned as text.

Operations

domain.overview
One-database Domain Overview (10 units/line live; 50 historical). The node calls GET
https://api.semrush.com/?type=domain_rank. Required: domain. The query string includes
domain, database, display_limit, display_offset, display_date, export_columns,
display_sort, and display_filter.

domain.organic
Organic keywords for a domain. The node calls GET
https://api.semrush.com/?type=domain_organic. Required: domain. The query string
includes domain, database, display_limit, display_offset, display_date, export_columns,
display_sort, and display_filter.

domain.adwords
Paid keywords. The node calls GET https://api.semrush.com/?type=domain_adwords.
Required: domain. The query string includes domain, database, display_limit,
display_offset, display_date, export_columns, display_sort, and display_filter.

phrase.this
Keyword overview for one phrase. The node calls GET
https://api.semrush.com/?type=phrase_this. Required: phrase. The query string includes
phrase, database, display_limit, display_offset, display_date, export_columns,
display_sort, and display_filter.

backlinks.overview
v4 backlink aggregates (v3 /analytics/v1/ is deprecated). The node calls GET
https://api.semrush.com/apis/v4/backlinks/v1/overview. Required: target and target_type.
The query string includes target, target_type, and export_columns.

traffic.summary
Trends Traffic Summary (1 unit/line). The node calls GET
https://api.semrush.com/analytics/ta/api/v3/summary. Required: targets. The query string
includes targets, display_date, country, and export_columns.

project.keyword.add
Add keywords to an existing Position Tracking campaign. The node calls PUT
https://api.semrush.com/management/v1/projects/{campaign_id}/keywords. Text in braces is
filled from the setting or the input field with that name. Required: campaign_id. The
body also includes phrase, keywords, database, and project_id when those values are set.

project.positionTracking.enable
Enable Position Tracking on a project. The node calls POST
https://api.semrush.com/management/v1/projects/{project_id}/tracking/enable. Text in
braces is filled from the setting or the input field with that name. Required:
project_id. The body also includes url, tracking_url_type, location_id, database, and
phrase when those values are set.

Input port: input

This port is required. Send one object.
Per-operation fields. Do not put secrets (key) here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: domain.overview, domain.organic, domain.adwords, phrase.this,
backlinks.overview, traffic.summary, project.keyword.add, and
project.positionTracking.enable. Default is domain.overview.

domain
Hostname without scheme. Required for domain operations. Required for domain.overview,
domain.organic, and domain.adwords.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

phrase
Keyword for phrase.this and project.keyword.add. Required for phrase.this.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

database
Regional DB code (us, uk,.). Required for one-DB overview/organic/adwords/phrase. Used
when the operation is domain.overview, domain.organic, domain.adwords, phrase.this,
project.keyword.add, and project.positionTracking.enable.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

display_limit
Analytics display_limit (rows) on domain operations and phrase.this. Example: 10. Used
when the operation is domain.overview, domain.organic, domain.adwords, and phrase.this.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

display_offset
Analytics display_offset on domain operations and phrase.this. Used when the operation
is domain.overview, domain.organic, domain.adwords, and phrase.this.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

display_date
Historical date. Analytics YYYYMM15 (often 5× units). Trends YYYY-MM-01. Used when the
operation is domain.overview, domain.organic, domain.adwords, phrase.this, and
traffic.summary.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

export_columns
Comma-separated column codes. Subset of v4 fields. Default visits/users columns. Used
when the operation is domain.overview, domain.organic, domain.adwords, phrase.this,
backlinks.overview, and traffic.summary.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

display_sort
Official sort token. Used when the operation is domain.overview, domain.organic,
domain.adwords, and phrase.this.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

display_filter
Official filter expression. Used when the operation is domain.overview, domain.organic,
domain.adwords, and phrase.this.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

target
backlinks.overview domain or URL (max 2000 chars). Required for backlinks.overview.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

target_type
backlinks.overview: ROOT_DOMAIN, SUBDOMAIN, SUBFOLDER, PAGE. Required for
backlinks.overview.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

targets
traffic.summary comma-separated domains (max 200). Required for traffic.summary.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

country
traffic.summary country filter. Used when the operation is traffic.summary.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

project_id
Semrush project id for positionTracking.enable. Required for
project.positionTracking.enable.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

campaign_id
Position Tracking campaign id (projectId_campaignNumber) for project.keyword.add.
Required for project.keyword.add.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

keywords
Keyword strings for project.keyword.add. Official body keywords[]. Example:
["studioquack", "workflow automation"]. Used when the operation is project.keyword.add.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

url
Tracking URL for project.positionTracking.enable. Used when the operation is
project.positionTracking.enable.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

tracking_url_type
Official tracking URL type for enable. Used when the operation is
project.positionTracking.enable.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

location_id
Location id for position tracking enable. From Universal location search. Used when the
operation is project.positionTracking.enable.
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
Provider JSON. PII may be present, do not log bodies.
Returned with the result. The value is an object.
Allowed values: an object.

Settings

Settings stay on the node. A secret is not returned on the output and should not be sent
on the input.

Operation
Default operation when input.operation is blank.
Required. The value is one of the listed choices.
Allowed values: domain.overview, domain.organic, domain.adwords, phrase.this,
backlinks.overview, traffic.summary, project.keyword.add, and
project.positionTracking.enable. Default is domain.overview.

API key
Stored as key. Semrush API key. Sent as query key=. Do not put it on the input. Profile
to API keys. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Database
Regional DB code sent as query database when input.database is blank (e.g. us, uk).
Optional. The value is text.
Allowed values: text. Default is us.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; 0 or less uses the
default timeout.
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
