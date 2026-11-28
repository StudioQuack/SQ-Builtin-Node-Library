# Message Start

## Overview

Message Start (`message.start.event`) is the BPMN 2.0 Message Start Event. Template version 1.3.0. Category: BPMN Events. Node type: `start`.

BPMN Message Start Event: the process instance starts when a named message arrives. The run's id (business key) is always a minted unique id; the configured correlationKey / businessKeyExpression (or the caller's addressed key) rides as the run's correlation key — correlation data the run stays addressable by on its later catch nodes. Payload is exposed as a sealed SecureEnvelope REF (REF-only rule); sender-defined dynamic fields are surfaced under payload without being persisted on engine variables.

## BPMN 2.0 semantics

Notation is a single thin circle with a hollow envelope. A hollow marker means the event catches.

The catalog maps `message.start.event` to a `StartEvent` plus a `MessageEventDefinition`.

## Ports

| Name | Direction | Value | Required | Connections |
| --- | --- | --- | --- | --- |
| Message | OUTPUT | `message` | yes | unlimited |

### Message

Outbound message payload for the started run. Exposes the configured message name, correlation key, sealed payload REF, envelope metadata, sender tier / ingress source, timestamps and any inbound msg keys as dynamic children. Exact value set: object with messageName (string), correlationKey (string), payload (object; dynamic keys, forwarded verbatim), payloadRef (string), envelopeMeta (object), receivedAt (ISO-8601 string), messageId (string), source (string enum: webhook | api | correlation | scheduler), senderTier (string enum: sqs | sqs_pro | backend | external).

| Field | Label | Type | Required | Meaning |
| --- | --- | --- | --- | --- |
| `messageName` | Message Name | string | yes | Purpose: name of the BPMN message that started this run. Exact value set: non-empty string matching the configured message name. Usage example: "OrderReceived". |
| `correlationKey` | Correlation Key | string | no | Purpose: correlation key that started the run; equals the value derived from correlationKey / businessKeyExpression, or the run business key when both are blank. Exact value set: string. Usage example: "O-123". |
| `payload` | Payload | object | no | Purpose: sender-defined message body, forwarded verbatim (dynamic keys, no fixed set). Exact value set: JSON object. Usage example: {"orderId":"O-1","amount":42}. |
| `payloadRef` | Payload Ref | string | no | Purpose: SecureEnvelope reference for the sealed payload. Exact value set: non-empty envelope id. Usage example: "env_01HXYZ...". |
| `envelopeMeta` | Envelope Meta | object | no | Purpose: sealing metadata for the payloadRef. Exact value set: object with envelopeId, sealAlg, sealedAt. sealAlg is the algorithm the daemon actually sealed with (AES-128/192/256-GCM, key-size derived) or "none" when at-rest encryption is disabled. Usage example: {"envelopeId":"env_01HXYZ","sealAlg":"AES-256-GCM","sealedAt":"2026-08-28T00:00:00Z"}. |
| `receivedAt` | Received At | string | yes | Purpose: UTC instant when the engine received the starting message. Exact value set: ISO-8601 datetime string. Usage example: "2026-08-28T00:00:00.000Z". |
| `messageId` | Message Id | string | yes | Purpose: unique id of the starting message; used for deduplication and audit correlation. Exact value set: non-empty string. Usage example: "msg_01HXYZ...". |
| `source` | Source | string | no | Purpose: ingress source that produced the message. Exact value set: "webhook" \| "api" \| "correlation" \| "scheduler". Usage example: "webhook". |
| `senderTier` | Sender Tier | string | no | Purpose: origin tier of the message; used for compliance boundary decisions (per section 08H). Exact value set: "sqs" \| "sqs_pro" \| "backend" \| "external". Usage example: "sqs_pro". |

## Configuration Parameters

| Short code | Label | Type | Required | Instance-editable |
| --- | --- | --- | --- | --- |
| `name` | Message Name | string | yes | yes |
| `correlationKey` | Correlation Key | string | no | yes |
| `businessKeyExpression` | Business Key Expression | string | no | yes |

**`name`** — BPMN message name this start event listens for. Used to match inbound messages that should start a new process instance. Exact value set: non-empty string identifier. Usage example: "OrderReceived".

**`correlationKey`** — Purpose: static match filter for inbound starts, consulted only when businessKeyExpression is blank. The start fires ONLY when the inbound delivery's addressed key equals this value; the matched key then rides as the new run's correlation key (the run's id itself is always a minted unique id — a caller/authored key is never the run id, so the same key may start any number of runs). Blank means no filtering: the run's correlation key comes from businessKeyExpression, else the caller's workflowInstanceId, else none. The addressed key is the webhook call's workflowInstanceId, or — on the intra-engine throw-to-start fan-out — the thrower's authored correlationKey (its businessKey fallback is never forwarded, so an unkeyed throw cannot trip a filtered start). Exact value set: optional string. Usage example: "O-123".

**`businessKeyExpression`** — Purpose: derives the new run's CORRELATION key from the inbound message payload, so the run stays addressable by a domain id on its later catch nodes (the run's id itself is always a minted unique id — correlation keys need not be unique; a key shared by several runs addresses none of them, per the ambiguous-match no-match rule). Supported shape: ${msg.field} or ${msg.field.nested} dot-path lookup; a value without the ${msg...} wrapper is used as a literal key. Evaluated before the instance starts; an expression that resolves blank REJECTS the start (a run whose authored key derivation fails would be unaddressable). Exact value set: ${msg.<path>} expression or literal string or blank. Usage example: "${msg.orderId}".

## Usage notes

- Set Message Name to the name inbound deliveries use. A start fires only for that name.
- Leave Correlation Key and Business Key Expression blank to accept any addressed key. Set Correlation Key when only one static key should start a run. Set Business Key Expression when the correlation key should be read from the payload (`${msg.field}`).
- The run id is always minted. The correlation key is how later catch events address the run. A key shared by several runs addresses none of them.
- Read `payload` for the sender body and `payloadRef` for the sealed envelope. Do not expect the payload to be stored as an engine variable.
- The template records a small footprint for this node: 1 CPU, 256 MB RAM, 128 MB disk.
