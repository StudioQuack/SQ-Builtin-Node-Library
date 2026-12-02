MAILJET

What this node is for

Use Mailjet for Mailjet Email v3.1 + SMS v4. Mailjet via the official Mailjet Email v3.1 + SMS
v4.

How it works

Base https://api.mailjet.com. Email uses Basic api_key:api_secret (v3.1). The node signs the
call with HTTP Basic authentication. The user name is api_key and the password is api_secret.
Calls go to https://api.mailjet.com. Choose the operation in settings, or send operation on the
input to override it for one run. Fill the fields that operation needs. Secrets stay in
settings. Do not put them on the input. The listen operation is different. The node waits for
the vendor to call in, and that callback starts the workflow. Set the webhook key for that mode.

Operations

send-email
The call is POST /v3.1/send. Required on this operation: From, To. Body fields: Messages, From,
FromName, To, ToName, cc, bcc, Subject, TextPart, HTMLPart.

send-email-template
The call is POST /v3.1/send. Required on this operation: From, To, TemplateID. Body fields:
Messages, From, FromName, To, ToName, cc, bcc, Subject, TextPart, HTMLPart, TemplateID,
Variables.

send-sms
The call is POST /v4/sms-send. This operation does not mark an extra required field beyond the
credential and the operation name. Body fields: From, To, Text.

listen
This operation waits for an inbound webhook. It does not send an outbound request. Put the
webhook key in settings so the callback is routed to this node. The input port is not what
starts the run.

Input port: input

This port is required. Send one object. One Mailjet operation. Set operation plus the fields
that operation needs. Do not put secrets on this port. File payloads are type file. Example:
{"operation":"send-email"}.

operation
Which official call to run. Accepted values: send-email or send-email-template or send-sms or
listen. listen (:listen role) is configured on the node via webhook_key (the webhook key) for
inbound webhooks (blocks the canvas input port). Example: first verb.
Required. Text. The stored default is send-email.
Allowed values: send-email or send-email-template or send-sms or listen.

Messages
v3.1 one-message object escape hatch merged into Messages[0]. Named
From/To/Subject/TextPart/HTMLPart win. Example:
{"From":{"Email":"ada@example.com"},"To":[{"Email":"bob@example.com"}],"Subject":"Hi"}.
Optional. An object.
Allowed values: an object, as described above.

From
Email From.Email (send-email / send-email-template) or SMS originator (send-sms). Example:
ada@example.com.
Optional. Text.
Allowed values: text, as described above.

To
Email To[0].Email (send-email / send-email-template) or SMS E.164 destination (send-sms).
Example: bob@example.com.
Optional. Text.
Allowed values: text, as described above.

Text
SMS body for send-sms. Official Text.
Optional. Text.
Allowed values: text, as described above.

FromName
send-email From.Name. Wired to Messages[0].From.Name. Example: Ada.
Optional. Text.
Allowed values: text, as described above.

ToName
send-email To[0].Name. Wired to Messages[0].To[0].Name.
Optional. Text.
Allowed values: text, as described above.

cc
send-email Cc[0].Email. Wired to Messages[0].Cc[0].Email.
Optional. Text.
Allowed values: text, as described above.

bcc
send-email Bcc[0].Email. Wired to Messages[0].Bcc[0].Email.
Optional. Text.
Allowed values: text, as described above.

Subject
send-email / send-email-template subject. Wired to Messages[0].Subject.
Optional. Text.
Allowed values: text, as described above.

TextPart
send-email plain body. Wired to Messages[0].TextPart.
Optional. Text.
Allowed values: text, as described above.

HTMLPart
send-email HTML body. Wired to Messages[0].HTMLPart.
Optional. Text.
Allowed values: text, as described above.

TemplateID
send-email-template Mailjet template id.
Optional. A number.
Allowed values: a number, as described above.

Variables
send-email-template template variables object. Wired to Messages[0].Variables.
Optional. An object.
Allowed values: an object, as described above.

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
send-email, send-email-template, send-sms, listen. Selecting listen (:listen role) reveals
webhook_key (the webhook key), blocks the canvas input port, and starts the workflow when a
webhook arrives or Activity MESSAGE Boundary Event.
Required. A choice. The stored default is send-email.
Allowed values: send-email (Send Email), send-email-template (Send Email Template), send-sms
(Send SMS), listen (Listen (Incoming)).

API secret
The stored name is api_secret. Mailjet Secret Key. HTTP Basic api_key:api_secret. a secret
stored on the node. Never log. Never put on input.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

API key (email Basic username)
The stored name is api_key. Mailjet API Key used as HTTP Basic username, paired with api_secret.
Email v3.1 only. Not the SMS Bearer token. a secret stored on the node. Never log. Never put on
input.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

SMS Bearer token
The stored name is sms_token. Mailjet SMS v4 access token from the SMS Dashboard. send-sms sends
Authorization: Bearer {sms_token} and overrides email Basic. Required for send-sms; omit for
email-only. a secret stored on the node. Never log. Never put on input.
Optional. A secret.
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
a message inside data, read that message before you retry. If the status is unauthorized or
forbidden, replace the credential in settings. Do not paste it into the input.
