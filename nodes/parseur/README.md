Parseur

What this node is for

Parseur API, mailbox extraction. Official API https://developer.parseur.com/. One node; pick operation.

How it works

The node calls https://api.parseur.com. The secret is sent in the Authorization header and stays on the node. Do not put it on the input. The default wait is 60 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. mailbox_create sends POST /parser. Required fields: name. Body fields: name, parser_type, language. mailbox_get sends GET /parser/{mailbox_id}. Required fields: mailbox_id. mailbox_list sends GET /parser. Query fields: offset, limit. mailbox_delete sends DELETE /parser/{mailbox_id}. Required fields: mailbox_id. document_get sends GET /document/{document_id}. Required fields: document_id. document_delete sends DELETE /document/{document_id}. Required fields: document_id. document_reprocess sends POST /document/{document_id}/process. Required fields: document_id. document_search sends GET /document. Query fields: search, offset, limit, mailbox_id.

listen does not call the service over HTTP. It receives an inbound event. Start the workflow from a message event. The input port is not the HTTP request for that run.

Input port: input

This port is required. Per-operation fields. Do not put secrets on this port. File bytes are type file.

operation

Overrides config operation. Accepted: mailbox_create, mailbox_get, mailbox_list, mailbox_delete, document_get, document_delete, document_reprocess, document_search, listen. listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port).
Text. Optional. Default: mailbox_create.

name

File, folder, bucket, or display name.
Text. Optional. Required for mailbox_create.

parser_type

mailbox_create. Common: email, document. Example: email.
Text. Optional. Used by mailbox_create.

language

mailbox_create ISO 639-1. Example: en.
Text. Optional. Used by mailbox_create.

mailbox_id

Mailbox/parser id for mailbox_get/delete and document listing. Path /parser/{mailbox_id}.
Text. Optional. Required for mailbox_get, mailbox_delete.

search

Query-string parameter search for operation: document_search.
Text. Optional. Used by document_search.

offset

Query-string parameter offset for operation: document_search.
Number. Optional. Used by mailbox_list, document_search.

limit

Query-string parameter limit for operation: document_search.
Number. Optional. Used by mailbox_list, document_search.

document_id

Document id for document_get/delete/reprocess. Path /document/{document_id}.
Text. Optional. Required for document_get, document_delete, document_reprocess.

Output port: output

This port is required. Success {status, http_status, data, file?}. Inbound webhook events (:listen) emit normalized event data on output. Secrets redacted. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted.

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

Official HTTP verb for this invoke. Selecting listen (:listen role) reveals webhook_key (the webhook key), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Stored as operation. Required. Choice. Default: mailbox_create. Allowed values: mailbox_create, mailbox_get, mailbox_list, mailbox_delete, document_get, document_delete, document_reprocess, document_search, listen.

Api Token

Parseur API token. StudioQuack secret binding. Never log.
Stored as api_token. Required. Secret.

Mailbox Id

Mailbox/parser id for mailbox and document list/search ops.
Stored as mailbox_id. Optional. Text.

Document Id

Document id for document_get/delete/reprocess.
Stored as document_id. Optional. Text.

Timeout Seconds

Connect+read timeout seconds. Default 60.
Stored as timeout_seconds. Optional. Number. Default: 60.

Webhook Key

Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Stored as webhook_key. Optional. Webhook key.

When the call fails

Success {status, http_status, data, file?}. Inbound webhook events (:listen) emit normalized event data on output. Secrets redacted. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
