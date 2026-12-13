MYSQL

What this node is for

This node runs SQL on a MySQL or MariaDB database you host. Use it to read rows or to write
changes.

How it works

You give the host, database, user, and password in settings, then send one SQL statement. Values
bind as parameters. The password stays in settings and is removed from errors. The connection
address is built only from the host, port, and database you set. Fields you send on the input
override the same fields in settings when they are not blank. Secrets stay in settings.

Input port: input

This port is required. Send one object. One SQL call. Non-blank fields override the node
configuration. Do not put the password here. Example: {"operation":"query","query":"SELECT every
column FROM orders WHERE id = ?","parameters":[42]}.

operation
Overrides settings operation when non-blank. Accepted values: query or execute or insert.
Optional. Text.
Allowed values: query or execute or insert.

query
SQL for query/execute with ? placeholders. Alias: sql.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is query, execute.

parameters
Positional values for the ? placeholders. Alias: params.
Optional. A list.
Allowed values: a list, as described above.
The form shows this when the operation is query, execute.

table
Target table for insert.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is insert.

rows
Array of column to value objects for insert.
Optional. A list.
Allowed values: a list, as described above.
The form shows this when the operation is insert.

Output port: output

You receive one object on this port. Success: {status:'ok', operation, rows?, columns?,
row_count?, truncated?, affected_rows?, data:{value}}. Errors raise a BPMN error for the error
boundary event (INVALID_INPUT, AUTH_FAILED, REQUEST_FAILED) with data {sql_state, vendor_code}
for SQL errors; secrets are redacted.

status
Present on success. The only accepted value is 'ok'.
Optional. Text.
Allowed values: ok.

operation
The operation that ran.
Optional. Text.
Allowed values: text, as described above.

rows
Result rows as column to value objects (query, or execute with a result set). Binary values are
base64; LOBs are capped at 1 MiB.
Optional. A list.
Allowed values: a list, as described above.
The form shows this when the operation is insert.

columns
Column labels in result order (insert: the inserted columns).
Optional. A list.
Allowed values: a list, as described above.

row_count
Number of rows returned.
Optional. A number.
Allowed values: a number, as described above.

truncated
true when max_rows cut the result set.
Optional. Yes or no. The stored default is false.
Allowed values: yes or no, as described above.

affected_rows
Rows changed by execute or insert.
Optional. A number.
Allowed values: a number, as described above.

data
data.value = rows for queries, affected_rows otherwise. Never includes secrets.
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. What to run. Accepted values: query (SELECT, returns rows) or
execute (INSERT/UPDATE/DELETE/DDL or a call; returns affected_rows, plus rows when the statement
returns a result set) or insert (batch-insert input rows into one table in one transaction).
Input operation overrides this when non-blank.
Required. A choice. The stored default is query.
Allowed values: query, execute, insert.

Host
The stored name is host. Database server hostname or IP. TCP target. Accepted: hostname, IPv4 or
[IPv6]; no scheme, port, path or ?options. Example: 'db.internal.example.com'.
Required. Text.
Allowed values: text, as described above.

Port
The stored name is port. TCP port. Default 3306. Accepted: 1 to 65535.
Optional. A number. The stored default is 3306.
Allowed values: a number, as described above.

Database
The stored name is database. Default schema (database) for the session. unqualified table names
resolve here. Accepted: letters, digits, _ $. - (max 128); blank = none. Example: 'shop'.
Optional. Text.
Allowed values: text, as described above.

User
The stored name is user. Database login name. authenticates the session. Use a least-privilege
account.
Required. Text.
Allowed values: text, as described above.

Password
The stored name is password. Database password. Stored as a secret; never logged or returned.
Redacted from error messages.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

SSL Mode
The stored name is ssl_mode. Transport encryption. Accepted values: disable (plain TCP) or require
(TLS, server certificate not checked) or verify-full (TLS, certificate chain verified against the
JVM trust store and hostname checked). Default for a newly added node: verify-full. require connects
without checking the certificate. The run log warns when the connection does not use TLS or does not
check the certificate.
Optional. A choice. The stored default is verify-full.
Allowed values: disable, require, verify-full.

Allow Public Key Retrieval
The stored name is allow_public_key_retrieval. MySQL 8 caching_sha2_password without TLS needs
the server RSA key. true lets the driver fetch it (open to a man-in-the-middle on untrusted
networks). Prefer ssl_mode require or verify-full. Default false.
Optional. Yes or no. The stored default is false.
Allowed values: yes or no, as described above.

SQL
The stored name is query. SQL statement for query and execute. one statement; use ? placeholders
for values and put them in parameters, never concatenate input into SQL. Example: SELECT id,
total FROM orders WHERE customer_id = ? AND total > ?.
Optional. A long text.
Allowed values: a long text, as described above.
The form shows this when the operation is query, execute.

Parameters
The stored name is parameters. Positional values for the ? placeholders, in order. Accepted:
JSON array of strings, numbers, booleans or null; objects/arrays are sent as JSON text. Example:
[42, 100.5].
Optional. A list.
Allowed values: a list, as described above.
The form shows this when the operation is query, execute.

Max Rows
The stored name is max_rows. Row cap for returned result sets. bound memory and output size.
Default 1000, max 10000. truncated=true when more rows existed.
Optional. A number. The stored default is 1000.
Allowed values: a number, as described above.
The form shows this when the operation is query.

Table
The stored name is table. Target table for insert: table, schema.table or database.schema.table.
Accepted: identifiers [A-Za-z_][A-Za-zfrom 0 to 9_$]; each part is quoted. Example:
'sales.orders'.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is insert.

Rows
The stored name is rows. Rows for insert. Accepted: JSON array of objects (column to value), up
to 10000. Columns are the union of all keys; a missing key inserts NULL. All rows commit
together or roll back together. Example: [{"id":1,"total":9.5}].
Optional. A list.
Allowed values: a list, as described above.
The form shows this when the operation is insert.

Timeout (seconds)
The stored name is timeout_seconds. Connect, login and statement timeout. Default 30, max 300.
Optional. A number. The stored default is 30.
Allowed values: a number, as described above.

When the call fails

On success, status is ok. data is the payload when the operation returns one. http_status is
present when the call used HTTP, and it is absent for work that stays inside the workflow. A
query returns rows, columns, and row_count. An execute or insert returns affected_rows.
truncated tells you the result was cut to the configured cap. A failed call raises an error the
workflow can catch on an error boundary. Look for INVALID_INPUT when a required field is missing
or a value is not allowed, AUTH_FAILED when the credential was rejected, RATE_LIMITED when the
service is throttling, HTTP_ followed by the status when the service returned an error status,
REQUEST_FAILED when the call could not be completed. The error does not include secrets. Check
the operation, the required fields for that operation, the credential, and the identifiers the
call needs, such as an id or a host. If the service returns a message inside data, read that
message before you retry.
