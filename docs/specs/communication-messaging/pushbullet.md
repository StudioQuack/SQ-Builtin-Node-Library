PUSHBULLET

What this node is for
Pushbullet via the official Pushbullet API v2. Base https://api.pushbullet.com/v2.

How it works
Docs: https://docs.pushbullet.com/. Account token sees all devices. listen = websocket
tickle is not opened, BPMN message events for inbound pushes. this node (api_spec.json).
OUTPUT is {status,http_status,data} or {error}. Inbound provider events are BPMN message
events (operation listen), not a Webhook node. The usual host is
https://api.pushbullet.com/v2. The access_token setting is sent in the Authorization
header as a bearer token. If timeout_seconds is empty, the call waits 25 seconds. Each
operation does one call. The public Pushbullet API creates a push at POST /v2/pushes
with a bearer token. This node calls that API for the push operations listed here.

create-push
Sends POST https://api.pushbullet.com/v2/pushes. This call has no required input fields
of its own.

list-pushes
Sends GET https://api.pushbullet.com/v2/pushes. This call has no required input fields
of its own.

update-push
Sends POST https://api.pushbullet.com/v2/pushes/{iden}. This call needs iden, dismissed.

delete-push
Sends DELETE https://api.pushbullet.com/v2/pushes/{iden}. This call needs iden.

listen
listen waits for an inbound event. It does not send an outbound HTTP call. Use it when
the workflow should start or resume from that event.

Input port: input
This port is required. One Pushbullet operation. Set operation plus the fields that
operation needs. Do not put secrets on this port. Example: {"operation":"create-push"}.

operation
Which official call to run. EXACT values: create-push, list-pushes, update-push,
delete-push, listen. listen / send-and-wait are kind:ingress, the handler does not open
a socket; use a BPMN message start/catch/boundary event. Example: first verb.
This field is required. The default is create-push.
Allowed values: any text.

type
Push type for create-push. EXACT: note, link, file (link also needs url). Example: note.
This field is optional.
Allowed values: any text.

title
Push title. Purpose: operation input. Omit when unused.
This field is optional.
Allowed values: any text.

body
Push body. Purpose: operation input. Omit when unused.
This field is optional.
Allowed values: any text.

iden
Push iden. Purpose: operation input. Omit when unused.
This field is optional.
Allowed values: any text.

url
Link URL for create-push; required when type is link. Example:
https://example.com/report.
This field is optional.
Allowed values: any text.

email
Request-body parameter email for operation: create-push.
This field is optional.
Allowed values: any text.

channel_tag
Request-body parameter channel_tag for operation: create-push.
This field is optional.
Allowed values: any text.

device_iden
Request-body parameter device_iden for operation: create-push.
This field is optional.
Allowed values: any text.

active
Query-string parameter active for operation: list-pushes.
This field is optional.
Allowed values: yes or no.

cursor
Query-string parameter cursor for operation: list-pushes.
This field is optional.
Allowed values: any text.

limit
Query-string parameter limit for operation: list-pushes.
This field is optional.
Allowed values: a number.

dismissed
update-push: set true to mark the push dismissed (the only field Pushbullet lets you
update). Example: true.
This field is optional.
Allowed values: yes or no.

Output port: output
This port is required. Result object. Success: {status:'ok', http_status, data}. Ingress
operations return a message telling the operator to use a BPMN message event. Secrets
never appear. Errors raise a BPMN error for the error boundary event (INVALID_INPUT,
AUTH_FAILED, RATE_LIMITED, HTTP_status, REQUEST_FAILED); secrets are redacted.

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
Default operation when INPUT omits operation. EXACT: create-push, list-pushes,
update-push, delete-push, listen. listen/send-and-wait instruct the operator to use BPMN
message events.
This setting is required. The default is create-push.
Allowed values: create-push, list-pushes, update-push, delete-push, or listen.

Access token
Stored name: access_token. Pushbullet access token. Header Authorization: Bearer.
StudioQuack secret. Never log. Never put on INPUT.
This setting is required.
Allowed values: a secret value.

Timeout (seconds)
Stored name: timeout_seconds. Connect+read timeout for each official HTTPS call.
Positive integer. Default 25. 0/blank → 25.
This setting is optional. The default is 25.
Allowed values: a number.

When the call fails
When the call fails, read the output and the run error. A success includes status. The
vendor body is in data when the call succeeds. Check every required setting, every
required input field, the host, and the credential. A rate limit or an HTTP error from
the vendor stops the call. The error text should not contain the secret.
