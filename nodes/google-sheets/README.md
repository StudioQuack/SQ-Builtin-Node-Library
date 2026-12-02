GOOGLE SHEETS

What this node is for

This node reads and writes a Google Sheet with a Google Cloud service account. Share the spreadsheet with the service account email. Viewer is enough to read. Editor is required to write, append, or clear. Read and write Google Sheets via Sheets API v4 using a Google Cloud service-account JWT (RS256 bearer grant; no end-user OAuth). Official quota is 300 read and 300 write requests/minute per project, plus 60 read and 60 write requests/minute per user per project (a service account counts as one user).

How it works

Put the service account key JSON in settings and share the spreadsheet with that account's email. Choose an action. A spreadsheet id on the input overrides the setting. Read and batch read return cell values. Write and append send a two-dimensional list of cells. USER_ENTERED parses formulas and dates the way the sheet UI does. RAW stores the text as you sent it. Append INSERT_ROWS inserts new rows. OVERWRITE writes into the existing grid.

Input port: input

This port is required. Send one object. One Sheets API v4 operation. Required object (delivered as the input. Choose action, then supply the fields that action needs: range (read/write/append/clear), ranges[] (batch_read), values[][] (write/append). Optional spreadsheet_id overrides the instance config. Optional value_input_option / insert_data_option apply only to write/append. Example: {"action":"read","range":"Sheet1!A1:D10"}.

action
Which Sheets API v4 call to run. EXACT accepted values (case-sensitive): 'read' (default; GET /{spreadsheetId}/values/{range} with valueRenderOption=FORMATTED_VALUE and dateTimeRenderOption=FORMATTED_STRING), 'batch_read' (GET /{spreadsheetId}/values:batchGet with repeated ranges= query params), 'write' (PUT /{spreadsheetId}/values/{range} overwrite), 'append' (POST /{spreadsheetId}/values/{range}:append), 'clear' (POST /{spreadsheetId}/values/{range}:clear body {}), 'get_metadata' (GET /{spreadsheetId}?fields=spreadsheetId,properties.title,sheets.properties). Any other string raises INVALID_INPUT 'Unknown action: the value. Use read, batch_read, write, append, clear, or get_metadata.'. Example: 'read'.
Optional. Text.
Allowed values: read, batch_read, write, append, clear, or get_metadata.

spreadsheet_id
Spreadsheet id for THIS invoke. Overrides configuration spreadsheet_id when non-blank. Purpose: identify the workbook. Extract the path segment from https://docs.google.com/spreadsheets/d/{THIS_PART}/edit. EXACT accepted values: a string of A-Z a-z 0-9 _ - only, length >= 20, not containing PLACEHOLDER / YOUR_ / EXAMPLE / TODO (case-insensitive). Typical length ~44. Blank/omitted falls back to config. Invalid values fail with 'Invalid spreadsheet_id: …'. Example: '1BxiMVs0XRA5nFMdKvBdBZjgmUUqptlbs74OgvE2upms'.
Optional. Text.
Allowed values: a string of A-Z a-z 0-9 _ - only, length >= 20, not containing PLACEHOLDER / YOUR_ / EXAMPLE / TODO (case-insensitive).

range
A1 notation range for read, write, append, and clear. Ignored by batch_read (use ranges) and get_metadata. Purpose: select cells. EXACT accepted values: Google A1 strings such as 'Sheet1!A1:D10', 'Sheet1!A:D', 'Keywords_Market!A2:D100', or a named range. this node path-encodes the range (quote safe='') so Sheet1!A1:D10 becomes Sheet1%21A1%3AD10. Required for read/write/append/clear; missing read then "range is required for read action (e.g., 'Sheet1!A1:D10').". Example: 'Sheet1!A1:D10'.
Optional. Text.
Allowed values: Google A1 strings such as 'Sheet1!A1:D10', 'Sheet1!A:D', 'Keywords_Market!A2:D100', or a named range.

ranges
List of A1 notation ranges for batch_read only. Purpose: fetch several ranges in one HTTP call. EXACT accepted values: a JSON array of strings (must be a list; a comma-separated string is rejected). Each element is one A1 range like range. Required for batch_read; missing/non-list/empty then 'ranges (list of A1 notation strings) is required for batch_read.'. Ignored for other actions. Example: ['Sheet1!A:D', 'Sheet2!A1:B20', 'Summary!A1'].
Optional. List.
Allowed values: a JSON array of strings (must be a list; a comma-separated string is rejected).

values
2D array of cell values for write and append. Purpose: the rows to store. EXACT accepted values: a JSON array of rows, each row a JSON array of cells (string, number, boolean, or empty). Empty list / omitted is treated as missing. Required together with range for write ('range and values (2D array) are required for write action.') and append (same wording with 'append'). Ignored for read/batch_read/clear/get_metadata. Example: [['Name','Score'],['Ada',98],['Bob',71]].
Optional. List.
Allowed values: a JSON array of rows, each row a JSON array of cells (string, number, boolean, or empty).

value_input_option
How Google interprets write/append cell input (Sheets valueInputOption). EXACT accepted values: 'USER_ENTERED' (default; formulas like =SUM(A1:A2), dates, and numbers are parsed as if typed in the UI) or 'RAW' (store the literal string/number with no parsing). Blank/omitted then USER_ENTERED. Ignored for read/batch_read/clear/get_metadata. Other strings are forwarded to the API and typically yield HTTP 400. Example: 'USER_ENTERED'.
Optional. Text.
Allowed values: 'USER_ENTERED' (default; formulas like =SUM(A1:A2), dates, and numbers are parsed as if typed in the UI) or 'RAW' (store the literal string/number with no parsing).

insert_data_option
Where append places new rows (Sheets insertDataOption). EXACT accepted values: 'INSERT_ROWS' (default; insert new rows for the data) or 'OVERWRITE' (write into the existing grid starting at the range, overwriting cells). Blank/omitted then INSERT_ROWS. Used only for action='append'. Other strings are forwarded to the API and typically yield HTTP 400. Example: 'INSERT_ROWS'.
Optional. Text.
Allowed values: 'INSERT_ROWS' (default; insert new rows for the data) or 'OVERWRITE' (write into the existing grid starting at the range, overwriting cells).

Output port: output

This port is required. You receive one object. Operation result map. Success objects always include status='ok' plus action-specific fields below. Secrets (private_key, JWT, access_token, raw key JSON) are redacted to redacted. Example success: {"status":"ok","read_range":"Sheet1!A1:D10","major_dimension":"ROWS","cell_data":[["A"]],"rows_returned":1}. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Present on success. EXACT accepted value: 'ok'. Example: 'ok'.
Present on success. Text.
Allowed values: 'ok'.

read_range
A1 range Google actually returned for action='read' (may expand Sheet1!A:D to Sheet1!A1:D100). Purpose: confirm which cells were read. Example: 'Sheet1!A1:D10'. Absent for other actions.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

major_dimension
Orientation of cell_data for action='read'. EXACT values from the API: 'ROWS' (default when omitted) or 'COLUMNS'. This node always requests majorDimension ROWS on write/append. Example: 'ROWS'.
Present when the result includes it. Text.
Allowed values: from the API: 'ROWS' (default when omitted) or 'COLUMNS'.

cell_data
2D array of formatted cell values for action='read' (valueRenderOption=FORMATTED_VALUE, dates as FORMATTED_STRING). Empty array [] when the range has no values. Each inner array is one row. Example: [['Name','Score'],['Ada','98']]. Absent for other actions.
Present when the result includes it. List.
Allowed values: A list.

rows_returned
Count of rows in cell_data for action='read' (len(values), integer >= 0). Example: 12. Absent for other actions (batch_read uses per-range rows_returned inside value_ranges).
Present when the result includes it. Number.
Allowed values: A number.

ranges_returned
Number of entries in value_ranges for action='batch_read' (integer >= 0). Example: 2. Absent for other actions.
Present when the result includes it. Number.
Allowed values: A number.

value_ranges
Array of per-range objects for action='batch_read'. Each object: range (string A1), values (2D array, [] if empty), rows_returned (number). Example: [{"range":"Sheet1!A1:B2","values":[["a","b"]],"rows_returned":1}]. Absent for other actions.
Present when the result includes it. List.
Allowed values: A list.

updated_range
A1 range Google reports as written for action='write' (updatedRange) or action='append' (updates.updatedRange). Empty string if the API omitted it. Example: 'Sheet1!A1:B3'. Absent for read/clear/get_metadata.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

updated_rows
Row count reported updated for action='write' (updatedRows) or action='append' (updates.updatedRows). Default 0 when omitted. Example: 3.
Present when the result includes it. Number.
Allowed values: A number.

updated_columns
Column count reported updated for action='write' only (updatedColumns). Default 0 when omitted. Absent for append (python does not surface it). Example: 4.
Present when the result includes it. Number.
Allowed values: A number.

updated_cells
Cell count reported updated for action='write' (updatedCells) or action='append' (updates.updatedCells). Default 0 when omitted. Example: 12.
Present when the result includes it. Number.
Allowed values: A number.

cleared_range
A1 range Google reports as cleared for action='clear' (clearedRange, falling back to the requested range). Example: 'Sheet1!A1:D10'. Absent for other actions.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

title
Workbook title for action='get_metadata' (properties.title). Empty string when omitted. Example: 'Q3 Market Keywords'. Absent for other actions.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

sheets_count
Number of worksheets in the workbook for action='get_metadata' (len(sheets)). Integer >= 0. Example: 3.
Present when the result includes it. Number.
Allowed values: A number.

sheets
Worksheet list for action='get_metadata'. Each object: sheet_id (number, Sheets sheetId), title (string), index (number, 0-based tab order), row_count (number from gridProperties.rowCount), column_count (number from gridProperties.columnCount). Example: [{"sheet_id":0,"title":"Sheet1","index":0,"row_count":1000,"column_count":26}].
Present when the result includes it. List.
Allowed values: A list.

Settings

Service Account JSON
Stored as service_account_json. Google Cloud service-account key (Required). Purpose: mint a per-request OAuth access token via JWT RS256 (iss=client_email, scope=https://www.googleapis.com/auth/spreadsheets, aud=https://oauth2.googleapis.com/token). EXACT accepted values: the full downloaded key JSON as a string, or that object already parsed. Required fields used by this node: client_email, private_key (PEM PKCS8, -----BEGIN PRIVATE KEY-----). Other usual fields (type=service_account, project_id, private_key_id, client_id, token_uri, auth_uri, auth_provider_x509_cert_url, client_x509_cert_url, universe_domain) are accepted and ignored except as documentation. Setup: console.cloud.google.com then create/select project then enable Google Sheets API then IAM then Service accounts then Keys then Add JSON key. Then share the sheet with client_email. Never log this value. Example (truncated): {"type":"service_account","project_id":"my-proj","private_key":"-----BEGIN PRIVATE KEY-----\n...\n-----END PRIVATE KEY-----\n","client_email":"sheets@my-proj.iam.gserviceaccount.com","token_uri":"https://oauth2.googleapis.com/token"}. Store this as a secret. Keep it off the input.
Required. Secret text.
Allowed values: the full downloaded key JSON as a string, or that object already parsed.

Default Spreadsheet ID
Default workbook id when input.spreadsheet_id is blank. Purpose: pin an instance to one spreadsheet. EXACT accepted values: same rules as input.spreadsheet_id (A-Z a-z 0-9 _ -, length >= 20, no PLACEHOLDER/YOUR_/EXAMPLE/TODO). Optional. Get it from docs.google.com/spreadsheets/d/{THIS_PART}/edit. Input overrides this per request. Example: '1BxiMVs0XRA5nFMdKvBdBZjgmUUqptlbs74OgvE2upms'.
Optional. Text.
Allowed values: same rules as input.

Action
Stored as action. Sheets call. EXACT: read, batch_read, write, append, clear, get_metadata.
Required. Choice. Default is read.
Allowed values: read, batch_read, write, append, clear, or get_metadata.

Range
A1 range for read, write, append, and clear. Example: Sheet1!A1:D10. input wins.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Ranges
JSON array of A1 ranges for batch_read. input wins.
Optional. List.
Allowed values: A list. Leave it empty to omit it.

Values
Stored as values. 2D JSON array for write and append. Example: [["Name","Score"],["Ada",98]]. input wins.
Optional. List.
Allowed values: A list. Leave it empty to omit it.

Value input option
Stored as value_input_option. write/append. USER_ENTERED or RAW. Empty uses USER_ENTERED.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Insert data option
Stored as insert_data_option. append only. INSERT_ROWS or OVERWRITE. Empty uses INSERT_ROWS.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Timeout (seconds)
Stored as timeout_seconds. Per-HTTP connect+read timeout for the token POST and every Sheets call. Purpose: bound hung Google APIs. EXACT accepted values: positive integers. Missing, blank, 0, or negative fall back to 25. Does not cache tokens, each invoke also spends this budget on oauth2.googleapis.com/token. Example: 25. Keep at or below the sandbox request budget.
Optional. Number. Default is 25.
Allowed values: positive integers.

When the call fails

A missing or invalid service account key fails before the sheet call. If the service account cannot see the spreadsheet, the call is denied. Share the sheet with the service account email. A range that is not A1 notation, or values that are not a list of rows, fails the run. Google also enforces read and write quotas per minute.
