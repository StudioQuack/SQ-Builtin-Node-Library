SQLITE

What this node is for

This node is for SQLite. SQLite, query and write a database file.
Run SQL on a SQLite database file.
It uses the SQLite JDBC driver (sqlite-jdbc).
The database arrives as a file value (max 8 MiB) or starts empty; execute and insert return the updated database on output file, query never changes it.
Values bind as ?
parameters; ATTACH and extension loading are disabled.

How it works

Choose the database file in the settings, or send the file on the input. Choose query, execute, or insert. Send the statement and its placeholder values, or the rows to insert. Put values in the parameters list instead of pasting them into the statement text. After a write, the output can include the updated database file.
The operations this node accepts are the Operation setting values.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
One SQL call.
Non-blank fields override the node configuration.

operation
Optional. Text. Overrides config operation when non-blank.
Allowed values: query, execute, or insert.
Leave this blank to use the Operation setting.

database
Optional. A file. SQLite database file (path, ContentBlock or $fileRef). Overrides the config Database File. Blank starts a new database.
Allowed values: a file.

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
Success: {status:'ok', operation, rows?, columns?, row_count?, truncated?, affected_rows?, file?, data:{value}}.
file is the updated SQLite database after execute or insert.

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

file
Returned when the call succeeds. A file. Updated database (application/vnd.sqlite3, max 8 MiB) after execute or insert. Absent for query. Wire it to a storage node to keep the changes.
Allowed values: a file.

data
Returned when the call succeeds. An object. data.value = rows for queries, affected_rows otherwise. Never includes secrets.
Allowed values: an object.

Settings

Operation
Required. A choice. What to run. EXACT: query (SELECT, returns rows) or execute (INSERT/UPDATE/DELETE/DDL or a call; returns affected_rows, plus rows when the statement returns a result set) or insert (batch-insert input rows into one table in one transaction). Input operation overrides this when non-blank.
Allowed values: query, execute, or insert.
Default: query.

Database File
Optional. A file. Stored name: database. SQLite database file (path, ContentBlock or $fileRef from an upstream node), max 8 MiB. Input database overrides this. Blank starts a new empty database. execute and insert return the updated database on output file; query never changes it.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

SQL
Optional. Long text. Stored name: query. SQL statement for query and execute. Purpose: one statement; use ? placeholders for values and put them in parameters, never concatenate input into SQL. Example: SELECT id, total FROM "orders" WHERE customer_id = ?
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
Optional. A number. Stored name: timeout_seconds. Statement timeout (and lock wait for SQLite). Default 30, max 300.
Allowed values: a number.
Default: 30.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
