# Message Throw

## Overview

Message Throw (`message.intermediate.throw.event`) is the BPMN 2.0 Message Intermediate Throw Event. Template version 1.4.0. Category: BPMN Events. Node type: `intermediate`.

BPMN Message Intermediate Throw Event: emits a named message into the process correlation/messaging layer while the token continues. Use when a mid-flow step must notify another catch, participant, or external correlation on a known message name. Payload is sealed into a SecureEnvelope before transmission (REF-only rule). Supports explicit correlation key, delivery mode and retry policy for cross-tier (SQS ↔ backend ↔ SQS_pro) messaging. Exact value set: engine-managed throw with bpmnType message.intermediate.throw.event.

## BPMN 2.0 semantics

Notation is a double thin circle with a filled envelope. The token continues after the throw.

The catalog maps `message.intermediate.throw.event` to an `IntermediateThrowEvent` plus a `MessageEventDefinition`.

## Ports

| Name | Direction | Value | Required | Connections |
| --- | --- | --- | --- | --- |
| Message | INPUT | `message` | yes | 1 |
| Emit Result | OUTPUT | `emit_result` | yes | unlimited |

### Message

Inbound message throw request. Purpose: supply the message name, optional correlation key, and payload (or pre-sealed payloadRef) to emit. Exact value set: object with name (string, optional), correlationKey (string, optional), payload (object, optional), payloadRef (string, optional), envelopeMeta (object, optional). Example: {"name":"OrderShipped","correlationKey":"O-1","payload":{"orderId":"O-1"}}.

| Field | Label | Type | Required | Meaning |
| --- | --- | --- | --- | --- |
| `messageName` | Message Name | string | no | Purpose: message name to throw at runtime; overrides or supplements the configured name when provided. Canonical shortCode is messageName — aligned with the catch/start OUT envelope so DuckTape mappings line up by field name (the daemon still accepts the legacy name spelling on already-saved mappings). Exact value set: non-empty string matching a catch/correlation message name, or blank. Usage example: "OrderCompleted". |
| `correlationKey` | Correlation Key | string | no | Purpose: narrows delivery to a specific business instance. Exact value set: optional string; blank falls back to configured correlationKey / businessKeyExpression / run business key. Example: "O-123". |
| `payload` | Payload | object | no | Purpose: business data attached to the thrown message. Always sealed into a SecureEnvelope before delivery (REF-only rule — sealing is unconditional). Exact value set: JSON object with dynamic keys. Example: {"orderId":"O-1","status":"shipped"}. |
| `payloadRef` | Payload Ref | string | no | Purpose: reference to an already sealed SecureEnvelope; when set, the engine forwards it verbatim and ignores payload. Exact value set: non-empty envelope id or blank. Example: "env_01HXYZ...". |
| `envelopeMeta` | Envelope Meta | object | no | Purpose: sealing metadata carried alongside payloadRef. Exact value set: object with envelopeId, sealAlg, sealedAt (as produced by the catching node's envelope). Example: {"envelopeId":"env_01HXYZ","sealAlg":"AES-256-GCM","sealedAt":"2026-08-28T00:00:00Z"}. |

### Emit Result

Outbound emit acknowledgement after the message throw. Purpose: confirm the throw completed, expose the assigned messageId and audit reference, and report delivery outcome for retries. Exact value set: object with success (boolean), timestamp (ISO-8601 string), messageId (string), auditRef (string), attempts (integer), deliveryMode (string).

| Field | Label | Type | Required | Meaning |
| --- | --- | --- | --- | --- |
| `success` | Success | boolean | yes | Purpose: whether the message was thrown successfully. Exact value set: true or false. Example: true. |
| `timestamp` | Timestamp | string | yes | Purpose: UTC instant when the throw completed. Exact value set: ISO-8601 datetime string. Example: "2026-08-28T00:00:00.000Z". |
| `messageId` | Message Id | string | yes | Purpose: engine-assigned unique id for the emitted message; used by catchers/audit to deduplicate. Exact value set: non-empty string. Example: "msg_01HXYZ...". |
| `auditRef` | Audit Ref | string | yes | Purpose: pointer into the append-only audit_event chain for this throw. Exact value set: non-empty audit event id. Example: "ae_01HXYZ...". |
| `attempts` | Attempts | integer | no | Purpose: number of delivery attempts made (≥1). Exact value set: positive integer. Example: 1. |
| `deliveryMode` | Delivery Mode | string | no | Purpose: effective delivery mode used. Exact value set: "sync" or "fire_and_forget". Example: "sync". |

## Configuration Parameters

| Short code | Label | Type | Required | Instance-editable |
| --- | --- | --- | --- | --- |
| `name` | Message Name | string | yes | yes |
| `correlationKey` | Correlation Key | string | no | yes |
| `businessKeyExpression` | Business Key Expression | string | no | yes |
| `deliveryMode` | Delivery Mode | string | no | yes |
| `targetKind` | Target Kind | string | no | yes |
| `retryPolicy` | Retry Policy | object | no | yes |

**`name`** — Purpose: default BPMN message name thrown by this event when the input name is empty. Exact value set: non-empty string that must match a paired Message Catch / correlation name. Example: "OrderShipped".

**`correlationKey`** — Purpose: default correlation key for delivery; overridable by input message.correlationKey. Exact value set: optional string; blank means the engine uses businessKeyExpression or the run business key. On the message-start fan-out leg an authored key also travels as the addressed key, so a message-start node with a matching static correlationKey filter fires (blank here means the business-key fallback is NOT forwarded there). Example: "O-123".

**`businessKeyExpression`** — Purpose: JUEL expression evaluated against the outbound message to derive the correlation key when correlationKey is blank. Exact value set: JUEL expression string or blank. Example: "${payload.orderId}".

**`deliveryMode`** — Purpose: delivery semantics for the throw. "sync" delivers in-thread with the configured retryPolicy and the token waits for the outcome; "fire_and_forget" makes exactly one attempt and never retries. Exact value set: "sync" \| "fire_and_forget". Example: "sync".

**`targetKind`** — Purpose: restricts delivery to one receiver kind. "MESSAGE_CATCH" delivers only to a waiting Message Catch (a correlation key is required); "MESSAGE_START" only starts new instances through a matching Message Start. Blank fans out per BPMN throw semantics: catch delivery first, then start. Exact value set: "MESSAGE_CATCH" \| "MESSAGE_START" \| blank. Example: "MESSAGE_START".

**`retryPolicy`** — Purpose: retry configuration for transient send failures. Exact value set: object with maxAttempts (integer, default 3), backoffMs (integer initial backoff, default 500), backoffMultiplier (number, default 2.0), maxBackoffMs (integer cap, default 30000). Example: {"maxAttempts":5,"backoffMs":1000,"backoffMultiplier":2,"maxBackoffMs":60000}.

## Usage notes

- Use Message Throw when a later step of the same run, or another run, must be notified and this token should continue.
- `sync` waits for the delivery outcome and retries from Retry Policy. `fire_and_forget` makes one attempt and does not retry.
- Read Emit Result for `success`, `messageId`, and `attempts`. Map `payload` or pass an existing `payloadRef`.
- The template records a small footprint for this node: 1 CPU, 256 MB RAM, 128 MB disk.
