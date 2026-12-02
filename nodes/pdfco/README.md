PDF.co

What this node is for

PDF.co Web API v1. Official API https://docs.pdf.co/api-reference. One node; pick operation.

How it works

The node calls https://api.pdf.co/v1. The secret is sent in the x-api-key header and stays on the node. The header value has no extra prefix. Do not put it on the input. The default wait is 120 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. pdf_merge sends POST /pdf/merge. Required fields: url. Body fields: url, name, async, callback, password, httpusername, httppassword, expiration, urls. pdf_split sends POST /pdf/split. Required fields: url. Body fields: url, pages, async, callback, password, httpusername, httppassword, expiration. pdf_convert sends POST /pdf/convert/to/{target_format}. Body fields: url, pages, async, callback, password, httpusername, httppassword, expiration. pdf_add_text sends POST /pdf/edit/add. Body fields: url, annotations, async, callback, password, httpusername, httppassword, expiration. pdf_extract_text sends POST /pdf/convert/to/text. Body fields: url, async, callback, password, httpusername, httppassword, expiration. pdf_barcode sends POST /barcode/generate. Required fields: value. Body fields: value, type, async, callback, password, httpusername, httppassword, expiration, barcode_type. html_to_pdf sends POST /pdf/convert/from/html. Required fields: html. Body fields: html, name, async, callback, password, httpusername, httppassword, expiration. url_to_pdf sends POST /pdf/convert/from/url. Required fields: url. Body fields: url, name, async, callback, password, httpusername, httppassword, expiration.

Input port: input

This port is required. Per-operation fields. Do not put secrets on this port.

operation

Overrides config operation. Accepted: pdf_merge, pdf_split, pdf_convert, pdf_add_text, pdf_extract_text, pdf_barcode, html_to_pdf, url_to_pdf.
Text. Optional. Default: pdf_merge.

name

File, folder, bucket, or display name.
Text. Optional. Used by pdf_merge, html_to_pdf, url_to_pdf.

url

Request-body parameter url for operations: pdf_merge, pdf_split, pdf_convert, pdf_add_text, pdf_extract_text, url_to_pdf.
Text. Optional. Required for pdf_merge, pdf_split, url_to_pdf.

target_format

Convert target format for pdf_convert path /pdf/convert/to/{target_format}. EXACT: csv, json, text, jpg, png, …. Example: csv.
Text. Optional. Required for pdf_convert.

urls

Comma-separated source file URLs for pdf_merge. Example: https://a.pdf,https://b.pdf.
Text. Optional. Used by pdf_merge.

pages

Request-body parameter pages for operations: pdf_split, pdf_convert.
Text. Optional. Used by pdf_split, pdf_convert.

annotations

Request-body parameter annotations for operation: pdf_add_text.
Text. Optional. Used by pdf_add_text.

value

Request-body parameter value for operation: pdf_barcode.
Text. Optional. Required for pdf_barcode.

type

Request-body parameter type for operation: pdf_barcode.
Text. Optional. Used by pdf_barcode.

barcode_type

Barcode type for pdf_barcode (read/generate). Example: Code128.
Text. Optional. Used by pdf_barcode.

html

Request-body parameter html for operation: html_to_pdf.
Text. Optional. Required for html_to_pdf.

async

All convert ops. true returns a job id. Example: false.
Boolean. Optional. Used by pdf_merge, pdf_split, pdf_convert, pdf_add_text, pdf_extract_text, pdf_barcode, html_to_pdf, url_to_pdf. Default: false.

callback

Webhook URL for async completion. Example: https://example.com/hook.
Text. Optional. Used by pdf_merge, pdf_split, pdf_convert, pdf_add_text, pdf_extract_text, pdf_barcode, html_to_pdf, url_to_pdf.

password

Source PDF password when the file is encrypted. Never log.
Text. Optional. Used by pdf_merge, pdf_split, pdf_convert, pdf_add_text, pdf_extract_text, pdf_barcode, html_to_pdf, url_to_pdf.

httpusername

HTTP Basic user when url requires auth.
Text. Optional. Used by pdf_merge, pdf_split, pdf_convert, pdf_add_text, pdf_extract_text, pdf_barcode, html_to_pdf, url_to_pdf.

httppassword

HTTP Basic password when url requires auth. Never log.
Text. Optional. Used by pdf_merge, pdf_split, pdf_convert, pdf_add_text, pdf_extract_text, pdf_barcode, html_to_pdf, url_to_pdf.

expiration

Result file TTL in minutes (PDF.co). Example: 60.
Number. Optional. Used by pdf_merge, pdf_split, pdf_convert, pdf_add_text, pdf_extract_text, pdf_barcode, html_to_pdf, url_to_pdf. Default: 0.

Output port: output

This port is required. Success {status, http_status, data, file?}. Secrets redacted. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted.

status

ok on success.
Text. Required.

http_status

Upstream HTTP status.
Number. Optional. Default: 0.

data

Parsed JSON body or text.
Object. Optional.

file

Downloaded or converted bytes. Platform file ref-id (sq-file: / sq-ref:gridfs:). Never inline bytes or base64 as the stored type.
File. Optional.

Settings

Operation

Official HTTP verb for this invoke. listen/webhook_listen are ingress, use a BPMN message event.
Stored as operation. Required. Choice. Default: pdf_merge. Allowed values: pdf_merge, pdf_split, pdf_convert, pdf_add_text, pdf_extract_text, pdf_barcode, html_to_pdf, url_to_pdf.

Api Key

PDF.co dashboard API key (x-api-key). StudioQuack secret binding. Never log.
Stored as api_key. Required. Secret.

Urls

Comma-separated source file URLs for pdf_merge.
Stored as urls. Optional. Text.

Target Format

Convert target format for pdf_convert. Example: csv.
Stored as target_format. Optional. Text. Default: jpg.

Barcode Type

Barcode type for pdf_barcode. Example: Code128.
Stored as barcode_type. Optional. Text.

Timeout Seconds

Connect+read timeout seconds. Default 120.
Stored as timeout_seconds. Optional. Number. Default: 120.

When the call fails

Success {status, http_status, data, file?}. Secrets redacted. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
