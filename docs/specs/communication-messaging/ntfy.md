NTFY

What this node is for
ntfy via the official ntfy HTTP API. Base https://ntfy.sh.

How it works
Docs: https://docs.ntfy.sh/publish/. Self-host: this node host is ntfy.sh. Public topics
are secrets. listen = JSON/SSE subscribe is not a long-poll on this node, BPMN message
events. this node (api_spec.json). OUTPUT is {status,http_status,data}. Attachments use
type file (ref-id). Inbound provider events are BPMN message events (operation listen),
not a Webhook node. The usual host is https://ntfy.sh. The access_token setting is sent
in the Authorization header as a bearer token. If timeout_seconds is empty, the call
waits 25 seconds. Each operation does one call. The public ntfy publish docs allow a
public topic with no token. This node uses the access token setting when you fill it,
and the host in its settings. The default host in the definition is https://ntfy.sh.

publish
Sends POST https://ntfy.sh/{topic}. This call needs topic.

listen
listen waits for an inbound event. It does not send an outbound HTTP call. Use it when
the workflow should start or resume from that event.

Input port: input
This port is required. One ntfy operation. Set operation plus the fields that operation
needs. Do not put secrets on this port. File payloads are type file. Example:
{"operation":"publish"}.

operation
Which official call to run. EXACT values: publish, listen. listen / send-and-wait are
kind:ingress, the handler does not open a socket; use a BPMN message
start/catch/boundary event. Example: first verb.
This field is required. The default is publish.
Allowed values: any text.

topic
Topic path segment for publish (required on INPUT or instance config topic when
publishing). Example: backups.
This field is optional.
Allowed values: any text.

message
Notification body. Example: Backup finished.
This field is optional.
Allowed values: any text.

title
Notification title.
This field is optional.
Allowed values: any text.

priority
Priority 1 to 5 (5 max). Example: 3.
This field is optional. The default is 3.
Allowed values: a number.

tags
Comma-separated tags / emojis. Example: warning,loudspeaker.
This field is optional.
Allowed values: any text.

click
URL opened when the notification is clicked.
This field is optional.
Allowed values: any text.

attach
Attachment URL.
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
Default operation when INPUT omits operation. EXACT: publish, listen.
listen/send-and-wait instruct the operator to use BPMN message events.
This setting is required. The default is publish.
Allowed values: publish or listen.

Access token
Stored name: access_token. ntfy access token (Bearer) or leave blank only for public
self-host topics you intend to be world-writable. StudioQuack secret. Never log. Never
put on INPUT.
This setting is required.
Allowed values: a secret value.

topic
Default topic. Public topics on ntfy.sh are guessable, use access tokens.
This setting is optional.
Allowed values: any text.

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
