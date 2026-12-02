GMAIL

What this node is for
Gmail via the official Google Gmail API v1. Base https://gmail.googleapis.com/gmail/v1. Gmail .
Google Gmail API v1.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://gmail.googleapis.com/gmail/v1. The node sends OAuth access token in the Authorization
header, after Bearer. A successful call returns status ok, the HTTP status, and the provider
body in data. Listen or trigger operations wait for an incoming event instead of calling out.
Incoming events must include the shared secret in the authorization header. The Gmail REST
reference uses https://gmail.googleapis.com and a bearer token. Mailbox methods sit under
/gmail/v1/users/userId. This node runs only the operations in its definition.

Operations

send-message
The node sends POST /users/user_id/messages/send. Required: raw. Content type application/json.

reply-message
The node sends POST /users/user_id/messages/send. Required: raw, threadId. Content type
application/json.

get-message
The node sends GET /users/user_id/messages/id. Required: id. Content type application/json.

list-messages
The node sends GET /users/user_id/messages. No extra field is required. Content type
application/json.

delete-message
The node sends DELETE /users/user_id/messages/id. Required: id. Content type application/json.

mark-read
The node sends POST /users/user_id/messages/id/modify. Required: id. Content type
application/json.

mark-unread
The node sends POST /users/user_id/messages/id/modify. Required: id. Content type
application/json.

add-label-message
The node sends POST /users/user_id/messages/id/modify. Required: id. Content type
application/json.

remove-label-message
The node sends POST /users/user_id/messages/id/modify. Required: id. Content type
application/json.

create-draft
The node sends POST /users/user_id/drafts. Required: raw. Content type application/json.

get-draft
The node sends GET /users/user_id/drafts/id. Required: id. Content type application/json.

list-drafts
The node sends GET /users/user_id/drafts. No extra field is required. Content type
application/json.

delete-draft
The node sends DELETE /users/user_id/drafts/id. Required: id. Content type application/json.

create-label
The node sends POST /users/user_id/labels. Required: name. Content type application/json.

get-label
The node sends GET /users/user_id/labels/id. Required: id. Content type application/json.

list-labels
The node sends GET /users/user_id/labels. No extra field is required. Content type
application/json.

delete-label
The node sends DELETE /users/user_id/labels/id. Required: id. Content type application/json.

get-thread
The node sends GET /users/user_id/threads/id. Required: id. Content type application/json.

list-threads
The node sends GET /users/user_id/threads. No extra field is required. Content type
application/json.

reply-thread
The node sends POST /users/user_id/messages/send. Required: raw, threadId. Content type
application/json.

trash-thread
The node sends POST /users/user_id/threads/id/trash. Required: id. Content type
application/json.

untrash-thread
The node sends POST /users/user_id/threads/id/untrash. Required: id. Content type
application/json.

delete-thread
The node sends DELETE /users/user_id/threads/id. Required: id. Content type application/json.

add-label-thread
The node sends POST /users/user_id/threads/id/modify. Required: id. Content type
application/json.

remove-label-thread
The node sends POST /users/user_id/threads/id/modify. Required: id. Content type
application/json.

listen
Listen (Incoming). This waits for an incoming event and does not call out.

Input port: input
This port is required. Send one object.

operation
Which official call to run. Accepted values: send-message, reply-message, get-message,
list-messages, delete-message, mark-read, mark-unread, add-label-message, remove-label-message,
create-draft, get-draft, list-drafts, delete-draft, create-label, get-label, list-labels,
delete-label, get-thread, list-threads, reply-thread, trash-thread, untrash-thread,
delete-thread, add-label-thread, remove-label-thread, listen. Example: first verb.
Required. Text.
Allowed values: send-message (Send Message), reply-message (Reply Message), get-message (Get
Message), list-messages (List Messages), delete-message (Delete Message), mark-read (Mark Read),
mark-unread (Mark Unread), add-label-message (Add Label Message), remove-label-message (Remove
Label Message), create-draft (Create Draft), get-draft (Get Draft), list-drafts (List Drafts),
delete-draft (Delete Draft), create-label (Create Label), get-label (Get Label), list-labels
(List Labels), delete-label (Delete Label), get-thread (Get Thread), list-threads (List
Threads), reply-thread (Reply Thread), trash-thread (Trash Thread), untrash-thread (Untrash
Thread), delete-thread (Delete Thread), add-label-thread (Add Label Thread), remove-label-thread
(Remove Label Thread), listen (Listen (Incoming)).

to
Recipients for send-message, reply-message, reply-thread and create-draft. Comma-separated
addresses. Example: ada@example.com, Bob . Required unless raw is set. If you set this, it
overrides the setting with the same name.
Optional. Text.

from
Sender address. Must be the account or a verified send-as alias; Gmail uses the account address
when empty. Example: Ada . If you set this, it overrides the setting with the same name.
Optional. Text.

cc
Cc recipients, comma-separated. Omit when unused. If you set this, it overrides the setting with
the same name.
Optional. Text.

bcc
Bcc recipients, comma-separated. Omit when unused. If you set this, it overrides the setting
with the same name.
Optional. Text.

reply_to
Reply-To address(es), comma-separated. Omit when unused. If you set this, it overrides the
setting with the same name.
Optional. Text.

subject
Message subject. For replies keep the original subject (optionally prefixed with Re:) so Gmail
threads it. If you set this, it overrides the setting with the same name.
Optional. Text.

text
Plain-text body. When html is also set the message is multipart/alternative. If you set this, it
overrides the setting with the same name.
Optional. Text.

html
HTML body. Omit for plain-text mail. If you set this, it overrides the setting with the same
name.
Optional. Text.

in_reply_to
Message-ID header of the message being answered (reply-message / reply-thread), e.g. . Use with
threadId so the reply stays in the thread. If you set this, it overrides the setting with the
same name.
Optional. Text.

references
References header for replies: the Message-IDs of the thread, space-separated. Defaults to
in_reply_to when empty. If you set this, it overrides the setting with the same name.
Optional. Text.

attachments
Files to attach: list of StudioQuack file blocks {mime_type, source, data, name}. Up to 25. If
you set this, it overrides the setting with the same name.
Optional. A list.

raw
Prebuilt RFC 2822 message as Gmail raw (URL-safe base64). Optional: when empty the node builds
it from to/from/cc/bcc/reply_to/subject/text/html/in_reply_to/references/attachments. Sent as-is
when set. Required for send-message, reply-message, create-draft, reply-thread. If you set this,
it overrides the setting with the same name.
Optional. Text.

id
Gmail message, draft, label, or thread id for get/delete/modify. Purpose: operation input. Omit
when unused. Required for get-message, delete-message, mark-read, mark-unread,
add-label-message, remove-label-message, get-draft, delete-draft, get-label, delete-label,
get-thread, trash-thread, untrash-thread, delete-thread, add-label-thread, remove-label-thread.
If you set this, it overrides the setting with the same name.
Optional. Text.

threadId
Thread id for reply-message / reply-thread / create-draft. Purpose: operation input. Omit when
unused. Required for reply-message, reply-thread. If you set this, it overrides the setting with
the same name.
Optional. Text.

q
Gmail search query for list-messages, list-threads, and list-drafts. Example:
from:ada@example.com is:unread. Purpose: operation input. Omit when unused. Used by
list-messages, list-drafts, list-threads. If you set this, it overrides the setting with the
same name.
Optional. Text.

labelIds
Label id filter for list-messages and list-threads. Sent as one query value. Modify operations
use addLabelIds and removeLabelIds, not this field. Example: INBOX. Purpose: operation input.
Omit when unused. Used by list-messages, list-threads. If you set this, it overrides the setting
with the same name.
Optional. Text.

name
Label name for create-label. Purpose: operation input. Omit when unused. Required for
create-label. If you set this, it overrides the setting with the same name.
Optional. Text.

format
Gmail format: full, metadata, minimal, raw. Default full. Purpose: operation input. Omit when
unused. Used by get-message, get-thread. If you set this, it overrides the setting with the same
name.
Optional. Text.

addLabelIds
Label ids to add. JSON array of strings. mark-unread uses ["UNREAD"]. add-label-message and
add-label-thread use this list. Example: ["UNREAD"]. Omit when unused. Used by mark-read,
mark-unread, add-label-message, add-label-thread. If you set this, it overrides the setting with
the same name.
Optional. A list.

removeLabelIds
Label ids to remove. JSON array of strings. mark-read uses ["UNREAD"]. remove-label-message and
remove-label-thread use this list. Example: ["UNREAD"]. Omit when unused. Used by mark-read,
mark-unread, remove-label-message, remove-label-thread. If you set this, it overrides the
setting with the same name.
Optional. A list.

maxResults
Page size for list-messages, list-threads, and list-drafts. Positive integer. Gmail caps
messages and threads at 500. Example: 20. Omit when unused. Used by list-messages, list-drafts,
list-threads. If you set this, it overrides the setting with the same name.
Optional. A number.

pageToken
nextPageToken from a previous list-messages, list-threads, or list-drafts response. Example:
0123456789. Omit when unused. Used by list-messages, list-drafts, list-threads. If you set this,
it overrides the setting with the same name.
Optional. Text.

labelListVisibility
create-label only. Accepted values: labelShow, labelShowIfUnread, labelHide. Example: labelShow.
Omit when unused. Used by create-label. If you set this, it overrides the setting with the same
name.
Optional. Text.

messageListVisibility
create-label only. Accepted values: show, hide. Example: show. Omit when unused. Used by
create-label. If you set this, it overrides the setting with the same name.
Optional. Text.

Output port: output
This port is required. You receive one object.

status
Present on HTTP success. Accepted values: ok.
Optional. Text.

http_status
Upstream HTTP status. Example: 200.
Optional. A number.

data
Parsed JSON body from the provider, or raw text if not JSON. Never contains secrets.
Optional. An object.

Settings

Operation
Default operation when INPUT omits operation. Accepted values: send-message, reply-message,
get-message, list-messages, delete-message, mark-read, mark-unread, add-label-message,
remove-label-message, create-draft, get-draft, list-drafts, delete-draft, create-label,
get-label, list-labels, delete-label, get-thread, list-threads, reply-thread, trash-thread,
untrash-thread, delete-thread, add-label-thread, remove-label-thread, listen.
Required. A choice.
Allowed values: send-message (Send Message), reply-message (Reply Message), get-message (Get
Message), list-messages (List Messages), delete-message (Delete Message), mark-read (Mark Read),
mark-unread (Mark Unread), add-label-message (Add Label Message), remove-label-message (Remove
Label Message), create-draft (Create Draft), get-draft (Get Draft), list-drafts (List Drafts),
delete-draft (Delete Draft), create-label (Create Label), get-label (Get Label), list-labels
(List Labels), delete-label (Delete Label), get-thread (Get Thread), list-threads (List
Threads), reply-thread (Reply Thread), trash-thread (Trash Thread), untrash-thread (Untrash
Thread), delete-thread (Delete Thread), add-label-thread (Add Label Thread), remove-label-thread
(Remove Label Thread), listen (Listen (Incoming)).

OAuth access token
Google OAuth 2.0 access token with Gmail scopes (gmail.send / gmail.modify / gmail.readonly as
needed). Header Authorization: Bearer. StudioQuack secret. Never on INPUT. Refresh stays in the
secret store. Never log. Never put on INPUT. Store this as a secret. Do not send it on the
input.
Required. A secret.

user_id
Gmail userId. Default me. Accepted: me or the mailbox email.
Optional. Text.
Shown when the operation is one of: send-message, reply-message, get-message, list-messages,
delete-message, mark-read, mark-unread, add-label-message, remove-label-message, create-draft,
get-draft, list-drafts, delete-draft, create-label, get-label, list-labels, delete-label,
get-thread, list-threads, reply-thread, trash-thread, untrash-thread, delete-thread,
add-label-thread, remove-label-thread.

Default sender
Sender address used when INPUT from is empty. Must be the account or a verified send-as alias.
Example: Ada . The input value overrides this when both are set.
Optional. Text.
Shown when the operation is one of: send-message, reply-message, create-draft, reply-thread.

raw
Optional RFC 2822 message as Gmail raw (URL-safe base64), including any attachments. Sent only
when INPUT raw is empty, on send-message, reply-message, reply-thread, and create-draft. INPUT
raw wins when it is set. A call that omits operation uses the default operation and will send
this value. Never log. Example: a base64url MIME blob. The input value overrides this when both
are set.
Optional. Text.
Shown when the operation is one of: send-message, reply-message, create-draft, reply-thread.

HTML body
HTML body. Omit for plain-text mail. The input value overrides this when both are set.
Optional. Text.
Shown when the operation is one of: send-message, reply-message, create-draft, reply-thread.

Cc
Cc recipients, comma-separated. Omit when unused. The input value overrides this when both are
set.
Optional. Text.
Shown when the operation is one of: send-message, reply-message, create-draft, reply-thread.

Subject
Message subject. For replies keep the original subject (optionally prefixed with Re:) so Gmail
threads it. The input value overrides this when both are set.
Optional. Text.
Shown when the operation is one of: send-message, reply-message, create-draft, reply-thread.

Attachments
Files to attach: list of StudioQuack file blocks {mime_type, source, data, name}. Up to 25. The
input value overrides this when both are set.
Optional. A list.
Shown when the operation is one of: send-message, reply-message, create-draft, reply-thread.

Threadid
Thread id for reply-message / reply-thread / create-draft. Purpose: operation input. Omit when
unused. The input value overrides this when both are set.
Optional. Text.
Shown when the operation is one of: send-message, reply-message, create-draft, reply-thread.

Text body
Plain-text body. When html is also set the message is multipart/alternative. The input value
overrides this when both are set.
Optional. Text.
Shown when the operation is one of: send-message, reply-message, create-draft, reply-thread.

Reply-To
Reply-To address(es), comma-separated. Omit when unused. The input value overrides this when
both are set.
Optional. Text.
Shown when the operation is one of: send-message, reply-message, create-draft, reply-thread.

Bcc
Bcc recipients, comma-separated. Omit when unused. The input value overrides this when both are
set.
Optional. Text.
Shown when the operation is one of: send-message, reply-message, create-draft, reply-thread.

To
Recipients for send-message, reply-message, reply-thread and create-draft. Comma-separated
addresses. Example: ada@example.com, Bob . Required unless raw is set. The input value overrides
this when both are set.
Optional. Text.
Shown when the operation is one of: send-message, reply-message, create-draft, reply-thread.

In-Reply-To
Message-ID header of the message being answered (reply-message / reply-thread), e.g. . Use with
threadId so the reply stays in the thread. The input value overrides this when both are set.
Optional. Text.
Shown when the operation is one of: send-message, reply-message, create-draft, reply-thread.

References
References header for replies: the Message-IDs of the thread, space-separated. Defaults to
in_reply_to when empty. The input value overrides this when both are set.
Optional. Text.
Shown when the operation is one of: send-message, reply-message, create-draft, reply-thread.

ID
Gmail message, draft, label, or thread id for get/delete/modify. Purpose: operation input. Omit
when unused. The input value overrides this when both are set.
Optional. Text.
Shown when the operation is one of: get-message, delete-message, mark-read, mark-unread,
add-label-message, remove-label-message, get-draft, delete-draft, get-label, delete-label,
get-thread, trash-thread, untrash-thread, delete-thread, add-label-thread, remove-label-thread.

Format
Gmail format: full, metadata, minimal, raw. Default full. Purpose: operation input. Omit when
unused. The input value overrides this when both are set.
Optional. Text.
Shown when the operation is one of: get-message, get-thread.

Labelids
Label id filter for list-messages and list-threads. Sent as one query value. Modify operations
use addLabelIds and removeLabelIds, not this field. Example: INBOX. Purpose: operation input.
Omit when unused. The input value overrides this when both are set.
Optional. Text.
Shown when the operation is one of: list-messages, list-threads.

Q
Gmail search query for list-messages, list-threads, and list-drafts. Example:
from:ada@example.com is:unread. Purpose: operation input. Omit when unused. The input value
overrides this when both are set.
Optional. Text.
Shown when the operation is one of: list-messages, list-drafts, list-threads.

Maxresults
Page size for list-messages, list-threads, and list-drafts. Positive integer. Gmail caps
messages and threads at 500. Example: 20. Omit when unused. The input value overrides this when
both are set.
Optional. A number.
Shown when the operation is one of: list-messages, list-drafts, list-threads.

Pagetoken
nextPageToken from a previous list-messages, list-threads, or list-drafts response. Example:
0123456789. Omit when unused. The input value overrides this when both are set.
Optional. Text.
Shown when the operation is one of: list-messages, list-drafts, list-threads.

Removelabelids
Label ids to remove. JSON array of strings. mark-read uses ["UNREAD"]. remove-label-message and
remove-label-thread use this list. Example: ["UNREAD"]. Omit when unused. The input value
overrides this when both are set.
Optional. A list.
Shown when the operation is one of: mark-read, mark-unread, remove-label-message,
remove-label-thread.

Addlabelids
Label ids to add. JSON array of strings. mark-unread uses ["UNREAD"]. add-label-message and
add-label-thread use this list. Example: ["UNREAD"]. Omit when unused. The input value overrides
this when both are set.
Optional. A list.
Shown when the operation is one of: mark-read, mark-unread, add-label-message, add-label-thread.

Messagelistvisibility
create-label only. Accepted values: show, hide. Example: show. Omit when unused. The input value
overrides this when both are set.
Optional. Text.
Shown when the operation is create-label.

Labellistvisibility
create-label only. Accepted values: labelShow, labelShowIfUnread, labelHide. Example: labelShow.
Omit when unused. The input value overrides this when both are set.
Optional. Text.
Shown when the operation is create-label.

Name
Label name for create-label. Purpose: operation input. Omit when unused. The input value
overrides this when both are set.
Optional. Text.
Shown when the operation is create-label.

Timeout (seconds)
Connect+read timeout for each official HTTPS call. Positive integer. Default 25. 0/blank becomes
25.
Optional. A number.

Webhook Key
Identifies the incoming address for this node so an outside service can deliver events here. Use
it with a listen or trigger operation. Do not send this value on the input.
Optional. A webhook binding.
Shown when the operation is listen.

Pub/Sub Push Auth Token
Provider webhook secret verified in constant time against inbound header Authorization. Never
logged. Store this as a secret. Do not send it on the input.
Optional. A secret.
Shown when the operation is listen.

Webhook Auth Header Name
HTTP header name carrying the provider webhook secret (default: Authorization).
Optional. Text.
Shown when the operation is listen.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
