MICROSOFT EXCEL

What this node is for
This node works on one Excel workbook through Microsoft Graph: tables, worksheets, and the workbook file itself. The workbook is a file in the signed-in user's drive. You pass that file's item id. This node does not take a separate SharePoint site id or drive id, even though Graph Excel can be reached that way on other paths.

How it works
Calls go to https://graph.microsoft.com/v1.0 under /me/drive/items/ and the item id /workbook. The token is sent as a bearer token. The token needs permission to read and write the user's files. An application token that is meant for every site needs Files.ReadWrite.All or Sites.ReadWrite.All, but these paths are still the signed-in user's drive.

Append table rows is POST .../tables/ and the table id /rows/add. Columns are GET .../columns. Rows are GET .../rows. Lookup is GET .../range. Graph returns the whole table range. Matching a column and a value is done with the lookup fields, not by a Graph filter.

Add sheet is POST .../worksheets. List sheets is GET .../worksheets. workbook_list and worksheet_list both use that same path. Delete workbook is DELETE /me/drive/items/ and the item id, which deletes the file. Get sheet is GET .../worksheets/ and the sheet id. Append into a range is POST the range insert. Update a range is PATCH the range. Clear a range is POST the range clear. Delete a sheet is DELETE the sheet. Create a table is POST .../tables/add. Delete a table is DELETE .../tables/ and the table id.

There is no listen operation and no webhook key. The node says a listen step is not an Excel call.

If the input leaves operation blank, the operation setting is used. A blank item id uses the Item Id setting.

Input port: input
This port is required. Send one object. Do not put the token on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: table_append, table_get_columns, table_get_rows, table_lookup, workbook_add_sheet, workbook_list, workbook_delete, worksheet_list, worksheet_get, worksheet_append, worksheet_update, worksheet_clear, worksheet_delete, table_create, table_delete.

item_id
The workbook file in the user's drive. Optional on the port. Required for every call. A blank input uses the Item Id setting.
Allowed values: the drive item id.

table_id
The table. Optional on the port. Required for table append, columns, rows, lookup, and delete.
Allowed values: the table id or the table name, such as Table1.

values
The cells to write. Optional. Sent on table_append, worksheet_append, and worksheet_update.
Allowed values: a list of rows. Each row is a list of cell values. An example is one row with Ada and 42.

index
Where to insert table rows. Optional. Sent on table_append. The stored default is 0, which is the first row. The description says to omit this field when you want the new rows at the end.
Allowed values: a number. 0 is the first row. Leave it unset only if you want the end. A stored 0 is the first row, not the end.

name
The new worksheet name. Optional. Sent on workbook_add_sheet.
Allowed values: text, such as Q1.

worksheet_id
The worksheet. Optional on the port. Required for worksheet get, append, update, clear, and delete.
Allowed values: the worksheet id or the sheet name, such as Sheet1.

address
The range. Optional on the port. Required for worksheet append, update, and clear. Also sent on table_create.
Allowed values: an A1 range, such as Sheet1!A1:D10.

shift
Which way inserted cells move. Optional. Sent on worksheet_append.
Allowed values: Down or Right.

applyTo
What a clear removes. Optional. Sent on worksheet_clear.
Allowed values: All, Contents, or Formats.

hasHeaders
Whether the first row of a new table is the header. Optional. Sent on table_create. Default true.
Allowed values: true or false.

lookup_column
The column to match. Optional. Used with table_lookup. Graph still returns the whole range. There is also a Lookup Column setting.
Allowed values: a column name, such as Email.

lookup_value
The value to find in that column. Optional. Used with table_lookup. There is also a Lookup Value setting.
Allowed values: text, such as an email address. This can be personal data. Do not log it.

Output port: output
You receive this object when the call succeeds. The token is never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when Graph returns a status from 200 to 299.

http_status
The status code from Graph.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body. A lookup returns the whole table range. The matching row is not a separate Graph filter.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default table_append.
Allowed values: table_append, table_get_columns, table_get_rows, table_lookup, workbook_add_sheet, workbook_list, workbook_delete, worksheet_list, worksheet_get, worksheet_append, worksheet_update, worksheet_clear, worksheet_delete, table_create, table_delete.

Access Token
Required. A Graph token minted outside this node. Sent as a bearer token. Never log it.
Allowed values: a token that can read and write the user's drive files.

Item Id
Optional. The workbook item id used when the input item_id is empty.
Allowed values: a drive item id, or empty.

Lookup Column
Optional. The column used when the input lookup_column is empty.
Allowed values: a column name, or empty.

Lookup Value
Optional. The value used when the input lookup_value is empty.
Allowed values: text, or empty.

Timeout (seconds)
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses 25 seconds.
Allowed values: a positive number of seconds.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the token is removed from the message.

INVALID_INPUT means item_id is missing, a table call is missing table_id, a worksheet range call is missing worksheet_id or address, or shift or applyTo is not one of the values above. Index 0 inserts at the first row. Omit it only when you want the end, and check that the sent body did not include 0.

AUTH_FAILED means the token was rejected or it cannot open /me/drive.

RATE_LIMITED means Graph asked you to slow down.

A name that starts with HTTP_ and a status number means Graph returned an error status. Read http_status. A 404 usually means the item id, table name, or sheet name is wrong.

REQUEST_FAILED means the call did not finish, such as a timeout. A large table range can be slow. The default wait is 25 seconds.
