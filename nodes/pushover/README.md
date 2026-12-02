Pushover

What this node is for

Pushover via the official Pushover Message API v1. Base https://api.pushover.net/1. Docs: https://pushover.net/api.

How it works

The node calls https://api.pushover.net/1. The secret stored as token is sent as a query parameter and stays on the node. Do not put it on the input. The default wait is 25 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. push sends POST /messages.json. Required fields: message. Query fields: token. Body fields: token, user, message, title, priority, retry, expire, sound, device, url. list-sounds sends GET /sounds.json. Query fields: token.

Input port: input

This port is required. One Pushover operation. Set operation plus the fields that operation needs. Do not put secrets on this port. Example: {"operation":"push"}.

operation

Which official call to run. EXACT values: push, list-sounds. listen / send-and-wait are kind:ingress, the handler does not open a socket; use a BPMN message start/catch/boundary event. Example: first verb.
Text. Required. Default: push.

message

Notification body (required for push). Purpose: operation input. Omit when unused.
Text. Optional. Required for push.

title

Optional title. Purpose: operation input. Omit when unused.
Text. Optional. Used by push.

priority

2 .. 2. Emergency (2) requires retry ≥30 and expire ≤10800. Purpose: operation input. Omit when unused.
Number. Optional. Used by push. Default: 0.

retry

Emergency retry seconds (min 30). Purpose: operation input. Omit when unused.
Number. Optional. Used by push. Default: 0.

expire

Emergency expire seconds (max 10800). Purpose: operation input. Omit when unused.
Number. Optional. Used by push. Default: 0.

sound

Sound name from list-sounds. Purpose: operation input. Omit when unused.
Text. Optional. Used by push.

url

Request-body parameter url for operation: push.
Text. Optional. Used by push.

Output port: output

This port is required. Result object. Success: {status:'ok', http_status, data}. Ingress operations return a message telling the operator to use a BPMN message event. Secrets never appear. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted.

status

Present on HTTP success. EXACT: ok.
Text. Optional.

http_status

Upstream HTTP status. Example: 200.
Number. Optional. Default: 0.

data

Parsed JSON body from the provider, or raw text if not JSON. Never contains secrets.
Object. Optional.

Settings

Operation

Default operation when INPUT omits operation. EXACT: push, list-sounds. listen/send-and-wait instruct the operator to use BPMN message events.
Stored as operation. Required. Choice. Default: push. Allowed values: push, list-sounds.

Application token

Pushover application API token. Query/body token. StudioQuack secret. Never log. Never put on INPUT.
Stored as token. Required. Secret.

user

Recipient user or group key (30 chars). Form/query user. StudioQuack secret.
Stored as user. Required. Secret.

device

Optional default device name.
Stored as device. Optional. Text.

Timeout (seconds)

Connect+read timeout for each official HTTPS call. Positive integer. Default 25. 0/blank to 25.
Stored as timeout_seconds. Optional. Number. Default: 25.

When the call fails

Result object. Success: {status:'ok', http_status, data}. Ingress operations return a message telling the operator to use a BPMN message event. Secrets never appear. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
