ESCALATION THROW

What this node is for
BPMN Escalation Intermediate Throw Event: raises a named escalation (code) that fires
every matching escalation boundary event in the SAME run while the token continues.
Delivery is listener-driven and instance-scoped (the designer's flat graphs: the run is
the scope); interrupting vs non-interrupting is the boundary's own setting.

How it works
Exact value set: engine-managed throw with bpmnType escalation.intermediate.throw.event.
Example: throw code LATE_APPROVAL, caught by an escalation boundary configured with code
LATE_APPROVAL.

Input port: escalation
This port is required. Inbound escalation throw request. Purpose: optionally override
the escalation code at runtime. Exact value set: object with schema field code (string).
Example: {"code":"LATE_APPROVAL"}.

code
Purpose: escalation code thrown at runtime; overrides the configured code when provided.
Exact value set: non-empty string matching a catch-side escalation boundary code.
Example: "LATE_APPROVAL".
This field is optional.
Allowed values: any text.

Output port: emit_result
This port is required. Outbound emit acknowledgement after the escalation throw.
Purpose: confirm the throw completed and when. Exact value set: object with schema
fields success (boolean) and timestamp (string). Example:
{"success":true,"timestamp":"2026-08-11T00:00:00.000Z"}.

success
Purpose: whether the escalation was thrown successfully. Exact value set: true or false.
Example: true.
This field is required.
Allowed values: yes or no.

timestamp
Purpose: UTC instant when the throw completed. Exact value set: ISO-8601 datetime
string. Example: "2026-08-11T00:00:00.000Z".
This field is required.
Allowed values: any text.

Settings

Escalation Code
Stored name: code. Purpose: default escalation code thrown when the input code is empty.
Exact value set: non-empty string matching catch-side escalation code filters. Example:
"LATE_APPROVAL".
This setting is required.
Allowed values: any text.

When the call fails
When this step does not continue, read the run error. Then check every required setting
and every required input field above. A name or code that must match another node has to
match character for character. A gateway with no true branch and no default fails the
run.
