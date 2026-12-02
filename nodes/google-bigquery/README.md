GOOGLE BIGQUERY

What this node is for
This node uses the official BigQuery REST v2 at https://bigquery.googleapis.com. POST
/bigquery/v2/projects/{projectId}/queries and tabledata.insertAll. Google BigQuery REST v2 .
jobs.query and insertAll.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://bigquery.googleapis.com. The node sends OAuth access token in the Authorization header,
after Bearer. A successful call returns status ok, the HTTP status, and the provider body in
data.

Operations

execute.sql
The node sends POST /bigquery/v2/projects/projectId/queries. Required: projectId, query.

table.insert
The node sends POST /bigquery/v2/projects/projectId/datasets/datasetId/tables/tableId/insertAll.
Required: projectId, datasetId, tableId, rows.

Input port: input
This port is required. Send one object.

operation
Overrides config operation when non-blank. Accepted values: 'execute.sql', 'table.insert'.
Optional. Text.
Allowed values: execute.sql, table.insert.

projectId
GCP project id (path). Billed project. Required for execute.sql, table.insert. If you set this,
it overrides the setting with the same name.
Optional. Text.

query
GoogleSQL for execute.sql. Official JSON key query. Required for execute.sql.
Optional. Text.

useLegacySql
Official JSON key. Send false for GoogleSQL. Used by execute.sql.
Optional. Yes or no.

maxResults
Official JSON key maxResults (page size). Used by execute.sql.
Optional. A number.

defaultDataset
DatasetReference object {datasetId, projectId?}. Used by execute.sql.
Optional. An object.

datasetId
Path dataset for table.insert. Required for table.insert.
Optional. Text.

tableId
Path table for table.insert. Required for table.insert.
Optional. Text.

rows
insertAll rows: [{json: {…}, insertId?}]. Required for table.insert.
Optional. An object.

skipInvalidRows
Official insertAll JSON key. Used by table.insert.
Optional. Yes or no.

ignoreUnknownValues
Official insertAll JSON key. Used by table.insert.
Optional. Yes or no.

location
jobs.query location (dataset location). execute.sql. Example: US, EU, us-central1. Used by
execute.sql.
Optional. Text.

timeoutMs
jobs.query timeoutMs. execute.sql. Example: 10000. Used by execute.sql.
Optional. A number.

dryRun
jobs.query dryRun . validate and estimate bytes without running. execute.sql. Used by
execute.sql.
Optional. Yes or no.

useQueryCache
jobs.query useQueryCache. execute.sql. Used by execute.sql.
Optional. Yes or no.

labels
jobs.query labels map. execute.sql. Example: {"team":"finance"}. Used by execute.sql.
Optional. An object.

templateSuffix
tabledata.insertAll templateSuffix . write to tableId+suffix. table.insert. Used by
table.insert.
Optional. Text.

Output port: output
This port is required. You receive one object.

status
Exact 'ok' on HTTP 2xx.
Optional. Text.

http_status
Upstream status code.
Optional. A number.

data
Provider JSON (jobComplete, rows, schema, insertErrors).
Optional. An object.

Settings

Operation
Default operation when input.operation is blank. Accepted values: execute.sql, table.insert.
Required. A choice.
Allowed values: execute.sql, table.insert.

OAuth access token
Bearer access token (StudioQuack secret). Scope bigquery or cloud-platform. Never log or place
on INPUT. Short-lived; refresh outside this node. Store this as a secret. Do not send it on the
input.
Required. A secret.

GCP project
Default projectId when INPUT is empty. The input value overrides this when both are set.
Optional. Text.

Timeout (seconds)
Per-request HTTP timeout. Positive number; 0 or less becomes 45. Keep below the engine invoke
budget.
Optional. A number.
Default: 45.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
