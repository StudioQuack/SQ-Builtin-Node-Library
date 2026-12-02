MAILGUN

What this node is for

Use Mailgun for Mailgun API v3. Mailgun via the official Mailgun API v3.

How it works

Base https://{region} (api.mailgun.net US, api.eu.mailgun.net EU, api.au.mailgun.net AU). Basic
auth username is the literal api. The node signs the call with HTTP Basic authentication. The
user name is api_user and the password is api_key. You set the service address on the node. The
catalog leaves the host blank or fills it from settings. When a host placeholder is empty,
region defaults to api.mailgun.net. Choose the operation in settings, or send operation on the
input to override it for one run. Fill the fields that operation needs. Secrets stay in
settings. Do not put them on the input. The listen operation is different. The node waits for
the vendor to call in, and that callback starts the workflow. Set the webhook key for that mode.

Operations

send-email
The call is POST /v3/{domain}/messages. Required on this operation: to. Body fields: from, to,
cc, bcc, subject, text, html, attachment, reply_to, o:tag. The content type is
multipart/form-data.

get-event
The call is GET /v3/{domain}/events. This operation does not mark an extra required field beyond
the credential and the operation name. Query fields: event, recipient, limit.

list-events
The call is GET /v3/{domain}/events. This operation does not mark an extra required field beyond
the credential and the operation name. Query fields: begin, end, limit, event.

listen
This operation waits for an inbound webhook. It does not send an outbound request. Put the
webhook key in settings so the callback is routed to this node. The input port is not what
starts the run.

Input port: input

This port is required. Send one object. One Mailgun operation. Set operation plus the fields
that operation needs. Do not put secrets on this port. File payloads are type file. Example:
{"operation":"send-email"}.

operation
Which official call to run. Accepted values: send-email or get-event or list-events or listen.
listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound
webhooks (blocks the canvas input port). Example: first verb.
Required. Text. The stored default is send-email.
Allowed values: send-email or get-event or list-events or listen.

from
Sender. Official from. send-email. Example: Ada <ada@example.com>. Also settings domain default
sender when set.
Optional. Text.
Allowed values: text, as described above.

to
Recipients, comma-separated. Official to. send-email required. Example: bob@example.com, Cary
<cary@example.com>.
Optional. Text.
Allowed values: text, as described above.

subject
Subject. Official subject. send-email.
Optional. Text.
Allowed values: text, as described above.

text
Plain-text body. Official text. send-email.
Optional. Text.
Allowed values: text, as described above.

html
HTML body. Official html. send-email.
Optional. Text.
Allowed values: text, as described above.

attachment
Files for send-email. Multipart part name attachment.
Optional. A file.
Allowed values: a file, as described above.

event
Event filter for get-event / list-events. Example: delivered.
Optional. Text.
Allowed values: text, as described above.

cc
Cc, comma-separated. Official cc. send-email.
Optional. Text.
Allowed values: text, as described above.

bcc
Bcc, comma-separated. Official bcc. send-email.
Optional. Text.
Allowed values: text, as described above.

recipient
Recipient filter for get-event.
Optional. Text.
Allowed values: text, as described above.

limit
Page size for get-event / list-events. Example: 50.
Optional. A number.
Allowed values: a number, as described above.

begin
Start RFC-2822 or Unix timestamp for list-events.
Optional. Text.
Allowed values: text, as described above.

end
End timestamp for list-events.
Optional. Text.
Allowed values: text, as described above.

reply_to
Reply-To. Wired to multipart field h:Reply-To on send-email.
Optional. Text.
Allowed values: text, as described above.

o:tag
Mailgun o:tag for send-email. Example: welcome.
Optional. Text.
Allowed values: text, as described above.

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
send-email, get-event, list-events, listen. Selecting listen (:listen role) reveals webhook_key
(the webhook key), blocks the canvas input port, and starts the workflow when a webhook arrives
or Activity MESSAGE Boundary Event.
Required. A choice. The stored default is send-email.
Allowed values: send-email (Send Email), get-event (Get Event), list-events (List Events),
listen (Listen (Incoming)).

API key
The stored name is api_key. Mailgun private API key. HTTP Basic api:KEY. a secret stored on the
node. Never log. Never put on input.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Auth username
The stored name is api_user. Username / account id for HTTP Basic (api_user). Paired with the
password secret. Mailgun The only accepted value is api.
Required. Text. The stored default is api.
Allowed values: text, as described above.

domain
The stored name is domain. Sending domain (e.g. mg.example.com). Path {domain}.
Required. Text.
Allowed values: text, as described above.

Region
The stored name is region. Mailgun API host for the account's region, without scheme;
substituted into baseUrl https://{region}. Accepted values: api.mailgun.net (US, default) or
api.eu.mailgun.net (EU) or api.au.mailgun.net (AU). A domain only works on the region it was
created in. Example: api.eu.mailgun.net.
Required. A choice. The stored default is api.mailgun.net.
Allowed values: api.mailgun.net, api.eu.mailgun.net, api.au.mailgun.net.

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
a message inside data, read that message before you retry. If the status is unauthorized or
forbidden, replace the credential in settings. Do not paste it into the input.
