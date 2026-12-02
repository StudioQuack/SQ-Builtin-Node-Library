INFLUXDB

What this node is for

This node runs a SQL query or an InfluxQL query against InfluxDB 3. The default host in the definition is http://localhost:8181, and you can point the settings at your own server.

How it works

The node calls http://localhost:8181. The access token in settings is sent as a Bearer authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port.

query.sql
Sends POST http://localhost:8181/api/v3/query_sql. You must send db and q.

query.influxql
Sends POST http://localhost:8181/api/v3/query_influxql. You must send db and q.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put token here. Example: {"operation":"query.sql"}.

operation
Overrides config. EXACT: query.sql or query.influxql.
Optional. Text.
Allowed values: query.sql or query.influxql.

db
Database name (official body db).
Optional. Text. Required when you run query.sql or query.influxql.
Allowed values: Text this field accepts. Leave it empty to omit it.

q
SQL or InfluxQL text (official body q).
Optional. Text. Required when you run query.sql or query.influxql.
Allowed values: Text this field accepts. Leave it empty to omit it.

params
Bind parameters for parameterized SQL.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

format
json or jsonl or csv. Default json.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

http_status
Upstream HTTP status code.
Present when the result includes it. Number.
Allowed values: A number.

data
Provider JSON body. Secrets never copied here.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Default operation when input.operation is blank. EXACT: query.sql or query.influxql.
Required. Choice. Default is query.sql.
Allowed values: query.sql or query.influxql.

Token
InfluxDB token (secret). Bearer.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Timeout Seconds
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 then 25.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
