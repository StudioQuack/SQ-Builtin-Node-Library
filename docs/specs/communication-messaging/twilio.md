TWILIO

What this node is for

Twilio uses the Twilio Programmable Messaging + Voice (2010-04-01). Inbound webhooks:
selecting the listen operation (listen) via webhook_key (the webhook key) + provider
signing/verification config (auth_token, webhook_url) blocks the input port and compiles
as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary
Event).

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node uses HTTP basic authentication. The username is the Auth username. The password is
Auth token.

Calls go to https://api.twilio.com/2010-04-01.

Timeout (seconds) limits how long the node waits. A blank or non-positive value uses 25
seconds.

Send one object on the input with the fields that operation needs. Leave out fields you
are not using. Do not put secrets on the input.

A successful call returns status, http_status, and data. status is ok. http_status is
the vendor status code. data is the vendor body. JSON is parsed into an object. Any
other body is returned as text.

A listen operation does not call the vendor. Selecting it blocks the input port. The
inbound event is returned on the output. The workflow starts from a message start or a
message boundary event.

Inbound calls are signed. The node checks the x-twilio-signature header with the auth
token.

Operations

send-sms
Outbound SMS. To + (From or MessagingServiceSid) + Body. The node calls POST
https://api.twilio.com/2010-04-01/Accounts/{account_sid}/Messages.json. Text in braces
is filled from the setting or the input field with that name. Required: To and Body. The
body also includes From, MessagingServiceSid, and StatusCallback when those values are
set. The body is JSON.

send-mms
Outbound MMS. Same as SMS plus one or more MediaUrl values. The node calls POST
https://api.twilio.com/2010-04-01/Accounts/{account_sid}/Messages.json. Text in braces
is filled from the setting or the input field with that name. Required: To. The body
also includes From, Body, MediaUrl, and MessagingServiceSid when those values are set.
The body is JSON.

send-whatsapp
WhatsApp via Twilio channel. From=whatsapp:+., To=whatsapp:+. Not Meta Cloud API. The
node calls POST https://api.twilio.com/2010-04-01/Accounts/{account_sid}/Messages.json.
Text in braces is filled from the setting or the input field with that name. Required:
To and From. The body also includes Body and MediaUrl when those values are set. The
body is JSON.

make-call-tts
Outbound call. Handler builds TwiML. into Twiml (no Url required). The node calls POST
https://api.twilio.com/2010-04-01/Accounts/{account_sid}/Calls.json. Text in braces is
filled from the setting or the input field with that name. Required: To, From, and
Twiml. The body also includes StatusCallback when those values are set. The body is
JSON.

get-message
Fetch one Message resource. The node calls GET
https://api.twilio.com/2010-04-01/Accounts/{account_sid}/Messages/{MessageSid}.json.
Text in braces is filled from the setting or the input field with that name. Required:
MessageSid.

list-messages
Page messages (To, From, DateSent, PageSize). The node calls GET
https://api.twilio.com/2010-04-01/Accounts/{account_sid}/Messages.json. Text in braces
is filled from the setting or the input field with that name. The query string includes
To, From, DateSent, and PageSize.

listen
Listen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
One Twilio operation. Set operation plus the fields that operation needs.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: send-sms (Send SMS), send-mms (Send MMS), send-whatsapp (Send Whatsapp),
make-call-tts (Make Call TTS), get-message (Get Message), list-messages (List Messages),
and listen (Listen (Incoming)). Default is send-sms.

To
Recipient E.164. Required on send-sms and send-mms and send-whatsapp and make-call-tts.
Example: +15551234567. https://www.twilio.com/docs/sms/api/message-resource. Required
for send-sms, send-mms, send-whatsapp, and make-call-tts.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

From
Sender E.164 or whatsapp:+E.164. Required on send-whatsapp and make-call-tts; used on
SMS/MMS unless MessagingServiceSid is set. Required for send-whatsapp and make-call-tts.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Body
Message text. Required on send-sms; optional on MMS/WhatsApp. Example: Hello. Required
for send-sms.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

MediaUrl
MMS/WhatsApp media URL. send-mms and send-whatsapp. Example: https://example.com/a.jpg.
Used when the operation is send-mms and send-whatsapp.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Twiml
TwiML document for make-call-tts. Example: Hello. Required for make-call-tts.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

MessageSid
Twilio Message SID (SM. and MM.). Required for get-message.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

MessagingServiceSid
Optional Messaging Service SID instead of From. Used when the operation is send-sms and
send-mms.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

StatusCallback
Request-body parameter StatusCallback for operations: send-sms, make-call-tts. Used when
the operation is send-sms and make-call-tts.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

DateSent
Query-string parameter DateSent for operation: list-messages. Used when the operation is
list-messages.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

PageSize
Query-string parameter PageSize for operation: list-messages. Used when the operation is
list-messages.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

Output port: output

You receive one object. Result object. Success: {status:'ok', http_status, data}.

status
Present on HTTP success.
Returned with the result. The value is text.
Allowed values: ok.

http_status
Upstream HTTP status. Example: 200. Vendor status.
Returned with the result. The value is a number.
Allowed values: a number.

data
Parsed JSON body from the provider, or raw text if not JSON. Never contains secrets.
Returned with the result. The value is an object.
Allowed values: an object.

Settings

Settings stay on the node. A secret is not returned on the output and should not be sent
on the input.

Operation
Default operation when INPUT omits operation. Selecting listen reveals webhook_key (the
webhook key) and provider verification fields (webhook_url), blocks the input port, and
compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required. The value is one of the listed choices.
Allowed values: send-sms (Send SMS), send-mms (Send MMS), send-whatsapp (Send Whatsapp),
make-call-tts (Make Call TTS), get-message (Get Message), list-messages (List Messages),
and listen (Listen (Incoming)). Default is send-sms.

Auth token
Stored as auth_token. Twilio Auth Token (or API Key secret). HTTP Basic with
account_sid. Prefer API Key SID + secret in production. Do not put it on the input.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Auth username
Stored as account_sid. Username and account id for HTTP Basic (account_sid). Paired with
the password secret. Mailgun.
Required. The value is text.
Allowed values: api. There is no default.

Timeout (seconds)
Stored as timeout_seconds. Connect+read timeout for each official HTTPS call. Positive
integer. Default 25. Blank or 0 uses 25.
Optional. The value is a number.
Allowed values: a number. Default is 25.

Webhook Key
Stored as webhook_key. The webhook key that routes an inbound call to this node.
Optional. The value is a webhook key.
Allowed values: a webhook key. Leave it empty to omit it.

Public Webhook URL
Setting stored as webhook_url.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

When the call fails

The output does not include secret settings. A failure is a workflow error you can catch
with an error boundary event.

Invalid input means a required value is missing or a value is not one this node accepts.
The node does not call the vendor.

Authentication failed means the vendor rejected the credential. Check the secret
settings, the account permissions, and the host.

Rate limited means the vendor is throttling the account. Wait, then try again.

An HTTP error means the vendor returned an error status. The error name includes that
status, such as HTTP_400, HTTP_401, or HTTP_422. Read the vendor message to see which
field it rejected.

Request failed means the call did not finish. Check the timeout setting, the address,
and that the vendor can be reached.

A listen operation fails closed when the shared secret or signature does not match. The
event is not delivered.
