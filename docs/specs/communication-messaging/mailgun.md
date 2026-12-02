MAILGUN

What this node is for
Mailgun via the official Mailgun API v3. Base https://{region} (api.mailgun.net US,
api.eu.mailgun.net EU, api.au.mailgun.net AU).

How it works
Docs:
https://documentation.mailgun.com/docs/mailgun/api-reference/send/mailgun/messages/post-v3--domain-name--messages.
Basic auth username is the literal api. send-email posts multipart/form-data (bodyFormat
multipart) as Mailgun documents; pass attachment as the platform file list [{kind,
mime_type, source, data, url, name}] (one part per item; a single ContentBlock and
legacy {dataBase64, url, fileName, contentType} still accepted). this node
(api_spec.json). OUTPUT is {status,http_status,data} or {error}. Attachments use type
file. Inbound webhooks: selecting the :listen operation (listen) via webhook_key
($webhookKeyRef) blocks the canvas INPUT port and compiles as a webhook-triggered
Message Start (or binds to any Activity's MESSAGE Boundary Event). The host comes from
the settings, because the definition does not fix a single address. The api_user and
api_key settings are sent as HTTP basic authentication. If timeout_seconds is empty, the
call waits 25 seconds. Each operation does one call. The public Mailgun send API
requires one of text, html, amp-html, or a template, and it uses HTTP basic
authentication. This node sends with the key in its settings. If a field below lists
fewer body choices, those are the ones the product accepts.

send-email
Sends POST /v3/{domain}/messages. This call needs to.

get-event
Sends GET /v3/{domain}/events. This call has no required input fields of its own.

list-events
Sends GET /v3/{domain}/events. This call has no required input fields of its own.

listen
listen waits for an inbound event. It does not send an outbound HTTP call. Use it when
the workflow should start or resume from that event.

Input port: input
This port is required. One Mailgun operation. Set operation plus the fields that
operation needs. Do not put secrets on this port. File payloads are type file. Example:
{"operation":"send-email"}.

operation
Which official call to run. EXACT values: send-email, get-event, list-events, listen.
listen (:listen role) is configured on the node via webhook_key ($webhookKeyRef) for
inbound webhooks (blocks the canvas INPUT port). Example: first verb.
This field is required. The default is send-email.
Allowed values: any text.

from
Sender. Official from. send-email. Example: Ada <ada@example.com>. Also config domain
default sender when set.
This field is optional.
Allowed values: any text.

to
Recipients, comma-separated. Official to. send-email required. Example: bob@example.com,
Cary <cary@example.com>.
This field is optional.
Allowed values: any text.

subject
Subject. Official subject. send-email.
This field is optional.
Allowed values: any text.

text
Plain-text body. Official text. send-email.
This field is optional.
Allowed values: any text.

html
HTML body. Official html. send-email.
This field is optional.
Allowed values: any text.

attachment
Files for send-email. Multipart part name attachment.
This field is optional.
Allowed values: a file.

event
Event filter for get-event / list-events. Example: delivered.
This field is optional.
Allowed values: any text.

cc
Cc, comma-separated. Official cc. send-email.
This field is optional.
Allowed values: any text.

bcc
Bcc, comma-separated. Official bcc. send-email.
This field is optional.
Allowed values: any text.

recipient
Recipient filter for get-event.
This field is optional.
Allowed values: any text.

limit
Page size for get-event / list-events. Example: 50.
This field is optional. The default is 0.
Allowed values: a number.

begin
Start RFC-2822 or Unix timestamp for list-events.
This field is optional.
Allowed values: any text.

end
End timestamp for list-events.
This field is optional.
Allowed values: any text.

reply_to
Reply-To. Wired to multipart field h:Reply-To on send-email.
This field is optional.
Allowed values: any text.

o:tag
Mailgun o:tag for send-email. Example: welcome.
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
Default operation when INPUT omits operation. EXACT: send-email, get-event, list-events,
listen. Selecting listen (:listen role) reveals webhook_key ($webhookKeyRef), blocks the
canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE
Boundary Event.
This setting is required. The default is send-email.
Allowed values: send-email (Send Email), get-event (Get Event), list-events (List
Events), or listen (Listen (Incoming)), which waits for an inbound event.

API key
Stored name: api_key. Mailgun private API key. HTTP Basic api:KEY. StudioQuack secret.
Never log. Never put on INPUT.
This setting is required.
Allowed values: a secret value.

Auth username
Stored name: api_user. Username / account id for HTTP Basic (api_user). Paired with the
password secret. Mailgun EXACT value: api.
This setting is required. The default is api.
Allowed values: any text.

domain
Sending domain (e.g. mg.example.com). Path {domain}.
This setting is required.
Allowed values: any text.

Region
Mailgun API host for the account's region, without scheme; substituted into baseUrl
https://{region}. EXACT: api.mailgun.net (US, default), api.eu.mailgun.net (EU),
api.au.mailgun.net (AU). A domain only works on the region it was created in. Example:
api.eu.mailgun.net.
This setting is required. The default is api.mailgun.net.
Allowed values: api.mailgun.net, api.eu.mailgun.net, or api.au.mailgun.net.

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
