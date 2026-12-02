Pushbullet

What this node is for

Pushbullet via the official Pushbullet API v2. Base https://api.pushbullet.com/v2. Docs: https://docs.pushbullet.com/.

How it works

The node calls https://api.pushbullet.com/v2. The credential is sent as a bearer token and stays on the node. Do not put it on the input. The default wait is 25 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. create-push sends POST /pushes. Body fields: type, title, body, url, email, channel_tag, device_iden. list-pushes sends GET /pushes. Query fields: active, cursor, limit. update-push sends POST /pushes/{iden}. Required fields: iden, dismissed. Body fields: dismissed. delete-push sends DELETE /pushes/{iden}. Required fields: iden.

listen does not call the service over HTTP. It receives an inbound event. Start the workflow from a message event. The input port is not the HTTP request for that run.

Input port: input

This port is required. One Pushbullet operation. Set operation plus the fields that operation needs. Do not put secrets on this port. Example: {"operation":"create-push"}.

operation

Which official call to run. EXACT values: create-push, list-pushes, update-push, delete-push, listen. listen / send-and-wait are kind:ingress, the handler does not open a socket; use a BPMN message start/catch/boundary event. Example: first verb.
Text. Required. Default: create-push.

type

Push type for create-push. EXACT: note, link, file (link also needs url). Example: note.
Text. Optional. Used by create-push.

title

Push title. Purpose: operation input. Omit when unused.
Text. Optional. Used by create-push.

body

Push body. Purpose: operation input. Omit when unused.
Text. Optional. Used by create-push.

iden

Push iden. Purpose: operation input. Omit when unused.
Text. Optional. Required for update-push, delete-push.

url

Link URL for create-push; required when type is link. Example: https://example.com/report.
Text. Optional. Used by create-push.

email

Request-body parameter email for operation: create-push.
Text. Optional. Used by create-push.

channel_tag

Request-body parameter channel_tag for operation: create-push.
Text. Optional. Used by create-push.

device_iden

Request-body parameter device_iden for operation: create-push.
Text. Optional. Used by create-push.

active

Query-string parameter active for operation: list-pushes.
Boolean. Optional. Used by list-pushes.

cursor

Query-string parameter cursor for operation: list-pushes.
Text. Optional. Used by list-pushes.

limit

Query-string parameter limit for operation: list-pushes.
Number. Optional. Used by list-pushes.

dismissed

update-push: set true to mark the push dismissed (the only field Pushbullet lets you update). Example: true.
Boolean. Optional. Required for update-push.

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

Default operation when INPUT omits operation. EXACT: create-push, list-pushes, update-push, delete-push, listen. listen/send-and-wait instruct the operator to use BPMN message events.
Stored as operation. Required. Choice. Default: create-push. Allowed values: create-push, list-pushes, update-push, delete-push, listen.

Access token

Pushbullet access token. Header Authorization: Bearer. StudioQuack secret. Never log. Never put on INPUT.
Stored as access_token. Required. Secret.

Timeout (seconds)

Connect+read timeout for each official HTTPS call. Positive integer. Default 25. 0/blank to 25.
Stored as timeout_seconds. Optional. Number. Default: 25.

When the call fails

Result object. Success: {status:'ok', http_status, data}. Ingress operations return a message telling the operator to use a BPMN message event. Secrets never appear. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
