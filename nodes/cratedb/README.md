CRATEDB

What this node is for

Official CrateDB HTTP SQL. POST /_sql with JSON stmt and args (table.insert also bulk_args).

How it works

Use it for CrateDB HTTP. POST /_sql. Calls go to http://localhost:4200. The node sends HTTP Basic authentication using the credentials in the settings. The password or API key is a secret and is never logged. Pick an operation, then send the fields that operation needs. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

execute.sql
POST /_sql. Requires stmt. Also sends args.

table.insert
POST /_sql. Requires stmt. Also sends args and bulk_args.

Input port: input

This port is required. Send one object. Per-operation fields. Both ops require stmt.

operation
Overrides config operation when non-blank. EXACT: 'execute.sql', 'table.insert'.
Optional.
Allowed values: text.

stmt
SQL with ? or $1 placeholders. Official JSON key stmt.
Optional on the form. Required for execute.sql and table.insert.
Allowed values: text.

args
Parameter array for one execution. Official JSON key args.
Optional.
Also sent on execute.sql and table.insert.
Allowed values: an object.

bulk_args
List of arg lists for table.insert bulk INSERT. Official JSON key bulk_args. Bulk cannot return result sets.
Optional.
Also sent on table.insert.
Allowed values: an object.

Output port: output

You receive this object when the call succeeds. Success: status=ok, http_status, data (cols/rows/rowcount). Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Optional.
Allowed values: text.

http_status
Upstream status code.
Optional.
Allowed values: a number.

data
Provider JSON (cols, rows, rowcount, duration).
Optional.
Allowed values: an object.

Settings

Operation
Default operation when input.operation is blank. EXACT: execute.sql, table.insert.
Required.
Default: execute.sql.
Allowed values: execute.sql, table.insert.

Username
HTTP Basic username. Default CrateDB user is often 'crate'.
Required.
Default: crate.
Allowed values: text.

Password
HTTP Basic password (StudioQuack secret). Never log or place on INPUT. Must be non-empty even if the cluster uses trust auth.
Required.
Allowed values: a secret value. It is never logged.

Timeout (seconds)
Per-request HTTP timeout. Positive number; 0 or less to 25. Keep below the daemon invoke budget.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later.
