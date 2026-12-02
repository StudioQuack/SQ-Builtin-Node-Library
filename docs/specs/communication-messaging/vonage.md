VONAGE

What this node is for

Vonage uses the Vonage Messages API. Official operations are POST /v1/messages (send)
and PATCH /v1/messages/{message_uuid} (update status). get-message GET was removed, it
is not in the Messages API. Local telecom rules apply.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node uses HTTP basic authentication. The username is the API key. The password is the API
secret.

Calls go to https://api.nexmo.com/v1.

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

Vonage documents POST /v1/messages for SMS. An application JWT is another way to sign
in. This node does not create a JWT. It sends the API key and secret as basic
authentication.

Operations

send-sms
Outbound SMS (channel=sms, message_type=text). The node calls POST
https://api.nexmo.com/v1/messages. Required: to, from, and text. The body also includes
channel, message_type, ttl, and webhook_url when those values are set. The node always
sends channel to sms and message_type to text. The body is JSON.

listen
Listen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
One Vonage operation. Set operation plus the fields that operation needs.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: send-sms (Send SMS) and listen (Listen (Incoming)). Default is send-sms.

to
Recipient phone number in E.164 format, required by send-sms (leading + optional).
Example: 15551234567. Required for send-sms.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

from
Sender ID for send-sms (required): a Vonage virtual number or an alphanumeric sender ID
where the country allows it. Example: 15557654321. Required for send-sms.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

text
SMS text for send-sms (required; sent with fixed channel sms and message_type text).
Example: Hello. Required for send-sms.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

ttl
Message TTL seconds. send-sms. Example: 60000.
https://developer.vonage.com/en/api/messages. Used when the operation is send-sms.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

webhook_url
Status webhook URL. send-sms. Used when the operation is send-sms.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Output port: output

You receive one object. Result object. Success: {status:'ok', http_status, data}.

status
Present on HTTP success.
Returned with the result. The value is text.
Allowed values: ok.

http_status
Upstream HTTP status. Example: 200. Vendor status (429 rate limit).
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
Default operation when INPUT omits operation. get-message GET was removed (not in the
Messages API). Selecting listen reveals webhook_key (the webhook key), blocks the input
port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary
Event.
Required. The value is one of the listed choices.
Allowed values: send-sms (Send SMS) and listen (Listen (Incoming)). Default is send-sms.

API secret
Stored as api_secret. Vonage API secret. HTTP Basic with api_key. Do not put it on the
input.
Required. The value is a secret.
Allowed values: a secret. There is no default.

API key
Stored as api_key. Vonage API key used as HTTP Basic username, paired with api_secret.
Do not put it on the input.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Timeout (seconds)
Stored as timeout_seconds. Connect+read timeout for each official HTTPS call. Positive
integer. Default 25. Blank or 0 uses 25.
Optional. The value is a number.
Allowed values: a number. Default is 25.

Webhook Key
Stored as webhook_key. The webhook key that routes an inbound call to this node.
Optional. The value is a webhook key.
Allowed values: a webhook key. Leave it empty to omit it.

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
