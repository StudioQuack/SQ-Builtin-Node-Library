DATABRICKS

What this node is for

Official Databricks SQL Statement Execution API 2.0. POST /api/2.0/sql/statements, GET /api/2.0/sql/statements/{statement_id}, POST …/cancel.

How it works

Calls go to https://dbc-xxxxxxxx-xxxx.cloud.databricks.com. That host is a placeholder. The call reaches your workspace only when the host is your real Databricks workspace address. The node sends an Authorization Bearer header using the access_token setting. Store that value as a secret. It is never logged. This node does not exchange a machine credential for a token. Pick an operation, then send the fields that operation needs. Databricks documents wait_timeout as 0s, or from 5 to 50 seconds, and defaults to 10s. 0s returns immediately with a statement id. A wait from 5 to 50 seconds holds the call until the statement finishes or the wait ends. Databricks also accepts on_wait_timeout of CONTINUE or CANCEL. This node does not send that field, so Databricks keeps its default of CONTINUE, and this node does not poll. Call statement.get with the statement id. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

execute.sql
POST /api/2.0/sql/statements. Requires warehouse_id and statement. Also sends wait_timeout, catalog, schema, and parameters.

statement.get
GET /api/2.0/sql/statements/{statement_id}. Requires statement_id.

statement.cancel
POST /api/2.0/sql/statements/{statement_id}/cancel. Requires statement_id.

Input port: input

This port is required. Send one object. Per-operation fields. execute.sql requires warehouse_id and statement; optional wait_timeout, catalog, schema, parameters.

operation
Overrides config operation when non-blank. EXACT: 'execute.sql', 'statement.get', 'statement.cancel'.
Optional.
Allowed values: text.

warehouse_id
SQL warehouse id for execute.sql. Warehouse must be running. CAN USE required.
Optional on the form. Required for execute.sql.
Allowed values: text.

statement
SQL text for execute.sql. Official JSON key statement. Prefer :name placeholders with parameters[].
Optional on the form. Required for execute.sql.
Allowed values: text.

wait_timeout
Official string, e.g. 10s (0s or 5s to 50s). This node does not auto-poll after CONTINUE.
Optional.
Also sent on execute.sql.
Allowed values: text.

catalog
Default catalog (USE CATALOG).
Optional.
Also sent on execute.sql.
Allowed values: text.

schema
Default schema.
Optional.
Also sent on execute.sql.
Allowed values: text.

parameters
Named SQL parameters for execute.sql. Official array of {name, value, type}. Docs: https://docs.databricks.com/api/workspace/statementexecution/executestatement
Optional.
Also sent on execute.sql.
Allowed values: a list.

statement_id
Path id for statement.get and statement.cancel.
Optional on the form. Required for statement.get and statement.cancel.
Allowed values: text.

Output port: output

You receive this object when the call succeeds. Success: status=ok, http_status, data (statement_id, status.state, manifest). Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Optional.
Allowed values: text.

http_status
Upstream status code.
Optional.
Allowed values: a number.

data
Provider JSON (statement_id, status, manifest, result).
Optional.
Allowed values: an object.

Settings

Operation
Default operation when input.operation is blank. EXACT: execute.sql, statement.get, statement.cancel.
Required.
Default: execute.sql.
Allowed values: execute.sql, statement.get, statement.cancel.

Access token
Bearer PAT or OAuth access token (StudioQuack secret). Never log or place on INPUT. OAuth M2M exchange is not performed by this node.
Required.
Allowed values: a secret value. It is never logged.

Timeout (seconds)
Per-request HTTP timeout. Positive number; 0 or less to 60. Keep at or above wait_timeout when waiting synchronously.
Optional.
Default: 60.
Allowed values: a number.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later.
