MARKDOWN

What this node is for

This node turns Markdown into HTML, and HTML back into Markdown. Use it when a workflow needs
one of those forms and the conversion should stay inside the workflow.

How it works

You send Markdown or HTML. The node converts CommonMark, with optional GitHub-style tables, into
HTML, or converts HTML back into Markdown. It does not call a network service. The product uses
its built-in parsers. The CommonMark specification describes the markup this conversion follows.

Input port: input

This port is required. Send one object. One Markdown operation. Set operation (or rely on
settings). Secrets stay in settings. Example operation: 'md_to_html'.

markdown
CommonMark source for md_to_html.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is md_to_html.

html
HTML source for html_to_md.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is html_to_md.

Output port: output

You receive one object on this port. Result as JSON (status/data). Secrets redacted. A failed
call raises an error the workflow can catch on an error boundary.

status
Present on success. The only accepted value is 'ok'.
Optional. Text.
Allowed values: ok.

data
Operation payload (parsed JSON or engine result). Absent when unused.
Optional. An object.
Allowed values: an object, as described above.

http_status
HTTP status when the op is an official HTTP call. Absent for in-process ops.
Optional. A number.
Allowed values: a number, as described above.

Settings

Operation
The stored name is operation. Which capability to run. Accepted values: md_to_html or
html_to_md. Required. Example: 'md_to_html'.
Required. A choice. The stored default is md_to_html.
Allowed values: md_to_html, html_to_md.

Gfm
The stored name is gfm. Enable GFM extensions. Default true.
Optional. A choice. The stored default is true.
Allowed values: false, true.

Tables
The stored name is tables. Enable GFM tables. Default true.
Optional. A choice. The stored default is true.
Allowed values: false, true.

Markdown
The stored name is markdown. Markdown source. input wins.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is md_to_html.

Html
The stored name is html. HTML source. input wins.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is html_to_md.

Timeout Seconds
The stored name is timeout_seconds. Connect+read / run budget in seconds. Positive integer.
Blank/0/negative becomes 25. Keep at or below the sandbox request budget. Example: 25.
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
a message inside data, read that message before you retry.
