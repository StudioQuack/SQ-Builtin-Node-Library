MICROSOFT OUTLOOK

What this node is for
Microsoft Outlook via the official Microsoft Graph v1.0 mail/calendar/contacts. Base
https://graph.microsoft.com/v1.0.

How it works
Docs: https://learn.microsoft.com/en-us/graph/api/user-sendmail?view=graph-rest-1.0 and
https://learn.microsoft.com/en-us/graph/api/resources/mail-api-overview. Graph v1.0 only
(no beta). All paths use /me (delegated, a signed-in user). App-only /
client-credentials MUST call /users/{id, userPrincipalName}/... instead of /me (/me
returns 400 'only valid with delegated authentication'). This node does not swap the
path. Mailbox data is personal data. Admin consent for app-only Mail.Send. this node
(api_spec.json). OUTPUT is {status,http_status,data}. Attachments use type file
(ref-id). Inbound webhooks: selecting the :listen operation (listen) via webhook_key
($webhookKeyRef) + provider signing/verification secret (client_state) blocks the canvas
INPUT port and compiles as a webhook-triggered Message Start (or binds to any Activity's
MESSAGE Boundary Event); selecting the :send_and_wait operation (send-and-wait) performs
the outbound send and waits on correlationKey for the matching inbound webhook reply.
The usual host is https://graph.microsoft.com/v1.0. The access_token setting is sent in
the Authorization header as a bearer token. If timeout_seconds is empty, the call waits
25 seconds. Each operation does one call. The public Graph sendMail method is POST
/me/sendMail with a bearer token. This node uses that call for send, and the other mail
operations listed here.

send-message
Sends POST https://graph.microsoft.com/v1.0/me/sendMail. This call has no required input
fields of its own.

reply-message
Sends POST https://graph.microsoft.com/v1.0/me/messages/{id}/reply. This call needs id.

get-message
Sends GET https://graph.microsoft.com/v1.0/me/messages/{id}. This call needs id.

list-messages
Sends GET https://graph.microsoft.com/v1.0/me/messages. This call has no required input
fields of its own.

update-message
Sends PATCH https://graph.microsoft.com/v1.0/me/messages/{id}. This call needs id.

delete-message
Sends DELETE https://graph.microsoft.com/v1.0/me/messages/{id}. This call needs id.

move-message
Sends POST https://graph.microsoft.com/v1.0/me/messages/{id}/move. This call needs id,
destinationId.

create-draft
Sends POST https://graph.microsoft.com/v1.0/me/messages. This call has no required input
fields of its own.

send-draft
Sends POST https://graph.microsoft.com/v1.0/me/messages/{id}/send. This call needs id.

get-draft
Sends GET https://graph.microsoft.com/v1.0/me/messages/{id}. This call needs id.

update-draft
Sends PATCH https://graph.microsoft.com/v1.0/me/messages/{id}. This call needs id.

delete-draft
Sends DELETE https://graph.microsoft.com/v1.0/me/messages/{id}. This call needs id.

add-attachment
Sends POST https://graph.microsoft.com/v1.0/me/messages/{id}/attachments. This call
needs id, name.

get-attachment
Sends GET https://graph.microsoft.com/v1.0/me/messages/{id}/attachments/{attachment_id}.
This call needs id, attachment_id.

list-attachments
Sends GET https://graph.microsoft.com/v1.0/me/messages/{id}/attachments. This call needs
id.

download-attachment
Sends GET
https://graph.microsoft.com/v1.0/me/messages/{id}/attachments/{attachment_id}/$value.
This call needs id, attachment_id.

create-folder
Sends POST https://graph.microsoft.com/v1.0/me/mailFolders. This call needs displayName.

get-folder
Sends GET https://graph.microsoft.com/v1.0/me/mailFolders/{id}. This call needs id.

list-folders
Sends GET https://graph.microsoft.com/v1.0/me/mailFolders. This call has no required
input fields of its own.

update-folder
Sends PATCH https://graph.microsoft.com/v1.0/me/mailFolders/{id}. This call needs id.

delete-folder
Sends DELETE https://graph.microsoft.com/v1.0/me/mailFolders/{id}. This call needs id.

create-calendar
Sends POST https://graph.microsoft.com/v1.0/me/calendars. This call needs name.

get-calendar
Sends GET https://graph.microsoft.com/v1.0/me/calendars/{id}. This call needs id.

list-calendars
Sends GET https://graph.microsoft.com/v1.0/me/calendars. This call has no required input
fields of its own.

update-calendar
Sends PATCH https://graph.microsoft.com/v1.0/me/calendars/{id}. This call needs id.

delete-calendar
Sends DELETE https://graph.microsoft.com/v1.0/me/calendars/{id}. This call needs id.

create-contact
Sends POST https://graph.microsoft.com/v1.0/me/contacts. This call has no required input
fields of its own.

get-contact
Sends GET https://graph.microsoft.com/v1.0/me/contacts/{id}. This call needs id.

list-contacts
Sends GET https://graph.microsoft.com/v1.0/me/contacts. This call has no required input
fields of its own.

update-contact
Sends PATCH https://graph.microsoft.com/v1.0/me/contacts/{id}. This call needs id.

delete-contact
Sends DELETE https://graph.microsoft.com/v1.0/me/contacts/{id}. This call needs id.

send-and-wait
send-and-wait waits for an inbound event. It does not send an outbound HTTP call. Use it
when the workflow should start or resume from that event.

listen
listen waits for an inbound event. It does not send an outbound HTTP call. Use it when
the workflow should start or resume from that event.

Input port: input
This port is required. One Microsoft Outlook operation. Set operation plus the fields
that operation needs. Do not put secrets on this port. File payloads are type file.
Example: {"operation":"send-message"}.

operation
Which official call to run. EXACT values: send-message, reply-message, get-message,
list-messages, update-message, delete-message, move-message, create-draft, send-draft,
get-draft, update-draft, delete-draft, add-attachment, get-attachment, list-attachments,
download-attachment, create-folder, get-folder, list-folders, update-folder,
delete-folder, create-calendar, get-calendar, list-calendars, update-calendar,
delete-calendar, create-contact, get-contact, list-contacts, update-contact,
delete-contact, send-and-wait, listen. listen (:listen role) is configured on the node
via webhook_key ($webhookKeyRef) for inbound webhooks (blocks the canvas INPUT port);
send-and-wait (:send_and_wait role) sends the outbound message and waits on
correlationKey for the matching inbound webhook reply. Example: first verb.
This field is required. The default is send-message.
Allowed values: any text.

id
Graph resource id (message, folder, calendar, contact). Purpose: operation input. Omit
when unused.
This field is optional.
Allowed values: any text.

attachment_id
Attachment id for get/download-attachment. Purpose: operation input. Omit when unused.
This field is optional.
Allowed values: any text.

destinationId
Destination mailFolder id for move-message. Purpose: operation input. Omit when unused.
This field is optional.
Allowed values: any text.

displayName
Folder display name. Purpose: operation input. Omit when unused.
This field is optional.
Allowed values: any text.

name
Calendar name or attachment name. Purpose: operation input. Omit when unused.
This field is optional.
Allowed values: any text.

subject
Message subject for send-message (sent as message.subject), create-draft, update-draft,
update-message. Example: Meet for lunch?
This field is optional.
Allowed values: any text.

message
Full Graph Message object for send-message / reply-message. Escape hatch: on
send-message the subject, body, toRecipients, ccRecipients and bccRecipients fields are
merged into it. Example:
{"subject":"Hi","body":{"contentType":"Text","content":"Hello"},"toRecipients":[{"emailAddress":{"address":"ada@example.com"}}]}.
This field is optional. The default is an empty object.
Allowed values: an object.

saveToSentItems
send-message only. Save a copy in Sent Items. Official default true. Example: false.
This field is optional. The default is true.
Allowed values: yes or no.

comment
Reply comment (plain text) for reply-message. Graph comment field. Example: Thanks,
agreed.
This field is optional.
Allowed values: any text.

body
Graph itemBody {contentType, content} (contentType EXACT: Text, HTML) for send-message
(sent as message.body), update-message, create-draft, update-draft. Example:
{"contentType":"HTML","content":"<p>Hi</p>"}.
This field is optional. The default is an empty object.
Allowed values: an object.

isRead
update-message only. Mark the message read/unread. Example: true.
This field is optional. The default is false.
Allowed values: yes or no.

categories
update-message category strings. Example: ["Blue category"].
This field is optional. The default is an empty list.
Allowed values: a list.

toRecipients
Graph Recipient list for send-message (sent as message.toRecipients; at least one
recipient needed), create-draft, update-draft. Example:
[{"emailAddress":{"address":"ada@example.com"}}].
This field is optional. The default is an empty list.
Allowed values: a list.

ccRecipients
Cc Recipient list for send-message, create-draft, update-draft. Same shape as
toRecipients.
This field is optional. The default is an empty list.
Allowed values: a list.

bccRecipients
Bcc Recipient list for send-message, create-draft, update-draft. Same shape as
toRecipients.
This field is optional. The default is an empty list.
Allowed values: a list.

contentType
add-attachment MIME type, and optional Graph itemBody.contentType when included inside
message/body. EXACT for mail: Text, HTML. Example: HTML.
This field is optional.
Allowed values: any text.

contentBytes
Request-body parameter contentBytes for operation: add-attachment.
This field is optional.
Allowed values: any text.

@odata.type
Request-body parameter @odata.type for operation: add-attachment.
This field is optional.
Allowed values: any text.

givenName
Request-body parameter givenName for operations: create-contact, update-contact.
This field is optional.
Allowed values: any text.

surname
Request-body parameter surname for operations: create-contact, update-contact.
This field is optional.
Allowed values: any text.

emailAddresses
Request-body parameter emailAddresses for operations: create-contact, update-contact.
This field is optional.
Allowed values: any text.

$top
Query-string parameter $top for operation: list-messages.
This field is optional.
Allowed values: any text.

$filter
Query-string parameter $filter for operation: list-messages.
This field is optional.
Allowed values: any text.

$select
Query-string parameter $select for operation: list-messages.
This field is optional.
Allowed values: any text.

$skip
Query-string parameter $skip for operation: list-messages.
This field is optional.
Allowed values: any text.

Output port: output
This port is required. Result object. Success: {status:'ok', http_status, data}. Inbound
webhook events (:listen) and matched webhook replies (:send_and_wait) emit normalized
event data on output. Secrets never appear. Errors raise a BPMN error for the error
boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_status, REQUEST_FAILED);
secrets are redacted.

status
Present on HTTP success. EXACT: ok.
This field is optional.
Allowed values: any text.

http_status
Upstream HTTP status. Example: 200.
This field is optional. The default is 0.
Allowed values: a number.

data
Parsed JSON body from the provider, or raw text if not JSON. Never contains secrets.
This field is optional. The default is an empty object.
Allowed values: an object.

Settings

Operation
Default operation when INPUT omits operation. EXACT: send-message, reply-message,
get-message, list-messages, update-message, delete-message, move-message, create-draft,
send-draft, get-draft, update-draft, delete-draft, add-attachment, get-attachment,
list-attachments, download-attachment, create-folder, get-folder, list-folders,
update-folder, delete-folder, create-calendar, get-calendar, list-calendars,
update-calendar, delete-calendar, create-contact, get-contact, list-contacts,
update-contact, delete-contact, send-and-wait, listen. Selecting listen (:listen role)
reveals webhook_key ($webhookKeyRef) and provider verification fields (client_state),
blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or
Activity MESSAGE Boundary Event; selecting send-and-wait (:send_and_wait role) reveals
the same webhook fields, sends the outbound message, and waits on correlationKey for the
matching inbound webhook reply.
This setting is required. The default is send-message.
Allowed values: send-message (Send Message), reply-message (Reply Message), get-message
(Get Message), list-messages (List Messages), update-message (Update Message),
delete-message (Delete Message), move-message (Move Message), create-draft (Create
Draft), send-draft (Send Draft), get-draft (Get Draft), update-draft (Update Draft),
delete-draft (Delete Draft), add-attachment (Add Attachment), get-attachment (Get
Attachment), list-attachments (List Attachments), download-attachment (Download
Attachment), create-folder (Create Folder), get-folder (Get Folder), list-folders (List
Folders), update-folder (Update Folder), delete-folder (Delete Folder), create-calendar
(Create Calendar), get-calendar (Get Calendar), list-calendars (List Calendars),
update-calendar (Update Calendar), delete-calendar (Delete Calendar), create-contact
(Create Contact), get-contact (Get Contact), list-contacts (List Contacts),
update-contact (Update Contact), delete-contact (Delete Contact), send-and-wait (Send &
Wait), or listen (Listen (Incoming)), which waits for an inbound event.

Graph access token
Stored name: access_token. Microsoft Graph delegated or app-only access token. Header
Authorization: Bearer. Scopes Mail.ReadWrite Mail.Send Calendars.ReadWrite
Contacts.ReadWrite as needed. StudioQuack secret. Never log. Never put on INPUT.
This setting is required.
Allowed values: a secret value.

Timeout (seconds)
Stored name: timeout_seconds. Connect+read timeout for each official HTTPS call.
Positive integer. Default 25. 0/blank → 25.
This setting is optional. The default is 25.
Allowed values: a number.

Webhook Key
Stored name: webhook_key. Engine Webhook API Key binding ($webhookKeyRef) routing
inbound HTTP webhooks to this node. Keep it as a secret. Do not put it on the input.
This setting is optional.
Allowed values: a webhook key from this product.

Graph Client State
Stored name: client_state. Microsoft Graph subscription clientState verified against
inbound value[any].clientState. Never logged. Keep it as a secret. Do not put it on the
input.
This setting is optional.
Allowed values: a secret value.

When the call fails
When the call fails, read the output and the run error. A success includes status. The
vendor body is in data when the call succeeds. Check every required setting, every
required input field, the host, and the credential. A rate limit or an HTTP error from
the vendor stops the call. The error text should not contain the secret.
