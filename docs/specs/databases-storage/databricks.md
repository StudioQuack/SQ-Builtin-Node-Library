DATABRICKS

What this node is for

This node is for Databricks. Databricks SQL Statement Execution API 2.0.
Official Databricks SQL Statement Execution API 2.0.
POST /api/2.0/sql/statements, GET /api/2.0/sql/statements/{statement_id}, POST and similar values/cancel.
Bearer access_token (PAT or OAuth).
Customer owns the workspace.
access_token is never logged or returned.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting access_token is sent on the Authorization header as Bearer, then the token.
The base address is https://dbc-xxxxxxxx-xxxx.cloud.databricks.com.

Operations

execute.sql
POST https://dbc-xxxxxxxx-xxxx.cloud.databricks.com/api/2.0/sql/statements
Required fields: warehouse_id, statement.
Body fields: warehouse_id, statement, wait_timeout, catalog, schema, parameters.

statement.get
GET https://dbc-xxxxxxxx-xxxx.cloud.databricks.com/api/2.0/sql/statements/{statement_id}
Required fields: statement_id.

statement.cancel
POST https://dbc-xxxxxxxx-xxxx.cloud.databricks.com/api/2.0/sql/statements/{statement_id}/cancel
Required fields: statement_id.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.
execute.sql requires warehouse_id and statement; optional wait_timeout, catalog, schema, parameters.

operation
Optional. Text. Overrides config operation when non-blank.
Allowed values: execute.sql, statement.get, or statement.cancel.

warehouse_id
Optional. Text. SQL warehouse id for execute.sql. Warehouse must be running. CAN USE required.
Allowed values: text. Leave it empty to omit it.
Required when the operation is execute.sql.

statement
Optional. Text. SQL text for execute.sql. Official JSON key statement. Prefer:name placeholders with parameters[].
Allowed values: text. Leave it empty to omit it.
Required when the operation is execute.sql.

wait_timeout
Optional. Text. Official string, e.g. 10s (0s or 5s, 50s). This node does not auto-poll after CONTINUE.
Allowed values: text. Leave it empty to omit it.
Also sent on execute.sql as body.

catalog
Optional. Text. Default catalog (USE CATALOG).
Allowed values: text. Leave it empty to omit it.
Also sent on execute.sql as body.

schema
Optional. Text. Default schema.
Allowed values: text. Leave it empty to omit it.
Also sent on execute.sql as body.

parameters
Optional. A list. Named SQL parameters for execute.sql. Official array of {name, value, type}. Docs: https://docs.databricks.com/api/workspace/statementexecution/executestatement.
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Also sent on execute.sql as body.

statement_id
Optional. Text. Path id for statement.get and statement.cancel.
Allowed values: text. Leave it empty to omit it.
Required when the operation is statement.get or statement.cancel.

Output port: output

This port is required. You receive one object when the call succeeds.
Success: status=ok, http_status, data (statement_id, status.state, manifest).

status
Returned when the call succeeds. Text. The node passes this value through.
Allowed values: ok' on HTTP 2xx.

http_status
Returned when the call succeeds. A number. Upstream status code.
Allowed values: a number.

data
Returned when the call succeeds. An object. Provider JSON (statement_id, status, manifest, result).
Allowed values: an object.

Settings

Operation
Required. A choice. Default operation when input.operation is blank.
Allowed values: execute.sql, statement.get, or statement.cancel.
Default: execute.sql.

Access token
Required. Secret text. Bearer PAT or OAuth access token (StudioQuack secret). Never log or place on INPUT. OAuth M2M exchange is not performed by this node.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Timeout (seconds)
Optional. A number. Stored name: timeout_seconds. Per-request HTTP timeout. Positive number; <=0 → 60. Keep at or above wait_timeout when waiting synchronously.
Allowed values: a number.
Default: 60.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
