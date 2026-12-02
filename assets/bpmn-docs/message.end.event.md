MESSAGE END

What this node is for
BPMN Message End Event: terminates the current token and publishes a named message when
the path completes. Configure the message name and (optionally) a correlation key; the
inbound message port supplies the payload sent with that message.

How it works
Payload is sealed into a SecureEnvelope before transmission and only a REF is placed on
engine variables (REF-only rule). An end event has no downstream, so there is
deliberately no emit_result OUT port, the publish outcome lives on the node's run record
and log row.

Input port: message
This port is required. Inbound message to publish when this end event is reached.
Includes optional overrides for message name, correlation key, payload and pre-sealed
envelope reference. Exact value set: object with name (string, optional; falls back to
config), correlationKey (string, optional; falls back to config or run business key),
payload (object, optional; sealed by engine before send) and payloadRef (string,
optional; when set the engine skips resealing and forwards the referenced envelope).
Example: {"name":"OrderCompleted","correlationKey":"O-1","payload":{"orderId":"O-1"}}.

messageName
Purpose: message name to throw at runtime; overrides or supplements the configured name
when provided. Canonical shortCode is messageName, aligned with the catch/start OUT
envelope so DuckTape mappings line up by field name (the daemon still accepts the legacy
name spelling on already-saved mappings). Exact value set: non-empty string matching a
catch/correlation message name, or blank. Usage example: "OrderCompleted".
This field is optional.
Allowed values: any text.

correlationKey
Purpose: narrows delivery to a specific business instance; blank falls back to
configured value or the run business key. Exact value set: optional string. Usage
example: "O-123".
This field is optional.
Allowed values: any text.

payload
Purpose: business body sealed and published with the end message. Sealed into a
SecureEnvelope before transmission (REF-only rule). Exact value set: JSON object with
dynamic keys. Usage example: {"orderId":"O-1","status":"shipped"}.
This field is optional.
Allowed values: an object.

payloadRef
Purpose: reference to a pre-sealed SecureEnvelope containing the payload; when provided,
the engine forwards it verbatim instead of resealing payload. Exact value set: non-empty
envelope id or blank. Usage example: "env_01HXYZ...".
This field is optional.
Allowed values: any text.

envelopeMeta
Purpose: sealing metadata carried alongside payloadRef for audit. Exact value set:
object with envelopeId (string), sealAlg (string; the daemon's actual seal algorithm, or
"none" when at-rest encryption is disabled), sealedAt (ISO-8601). Usage example:
{"envelopeId":"env_01HXYZ","sealAlg":"AES-256-GCM","sealedAt":"2026-08-28T00:00:00Z"}.
This field is optional.
Allowed values: an object.

Settings

Message Name
Stored name: name. BPMN message name published when this end event is reached. Used so
catchers can match the outbound message; may be overridden by the inbound message.name.
Exact value set: non-empty string identifier. Usage example: "OrderCompleted".
This setting is required.
Allowed values: any text.

Correlation Key
Stored name: correlationKey. Purpose: default correlation key for delivery; overridable
by input message.correlationKey. Exact value set: optional string; blank means the
engine uses the run business key. On the message-start fan-out leg an authored key also
travels as the addressed key, so a message-start node with a matching static
correlationKey filter fires (blank here means the business-key fallback is NOT forwarded
there). Usage example: "O-123" or "" (blank â†’ business key).
This setting is optional.
Allowed values: any text.

Business Key Expression
Stored name: businessKeyExpression. Purpose: JUEL expression evaluated against the
outbound message to derive the correlation/business key when correlationKey is blank.
Exact value set: JUEL expression string or blank. Usage example: "${payload.orderId}".
This setting is optional.
Allowed values: any text.

Target Kind
Stored name: targetKind. Purpose: restricts delivery to one receiver kind.
"MESSAGE_CATCH" delivers only to a waiting Message Catch (a correlation key is
required); "MESSAGE_START" only starts new instances through a matching Message Start.
Blank fans out per BPMN throw semantics: catch delivery first, then start. Exact value
set: "MESSAGE_CATCH", "MESSAGE_START", blank. Example: "MESSAGE_START".
This setting is optional.
Allowed values: any text.

When the call fails
When this step does not continue, read the run error. Then check every required setting
and every required input field above. A name or code that must match another node has to
match character for character. A gateway with no true branch and no default fails the
run.
