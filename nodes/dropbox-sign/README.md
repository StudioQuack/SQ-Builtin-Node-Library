DROPBOX SIGN

What this node is for
Dropbox Sign API v3. Official API https://developers.hellosign.com/api/reference/overview/.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://api.hellosign.com/v3. The node signs in with HTTP basic authentication using Api Key. A
successful call returns status ok, the HTTP status, and the provider body in data. Listen or
trigger operations wait for an incoming event instead of calling out.

Operations

signature_request_send
The node sends POST /signature_request/send. Required: signers. Content type
application/x-www-form-urlencoded.

signature_request_get
The node sends GET /signature_request/signature_request_id. Required: signature_request_id.
Content type application/json.

signature_request_list
The node sends GET /signature_request/list. No extra field is required. Content type
application/json.

signature_request_cancel
The node sends POST /signature_request/cancel/signature_request_id. Required:
signature_request_id. Content type application/json.

signature_request_files
The node sends GET /signature_request/files/signature_request_id. Required:
signature_request_id. Content type application/json.

template_get
The node sends GET /template/template_id. Required: template_id. Content type application/json.

template_list
The node sends GET /template/list. No extra field is required. Content type application/json.

template_delete
The node sends POST /template/delete/template_id. Required: template_id. Content type
application/json.

listen
Listen (Incoming). This waits for an incoming event and does not call out.

Input port: input
This port is required. Send one object.

operation
Overrides config operation. Accepted: signature_request_send, signature_request_get,
signature_request_list, signature_request_cancel, signature_request_files, template_get,
template_list, template_delete, listen.
Optional. Text.
Allowed values: signature_request_send (Signature Request Send), signature_request_get
(Signature Request Get), signature_request_list (Signature Request List),
signature_request_cancel (Signature Request Cancel), signature_request_files (Signature Request
Files), template_get (Template Get), template_list (Template List), template_delete (Template
Delete), listen (Listen (Incoming)).

title
Document title for signature_request_send. Used by signature_request_send.
Optional. Text.

subject
Email subject for signature_request_send. Used by signature_request_send.
Optional. Text.

signers
signature_request_send signers: [{email_address, name, order}]. Required. Official signers.
Required for signature_request_send.
Optional. A list.

signature_request_id
URL path parameter signature_request_id for operations: signature_request_get,
signature_request_cancel, signature_request_files. Required by: signature_request_get,
signature_request_cancel, signature_request_files. Required for signature_request_get,
signature_request_cancel, signature_request_files.
Optional. Text.

page
Sent with the call as page. Used by signature_request_list, template_list.
Optional. A number.

page_size
Sent with the call as page size. Used by signature_request_list, template_list.
Optional. A number.

file_type
Sent with the call as file type. Used by signature_request_files.
Optional. Text.

template_id
URL path parameter template_id for operations: template_get, template_delete. Required by:
template_get, template_delete. Required for template_get, template_delete.
Optional. Text.

message
Email message for signature_request_send. Used by signature_request_send.
Optional. Text.

file_urls
Remote file URLs for signature_request_send (file_url[]). Official file_urls. Used by
signature_request_send.
Optional. A list.

cc_email_addresses
CC emails for signature_request_send. Used by signature_request_send.
Optional. A list.

test_mode
When true, signature_request_send is test (no credits). Used by signature_request_send.
Optional. Yes or no.

signing_redirect_url
Redirect after signing. Used by signature_request_send.
Optional. Text.

metadata
signature_request_send metadata map. Used by signature_request_send.
Optional. An object.

client_id
OAuth app client id when sending on behalf of a user. Used by signature_request_send.
Optional. Text.

use_text_tags
Parse text tags in the document. Used by signature_request_send.
Optional. Yes or no.

hide_text_tags
Hide text tags (with use_text_tags). Used by signature_request_send.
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
Allowed values: signature_request_send (Signature Request Send), signature_request_get
(Signature Request Get), signature_request_list (Signature Request List),
signature_request_cancel (Signature Request Cancel), signature_request_files (Signature Request
Files), template_get (Template Get), template_list (Template List), template_delete (Template
Delete), listen (Listen (Incoming)).
Default: signature_request_send.

Api Key
Dropbox Sign API key (HTTP Basic username, empty password), minted outside StudioQuack.
StudioQuack secret binding. Never log. Store this as a secret. Do not send it on the input.
Required. A secret.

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
