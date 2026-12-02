NONE THROW

What this node is for
BPMN None Intermediate Throw Event: a pass-through / documentation point on the sequence
flow. It does not correlate a message, signal, escalation, compensation, or link; the
token continues with the inbound context.

How it works
Exact value set: engine-managed throw with bpmnType none.intermediate.throw.event.
Example: place after a milestone label in the diagram to mark "payment authorized"
without changing runtime routing.

Input port: in
This port is required. Inbound pass-through context. Purpose: accept the current
token/data so it can be forwarded unchanged for documentation or milestone marking.
Exact value set: JSON object with dynamic keys (no fixed key set). Example:
{"orderId":"O-1","milestone":"payment_authorized"}.

payload
Purpose: arbitrary process context entering the none throw. Exact value set: JSON object
with dynamic keys (no fixed key set). Example:
{"orderId":"O-1","milestone":"payment_authorized"}.
This field is optional.
Allowed values: an object.

Output port: out
This port is required. Outbound pass-through context. Purpose: forward the inbound
token/data to the next sequence flow without correlation side effects. Exact value set:
JSON object mirroring the inbound context. Example:
{"orderId":"O-1","milestone":"payment_authorized"}.

payload
Purpose: process context exiting the none throw (same shape as input). Exact value set:
JSON object with dynamic keys (no fixed key set). Example:
{"orderId":"O-1","milestone":"payment_authorized"}.
This field is optional.
Allowed values: an object.

Settings

This node has no settings.

When the call fails
When this step does not continue, read the run error. Then check every required setting
and every required input field above. A name or code that must match another node has to
match character for character. A gateway with no true branch and no default fails the
run.
