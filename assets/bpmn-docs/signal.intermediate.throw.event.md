SIGNAL THROW

What this node is for
BPMN Signal Intermediate Throw Event: broadcasts a named signal so one or more Signal
Catch events (or other subscribers) can react while the throwing token continues. Use
for broadcast-style mid-flow coordination.

How it works
Exact value set: engine-managed throw with bpmnType signal.intermediate.throw.event.
Example: throw signal InventoryLow with payload {"sku":"A-9","qty":2}.

Input port: signal
This port is required. Inbound signal throw request. Purpose: optional payload broadcast
with the configured signal; sealed into every parked signal catch subscriber's context
store (REF-only) before the native broadcast wakes them. Exact value set: object with
schema field payload (object). Example: {"payload":{"sku":"A-9","qty":2}}.

payload
Purpose: business data attached to the thrown signal for catch-side consumers. Exact
value set: JSON object with dynamic keys (no fixed key set). Example:
{"sku":"A-9","qty":2}.
This field is optional.
Allowed values: an object.

Output port: emit_result
This port is required. Outbound emit acknowledgement after the signal throw. Purpose:
confirm the broadcast completed and when. Exact value set: object with schema fields
success (boolean) and timestamp (string). Example:
{"success":true,"timestamp":"2026-08-11T00:00:00.000Z"}.

success
Purpose: whether the signal was thrown successfully. Exact value set: true or false.
Example: true.
This field is required.
Allowed values: yes or no.

timestamp
Purpose: UTC instant when the throw completed. Exact value set: ISO-8601 datetime
string. Example: "2026-08-11T00:00:00.000Z".
This field is required.
Allowed values: any text.

Settings

Signal Name
Stored name: name. Purpose: the BPMN signal name thrown by this event. Deploy-time only,
the signal INPUT port carries only a payload field, no name override. Exact value set:
non-empty string that must match subscribed Signal Catch names. Example: "InventoryLow".
This setting is required.
Allowed values: any text.

When the call fails
When this step does not continue, read the run error. Then check every required setting
and every required input field above. A name or code that must match another node has to
match character for character. A gateway with no true branch and no default fails the
run.
