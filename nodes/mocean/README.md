MOCEAN

What this node is for

Use Mocean for Mocean REST API. Mocean via the official Mocean REST API.

How it works

Base https://rest.moceanapi.com/rest/2. APAC sender-ID rules. The node sends mocean-api-secret
as a query parameter. Calls go to https://rest.moceanapi.com/rest/2. Choose the operation in
settings, or send operation on the input to override it for one run. Fill the fields that
operation needs. Secrets stay in settings. Do not put them on the input.

Operations

send-sms
The call is POST /sms. Required on this operation: mocean-to, mocean-text. Query fields:
mocean-api-key. Body fields: mocean-from, mocean-to, mocean-text.

send-voice
The call is POST /voice/dial. Required on this operation: mocean-to. Body fields: mocean-from,
mocean-to, mocean-command.

Input port: input

This port is required. Send one object. One Mocean operation. Set operation plus the fields that
operation needs. Do not put secrets on this port. File payloads are type file. Example:
{"operation":"send-sms"}.

operation
Which official call to run. Accepted values: send-sms or send-voice. listen / send-and-wait are
kind:ingress, the handler does not open a socket; use a BPMN message start/catch/boundary event.
Example: first verb.
Required. Text. The stored default is send-sms.
Allowed values: send-sms or send-voice.

mocean-to
Destination MSISDN for send-sms / send-voice. Example: 60123456789.
Optional. Text.
Allowed values: text, as described above.

mocean-from
Sender id. Example: MOCEAN.
Optional. Text.
Allowed values: text, as described above.

mocean-text
SMS body for send-sms.
Optional. Text.
Allowed values: text, as described above.

mocean-command
Voice command JSON/string for send-voice.
Optional. Text.
Allowed values: text, as described above.

Output port: output

You receive one object on this port. Result object. Success: {status:'ok', http_status, data}.
Ingress operations return a message telling the operator to use a BPMN message event. Secrets
never appear. A failed call raises an error the workflow can catch on an error boundary.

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
send-sms, send-voice. listen/send-and-wait instruct the operator to use BPMN message events.
Required. A choice. The stored default is send-sms.
Allowed values: send-sms, send-voice.

API secret
The stored name is mocean-api-secret. Mocean API secret. Sent as query mocean-api-secret (this
node query auth). a secret stored on the node. Never log. Never put on input.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

mocean-api-key
The stored name is mocean-api-key. Mocean API key (query mocean-api-key). Pair with secret.
Required. Text.
Allowed values: text, as described above.

Timeout (seconds)
The stored name is timeout_seconds. Connect+read timeout for each official HTTPS call. Positive
integer. Default 25. 0/blank becomes 25.
Optional. A number. The stored default is 25.
Allowed values: a number, as described above.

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
