RabbitMQ

What this node is for

Official RabbitMQ management HTTP API at (not AMQP 0-9-1, not AMQP 1.0). Exchange.send PUT /api/exchanges/{vhost}/{name}/publish; queue.send PUT /api/exchanges/{vhost}/amq.default/publish; queue.get POST /api/queues/{vhost}/{name}/get; trigger.listen is kind an inbound event. Auth HTTP basic (user + password). Customer owns the broker. Never log password or payloads.

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The node uses HTTP basic authentication. The user name is the user setting and the password is the password setting.

RabbitMQ documents publish with properties, routing_key, payload, and payload_encoding. payload_encoding is string or base64. This node uses the management HTTP API, not the AMQP port.

Operations

exchange.send

Sends PUT to /api/exchanges/{vhost}/{name}/publish. Required input: payload. Body fields: routing_key, payload, payload_encoding, properties.

queue.send

Sends PUT to /api/exchanges/{vhost}/amq.default/publish. Required input: payload. Body fields: routing_key, payload, payload_encoding, properties.

queue.get

Sends POST to /api/queues/{vhost}/{name}/get. Required input: vhost, name, count, ackmode, encoding. Body fields: count, ackmode, encoding, truncate.

trigger.listen

This operation does not send an HTTP request. An inbound message starts the workflow, and the input port is not used for that call.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put password here. Example: {"operation":"exchange.send","name":"amq.direct","routing_key":"orders","payload":"hello","payload_encoding":"string","properties":{}}.

operation
Overrides config operation when non-blank. trigger.listen is an inbound event (workflow message event), not HTTP. Do not put password here. Example: 'exchange.send'.
Optional.
Allowed values: exchange.send, queue.send, queue.get, or trigger.listen.

name
Exchange name for exchange.send; queue name for queue.get. Path {name}.
Optional.
Allowed values: text.

routing_key
Official publish routing_key. queue.send: queue name on the default exchange.
Optional.
Allowed values: text.

payload
Message body. Official field payload.
Optional.
Allowed values: text.

payload_encoding
Official mandatory.
Optional.
Allowed values: string or base64.

properties
AMQP properties object. Official mandatory (send {}).
Optional.
Allowed values: an object.

count
queue.get max messages.
Optional.
Allowed values: a number.

ackmode
This is the ackmode value.
Optional.
Allowed values: ack_requeue_true, reject_requeue_true, ack_requeue_false, or reject_requeue_false.

encoding
queue.get encoding: auto or base64.
Optional.
Allowed values: text.

truncate
Optional truncate bytes on get.
Optional.
Allowed values: a number.

Output port: output

You receive one object on this port when the node finishes. Success: status=ok, http_status, data (provider JSON). Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
This is the Status value.
Optional.
Allowed values: ok' on HTTP 2xx.

http_status
Upstream status code.
Optional.
Allowed values: a number.

data
Provider JSON. Never includes secrets.
Optional.
Allowed values: an object.

Settings

Operation
Default operation when input.operation is blank.
Required.
Default: exchange.send.
Allowed values: exchange.send, queue.send, queue.get, or trigger.listen.

Username
Management HTTP username (basic auth userKey). Not a secret field; password is separate.
Required.
Allowed values: text.

Password
Management HTTP password (same user database as the broker). StudioQuack secret. Never on INPUT. Default guest/guest is loopback-only.
Required.
Allowed values: a secret. Do not put this value on the input port.

Virtual host
Virtual host. Path-encoded (/ becomes %2F). Default /.
Required.
Default: /.
Allowed values: text.

Properties
AMQP properties object. Official mandatory (send {}).
Optional.
Allowed values: an object.

Payload Encoding
Official mandatory.
Optional.
Allowed values: string or base64.

Name
Exchange name for exchange.send; queue name for queue.get. Path {name}.
Optional.
Allowed values: text.

Payload
Message body. Official field payload.
Optional.
Allowed values: text.

Routing Key
Official publish routing_key. queue.send: queue name on the default exchange.
Optional.
Allowed values: text.

Truncate
Optional truncate bytes on get.
Optional.
Allowed values: a number.

Ackmode
This is the Ackmode value.
Optional.
Allowed values: ack_requeue_true, reject_requeue_true, ack_requeue_false, or reject_requeue_false.

Count
queue.get max messages.
Optional.
Allowed values: a number.

Encoding
queue.get encoding: auto or base64.
Optional.
Allowed values: text.

Timeout (seconds)
Per-request HTTP timeout. Positive number; =0 becomes 25. Keep below the daemon invoke budget.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
