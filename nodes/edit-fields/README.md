EDIT FIELDS

What this node is for
In-process JSON field editor. Sets, keeps, or emits a rebuilt object. Set / keep JSON fields.

How it works
This edits one JSON object on the engine. Set writes fields. keep_set keeps only the named
fields. json_output rebuilds the object. A bare path under set removes that field. Invalid field
entries fail the run. File references pass through only when Include Binary is true. There is no
network call.

Operations

set
Writes the listed fields onto the object. A bare path removes that field.

keep_set
Keeps only the listed fields.

json_output
Rebuilds the object from the listed fields.

Input port: input
This port is required. Send one object.

operation
set, keep_set, json_output.
Optional. Text.
Allowed values: set, keep_set, json_output.

item
JSON object to edit. Required.
Optional. An object.

fields
Array of maps, JSON strings ({"path","value"}), or path=value strings. Bare path under set
removes that leaf. Invalid entries return INVALID_INPUT. If you set this, it overrides the
setting with the same name.
Optional. A list.

file
Optional file ref when include_binary is true. Type file (platform ref-id).
Optional. A file.

Output port: output
This port is required. You receive one object.

file
Result file ref when the operation produces a file. Type file (platform ref-id). Never inline
bytes.
Optional. A file.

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
Which capability to run. Accepted values: set, keep_set, json_output. Required. Example: 'set'.
Required. A choice.
Allowed values: set, keep_set, json_output.
Default: set.

Fields
JSON array of {path, value} or keep-list. Optional default when input omits fields. The input
value overrides this when both are set.
Optional. Text.

Include Binary
Pass file-typed refs through. Accepted false, true. Default false.
Optional. A choice.
Allowed values: false, true.

Dot Notation
Treat paths as dotted keys. Accepted false, true. Default true.
Optional. A choice.
Allowed values: false, true.

Timeout Seconds
Connect+read / run budget in seconds. Positive integer. Blank/0/negative becomes 25. Keep at or
below the sandbox request budget. Example: 25.
Optional. A number.
Default: 25.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required value is missing or not
allowed. Timeout Seconds is the time budget. A blank, zero, or negative timeout falls back to
the default. Secrets are left out of the error text.
