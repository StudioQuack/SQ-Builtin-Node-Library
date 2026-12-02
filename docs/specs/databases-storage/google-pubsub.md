GOOGLE PUB/SUB

What this node is for

This node is for Google Pub/Sub. Google Cloud Pub/Sub REST v1.
Official Cloud Pub/Sub REST v1 at https://pubsub.googleapis.com.
topic.publish POST /v1/projects/{projectId}/topics/{topic}:publish; subscription.pull POST /v1/projects/{projectId}/subscriptions/{subscription}:pull.
Receives Cloud Pub/Sub HTTP push deliveries (not StreamingPull).
Auth Bearer oauth_access_token.
Customer owns the GCP project.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting oauth_access_token is sent on the Authorization header as Bearer, then the token.
The base address is https://pubsub.googleapis.com.
Choosing trigger.listen waits for an incoming webhook and does not use the input port. The incoming request must carry the secret in the authorization header.

Operations

topic.publish
POST https://pubsub.googleapis.com/v1/projects/{projectId}/topics/{topic}:publish
Required fields: projectId, topic, messages.
Body fields: messages.

subscription.pull
POST https://pubsub.googleapis.com/v1/projects/{projectId}/subscriptions/{subscription}:pull
Required fields: projectId, subscription, maxMessages.
Body fields: maxMessages, returnImmediately.

trigger.listen
This operation waits for an incoming webhook. It does not call the vendor when the workflow reaches the node.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.
Do not put oauth_access_token here.

operation
Optional. Text. Overrides config operation when non-blank. Do not put oauth_access_token here. Example: 'topic.publish'.
Allowed values: topic.publish (Topic Publish), subscription.pull (Subscription Pull), or trigger.listen (Listen (Incoming)).

topic
Optional. Text. Topic id (not the full resource name). Path {topic}.
Allowed values: text. Leave it empty to omit it.
Required when the operation is topic.publish.

subscription
Optional. Text. Subscription id. Path {subscription}.
Allowed values: text. Leave it empty to omit it.
Required when the operation is subscription.pull.

messages
Optional. A list. Official PubsubMessage array. Each data must be Base64. Optional attributes, orderingKey.
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Required when the operation is topic.publish.

maxMessages
Optional. A number. Unary pull batch size. Official required positive integer. Default 1 if omitted server-side may 400, send a number.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Required when the operation is subscription.pull.

returnImmediately
Optional. Yes or no. PullRequest.returnImmediately. subscription.pull. true returns even when the backlog is empty (discouraged).
Allowed values: yes or no.
Stored default: no.
Also sent on subscription.pull as body.

Output port: output

This port is required. You receive one object when the call succeeds.
Success: status=ok, http_status, data (provider JSON).
Inbound webhook events (:listen) emit normalized event data on output.

status
Returned when the call succeeds. Text. The node passes this value through.
Allowed values: ok' on HTTP 2xx.

http_status
Returned when the call succeeds. A number. Upstream status code.
Allowed values: a number.

data
Returned when the call succeeds. An object. Provider JSON. Never includes secrets.
Allowed values: an object.

Settings

Operation
Required. A choice. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values: topic.publish (Topic Publish), subscription.pull (Subscription Pull), or trigger.listen (Listen (Incoming)).
Default: topic.publish.
Choosing trigger.listen waits for an incoming webhook and does not use the input port.

OAuth access token
Required. Secret text. Google OAuth 2.0 access token. Sent as Authorization: Bearer. StudioQuack secret. Never on INPUT.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Project ID
Required. Text. Stored name: projectId. GCP project id in the resource path projects/{projectId}/ and similar values.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Default topic
Optional. Text. Stored name: topic. Default topic id (not the full name) when INPUT topic is empty. topic.publish.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Default subscription
Optional. Text. Stored name: subscription. Default subscription id when INPUT subscription is empty. subscription.pull.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Timeout (seconds)
Optional. A number. Stored name: timeout_seconds. Per-request HTTP timeout. Positive number; <=0 → 25. Keep below the daemon invoke budget.
Allowed values: a number.
Default: 25.

Webhook Key
Optional. A webhook key. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values: a webhook key from this environment.
Default: empty.

Pub/Sub Push Auth Token
Optional. Secret text. Stored name: webhook_secret. Provider webhook secret verified in constant time against inbound header Authorization. Never logged.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Webhook Auth Header Name
Optional. Text. Stored name: webhook_header_name. HTTP header name carrying the provider webhook secret (default: Authorization).
Allowed values: text, unless the description above names a tighter set.
Default: Authorization.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
