ONLYOFFICE

What this node is for

ONLYOFFICE Docs Conversion API. Official API https://api.onlyoffice.com/docs/docs-api/additional-api/conversion-api/. One node; pick operation.

How it works

The node calls {docs_base_url}. The secret is sent in the Authorization header and stays on the node. Do not put it on the input. The default wait is 120 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. convert sends POST /converter. Body fields: async, filetype, key, outputtype, title, url.

Input port: input

This port is required. Per-operation fields. Do not put secrets on this port. File bytes are type file.

key

Document key (unique id for this file version). Example: doc-1042.
Text. Optional. Used by convert.

async

true for asynchronous conversion. Example: false.
Boolean. Optional. Used by convert. Default: false.

filetype

Source type. Example: docx.
Text. Optional. Used by convert.

outputtype

Target type. Example: pdf.
Text. Optional. Used by convert.

title

Output file name. Example: notes.pdf.
Text. Optional. Used by convert.

url

HTTPS URL of the source document. OnlyOffice Document Server must be able to GET it.
Text. Optional. Used by convert.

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

Jwt Secret

Docs Server JWT secret. this node sends it as Bearer; the conversion API expects a signed JWT, mint the token or put a pre-signed JWT here. StudioQuack secret binding. Never log.
Stored as jwt_secret. Required. Secret.

Docs Base Url

Customer Docs Server origin. Interpolated as api_spec baseUrl. Required.
Stored as docs_base_url. Required. Text.

Timeout Seconds

Connect+read timeout seconds. Default 120.
Stored as timeout_seconds. Optional. Number. Default: 120.

When the call fails

Success {status, http_status, data, file?}. Secrets redacted. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
