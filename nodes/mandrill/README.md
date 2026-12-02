MANDRILL

What this node is for

Use Mandrill for Mailchimp Transactional (Mandrill) API 1.0. Mandrill (Mailchimp Transactional)
API 1.0.

How it works

Send takes from_email, to, subject, html, text (nested under message); api_key is posted as body
key. The catalog does not attach an authentication header of its own. Calls go to
https://mandrillapp.com/api/1.0. Choose the operation in settings, or send operation on the
input to override it for one run. Fill the fields that operation needs. Secrets stay in
settings. Do not put them on the input. The listen operation is different. The node waits for
the vendor to call in, and that callback starts the workflow. Set the webhook key for that mode.

Operations

send-html
The call is POST /messages/send.json. This operation does not mark an extra required field
beyond the credential and the operation name. Body fields: message, key, async, from_email,
from_name, to, subject, html, text, cc, bcc, reply_to, attachments.

send-template
The call is POST /messages/send-template.json. Required on this operation: template_name. Body
fields: key, template_name, template_content, message, from_email, from_name, to, subject, html,
text, cc, bcc, reply_to, attachments.

listen
This operation waits for an inbound webhook. It does not send an outbound request. Put the
webhook key in settings so the callback is routed to this node. The input port is not what
starts the run.

Input port: input

This port is required. Send one object. One Mandrill operation. Set operation plus the fields
that operation needs. Do not put secrets on this port. File payloads are type file. Example:
{"operation":"send-html"}.

operation
Which official call to run. Accepted values: send-html or send-template or listen. listen
(:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks
(blocks the canvas input port). Example: first verb.
Required. Text. The stored default is send-html.
Allowed values: send-html or send-template or listen.

message
Mandrill message envelope escape hatch for send-html / send-template. Purpose fields
from_email/from_name/to/subject/html/text/cc/bcc/reply_to/attachments merge as message. Example:
{"tags":["welcome"],"merge_vars":[]}.
Optional. An object.
Allowed values: an object, as described above.

template_name
Mandrill template slug for send-template. Example: welcome-v2.
Optional. Text.
Allowed values: text, as described above.

key
Mandrill API key in the JSON body (official key). Prefer settings api_key (mapped to key). Never
log.
Optional. Text.
Allowed values: text, as described above.

async
Send asynchronously. Official async. send-html / send-template.
Optional. Yes or no. The stored default is false.
Allowed values: yes or no, as described above.

template_content
Editable template sections [{name, content}] for send-template. The official API requires
template_content; the node sends [] when omitted. Example: [{"name":"header","content":"h1Hi"}].
Optional. A list.
Allowed values: a list, as described above.

from_email
Sender email. Wired to message.from_email on send-html / send-template. Example:
ada@example.com.
Optional. Text.
Allowed values: text, as described above.

from_name
Sender name. Wired to message.from_name.
Optional. Text.
Allowed values: text, as described above.

to
Recipients [{email, name, type}]. type is to or cc or bcc. Wired to message.to. Example:
[{"email":"bob@example.com","type":"to"}].
Optional. A list.
Allowed values: a list, as described above.

subject
Subject. Wired to message.subject. Example: Reset your password.
Optional. Text.
Allowed values: text, as described above.

html
HTML body. Wired to message.html on send-html / send-template.
Optional. Text.
Allowed values: text, as described above.

text
Plain-text body. Wired to message.text.
Optional. Text.
Allowed values: text, as described above.

cc
Optional extra cc (also express cc via to[].type=cc).
Optional. Text.
Allowed values: text, as described above.

bcc
Optional extra bcc (also express bcc via to[].type=bcc).
Optional. Text.
Allowed values: text, as described above.

reply_to
Reply-To address. Wired to message.headers.Reply-To.
Optional. Text.
Allowed values: text, as described above.

attachments
Mandrill attachments [{type, name, content}] (content is base64). Wired to message.attachments.
Optional. A list.
Allowed values: a list, as described above.

Output port: output

You receive one object on this port. Result object. Success: {status:'ok', http_status, data}.
Inbound webhook events (:listen) emit normalized event data on output. Secrets never appear. A
failed call raises an error the workflow can catch on an error boundary.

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
send-html, send-template, listen. Selecting listen (:listen role) reveals webhook_key (the
webhook key), blocks the canvas input port, and starts the workflow when a webhook arrives or
Activity MESSAGE Boundary Event.
Required. A choice. The stored default is send-html.
Allowed values: send-html (Send HTML), send-template (Send Template), listen (Listen
(Incoming)).

api_key
The stored name is api_key. Mandrill API key. Sent in JSON body as key (Mandrill convention). a
secret stored on the node.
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
The form shows this when the operation is listen. Use this when the operation is a listen
operation. It routes the inbound call to this node.

When the call fails

On success, status is ok. data is the payload when the operation returns one. http_status is
present when the call used HTTP, and it is absent for work that stays inside the workflow. A
failed call raises an error the workflow can catch on an error boundary. Look for INVALID_INPUT
when a required field is missing or a value is not allowed, AUTH_FAILED when the credential was
rejected, RATE_LIMITED when the service is throttling, HTTP_ followed by the status when the
service returned an error status, REQUEST_FAILED when the call could not be completed. The error
does not include secrets. Check the operation, the required fields for that operation, the
credential, and the identifiers the call needs, such as an id or a host. If the service returns
a message inside data, read that message before you retry.
