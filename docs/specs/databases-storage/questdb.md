QUESTDB

What this node is for

This node is for QuestDB. QuestDB REST, /exec and /imp.
Official QuestDB REST.
GET /exec?query= and POST /imp.
HTTP Basic user+password (documented for OSS when enabled and for Cloud).
import.csv POSTs multipart/form-data field data (CSV) as /imp requires (https://questdb.com/docs/query/rest-api/).
password is never logged or returned.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
HTTP Basic uses the setting user as the username and password as the password.
The base address is http://localhost:9000.

Operations

execute.sql
GET http://localhost:9000/exec
Required fields: query.
Query fields: query, limit, nm, count, timings.

import.csv
POST http://localhost:9000/imp
Required fields: data.
Query fields: name, timestamp, partitionBy, overwrite, atomicity, delimiter, fmt, forceHeader, skipLev, o3MaxLag, maxUncommittedRows.
Body fields: data, schema.
The body is multipart form data.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.
execute.sql requires query.

operation
Optional. Text. Overrides config operation when non-blank.
Allowed values: execute.sql or import.csv.

query
Optional. Text. SQL for execute.sql GET /exec?query=. Example: SELECT every column FROM sensors LIMIT 10.
Allowed values: text. Leave it empty to omit it.
Required when the operation is execute.sql.

name
Optional. Text. import.csv table name query param. Defaults to the uploaded filename. Example: sensors.
Allowed values: text. Leave it empty to omit it.
Also sent on import.csv as query.

timestamp
Optional. Text. import.csv designated timestamp column name. Example: ts.
Allowed values: text. Leave it empty to omit it.
Also sent on import.csv as query.

partitionBy
Optional. Text. import.csv partition. Default NONE (DAY if timestamp is set). Example: DAY.
Allowed values: NONE, HOUR, DAY, WEEK, MONTH, or YEAR.
Also sent on import.csv as query.

overwrite
Optional. Yes or no. import.csv. true drops and recreates the table. Default false.
Allowed values: yes or no.
Stored default: no.
Also sent on import.csv as query.

data
Optional. Text. import.csv official multipart part name data (curl -F data=@file.csv). CSV/TAB/pipe text, a platform file ContentBlock {mime_type, source, data, name}, or a file list. Example: ts,temp\n2026-01-01T00:00:00.000000Z,21.5.
Allowed values: text. Leave it empty to omit it.
Required when the operation is import.csv.

atomicity
Optional. Text. import.csv error mode. Default skipCol. Example: skipRow.
Allowed values: abort, skipRow, or skipCol.
Also sent on import.csv as query.

delimiter
Optional. Text. import.csv delimiter when auto-detect is not enough. URL-encoded char. Example:, or %3B.
Allowed values: text. Leave it empty to omit it.
Also sent on import.csv as query.

fmt
Optional. Text. import.csv response format. Example: json.
Allowed values: tabular or json.
Also sent on import.csv as query.

forceHeader
Optional. Yes or no. import.csv. true treats the first line as the header. Default false.
Allowed values: yes or no.
Stored default: no.
Also sent on import.csv as query.

skipLev
Optional. Yes or no. import.csv. true ignores rows with extra columns. Default false.
Allowed values: yes or no.
Stored default: no.
Also sent on import.csv as query.

o3MaxLag
Optional. Text. import.csv out-of-order lag for the created table. Example: 10s.
Allowed values: text. Leave it empty to omit it.
Also sent on import.csv as query.

maxUncommittedRows
Optional. A number. import.csv max uncommitted rows before commit. Example: 10000.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on import.csv as query.

schema
Optional. Text. import.csv optional multipart schema part: JSON array of {name, type, pattern}. Example: [{"name":"ts","type":"TIMESTAMP"}].
Allowed values: text. Leave it empty to omit it.
Also sent on import.csv as body.

limit
Optional. A number. execute.sql /exec row cap. Example: 1000.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on execute.sql as query.

nm
Optional. Yes or no. execute.sql. true skips metadata in the JSON response.
Allowed values: yes or no.
Stored default: no.
Also sent on execute.sql as query.

count
Optional. Yes or no. execute.sql. true includes a count field.
Allowed values: yes or no.
Stored default: no.
Also sent on execute.sql as query.

timings
Optional. Yes or no. execute.sql. true includes server timings.
Allowed values: yes or no.
Stored default: no.
Also sent on execute.sql as query.

Output port: output

This port is required. You receive one object when the call succeeds.
Success: status=ok, http_status, data (dataset JSON).

status
Returned when the call succeeds. Text. The node passes this value through.
Allowed values: ok' on HTTP 2xx.

http_status
Returned when the call succeeds. A number. Upstream status code.
Allowed values: a number.

data
Returned when the call succeeds. An object. Provider JSON (columns, dataset, count, timings).
Allowed values: an object.

Settings

Operation
Required. A choice. Default operation when input.operation is blank.
Allowed values: execute.sql or import.csv.
Default: execute.sql.

User
Required. Text. HTTP Basic username. Required by the handler. If OSS has auth disabled, still set a non-empty user; the server typically ignores Authorization.
Allowed values: text, unless the description above names a tighter set.
Default: admin.

Password
Required. Secret text. HTTP Basic password (StudioQuack secret). Never log or place on INPUT. Must be non-empty. Cloud: real password.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Timeout (seconds)
Optional. A number. Stored name: timeout_seconds. Per-request HTTP timeout. Positive number; <=0 → 25. Keep below the daemon invoke budget.
Allowed values: a number.
Default: 25.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
