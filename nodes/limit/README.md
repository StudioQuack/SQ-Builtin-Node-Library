LIMIT

What this node is for

This node keeps the first or the last items from a list. Use it when a later step should see
only a short slice of a larger array.

How it works

You send a list and a count. The node keeps that many items from the start or from the end of
the list. It does not call a network service.

Input port: input

This port is required. Send one object. One Limit operation. Set operation (or rely on
settings). Secrets stay in settings. Example operation: 'first'.

items
Array to slice.
Required. A list.
Allowed values: a list, as described above.

max_items
Slice length. Omitted uses settings (default 1). 0 returns []. Negative invalid. Positive
clamped 1 to 10000.
Optional. A number.
Allowed values: a number, as described above.

Output port: output

You receive one object on this port. Result as JSON (status/data). Secrets redacted. A failed
call raises an error the workflow can catch on an error boundary.

status
Present on success. The only accepted value is 'ok'.
Optional. Text.
Allowed values: ok.

data
Operation payload (parsed JSON or engine result). Absent when unused.
Optional. An object.
Allowed values: an object, as described above.

http_status
HTTP status when the op is an official HTTP call. Absent for in-process ops.
Optional. A number.
Allowed values: a number, as described above.

Settings

Operation
The stored name is operation. Which capability to run. Accepted values: first or last. Required.
Example: 'first'.
Required. A choice. The stored default is first.
Allowed values: first, last.

Max Items
The stored name is max_items. Slice length when input max_items is omitted. Default 1. Positive
values clamped 1 to 10000; input 0 overrides to empty slice.
Optional. A number. The stored default is 1.
Allowed values: a number, as described above.

Timeout Seconds
The stored name is timeout_seconds. Connect+read / run budget in seconds. Positive integer.
Blank/0/negative becomes 25. Keep at or below the sandbox request budget. Example: 25.
Optional. A number. The stored default is 25.
Allowed values: a number, as described above.

When the call fails

On success, status is ok. data is the payload when the operation returns one. http_status is
present when the call used HTTP, and it is absent for work that stays inside the workflow. A
failed call raises an error the workflow can catch on an error boundary. Look for INVALID_INPUT
when a required field is missing or a value is not allowed, AUTH_FAILED when the credential was
rejected, RATE_LIMITED when the service is throttling, HTTP_ followed by the status when the
service returned an error status, REQUEST_FAILED when the call could not be completed. The error
does not include secrets. Check the operation, the required fields for that operation, the
credential, and the identifiers the call needs, such as an id or a host. If the service returns
a message inside data, read that message before you retry.
