TURSO

What this node is for

Official libSQL SQL-over-HTTP v2. POST /v2/pipeline and GET /health on the database
origin https://-.turso.io. execute.sql maps sql → requests[0].stmt.sql with config
type=execute. auth_token is never logged.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://{database_name}-{organization_slug}.turso.io. The Auth token setting
is sent as an Authorization Bearer token. On success the output has status ok, the HTTP
status, and data with the parsed body. Leave optional fields blank when you are not
using them. Keep credentials in the settings.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

execute.sql

POST https://{database_name}-{organization_slug}.turso.io/v2/pipeline. No input field is
marked required. Body fields: requests.

database.health

GET https://{database_name}-{organization_slug}.turso.io/health. No input field is
marked required.

Input port: input

This port is required. Send one object. Do not put secrets on this port. Per-operation
fields. execute.sql POSTs the entire INPUT JSON (empty bodyFrom); include requests
(array of pipeline ops, typically execute then close). database.health needs no extra
fields. Do not put auth_token here. Example:
{"operation":"execute.sql","requests":[{"type":"execute","stmt":{"sql":"SELECT
1"}},{"type":"close"}]}.

operation

Overrides config operation when non-blank. Accepted values: 'execute.sql' or
'database.health'. Optional.
Allowed values: execute.sql and database.health.

requests

libSQL v2 pipeline requests array (execute then close). Or send top-level sql only.
Example: [{"type":"execute","stmt":{"sql":"SELECT 1"}},{"type":"close"}]. Optional.
Allowed values: a list.

sql

execute.sql statement. Wired to requests[0].stmt.sql. requests[0].type comes from config
type (default execute). Example: SELECT 1. Optional.
Allowed values: text.

type

Pipeline request type for execute.sql. Wired to requests[0].type. Config default
execute. Accepted values: execute or close. Optional.
Allowed values: execute and close.

Output port: output

The node returns one object on this port. Success: status=ok, http_status, data
(provider JSON). Errors raise a workflow error for the error boundary event
(INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets
are redacted.

status

Exact 'ok' on HTTP 2xx. Optional.
Allowed values: ok.

http_status

Upstream status code. Optional.
Allowed values: a number.

data

Provider JSON (pipeline results, or empty health body). Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Default operation when input.operation is blank. Accepted values: execute.sql or
database.health. Required.
Allowed values: execute.sql and database.health.
Default: execute.sql.

Database URL

HTTPS libSQL database origin (from Turso dashboard). libsql:// and turso:// are
normalized to https://. Required unless database_name + organization_slug are set.
Example: https://mydb-myorg.turso.io Optional.
Allowed values: text.

Database name

With organization_slug builds https://{database_name}-{organization_slug}.turso.io when
database_url is blank. Optional.
Allowed values: text.

Organization slug

Turso organization slug paired with database_name for the database host. Optional.
Allowed values: text.

Auth token

Turso per-database token (StudioQuack secret). Sent as Authorization: Bearer. Never log
or place on INPUT. Create: turso db tokens create. Dashboard database URL is not this
token. Store this as a credential. Do not send it on the input. Required.
Allowed values: a secret.

type

Default requests[0].type for execute.sql. Official execute. Optional.
Allowed values: text.
Default: execute.

Timeout (seconds)

Per-request HTTP timeout. Positive number; =0 → 25. Keep below the daemon invoke budget.
Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Success: status=ok,
http_status, data (provider JSON). Errors raise a workflow error for the error boundary
event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED);
secrets are redacted.
