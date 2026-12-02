EXTRACT FROM FILE

What this node is for
Extracts structured data from a platform file ref. PDF is text-only. Parse CSV / spreadsheet /
PDF text / ICS.

How it works
This reads a file reference and returns rows or text. Choose the format in the operation. PDF
extraction is text only. Spreadsheet operations can name a sheet by name or by a zero-based
index. Header Row says whether the first row of a table is the column names. There is no network
call.

Operations

from_csv
Reads a CSV file.

from_xlsx
Reads an xlsx spreadsheet.

from_xls
Reads an xls spreadsheet.

from_ods
Reads an ODS spreadsheet.

from_json
Reads a JSON file.

from_html
Reads an HTML file.

from_pdf
Reads text from a PDF. It does not return a page image.

from_rtf
Reads an RTF file.

from_text
Reads a text file.

from_ics
Reads an iCalendar file.

Input port: input
This port is required. Send one object.

file
Source file ref. Required. Type file.
Required. A file.

header_row
Override config header_row (JSON boolean only when sent on the wire). If you set this, it
overrides the setting with the same name.
Optional. Yes or no.

sheet
Sheet name or 0-based index for from_xlsx / from_xls / from_ods. Example: 'Sheet1'. If you set
this, it overrides the setting with the same name.
Optional. Text.

Output port: output
This port is required. You receive one object.

file
Result file ref when the operation produces a file. Type file (platform ref-id). Never inline
bytes.
Optional. A file.

status
Present on success. Accepted value: 'ok'.
Optional. Text.

data
Operation payload (parsed JSON or engine result). Absent when unused.
Optional. An object.

http_status
HTTP status when the op is an official HTTP call. Absent for in-process ops.
Optional. A number.

Settings

Operation
Which capability to run. Accepted values: from_csv, from_xlsx, from_xls, from_ods, from_json,
from_html, from_pdf, from_rtf, from_text, from_ics. Required. Example: 'from_csv'.
Required. A choice.
Allowed values: from_csv, from_xlsx, from_xls, from_ods, from_json, from_html, from_pdf,
from_rtf, from_text, from_ics.
Default: from_csv.

Header Row
First row is header for tabular formats. Default true. The input value overrides this when both
are set.
Optional. A choice.
Allowed values: false, true.

Sheet
Sheet name or 0-based index for from_xlsx / from_xls / from_ods. Example: 'Sheet1'. The input
value overrides this when both are set.
Optional. Text.

Timeout Seconds
Connect+read / run budget in seconds. Positive integer. Blank/0/negative becomes 25. Keep at or
below the sandbox request budget. Example: 25.
Optional. A number.
Default: 25.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required value is missing or not
allowed. Timeout Seconds is the time budget. A blank, zero, or negative timeout falls back to
the default. Secrets are left out of the error text.
