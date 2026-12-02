JSON

What this node is for

This node parses or stringifies JSON, runs a jq-style query, merges two values, applies an RFC 6902 patch, and flattens or unflattens an object. It runs on the engine. It does not call an outside service.

How it works

Choose parse, stringify, jq, merge, patch, flatten, or unflatten. Parse and stringify convert between text and a value. jq runs the expression. merge combines the other value into the first. patch applies an RFC 6902 list of operations. Flatten and unflatten use the path setting as the prefix when you do not send an expression.

Input port: input

This port is required. Send one object. One JSON operation. Set operation (or rely on config). Secrets stay in settings. Example operation: 'parse'.

value
JSON value or JSON text for parse.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

expression
The expression value for this call. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

patch
RFC 6902 operations for patch.
Optional. List.
Allowed values: A list. Leave it empty to omit it.

other
Second object to merge into value. input wins.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Result as JSON (status/data). Secrets redacted. File-producing ops also set file (type file). Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Present on success. EXACT value: 'ok'.
Present when the result includes it. Text.
Allowed values: 'ok'.

data
Operation payload (parsed JSON or engine result). Absent when unused.
Present when the result includes it. Object.
Allowed values: One object.

http_status
HTTP status when the op is an official HTTP call. Absent for in-process ops.
Present when the result includes it. Number.
Allowed values: A number.

Settings

Operation
Stored as operation. Which capability to run. EXACT accepted values: parse or stringify or jq or merge or patch or flatten or unflatten. Required. Example: 'parse'.
Required. Choice. Default is parse.
Allowed values: parse, stringify, jq, merge, patch, flatten, or unflatten.

Path
Stored as path. jq expression or flatten prefix. Example: '.items[] or .id'.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Pretty
Stored as pretty. Pretty-print stringify. Default false.
Optional. Choice. Default is false.
Allowed values: false or true.

Value
JSON value or JSON text. input wins.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

Expression
Stored as expression. jq program. input wins. path is the fallback when this is empty.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Patch
Stored as patch. RFC 6902 operation array. input wins.
Optional. List.
Allowed values: A list. Leave it empty to omit it.

Other
Stored as other. Second object to merge into value. input wins.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Timeout Seconds
Stored as timeout_seconds. Connect+read / run budget in seconds. Positive integer. Blank/0/negative then 25. Keep at or below the sandbox request budget. Example: 25.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

When the call fails

Check the operation and the value. Invalid JSON, a jq expression the engine rejects, a patch that does not match the document, or a value that is not an object when merge or flatten needs one fails the run.
