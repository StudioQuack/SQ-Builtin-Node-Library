Snowflake

What this node is for

Snowflake SQL API v2. Header X-Snowflake-Authorization-Token-Type from config token_type (OAUTH or KEYPAIR_JWT or PROGRAMMATIC_ACCESS_TOKEN). Never log access_token or SQL that embeds secrets.

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://{account_url}. The node sends the access_token setting as a bearer token in the Authorization header. The node also sends these headers: X-Snowflake-Authorization-Token-Type set to {token_type}.

Snowflake documents SQL submission as POST /api/v2/statements. The statement text goes in the body. This node also sends the token type header from the token_type setting.

Operations

execute.sql

Sends POST to /api/v2/statements. Required input: statement. Body fields: statement, timeout, database, schema, warehouse, bindings.

statement.get

Sends GET to /api/v2/statements/{statementHandle}. Required input: statementHandle. Query fields: partition, requestId.

statement.cancel

Sends POST to /api/v2/statements/{statementHandle}/cancel. Required input: statementHandle. Body fields: requestId.

Input port: input

This port is required. Send one object. Per-operation fields. execute.sql requires statement; optional timeout, database, schema, warehouse, bindings. statement.get / statement.cancel require statementHandle. Do not put access_token here. Example: {"operation":"execute.sql","statement":"SELECT 1","warehouse":"COMPUTE_WH"}.

operation
Overrides config operation when non-blank.
Optional.
Allowed values: execute.sql, statement.get, or statement.cancel.

statement
SQL text for execute.sql (POST /api/v2/statements). Required. Do not log if it embeds secrets. Example: select current_version;.
Optional.
Allowed values: text.

timeout
Statement timeout seconds for execute.sql body. Official timeout. Example: 60.
Optional.
Allowed values: a number.

database
Snowflake database for execute.sql body.
Optional.
Allowed values: text.

schema
Snowflake schema for execute.sql body.
Optional.
Allowed values: text.

warehouse
Warehouse for execute.sql body.
Optional.
Allowed values: text.

bindings
Typed bind map for execute.sql, official bindings object {"1":{"type":"FIXED","value":"1"}}.
Optional.
Allowed values: an object.

statementHandle
Path id for statement.get and statement.cancel.
Optional.
Allowed values: text.

partition
Optional GET query param partition (result partition number).
Optional.
Allowed values: text.

requestId
Optional UUID. GET: query param. cancel: JSON body if set.
Optional.
Allowed values: text.

Output port: output

You receive one object on this port when the node finishes. Success: status=ok, http_status, data (result set or handle). Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
This is the Status value.
Optional.
Allowed values: ok' on HTTP 2xx.

http_status
Upstream status code.
Optional.
Allowed values: a number.

data
Provider JSON (statementHandle, data, resultSetMetaData).
Optional.
Allowed values: an object.

Settings

Operation
Default operation when input.operation is blank.
Required.
Default: execute.sql.
Allowed values: execute.sql, statement.get, or statement.cancel.

Access token
Bearer PAT, OAuth access token, or key-pair JWT (StudioQuack secret). Never the account password. Never log or place on INPUT.
Required.
Allowed values: a secret. Do not put this value on the input port.

Token type
X-Snowflake-Authorization-Token-Type. Default KEYPAIR_JWT. Blank omits the header.
Optional.
Default: KEYPAIR_JWT.
Allowed values: KEYPAIR_JWT, OAUTH, or PROGRAMMATIC_ACCESS_TOKEN.

Timeout (seconds)
Per-request HTTP timeout. Positive number; =0 becomes 45. Distinct from SQL API body timeout.
Optional.
Default: 45.
Allowed values: a number.

Account URL host
Account locator host without scheme, e.g. xy12345.us-east-1.snowflakecomputing.com. Substituted into.
Required.
Allowed values: text.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
