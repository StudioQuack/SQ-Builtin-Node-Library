TWILIO

What this node is for

Twilio via the official Twilio Programmable Messaging + Voice (2010-04-01). Base
https://api.twilio.com/2010-04-01.
https://www.twilio.com/docs/messaging/api/message-resource. A2P 10DLC / TCPA / GDPR
apply to SMS. send-whatsapp is Twilio's WhatsApp channel, not graph.facebook.com (see
nodes/whatsapp). OUTPUT is {status,http_status,data} or {error}.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://api.twilio.com/2010-04-01. The call uses HTTP basic authentication.
The username is Auth username. The password is Auth token. On success the output has
status ok, the HTTP status, and data with the parsed body. Leave optional fields blank
when you are not using them. Keep credentials in the settings. A listen or trigger
operation does not call the vendor. The input port is not used. Set the webhook key. The
event starts a message event.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

send-sms

POST https://api.twilio.com/2010-04-01/Accounts/{account_sid}/Messages.json. Requires To
and Body. Path fields: account_sid. Body fields: To, From, Body, MessagingServiceSid,
and StatusCallback.

send-mms

POST https://api.twilio.com/2010-04-01/Accounts/{account_sid}/Messages.json. Requires
To. Path fields: account_sid. Body fields: To, From, Body, MediaUrl, and
MessagingServiceSid.

send-whatsapp

POST https://api.twilio.com/2010-04-01/Accounts/{account_sid}/Messages.json. Requires To
and From. Path fields: account_sid. Body fields: To, From, Body, and MediaUrl.

make-call-tts

POST https://api.twilio.com/2010-04-01/Accounts/{account_sid}/Calls.json. Requires To,
From, and Twiml. Path fields: account_sid. Body fields: To, From, Twiml, and
StatusCallback.

get-message

GET https://api.twilio.com/2010-04-01/Accounts/{account_sid}/Messages/{MessageSid}.json.
Requires MessageSid. Path fields: account_sid and MessageSid.

list-messages

GET https://api.twilio.com/2010-04-01/Accounts/{account_sid}/Messages.json. No input
field is marked required. Path fields: account_sid. Query fields: To, From, DateSent,
and PageSize.

listen

This choice does not call the vendor. It receives an inbound webhook and the workflow
starts from a message event. The input port is not used on that path. Set the webhook
key so the engine can route the call.

Input port: input

This port is required. Send one object. Do not put secrets on this port. One Twilio
operation. Set operation plus the fields that operation needs. Do not put secrets on
this port. Example: {"operation":"send-sms"}.

operation

Which official call to run. Accepted values: send-sms or send-mms or send-whatsapp or
make-call-tts or get-message or list-messages or listen. Example: first verb. Required.
Allowed values: send-sms, send-mms, send-whatsapp, make-call-tts, get-message, list-messages, and listen.

To

Recipient E.164. Required on send-sms / send-mms / send-whatsapp / make-call-tts.
Example: +15551234567. https://www.twilio.com/docs/sms/api/message-resource Optional
here. Required for send-sms, send-mms, send-whatsapp, and make-call-tts.
Allowed values: text.

From

Sender E.164 or whatsapp:+E.164. Required on send-whatsapp and make-call-tts; used on
SMS/MMS unless MessagingServiceSid is set. Optional here. Required for send-whatsapp and
make-call-tts.
Allowed values: text.

Body

Message text. Required on send-sms; optional on MMS/WhatsApp. Example: Hello. Optional
here. Required for send-sms.
Allowed values: text.

MediaUrl

MMS/WhatsApp media URL. send-mms / send-whatsapp. Example: https://example.com/a.jpg.
Optional.
Allowed values: text.

Twiml

TwiML document for make-call-tts. Example: Hello. Optional here. Required for
make-call-tts.
Allowed values: text.

MessageSid

MessageSid. Get-message requires it in the URL path. Optional here. Required for
get-message.
Allowed values: text.

MessagingServiceSid

MessagingServiceSid. Send-sms can send it in the JSON body. send-mms can send it in the
JSON body. Optional.
Allowed values: text.

StatusCallback

StatusCallback. Send-sms can send it in the JSON body. make-call-tts can send it in the
JSON body. Optional.
Allowed values: text.

DateSent

DateSent. List-messages can send it as a query parameter. Optional.
Allowed values: text.

PageSize

PageSize. List-messages can send it as a query parameter. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

Output port: output

The node returns one object on this port. Result object. Success: {status:'ok',
http_status, data}. Inbound webhook events (:listen) emit normalized event data on
output. Secrets never appear. Errors raise a workflow error for the error boundary event
(INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets
are redacted.

status

Present on HTTP success. Accepted values: ok. Optional.
Allowed values: text.

http_status

Upstream HTTP status. Example: 200. Optional.
Allowed values: a number.

data

Parsed JSON body from the provider, or raw text if not JSON. Never contains secrets.
Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Default operation when INPUT omits operation. Accepted values: send-sms, send-mms,
send-whatsapp, make-call-tts, get-message, list-messages, listen. Required.
Allowed values: send-sms, send-mms, send-whatsapp, make-call-tts, get-message, list-messages, and listen.
Default: send-sms.

Auth token

Twilio Auth Token (or API Key secret). HTTP Basic with account_sid. StudioQuack secret.
Prefer API Key SID + secret in production. Never log. Never put on INPUT. Store this as
a credential. Do not send it on the input. Required.
Allowed values: a secret.

Auth username

Username / account id for HTTP Basic (account_sid). Paired with the password secret.
Mailgun Accepted values: api. Required.
Allowed values: text.

Timeout (seconds)

Connect+read timeout for each official HTTPS call. Positive integer. Default 25. 0/blank
→ 25. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

Webhook Key

Webhook key. The engine uses this key to route an inbound webhook to this node.
Optional.
Allowed values: a webhook key.

Public Webhook URL

Exact public HTTPS webhook URL configured in Twilio Console, used to verify
X-Twilio-Signature HMAC-SHA1 over URL + sorted form parameters. Optional.
Allowed values: text.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Result object. Success:
{status:'ok', http_status, data}. Inbound webhook events (:listen) emit normalized event
data on output. Secrets never appear. Errors raise a workflow error for the error
boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code,
REQUEST_FAILED); secrets are redacted.
