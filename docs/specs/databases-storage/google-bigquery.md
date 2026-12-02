GOOGLE BIGQUERY

What this node is for

This node is for Google BigQuery. Google BigQuery REST v2, jobs.query and insertAll.
Official BigQuery REST v2 at https://bigquery.googleapis.com.
POST /bigquery/v2/projects/{projectId}/queries and tabledata.insertAll.
Bearer oauth_access_token.
Customer owns the GCP project.
Bytes billed to that project.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting oauth_access_token is sent on the Authorization header as Bearer, then the token.
The base address is https://bigquery.googleapis.com.

Operations

execute.sql
POST https://bigquery.googleapis.com/bigquery/v2/projects/{projectId}/queries
Required fields: projectId, query.
Body fields: query, useLegacySql, maxResults, defaultDataset, location, timeoutMs, dryRun, useQueryCache, labels.

table.insert
POST https://bigquery.googleapis.com/bigquery/v2/projects/{projectId}/datasets/{datasetId}/tables/{tableId}/insertAll
Required fields: projectId, datasetId, tableId, rows.
Body fields: rows, skipInvalidRows, ignoreUnknownValues, templateSuffix.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.
execute.sql requires projectId and query; optional useLegacySql, maxResults, defaultDataset.

operation
Optional. Text. Overrides config operation when non-blank.
Allowed values: execute.sql or table.insert.

projectId
Optional. Text. GCP project id (path). Billed project.
Allowed values: text. Leave it empty to omit it.
Required when the operation is execute.sql or table.insert.

query
Optional. Text. GoogleSQL for execute.sql. Official JSON key query.
Allowed values: text. Leave it empty to omit it.
Required when the operation is execute.sql.

useLegacySql
Optional. Yes or no. Official JSON key. Send false for GoogleSQL.
Allowed values: yes or no.
Stored default: no.
Also sent on execute.sql as body.

maxResults
Optional. A number. Official JSON key maxResults (page size).
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on execute.sql as body.

defaultDataset
Optional. An object. DatasetReference object {datasetId, projectId?}.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on execute.sql as body.

datasetId
Optional. Text. Path dataset for table.insert.
Allowed values: text. Leave it empty to omit it.
Required when the operation is table.insert.

tableId
Optional. Text. Path table for table.insert.
Allowed values: text. Leave it empty to omit it.
Required when the operation is table.insert.

rows
Optional. An object. insertAll rows: [{json: { and similar values}, insertId?}].
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Required when the operation is table.insert.

skipInvalidRows
Optional. Yes or no. Official insertAll JSON key.
Allowed values: yes or no.
Stored default: no.
Also sent on table.insert as body.

ignoreUnknownValues
Optional. Yes or no. Official insertAll JSON key.
Allowed values: yes or no.
Stored default: no.
Also sent on table.insert as body.

location
Optional. Text. jobs.query location (dataset location). execute.sql. Example: US or EU or us-central1.
Allowed values: text. Leave it empty to omit it.
Also sent on execute.sql as body.

timeoutMs
Optional. A number. jobs.query timeoutMs. execute.sql. Example: 10000.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on execute.sql as body.

dryRun
Optional. Yes or no. jobs.query dryRun, validate and estimate bytes without running. execute.sql.
Allowed values: yes or no.
Stored default: no.
Also sent on execute.sql as body.

useQueryCache
Optional. Yes or no. jobs.query useQueryCache. execute.sql.
Allowed values: yes or no.
Stored default: yes.
Also sent on execute.sql as body.

labels
Optional. An object. jobs.query labels map. execute.sql. Example: {"team":"finance"}.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on execute.sql as body.

templateSuffix
Optional. Text. tabledata.insertAll templateSuffix, write to tableId+suffix. table.insert.
Allowed values: text. Leave it empty to omit it.
Also sent on table.insert as body.

Output port: output

This port is required. You receive one object when the call succeeds.
Success: status=ok, http_status, data.

status
Returned when the call succeeds. Text. The node passes this value through.
Allowed values: ok' on HTTP 2xx.

http_status
Returned when the call succeeds. A number. Upstream status code.
Allowed values: a number.

data
Returned when the call succeeds. An object. Provider JSON (jobComplete, rows, schema, insertErrors).
Allowed values: an object.

Settings

Operation
Required. A choice. Default operation when input.operation is blank.
Allowed values: execute.sql or table.insert.
Default: execute.sql.

OAuth access token
Required. Secret text. Bearer access token (StudioQuack secret). Scope bigquery or cloud-platform. Never log or place on INPUT. Short-lived; refresh outside this node.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

GCP project
Optional. Text. Stored name: projectId. Default projectId when INPUT is empty.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Timeout (seconds)
Optional. A number. Stored name: timeout_seconds. Per-request HTTP timeout. Positive number; <=0 → 45. Keep below the daemon invoke budget.
Allowed values: a number.
Default: 45.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
