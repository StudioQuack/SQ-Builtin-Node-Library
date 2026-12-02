DOCRAPTOR

What this node is for
DocRaptor API (Prince XML). Official API https://docraptor.com/documentation/api.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://api.docraptor.com. The node signs in with HTTP basic authentication using Api Key. A
successful call returns status ok, the HTTP status, and the provider body in data. The vendor
requires a document type and either document content or a document URL. Type accepts pdf, xls,
or xlsx. Test mode watermarks PDFs. If pipeline is omitted, the vendor default is 10.1. This
node sends the fields in its definition.

Operations

html_to_pdf
The node sends POST /docs. No extra field is required. Content type application/json.

html_to_xls
The node sends POST /docs. No extra field is required. Content type application/json.

document_get
The node sends GET /docs/status_id. Required: status_id. Content type application/json.

Input port: input
This port is required. Send one object.

operation
Overrides config operation. Accepted: html_to_pdf, html_to_xls, document_get.
Optional. Text.
Allowed values: html_to_pdf, html_to_xls, document_get.

name
File, folder, bucket, or display name. Used by html_to_pdf, html_to_xls.
Optional. Text.

type
DocRaptor type. html_to_pdf uses pdf; html_to_xls uses xls or xlsx. Used by html_to_pdf,
html_to_xls.
Optional. Text.

document_content
HTML (or XLS XML) to convert. Official document_content. Used by html_to_pdf / html_to_xls. Used
by html_to_pdf, html_to_xls.
Optional. Text.

test
When true, watermarked test document (free). Used by html_to_pdf, html_to_xls.
Optional. Yes or no.

status_id
Status id/token for document_get (/docs/{status_id}). Example: from async create response.
Required for document_get. If you set this, it overrides the setting with the same name.
Optional. Text.

document_url
URL of HTML to convert instead of document_content. Official document_url. Used by html_to_pdf,
html_to_xls.
Optional. Text.

pipeline
DocRaptor pipeline version. Example: 10. Used by html_to_pdf, html_to_xls.
Optional. Text.

prince_options
html_to_pdf prince_options {media, profile, ...}. Used by html_to_pdf, html_to_xls.
Optional. An object.

javascript
When true, run JavaScript before PDF. Used by html_to_pdf, html_to_xls.
Optional. Yes or no.

Output port: output
This port is required. You receive one object.

status
ok on success.
Required. Text.

http_status
Upstream HTTP status.
Optional. A number.

data
Parsed JSON body or text.
Optional. An object.

file
Downloaded or converted bytes. Platform file ref-id (sq-file: / sq-ref:gridfs:). Never inline
bytes or base64 as the stored type.
Optional. A file.

Settings

Operation
Official HTTP verb for this invoke. listen/webhook_listen are ingress . use a an incoming
message.
Required. A choice.
Allowed values: html_to_pdf, html_to_xls, document_get.
Default: html_to_pdf.

Api Key
DocRaptor API key (Basic username). StudioQuack secret binding. Never log. Store this as a
secret. Do not send it on the input.
Required. A secret.

Status Id
Status id/token for document_get. Example: from async create response. The input value overrides
this when both are set.
Optional. Text.

Timeout Seconds
Connect+read timeout seconds. Default 120.
Optional. A number.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
