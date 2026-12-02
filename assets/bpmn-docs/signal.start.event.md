SIGNAL START

What this node is for
BPMN Signal Start Event: the process starts when a named broadcast signal is received.
Unlike messages, signals are not point-to-point; any waiting signal start with a
matching name may start.

How it works
Configure the signal name. Note: a signal-started run carries no addressable run context
(no businessKey at broadcast time), so the output port is a routing handle only, no data
envelope is delivered on start.

Output port: signal_payload
This port is required. Routing handle for the started run's outgoing sequence flow. No
data envelope is delivered: a signal start fires via broadcast (signalEventReceived),
which starts every subscribed instance without a per-instance businessKey, so there is
no run context to seal a payload under. Standing limitation, see T-42.

This port has no fields.

Settings

Signal Name
Stored name: name. BPMN signal name this start event listens for. Used to match
broadcast signals that should start a new process instance. Exact value set: non-empty
string identifier. Usage example: "InventoryUpdated".
This setting is required.
Allowed values: any text.

When the call fails
When this step does not continue, read the run error. Then check every required setting
and every required input field above. A name or code that must match another node has to
match character for character. A gateway with no true branch and no default fails the
run.
