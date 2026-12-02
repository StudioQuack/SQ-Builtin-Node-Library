MAILJET

What this node is for
Mailjet via the official Mailjet Email v3.1 + SMS v4. Base https://api.mailjet.com.

How it works
Docs: https://dev.mailjet.com/email/reference/send-emails/ and
https://dev.mailjet.com/sms/reference/overview/authentication/. send-email takes
From/To/Subject/TextPart/HTMLPart nested into Messages[0] via bodyMap. Email uses Basic
api_key:api_secret (v3.1). send-sms (POST /v4/sms-send) overrides Authorization with
Bearer {sms_token}. this node (api_spec.json). Inbound webhooks: selecting the :listen
operation (listen) via webhook_key ($webhookKeyRef) blocks the canvas INPUT port and
compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE
Boundary Event). Errors raise a BPMN error for the error boundary event (INVALID_INPUT,
AUTH_FAILED, RATE_LIMITED, HTTP_status, REQUEST_FAILED); secrets are redacted. The usual
host is https://api.mailjet.com. The api_key and api_secret settings are sent as HTTP
basic authentication. If timeout_seconds is empty, the call waits 25 seconds. Each
operation does one call. The public Mailjet send page also lists POST /v3/send. This
node calls POST /v3.1/send.

send-email
Sends POST https://api.mailjet.com/v3.1/send. This call needs From, To.

send-email-template
Sends POST https://api.mailjet.com/v3.1/send. This call needs From, To, TemplateID.

send-sms
Sends POST https://api.mailjet.com/v4/sms-send. This call has no required input fields
of its own.

listen
listen waits for an inbound event. It does not send an outbound HTTP call. Use it when
the workflow should start or resume from that event.

Input port: input
This port is required. One Mailjet operation. Set operation plus the fields that
operation needs. Do not put secrets on this port. File payloads are type file. Example:
{"operation":"send-email"}.

operation
Which official call to run. EXACT values: send-email, send-email-template, send-sms,
listen. listen (:listen role) is configured on the node via webhook_key ($webhookKeyRef)
for inbound webhooks (blocks the canvas INPUT port). Example: first verb.
This field is required. The default is send-email.
Allowed values: any text.

Messages
v3.1 one-message object escape hatch merged into Messages[0]. Named
From/To/Subject/TextPart/HTMLPart win. Example:
{"From":{"Email":"ada@example.com"},"To":[{"Email":"bob@example.com"}],"Subject":"Hi"}.
This field is optional. The default is an empty object.
Allowed values: an object.

From
Email From.Email (send-email / send-email-template) or SMS originator (send-sms).
Example: ada@example.com.
This field is optional.
Allowed values: any text.

To
Email To[0].Email (send-email / send-email-template) or SMS E.164 destination
(send-sms). Example: bob@example.com.
This field is optional.
Allowed values: any text.

Text
SMS body for send-sms. Official Text.
This field is optional.
Allowed values: any text.

FromName
send-email From.Name. Wired to Messages[0].From.Name. Example: Ada.
This field is optional.
Allowed values: any text.

ToName
send-email To[0].Name. Wired to Messages[0].To[0].Name.
This field is optional.
Allowed values: any text.

cc
send-email Cc[0].Email. Wired to Messages[0].Cc[0].Email.
This field is optional.
Allowed values: any text.

bcc
send-email Bcc[0].Email. Wired to Messages[0].Bcc[0].Email.
This field is optional.
Allowed values: any text.

Subject
send-email / send-email-template subject. Wired to Messages[0].Subject.
This field is optional.
Allowed values: any text.

TextPart
send-email plain body. Wired to Messages[0].TextPart.
This field is optional.
Allowed values: any text.

HTMLPart
send-email HTML body. Wired to Messages[0].HTMLPart.
This field is optional.
Allowed values: any text.

TemplateID
send-email-template Mailjet template id. Wired to Messages[0].TemplateID.
This field is optional. The default is 0.
Allowed values: a number.

Variables
send-email-template template variables object. Wired to Messages[0].Variables.
This field is optional. The default is an empty object.
Allowed values: an object.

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
Default operation when INPUT omits operation. EXACT: send-email, send-email-template,
send-sms, listen. Selecting listen (:listen role) reveals webhook_key ($webhookKeyRef),
blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or
Activity MESSAGE Boundary Event.
This setting is required. The default is send-email.
Allowed values: send-email (Send Email), send-email-template (Send Email Template),
send-sms (Send SMS), or listen (Listen (Incoming)), which waits for an inbound event.

API secret
Stored name: api_secret. Mailjet Secret Key. HTTP Basic api_key:api_secret. StudioQuack
secret. Never log. Never put on INPUT.
This setting is required.
Allowed values: a secret value.

API key (email Basic username)
Stored name: api_key. Mailjet API Key used as HTTP Basic username, paired with
api_secret. Email v3.1 only. Not the SMS Bearer token. StudioQuack secret. Never log.
Never put on INPUT.
This setting is required.
Allowed values: a secret value.

SMS Bearer token
Stored name: sms_token. Mailjet SMS v4 access token from the SMS Dashboard. send-sms
sends Authorization: Bearer {sms_token} and overrides email Basic. Required for
send-sms; omit for email-only. StudioQuack secret. Never log. Never put on INPUT.
This setting is optional.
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

When the call fails
When the call fails, read the output and the run error. A success includes status. The
vendor body is in data when the call succeeds. Check every required setting, every
required input field, the host, and the credential. A rate limit or an HTTP error from
the vendor stops the call. The error text should not contain the secret.
