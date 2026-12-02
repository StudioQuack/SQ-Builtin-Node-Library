MESSAGE CATCH

What this node is for
BPMN Message Intermediate Catch Event: waits mid-process until a correlated inbound
message arrives. Arms a subscription from the input port and configuration, then emits
the matched message on the output port when received.

How it works
Payload is exposed as a sealed SecureEnvelope REF (REF-only rule); dynamic sender keys
are surfaced under payload without being persisted on engine variables. Supports an
optional inline timeout that routes the token via the Timeout output when no message
arrives in time.

Input port: subscription
This port is required. Inbound subscription arming for the message catch. Purpose:
optionally override the correlation key at runtime via a DuckTape mapping (a mapped
correlationKey wins over the Correlation Key panel parameter). The message name is NOT
runtime-overridable: it is baked into the deployed BPMN at deploy time and must come
from the Message Name panel parameter. Exact value set: object with correlationKey
(string, optional). Usage example: {"correlationKey":"O-123"}.

correlationKey
Purpose: narrows the wait to messages for one business instance. A value mapped here via
DuckTape OVERRIDES the Correlation Key panel parameter at runtime. Exact value set:
optional string; when blank everywhere the engine uses the run business key. Usage
example: "O-123".
This field is optional.
Allowed values: any text.

Output port: message
This port is required. Outbound caught message. Purpose: delivers the matched message
identity, sealed payload REF and audit metadata to downstream sequence flows. Exact
value set: object with messageName (string), correlationKey (string), payload (object;
sender-defined dynamic keys, forwarded verbatim), payloadRef (string; SecureEnvelope
id), envelopeMeta (object), receivedAt (ISO-8601 string), messageId (string), senderTier
(string enum: sqs, sqs_pro, backend, external), source (string enum: webhook, bridge).
Usage example:
{"messageName":"order.paid","correlationKey":"O-123","payloadRef":"env_01HXYZ","receivedAt":"2026-08-28T00:00:00Z","senderTier":"sqs_pro","source":"bridge"}.

messageName
Purpose: the name of the message that satisfied the catch. Exact value set: non-empty
string equal to the subscribed message name. Usage example: "order.paid".
This field is required.
Allowed values: any text.

correlationKey
Purpose: the correlation key used when the message was matched. Exact value set: string;
may equal the configured/override key or the run business key when blank was used. Usage
example: "O-123".
This field is optional.
Allowed values: any text.

payload
Purpose: sender-defined message body fields, forwarded verbatim (dynamic keys, no fixed
set). Exact value set: JSON object. Usage example: {"amount":42,"currency":"USD"}.
This field is optional.
Allowed values: an object.

payloadRef
Purpose: SecureEnvelope reference for the sealed payload; downstream nodes unseal on
demand under REF-only rule. Exact value set: non-empty envelope id. Usage example:
"env_01HXYZ...".
This field is optional.
Allowed values: any text.

envelopeMeta
Purpose: sealing metadata for the payloadRef. Exact value set: object with envelopeId,
sealAlg, sealedAt. sealAlg is the algorithm the daemon actually sealed with
(AES-128/192/256-GCM, key-size derived) or "none" when at-rest encryption is disabled.
Usage example:
{"envelopeId":"env_01HXYZ","sealAlg":"AES-256-GCM","sealedAt":"2026-08-28T00:00:00Z"}.
This field is optional.
Allowed values: an object.

receivedAt
Purpose: UTC instant when the engine matched the inbound message. Exact value set:
ISO-8601 datetime string. Usage example: "2026-08-28T00:00:00.000Z".
This field is required.
Allowed values: any text.

messageId
Purpose: unique id of the received message; used for deduplication and audit
correlation. Exact value set: non-empty string. Usage example: "msg_01HXYZ...".
This field is required.
Allowed values: any text.

senderTier
Purpose: origin tier of the message; used for compliance boundary decisions (per section
08H). Exact value set: one of "sqs", "sqs_pro", "backend", "external". Usage example:
"sqs_pro".
This field is optional.
Allowed values: sqs, sqs_pro, backend, or external.

source
Purpose: how the message reached this daemon. Exact value set: "webhook" (external
ingress; senderTier is external) or "bridge" (intra-engine throw/end delivery;
senderTier is this daemon's own tier). Usage example: "bridge".
This field is optional.
Allowed values: any text.

Output port: timeout
This port is optional. Outbound path taken when no matching message arrives within the
configured timeoutMs. Exact value set: object with timedOut (boolean, always true),
waitedMs (integer), lastCheckedAt (ISO-8601). Only emitted when timeoutMs > 0 and
onTimeoutBehavior="route".

timedOut
Purpose: signals the timeout branch fired. Exact value set: true. Example: true.
This field is required.
Allowed values: yes or no.

waitedMs
Purpose: how long the catch actually waited before giving up. Exact value set:
non-negative integer milliseconds. Example: 60000.
This field is required.
Allowed values: a whole number.

lastCheckedAt
Purpose: UTC instant of the timeout decision. Exact value set: ISO-8601 datetime string.
Example: "2026-08-28T00:01:00.000Z".
This field is required.
Allowed values: any text.

Settings

Message Name
Stored name: name. Purpose: the message name this intermediate catch waits for.
Deploy-time only, baked into the deployed BPMN subscription; the Subscription input port
cannot override it at runtime. Exact value set: required non-empty string. Usage
example: "order.paid".
This setting is required.
Allowed values: any text.

Correlation Key
Stored name: correlationKey. Purpose: default correlation key for matching inbound
messages; a DuckTape mapping to the Subscription port's correlationKey field overrides
it at runtime. Exact value set: optional string; blank means the engine uses
businessKeyExpression or the run business key. Usage example: "O-123" or "" (blank →
business key).
This setting is optional.
Allowed values: any text.

Business Key Expression
Stored name: businessKeyExpression. Purpose: JUEL expression evaluated against the
inbound message envelope to derive the correlation key when correlationKey is blank (the
engine expression-based correlation). Exact value set: JUEL expression string or blank.
Usage example: "${msg.orderId}".
This setting is optional.
Allowed values: any text.

Timeout (ms)
Stored name: timeoutMs. Purpose: maximum time to wait for a matching message before
firing the Timeout output; 0 disables the timeout (wait forever). Exact value set:
non-negative integer milliseconds. Usage example: 60000.
This setting is optional. The default is 0.
Allowed values: a whole number.

On Timeout
Stored name: onTimeoutBehavior. Purpose: what to do when timeoutMs elapses. "route"
emits the Timeout output; "cancel" cancels the token; "error" throws error
timeout.expired. Exact value set: one of "route", "cancel", "error". Usage example:
"route".
This setting is optional. The default is route.
Allowed values: route, cancel, or error.

When the call fails
When this step does not continue, read the run error. Then check every required setting
and every required input field above. A name or code that must match another node has to
match character for character. A gateway with no true branch and no default fails the
run.
