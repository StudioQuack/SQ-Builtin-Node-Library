CRATEDB

What this node is for

This node is for CrateDB. CrateDB HTTP, POST /_sql.
Official CrateDB HTTP SQL.
POST /_sql with JSON stmt and args (table.insert also bulk_args).
HTTP Basic username+password.
Customer owns the cluster.
password is never logged or returned.
CrateDB's HTTP endpoint is POST /_sql. The statement is the JSON field stmt and the placeholder values are args. Placeholders are question marks or dollar numbers. This node sends that shape.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
HTTP Basic uses the setting username as the username and password as the password.
The base address is http://localhost:4200.

Operations

execute.sql
POST http://localhost:4200/_sql
Required fields: stmt.
Body fields: stmt, args.

table.insert
POST http://localhost:4200/_sql
Required fields: stmt.
Body fields: stmt, args, bulk_args.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.
Both operations require stmt.

operation
Optional. Text. Overrides config operation when non-blank.
Allowed values: execute.sql or table.insert.

stmt
Optional. Text. SQL with ? or $1 placeholders. Official JSON key stmt.
Allowed values: text. Leave it empty to omit it.
Required when the operation is execute.sql or table.insert.

args
Optional. An object. Parameter array for one execution. Official JSON key args.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on execute.sql as body, table.insert as body.

bulk_args
Optional. An object. List of arg lists for table.insert bulk INSERT. Official JSON key bulk_args. Bulk cannot return result sets.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on table.insert as body.

Output port: output

This port is required. You receive one object when the call succeeds.
Success: status=ok, http_status, data (cols/rows/rowcount).

status
Returned when the call succeeds. Text. The node passes this value through.
Allowed values: ok' on HTTP 2xx.

http_status
Returned when the call succeeds. A number. Upstream status code.
Allowed values: a number.

data
Returned when the call succeeds. An object. Provider JSON (cols, rows, rowcount, duration).
Allowed values: an object.

Settings

Operation
Required. A choice. Default operation when input.operation is blank.
Allowed values: execute.sql or table.insert.
Default: execute.sql.

Username
Required. Text. HTTP Basic username. Default CrateDB user is often 'crate'.
Allowed values: text, unless the description above names a tighter set.
Default: crate.

Password
Required. Secret text. HTTP Basic password (StudioQuack secret). Never log or place on INPUT. Must be non-empty even if the cluster uses trust auth.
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
