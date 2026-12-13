Oracle Database

What this node is for

This node runs SQL on an Oracle Database you own. It can query rows, run a statement and report how many rows changed, or insert a batch in one transaction. The Oracle driver is not included. Install it under Oracle's license before you use this node.

How it works

This node runs SQL on an Oracle Database you own. It can query rows, run a statement and report how many rows changed, or insert a batch in one transaction. The Oracle driver is not included. Install it under Oracle's license before you use this node. Values bind as ? parameters; the connection URL is built from validated host/port/database so driver options cannot be injected. Password is a secret and is redacted from errors. Docs: https://docs.oracle.com/en/database/oracle/oracle-database/23/jjdbc/

Input port: input

This port is required. One SQL call. Non-blank fields override the node configuration. Do not put the password here. Example: {"operation":"query","query":"SELECT all columns FROM orders WHERE id = ?","parameters":[42]}.

operation

Overrides config operation when non-blank. EXACT: query, execute, insert.
Text. Optional.

query

SQL for query/execute with ? placeholders. Alias: sql.
Text. Optional.

parameters

Positional values for the ? placeholders. Alias: params.
List. Optional.

table

Target table for insert.
Text. Optional.

rows

Array of column to value objects for insert.
List. Optional.

Output port: output

This port is required. Success: {status:'ok', operation, rows?, columns?, row_count?, truncated?, affected_rows?, data:{value}}. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, REQUEST_FAILED) with data {sql_state, vendor_code} for SQL errors; secrets are redacted.

status

Present on success. EXACT value: 'ok'.
Text. Optional.

operation

The operation that ran.
Text. Optional.

rows

Result rows as column to value objects (query, or execute with a result set). Binary values are base64; LOBs are capped at 1 MiB.
List. Optional.

columns

Column labels in result order (insert: the inserted columns).
List. Optional.

row_count

Number of rows returned.
Number. Optional. Default: 0.

truncated

true when max_rows cut the result set.
Boolean. Optional. Default: false.

affected_rows

Rows changed by execute or insert.
Number. Optional. Default: 0.

data

data.value = rows for queries, affected_rows otherwise. Never includes secrets.
Object. Optional.

Settings

Operation

What to run. EXACT: query (SELECT, returns rows), execute (INSERT/UPDATE/DELETE/DDL or a call; returns affected_rows, plus rows when the statement returns a result set), insert (batch-insert input rows into one table in one transaction). Input operation overrides this when non-blank.
Stored as operation. Required. Choice. Default: query. Allowed values: query, execute, insert.

Host

Database server hostname or IP. Purpose: TCP target. Accepted: hostname, IPv4 or [IPv6]; no scheme, port, path or ?options. Example: 'db.internal.example.com'.
Stored as host. Required. Text.

Port

TCP port. Default 1521. Accepted: 1 65535.
Stored as port. Optional. Number. Default: 1521.

Service Name

Oracle service name (not the SID). Purpose: EZConnect target host:port/service_name. Accepted: letters, digits, _ $ . - (max 128). Example: 'FREEPDB1' or 'orclpdb.example.com'.
Stored as database. Required. Text.

User

Database login name. Purpose: authenticates the session. Use a least-privilege account.
Stored as user. Required. Text.

Password

Database password. Stored as a secret; never logged or returned. Redacted from error messages.
Stored as password. Required. Secret.

SSL Mode

Transport encryption. EXACT: disable (plain TCP), require (TLS, server certificate not checked), verify-full (TLS, certificate chain verified against the JVM trust store and hostname checked). Default for a newly added node: verify-full. require connects without checking the certificate. The run log warns when the connection does not use TLS or does not check the certificate.
Stored as ssl_mode. Optional. Choice. Default: verify-full. Allowed values: disable, require, verify-full.

SQL

SQL statement for query and execute. Purpose: one statement; use ? placeholders for values and put them in parameters, never concatenate input into SQL. Example: SELECT id, total FROM "ORDERS" WHERE customer_id = ? AND total > ?.
Stored as query. Optional. Value.

Parameters

Positional values for the ? placeholders, in order. Accepted: JSON array of strings, numbers, booleans or null; objects/arrays are sent as JSON text. Example: [42, 100.5].
Stored as parameters. Optional. List.

Max Rows

Row cap for returned result sets. Purpose: bound memory and output size. Default 1000, max 10000. truncated=true when more rows existed.
Stored as max_rows. Optional. Number. Default: 1000.

Table

Target table for insert: table, schema.table or database.schema.table. Accepted: identifiers [A-Za-z_][A-Za-z0-9_$]; each part is quoted and upper-cased (Oracle stores unquoted names in upper case). Example: 'sales.orders'.
Stored as table. Optional. Text.

Rows

Rows for insert. Accepted: JSON array of objects (column to value), up to 10000. Columns are the union of all keys; a missing key inserts NULL. All rows commit together or roll back together. Example: [{"id":1,"total":9.5}].
Stored as rows. Optional. List.

Timeout (seconds)

Connect, login and statement timeout. Default 30, max 300.
Stored as timeout_seconds. Optional. Number. Default: 30.

When the call fails

Success: {status:'ok', operation, rows?, columns?, row_count?, truncated?, affected_rows?, data:{value}}. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, REQUEST_FAILED) with data {sql_state, vendor_code} for SQL errors; secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
