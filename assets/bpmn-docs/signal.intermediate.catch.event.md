SIGNAL CATCH

What this node is for
BPMN Signal Intermediate Catch Event: waits mid-process until a named signal is
broadcast. Arms a subscription for the configured signal name, then emits signal_payload
when the signal is received.

How it works
Set the fields below. The engine applies the behavior described above.

Input port: subscription
This port is optional. Flow connection handle only, carries no data fields. The signal
name this catch waits for is set in the node's configuration parameters; the broadcast
payload arrives sealed under this run's businessKey when the signal fires.

This port has no fields.

Output port: signal_payload
This port is required. Outbound caught signal payload. Purpose: delivers the signal
identity and any sealed payload fields to downstream flows. Exact value set: object with
signalName (string) plus optional sealed payload object from the broadcaster, the daemon
writes no name twin (F3 unified on signalName). Usage example:
{"signalName":"shipment.ready","payload":{"trackingId":"T-9"}}.

signalName
Purpose: name of the signal that woke this catch. Canonical shortCode is signalName,
aligned with the signal start OUT envelope (F3 unification; the daemon writes only
signalName). Exact value set: non-empty string. Usage example: "GlobalAbort".
This field is required.
Allowed values: any text.

payload
Purpose: sealed signal body fields from the broadcaster; forwarded without reshaping.
Exact value set: JSON object with sender-defined keys (no fixed key set). Usage example:
{"trackingId":"T-9"}.
This field is optional.
Allowed values: an object.

Settings

Signal Name
Stored name: name. Purpose: the signal name this intermediate catch waits for.
Deploy-time only, baked into the deployed BPMN subscription; the Subscription input port
is a flow handle and carries no data fields. Exact value set: required non-empty string.
Usage example: "shipment.ready".
This setting is required.
Allowed values: any text.

When the call fails
When this step does not continue, read the run error. Then check every required setting
and every required input field above. A name or code that must match another node has to
match character for character. A gateway with no true branch and no default fails the
run.
