FILES

What this node is for
Read, write, list, delete files under sandbox tmp only. Never host paths. Sandbox filesystem.

How it works
Read, write, list, or delete a file under the sandbox root. A path that climbs out of that root
is refused. Read and write use a file reference. You can write text instead of a file reference.
Watch is a listing hint for a timer, not a call to another service. The default root is the
sandbox working directory.

Operations

read
Reads a sandbox path and returns a file reference.

write
Writes a file reference or text to a sandbox path.

list
Lists a sandbox directory.

delete
Deletes a sandbox path.

watch
Supplies a name pattern for a timer-driven list. It does not call another service.

Input port: input
This port is required. Send one object.

path
Sandbox-relative path. .. rejected.
Optional. Text.

file
File ref for write (and result of read). Type file.
Optional. A file.

text
Optional UTF-8 body for write when not using file. Supplying text selects write when operation
is omitted.
Optional. Text.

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
Which capability to run. Accepted values: read, write, list, delete, watch. Required. Example:
'read'.
Required. A choice.
Allowed values: read, write, list, delete, watch.
Default: read.

Base Dir
Sandbox-relative root. Default '.'. Host paths rejected.
Optional. Text.

Encoding
Text encoding for non-file text writes. Default UTF-8.
Optional. Text.

Watch Glob
Advisory glob for a timer-driven list. Example: 'any.csv'.
Optional. Text.

Timeout Seconds
Connect+read / run budget in seconds. Positive integer. Blank/0/negative becomes 25. Keep at or
below the sandbox request budget. Example: 25.
Optional. A number.
Default: 25.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required value is missing or not
allowed. Timeout Seconds is the time budget. A blank, zero, or negative timeout falls back to
the default. Secrets are left out of the error text.
