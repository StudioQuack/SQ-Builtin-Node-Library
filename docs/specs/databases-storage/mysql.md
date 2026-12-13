MYSQL

What this node is for

This node is for MySQL. MySQL, query and write.
Run SQL against a customer-owned MySQL database.
It uses the MariaDB Connector/J (works with MySQL 5.7+, 8.x and MariaDB).
Operations: query (rows), execute (affected_rows), insert (batch insert in one transaction).
Values bind as ?
parameters; the connection URL is built from validated host/port/database so driver options cannot be injected.

How it works

Set the server, the database, and the login in the settings. Choose the operation. Send the statement and its placeholder values on the input, or the rows to insert. You can also store the statement and the rows in the settings. Put values in the parameters list instead of pasting them into the statement text. The node opens a connection, runs that work, and returns the rows or the affected row count.
The operations this node accepts are the Operation setting values.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
One SQL call.
Non-blank fields override the node configuration.

operation
Optional. Text. Overrides config operation when non-blank.
Allowed values: query, execute, or insert.
Leave this blank to use the Operation setting.

query
Optional. Text. SQL for query/execute with ? placeholders. Alias: sql.
Allowed values: text. Leave it empty to omit it.

parameters
Optional. A list. Positional values for the ? placeholders. Alias: params.
Allowed values: a list. Leave it empty when you are not setting it.

table
Optional. Text. Target table for insert.
Allowed values: text. Leave it empty to omit it.

rows
Optional. A list. Array of column → value objects for insert.
Allowed values: a list. Leave it empty when you are not setting it.

Output port: output

This port is required. You receive one object when the call succeeds.
Success: {status:'ok', operation, rows?, columns?, row_count?, truncated?, affected_rows?, data:{value}}.

status
Returned when the call succeeds. Text. Present on success.
Allowed values: ok.

operation
Returned when the call succeeds. Text. The operation that ran.
Allowed values: query, execute, or insert.

rows
Returned when the call succeeds. A list. Result rows as column → value objects (query, or execute with a result set). Binary values are base64; LOBs are capped at 1 MiB.
Allowed values: a list.

columns
Returned when the call succeeds. A list. Column labels in result order (insert: the inserted columns).
Allowed values: a list.

row_count
Returned when the call succeeds. A number. Number of rows returned.
Allowed values: a number.

truncated
Returned when the call succeeds. Yes or no. true when max_rows cut the result set.
Allowed values: yes or no.

affected_rows
Returned when the call succeeds. A number. Rows changed by execute or insert.
Allowed values: a number.

data
Returned when the call succeeds. An object. data.value = rows for queries, affected_rows otherwise. Never includes secrets.
Allowed values: an object.

Settings

Operation
Required. A choice. What to run. EXACT: query (SELECT, returns rows) or execute (INSERT/UPDATE/DELETE/DDL or a call; returns affected_rows, plus rows when the statement returns a result set) or insert (batch-insert input rows into one table in one transaction). Input operation overrides this when non-blank.
Allowed values: query, execute, or insert.
Default: query.

Host
Required. Text. Database server hostname or IP. Purpose: TCP target. Accepted: hostname, IPv4 or [IPv6]; no scheme, port, path or ?options. Example: 'db.internal.example.com'.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Port
Optional. A number. TCP port. Default 3306. Accepted: 1-65535.
Allowed values: a number.
Default: 3306.

Database
Optional. Text. Default schema (database) for the session. Purpose: unqualified table names resolve here. Accepted: letters, digits, underscore, dollar sign, number sign, dot, or hyphen (max 128); blank = none. Example: 'shop'.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

User
Required. Text. Database login name. Purpose: authenticates the session. Use a least-privilege account.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Password
Required. Secret text. Database password. Stored as a secret; never logged or returned. Redacted from error messages.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

SSL Mode
Optional. A choice. Transport encryption. EXACT: disable (plain TCP) or require (TLS, server certificate not checked) or verify-full (TLS, certificate chain verified against the JVM trust store and hostname checked). Default for a newly added node: verify-full. require connects without checking the certificate. The run log warns when the connection does not use TLS or does not check the certificate.
Allowed values: disable, require, or verify-full.
Default: verify-full.

Allow Public Key Retrieval
Optional. Yes or no. MySQL 8 caching_sha2_password without TLS needs the server RSA key. true lets the driver fetch it (open to a man-in-the-middle on untrusted networks). Prefer ssl_mode require or verify-full. Default false.
Allowed values: yes or no.
Default: no.

SQL
Optional. Long text. Stored name: query. SQL statement for query and execute. Purpose: one statement; use ? placeholders for values and put them in parameters, never concatenate input into SQL. Example: SELECT id, total FROM orders WHERE customer_id = ?
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Parameters
Optional. A list. Positional values for the ? placeholders, in order. Accepted: JSON array of strings, numbers, booleans or null; objects/arrays are sent as JSON text. Example: [42, 100.5].
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Max Rows
Optional. A number. Row cap for returned result sets. Purpose: bound memory and output size. Default 1000, max 10000. truncated=true when more rows existed.
Allowed values: a number.
Default: 1000.

Table
Optional. Text. Target table for insert: table, schema.table or database.schema.table. Accepted: identifiers an identifier that starts with a letter or underscore, then letters, digits, underscore, dollar sign, or a number sign; each part is quoted. Example: 'sales.orders'.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Rows
Optional. A list. Rows for insert. Accepted: JSON array of objects (column → value), up to 10000. Columns are the union of all keys; a missing key inserts NULL. All rows commit together or roll back together.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Timeout (seconds)
Optional. A number. Stored name: timeout_seconds. Connect, login and statement timeout. Default 30, max 300.
Allowed values: a number.
Default: 30.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
