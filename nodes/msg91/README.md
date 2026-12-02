MSG91

What this node is for

Use MSG91 for MSG91 Flow / SMS API. MSG91 via the official MSG91 Flow / SMS API.

How it works

Base https://control.msg91.com/api/v5. India DLT / sender-ID rules. The node sends authkey on
the authkey header. Calls go to https://control.msg91.com/api/v5. Choose the operation in
settings, or send operation on the input to override it for one run. Fill the fields that
operation needs. Secrets stay in settings. Do not put them on the input.

Operations

send-sms
The call is POST /flow. Required on this operation: template_id, recipients. Body fields:
template_id, short_url, realTimeResponse, recipients.

send-sms
The call is POST /flow. Required on this operation: template_id, recipients. Body fields:
template_id, short_url, realTimeResponse, recipients.

Input port: input

This port is required. Send one object. One MSG91 operation. Set operation plus the fields that
operation needs. Do not put secrets on this port. File payloads are type file. Example:
{"operation":"send-sms"}.

template_id
DLT/flow template id for send-sms POST /flow. Example: 6e0b3xxxx.
Optional. Text.
Allowed values: text, as described above.

recipients
Recipients list [{mobiles, VAR1, …}] matching the template variables.
Optional. A list.
Allowed values: a list, as described above.

short_url
Whether to shorten URLs in the template. Example: 0 or 1.
Optional. Text.
Allowed values: text, as described above.

realTimeResponse
1 to wait for the provider response. Example: 1.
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

Auth key
The stored name is authkey. MSG91 authkey header. a secret stored on the node. Never log. Never
put on input.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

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
