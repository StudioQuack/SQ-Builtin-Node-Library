ESCALATION END

What this node is for
BPMN Escalation End Event: raises a named escalation (code) and ends the current branch.
The escalation fires every matching escalation boundary event in the SAME run; delivery
is listener-driven and instance-scoped, interrupting vs non-interrupting is the
boundary's own setting.

How it works
Use for non-error business escalations that should still terminate the branch. Exact
value set: engine-managed end with bpmnType escalation.end.event. Example: end with code
ESC_L2, caught by an escalation boundary configured with code ESC_L2.

Input port: escalation
This port is required. Inbound escalation raised when this end event is reached.
Purpose: optionally override the escalation code at runtime. Exact value set: object
with schema field code (string). Example: {"code":"ESC_L2"}.

code
Escalation code raised at runtime; overrides the configured code when provided. Used to
match escalation boundary handlers in the same run. Exact value set: non-empty string
identifier. Usage example: "ESC_L2".
This field is optional.
Allowed values: any text.

Settings

Escalation Code
Stored name: code. Escalation code raised when this end event is reached. Used so
escalation catchers can match; may be overridden by inbound escalation.code. Exact value
set: non-empty string identifier. Usage example: "ESC_L2".
This setting is required.
Allowed values: any text.

When the call fails
When this step does not continue, read the run error. Then check every required setting
and every required input field above. A name or code that must match another node has to
match character for character. A gateway with no true branch and no default fails the
run.
