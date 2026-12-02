MESSAGEBIRD

What this node is for
Bird (formerly MessageBird) via the current regional platform API. Base
https://{platform_host} (default us1.platform.bird.com).

How it works
Docs: https://bird.com/en-us/docs/guides/sms/sending-sms and
https://bird.com/en-us/docs/guides/authentication. Auth: Bearer bk_{region}_… key
(config key access_key kept). Send is POST /v1/sms/messages with to, from, text,
category. Legacy rest.messagebird.com + AccessKey / originator / body / recipients / GET
/balance are retired, see README. Sender-ID and category rules vary by country. this
node (api_spec.json). OUTPUT is {status,http_status,data} or {error}. Inbound webhooks:
selecting the :listen operation (listen) via webhook_key ($webhookKeyRef) blocks the
canvas INPUT port and compiles as a webhook-triggered Message Start (or binds to any
Activity's MESSAGE Boundary Event). The host comes from the settings, because the
definition does not fix a single address. The access_key setting is sent in the
Authorization header as a bearer token. If timeout_seconds is empty, the call waits 25
seconds. Each operation does one call. The public Bird SMS guide also documents batch
send at POST /v1/sms/batches, and a free-text send needs to, from, text, and category.
This node sends one message with POST /v1/sms/messages. Category on the public guide is
transactional, marketing, authentication, or service. The category values on this node
are the ones the product accepts.

send-sms
Sends POST /v1/sms/messages. This call needs to, from, text, category.

listen
listen waits for an inbound event. It does not send an outbound HTTP call. Use it when
the workflow should start or resume from that event.

Input port: input
This port is required. One MessageBird operation. Set operation plus the fields that
operation needs. Do not put secrets on this port. File payloads are type file. Example:
{"operation":"send-sms"}.

operation
Which official call to run. EXACT values: send-sms, listen. get-balance was removed (no
SMS-key balance on platform.bird.com). listen (:listen role) is configured on the node
via webhook_key ($webhookKeyRef) for inbound webhooks (blocks the canvas INPUT port).
Example: first verb.
This field is required. The default is send-sms.
Allowed values: any text.

to
Destinations E.164 for send-sms. Official to. Example: ["+15551234567"].
This field is optional. The default is an empty list.
Allowed values: a list.

from
Originator for send-sms. Official from. Also config default.
This field is optional.
Allowed values: any text.

text
SMS body for send-sms. Official text.
This field is optional.
Allowed values: any text.

category
SMS category. Typical: transactional, promotional. Also config.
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
Default operation when INPUT omits operation. EXACT: send-sms, listen. get-balance was
removed (no SMS-key wallet read on platform.bird.com). Selecting listen (:listen role)
reveals webhook_key ($webhookKeyRef), blocks the canvas INPUT port, and compiles as a
webhook-triggered Message Start or Activity MESSAGE Boundary Event.
This setting is required. The default is send-sms.
Allowed values: send-sms (Send SMS) or listen (Listen (Incoming)), which waits for an
inbound event.

Bird API key
Stored name: access_key. Current Bird workspace key (bk_us1_… or bk_eu1_…). Header
Authorization: Bearer. Config shortCode access_key is unchanged so existing secrets keep
working. Legacy AccessKey values for rest.messagebird.com will 401. StudioQuack secret.
Never log. Never put on INPUT.
This setting is required.
Allowed values: a secret value.

from (sender)
Stored name: from. Default sender when input omits from. E.164, short code, or
alphanumeric sender ID. Current Bird SMS field (replaces originator).
This setting is optional.
Allowed values: any text.

SMS category
Stored name: category. Default category when input omits category. Required on a
free-text send. EXACT examples: transactional, marketing, authentication.
This setting is required. The default is transactional.
Allowed values: any text.

Platform host
Stored name: platform_host. Regional Bird host without scheme. Must match the key
prefix: bk_us1_ → us1.platform.bird.com; bk_eu1_ → eu1.platform.bird.com. Wrong region
returns 421.
This setting is required. The default is us1.platform.bird.com.
Allowed values: any text.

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
