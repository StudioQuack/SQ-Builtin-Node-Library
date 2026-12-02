TERMINATE END

What this node is for
BPMN Terminate End Event: cancels ALL tokens of the run immediately when reached. Unlike
a None End (which ends only the current token), this terminates the entire process
instance and any parallel paths.

How it works
Set the fields below. The engine applies the behavior described above.

Input port: termination_context
This port is optional. Inbound context recorded when the terminate end cancels ALL
tokens of the run immediately. Exact value set: object with optional reason (string) and
payload (object). Example: {"reason":"AbortRequested","payload":{"by":"ops"}}.

reason
Optional reason the run was terminated. Exact value set: free-form string. Usage
example: "AbortRequested".
This field is optional.
Allowed values: any text.

payload
Optional context captured at terminate. Exact value set: JSON object with dynamic keys
(no fixed key set). Usage example: {"by":"ops","ticket":"T-9"}.
This field is optional.
Allowed values: an object.

Settings

This node has no settings.

When the call fails
When this step does not continue, read the run error. Then check every required setting
and every required input field above. A name or code that must match another node has to
match character for character. A gateway with no true branch and no default fails the
run.
