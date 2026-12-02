Edit Fields

What this node is for

Set / keep JSON fields. In-process JSON field editor. Sets, keeps, or emits a rebuilt object.

How it works

Set the operation, then send the input object. This node does the work inside the engine. It does not call an outside service. Read the result on the output. File refs pass through as type file when include_binary is true.

The calls you can run

set
Set.

keep_set
Keep set.

json_output
Json output.

Input port: input

This port is required. Send one object. One Edit Fields operation. Set operation (or rely on config). Secrets stay in settings. Example operation: 'set'.

operation
Set, keep_set, json_output.
Optional.
Allowed values: set, keep_set, or json_output. Leave it empty when you do not need it.

item
JSON object to edit. Required.
Optional.
Allowed values: an object. Default is an empty object.

fields
Array of maps, JSON strings ({"path","value"}), or path=value strings. Bare path under set removes that leaf. Invalid entries return INVALID_INPUT.
Optional.
Allowed values: a list. Default is an empty list.

file
Optional file ref when include_binary is true. Type file (platform ref-id).
Optional.
Allowed values: a platform file, not the raw file bytes. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. Result as JSON (status/data). Secrets redacted. File-producing ops also set file (type file). A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

file
Result file ref when the operation produces a file. Type file (platform ref-id). Never inline bytes.
Optional.
Allowed values: a platform file, not the raw file bytes. Leave it empty when you do not need it.

status
Present on success.
Optional.
Allowed values: ok. Leave it empty when you do not need it.

data
Operation payload (parsed JSON or engine result). Absent when unused.
Optional.
Allowed values: an object. Default is an empty object.

http_status
HTTP status when the op is an official HTTP call. Absent for in-process ops.
Optional.
Allowed values: a number. Default is 0.

Settings

operation
Which capability to run. Accepted values: set, keep_set, json_output. Required. Example: 'set'.
Required.
Allowed values: set, keep_set, or json_output. Default is set.

fields
JSON array of {path, value} or keep-list. Optional default when input omits fields.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Include Binary
Pass file-typed refs through. Accepted false, true. Default false.
Optional.
Allowed values: false or true. Default is no.

Dot Notation
Treat paths as dotted keys. Accepted false, true. Default true.
Optional.
Allowed values: false or true. Default is yes.

Timeout Seconds
Connect+read / run budget in seconds. Positive integer. Blank/0/negative to 25. Keep at or below the sandbox request budget. Example: 25.
Optional.
Allowed values: a number. Default is 25.

When the call fails

If status is not ok, the input was rejected or the work did not finish. Check the error text on the failure. http_status is absent because this node does not make an HTTP call. Secrets are left out of the error.
