DOCUSIGN

What this node is for
DocuSign eSignature REST API v2.1. Official API
https://developers.docusign.com/docs/esign-rest-api/.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address comes from the Base URL
setting. The node sends Access Token in the Authorization header, after Bearer. A successful
call returns status ok, the HTTP status, and the provider body in data. Listen or trigger
operations wait for an incoming event instead of calling out. The provider signs the body. The
node checks the signature in the x-docusign-signature-1 header.

Operations

envelope_create_from_template
The node sends POST /accounts/account_id/envelopes. Required: account_id, template_id. Content
type application/json.

envelope_send
The node sends PUT /accounts/account_id/envelopes/envelope_id. Required: account_id,
envelope_id. Content type application/json.

envelope_get
The node sends GET /accounts/account_id/envelopes/envelope_id. Required: account_id,
envelope_id. Content type application/json.

envelope_void
The node sends PUT /accounts/account_id/envelopes/envelope_id. Required: account_id,
envelope_id, voided_reason. Content type application/json.

document_download
The node sends GET /accounts/account_id/envelopes/envelope_id/documents/documentId. Required:
account_id, envelope_id, documentId. Content type application/json.

recipient_list
The node sends GET /accounts/account_id/envelopes/envelope_id/recipients. Required: account_id,
envelope_id. Content type application/json.

bulk_send
The node sends POST /accounts/account_id/bulk_send_lists. Required: account_id. Content type
application/json.

listen
Listen (Incoming). This waits for an incoming event and does not call out.

Input port: input
This port is required. Send one object.

operation
Overrides config operation. Accepted: envelope_create_from_template, envelope_send,
envelope_get, envelope_void, document_download, recipient_list, bulk_send, listen.
Optional. Text.
Allowed values: envelope_create_from_template (Envelope Create From Template), envelope_send
(Envelope Send), envelope_get (Envelope Get), envelope_void (Envelope Void), document_download
(Document Download), recipient_list (Recipient List), bulk_send (Bulk Send), listen (Listen
(Incoming)).

name
File, folder, bucket, or display name. Used by bulk_send.
Optional. Text.

account_id
URL path parameter account_id for operations: envelope_create_from_template, envelope_send,
envelope_get, envelope_void, document_download, recipient_list, bulk_send. Required by:
envelope_create_from_template, envelope_send, envelope_get, envelope_void, document_download,
recipient_list, bulk_send. Blank INPUT falls back to config account_id. Required for
envelope_create_from_template, envelope_send, envelope_get, envelope_void, document_download,
recipient_list, bulk_send. If you set this, it overrides the setting with the same name.
Optional. Text.

templateId
envelope_create_from_template templateId (GUID string, not a number). Example: 44d9d7ba-....
Used by envelope_create_from_template.
Optional. Text.

template_id
Template GUID (alias of templateId). envelope_create_from_template. Required for
envelope_create_from_template. If you set this, it overrides the setting with the same name.
Optional. Text.

templateRoles
envelope_create_from_template templateRoles [{roleName, name, email, tabs}]. Used by
envelope_create_from_template.
Optional. A list.

template_roles
Template roles (alias of templateRoles) [{roleName,name,email,tabs}].
envelope_create_from_template. Used by envelope_create_from_template. If you set this, it
overrides the setting with the same name.
Optional. An object.

status
Envelope status. create: created, sent. envelope_send: sent. envelope_void: voided. Used by
envelope_create_from_template, envelope_send, envelope_void.
Optional. Text.

envelopeId
URL path parameter envelopeId for operations: envelope_send, envelope_get, envelope_void,
document_download, recipient_list. Required by: envelope_send, envelope_get, envelope_void,
document_download, recipient_list.
Optional. Text.

envelope_id
Envelope id (alias of envelopeId). Path param for
get/void/document_download/recipient_list/send. Required for envelope_send, envelope_get,
envelope_void, document_download, recipient_list. If you set this, it overrides the setting with
the same name.
Optional. Text.

voidedReason
envelope_void voidedReason (required to void). Used by envelope_void.
Optional. Text.

voided_reason
Void reason (alias of voidedReason). envelope_void. Required for envelope_void. If you set this,
it overrides the setting with the same name.
Optional. Text.

documentId
URL path parameter documentId for operation: document_download. Required by: document_download.
Required for document_download.
Optional. Text.

bulkCopies
bulk_send bulkCopies recipients list. Used by bulk_send.
Optional. A list.

emailSubject
Optional envelope emailSubject on create. Used by envelope_create_from_template.
Optional. Text.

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
Allowed values: envelope_create_from_template (Envelope Create From Template), envelope_send
(Envelope Send), envelope_get (Envelope Get), envelope_void (Envelope Void), document_download
(Document Download), recipient_list (Recipient List), bulk_send (Bulk Send), listen (Listen
(Incoming)).
Default: envelope_create_from_template.

Access Token
OAuth access token minted outside StudioQuack (JWT impersonation or auth-code). Sent as
Authorization: Bearer. StudioQuack secret binding. Never log. Store this as a secret. Do not
send it on the input.
Required. A secret.

Account Id
Account GUID used in REST paths /v2.1/accounts/{account_id}/…. Used when INPUT account_id is
blank. The input value overrides this when both are set.
Optional. Text.

base_url
DocuSign REST origin. Demo: https://demo.docusign.net/restapi/v2.1 . Production:
https://{site}.docusign.net/restapi/v2.1.
Optional. Text.
Default: https://demo.docusign.net/restapi/v2.1.

Envelope Id
Envelope id alias of envelopeId. The input value overrides this when both are set.
Optional. Text.

Template Id
Template id alias of templateId. The input value overrides this when both are set.
Optional. Text.

Template Roles
Template roles alias of templateRoles. The input value overrides this when both are set.
Optional. An object.

Voided Reason
Void reason alias of voidedReason. The input value overrides this when both are set.
Optional. Text.

Timeout Seconds
Connect+read timeout seconds. Default 60.
Optional. A number.

Webhook Key
Identifies the incoming address for this node so an outside service can deliver events here. Use
it with a listen or trigger operation. Do not send this value on the input.
Optional. A webhook binding.
Shown when the operation is listen.

Connect HMAC Key
DocuSign Connect HMAC key for constant-time X-DocuSign-Signature-1 Base64 HMAC-SHA256
verification. Never logged. Store this as a secret. Do not send it on the input.
Optional. A secret.
Shown when the operation is listen.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
