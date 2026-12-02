TURSO

What this node is for

This node is for Turso. Turso (libSQL HTTP v2), SQL over HTTPS.
Official libSQL SQL-over-HTTP v2.
POST /v2/pipeline and GET /health on the database origin shown below.
execute.sql maps sql → requests[0].stmt.sql with config type=execute.
auth_token is never logged.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting auth_token is sent on the Authorization header as Bearer, then the token.
The base address is https://{database_name}-{organization_slug}.turso.io.

Operations

execute.sql
POST https://{database_name}-{organization_slug}.turso.io/v2/pipeline
Required fields: none.
Body fields: requests.

database.health
GET https://{database_name}-{organization_slug}.turso.io/health
Required fields: none.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.
execute.sql POSTs the entire INPUT JSON (empty bodyFrom); include requests (array of pipeline operations, typically execute then close).

operation
Optional. Text. Overrides config operation when non-blank.
Allowed values: execute.sql or database.health.

requests
Optional. A list. libSQL v2 pipeline requests array (execute then close). Or send top-level sql only. Example: [{"type":"execute","stmt":{"sql":"SELECT 1"}},{"type":"close"}].
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Also sent on execute.sql as body.

sql
Optional. Text. execute.sql statement. Wired to requests[0].stmt.sql. requests[0].type comes from config type (default execute).
Allowed values: text. Leave it empty to omit it.

type
Optional. Text. Pipeline request type for execute.sql. Wired to requests[0].type. Config default execute.
Allowed values: execute or close.
Stored default: execute.

Output port: output

This port is required. You receive one object when the call succeeds.
Success: status=ok, http_status, data (provider JSON).

status
Returned when the call succeeds. Text. The node passes this value through.
Allowed values: ok' on HTTP 2xx.

http_status
Returned when the call succeeds. A number. Upstream status code.
Allowed values: a number.

data
Returned when the call succeeds. An object. Provider JSON (pipeline results, or empty health body).
Allowed values: an object.

Settings

Operation
Required. A choice. Default operation when input.operation is blank.
Allowed values: execute.sql or database.health.
Default: execute.sql.

Database URL
Optional. Text. HTTPS libSQL database origin (from Turso dashboard). libsql:// and turso:// are normalized to https://. Required unless database_name + organization_slug are set. Example: https://mydb-myorg.turso.io.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Database name
Optional. Text. With organization_slug builds https://{database_name}-{organization_slug}.turso.io when database_url is blank.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Organization slug
Optional. Text. Turso organization slug paired with database_name for the database host.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Auth token
Required. Secret text. Turso per-database token (StudioQuack secret). Sent as Authorization: Bearer. Never log or place on INPUT. Create: turso db tokens create.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

type
Optional. Text. Default requests[0].type for execute.sql. Official execute.
Allowed values: text, unless the description above names a tighter set.
Default: execute.

Timeout (seconds)
Optional. A number. Stored name: timeout_seconds. Per-request HTTP timeout. Positive number; <=0 → 25. Keep below the daemon invoke budget.
Allowed values: a number.
Default: 25.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
