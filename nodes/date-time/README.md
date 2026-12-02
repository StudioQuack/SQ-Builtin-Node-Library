DATE & TIME

What this node is for
now, add, subtract, format, extract, diff, round using ISO-8601 / RFC 3339 and IANA time zones.
engine clock only . ISO-8601 / IANA timezone.

How it works
Pick an operation, then send the instant and the amount that operation needs. The clock is the
engine clock. Instants are ISO-8601, and the time zone is an IANA name. The default zone is UTC.
There is no remote time service. A successful result has status ok and the payload in data.

Operations

now
Returns the current instant in the chosen time zone.

add
Adds the amount in the chosen unit to an instant. An empty instant means now.

subtract
Subtracts the amount in the chosen unit from an instant. An empty instant means now.

format
Formats an instant. The format setting accepts iso or a date pattern. The default format is iso.

extract
Pulls one part from an instant. The part is year, month, day, hour, minute, second, or dow.

diff
Returns the difference between two instants.

round
Rounds an instant.

Input port: input
This port is required. Send one object.

datetime
RFC 3339 / ISO-8601 instant. Default now for add/subtract. If you set this, it overrides the
setting with the same name.
Optional. Text.

amount
Delta for add/subtract. If you set this, it overrides the setting with the same name.
Optional. A number.

other
Second instant for diff. If you set this, it overrides the setting with the same name.
Optional. Text.

part
year, month, day, hour, minute, second, dow for extract. If you set this, it overrides the
setting with the same name.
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
Which capability to run. Accepted values: now, add, subtract, format, extract, diff, round.
Required. Example: 'now'.
Required. A choice.
Allowed values: now, add, subtract, format, extract, diff, round.
Default: now.

Timezone
IANA TZ. Default UTC.
Optional. Text.

Format
DateTimeFormatter pattern or iso. Default iso.
Optional. Text.

Unit
seconds, minutes, hours, days, weeks, months, years.
Optional. A choice.
Allowed values: seconds, minutes, hours, days, weeks, months, years.
Default: days.

Datetime
RFC 3339 / ISO-8601. add/subtract uses now when this is empty. The input value wins. The input
value overrides this when both are set.
Optional. Text.
Shown when the operation is one of: add, subtract, format, extract, diff, round.

Amount
How many units to add or subtract. Empty uses 1. The input value wins. The input value overrides
this when both are set.
Optional. A number.
Shown when the operation is one of: add, subtract.

Other
The other RFC 3339 datetime. The input value wins. The input value overrides this when both are
set.
Optional. Text.
Shown when the operation is diff.

Part
Accepted values: year, month, day, hour, minute, second, dow. The input value wins. The input
value overrides this when both are set.
Optional. Text.
Shown when the operation is extract.

Timeout Seconds
Connect+read / run budget in seconds. Positive integer. Blank/0/negative becomes 25. Keep at or
below the sandbox request budget. Example: 25.
Optional. A number.
Default: 25.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required value is missing or not
allowed. Timeout Seconds is the time budget. A blank, zero, or negative timeout falls back to
the default. Secrets are left out of the error text.
