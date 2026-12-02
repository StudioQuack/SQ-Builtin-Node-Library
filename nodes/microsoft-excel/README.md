MICROSOFT EXCEL

What this node is for

Use Microsoft Excel for Microsoft Graph Excel API. One node for OneDrive and SharePoint
workbooks; site_id/drive_id/item_id select the store.

How it works

Admin consent for Files/Sites.ReadWrite.All. Secrets never appear on output. The node sends
access_token on the Authorization header, using the prefix Bearer. Calls go to
https://graph.microsoft.com/v1.0. Choose the operation in settings, or send operation on the
input to override it for one run. Fill the fields that operation needs. Secrets stay in
settings. Do not put them on the input.

Operations

table_append
The call is POST /me/drive/items/{item_id}/workbook/tables/{table_id}/rows/add. Required on this
operation: item_id, table_id. Body fields: values, index.

table_get_columns
The call is GET /me/drive/items/{item_id}/workbook/tables/{table_id}/columns. Required on this
operation: item_id, table_id.

table_get_rows
The call is GET /me/drive/items/{item_id}/workbook/tables/{table_id}/rows. Required on this
operation: item_id, table_id.

table_lookup
The call is GET /me/drive/items/{item_id}/workbook/tables/{table_id}/range. Required on this
operation: item_id, table_id.

workbook_add_sheet
The call is POST /me/drive/items/{item_id}/workbook/worksheets. Required on this operation:
item_id. Body fields: name.

workbook_list
The call is GET /me/drive/items/{item_id}/workbook/worksheets. Required on this operation:
item_id.

workbook_delete
The call is DELETE /me/drive/items/{item_id}. Required on this operation: item_id.

worksheet_list
The call is GET /me/drive/items/{item_id}/workbook/worksheets. Required on this operation:
item_id.

worksheet_get
The call is GET /me/drive/items/{item_id}/workbook/worksheets/{worksheet_id}. Required on this
operation: item_id, worksheet_id.

worksheet_append
The call is POST
/me/drive/items/{item_id}/workbook/worksheets/{worksheet_id}/range(address='{address}')/insert.
Required on this operation: item_id, worksheet_id, address. Body fields: values, shift.

worksheet_update
The call is PATCH
/me/drive/items/{item_id}/workbook/worksheets/{worksheet_id}/range(address='{address}').
Required on this operation: item_id, worksheet_id, address. Body fields: values.

worksheet_clear
The call is POST
/me/drive/items/{item_id}/workbook/worksheets/{worksheet_id}/range(address='{address}')/clear.
Required on this operation: item_id, worksheet_id, address. Body fields: applyTo.

worksheet_delete
The call is DELETE /me/drive/items/{item_id}/workbook/worksheets/{worksheet_id}. Required on
this operation: item_id, worksheet_id.

table_create
The call is POST /me/drive/items/{item_id}/workbook/tables/add. Required on this operation:
item_id. Body fields: address, hasHeaders.

table_delete
The call is DELETE /me/drive/items/{item_id}/workbook/tables/{table_id}. Required on this
operation: item_id, table_id.

Input port: input

This port is required. Send one object. One Microsoft Excel official API call. Delivered as
inputVariables.input. Set operation plus the path/query/body fields that operation lists in the
catalog. Do not put secrets on this port. Example: {"operation":"table_append"}.

operation
Which official HTTP verb to run. Overrides instance operation when non-blank. Accepted values:
'table_append', 'table_get_columns', 'table_get_rows', 'table_lookup', 'workbook_add_sheet',
'workbook_list', 'workbook_delete', 'worksheet_list', 'worksheet_get', 'worksheet_append',
'worksheet_update', 'worksheet_clear', 'worksheet_delete', 'table_create', 'table_delete'.
listen/trigger/webhook_listen never open a socket, they return an error telling you to use a
BPMN message event. Example: 'table_append'.
Optional. Text. The stored default is table_append.
Allowed values: table_append', 'table_get_columns', 'table_get_rows', 'table_lookup',
'workbook_add_sheet', 'workbook_list', 'workbook_delete', 'worksheet_list', 'worksheet_get',
'worksheet_append', 'worksheet_update', 'worksheet_clear', 'worksheet_delete', 'table_create',
'table_delete.

item_id
Workbook drive item id for every Excel op. Example: 01BYE5RZ6QN3ZWBTUFOFD3GSPGOHDJD36K.
Optional. Text.
Allowed values: text, as described above.

table_id
Workbook table id or name for table_ ops. Example: Table1.
Optional. Text.
Allowed values: text, as described above.

values
2D array of cell values for table_append, worksheet_append, worksheet_update. Example: [["Ada",
42]].
Optional. A list.
Allowed values: a list, as described above.

index
0-based row index for table_append (Graph workbook table rows/add). Omit to append at the end.
Optional. A number.
Allowed values: a number, as described above.

name
Worksheet name for workbook_add_sheet. Example: Q1.
Optional. Text.
Allowed values: text, as described above.

worksheet_id
Worksheet id or name for worksheet_. Example: {from 00000000 to 0001-from 0000 to
0000-000000000000} or Sheet1.
Optional. Text.
Allowed values: text, as described above.

address
A1-style range for table_create, worksheet_append/update/clear. Example: Sheet1!A1:D10.
Optional. Text.
Allowed values: text, as described above.

shift
worksheet_append insert shift. Accepted values: Down or Right. Example: Down.
Optional. Text.
Allowed values: Down or Right.

applyTo
worksheet_clear. Accepted values: All or Contents or Formats. Example: Contents.
Optional. Text.
Allowed values: All or Contents or Formats.

hasHeaders
table_create: first row of address is headers. Example: true.
Optional. Yes or no. The stored default is true.
Allowed values: yes or no, as described above.

lookup_column
table_lookup column name to match client-side (Graph returns the whole table range). Example:
'Email'.
Optional. Text.
Allowed values: text, as described above.

lookup_value
table_lookup value to match in lookup_column. Example: 'ada@example.com'.
Optional. Text.
Allowed values: text, as described above.

Output port: output

You receive one object on this port. Handler result object. Success: status='ok', http_status,
data (parsed JSON). Example: {"status":"ok","http_status":200,"data":{}}. A failed call raises
an error the workflow can catch on an error boundary.

status
Present on HTTP 2xx. The only accepted value is 'ok'. Example: 'ok'.
Optional. Text.
Allowed values: ok.

http_status
Provider HTTP status code. Example: 200.
Optional. A number.
Allowed values: a number, as described above.

data
Parsed JSON body from the official API, or the raw string when not JSON. Example: {}.
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. Default official API call for this instance when input.operation
is blank. Accepted values: table_append, table_get_columns, table_get_rows, table_lookup,
workbook_add_sheet, workbook_list, workbook_delete, worksheet_list, worksheet_get,
worksheet_append, worksheet_update, worksheet_clear, worksheet_delete, table_create,
table_delete. Default: table_append. Example: table_append.
Required. A choice. The stored default is table_append.
Allowed values: table_append, table_get_columns, table_get_rows, table_lookup,
workbook_add_sheet, workbook_list, workbook_delete, worksheet_list, worksheet_get,
worksheet_append, worksheet_update, worksheet_clear, worksheet_delete, table_create,
table_delete.

Access Token
The stored name is access_token. Provider credential for auth.type=bearer (configKey
access_token). REQUIRED secret, a secret stored on the node binding only; never put this on
input. Never logged. Example: 'redacted-token'.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Item Id
The stored name is item_id. Default workbook driveItem id. Example: '01ABC'.
Optional. Text.
Allowed values: text, as described above.

Lookup Column
The stored name is lookup_column. table_lookup column name to match client-side (Graph returns
the whole table range). Example: 'Email'.
Optional. Text.
Allowed values: text, as described above.

Lookup Value
The stored name is lookup_value. table_lookup value to match in lookup_column. Example:
'ada@example.com'.
Optional. Text.
Allowed values: text, as described above.

Timeout (seconds)
The stored name is timeout_seconds. Connect+read timeout for the official HTTPS call. Positive
integer. Blank/0/negative becomes 25. Example: 25.
Optional. A number. The stored default is 25.
Allowed values: a number, as described above.

When the call fails

On success, status is ok. data is the payload when the operation returns one. http_status is
present when the call used HTTP, and it is absent for work that stays inside the workflow. A
failed call raises an error the workflow can catch on an error boundary. Look for INVALID_INPUT
when a required field is missing or a value is not allowed, AUTH_FAILED when the credential was
rejected, RATE_LIMITED when the service is throttling, HTTP_ followed by the status when the
service returned an error status, REQUEST_FAILED when the call could not be completed. The error
does not include secrets. Check the operation, the required fields for that operation, the
credential, and the identifiers the call needs, such as an id or a host. If the service returns
a message inside data, read that message before you retry. If the status is unauthorized or
forbidden, replace the credential in settings. Do not paste it into the input.
