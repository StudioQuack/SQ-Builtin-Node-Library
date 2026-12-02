SIGNAL END

What this node is for
BPMN Signal End Event: terminates the current token and broadcasts a named signal when
the path completes. Configure the signal name; catchers subscribed to that signal may
react across the process scope.

How it works
Set the fields below. The engine applies the behavior described above.

Input port: signal
This port is required. Inbound signal to broadcast when this end event is reached. Exact
value set: object with optional payload (object), sealed into every parked signal catch
subscriber's context store (REF-only) before the broadcast. Example:
{"payload":{"sku":"A-1"}}.

payload
Optional data broadcast with the signal. Exact value set: JSON object with dynamic keys
(no fixed key set). Usage example: {"sku":"A-1","qty":10}.
This field is optional.
Allowed values: an object.

Settings

Signal Name
Stored name: name. BPMN signal name broadcast when this end event is reached. Used so
signal catchers can subscribe to the broadcast. Exact value set: non-empty string
identifier. Usage example: "InventoryUpdated".
This setting is required.
Allowed values: any text.

When the call fails
When this step does not continue, read the run error. Then check every required setting
and every required input field above. A name or code that must match another node has to
match character for character. A gateway with no true branch and no default fails the
run.
