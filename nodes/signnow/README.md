SignNow

What this node is for

SignNow API. Document_upload is multipart file. Invite_send uses to/from/subject. Bearer access_token minted outside this node. Never log access_token. Inbound webhooks: selecting the :listen operation (listen) via webhook_key (the webhook key) blocks the canvas INPUT port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://api.signnow.com. The node sends the access_token setting as a bearer token in the Authorization header.

SignNow documents a bearer token. Inviting someone to sign is a POST to the document invite path.

Operations

document_upload

Sends POST to /document. Required input: file. Body fields: file. Body format: multipart.

invite_send

Sends POST to /document/{document_id}/invite. Required input: document_id, to. Body fields: to, from, subject, message, cc. Body format: application/json.

document_get

Sends GET to /document/{document_id}. Required input: document_id. Body format: application/json.

document_download

Sends GET to /document/{document_id}/download. Required input: document_id. Query fields: type. Body format: application/json.

template_create

Sends POST to /template. Required input: document_id, document_name. Body fields: document_id, document_name. Body format: application/json.

listen

This operation does not send an HTTP request. An inbound message starts the workflow, and the input port is not used for that call.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets on this port.

operation
Overrides config operation. Accepted: document_upload, invite_send, document_get, document_download, template_create, listen. listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port).
Optional.
Allowed values: text.

document_id
Document id for invite_send / document_get / document_download / template_create.
Optional.
Allowed values: text.

to
invite_send signers. Official array of {email, role, order, auth_method}. Required. A single email string is also accepted by some accounts.
Optional.
Allowed values: a list.

from
invite_send from email (account sender). Example: contracts@example.com.
Optional.
Allowed values: text.

subject
invite_send email subject.
Optional.
Allowed values: text.

type
document_download query type. collapsed or zip or email.
Optional.
Allowed values: text.

document_name
Template name for template_create. Required with document_id.
Optional.
Allowed values: text.

file
Document file for document_upload (POST /document multipart field file). Required. Platform file block.
Optional.
Allowed values: a file.

message
invite_send email body.
Optional.
Allowed values: text.

cc
invite_send CC emails.
Optional.
Allowed values: a list.

Output port: output

You receive one object on this port when the node finishes. Success {status, http_status, data, file?}. Inbound webhook events (:listen) emit normalized event data on output. Secrets redacted. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
ok on success.
Required.
Allowed values: text.

http_status
Upstream HTTP status.
Optional.
Allowed values: a number.

data
Parsed JSON body or text.
Optional.
Allowed values: an object.

file
Downloaded or converted bytes. Platform file ref-id (sq-file: / sq-ref:gridfs:). Never inline bytes or base64 as the stored type.
Optional.
Allowed values: a file.

Settings

Operation
Official HTTP verb for this invoke. Selecting listen (:listen role) reveals webhook_key (the webhook key), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required.
Default: document_upload.
Allowed values: document_upload:Document Upload, invite_send:Invite Send, document_get:Document Get, document_download:Document Download, template_create:Template Create, or listen:Listen (Incoming):listen.

Access Token
OAuth access token minted outside StudioQuack. StudioQuack secret binding. Never log.
Required.
Allowed values: a secret. Do not put this value on the input port.

Timeout Seconds
Connect+read timeout seconds. Default 60.
Optional.
Default: 60.
Allowed values: a number.

Webhook Key
Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional.
Allowed values: a webhook key for this environment.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
