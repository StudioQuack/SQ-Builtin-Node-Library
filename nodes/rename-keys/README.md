Rename Keys

What this node is for

In-process key rename via mappings or regex. No network. No eval.

How it works

Set the settings, then send one object on the input port. If the input includes operation, that value overrides the setting. The node returns one object on the output port. Operation names: rename.

Input port: input

This port is required. Send one object. One Rename Keys operation. Set operation (or rely on config). Secrets stay in settings. Example operation: 'rename'.

item
Object or array of objects. Required.
Required.
Allowed values: an object.

mappings
JSON array of from-to strings (e.g. ["name-fullName"]) or {from,to} objects.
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
Which capability to run. Required. Example: 'rename'.
Required.
Default: rename.
Allowed values: rename.

Mappings
JSON array of from-to strings or {from,to} objects. Example: '["n-name"]' or '[{"from":"n","to":"name"}]'.
Optional.
Allowed values: text.

Regex
Treat from as a regex. A pattern that exceeds the evaluation budget fails the node. Default false.
Optional.
Default: false.
Allowed values: false or true.

Timeout Seconds
Connect+read / run budget in seconds. Positive integer. Blank/0/negative becomes 25. Keep at or below the sandbox request budget. Example: 25.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

This work runs in the engine and does not call a remote service. INVALID_INPUT means the object you sent is missing a field or has the wrong shape. REQUEST_FAILED means the work did not finish, including a timeout. The error does not include secrets. http_status is absent because there is no HTTP call.
