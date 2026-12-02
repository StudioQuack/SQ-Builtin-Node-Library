DIGEST

What this node is for
Per-environment bounded buffer. buffer appends; flush emits and clears. Time-window buffer.

How it works
Buffer appends one record to a shared window. Flush returns what was buffered and clears it. The
window is an ISO-8601 duration or a number of minutes. Max Items is the cap. This is not a wait
and it is not a schedule. A timer elsewhere can call flush. A successful result has status ok
and the payload in data.

Operations

buffer
Appends the item to the window.

flush
Returns the buffered items and clears the window.

Input port: input
This port is required. Send one object.

item
Record to buffer.
Optional. An object.

window
Override window. If you set this, it overrides the setting with the same name.
Optional. Text.

Output port: output
This port is required. You receive one object.

status
Present on success. Accepted value: 'ok'.
Optional. Text.

data
Operation payload (parsed JSON or engine result). Absent when unused.
Optional. An object.

http_status
HTTP status when the op is an official HTTP call. Absent for in-process ops.
Optional. A number.

Settings

Operation
Which capability to run. Accepted values: buffer, flush. Required. Example: 'buffer'.
Required. A choice.
Allowed values: buffer, flush.
Default: buffer.

Window
ISO-8601 duration or minutes integer. Example: 'PT15M'. The input value overrides this when both
are set.
Optional. Text.

Timezone
IANA TZ for window boundaries. Default UTC.
Optional. Text.

Max Items
Hard cap. Default 1000.
Optional. A number.

Timeout Seconds
Connect+read / run budget in seconds. Positive integer. Blank/0/negative becomes 25. Keep at or
below the sandbox request budget. Example: 25.
Optional. A number.
Default: 25.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required value is missing or not
allowed. Timeout Seconds is the time budget. A blank, zero, or negative timeout falls back to
the default. Secrets are left out of the error text.
