PDFMonkey

What this node is for

PDFMonkey API, template documents. Official API https://pdfmonkey.io/docs/api/. One node; pick operation.

How it works

The node calls https://api.pdfmonkey.io/api/v1. The credential is sent as a bearer token and stays on the node. Do not put it on the input. The default wait is 60 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. document_generate sends POST /documents. Required fields: document_template_id. Body fields: document_template_id, payload, status, meta. document_get sends GET /documents/{id}. Required fields: id. document_list sends GET /documents. Query fields: page, q. document_download sends GET /documents/{id}/download. Required fields: id. template_list sends GET /document_template_cards.

Input port: input

This port is required. Per-operation fields. Do not put secrets on this port. File bytes are type file.

operation

Overrides config operation. Accepted: document_generate, document_get, document_list, document_download, template_list.
Text. Optional. Default: document_generate.

document_template_id

document_generate required template id. Nested as document.document_template_id. Example: 11111111-1111-1111-1111-111111111111.
Text. Optional. Required for document_generate.

payload

document_generate template variables. Nested as document.payload (https://pdfmonkey.io/docs/api/create-a-document). Example: {"name":"Ada","total":"19.00"}.
Text. Optional. Used by document_generate.

meta

document_generate optional document.meta (internal refs). Nested via bodyMap. Example: {"order_id":"1001"}.
Object. Optional. Used by document_generate.

q

document_list search query. Example: invoice.
Text. Optional. Used by document_list.

status

document_generate. EXACT: pending (generate now), draft (save). Nested as document.status. Example: pending.
Text. Optional. Used by document_generate.

id

URL path parameter id for operations: document_get, document_download. Required by: document_get, document_download.
Text. Optional. Required for document_get, document_download.

page

Query-string parameter page for operation: document_list.
Number. Optional. Used by document_list.

Output port: output

This port is required. Success {status, http_status, data, file?}. Secrets redacted. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted.

status

ok on success.
Text. Required. Used by document_generate.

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
Stored as operation. Required. Choice. Default: document_generate. Allowed values: document_generate, document_get, document_list, document_download, template_list.

Api Key

PDFMonkey API key. StudioQuack secret binding. Never log.
Stored as api_key. Required. Secret.

Timeout Seconds

Connect+read timeout seconds. Default 60.
Stored as timeout_seconds. Optional. Number. Default: 60.

When the call fails

Success {status, http_status, data, file?}. Secrets redacted. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
