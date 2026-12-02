Redis Cache

What this node is for

Generic Redis cache node (RESP2). Operations: SET, GET, DEL, LPUSH, RPUSH, LRANGE, LTRIM, EXPIRE against a customer-owned Redis. Wire this to an AI Agent memory FUNCTION port. The agent emits RPUSH/LRANGE/LTRIM/DEL with key sq:memory: and JSON message values, diff-syncing across runs. Not a queue (see Queue) and not a vector store. Password and redis(s):// URL stay in settings and are never logged.

How it works

Set the settings, then send one object on the input port. If the input includes operation, that value overrides the setting. The node returns one object on the output port. Operation names: SET, GET, DEL, LPUSH, RPUSH, LRANGE, LTRIM, or EXPIRE.

Redis documents LPUSH as insert at the head, LRANGE as an inclusive index range, and negative indexes counted from the tail. EXPIRE takes a number of seconds.

Input port: input

This port is required. Send one object. One cache operation. Secrets stay in settings. Example: {"operation":"RPUSH","key":"sq:memory:9f1c…","value":{"role":"user","content":"hi"}}.

operation
Cache verb. Purpose: overrides config operation when non-blank. Any other token fails with error and does not talk to Redis. Example: 'RPUSH'. Example read: 'LRANGE'.
Optional.
Allowed values: SET, GET, DEL, LPUSH, RPUSH, LRANGE, LTRIM, or EXPIRE.

key
Redis key. Purpose: names the string or list. REQUIRED. Empty/whitespace fails with 'key is required' (no command is sent). Accepted value: non-empty UTF-8 string. AI Agent memory uses 'sq:memory:'. Example: 'sq:memory:9f1c6d2e-4a1from 1 to 4b2from 2 to 8c3from 3 to 77aa00bbcc11'. Example session: 'user:42:prefs'.
Required.
Allowed values: text.

value
Payload for SET / LPUSH / RPUSH. Purpose: stored as a Redis string. Accepted values: string (stored as-is), number/boolean (String.valueOf), object/array (JSON). Null/omit becomes empty string. Do not put secrets here. Example object: {"role":"user","content":"hi"}. Example string: 'ok'.
Optional.
Allowed values: an object.

start
Inclusive index for LRANGE / LTRIM. Purpose: Redis list window. Accepted values: integers (negative = from tail). Default 0. Example: 0. Example last 10: start=-10 with stop=-1.
Optional.
Default: 0.
Allowed values: a number.

stop
Inclusive end index for LRANGE / LTRIM. Purpose: Redis list window. Accepted values: integers. Default -1 (last element). Example: -1.
Optional.
Default: -1.
Allowed values: a number.

ttl_seconds
Optional TTL applied after SET/LPUSH/RPUSH, or the seconds for EXPIRE. Purpose: expire the key. Accepted values: integers ≥ 1. 0 / omit / negative becomes no EXPIRE. Example: 86400.
Optional.
Allowed values: a number.

Output port: output

You receive one object on this port when the node finishes. Success: {status:'ok', data:{value}}. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
Present on success.
Optional.
Allowed values: ok.

data
Success payload. Purpose: data.value is the GET string, LRANGE list, SET/PUSH status or integer, or null on GET miss. Never includes secrets. Example LRANGE: {"value":["{\"role\":\"user\"}"]}.
Optional.
Allowed values: an object.

Settings

Operation
Default verb when input.operation is blank. Purpose: instance default. Required. Example: 'LRANGE'.
Required.
Default: GET.
Allowed values: SET, GET, DEL, LPUSH, RPUSH, LRANGE, LTRIM, or EXPIRE.

Url
Optional redis:// or rediss:// URL. Purpose: host/port/db/password in one field. Accepted schemes: redis (plain TCP), rediss (TLS). May embed :password@. treat as secret. When set, host/port/db are taken from the URL. Blank becomes use host/port/db fields. Example: 'rediss://:s3cret@cache.internal:6379/0'.
Optional.
Allowed values: a secret. Do not put this value on the input port.

Host
Redis hostname or IPv4/IPv6. Purpose: used when url is blank. Accepted value: non-empty host. Default 127.0.0.1. Customer owns this endpoint. Example: '127.0.0.1'. Example: 'redis.prod.svc'.
Optional.
Default: 127.0.0.1.
Allowed values: text.

Port
Redis TCP port when url is blank. Purpose: connect target. Accepted values: positive integers. Default 6379. ≤0 becomes 6379. Example: 6379.
Optional.
Default: 6379.
Allowed values: a number.

Db
Redis logical database index (SELECT). Purpose: isolate keys. Accepted values: integers ≥ 0. Default 0. Overridden by /N on the URL path. Example: 0.
Optional.
Default: 0.
Allowed values: a number.

Password
AUTH password. Purpose: sent as AUTH after connect when non-blank. StudioQuack secret. Never on INPUT, never logged, never returned. URL userinfo password is used when this is blank. Example: bind a secret reference, not a literal.
Optional.
Allowed values: a secret. Do not put this value on the input port.

Ttl Seconds
Default TTL applied after SET/LPUSH/RPUSH when input.ttl_seconds is not a positive integer. Purpose: expire keys. Accepted values: integers ≥ 1. 0 / blank becomes no default TTL. Example: 86400.
Optional.
Default: 0.
Allowed values: a number.

Verify Tls
TLS certificate check for rediss://. Purpose: default true (HTTPS endpoint identification). Any other/blank becomes true. Never disable in production. Example: 'true'.
Optional.
Default: true.
Allowed values: true or false.

Timeout Seconds
Connect + read budget in seconds. Purpose: bound a hung Redis. Accepted values: positive integers. Blank/0/negative becomes 25. Capped at 60 so the invoke stays under the sandbox request budget. Example: 25.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

If the server refuses the command, the connection times out, or a required field is empty, the run fails. Check the address, the password, and the operation name. INVALID_INPUT means the object you sent cannot be used. REQUEST_FAILED means the work did not finish. The error does not include the password or the URL. http_status is absent because this is not an HTTP call.
