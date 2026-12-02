SNOWFLAKE

What this node is for

This node is for Snowflake. Snowflake SQL API v2, statements.
Snowflake SQL API v2 at https://{account_url}/api/v2/statements.
Docs: https://docs.snowflake.com/en/developer-guide/sql-api/reference.
Header X-Snowflake-Authorization-Token-Type from config token_type (OAUTH or KEYPAIR_JWT or PROGRAMMATIC_ACCESS_TOKEN).
Never log access_token or SQL that embeds secrets.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting access_token is sent on the Authorization header as Bearer, then the token.
The base address is https://{account_url}.
Every request also sends X-Snowflake-Authorization-Token-Type taken from the settings.

Operations

execute.sql
POST https://{account_url}/api/v2/statements
Required fields: statement.
Body fields: statement, timeout, database, schema, warehouse, bindings.

statement.get
GET https://{account_url}/api/v2/statements/{statementHandle}
Required fields: statementHandle.
Query fields: partition, requestId.

statement.cancel
POST https://{account_url}/api/v2/statements/{statementHandle}/cancel
Required fields: statementHandle.
Body fields: requestId.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.
execute.sql requires statement; optional timeout, database, schema, warehouse, bindings.

operation
Optional. Text. Overrides config operation when non-blank.
Allowed values: execute.sql, statement.get, or statement.cancel.

statement
Optional. Text. SQL text for execute.sql (POST /api/v2/statements). Required. Do not log if it embeds secrets.
Allowed values: text. Leave it empty to omit it.
Required when the operation is execute.sql.

timeout
Optional. A number. Statement timeout seconds for execute.sql body. Official timeout. Example: 60.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on execute.sql as body.

database
Optional. Text. Snowflake database for execute.sql body.
Allowed values: text. Leave it empty to omit it.
Also sent on execute.sql as body.

schema
Optional. Text. Snowflake schema for execute.sql body.
Allowed values: text. Leave it empty to omit it.
Also sent on execute.sql as body.

warehouse
Optional. Text. Warehouse for execute.sql body.
Allowed values: text. Leave it empty to omit it.
Also sent on execute.sql as body.

bindings
Optional. An object. Typed bind map for execute.sql, official bindings object {"1":{"type":"FIXED","value":"1"}}.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on execute.sql as body.

statementHandle
Optional. Text. Path id for statement.get and statement.cancel.
Allowed values: text. Leave it empty to omit it.
Required when the operation is statement.get or statement.cancel.

partition
Optional. Text. Optional GET query param partition (result partition number).
Allowed values: text. Leave it empty to omit it.
Also sent on statement.get as query.

requestId
Optional. Text. Optional UUID. GET: query param. cancel: JSON body if set.
Allowed values: text. Leave it empty to omit it.
Also sent on statement.get as query, statement.cancel as body.

Output port: output

This port is required. You receive one object when the call succeeds.
Success: status=ok, http_status, data (result set or handle).

status
Returned when the call succeeds. Text. The node passes this value through.
Allowed values: ok' on HTTP 2xx (including 202 accepted).

http_status
Returned when the call succeeds. A number. Upstream status code.
Allowed values: a number.

data
Returned when the call succeeds. An object. Provider JSON (statementHandle, data, resultSetMetaData).
Allowed values: an object.

Settings

Operation
Required. A choice. Default operation when input.operation is blank.
Allowed values: execute.sql, statement.get, or statement.cancel.
Default: execute.sql.

Access token
Required. Secret text. Bearer PAT, OAuth access token, or key-pair JWT (StudioQuack secret). Never the account password. Never log or place on INPUT.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Token type
Optional. Text. X-Snowflake-Authorization-Token-Type. EXACT: KEYPAIR_JWT or OAUTH or PROGRAMMATIC_ACCESS_TOKEN (https://docs.snowflake.com/en/developer-guide/sql-api/authenticating). Default KEYPAIR_JWT. Blank omits the header.
Allowed values: text, unless the description above names a tighter set.
Default: KEYPAIR_JWT.

Timeout (seconds)
Optional. A number. Stored name: timeout_seconds. Per-request HTTP timeout. Positive number; <=0 → 45. Distinct from SQL API body timeout.
Allowed values: a number.
Default: 45.

Account URL host
Required. Text. Stored name: account_url. Account locator host without scheme, e.g. xy12345.us-east-1.snowflakecomputing.com. Substituted into https://{account_url}.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
