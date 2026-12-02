QuestDB

What this node is for

Official QuestDB REST. GET /exec?query= and POST /imp. Default edit api_spec.baseUrl for Cloud (engine cannot bind host). HTTP Basic user+password (documented for OSS when enabled and for Cloud). Import.csv POSTs multipart/form-data field data (CSV) as /imp requires ( password is never logged or returned. Customer owns the instance.

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The node uses HTTP basic authentication. The user name is the user setting and the password is the password setting.

QuestDB documents GET /exec with the SQL in the query parameter, and POST /imp as multipart form data for a CSV import.

Operations

execute.sql

Sends GET to /exec. Required input: query. Query fields: query, limit, nm, count, timings.

import.csv

Sends POST to /imp. Required input: data. Body fields: data, schema. Query fields: name, timestamp, partitionBy, overwrite, atomicity, delimiter, fmt, forceHeader, skipLev, o3MaxLag, maxUncommittedRows. Body format: multipart.

Input port: input

This port is required. Send one object. Per-operation fields. execute.sql requires query. import.csv requires data (CSV) plus optional name, timestamp, partitionBy, overwrite (query params). Do not put password here. Example: {"operation":"execute.sql","query":"SELECT 1"}.

operation
Overrides config operation when non-blank.
Optional.
Allowed values: execute.sql or import.csv.

query
SQL for execute.sql GET /exec?query=. Example: SELECT FROM sensors LIMIT 10.
Optional.
Allowed values: text.

name
import.csv table name query param. Defaults to the uploaded filename. Example: sensors.
Optional.
Allowed values: text.

timestamp
import.csv designated timestamp column name. Example: ts.
Optional.
Allowed values: text.

partitionBy
import.csv partition. Default NONE (DAY if timestamp is set). Example: DAY.
Optional.
Allowed values: NONE, HOUR, DAY, WEEK, MONTH, or YEAR.

overwrite
import.csv. true drops and recreates the table. Default false.
Optional.
Default: false.
Allowed values: true or false.

data
import.csv official multipart part name data (curl -F data=@file.csv). CSV/TAB/pipe text, a platform file ContentBlock {mime_type, source, data, name}, or a file list. Example: ts,temp\n2026-01-01T00:00:00.000000Z,21.5.
Optional.
Allowed values: text.

atomicity
import.csv error mode. Default skipCol. Example: skipRow.
Optional.
Allowed values: abort, skipRow, or skipCol.

delimiter
import.csv delimiter when auto-detect is not enough. URL-encoded char. Example: , or %3B.
Optional.
Allowed values: text.

fmt
import.csv response format. Example: json.
Optional.
Allowed values: tabular or json.

forceHeader
import.csv. true treats the first line as the header. Default false.
Optional.
Default: false.
Allowed values: true or false.

skipLev
import.csv. true ignores rows with extra columns. Default false.
Optional.
Default: false.
Allowed values: true or false.

o3MaxLag
import.csv out-of-order lag for the created table. Example: 10s.
Optional.
Allowed values: text.

maxUncommittedRows
import.csv max uncommitted rows before commit. Example: 10000.
Optional.
Allowed values: a number.

schema
import.csv optional multipart schema part: JSON array of {name, type, pattern}. Example: [{"name":"ts","type":"TIMESTAMP"}].
Optional.
Allowed values: text.

limit
execute.sql /exec row cap. Example: 1000.
Optional.
Allowed values: a number.

nm
execute.sql. true skips metadata in the JSON response.
Optional.
Allowed values: true or false.

count
execute.sql. true includes a count field.
Optional.
Allowed values: true or false.

timings
execute.sql. true includes server timings.
Optional.
Allowed values: true or false.

Output port: output

You receive one object on this port when the node finishes. Success: status=ok, http_status, data (dataset JSON). Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
This is the Status value.
Optional.
Allowed values: ok' on HTTP 2xx.

http_status
Upstream status code.
Optional.
Allowed values: a number.

data
Provider JSON (columns, dataset, count, timings).
Optional.
Allowed values: an object.

Settings

Operation
Default operation when input.operation is blank.
Required.
Default: execute.sql.
Allowed values: execute.sql or import.csv.

User
HTTP Basic username. Required by the. If OSS has auth disabled, still set a non-empty user; the server typically ignores Authorization.
Required.
Default: admin.
Allowed values: text.

Password
HTTP Basic password (StudioQuack secret). Never log or place on INPUT. Must be non-empty. Cloud: real password. OSS with auth off: placeholder so the can send Basic.
Required.
Allowed values: a secret. Do not put this value on the input port.

Timeout (seconds)
Per-request HTTP timeout. Positive number; =0 becomes 25. Keep below the daemon invoke budget.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
