ERROR END

What this node is for
BPMN Error End Event: terminates the current token and throws a named error. The error
code must match an error boundary's Error Code to be caught; unmatched codes fall
through to a catch-all error boundary if present, otherwise the run fails.

How it works
Set the fields below. The engine applies the behavior described above.

Input port: error
This port is required. Inbound error thrown when this end event is reached. Exact value
set: object with code (string) and message (string). Example:
{"code":"PAYMENT_FAILED","message":"Card declined"}.

code
Error code thrown at end. Must match an error boundary's Error Code to be caught;
unmatched codes are handled by a catch-all boundary if configured. Exact value set:
non-empty string identifier. Usage example: "PAYMENT_FAILED".
This field is required.
Allowed values: any text.

message
Human-readable error detail carried with the thrown error. Exact value set: free-form
string. Usage example: "Card declined".
This field is optional.
Allowed values: any text.

Settings

Error Name
Stored name: name. Display/logical name of the error thrown by this end event. Used for
designer clarity and may appear in logs. Exact value set: non-empty string identifier.
Usage example: "PaymentFailed".
This setting is required.
Allowed values: any text.

Error Code
Stored name: code. Error code thrown when this end event is reached. Must match an error
boundary's Error Code to be caught; unmatched → catch-all. May be overridden by inbound
error.code. Exact value set: non-empty string identifier. Usage example:
"PAYMENT_FAILED".
This setting is required.
Allowed values: any text.

When the call fails
When this step does not continue, read the run error. Then check every required setting
and every required input field above. A name or code that must match another node has to
match character for character. A gateway with no true branch and no default fails the
run.
