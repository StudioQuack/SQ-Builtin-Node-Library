MESSAGEBIRD

What this node is for

Use MessageBird for Bird SMS API. Bird (formerly MessageBird) via the current regional platform
API.

How it works

Base https://{platform_host} (default us1.platform.bird.com). Auth: Bearer bk_{region}_… key
(settings key access_key kept). The node sends access_key on the Authorization header, using the
prefix Bearer. You set the service address on the node. The catalog leaves the host blank or
fills it from settings. Choose the operation in settings, or send operation on the input to
override it for one run. Fill the fields that operation needs. Secrets stay in settings. Do not
put them on the input. The listen operation is different. The node waits for the vendor to call
in, and that callback starts the workflow. Set the webhook key for that mode.

Operations

send-sms
The call is POST /v1/sms/messages. Required on this operation: to, from, text, category. Body
fields: to, from, text, category.

listen
This operation waits for an inbound webhook. It does not send an outbound request. Put the
webhook key in settings so the callback is routed to this node. The input port is not what
starts the run.

Input port: input

This port is required. Send one object. One MessageBird operation. Set operation plus the fields
that operation needs. Do not put secrets on this port. File payloads are type file. Example:
{"operation":"send-sms"}.

operation
Which official call to run. Accepted values: send-sms or listen. get-balance was removed (no
SMS-key balance on platform.bird.com). listen (:listen role) is configured on the node via
webhook_key (the webhook key) for inbound webhooks (blocks the canvas input port). Example:
first verb.
Required. Text. The stored default is send-sms.
Allowed values: send-sms or listen.

to
Destinations E.164 for send-sms. Official to. Example: ["+15551234567"].
Optional. A list.
Allowed values: a list, as described above.

from
Originator for send-sms. Official from. Also settings default.
Optional. Text.
Allowed values: text, as described above.

text
SMS body for send-sms. Official text.
Optional. Text.
Allowed values: text, as described above.

category
SMS category. Typical: transactional or promotional. Also settings.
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
send-sms, listen. get-balance was removed (no SMS-key wallet read on platform.bird.com).
Selecting listen (:listen role) reveals webhook_key (the webhook key), blocks the canvas input
port, and starts the workflow when a webhook arrives or Activity MESSAGE Boundary Event.
Required. A choice. The stored default is send-sms.
Allowed values: send-sms (Send SMS), listen (Listen (Incoming)).

Bird API key
The stored name is access_key. Current Bird workspace key (bk_us1_… or bk_eu1_…). Header
Authorization: Bearer. Config shortCode access_key is unchanged so existing secrets keep
working. Legacy AccessKey values for rest.messagebird.com will 401. a secret stored on the node.
Never log. Never put on input.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

from (sender)
The stored name is from. Default sender when input omits from. E.164, short code, or
alphanumeric sender ID. Current Bird SMS field (replaces originator).
Optional. Text.
Allowed values: text, as described above.

SMS category
The stored name is category. Default category when input omits category. Required on a free-text
send. EXACT examples: transactional or marketing or authentication.
Required. Text. The stored default is transactional.
Allowed values: text, as described above.

Platform host
The stored name is platform_host. Regional Bird host without scheme. Must match the key prefix:
bk_us1_ to us1.platform.bird.com; bk_eu1_ to eu1.platform.bird.com. Wrong region returns 421.
Required. Text. The stored default is us1.platform.bird.com.
Allowed values: text, as described above.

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
