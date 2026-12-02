GOTIFY

What this node is for

This node pushes a notification to a Gotify server you host, and it can list or delete messages stored there. Create a message with an application token. List or delete with a client token. Both are sent in the X-Gotify-Key header from the same setting. app_token sends; listing may require a client token (same header). Inbound provider events are workflow message events (operation listen), not a Webhook node.

How it works

The credential in settings is sent in the X-Gotify-Key header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port.

create-message
Sends POST https://{host}/message. You must send message.

list-messages
Sends GET https://{host}/message. No input field is required beyond the settings.

delete-message
Sends DELETE https://{host}/message/{id}. You must send id.

Input port: input

This port is required. Send one object. One Gotify operation. Set operation plus the fields that operation needs. Do not put secrets on this port. Example: {"operation":"create-message"}.

operation
Which official call to run. EXACT values: create-message or list-messages or delete-message. listen / send-and-wait are an incoming event, this node does not open a socket; use a workflow message start/catch/boundary event. Example: first verb.
Required. Text.
Allowed values: create-message, list-messages, or delete-message.

message
Notification body.
Optional. Text. Required when you run create-message.
Allowed values: Text this field accepts. Leave it empty to omit it.

title
Optional title.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

priority
Gotify priority integer.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

id
Message id for delete-message.
Optional. Text. Required when you run delete-message.
Allowed values: Text this field accepts. Leave it empty to omit it.

extras
Extra data for the notification. Gotify expects a JSON object, and only on a JSON create call. This node defines extras as text, so send the JSON as text. The node definition is what the product accepts. The node sends it in the JSON body for create-message. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

limit
How many messages to return. The node sends it in the query string for list-messages. Leave it blank to omit it.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

since
Return messages after this id. The node sends it in the query string for list-messages. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Result object. Success: {status:'ok', http_status, data}. Ingress operations return a message telling the operator to use a workflow message event. Secrets never appear. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Present on HTTP success. EXACT: ok.
Present when the result includes it. Text.
Allowed values: ok.

http_status
Upstream HTTP status. Example: 200.
Present when the result includes it. Number.
Allowed values: A number.

data
Parsed JSON body from the provider, or raw text if not JSON. Never contains secrets.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Default operation when input omits operation. EXACT: create-message, list-messages, delete-message. listen/send-and-wait instruct the operator to use workflow message events.
Required. Choice. Default is create-message.
Allowed values: create-message, list-messages, or delete-message.

App token
Stored as app_token. Gotify application token (X-Gotify-Key) for create-message. Use a client token to list/delete. StudioQuack secret. Never log. Never put on input.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

host
Gotify host (no scheme), e.g. gotify.example.com.
Required. Text.
Allowed values: Text this field accepts.

Default priority
Default message priority 0 to 10 when input priority is empty. create-message.
Optional. Number. Default is 0.
Allowed values: A number. Leave it empty to omit it.

Timeout (seconds)
Stored as timeout_seconds. Connect+read timeout for each official HTTPS call. Positive integer. Default 25. 0/blank then 25.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

When the call fails

Secrets never appear. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
