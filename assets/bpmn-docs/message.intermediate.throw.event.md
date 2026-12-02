MESSAGE THROW

What this node is for
BPMN Message Intermediate Throw Event: emits a named message into the process
correlation/messaging layer while the token continues. Use when a mid-flow step must
notify another catch, participant, or external correlation on a known message name.

How it works
Payload is sealed into a SecureEnvelope before transmission (REF-only rule). Supports
explicit correlation key, delivery mode and retry policy for cross-tier (SQS â†” backend
â†” SQS_pro) messaging. Exact value set: engine-managed throw with bpmnType
message.intermediate.throw.event.

Input port: message
This port is required. Inbound message throw request. Purpose: supply the message name,
optional correlation key, and payload (or pre-sealed payloadRef) to emit. Exact value
set: object with name (string, optional), correlationKey (string, optional), payload
(object, optional), payloadRef (string, optional), envelopeMeta (object, optional).
Example: {"name":"OrderShipped","correlationKey":"O-1","payload":{"orderId":"O-1"}}.

messageName
Purpose: message name to throw at runtime; overrides or supplements the configured name
when provided. Canonical shortCode is messageName, aligned with the catch/start OUT
envelope so DuckTape mappings line up by field name (the daemon still accepts the legacy
name spelling on already-saved mappings). Exact value set: non-empty string matching a
catch/correlation message name, or blank. Usage example: "OrderCompleted".
This field is optional.
Allowed values: any text.

correlationKey
Purpose: narrows delivery to a specific business instance. Exact value set: optional
string; blank falls back to configured correlationKey / businessKeyExpression / run
business key. Example: "O-123".
This field is optional.
Allowed values: any text.

payload
Purpose: business data attached to the thrown message. Always sealed into a
SecureEnvelope before delivery (REF-only rule, sealing is unconditional). Exact value
set: JSON object with dynamic keys. Example: {"orderId":"O-1","status":"shipped"}.
This field is optional.
Allowed values: an object.

payloadRef
Purpose: reference to an already sealed SecureEnvelope; when set, the engine forwards it
verbatim and ignores payload. Exact value set: non-empty envelope id or blank. Example:
"env_01HXYZ...".
This field is optional.
Allowed values: any text.

envelopeMeta
Purpose: sealing metadata carried alongside payloadRef. Exact value set: object with
envelopeId, sealAlg, sealedAt (as produced by the catching node's envelope). Example:
{"envelopeId":"env_01HXYZ","sealAlg":"AES-256-GCM","sealedAt":"2026-08-28T00:00:00Z"}.
This field is optional.
Allowed values: an object.

Output port: emit_result
This port is required. Outbound emit acknowledgement after the message throw. Purpose:
confirm the throw completed, expose the assigned messageId and audit reference (F-02),
and report delivery outcome for retries. Exact value set: object with success (boolean),
timestamp (ISO-8601 string), messageId (string), auditRef (string), attempts (integer),
deliveryMode (string).

success
Purpose: whether the message was thrown successfully. Exact value set: true or false.
Example: true.
This field is required.
Allowed values: yes or no.

timestamp
Purpose: UTC instant when the throw completed. Exact value set: ISO-8601 datetime
string. Example: "2026-08-28T00:00:00.000Z".
This field is required.
Allowed values: any text.

messageId
Purpose: engine-assigned unique id for the emitted message; used by catchers/audit to
deduplicate. Exact value set: non-empty string. Example: "msg_01HXYZ...".
This field is required.
Allowed values: any text.

auditRef
Purpose: pointer into the append-only audit_event chain (F-02) for this throw. Exact
value set: non-empty audit event id. Example: "ae_01HXYZ...".
This field is required.
Allowed values: any text.

attempts
Purpose: number of delivery attempts made (â‰¥1). Exact value set: positive integer.
Example: 1.
This field is optional.
Allowed values: a whole number.

deliveryMode
Purpose: effective delivery mode used. Exact value set: "sync" or "fire_and_forget".
Example: "sync".
This field is optional.
Allowed values: any text.

Settings

Message Name
Stored name: name. Purpose: default BPMN message name thrown by this event when the
input name is empty. Exact value set: non-empty string that must match a paired Message
Catch / correlation name. Example: "OrderShipped".
This setting is required.
Allowed values: any text.

Correlation Key
Stored name: correlationKey. Purpose: default correlation key for delivery; overridable
by input message.correlationKey. Exact value set: optional string; blank means the
engine uses businessKeyExpression or the run business key. On the message-start fan-out
leg an authored key also travels as the addressed key, so a message-start node with a
matching static correlationKey filter fires (blank here means the business-key fallback
is NOT forwarded there). Example: "O-123".
This setting is optional.
Allowed values: any text.

Business Key Expression
Stored name: businessKeyExpression. Purpose: JUEL expression evaluated against the
outbound message to derive the correlation key when correlationKey is blank. Exact value
set: JUEL expression string or blank. Example: "${payload.orderId}".
This setting is optional.
Allowed values: any text.

Delivery Mode
Stored name: deliveryMode. Purpose: delivery semantics for the throw. "sync" delivers
in-thread with the configured retryPolicy and the token waits for the outcome;
"fire_and_forget" makes exactly one attempt and never retries. Exact value set: "sync",
"fire_and_forget". Example: "sync".
This setting is optional. The default is sync.
Allowed values: any text.

Target Kind
Stored name: targetKind. Purpose: restricts delivery to one receiver kind.
"MESSAGE_CATCH" delivers only to a waiting Message Catch (a correlation key is
required); "MESSAGE_START" only starts new instances through a matching Message Start.
Blank fans out per BPMN throw semantics: catch delivery first, then start. Exact value
set: "MESSAGE_CATCH", "MESSAGE_START", blank. Example: "MESSAGE_START".
This setting is optional.
Allowed values: any text.

Retry Policy
Stored name: retryPolicy. Purpose: retry configuration for transient send failures.
Exact value set: object with maxAttempts (integer, default 3), backoffMs (integer
initial backoff, default 500), backoffMultiplier (number, default 2.0), maxBackoffMs
(integer cap, default 30000). Example:
{"maxAttempts":5,"backoffMs":1000,"backoffMultiplier":2,"maxBackoffMs":60000}.
This setting is optional. The default is
{"maxAttempts":3,"backoffMs":500,"backoffMultiplier":2,"maxBackoffMs":30000}.
Allowed values: an object.

When the call fails
When this step does not continue, read the run error. Then check every required setting
and every required input field above. A name or code that must match another node has to
match character for character. A gateway with no true branch and no default fails the
run.
