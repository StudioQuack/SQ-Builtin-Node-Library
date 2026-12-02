PandaDoc

What this node is for

PandaDoc Public API, documents and templates. Official API https://developers.pandadoc.com/. One node; pick operation.

How it works

The node calls https://api.pandadoc.com/public/v1. The secret is sent in the Authorization header and stays on the node. Do not put it on the input. The default wait is 60 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. document_create_from_template sends POST /documents. Required fields: name, template_uuid, recipients. Body fields: name, template_uuid, recipients, tokens, fields, metadata, folder_uuid, tags, pricing_tables. document_create_from_file sends POST /documents. Required fields: name, url. Body fields: name, recipients, url, parse_form_fields. document_send sends POST /documents/{id}/send. Required fields: id. Body fields: silent, subject, message, sender. document_get sends GET /documents/{id}. Required fields: id. document_list sends GET /documents. Query fields: count, page, q. document_download sends GET /documents/{id}/download. Required fields: id. document_delete sends DELETE /documents/{id}. Required fields: id. template_list sends GET /templates. Query fields: count, page. session_create sends POST /documents/{id}/session. Required fields: id, recipient. Body fields: recipient, lifetime.

listen does not call the service over HTTP. It receives an inbound event. Start the workflow from a message event. The input port is not the HTTP request for that run.

Input port: input

This port is required. Per-operation fields. Do not put secrets on this port. File bytes are type file.

operation

Overrides config operation. Accepted: document_create_from_template, document_create_from_file, document_send, document_get, document_list, document_download, document_delete, template_list, session_create, listen. listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port).
Text. Optional. Default: document_create_from_template.

name

File, folder, bucket, or display name.
Text. Optional. Required for document_create_from_template, document_create_from_file.

template_uuid

Request-body parameter template_uuid for operation: document_create_from_template.
Text. Optional. Required for document_create_from_template.

recipients

Request-body parameter recipients for operations: document_create_from_template, document_create_from_file.
Object. Optional. Required for document_create_from_template.

tokens

document_create_from_template tokens [{name, value}]. Example: [{"name":"Client.Name","value":"Ada"}].
List. Optional. Used by document_create_from_template.

fields

document_create_from_template field merge map {FieldName: {value, …}}.
Object. Optional. Used by document_create_from_template.

metadata

document_create_from_template metadata key/value.
Object. Optional. Used by document_create_from_template.

folder_uuid

document_create_from_template destination folder.
Text. Optional. Used by document_create_from_template.

tags

document_create_from_template tags. Example: ["q4"].
List. Optional. Used by document_create_from_template.

pricing_tables

document_create_from_template pricing table sections.
List. Optional. Used by document_create_from_template.

url

document_create_from_file source PDF/DOCX URL. Required for that op. Example: https://example.com/c.pdf.
Text. Optional. Required for document_create_from_file.

parse_form_fields

document_create_from_file. true parses PDF form fields.
Boolean. Optional. Used by document_create_from_file. Default: false.

message

document_send email body. Example: Please review.
Text. Optional. Used by document_send.

sender

document_send sender {email} of a workspace member.
Object. Optional. Used by document_send.

id

URL path parameter id for operations: document_send, document_get, document_download, document_delete, session_create. Required by: document_send, document_get, document_download, document_delete, session_create.
Text. Optional. Required for document_send, document_get, document_download, document_delete, session_create.

silent

Request-body parameter silent for operation: document_send.
Boolean. Optional. Used by document_send.

subject

Request-body parameter subject for operation: document_send.
Text. Optional. Used by document_send.

count

Query-string parameter count for operations: document_list, template_list.
Number. Optional. Used by document_list, template_list.

page

Query-string parameter page for operations: document_list, template_list.
Number. Optional. Used by document_list, template_list.

q

Query-string parameter q for operation: document_list.
Text. Optional. Used by document_list.

recipient

Request-body parameter recipient for operation: session_create.
Text. Optional. Required for session_create.

lifetime

Request-body parameter lifetime for operation: session_create.
Text. Optional. Used by session_create.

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
Stored as operation. Required. Choice. Default: document_create_from_template. Allowed values: document_create_from_template, document_create_from_file, document_send, document_get, document_list, document_download, document_delete, template_list, session_create, listen.

Api Key

PandaDoc API key (API-Key header). StudioQuack secret binding. Never log.
Stored as api_key. Required. Secret.

Timeout Seconds

Connect+read timeout seconds. Default 60.
Stored as timeout_seconds. Optional. Number. Default: 60.

Webhook Key

Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Stored as webhook_key. Optional. Webhook key.

When the call fails

Success {status, http_status, data, file?}. Inbound webhook events (:listen) emit normalized event data on output. Secrets redacted. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
