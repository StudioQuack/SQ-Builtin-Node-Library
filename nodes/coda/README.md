CODA

What this node is for

Official Coda API v1. Tokens are user-scoped.

How it works

Calls go to https://coda.io/apis/v1. The node sends an Authorization Bearer header using the api_token setting. Store that value as a secret. It is never logged. Pick an operation, then send the fields that operation needs. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

row_insert
POST /docs/{doc_id}/tables/{table_id}/rows. Requires doc_id and table_id. Also sends rows.

row_get
GET /docs/{doc_id}/tables/{table_id}/rows/{row_id}. Requires doc_id, table_id, and row_id.

row_list
GET /docs/{doc_id}/tables/{table_id}/rows. Requires doc_id and table_id. Query fields: limit, pageToken, and query.

row_delete
DELETE /docs/{doc_id}/tables/{table_id}/rows/{row_id}. Requires doc_id, table_id, and row_id.

row_update
PUT /docs/{doc_id}/tables/{table_id}/rows/{row_id}. Requires doc_id, table_id, and row_id. Also sends row.

column_get
GET /docs/{doc_id}/tables/{table_id}/columns/{column_id}. Requires doc_id, table_id, and column_id.

column_list
GET /docs/{doc_id}/tables/{table_id}/columns. Requires doc_id and table_id.

control_get
GET /docs/{doc_id}/controls/{control_id}. Requires doc_id and control_id.

formula_get
GET /docs/{doc_id}/formulas/{formula_id}. Requires doc_id and formula_id.

view_get
GET /docs/{doc_id}/tables/{view_id}. Requires doc_id and view_id.

view_list
GET /docs/{doc_id}/tables. Requires doc_id. Query fields: tableTypes.

view_rows
GET /docs/{doc_id}/tables/{view_id}/rows. Requires doc_id and view_id.

push_button
POST /docs/{doc_id}/tables/{table_id}/rows/{row_id}/buttons/{column_id}. Requires doc_id, table_id, row_id, and column_id.

push_view_button
POST /docs/{doc_id}/tables/{view_id}/rows/{row_id}/buttons/{column_id}. Requires doc_id, view_id, row_id, and column_id.

Input port: input

This port is required. Send one object. One Coda official API call. Do not put secrets on this port.

operation
Which official HTTP verb to run. Overrides instance operation when non-blank. EXACT accepted values: 'row_insert', 'row_get', 'row_list', 'row_delete', 'row_update', 'column_get', 'column_list', 'control_get', 'formula_get', 'view_get', 'view_list', 'view_rows', 'push_button', 'push_view_button'.
Optional.
Allowed values: row_insert, row_get, row_list, row_delete, row_update, column_get, column_list, control_get, formula_get, view_get, view_list, view_rows, push_button, push_view_button.

doc_id
Request field for operations that declare doc_id as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional on the form. Required for row_insert, row_get, row_list, row_delete, row_update, column_get, and 8 more.
Allowed values: text.

table_id
Request field for operations that declare table_id as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional on the form. Required for row_insert, row_get, row_list, row_delete, row_update, column_get, column_list, and push_button.
Allowed values: text.

rows
Request field for operations that declare rows as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Also sent on row_insert.
Allowed values: text.

row_id
Request field for operations that declare row_id as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional on the form. Required for row_get, row_delete, row_update, push_button, and push_view_button.
Allowed values: text.

limit
Request field for operations that declare limit as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Also sent on row_list.
Allowed values: text.

pageToken
Request field for operations that declare pageToken as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Also sent on row_list.
Allowed values: text.

query
Request field for operations that declare query as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Also sent on row_list.
Allowed values: text.

row
Request field for operations that declare row as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Also sent on row_update.
Allowed values: text.

column_id
Request field for operations that declare column_id as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional on the form. Required for column_get, push_button, and push_view_button.
Allowed values: text.

control_id
Request field for operations that declare control_id as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional on the form. Required for control_get.
Allowed values: text.

formula_id
Request field for operations that declare formula_id as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional on the form. Required for formula_get.
Allowed values: text.

view_id
Request field for operations that declare view_id as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional on the form. Required for view_get, view_rows, and push_view_button.
Allowed values: text.

tableTypes
Request field for operations that declare tableTypes as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Also sent on view_list.
Allowed values: text.

Output port: output

You receive this object when the call succeeds. Handler result object. Success: status='ok', http_status, data (parsed JSON).

status
Present on HTTP 2xx. EXACT value: 'ok'. Example: 'ok'.
Optional.
Allowed values: text.

http_status
Provider HTTP status code. Example: 200.
Optional.
Allowed values: a number.

data
Parsed JSON body from the official API, or the raw string when not JSON. Example: {}.
Optional.
Allowed values: an object.

Settings

Operation
Default official API call for this instance when input.operation is blank. EXACT accepted values: row_insert, row_get, row_list, row_delete, row_update, column_get, column_list, control_get, formula_get, view_get, view_list, view_rows, push_button, push_view_button. Default: row_insert.
Required.
Default: row_insert.
Allowed values: row_insert, row_get, row_list, row_delete, row_update, column_get, column_list, control_get, formula_get, view_get, view_list, view_rows, push_button, push_view_button.

Api Token
Provider credential for auth.type=bearer (configKey api_token). REQUIRED secret. StudioQuack secret binding only; never put this on INPUT.
Required.
Allowed values: a secret value. It is never logged.

Doc Id
Default doc id. Example: 'AbCdeFG123'.
Optional.
Allowed values: text.

Timeout (seconds)
Connect+read timeout for the official HTTPS call. Positive integer. Blank/0/negative to 25.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later.
