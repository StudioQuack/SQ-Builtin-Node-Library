EMAIL

What this node is for
Send mail via SMTP and search/get/move/mark via IMAP. listen_imap is ingress (mailbox events
correlate as an incoming messages). SMTP send + IMAP mailbox.

How it works
Send mail over SMTP, or search, read, move, and flag messages over IMAP. The listen operation
waits for mailbox events. Put the host, username, and password in settings. TLS is on unless you
turn it off. SMTP defaults to port 587 and IMAP defaults to port 993. Attachments are file
references. A value on the input overrides the matching setting.

Operations

send
Sends one message. To and from are required. You can include cc, bcc, subject, text, html, and
attachments.

listen_imap
Waits for mailbox events. It does not send a message.

search
Searches one IMAP folder. The default folder is INBOX and the default query is ALL.

get
Reads one message by IMAP uid. The result can include a file reference.

move
Moves one message by uid to the target folder.

mark
Sets a flag on one message. The flag is seen, flagged, or deleted.

Input port: input
This port is required. Send one object.

operation
Overrides config operation. Accepted values: send, listen_imap, search, get, move, mark.
listen_imap is ingress.
Optional. Text.
Allowed values: send, listen_imap, search, get, move, mark.

to
Recipients. Required for send.
Optional. A list.

cc
CC recipients for send.
Optional. A list.

bcc
BCC recipients for send.
Optional. A list.

from
From address. Overrides config from. Required for send. If you set this, it overrides the
setting with the same name.
Optional. Text.

subject
Subject for send.
Optional. Text.

text
text/plain body.
Optional. Text.

html
text/html body.
Optional. Text.

attachments
Attachment file refs (platform file type: ContentBlock or sandbox path). Repeat as a list.
Optional. A file.

folder
IMAP mailbox. Default INBOX.
Optional. Text.

uid
IMAP UID. Required for get, move, mark.
Optional. Text.

query
IMAP SEARCH criteria. Default ALL.
Optional. Text.

target_folder
MOVE destination. Required for move.
Optional. Text.

flag
seen, flagged, deleted. Required for mark.
Optional. Text.

Output port: output
This port is required. You receive one object.

file
Result file ref when the operation produces a file. Type file (platform ref-id). Never inline
bytes.
Optional. A file.

status
Present on success. Accepted value: 'ok'.
Optional. Text.

data
Operation payload (parsed JSON or engine result). Absent when unused.
Optional. An object.

http_status
HTTP status when the op is an official HTTP call. Absent for in-process ops.
Optional. A number.

Settings

Operation
Which capability to run. Accepted values: send, listen_imap, search, get, move, mark.
listen_imap is ingress. Required. Example: 'send'.
Required. A choice.
Allowed values: send, listen_imap, search, get, move, mark.
Default: send.

Smtp Host
SMTP host. Required for send.
Optional. Text.

Smtp Port
SMTP port. Default 587.
Optional. A number.

Imap Host
IMAP host. Required for mailbox ops.
Optional. Text.

Imap Port
IMAP port. Default 993.
Optional. A number.

User
Mailbox username.
Optional. Text.

Password
Password or app password. Secret. Store this as a secret. Do not send it on the input.
Optional. A secret.

Tls
Require TLS (SMTPS/STARTTLS, IMAPS). Default true.
Optional. A choice.
Allowed values: false, true.

From
Default From address. The input value overrides this when both are set.
Optional. Text.

Timeout Seconds
Connect+read / run budget in seconds. Positive integer. Blank/0/negative becomes 25. Keep at or
below the sandbox request budget. Example: 25.
Optional. A number.
Default: 25.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required value is missing or not
allowed. AUTH_FAILED means the server rejected the username, password, or key. REQUEST_FAILED
means the connection did not finish, including a timeout. Check the host, port, username, and
password. TLS is required unless you set it to false. Secrets are left out of the error text.
