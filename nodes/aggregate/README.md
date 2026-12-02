Aggregate

What this node is for

Group JSON items. In-process group-by over a JSON array.

How it works

Set the operation, then send the input object. This node does the work inside the engine. It does not call an outside service. Read the result on the output.

The calls you can run

fields
Fields.

all_items
All items.

Input port: input

This port is required. Send one object. One Aggregate operation. Set operation (or rely on config). Secrets stay in settings. Example operation: 'fields'.

items
Array to group. Required.
Required.
Allowed values: a list. Default is an empty list.

field
Group-by key. Required for fields.
Optional. The form shows this when the operation is fields.
Allowed values: any text. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. Result as JSON (status/data). Secrets redacted. File-producing ops also set file (type file). A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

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
Which capability to run. Accepted values: fields, all_items. Required. Example: 'fields'.
Required.
Allowed values: fields or all_items. Default is fields.

field
Group-by key for operation=fields. Example: 'status'.
Optional. The form shows this when the operation is fields.
Allowed values: any text. Leave it empty when you do not need it.

rename
Optional output key name.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Merge Lists
Concat array values in a group. Default false.
Optional. The form shows this when the operation is fields.
Allowed values: false or true. Default is no.

Keep Null
Keep groups whose key is null. Default false.
Optional. The form shows this when the operation is fields.
Allowed values: false or true. Default is no.

items
JSON array to group. INPUT items wins when set.
Optional.
Allowed values: a list. Leave it empty when you do not need it.

Timeout Seconds
Connect+read / run budget in seconds. Positive integer. Blank/0/negative to 25. Keep at or below the sandbox request budget. Example: 25.
Optional.
Allowed values: a number. Default is 25.

When the call fails

If status is not ok, the input was rejected or the work did not finish. Check the error text on the failure. http_status is absent because this node does not make an HTTP call. Secrets are left out of the error.
