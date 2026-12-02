Remove Duplicates

What this node is for

In-process unique-by-keys. Unique_history is per-environment and bounded (shared store, not JVM memory).

How it works

Set the settings, then send one object on the input port. If the input includes operation, that value overrides the setting. The node returns one object on the output port. Operation names: unique or unique_history.

Input port: input

This port is required. Send one object. One Remove Duplicates operation. Set operation (or rely on config). Secrets stay in settings. Example operation: 'unique'.

items
Array to unique. Required.
Required.
Allowed values: a list.

keys
Optional JSON array of field paths on object items (e.g. ["id","email"]). Ignored for scalars. Dedup is case-sensitive and keeps first occurrence order.
Optional.
Allowed values: a list.

Output port: output

You receive one object on this port when the node finishes. Result as JSON (status/data). Secrets redacted. File-producing ops also set file (type file). Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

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
Which capability to run. Required. Example: 'unique'.
Required.
Default: unique.
Allowed values: unique or unique_history.

Keys
JSON array of identity field paths on object items. Example: '["email"]'. Ignored when items are not objects.
Optional.
Allowed values: text.

History Scope
Per-env history key suffix. Bounded. Example: 'leads'.
Optional.
Allowed values: text.

Timeout Seconds
Connect+read / run budget in seconds. Positive integer. Blank/0/negative becomes 25. Keep at or below the sandbox request budget. Example: 25.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

This work runs in the engine and does not call a remote service. INVALID_INPUT means the object you sent is missing a field or has the wrong shape. REQUEST_FAILED means the work did not finish, including a timeout. The error does not include secrets. http_status is absent because there is no HTTP call.
