DOCUSIGN

What this node is for
This node creates an envelope from a template, sends a draft, reads an envelope, voids an envelope, downloads one document, lists recipients, and creates a bulk send list in DocuSign eSignature REST API v2.1. You are the sender. The access token is minted outside this node.

How it works
Set Base URL to the account REST origin. The default is the demo host https://demo.docusign.net/restapi/v2.1. A production account uses https:// and the site .docusign.net/restapi/v2.1. Paths continue /accounts/ and the account id. The token is sent as a bearer token.

Create from template is POST /accounts/ and the account id /envelopes. DocuSign says status sent sends the envelope, and status created, or omitting status, saves a draft. Send is PUT on the envelope with status sent. Void is PUT with status voided and a voided reason. DocuSign requires a reason to void. Get is GET on the envelope. Recipients are GET on /recipients. Download is GET on /documents/ and the document id. The download can come back on the file field. Bulk send is POST /accounts/ and the account id /bulk_send_lists.

Template id and envelope id are GUID strings, not numbers. The input names templateId, templateRoles, envelopeId, and voidedReason have aliases template_id, template_roles, envelope_id, and voided_reason. The alias is written to the official name.

A new document is not the same as a completed one. After create, read the envelope before you assume the recipients have it.

If you choose listen, the node does not call DocuSign. It waits for a Connect webhook. Set Webhook Key and Connect HMAC Key. DocuSign signs the body with X-DocuSign-Signature-1, a Base64 HMAC-SHA256. The input port is not used in that mode.

If the input leaves operation blank, the operation setting is used. A blank account id on the input uses the account id setting.

Input port: input
This port is required for the HTTP calls. Send one object. Do not put the token on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: envelope_create_from_template, envelope_send, envelope_get, envelope_void, document_download, recipient_list, bulk_send, listen.

name
The name of a bulk send list. Optional. Sent on bulk_send.
Allowed values: text.

account_id
The account GUID in the path. Optional on the port. Required for every HTTP call. A blank input uses the account id setting.
Allowed values: the API account id from DocuSign.

templateId
The template to copy into the envelope. Optional. Sent on envelope_create_from_template. The call requires a template id, from this field or from template_id.
Allowed values: a template GUID string.

template_id
The same template id, under the alias name. Optional. Written to templateId.
Allowed values: a template GUID string.

templateRoles
Who fills each template role. Optional. Sent on envelope_create_from_template.
Allowed values: a list. Each item can include roleName, name, email, and tabs.

template_roles
The same role list, under the alias name. Optional. The port type is an object. Written to templateRoles.
Allowed values: the same role entries as templateRoles.

status
What to do with the envelope. Optional. On create, DocuSign accepts created or sent. On envelope_send, send sent. On envelope_void, send voided.
Allowed values: created, sent, or voided, matching the call. Other DocuSign statuses, such as completed, declined, delivered, and signed, are results you read back. They are not create values.

envelopeId
The envelope id. Optional on the port. Required for envelope_send, envelope_get, envelope_void, document_download, and recipient_list.
Allowed values: the envelope GUID.

envelope_id
The same envelope id, under the alias name. Optional.
Allowed values: the envelope GUID.

voidedReason
Why the envelope is voided. Optional on the port. Required for envelope_void.
Allowed values: text the signer can be shown.

voided_reason
The same void reason, under the alias name. Optional. Written to voidedReason.
Allowed values: text.

documentId
Which document to download. Optional on the port. Required for document_download.
Allowed values: the document id on the envelope. The field is text.

bulkCopies
The recipient copies for a bulk send list. Optional. Sent on bulk_send.
Allowed values: a list of recipient copies.

emailSubject
The subject of the envelope email. Optional. Sent on envelope_create_from_template.
Allowed values: text.

Output port: output
You receive this object when the call succeeds. A webhook event uses the same object. Secrets are never included.

status
Whether the call succeeded. This field is required on the port.
Allowed values: the exact word ok.

http_status
The status code from DocuSign.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body, or the webhook event. Envelopes contain signer names and email addresses. Do not write those values to a log.
Allowed values: an object.

file
The downloaded document, when the call returns a file. Optional.
Allowed values: a file reference. The bytes are not stored inline in this field.

Settings

Operation
Required. The call used when input operation is blank. Default envelope_create_from_template.
Allowed values: envelope_create_from_template, envelope_send, envelope_get, envelope_void, document_download, recipient_list, bulk_send, listen.

Access Token
Required. An OAuth access token minted outside this node, from JWT impersonation or an authorization code. Sent as a bearer token. Never log it.
Allowed values: a valid DocuSign access token for this account.

Account Id
Optional. Used when the input account id is blank.
Allowed values: the account GUID, or empty.

base_url
Optional. The REST origin, including /restapi/v2.1. Default https://demo.docusign.net/restapi/v2.1.
Allowed values: the demo origin, or the production origin https:// and your site .docusign.net/restapi/v2.1. Use the base URI DocuSign returns for the account. Do not point a production token at the demo host.

Envelope Id
Optional. A stored alias of envelopeId.
Allowed values: an envelope GUID, or empty.

Template Id
Optional. A stored alias of templateId.
Allowed values: a template GUID, or empty.

Template Roles
Optional. A stored alias of templateRoles. The setting type is an object.
Allowed values: the role entries, or an empty object.

Voided Reason
Optional. A stored alias of voidedReason.
Allowed values: text, or empty.

Timeout Seconds
Optional. How long to wait for connect and read. Default 60.
Allowed values: a number of seconds.

Webhook Key
Optional. Required when operation is listen. Routes the inbound Connect call to this node.
Allowed values: a webhook key from the engine.

Connect HMAC Key
Optional. Required when operation is listen if the Connect configuration signs the message. Never log it.
Allowed values: the HMAC key from DocuSign Connect.

When the call fails
Success sets status to ok. A document download can also fill file. A failure raises an error the workflow can catch, and the token is removed from the message.

INVALID_INPUT means the account id, template id, envelope id, document id, or void reason is missing, or status is not a value that call accepts.

AUTH_FAILED means the token was rejected, it is for the wrong host, or the account id is not on that token.

RATE_LIMITED means DocuSign asked you to slow down.

A name that starts with HTTP_ and a status number means DocuSign returned an error status. Read http_status. A demo token against a production base URL fails even when the GUID looks right.

REQUEST_FAILED means the call did not finish, such as a timeout. A large download may need a higher Timeout Seconds.
