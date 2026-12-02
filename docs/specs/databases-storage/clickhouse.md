CLICKHOUSE

What this node is for

This node is for ClickHouse. ClickHouse HTTP, SQL and ping.
Official ClickHouse HTTP interface.
GET /?query= (readonly), POST /?query= INSERT with JSONEachRow body, GET /ping.
HTTP Basic user+password.
Docs: https://clickhouse.com/docs/interfaces/http.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
HTTP Basic uses the setting user as the username and password as the password.
The base address is http://localhost:8123.

Operations

execute.sql
GET http://localhost:8123/
Required fields: query.
Query fields: query, database, query_id, session_id, wait_end_of_query, default_format.

insert.rows
POST http://localhost:8123/
Required fields: query, rows.
Query fields: query, database, query_id, session_id, wait_end_of_query, default_format.
Content type: application/x-ndjson.
The body is the raw value of rows, not a JSON object of every field.

ping
GET http://localhost:8123/ping
Required fields: none.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.
execute.sql and insert.rows take official HTTP query parameters (query, database, query_id, session_id, wait_end_of_query, default_format).

operation
Optional. Text. Which official HTTP call to run. Example: execute.sql.
Allowed values: execute.sql, insert.rows, or ping.
Leave this blank to use the Operation setting.

query
Optional. Text. Official query URL parameter: the SQL text. execute.sql: readonly SELECT/SHOW (GET). insert.rows: INSERT INTO table FORMAT JSONEachRow (POST body is rows).
Allowed values: text. Leave it empty to omit it.
Required when the operation is execute.sql or insert.rows.

rows
Optional. Text. insert.rows request body. Official JSONEachRow: one JSON object per line (NDJSON), not a JSON array. https://clickhouse.com/docs/interfaces/formats/JSONEachRow Example: {"id":1}\n{"id":2}.
Allowed values: text. Leave it empty to omit it.
Required when the operation is insert.rows.

database
Optional. Text. Official database URL parameter: default database for the query. Example: default. Used by execute.sql and insert.rows.
Allowed values: text. Leave it empty to omit it.
Also sent on execute.sql as query, insert.rows as query.

query_id
Optional. Text. Official query_id URL parameter (any string). Used to identify or replace a running query. Example: ingest-42.
Allowed values: text. Leave it empty to omit it.
Also sent on execute.sql as query, insert.rows as query.

session_id
Optional. Text. Official session_id URL parameter for sticky HTTP sessions. Example: etl-session-1. execute.sql and insert.rows.
Allowed values: text. Leave it empty to omit it.
Also sent on execute.sql as query, insert.rows as query.

wait_end_of_query
Optional. A number. Official wait_end_of_query URL parameter. 1 waits until the query finishes before responding. Example: 1.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on execute.sql as query, insert.rows as query.

default_format
Optional. Text. Official default_format URL parameter when SQL has no FORMAT clause. Example: JSONEachRow. execute.sql and insert.rows.
Allowed values: text. Leave it empty to omit it.
Also sent on execute.sql as query, insert.rows as query.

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
Returned when the call succeeds. An object. Provider body (JSON if parseable, else text such as ping Ok.).
Allowed values: an object.

Settings

Operation
Required. A choice. Default operation when input.operation is blank.
Allowed values: execute.sql, insert.rows, or ping.
Default: execute.sql.

User
Required. Text. HTTP Basic username. Default ClickHouse user is often 'default'. Not a secret.
Allowed values: text, unless the description above names a tighter set.
Default: default.

Password
Required. Secret text. HTTP Basic password (StudioQuack secret). Never log or place on INPUT. Must be non-empty; set a password on the ClickHouse user if the default is blank.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Database
Optional. Text. Default ClickHouse database sent as the official database query parameter when INPUT database is empty. Example: default.
Allowed values: text, unless the description above names a tighter set.
Default: default.

Timeout (seconds)
Optional. A number. Stored name: timeout_seconds. Per-request HTTP timeout. Positive number; <=0 → 25. Keep below the daemon invoke budget.
Allowed values: a number.
Default: 25.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
