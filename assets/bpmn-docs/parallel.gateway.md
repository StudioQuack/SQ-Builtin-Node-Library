PARALLEL GATEWAY

What this node is for
BPMN Parallel Gateway (AND): unconditional fork/join of sequence flows. All outgoing
edges are taken together (fork) and all incoming edges must arrive before the join
continues.

How it works
The engine also auto-inserts synthetic forks/joins for high-degree nodes. Gateways
publish nothing; payloads bypass via the sealed execution context.

Input port: in
This port is required. Inbound sequence flow into the parallel gateway. Purpose: receive
tokens for fork (one arrival) or join (all arrivals); DuckTape may map an upstream field
onto msg (passthrough). Exact value set: sealed execution context plus optional advisory
msg object. Usage example: connect upstream OUTPUTs to this INPUT for a join and map
onto msg.

msg
Purpose: inbound payload bypass into the sealed store, map an upstream field when this
gateway should carry that binding. Exact value set: arbitrary JSON object (not emitted
as an engine variable). Usage example: {"orderId":"O-1"}.
This field is optional.
Allowed values: an object.

Output port: out
This port is required. Outbound sequence flow from the parallel gateway. Purpose:
advisory documentation only, gateways publish nothing; all outgoing edges carry the
sealed context forward unconditionally. Exact value set: advisory msg (object
passthrough); condition is N/A for parallel. Usage example: {"msg":{}}.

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
