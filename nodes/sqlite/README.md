SQLite

What this node is for

Run SQL on a SQLite database file. With the SQLite JDBC driver (sqlite-jdbc). The database arrives as a file value (max 8 MiB) or starts empty; execute and insert return the updated database on output file, query never changes it. Values bind as ? parameters; ATTACH and extension loading are disabled.

How it works

Set the settings, then send one object on the input port. If the input includes operation, that value overrides the setting. The node returns one object on the output port. Operation names: query, execute, or insert.

SQLite runs the SQL you send. A query does not change the file. Execute and insert return the updated database file. This node disables ATTACH and extension loading.

Input port: input

This port is required. Send one object. One SQL call. Non-blank fields override the node configuration. Wire the database file from an upstream node. Example: {"operation":"query","query":"SELECT FROM orders WHERE id = ?","parameters":[42],"database":}.

operation
Overrides config operation when non-blank.
Optional.
Allowed values: query, execute, or insert.

database
SQLite database file (path, ContentBlock or a file reference). Overrides the config Database File. Blank starts a new database.
Optional.
Allowed values: a file.

query
SQL for query/execute with ? placeholders. Alias: sql.
Optional.
Allowed values: text.

parameters
Positional values for the ? placeholders. Alias: params.
Optional.
Allowed values: a list.

table
Target table for insert.
Optional.
Allowed values: text.

rows
Array of column becomes value objects for insert.
Optional.
Allowed values: a list.

Output port: output

You receive one object on this port when the node finishes. Success: {status:'ok', operation, rows?, columns?, row_count?, truncated?, affected_rows?, file?, data:{value}}. file is the updated SQLite database after execute or insert. Errors raise a workflow error for the error boundary event (INVALID_INPUT, REQUEST_FAILED) with data {sql_state, vendor_code} for SQL errors.

status
Present on success.
Optional.
Allowed values: ok.

operation
The operation that ran.
Optional.
Allowed values: text.

rows
Result rows as column becomes value objects (query, or execute with a result set). Binary values are base64; LOBs are capped at 1 MiB.
Optional.
Allowed values: a list.

columns
Column labels in result order (insert: the inserted columns).
Optional.
Allowed values: a list.

row_count
Number of rows returned.
Optional.
Allowed values: a number.

truncated
true when max_rows cut the result set.
Optional.
Allowed values: true or false.

affected_rows
Rows changed by execute or insert.
Optional.
Allowed values: a number.

file
Updated database (application/vnd.sqlite3, max 8 MiB) after execute or insert. Absent for query. Wire it to a storage node to keep the changes.
Optional.
Allowed values: a file.

data
data.value = rows for queries, affected_rows otherwise. Never includes secrets.
Optional.
Allowed values: an object.

Settings

Operation
What to run. Input operation overrides this when non-blank.
Required.
Default: query.
Allowed values: query, execute, or insert.

Database File
SQLite database file (path, ContentBlock or a file reference from an upstream node), max 8 MiB. Input database overrides this. Blank starts a new empty database. execute and insert return the updated database on output file; query never changes it.
Optional.
Allowed values: a file.

SQL
SQL statement for query and execute. Purpose: one statement; use ? placeholders for values and put them in parameters. never concatenate input into SQL. Example: SELECT id, total FROM "orders" WHERE customer_id = ? AND total ?.
Optional.
Allowed values: long text.

Parameters
Positional values for the ? placeholders, in order. Accepted: JSON array of strings, numbers, booleans or null; objects/arrays are sent as JSON text. Example: [42, 100.5].
Optional.
Allowed values: a list.

Max Rows
Row cap for returned result sets. Purpose: bound memory and output size. Default 1000, max 10000. truncated=true when more rows existed.
Optional.
Default: 1000.
Allowed values: a number.

Table
Target table for insert: table, schema.table or database.schema.table. Accepted: identifiers [A-Za-z_][A-Za-z0-9_$]; each part is quoted. Example: 'sales.orders'.
Optional.
Allowed values: text.

Rows
Rows for insert. Accepted: JSON array of objects (column becomes value), up to 10000. Columns are the union of all keys; a missing key inserts NULL. All rows commit together or roll back together. Example: [{"id":1,"total":9.5}].
Optional.
Allowed values: a list.

Timeout (seconds)
Statement timeout (and lock wait for SQLite). Default 30, max 300.
Optional.
Default: 30.
Allowed values: a number.

When the call fails

If the SQL is invalid or a placeholder is missing a value, the run fails with INVALID_INPUT. A query does not change the database file. Execute and insert fail without returning a partial file when the statement is rejected. The error does not include secrets. http_status is absent because there is no HTTP call.
