GMAIL

What this node is for
Gmail via the official Google Gmail API v1. Base https://gmail.googleapis.com/gmail/v1.

How it works
Docs: https://developers.google.com/gmail/api/reference/rest. Restricted Gmail scopes
need Google CASA/verification. Never log message bodies. Receives users.watch
notifications via Cloud Pub/Sub HTTP push. Cross-ref none. this node (api_spec.json).
OUTPUT is {status,http_status,data} or {error}. Attachments belong inside raw (URL-safe
base64 RFC 2822); this node does not send a separate file. Inbound webhooks: selecting
the :listen operation (listen) via webhook_key ($webhookKeyRef) + provider
signing/verification config (webhook_secret, webhook_header_name) blocks the canvas
INPUT port and compiles as a webhook-triggered Message Start (or binds to any Activity's
MESSAGE Boundary Event). The usual host is https://gmail.googleapis.com/gmail/v1. The
access_token setting is sent in the Authorization header as a bearer token. If
timeout_seconds is empty, the call waits 25 seconds. Each operation does one call. The
public Gmail send method also has an upload address. This node calls POST
/users/{user_id}/messages/send on https://gmail.googleapis.com/gmail/v1.

send-message
Sends POST https://gmail.googleapis.com/gmail/v1/users/{user_id}/messages/send. This
call needs raw.

reply-message
Sends POST https://gmail.googleapis.com/gmail/v1/users/{user_id}/messages/send. This
call needs raw, threadId.

get-message
Sends GET https://gmail.googleapis.com/gmail/v1/users/{user_id}/messages/{id}. This call
needs id.

list-messages
Sends GET https://gmail.googleapis.com/gmail/v1/users/{user_id}/messages. This call has
no required input fields of its own.

delete-message
Sends DELETE https://gmail.googleapis.com/gmail/v1/users/{user_id}/messages/{id}. This
call needs id.

mark-read
Sends POST https://gmail.googleapis.com/gmail/v1/users/{user_id}/messages/{id}/modify.
This call needs id.

mark-unread
Sends POST https://gmail.googleapis.com/gmail/v1/users/{user_id}/messages/{id}/modify.
This call needs id.

add-label-message
Sends POST https://gmail.googleapis.com/gmail/v1/users/{user_id}/messages/{id}/modify.
This call needs id.

remove-label-message
Sends POST https://gmail.googleapis.com/gmail/v1/users/{user_id}/messages/{id}/modify.
This call needs id.

create-draft
Sends POST https://gmail.googleapis.com/gmail/v1/users/{user_id}/drafts. This call needs
raw.

get-draft
Sends GET https://gmail.googleapis.com/gmail/v1/users/{user_id}/drafts/{id}. This call
needs id.

list-drafts
Sends GET https://gmail.googleapis.com/gmail/v1/users/{user_id}/drafts. This call has no
required input fields of its own.

delete-draft
Sends DELETE https://gmail.googleapis.com/gmail/v1/users/{user_id}/drafts/{id}. This
call needs id.

create-label
Sends POST https://gmail.googleapis.com/gmail/v1/users/{user_id}/labels. This call needs
name.

get-label
Sends GET https://gmail.googleapis.com/gmail/v1/users/{user_id}/labels/{id}. This call
needs id.

list-labels
Sends GET https://gmail.googleapis.com/gmail/v1/users/{user_id}/labels. This call has no
required input fields of its own.

delete-label
Sends DELETE https://gmail.googleapis.com/gmail/v1/users/{user_id}/labels/{id}. This
call needs id.

get-thread
Sends GET https://gmail.googleapis.com/gmail/v1/users/{user_id}/threads/{id}. This call
needs id.

list-threads
Sends GET https://gmail.googleapis.com/gmail/v1/users/{user_id}/threads. This call has
no required input fields of its own.

reply-thread
Sends POST https://gmail.googleapis.com/gmail/v1/users/{user_id}/messages/send. This
call needs raw, threadId.

trash-thread
Sends POST https://gmail.googleapis.com/gmail/v1/users/{user_id}/threads/{id}/trash.
This call needs id.

untrash-thread
Sends POST https://gmail.googleapis.com/gmail/v1/users/{user_id}/threads/{id}/untrash.
This call needs id.

delete-thread
Sends DELETE https://gmail.googleapis.com/gmail/v1/users/{user_id}/threads/{id}. This
call needs id.

add-label-thread
Sends POST https://gmail.googleapis.com/gmail/v1/users/{user_id}/threads/{id}/modify.
This call needs id.

remove-label-thread
Sends POST https://gmail.googleapis.com/gmail/v1/users/{user_id}/threads/{id}/modify.
This call needs id.

listen
listen waits for an inbound event. It does not send an outbound HTTP call. Use it when
the workflow should start or resume from that event.

Input port: input
This port is required. One Gmail operation. Set operation plus the fields that operation
needs. Do not put secrets on this port. Example: {"operation":"send-message"}.

operation
Which official call to run. EXACT values: send-message, reply-message, get-message,
list-messages, delete-message, mark-read, mark-unread, add-label-message,
remove-label-message, create-draft, get-draft, list-drafts, delete-draft, create-label,
get-label, list-labels, delete-label, get-thread, list-threads, reply-thread,
trash-thread, untrash-thread, delete-thread, add-label-thread, remove-label-thread,
listen. listen (:listen role) is configured on the node via webhook_key ($webhookKeyRef)
for inbound webhooks (blocks the canvas INPUT port). Example: first verb.
This field is required. The default is send-message.
Allowed values: any text.

to
Recipients for send-message, reply-message, reply-thread and create-draft.
Comma-separated addresses. Example: ada@example.com, Bob <bob@example.com>. Required
unless raw is set.
This field is optional.
Allowed values: any text.

from
Sender address. Must be the account or a verified send-as alias; Gmail uses the account
address when empty. Example: Ada <ada@example.com>.
This field is optional.
Allowed values: any text.

cc
Cc recipients, comma-separated. Omit when unused.
This field is optional.
Allowed values: any text.

bcc
Bcc recipients, comma-separated. Omit when unused.
This field is optional.
Allowed values: any text.

reply_to
Reply-To address(es), comma-separated. Omit when unused.
This field is optional.
Allowed values: any text.

subject
Message subject. For replies keep the original subject (optionally prefixed with Re:) so
Gmail threads it.
This field is optional.
Allowed values: any text.

text
Plain-text body. When html is also set the message is multipart/alternative.
This field is optional.
Allowed values: any text.

html
HTML body. Omit for plain-text mail.
This field is optional.
Allowed values: any text.

in_reply_to
Message-ID header of the message being answered (reply-message / reply-thread), e.g.
<CAF...@mail.gmail.com>. Use with threadId so the reply stays in the thread.
This field is optional.
Allowed values: any text.

references
References header for replies: the Message-IDs of the thread, space-separated. Defaults
to in_reply_to when empty.
This field is optional.
Allowed values: any text.

attachments
Files to attach: list of StudioQuack file blocks {mime_type, source, data, name}. Up to
25.
This field is optional.
Allowed values: a list.

raw
Prebuilt RFC 2822 message as Gmail raw (URL-safe base64). Optional: when empty the node
builds it from
to/from/cc/bcc/reply_to/subject/text/html/in_reply_to/references/attachments. Sent as-is
when set.
This field is optional.
Allowed values: any text.

id
Gmail message, draft, label, or thread id for get/delete/modify. Purpose: operation
input. Omit when unused.
This field is optional.
Allowed values: any text.

threadId
Thread id for reply-message / reply-thread / create-draft. Purpose: operation input.
Omit when unused.
This field is optional.
Allowed values: any text.

q
Gmail search query for list-messages, list-threads, and list-drafts. Example:
from:ada@example.com is:unread. Purpose: operation input. Omit when unused.
This field is optional.
Allowed values: any text.

labelIds
Label id filter for list-messages and list-threads. Sent as one query value. Modify
operations use addLabelIds and removeLabelIds, not this field. Example: INBOX. Purpose:
operation input. Omit when unused.
This field is optional.
Allowed values: any text.

name
Label name for create-label. Purpose: operation input. Omit when unused.
This field is optional.
Allowed values: any text.

format
Gmail format: full, metadata, minimal, raw. Default full. Purpose: operation input. Omit
when unused.
This field is optional.
Allowed values: any text.

addLabelIds
Label ids to add. JSON array of strings. mark-unread uses ["UNREAD"]. add-label-message
and add-label-thread use this list. Example: ["UNREAD"]. Omit when unused.
This field is optional. The default is an empty list.
Allowed values: a list.

removeLabelIds
Label ids to remove. JSON array of strings. mark-read uses ["UNREAD"].
remove-label-message and remove-label-thread use this list. Example: ["UNREAD"]. Omit
when unused.
This field is optional. The default is an empty list.
Allowed values: a list.

maxResults
Page size for list-messages, list-threads, and list-drafts. Positive integer. Gmail caps
messages and threads at 500. Example: 20. Omit when unused.
This field is optional. The default is 0.
Allowed values: a number.

pageToken
nextPageToken from a previous list-messages, list-threads, or list-drafts response.
Example: 0123456789. Omit when unused.
This field is optional.
Allowed values: any text.

labelListVisibility
create-label only. EXACT: labelShow, labelShowIfUnread, labelHide. Example: labelShow.
Omit when unused.
This field is optional.
Allowed values: any text.

messageListVisibility
create-label only. EXACT: show, hide. Example: show. Omit when unused.
This field is optional.
Allowed values: any text.

Output port: output
This port is required. Result object. Success: {status:'ok', http_status, data}. Inbound
webhook events (:listen) emit normalized event data on output. Secrets never appear.
Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED,
RATE_LIMITED, HTTP_status, REQUEST_FAILED); secrets are redacted.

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
get-message, list-messages, delete-message, mark-read, mark-unread, add-label-message,
remove-label-message, create-draft, get-draft, list-drafts, delete-draft, create-label,
get-label, list-labels, delete-label, get-thread, list-threads, reply-thread,
trash-thread, untrash-thread, delete-thread, add-label-thread, remove-label-thread,
listen. Selecting listen (:listen role) reveals webhook_key ($webhookKeyRef) and
provider verification fields (webhook_secret, webhook_header_name), blocks the canvas
INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE
Boundary Event.
This setting is required. The default is send-message.
Allowed values: send-message (Send Message), reply-message (Reply Message), get-message
(Get Message), list-messages (List Messages), delete-message (Delete Message), mark-read
(Mark Read), mark-unread (Mark Unread), add-label-message (Add Label Message),
remove-label-message (Remove Label Message), create-draft (Create Draft), get-draft (Get
Draft), list-drafts (List Drafts), delete-draft (Delete Draft), create-label (Create
Label), get-label (Get Label), list-labels (List Labels), delete-label (Delete Label),
get-thread (Get Thread), list-threads (List Threads), reply-thread (Reply Thread),
trash-thread (Trash Thread), untrash-thread (Untrash Thread), delete-thread (Delete
Thread), add-label-thread (Add Label Thread), remove-label-thread (Remove Label Thread),
or listen (Listen (Incoming)), which waits for an inbound event.

OAuth access token
Stored name: access_token. Google OAuth 2.0 access token with Gmail scopes (gmail.send /
gmail.modify / gmail.readonly as needed). Header Authorization: Bearer. StudioQuack
secret. Never on INPUT. Refresh stays in the secret store. Never log. Never put on
INPUT.
This setting is required.
Allowed values: a secret value.

user_id
Gmail userId. Default me. Accepted: me or the mailbox email.
This setting is optional. The default is me.
Allowed values: any text.

Default sender
Stored name: from. Sender address used when INPUT from is empty. Must be the account or
a verified send-as alias. Example: Ada <ada@example.com>.
This setting is optional.
Allowed values: any text.

raw
Optional RFC 2822 message as Gmail raw (URL-safe base64), including any attachments.
Sent only when INPUT raw is empty, on send-message, reply-message, reply-thread, and
create-draft. INPUT raw wins when it is set. A call that omits operation uses the
default operation and will send this value. Never log. Example: a base64url MIME blob.
Keep it as a secret. Do not put it on the input.
This setting is optional.
Allowed values: any text.

HTML body
Stored name: html. HTML body. Omit for plain-text mail.
This setting is optional.
Allowed values: any text.

Cc
Cc recipients, comma-separated. Omit when unused.
This setting is optional.
Allowed values: any text.

Subject
Message subject. For replies keep the original subject (optionally prefixed with Re:) so
Gmail threads it.
This setting is optional.
Allowed values: any text.

Attachments
Files to attach: list of StudioQuack file blocks {mime_type, source, data, name}. Up to
25.
This setting is optional.
Allowed values: a list.

Threadid
Thread id for reply-message / reply-thread / create-draft. Purpose: operation input.
Omit when unused.
This setting is optional.
Allowed values: any text.

Text body
Stored name: text. Plain-text body. When html is also set the message is
multipart/alternative.
This setting is optional.
Allowed values: any text.

Reply-To
Stored name: reply_to. Reply-To address(es), comma-separated. Omit when unused.
This setting is optional.
Allowed values: any text.

Bcc
Bcc recipients, comma-separated. Omit when unused.
This setting is optional.
Allowed values: any text.

To
Recipients for send-message, reply-message, reply-thread and create-draft.
Comma-separated addresses. Example: ada@example.com, Bob <bob@example.com>. Required
unless raw is set.
This setting is optional.
Allowed values: any text.

In-Reply-To
Stored name: in_reply_to. Message-ID header of the message being answered (reply-message
/ reply-thread), e.g. <CAF...@mail.gmail.com>. Use with threadId so the reply stays in
the thread.
This setting is optional.
Allowed values: any text.

References
References header for replies: the Message-IDs of the thread, space-separated. Defaults
to in_reply_to when empty.
This setting is optional.
Allowed values: any text.

ID
Gmail message, draft, label, or thread id for get/delete/modify. Purpose: operation
input. Omit when unused.
This setting is optional.
Allowed values: any text.

Format
Gmail format: full, metadata, minimal, raw. Default full. Purpose: operation input. Omit
when unused.
This setting is optional.
Allowed values: any text.

Labelids
Label id filter for list-messages and list-threads. Sent as one query value. Modify
operations use addLabelIds and removeLabelIds, not this field. Example: INBOX. Purpose:
operation input. Omit when unused.
This setting is optional.
Allowed values: any text.

Q
Gmail search query for list-messages, list-threads, and list-drafts. Example:
from:ada@example.com is:unread. Purpose: operation input. Omit when unused.
This setting is optional.
Allowed values: any text.

Maxresults
Page size for list-messages, list-threads, and list-drafts. Positive integer. Gmail caps
messages and threads at 500. Example: 20. Omit when unused.
This setting is optional.
Allowed values: a number.

Pagetoken
nextPageToken from a previous list-messages, list-threads, or list-drafts response.
Example: 0123456789. Omit when unused.
This setting is optional.
Allowed values: any text.

Removelabelids
Label ids to remove. JSON array of strings. mark-read uses ["UNREAD"].
remove-label-message and remove-label-thread use this list. Example: ["UNREAD"]. Omit
when unused.
This setting is optional.
Allowed values: a list.

Addlabelids
Label ids to add. JSON array of strings. mark-unread uses ["UNREAD"]. add-label-message
and add-label-thread use this list. Example: ["UNREAD"]. Omit when unused.
This setting is optional.
Allowed values: a list.

Messagelistvisibility
create-label only. EXACT: show, hide. Example: show. Omit when unused.
This setting is optional.
Allowed values: any text.

Labellistvisibility
create-label only. EXACT: labelShow, labelShowIfUnread, labelHide. Example: labelShow.
Omit when unused.
This setting is optional.
Allowed values: any text.

Name
Label name for create-label. Purpose: operation input. Omit when unused.
This setting is optional.
Allowed values: any text.

Timeout (seconds)
Stored name: timeout_seconds. Connect+read timeout for each official HTTPS call.
Positive integer. Default 25. 0/blank → 25.
This setting is optional. The default is 25.
Allowed values: a number.

Webhook Key
Stored name: webhook_key. Engine Node-scoped API Key binding ($webhookKeyRef) routing
inbound HTTP webhooks to this node via full URL key
(.../runtime/message-events/<apiKey>) or X-SQ-WEBHOOK-KEY header (verified alongside the
provider's secret header).
This setting is optional.
Allowed values: a webhook key from this product.

Pub/Sub Push Auth Token
Stored name: webhook_secret. Provider webhook secret verified in constant time against
inbound header Authorization. Never logged.
This setting is optional.
Allowed values: a secret value.

Webhook Auth Header Name
Stored name: webhook_header_name. HTTP header name carrying the provider webhook secret
(default: Authorization).
This setting is optional. The default is Authorization.
Allowed values: any text.

When the call fails
When the call fails, read the output and the run error. A success includes status. The
vendor body is in data when the call succeeds. Check every required setting, every
required input field, the host, and the credential. A rate limit or an HTTP error from
the vendor stops the call. The error text should not contain the secret.
