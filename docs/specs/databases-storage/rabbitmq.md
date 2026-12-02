RABBITMQ

What this node is for

This node is for RabbitMQ. RabbitMQ Management HTTP API.
Official RabbitMQ management HTTP API at http://localhost:15672 (not AMQP from 0 to 9-1, not AMQP 1.0).
exchange.send PUT /api/exchanges/{vhost}/{name}/publish; queue.send PUT /api/exchanges/{vhost}/amq.default/publish; queue.get POST /api/queues/{vhost}/{name}/get; trigger.listen is kind ingress.
Auth HTTP basic (user + password).
Customer owns the broker.
Never log password or payloads.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
HTTP Basic uses the setting user as the username and password as the password.
The base address is http://localhost:15672.
Choosing trigger.listen waits for an incoming webhook and does not use the input port.

Operations

exchange.send
PUT http://localhost:15672/api/exchanges/{vhost}/{name}/publish
Required fields: payload.
Body fields: routing_key, payload, payload_encoding, properties.

queue.send
PUT http://localhost:15672/api/exchanges/{vhost}/amq.default/publish
Required fields: payload.
Body fields: routing_key, payload, payload_encoding, properties.

queue.get
POST http://localhost:15672/api/queues/{vhost}/{name}/get
Required fields: vhost, name, count, ackmode, encoding.
Body fields: count, ackmode, encoding, truncate.

trigger.listen
This operation waits for an incoming webhook. It does not call the vendor when the workflow reaches the node.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.
Do not put password here.

operation
Optional. Text. Overrides config operation when non-blank. Do not put password here. Example: 'exchange.send'.
Allowed values: exchange.send, queue.send, queue.get, or trigger.listen.

name
Optional. Text. Exchange name for exchange.send; queue name for queue.get. Path {name}.
Allowed values: text. Leave it empty to omit it.
Required when the operation is queue.get.
Also sent on exchange.send as path.

routing_key
Optional. Text. Official publish routing_key. queue.send: queue name on the default exchange.
Allowed values: text. Leave it empty to omit it.
Also sent on exchange.send as body, queue.send as body.

payload
Optional. Text. Message body. Official field payload.
Allowed values: text. Leave it empty to omit it.
Required when the operation is exchange.send or queue.send.

payload_encoding
Optional. Text. Official mandatory.
Allowed values: string or base64.
Also sent on exchange.send as body, queue.send as body.

properties
Optional. An object. AMQP properties object. Official mandatory (send {}).
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on exchange.send as body, queue.send as body.

count
Optional. A number. queue.get max messages.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Required when the operation is queue.get.

ackmode
Optional. Text. The node passes this value through.
Allowed values: ack_requeue_true, reject_requeue_true, ack_requeue_false, or reject_requeue_false.
Required when the operation is queue.get.

encoding
Optional. Text. queue.get encoding: auto or base64.
Allowed values: text. Leave it empty to omit it.
Required when the operation is queue.get.

truncate
Optional. A number. Optional truncate bytes on get.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on queue.get as body.

Output port: output

This port is required. You receive one object when the call succeeds.
Success: status=ok, http_status, data (provider JSON).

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
Required. A choice. Default operation when input.operation is blank.
Allowed values: exchange.send, queue.send, queue.get, or trigger.listen.
Default: exchange.send.

Username
Required. Text. Stored name: user. Management HTTP username (basic auth userKey). Not a secret field; password is separate.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Password
Required. Secret text. Management HTTP password (same user database as the broker). StudioQuack secret. Never on INPUT. Default guest/guest is loopback-only.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Virtual host
Required. Text. Stored name: vhost. Virtual host. Path-encoded (/ → %2F). Default /.
Allowed values: text, unless the description above names a tighter set.
Default: /.

Properties
Optional. An object. AMQP properties object. Official mandatory (send {}).
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Payload Encoding
Optional. Text. Official mandatory.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Name
Optional. Text. Exchange name for exchange.send; queue name for queue.get. Path {name}.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Payload
Optional. Text. Message body. Official field payload.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Routing Key
Optional. Text. Official publish routing_key. queue.send: queue name on the default exchange.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Truncate
Optional. A number. Optional truncate bytes on get.
Allowed values: a number.
Default: empty.

Ackmode
Optional. Text. A setting on this node.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Count
Optional. A number. queue.get max messages.
Allowed values: a number.
Default: empty.

Encoding
Optional. Text. queue.get encoding: auto or base64.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Timeout (seconds)
Optional. A number. Stored name: timeout_seconds. Per-request HTTP timeout. Positive number; <=0 → 25. Keep below the daemon invoke budget.
Allowed values: a number.
Default: 25.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
