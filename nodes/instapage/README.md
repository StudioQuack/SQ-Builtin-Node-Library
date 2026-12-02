INSTAPAGE

What this node is for

This node receives an Instapage form-submit webhook. Instapage also publishes a REST API for pages and leads. This node does not call that API. Instapage inbound form-submit webhook ingress. Inbound webhooks: selecting the :listen operation (trigger.listen) via webhook_key (the webhook key) + provider signing/verification config (webhook_secret, webhook_header_name) hides the input port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

Select the listen operation, set the webhook key, and set the secret Instapage sends in the Authorization header. You can change that header name. The input port is not used for the incoming form event. The event arrives on the output port. Do not log the form contents.

trigger.listen
Incoming webhook. The node does not call the provider. Set the webhook key and the provider secret in settings. The event arrives on the output port.

Input port: input

This port is required. Send one object. Blocked on the canvas when trigger.listen (:listen role) is active; inbound Instapage webhooks route via webhook_key (the webhook key) and emit normalized event data on output.

Output port: output

This port is required. You receive one object. Inbound Instapage webhook events (:listen) emit normalized event data on output. Secrets never appear. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

http_status
Upstream status code.
Present when the result includes it. Number.
Allowed values: A number.

data
Provider JSON. Secrets never included.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Stored as operation. Operation to run. Selecting trigger.listen (:listen role) reveals webhook_key (the webhook key) and provider verification fields (webhook_secret, webhook_header_name), hides the input port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required. Choice. Default is trigger.listen.
Allowed values: trigger.listen (Listen (Incoming)).

Webhook Key
Stored as webhook_key. Engine Node-scoped API Key binding (the webhook key) routing inbound HTTP webhooks to this node via full URL key (.../the webhook address for this node webhook key) or X-SQ-WEBHOOK-KEY header (verified alongside the provider's secret header).
Optional. Webhook key.
Allowed values: The webhook key issued for this node.

Webhook Bearer Token
Stored as webhook_secret. Provider webhook secret verified in constant time against inbound header Authorization. Never logged.
Optional. Secret text.
Allowed values: Secret text. Keep it in settings.

Webhook Auth Header Name
Stored as webhook_header_name. HTTP header name carrying the provider webhook secret (default: Authorization).
Optional. Text. Default is Authorization.
Allowed values: Text this field accepts. Leave it empty to omit it.

When the call fails

A webhook secret that does not match the Authorization header is rejected. Check the header name if Instapage is not using Authorization. The form body is left out of logs.
