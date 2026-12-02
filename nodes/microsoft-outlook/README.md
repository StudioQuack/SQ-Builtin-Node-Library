MICROSOFT OUTLOOK

What this node is for

Use Microsoft Outlook for Microsoft Graph v1.0 mail/calendar/contacts. Microsoft Outlook via the
official Microsoft Graph v1.0 mail/calendar/contacts.

How it works

Base https://graph.microsoft.com/v1.0. Graph v1.0 only (no beta). The node sends access_token on
the Authorization header, using the prefix Bearer. Calls go to https://graph.microsoft.com/v1.0.
Choose the operation in settings, or send operation on the input to override it for one run.
Fill the fields that operation needs. Secrets stay in settings. Do not put them on the input.
The listen operation is different. The node waits for the vendor to call in, and that callback
starts the workflow. Set the webhook key for that mode.

Operations

send-message
The call is POST /me/sendMail. This operation does not mark an extra required field beyond the
credential and the operation name. Body fields: message, saveToSentItems, subject, body,
toRecipients, ccRecipients, bccRecipients.

reply-message
The call is POST /me/messages/{id}/reply. Required on this operation: id. Body fields: comment,
message.

get-message
The call is GET /me/messages/{id}. Required on this operation: id.

list-messages
The call is GET /me/messages. This operation does not mark an extra required field beyond the
credential and the operation name. Query fields: $top, $filter, $select, $skip.

update-message
The call is PATCH /me/messages/{id}. Required on this operation: id. Body fields: subject, body,
isRead, categories.

delete-message
The call is DELETE /me/messages/{id}. Required on this operation: id.

move-message
The call is POST /me/messages/{id}/move. Required on this operation: id, destinationId. Body
fields: destinationId.

create-draft
The call is POST /me/messages. This operation does not mark an extra required field beyond the
credential and the operation name. Body fields: subject, body, toRecipients, ccRecipients,
bccRecipients.

send-draft
The call is POST /me/messages/{id}/send. Required on this operation: id.

get-draft
The call is GET /me/messages/{id}. Required on this operation: id.

update-draft
The call is PATCH /me/messages/{id}. Required on this operation: id. Body fields: subject, body,
toRecipients, ccRecipients, bccRecipients.

delete-draft
The call is DELETE /me/messages/{id}. Required on this operation: id.

add-attachment
The call is POST /me/messages/{id}/attachments. Required on this operation: id, name. Body
fields: name, contentType, contentBytes, @odata.type.

get-attachment
The call is GET /me/messages/{id}/attachments/{attachment_id}. Required on this operation: id,
attachment_id.

list-attachments
The call is GET /me/messages/{id}/attachments. Required on this operation: id.

download-attachment
The call is GET /me/messages/{id}/attachments/{attachment_id}/$value. Required on this
operation: id, attachment_id.

create-folder
The call is POST /me/mailFolders. Required on this operation: displayName. Body fields:
displayName.

get-folder
The call is GET /me/mailFolders/{id}. Required on this operation: id.

list-folders
The call is GET /me/mailFolders. This operation does not mark an extra required field beyond the
credential and the operation name.

update-folder
The call is PATCH /me/mailFolders/{id}. Required on this operation: id. Body fields:
displayName.

delete-folder
The call is DELETE /me/mailFolders/{id}. Required on this operation: id.

create-calendar
The call is POST /me/calendars. Required on this operation: name. Body fields: name.

get-calendar
The call is GET /me/calendars/{id}. Required on this operation: id.

list-calendars
The call is GET /me/calendars. This operation does not mark an extra required field beyond the
credential and the operation name.

update-calendar
The call is PATCH /me/calendars/{id}. Required on this operation: id. Body fields: name.

delete-calendar
The call is DELETE /me/calendars/{id}. Required on this operation: id.

create-contact
The call is POST /me/contacts. This operation does not mark an extra required field beyond the
credential and the operation name. Body fields: givenName, surname, emailAddresses.

get-contact
The call is GET /me/contacts/{id}. Required on this operation: id.

list-contacts
The call is GET /me/contacts. This operation does not mark an extra required field beyond the
credential and the operation name.

update-contact
The call is PATCH /me/contacts/{id}. Required on this operation: id. Body fields: givenName,
surname, emailAddresses.

delete-contact
The call is DELETE /me/contacts/{id}. Required on this operation: id.

send-and-wait
This operation waits for an inbound webhook. It does not send an outbound request. Put the
webhook key in settings so the callback is routed to this node. The input port is not what
starts the run.

listen
This operation waits for an inbound webhook. It does not send an outbound request. Put the
webhook key in settings so the callback is routed to this node. The input port is not what
starts the run.

Input port: input

This port is required. Send one object. One Microsoft Outlook operation. Set operation plus the
fields that operation needs. Do not put secrets on this port. File payloads are type file.
Example: {"operation":"send-message"}.

operation
Which official call to run. Accepted values: send-message or reply-message or get-message or
list-messages or update-message or delete-message or move-message or create-draft or send-draft
or get-draft or update-draft or delete-draft or add-attachment or get-attachment or
list-attachments or download-attachment or create-folder or get-folder or list-folders or
update-folder or delete-folder or create-calendar or get-calendar or list-calendars or
update-calendar or delete-calendar or create-contact or get-contact or list-contacts or
update-contact or delete-contact or send-and-wait or listen. listen (:listen role) is configured
on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas input
port); send-and-wait (:send_and_wait role) sends the outbound message and waits on
correlationKey for the matching inbound webhook reply. Example: first verb.
Required. Text. The stored default is send-message.
Allowed values: send-message or reply-message or get-message or list-messages or update-message
or delete-message or move-message or create-draft or send-draft or get-draft or update-draft or
delete-draft or add-attachment or get-attachment or list-attachments or download-attachment or
create-folder or get-folder or list-folders or update-folder or delete-folder or create-calendar
or get-calendar or list-calendars or update-calendar or delete-calendar or create-contact or
get-contact or list-contacts or update-contact or delete-contact or send-and-wait or listen.

id
Graph resource id (message, folder, calendar, contact). operation input. Omit when unused.
Optional. Text.
Allowed values: text, as described above.

attachment_id
Attachment id for get/download-attachment. operation input. Omit when unused.
Optional. Text.
Allowed values: text, as described above.

destinationId
Destination mailFolder id for move-message. operation input. Omit when unused.
Optional. Text.
Allowed values: text, as described above.

displayName
Folder display name. operation input. Omit when unused.
Optional. Text.
Allowed values: text, as described above.

name
Calendar name or attachment name. operation input. Omit when unused.
Optional. Text.
Allowed values: text, as described above.

subject
Message subject for send-message (sent as message.subject), create-draft, update-draft,
update-message. Example: Meet for lunch?
Optional. Text.
Allowed values: text, as described above.

message
Full Graph Message object for send-message / reply-message. Escape hatch: on send-message the
subject, body, toRecipients, ccRecipients and bccRecipients fields are merged into it. Example:
{"subject":"Hi","body":{"contentType":"Text","content":"Hello"},"toRecipients":[{"emailAddress":{"address":"ada@example.com"}}]}.
Optional. An object.
Allowed values: an object, as described above.

saveToSentItems
send-message only. Save a copy in Sent Items. Official default true. Example: false.
Optional. Yes or no. The stored default is true.
Allowed values: yes or no, as described above.

comment
Reply comment (plain text) for reply-message. Graph comment field. Example: Thanks, agreed.
Optional. Text.
Allowed values: text, as described above.

body
Graph itemBody {contentType, content} (contentType Accepted values: Text or HTML) for
send-message (sent as message.body), update-message, create-draft, update-draft. Example:
{"contentType":"HTML","content":"pHi"}.
Optional. An object.
Allowed values: Text or HTML) for send-message (sent as message.

isRead
update-message only. Mark the message read/unread. Example: true.
Optional. Yes or no. The stored default is false.
Allowed values: yes or no, as described above.

categories
update-message category strings. Example: ["Blue category"].
Optional. A list.
Allowed values: a list, as described above.

toRecipients
Graph Recipient list for send-message (sent as message.toRecipients; at least one recipient
needed), create-draft, update-draft. Example: [{"emailAddress":{"address":"ada@example.com"}}].
Optional. A list.
Allowed values: a list, as described above.

ccRecipients
Cc Recipient list for send-message, create-draft, update-draft. Same shape as toRecipients.
Optional. A list.
Allowed values: a list, as described above.

bccRecipients
Bcc Recipient list for send-message, create-draft, update-draft. Same shape as toRecipients.
Optional. A list.
Allowed values: a list, as described above.

contentType
add-attachment MIME type, and optional Graph itemBody.contentType when included inside
message/body. EXACT for mail: Text or HTML. Example: HTML.
Optional. Text.
Allowed values: text, as described above.

contentBytes
Request-body parameter contentBytes for operation: add-attachment.
Optional. Text.
Allowed values: text, as described above.

@odata.type
Request-body parameter @odata.type for operation: add-attachment.
Optional. Text.
Allowed values: text, as described above.

givenName
Request-body parameter givenName for operations: create-contact, update-contact.
Optional. Text.
Allowed values: text, as described above.

surname
Request-body parameter surname for operations: create-contact, update-contact.
Optional. Text.
Allowed values: text, as described above.

emailAddresses
Request-body parameter emailAddresses for operations: create-contact, update-contact.
Optional. Text.
Allowed values: text, as described above.

$top
Query-string parameter $top for operation: list-messages.
Optional. Text.
Allowed values: text, as described above.

$filter
Query-string parameter $filter for operation: list-messages.
Optional. Text.
Allowed values: text, as described above.

$select
Query-string parameter $select for operation: list-messages.
Optional. Text.
Allowed values: text, as described above.

$skip
Query-string parameter $skip for operation: list-messages.
Optional. Text.
Allowed values: text, as described above.

Output port: output

You receive one object on this port. Result object. Success: {status:'ok', http_status, data}.
Inbound webhook events (:listen) and matched webhook replies (:send_and_wait) emit normalized
event data on output. Secrets never appear. A failed call raises an error the workflow can catch
on an error boundary.

status
Present on HTTP success. Accepted values: ok.
Optional. Text.
Allowed values: ok.

http_status
Upstream HTTP status. Example: 200.
Optional. A number.
Allowed values: a number, as described above.

data
Parsed JSON body from the provider, or raw text if not JSON. Never contains secrets.
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. Default operation when input omits operation. Accepted values:
send-message, reply-message, get-message, list-messages, update-message, delete-message,
move-message, create-draft, send-draft, get-draft, update-draft, delete-draft, add-attachment,
get-attachment, list-attachments, download-attachment, create-folder, get-folder, list-folders,
update-folder, delete-folder, create-calendar, get-calendar, list-calendars, update-calendar,
delete-calendar, create-contact, get-contact, list-contacts, update-contact, delete-contact,
send-and-wait, listen. Selecting listen (:listen role) reveals webhook_key (the webhook key) and
provider verification fields (client_state), blocks the canvas input port, and starts the
workflow when a webhook arrives or Activity MESSAGE Boundary Event; selecting send-and-wait
(:send_and_wait role) reveals the same webhook fields, sends the outbound message, and waits on
correlationKey for the matching inbound webhook reply.
Required. A choice. The stored default is send-message.
Allowed values: send-message (Send Message), reply-message (Reply Message), get-message (Get
Message), list-messages (List Messages), update-message (Update Message), delete-message (Delete
Message), move-message (Move Message), create-draft (Create Draft), send-draft (Send Draft),
get-draft (Get Draft), update-draft (Update Draft), delete-draft (Delete Draft), add-attachment
(Add Attachment), get-attachment (Get Attachment), list-attachments (List Attachments),
download-attachment (Download Attachment), create-folder (Create Folder), get-folder (Get
Folder), list-folders (List Folders), update-folder (Update Folder), delete-folder (Delete
Folder), create-calendar (Create Calendar), get-calendar (Get Calendar), list-calendars (List
Calendars), update-calendar (Update Calendar), delete-calendar (Delete Calendar), create-contact
(Create Contact), get-contact (Get Contact), list-contacts (List Contacts), update-contact
(Update Contact), delete-contact (Delete Contact), send-and-wait (Send & Wait:send_and_wait),
listen (Listen (Incoming)).

Graph access token
The stored name is access_token. Microsoft Graph delegated or app-only access token. Header
Authorization: Bearer. Scopes Mail.ReadWrite Mail.Send Calendars.ReadWrite Contacts.ReadWrite as
needed. a secret stored on the node. Never log. Never put on input.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Timeout (seconds)
The stored name is timeout_seconds. Connect+read timeout for each official HTTPS call. Positive
integer. Default 25. 0/blank becomes 25.
Optional. A number. The stored default is 25.
Allowed values: a number, as described above.

Webhook Key
The stored name is webhook_key. Engine Webhook API Key binding (the webhook key) routing inbound
HTTP webhooks to this node.
Optional. A webhook key.
Allowed values: a webhook key, as described above.
The form shows this when the operation is send-and-wait, listen. Use this when the operation is
a listen operation. It routes the inbound call to this node.

Graph Client State
The stored name is client_state. Microsoft Graph subscription clientState verified against
inbound value[].clientState. Never logged.
Optional. A secret.
Allowed values: a secret, as described above.
The form shows this when the operation is send-and-wait, listen. This is a secret. Keep it in
settings. Do not send it on the input, and do not expect it in the output.

When the call fails

On success, status is ok. data is the payload when the operation returns one. http_status is
present when the call used HTTP, and it is absent for work that stays inside the workflow. A
failed call raises an error the workflow can catch on an error boundary. Look for INVALID_INPUT
when a required field is missing or a value is not allowed, AUTH_FAILED when the credential was
rejected, RATE_LIMITED when the service is throttling, HTTP_ followed by the status when the
service returned an error status, REQUEST_FAILED when the call could not be completed. The error
does not include secrets. Check the operation, the required fields for that operation, the
credential, and the identifiers the call needs, such as an id or a host. If the service returns
a message inside data, read that message before you retry. If the status is unauthorized or
forbidden, replace the credential in settings. Do not paste it into the input.
