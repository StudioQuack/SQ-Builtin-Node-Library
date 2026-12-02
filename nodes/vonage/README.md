VONAGE

What this node is for

Vonage via the official Vonage Messages API. Base https://api.nexmo.com/v1.
https://developer.vonage.com/en/api/messages. Official operations are POST /v1/messages
(send) and PATCH /v1/messages/{message_uuid} (update status). get-message GET was
removed, it is not in the Messages API. Local telecom rules apply. JWT application auth
is an alternative the engine does not mint, supply Basic api_key:api_secret. OUTPUT is
{status,http_status,data} or {error}.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://api.nexmo.com/v1. The call uses HTTP basic authentication. The
username is API key. The password is API secret. On success the output has status ok,
the HTTP status, and data with the parsed body. Leave optional fields blank when you are
not using them. Keep credentials in the settings. A listen or trigger operation does not
call the vendor. The input port is not used. Set the webhook key. The event starts a
message event.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

send-sms

POST https://api.nexmo.com/v1/messages. Requires to, from, and text. Body fields: to,
from, channel, message_type, text, ttl, and webhook_url.

listen

This choice does not call the vendor. It receives an inbound webhook and the workflow
starts from a message event. The input port is not used on that path. Set the webhook
key so the engine can route the call.

Input port: input

This port is required. Send one object. Do not put secrets on this port. One Vonage
operation. Set operation plus the fields that operation needs. Do not put secrets on
this port. Example: {"operation":"send-sms"}.

operation

Which official call to run. Accepted values: send-sms or listen. get-message GET was
removed (not in the Messages API). Example: first verb. Required.
Allowed values: send-sms and listen.

to

Recipient phone number in E.164 format, required by send-sms (leading + optional).
Example: 15551234567. Optional here. Required for send-sms.
Allowed values: text.

from

Sender ID for send-sms (required): a Vonage virtual number or an alphanumeric sender ID
where the country allows it. Example: 15557654321. Optional here. Required for send-sms.
Allowed values: text.

text

SMS text for send-sms (required; sent with fixed channel sms and message_type text).
Example: Hello. Optional here. Required for send-sms.
Allowed values: text.

ttl

Message TTL seconds. send-sms. Example: 60000.
https://developer.vonage.com/en/api/messages Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

webhook_url

Status webhook URL. send-sms. Optional.
Allowed values: text.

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

Default operation when INPUT omits operation. Accepted values: send-sms, listen.
get-message GET was removed (not in the Messages API). Required.
Allowed values: send-sms and listen.
Default: send-sms.

API secret

Vonage API secret. HTTP Basic with api_key. StudioQuack secret. Never log. Never put on
INPUT. Store this as a credential. Do not send it on the input. Required.
Allowed values: a secret.

API key

Vonage API key used as HTTP Basic username, paired with api_secret. StudioQuack secret.
Never log. Never put on INPUT. Store this as a credential. Do not send it on the input.
Required.
Allowed values: a secret.

Timeout (seconds)

Connect+read timeout for each official HTTPS call. Positive integer. Default 25. 0/blank
→ 25. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

Webhook Key

Webhook key. The engine uses this key to route an inbound webhook to this node.
Optional.
Allowed values: a webhook key.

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
