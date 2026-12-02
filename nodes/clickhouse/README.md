CLICKHOUSE

What this node is for

Official ClickHouse HTTP interface. GET /?query= (readonly), POST /?query= INSERT with JSONEachRow body, GET /ping.

How it works

Use it for ClickHouse HTTP. SQL and ping. Calls go to http://localhost:8123. The node sends HTTP Basic authentication using the credentials in the settings. The password or API key is a secret and is never logged. Pick an operation, then send the fields that operation needs. ClickHouse treats a GET as read-only. A query that changes data has to use POST. If the user is omitted, ClickHouse uses the name default and an empty password. The user and password can also be URL parameters or the headers X-ClickHouse-User and X-ClickHouse-Key. This node uses the authentication in its settings. The default format is TabSeparated unless the query asks for another format. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

execute.sql
GET /. Requires query. Query fields: query, database, query_id, session_id, wait_end_of_query, and default_format.

insert.rows
POST /. Requires query and rows. Query fields: query, database, query_id, session_id, wait_end_of_query, and default_format.

ping
GET /ping.

Input port: input

This port is required. Send one object. Per-operation fields. execute.sql and insert.rows take official HTTP query parameters (query, database, query_id, session_id, wait_end_of_query, default_format).

operation
Which official HTTP call to run. EXACT: execute.sql, insert.rows, ping. Example: execute.sql.
Optional.
Allowed values: text.

query
Official query URL parameter: the SQL text. execute.sql: readonly SELECT/SHOW (GET). insert.rows: INSERT INTO table FORMAT JSONEachRow (POST body is rows).
Optional on the form. Required for execute.sql and insert.rows.
Allowed values: text.

rows
insert.rows request body. Official JSONEachRow: one JSON object per line (NDJSON), not a JSON array. https://clickhouse.com/docs/interfaces/formats/JSONEachRow Example: {"id":1}\n{"id":2}.
Optional on the form. Required for insert.rows.
Allowed values: text.

database
Official database URL parameter: default database for the query. Example: default. Used by execute.sql and insert.rows.
Optional.
Also sent on execute.sql and insert.rows.
Allowed values: text.

query_id
Official query_id URL parameter (any string). Used to identify or replace a running query. Example: ingest-42.
Optional.
Also sent on execute.sql and insert.rows.
Allowed values: text.

session_id
Official session_id URL parameter for sticky HTTP sessions. Example: etl-session-1. execute.sql and insert.rows.
Optional.
Also sent on execute.sql and insert.rows.
Allowed values: text.

wait_end_of_query
Official wait_end_of_query URL parameter. 1 waits until the query finishes before responding. Example: 1.
Optional.
Also sent on execute.sql and insert.rows.
Allowed values: a number.

default_format
Official default_format URL parameter when SQL has no FORMAT clause. Example: JSONEachRow. execute.sql and insert.rows.
Optional.
Also sent on execute.sql and insert.rows.
Allowed values: text.

Output port: output

You receive this object when the call succeeds. Success: status=ok, http_status, data. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Optional.
Allowed values: text.

http_status
Upstream status code.
Optional.
Allowed values: a number.

data
Provider body (JSON if parseable, else text such as ping Ok.).
Optional.
Allowed values: an object.

Settings

Operation
Default operation when input.operation is blank. EXACT: execute.sql, insert.rows, ping.
Required.
Default: execute.sql.
Allowed values: execute.sql, insert.rows, ping.

User
HTTP Basic username. Default ClickHouse user is often 'default'. Not a secret.
Required.
Default: default.
Allowed values: text.

Password
HTTP Basic password (StudioQuack secret). Never log or place on INPUT. Must be non-empty; set a password on the ClickHouse user if the default is blank.
Required.
Allowed values: a secret value. It is never logged.

Database
Default ClickHouse database sent as the official database query parameter when INPUT database is empty. Example: default.
Optional.
Default: default.
Allowed values: text.

Timeout (seconds)
Per-request HTTP timeout. Positive number; 0 or less to 25. Keep below the daemon invoke budget.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later.
