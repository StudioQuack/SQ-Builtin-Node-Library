EVENT-BASED GATEWAY

What this node is for
BPMN Event-Based Gateway: waits on competing catch events attached to outgoing flows;
each outgoing flow must land on a catch event, and the first event that occurs wins
(other waiting catches are cancelled). Gateways publish nothing; payloads bypass via the
sealed execution context.

How it works
Set the fields below. The engine applies the behavior described above.

Input port: in
This port is required. Inbound sequence flow into the event-based gateway. Purpose: arm
the race among outgoing catch events; DuckTape may map an upstream field onto msg
(passthrough). Exact value set: sealed execution context plus optional advisory msg
object. Usage example: connect any upstream OUTPUT to this INPUT and map onto msg.

msg
Purpose: inbound payload bypass into the sealed store, map an upstream field when this
gateway should carry that binding. Exact value set: arbitrary JSON object (not emitted
as an engine variable). Usage example: {"orderId":"O-1"}.
This field is optional.
Allowed values: an object.

Output port: out
This port is required. Outbound sequence flow from the event-based gateway. Purpose:
advisory documentation only, each edge must target a catch event; first event wins.
Gateways publish nothing. Exact value set: advisory msg (object passthrough); condition
is N/A. Usage example: {"msg":{}}.

msg
Purpose: documentation that payloads bypass the gateway via the sealed store, the
gateway publishes nothing. Exact value set: arbitrary JSON object (advisory only; not
emitted as an engine variable). Usage example: {"orderId":"O-1"}.
This field is optional.
Allowed values: an object.

Settings

This node has no settings.

When the call fails
When this step does not continue, read the run error. Then check every required setting
and every required input field above. A name or code that must match another node has to
match character for character. A gateway with no true branch and no default fails the
run.
