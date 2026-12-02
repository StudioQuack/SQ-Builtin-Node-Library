CONVERT FILE

What this node is for
This node converts a file on the engine to CSV, XLSX, ODS, JSON, HTML, RTF, plain text, or an iCalendar file. CSV follows RFC 4180. iCalendar follows RFC 5545. XLSX follows ECMA-376. ODS is an ODF spreadsheet. Legacy OLE2 XLS is not produced and to_xls is not accepted. There is no call to an outside office service. Size and row caps apply.

How it works
Send the source file and choose the target operation. When the source is a workbook, sheet picks the worksheet by name or by an index that starts at 0. If you omit the sheet, the node uses the Sheet setting, then the first sheet.

header_row says whether the first row is a header. That changes to_json (objects instead of arrays), to_html (a header row), and to_ics (column names). encoding is the character set for CSV, JSON, HTML, RTF, text, and ICS, on the way in and the way out.

The result is a file reference plus status. The bytes are not inlined. http_status is absent. A bad input raises a workflow error.

Input port: input
This port is required. Send one object.

operation
The target format. Optional when the Operation setting is set. When this value is not blank, it overrides the setting. When the setting is blank, this field is required.
Allowed values: to_csv, to_xlsx, to_ods, to_json, to_html, to_rtf, to_text, to_ics. to_xls is not accepted.

file
The source file. Required for every operation.
Allowed values: a file value the workflow already holds. A path to a file stored for this run is accepted. A content block that carries the bytes is accepted. Do not paste the raw file bytes into the workflow graph.

sheet
Which worksheet to read when the source is XLSX or ODS. Optional. The input overrides the Sheet setting.
Allowed values: a sheet name, or an index that starts at 0. Leave it empty to use the setting, then the first sheet.

file_name
The output file name. Optional. This is a name, not a file reference. The input overrides the File Name setting. If both are empty, the name comes from the sheet name, or from the word converted, plus the target extension.
Allowed values: a file name.

header_row
Whether the first row is a header. Optional.
Default: true.
Allowed values: true or false. true makes to_json emit objects, to_html emit a header row, and to_ics use the column names.

encoding
The character set for text formats. Optional. An unknown name raises INVALID_INPUT.
Allowed values: a charset name. Leave it empty to use the setting, which defaults to UTF-8.

Output port: output
You receive this object when the conversion finishes.

file
The converted file, as a file reference.
Allowed values: a file reference. The bytes are not inlined.

status
The success flag.
Allowed values: the exact word ok.

data
Extra result details when the node has them.
Allowed values: an object, or absent.

http_status
Present only for an HTTP call. This node does not make one.
Allowed values: absent on a normal run.

Settings

Operation
The target format. Required when the input leaves operation blank.
Default: to_csv.
Allowed values: to_csv, to_xlsx, to_ods, to_json, to_html, to_rtf, to_text, to_ics. Legacy to_xls is not in the list.

File Name
The output file name. Optional. The input file_name overrides this.
Allowed values: a file name. Leave it empty to let the node choose a name.

Sheet
The worksheet for an XLSX or ODS source. Optional. The input sheet overrides this.
Allowed values: a sheet name, or an index that starts at 0. Leave it empty to use the first sheet.

Header Row
Whether the first row is a header. Optional. The input header_row overrides this.
Default: true.
Allowed values: false, true.

Encoding
The character set for text formats. Optional. The input encoding overrides this.
Default: UTF-8.
Allowed values: a charset name. An unknown name fails the run.

Timeout Seconds
How long the conversion may run. Optional. A blank, 0, or negative value is treated as 25. This is in-process work, not a network timeout.
Default: 25.
Allowed values: a positive number of seconds. Keep it inside the run time limit.

When the call fails
The workflow raises an error for an error boundary event. The code is INVALID_INPUT when the file is missing, the operation is not in the list, the encoding name is unknown, or the file is over the size or row cap.

Check the source format against the operation. A workbook needs a sheet that exists. to_xls is rejected. CSV output is RFC 4180 text. ICS output is RFC 5545. If the file is large, split it before you convert it.
