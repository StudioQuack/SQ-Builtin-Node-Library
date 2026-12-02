DOCPARSER

What this node is for
Docparser API . inbox parsers. Docparser API . inbox parsers.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://api.docparser.com/v1. The node sends Api Key in the api_key header. A successful call
returns status ok, the HTTP status, and the provider body in data. Listen or trigger operations
wait for an incoming event instead of calling out.

Operations

document_upload
The node sends POST /document/upload/parser_id. Required: parser_id. Content type
multipart/form-data.

document_get
The node sends GET /document/status/parser_id/document_id. Required: parser_id, document_id.
Content type application/json.

parsed_data_get
The node sends GET /results/parser_id/document_id. Required: parser_id, document_id. Content
type application/json.

parser_list
The node sends GET /parsers. No extra field is required. Content type application/json.

listen
Listen (Incoming). This waits for an incoming event and does not call out.

Input port: input
This port is required. Send one object.

operation
Overrides config operation. Accepted: document_upload, document_get, parsed_data_get,
parser_list, listen.
Optional. Text.
Allowed values: document_upload (Document Upload), document_get (Document Get), parsed_data_get
(Parsed Data Get), parser_list (Parser List), listen (Listen (Incoming)).

document_id
URL path parameter document_id for operations: document_get, parsed_data_get. Required by:
document_get, parsed_data_get. Required for document_get, parsed_data_get.
Optional. Text.

file
document_upload local file part. Official multipart field file. Platform file block. Used by
document_upload.
Optional. A file.

url
document_upload remote file URL instead of file. Official url. Example:
https://example.com/invoice.pdf. Used by document_upload.
Optional. Text.

remote_id
document_upload remote_id echoed back in webhooks. Used by document_upload.
Optional. Text.

filename
document_upload filename override. Used by document_upload.
Optional. Text.

parser_id
Parser id path segment. Same shortCode as config. Required for document_upload, document_get,
parsed_data_get. If you set this, it overrides the setting with the same name.
Optional. Text.

format
parsed_data_get format. Accepted values: object, flat. Official format query. Used by
parsed_data_get.
Optional. Text.

include_children
parsed_data_get include_children. Used by parsed_data_get.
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
Official HTTP verb for this invoke.
Required. A choice.
Allowed values: document_upload (Document Upload), document_get (Document Get), parsed_data_get
(Parsed Data Get), parser_list (Parser List), listen (Listen (Incoming)).
Default: document_upload.

Api Key
Docparser API key. StudioQuack secret binding. Never log. Store this as a secret. Do not send it
on the input.
Required. A secret.

Parser Id
Default parser / inbox id. The input value overrides this when both are set.
Optional. Text.

Timeout Seconds
Connect+read timeout seconds. Default 60.
Optional. A number.

Webhook Key
Identifies the incoming address for this node so an outside service can deliver events here. Use
it with a listen or trigger operation. Do not send this value on the input.
Optional. A webhook binding.
Shown when the operation is listen.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
