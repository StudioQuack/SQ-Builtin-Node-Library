SIGNL4

What this node is for

SIGNL4 via the official SIGNL4 inbound / resolve webhook API. Base On-call alerting, not general chat. Team secret is part of the URL. Treat as a secret. This node (the operation list). OUTPUT is {status,http_status,data} or {error}. Attachments use type file (ref-id). Inbound provider events are workflow message events (operation listen), not a Webhook node.

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://connect.signl4.com/webhook. The node does not use an Authorization scheme. The team_secret setting is applied in the path, the body, or the form, depending on the operation.

SIGNL4 documents a POST to the webhook path that includes the team secret. A 201 response means the event was accepted.

Operations

send-alert

Sends POST to /{team_secret}. Body fields: title, message, X-S4-Service, X-S4-Location, X-S4-AlertingScenario, X-S4-ExternalID, X-S4-Filtering, X-S4-Status. Body format: application/json.

resolve-alert

Sends POST to /{team_secret}. Required input: X-S4-ExternalID. Body fields: title, message, X-S4-Status, X-S4-ExternalID. Body format: application/json.

Input port: input

This port is required. Send one object. One SIGNL4 operation. Set operation plus the fields that operation needs. Do not put secrets on this port. File payloads are type file. Example: {"operation":"send-alert"}.

operation
Which official call to run. listen / send-and-wait are an inbound event. the does not open a socket; use a workflow message start/catch/boundary event. Example: first verb.
Required.
Allowed values: send-alert or resolve-alert.

title
Alert title. send-alert / resolve-alert.
Optional.
Allowed values: text.

message
Alert body. send-alert / resolve-alert.
Optional.
Allowed values: text.

X-S4-Status
SIGNL4 status. new (default) or resolved. resolve-alert should send resolved.
Optional.
Allowed values: text.

X-S4-Service
Service name for send-alert.
Optional.
Allowed values: text.

X-S4-Location
Latitude,longitude for send-alert. Example: 47.8,13.0.
Optional.
Allowed values: text.

X-S4-AlertingScenario
send-alert scenario. single_ack or multi_ack or emergency.
Optional.
Allowed values: text.

X-S4-ExternalID
Your correlation id. Required on resolve-alert so SIGNL4 can match the open alert.
Optional.
Allowed values: text.

X-S4-Filtering
send-alert X-S4-Filtering. true applies team event filters.
Optional.
Allowed values: true or false.

Output port: output

You receive one object on this port when the node finishes. Result object. Success: {status:'ok', http_status, data}. an inbound event operations return a message telling the operator to use a workflow message event. Secrets never appear. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
Present on HTTP success.
Optional.
Allowed values: ok.

http_status
Upstream HTTP status. Example: 200.
Optional.
Allowed values: a number.

data
Parsed JSON body from the provider, or raw text if not JSON. Never contains secrets.
Optional.
Allowed values: an object.

Settings

Operation
Default operation when INPUT omits operation. listen/send-and-wait instruct the operator to use workflow message events.
Required.
Default: send-alert.
Allowed values: send-alert or resolve-alert.

team_secret
Team secret (webhook path segment). StudioQuack secret.
Required.
Allowed values: a secret. Do not put this value on the input port.

Timeout (seconds)
Connect+read timeout for each official HTTPS call. Positive integer. Default 25. 0/blank becomes 25.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
