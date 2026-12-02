GOTIFY

What this node is for
Gotify via the official Gotify REST API. Base https://.

How it works
Docs: https://gotify.net/api-docs. Self-hosted. app_token sends; listing may require a
client token (same header). Customer owns the server. this node (api_spec.json). OUTPUT
is {status,http_status,data} or {error}. Inbound provider events are BPMN message events
(operation listen), not a Webhook node. The host comes from the settings, because the
definition does not fix a single address. The app_token setting is sent in the
X-Gotify-Key header. If timeout_seconds is empty, the call waits 25 seconds. Each
operation does one call. The public Gotify API also accepts the token as a query
parameter or as Authorization Bearer, and it documents applications, users, and a
websocket stream. This node sends the X-Gotify-Key header and only creates, lists, and
deletes messages.

create-message
Sends POST {host}/message. This call needs message.

list-messages
Sends GET {host}/message. This call has no required input fields of its own.

delete-message
Sends DELETE {host}/message/{id}. This call needs id.

Input port: input
This port is required. One Gotify operation. Set operation plus the fields that
operation needs. Do not put secrets on this port. Example:
{"operation":"create-message"}.

operation
Which official call to run. EXACT values: create-message, list-messages, delete-message.
listen / send-and-wait are kind:ingress, the handler does not open a socket; use a BPMN
message start/catch/boundary event. Example: first verb.
This field is required. The default is create-message.
Allowed values: any text.

message
Notification body. Purpose: operation input. Omit when unused.
This field is optional.
Allowed values: any text.

title
Optional title. Purpose: operation input. Omit when unused.
This field is optional.
Allowed values: any text.

priority
Gotify priority integer. Purpose: operation input. Omit when unused.
This field is optional. The default is 0.
Allowed values: a number.

id
Message id for delete-message. Purpose: operation input. Omit when unused.
This field is optional.
Allowed values: any text.

extras
Request-body parameter extras for operation: create-message.
This field is optional.
Allowed values: any text.

limit
Query-string parameter limit for operation: list-messages.
This field is optional.
Allowed values: a number.

since
Query-string parameter since for operation: list-messages.
This field is optional.
Allowed values: any text.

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
Default operation when INPUT omits operation. EXACT: create-message, list-messages,
delete-message. listen/send-and-wait instruct the operator to use BPMN message events.
This setting is required. The default is create-message.
Allowed values: create-message, list-messages, or delete-message.

App token
Stored name: app_token. Gotify application token (X-Gotify-Key) for create-message. Use
a client token to list/delete. StudioQuack secret. Never log. Never put on INPUT.
This setting is required.
Allowed values: a secret value.

host
Gotify host (no scheme), e.g. gotify.example.com.
This setting is required.
Allowed values: any text.

Default priority
Stored name: priority. Default message priority 0 to 10 when INPUT priority is empty.
create-message.
This setting is optional. The default is 0.
Allowed values: a number.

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
