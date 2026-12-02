Numbers

What this node is for
This node formats a number, rounds it, does one arithmetic step, or draws a random integer. It runs inside the engine. It does not call an outside service.

How it works
Pick an operation. The input operation and op replace the settings for that run when you set them.

format writes value using Precision as the number of decimal places.
round rounds value to that many decimal places.
math applies Op to value and other.
random_int draws one integer from min through max, including both ends. The draw uses a cryptographic random generator.

There is no vendor API and no secret.

Input port: input
This port is required. Send one object.

operation
Which capability to run. Optional. When this is blank, the Operation setting is used.
Allowed values: format, round, math, random_int.

op
The arithmetic operator for math. Text. Optional. When this is set, it replaces the Op setting.
Allowed values: the plus sign, the minus sign, the slash, the percent sign, and the asterisk character for multiply. Divide is the slash. Remainder is the percent sign. Do not send the words. Send the operator character.

value
The main number. Number. Optional.
Default: 0.
Used by format, round, and math.

other
The second number for math. Number. Optional.
Default: 0.

min
The smallest integer random_int may return. Number. Optional.
Default: 0.
The end is included.

max
The largest integer random_int may return. Number. Optional.
Default: 0.
The end is included. If max is less than min, the call fails.

Output port: output
You receive this object when the operation succeeds. On failure the node raises an error instead.

status
Text. The word ok on success.

data
Object. The result. Absent when the operation does not fill it.

http_status
Number. Present only if the operation were an HTTP call. These four operations run in the engine, so this field is not a provider status.

Settings

Operation
Required. The capability used when the input does not set operation.
Default: format.
Allowed values: format, round, math, random_int.

Precision
Optional. Stored as precision. How many decimal places format and round use.
Default: 2.
Allowed values: a number of decimal places.

Op
Optional. Stored as op. The operator used for math when the input does not set op.
Default: the plus sign.
Allowed values: the plus sign, the minus sign, the asterisk character for multiply, the slash for divide, and the percent sign for remainder.

Timeout Seconds
Optional. Stored as timeout_seconds. How long the run may take.
Default: 25 seconds. Zero or a negative number also uses 25.
Allowed values: a positive number of seconds. Keep it inside the engine request budget.

When the call fails
Check the error on the error boundary event. INVALID_INPUT means the operation is not one of the four, the operator is not one of the five characters, or max is below min. REQUEST_FAILED means the run did not finish, including a timeout. Division by zero fails the math operation. These operations do not return HTTP errors from a vendor.
