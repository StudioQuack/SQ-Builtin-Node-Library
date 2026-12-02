COMPARE DATASETS

What this node is for
This node compares two lists of JSON objects on this engine. Nothing is sent over the network. Use it when you need the rows that match, the rows that exist only on the left, and the rows that exist only on the right.

How it works
Send list a and list b. The node pairs rows by the match fields. It then keeps or drops rows according to the difference mode. Fuzzy matching, when you turn it on, treats nearby strings as the same value. Skip fields are ignored when two paired rows are compared.

There is one operation, compare. A successful run returns status and data. http_status is absent because this node does not make an HTTP call. A bad input raises a workflow error.

Input port: input
This port is required. Send one object.

a
The left list of rows. Required.
Allowed values: a list of objects. Example: a list with one object whose id is 1.

b
The right list of rows. Required.
Allowed values: a list of objects, in the same kind of shape as a.

match_fields
The key names that identify a row, so a row in a can be paired with a row in b. Optional here. When you set it, it overrides the Match Fields setting.
Allowed values: a list of key names. Leave it empty to use the setting.

Output port: output
You receive this object when the comparison finishes.

status
The success flag.
Allowed values: the exact word ok.

data
The comparison result. It holds the rows the difference mode asked for.
Allowed values: an object.

http_status
Present only when a node calls an outside service. This node does not.
Allowed values: absent on a normal run.

Settings

Operation
Which comparison to run. Required. This node has one capability.
Default: compare.
Allowed values: compare.

Match Fields
The key names used to pair a row from a with a row from b. Optional. The input match_fields list overrides this when you send one.
Allowed values: a JSON array of key names, as text. Example: ["id"]. Leave it empty only if the input supplies match_fields.

Difference Mode
Which paired and unpaired rows to keep. Optional.
Default: all.
Allowed values: all, both, only_a, only_b. all keeps matches and both sides of the difference. both keeps rows that paired. only_a keeps rows that are only in a. only_b keeps rows that are only in b.

Fuzzy
Whether string values that are close still count as equal. Optional.
Default: false.
Allowed values: false, true.

Skip Fields
Key names that are ignored when two paired rows are checked for equality. Optional.
Allowed values: a JSON array of key names, as text. Leave it empty to compare every key except the ones you only use for matching.

Timeout Seconds
How long the comparison may run. Optional. A blank, 0, or negative value is treated as 25.
Default: 25.
Allowed values: a positive number of seconds. Keep it inside the run time limit.

When the call fails
The workflow raises an error for an error boundary event. The code is INVALID_INPUT when the lists or the match fields are missing or not in the shape above. AUTH_FAILED, RATE_LIMITED, and HTTP status codes do not apply, because this node does not call a service.

Check that a and b are lists of objects, and that match fields name keys that exist on those objects. If every row lands in only_a or only_b, the match fields are not the keys you meant, or the values differ in type.
