NONE END

What this node is for
BPMN None End Event: terminates the current token when reached. No message, signal,
error, escalation, compensation, or terminate semantics are published.

How it works
Use when a path simply completes successfully.

Input port: completion_context
This port is optional. Inbound completion context for the ending token. Carries optional
final payload or status from the upstream path before the token terminates. Exact value
set: object with dynamic keys (no fixed key set). Example:
{"status":"completed","orderId":"O-1"}.

payload
Optional final payload associated with path completion. Used to record or audit what the
path produced before ending. Exact value set: JSON object with dynamic keys (no fixed
key set). Usage example: {"orderId":"O-1","result":"ok"}.
This field is optional.
Allowed values: an object.

Settings

This node has no settings.

When the call fails
When this step does not continue, read the run error. Then check every required setting
and every required input field above. A name or code that must match another node has to
match character for character. A gateway with no true branch and no default fails the
run.
