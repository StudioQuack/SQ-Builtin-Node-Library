PANDADOC

What this node is for
This node creates a PandaDoc document from a template or from a file address, sends it, reads it, lists documents and templates, downloads it, deletes it, and creates a signing session. You are the sender. Templates are this same node. There is not a second template node.

How it works
Calls go to https://api.pandadoc.com/public/v1. The API key is sent as Authorization with the prefix API-Key and a space. PandaDoc also allows an OAuth token. This node sends the API key with that prefix.

Create from a template is POST /documents. The create guide requires the template UUID and the recipients, and this node also requires the name. The response status is document.uploaded. The document is not ready until the status is document.draft. If you send or download it before that, PandaDoc returns 404 document not found. Read the document and wait for document.draft.

Create from a file address is also POST /documents, with the name and the url of a PDF or DOCX. Send is POST /documents/ and the id /send. Get is GET /documents/ and the id. List is GET /documents. Download is GET /documents/ and the id /download. The file can come back on the file field. Delete is DELETE on the document. Template list is GET /templates. A session is POST /documents/ and the id /session.

If you choose listen, the node does not call PandaDoc. It waits for an inbound webhook. Set Webhook Key. The input port is not used in that mode.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required for the HTTP calls. Send one object. Do not put the API key on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: document_create_from_template, document_create_from_file, document_send, document_get, document_list, document_download, document_delete, template_list, session_create, listen.

name
The document name, or the name used when creating from a file or from HTML-style naming on other calls. Optional on the port. Required for document_create_from_template and document_create_from_file.
Allowed values: text.

template_uuid
The template to copy. Optional on the port. Required for document_create_from_template.
Allowed values: the template UUID. You can copy it from the template address in PandaDoc.

recipients
Who receives the document. Optional on the port. Required for document_create_from_template. Also sent on document_create_from_file. The port type is an object. The create guide shows a list of people, and each person has email, first_name, last_name, and role. This node types the field as an object, so send the recipient data in the shape this port accepts.
Allowed values: an object. Include the signer email and the template role.

tokens
Values that replace template variables. Optional. Sent on document_create_from_template.
Allowed values: a list. Each item has name and value, such as name Client.Name and value Ada.

fields
Field values to merge. Optional. Sent on document_create_from_template.
Allowed values: an object. Each field name maps to an object with a value.

metadata
Your own keys stored on the document. Optional. Sent on document_create_from_template.
Allowed values: an object.

folder_uuid
The folder to put the document in. Optional. Sent on document_create_from_template.
Allowed values: a folder UUID, or empty.

tags
Tags on the new document. Optional. Sent on document_create_from_template.
Allowed values: a list of text.

pricing_tables
Pricing table sections to fill. Optional. Sent on document_create_from_template.
Allowed values: a list. PandaDoc uses this for rows, taxes, and fees on a pricing table.

url
The address of the PDF or DOCX. Optional on the port. Required for document_create_from_file.
Allowed values: an address PandaDoc can fetch.

parse_form_fields
Whether to read PDF form fields from that file. Optional. Sent on document_create_from_file. Default false.
Allowed values: true or false.

message
The email body. Optional. Sent on document_send.
Allowed values: text.

sender
Who the document is sent as. Optional. Sent on document_send.
Allowed values: an object with the email of a workspace member.

id
The document id. Optional on the port. Required for document_send, document_get, document_download, document_delete, and session_create.
Allowed values: the document id returned by create.

silent
Whether to send without emailing the recipients. Optional. Sent on document_send.
Allowed values: true or false.

subject
The email subject. Optional. Sent on document_send.
Allowed values: text.

count
How many rows to return. Optional. Sent on document_list and template_list.
Allowed values: a number.

page
Which page to return. Optional. Sent on document_list and template_list.
Allowed values: a number.

q
A search string for the document list. Optional. Sent on document_list.
Allowed values: text. Leave it empty to skip the search.

recipient
Who the signing session is for. Optional on the port. Required for session_create.
Allowed values: the recipient email or id the session call expects. The port type is text.

lifetime
How long the session lasts. Optional. Sent on session_create. The port type is text.
Allowed values: the lifetime value PandaDoc accepts for a session.

Output port: output
You receive this object when the call succeeds. A webhook event uses the same object. Secrets are never included.

status
Whether the call succeeded. This field is required on the port.
Allowed values: the exact word ok. This is the node status, not the PandaDoc document status. The document status is inside data, and it moves from document.uploaded to document.draft.

http_status
The status code from PandaDoc.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body, or the webhook event. Documents contain recipient email addresses. Do not write those values to a log.
Allowed values: an object.

file
The downloaded PDF, when the call returns a file. Optional.
Allowed values: a file reference. The bytes are not stored inline in this field.

Settings

Operation
Required. The call used when input operation is blank. Default document_create_from_template.
Allowed values: document_create_from_template, document_create_from_file, document_send, document_get, document_list, document_download, document_delete, template_list, session_create, listen.

Api Key
Required. Sent as Authorization API-Key. Never log it.
Allowed values: the API key from PandaDoc.

Timeout Seconds
Optional. How long to wait for connect and read. Default 60.
Allowed values: a number of seconds. Create returns before the document is draft, so a short timeout is not the wait for draft. Poll document_get.

Webhook Key
Optional. Required when operation is listen. Routes the inbound webhook to this node.
Allowed values: a webhook key from the engine.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the key is removed from the message.

INVALID_INPUT means name, template_uuid, or recipients is missing on a template create, name or url is missing on a file create, id is missing on send, get, download, delete, or session, or recipient is missing on a session.

AUTH_FAILED means the API key was rejected.

RATE_LIMITED means PandaDoc asked you to slow down. Limits depend on the action.

A name that starts with HTTP_ and a status number means PandaDoc returned an error status. 404 just after create usually means the document is not document.draft yet. 403 with forbidden_error on a status check can mean the account is over its usage credits and the document was not created.

REQUEST_FAILED means the call did not finish, such as a timeout, or the file address could not be fetched.
