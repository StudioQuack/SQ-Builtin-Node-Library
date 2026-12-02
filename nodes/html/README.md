HTML

What this node is for

This node fills an HTML template, extracts elements with a CSS selector, or turns a table into rows. It only uses HTML you already have. It does not fetch a page. Templating untrusted HTML can carry script, so treat the template data as untrusted.

How it works

Choose template, extract, or to_table. Template fills a document. A double-brace name is escaped. A triple-brace name is inserted raw. Extract and to_table use the CSS selector in settings, unless the input overrides it. Source json means the HTML is text. Source file means the HTML is a stored file reference.

Input port: input

This port is required. Send one object. One HTML operation. Set operation (or rely on config). Secrets stay in settings. Example operation: 'template'.

html
HTML document when source=json.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

file
HTML file ref when source=file. Type file. Send a stored file reference, not the raw bytes.
Optional. File reference.
Allowed values: A file reference the product already stores, not the raw file bytes. Leave it empty to omit it.

template
Mustache-like template for template.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

item
Template data.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

css_selector
Selector override.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Result as JSON (status/data). Secrets redacted. File-producing ops also set file (type file). Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

file
Result file ref when the operation produces a file. Type file (platform ref-id). Never inline bytes. This is a stored file reference, not the raw bytes.
Present when the result includes it. File reference.
Allowed values: A file reference the product already stores, not the raw file bytes.

status
Present on success. EXACT value: 'ok'.
Present when the result includes it. Text.
Allowed values: 'ok'.

data
Operation payload (parsed JSON or engine result). Absent when unused.
Present when the result includes it. Object.
Allowed values: One object.

http_status
HTTP status when the op is an official HTTP call. Absent for in-process ops.
Present when the result includes it. Number.
Allowed values: A number.

Settings

Operation
Stored as operation. Which capability to run. EXACT accepted values: template or extract or to_table. Required. Example: 'template'.
Required. Choice. Default is template.
Allowed values: template, extract, or to_table.

Css Selector
Stored as css_selector. CSS selector for extract/to_table. Example: 'table tbody tr'.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Source
Stored as source. json or file. file means the HTML is a file ref.
Optional. Choice. Default is json.
Allowed values: json or file.

Template
HTML template. {{name}} escapes, {{{name}}} is raw. input wins.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Item
Stored as item. JSON object bound into the template. input wins.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

Html
Stored as html. HTML document when source is json. input wins.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

File
File ref when source is file. input wins.
Optional. File reference.
Allowed values: A file reference the product already stores, not the raw file bytes. Leave it empty to omit it.

Timeout Seconds
Stored as timeout_seconds. Connect+read / run budget in seconds. Positive integer. Blank/0/negative then 25. Keep at or below the sandbox request budget. Example: 25.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

When the call fails

Check the operation, the HTML, and the selector. A template that does not match the data, a selector that matches nothing, or a file reference that is missing fails the run. The error leaves secrets out.
