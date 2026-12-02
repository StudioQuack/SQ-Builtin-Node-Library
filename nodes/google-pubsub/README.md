GOOGLE PUB/SUB

What this node is for

This node publishes messages to a Cloud Pub/Sub topic and pulls messages from a subscription. Inbound webhooks: selecting the :listen operation (trigger.listen) via webhook_key (the webhook key) + provider signing/verification config (webhook_secret, webhook_header_name) hides the input port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

The node calls https://pubsub.googleapis.com. The access token in settings is sent as a Bearer authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port. Listen operations do not call the provider. An incoming webhook starts the workflow, and the event is on the output port.

topic.publish
Sends POST https://pubsub.googleapis.com/v1/projects/{projectId}/topics/{topic}:publish. You must send projectId, topic, and messages.

subscription.pull
Sends POST https://pubsub.googleapis.com/v1/projects/{projectId}/subscriptions/{subscription}:pull. You must send projectId, subscription, and maxMessages.

trigger.listen
Incoming webhook. The node does not call the provider. Set the webhook key and the provider secret in settings. The event arrives on the output port.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put oauth_access_token here. Example: {"operation":"topic.publish","topic":"orders","messages":[{"data":"base64"}]}.

operation
Overrides config operation when non-blank. EXACT: topic.publish or subscription.pull or trigger.listen. Do not put oauth_access_token here. trigger.listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (hides the input port). Example: 'topic.publish'.
Optional. Text.
Allowed values: topic.publish (Topic Publish), subscription.pull (Subscription Pull), or trigger.listen (Listen (Incoming)).

topic
Topic id (not the full resource name). Path {topic}.
Optional. Text. Required when you run topic.publish.
Allowed values: Text this field accepts. Leave it empty to omit it.

subscription
Subscription id. Path {subscription}.
Optional. Text. Required when you run subscription.pull.
Allowed values: Text this field accepts. Leave it empty to omit it.

messages
Official PubsubMessage array. Each data must be Base64. Optional attributes, orderingKey.
Optional. List. Required when you run topic.publish.
Allowed values: A list. Leave it empty to omit it.

maxMessages
Unary pull batch size. Official required positive integer. Default 1 if omitted server-side may 400, send a number.
Optional. Number. Required when you run subscription.pull.
Allowed values: A number. Leave it empty to omit it.

returnImmediately
PullRequest.returnImmediately. subscription.pull. true returns even when the backlog is empty (discouraged).
Optional. Yes or no.
Allowed values: Yes or no.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (provider JSON). Inbound webhook events (:listen) emit normalized event data on output. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

http_status
Upstream status code.
Present when the result includes it. Number.
Allowed values: A number.

data
Provider JSON. Never includes secrets.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Default operation when input.operation is blank. EXACT: topic.publish or subscription.pull or trigger.listen. Selecting trigger.listen (:listen role) reveals webhook_key (the webhook key) and provider verification fields (webhook_secret, webhook_header_name), hides the input port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required. Choice. Default is topic.publish.
Allowed values: topic.publish (Topic Publish), subscription.pull (Subscription Pull), or trigger.listen (Listen (Incoming)).

OAuth access token
Stored as oauth_access_token. Google OAuth 2.0 access token. Sent as Authorization: Bearer. StudioQuack secret. Never on input. Operator-supplied; this node does not run an OAuth UI or JWT grant.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Project ID
GCP project id in the resource path projects/{projectId}/…
Required. Text.
Allowed values: Text this field accepts.

Default topic
Default topic id (not the full name) when input topic is empty. topic.publish.
Optional. Text. Required when you run topic.publish.
Allowed values: Text this field accepts. Leave it empty to omit it.

Default subscription
Default subscription id when input subscription is empty. subscription.pull.
Optional. Text. Required when you run subscription.pull.
Allowed values: Text this field accepts. Leave it empty to omit it.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 then 25. Keep below the daemon invoke budget.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

Webhook Key
Stored as webhook_key. Engine Node-scoped API Key binding (the webhook key) routing inbound HTTP webhooks to this node via full URL key (.../the webhook address for this node webhook key) or X-SQ-WEBHOOK-KEY header (verified alongside the provider's secret header).
Optional. Webhook key.
Allowed values: The webhook key issued for this node.

Pub/Sub Push Auth Token
Stored as webhook_secret. Provider webhook secret verified in constant time against inbound header Authorization. Never logged.
Optional. Secret text.
Allowed values: Secret text. Keep it in settings.

Webhook Auth Header Name
Stored as webhook_header_name. HTTP header name carrying the provider webhook secret (default: Authorization).
Optional. Text. Default is Authorization.
Allowed values: Text this field accepts. Leave it empty to omit it.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
