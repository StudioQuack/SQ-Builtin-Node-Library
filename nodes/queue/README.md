Queue

What this node is for

Enqueue, dequeue, peek, length against Redis RESP or a bounded in-memory backend. Memory is lab / single-replica only. Listen is an inbound event (broker consume is not a StudioQuack Webhook node). AMQP is the rabbitmq node, not a backend here.

How it works

Set the settings, then send one object on the input port. If the input includes operation, that value overrides the setting. The node returns one object on the output port. Operation names: enqueue, dequeue, peek, length, or listen.

When the backend is Redis, the queue is a list. Redis documents LPUSH as insert at the head. The memory backend is only for a single lab run.

Input port: input

This port is required. Send one object. One Queue operation. Input wins over config. Secrets stay in settings. Example operation: 'enqueue'.

operation
Overrides config operation. listen is an inbound event.
Optional.
Allowed values: enqueue, dequeue, peek, length, or listen.

value
Payload for enqueue. Strings/numbers/booleans sent as-is; objects as JSON.
Optional.
Allowed values: an object.

key
Override queue name.
Optional.
Allowed values: text.

Output port: output

You receive one object on this port when the node finishes. Result as JSON (status/data). Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
Present on success.
Optional.
Allowed values: ok.

data
Operation payload (parsed JSON or engine result). Absent when unused.
Optional.
Allowed values: an object.

http_status
HTTP status when the op is an official HTTP call. Absent for in-process ops.
Optional.
Allowed values: a number.

Settings

Operation
Which capability to run. listen is an inbound event. Required. Example: 'enqueue'.
Required.
Default: enqueue.
Allowed values: enqueue, dequeue, peek, length, or listen.

Backend
redis or memory. memory is lab / single-replica only. For AMQP use the rabbitmq node.
Optional.
Default: redis.
Allowed values: redis or memory.

Url
redis:// or rediss:// URL (prefer rediss://). May embed password. Secret. Unused for memory.
Optional.
Allowed values: a secret. Do not put this value on the input port.

Key
Queue/list name. Example: 'jobs'.
Optional.
Allowed values: text.

Ttl Seconds
Optional message TTL.
Optional.
Default: 0.
Allowed values: a number.

Max Len
Max queue length. Default 10000. Enqueue fails when full.
Optional.
Default: 10000.
Allowed values: a number.

Timeout Seconds
Connect+read / run budget in seconds. Positive integer. Blank/0/negative becomes 25. Keep at or below the sandbox request budget. Example: 25.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

If the server refuses the command, the connection times out, or a required field is empty, the run fails. Check the address, the password, and the operation name. INVALID_INPUT means the object you sent cannot be used. REQUEST_FAILED means the work did not finish. The error does not include the password or the URL. http_status is absent because this is not an HTTP call.
