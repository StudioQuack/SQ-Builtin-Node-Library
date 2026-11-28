# Signal Throw

## Overview

Signal Throw (`signal.intermediate.throw.event`) is the BPMN 2.0 Signal Intermediate Throw Event. Template version 1.0.0. Category: BPMN Events. Node type: `intermediate`.

BPMN Signal Intermediate Throw Event: broadcasts a named signal so one or more Signal Catch events (or other subscribers) can react while the throwing token continues. Use for broadcast-style mid-flow coordination. Exact value set: engine-managed throw with bpmnType signal.intermediate.throw.event. Example: throw signal InventoryLow with payload {"sku":"A-9","qty":2}.

## BPMN 2.0 semantics

Notation is a double thin circle with a filled triangle.

The catalog maps `signal.intermediate.throw.event` to an `IntermediateThrowEvent` plus a `SignalEventDefinition`.

## Ports

| Name | Direction | Value | Required | Connections |
| --- | --- | --- | --- | --- |
| Signal | INPUT | `signal` | yes | 1 |
| Emit Result | OUTPUT | `emit_result` | yes | unlimited |

### Signal

Inbound signal throw request. Purpose: optional payload broadcast with the configured signal; sealed into every parked signal catch subscriber's context store (REF-only) before the native broadcast wakes them. Exact value set: object with schema field payload (object). Example: {"payload":{"sku":"A-9","qty":2}}.

| Field | Label | Type | Required | Meaning |
| --- | --- | --- | --- | --- |
| `payload` | Payload | object | no | Purpose: business data attached to the thrown signal for catch-side consumers. Exact value set: JSON object with dynamic keys (no fixed key set). Example: {"sku":"A-9","qty":2}. |

### Emit Result

Outbound emit acknowledgement after the signal throw. Purpose: confirm the broadcast completed and when. Exact value set: object with schema fields success (boolean) and timestamp (string). Example: {"success":true,"timestamp":"2026-08-11T00:00:00.000Z"}.

| Field | Label | Type | Required | Meaning |
| --- | --- | --- | --- | --- |
| `success` | Success | boolean | yes | Purpose: whether the signal was thrown successfully. Exact value set: true or false. Example: true. |
| `timestamp` | Timestamp | string | yes | Purpose: UTC instant when the throw completed. Exact value set: ISO-8601 datetime string. Example: "2026-08-11T00:00:00.000Z". |

## Configuration Parameters

| Short code | Label | Type | Required | Instance-editable |
| --- | --- | --- | --- | --- |
| `name` | Signal Name | string | yes | yes |

**`name`** — Purpose: the BPMN signal name thrown by this event. Deploy-time only — the signal INPUT port carries only a payload field, no name override. Exact value set: non-empty string that must match subscribed Signal Catch names. Example: "InventoryLow".

## Usage notes

- Set Signal Name to the name catchers use. Map the optional body onto Signal `payload`.
- The token continues. Read `success` and `timestamp` from Emit Result.
- The payload is sealed into each parked catch subscriber before the broadcast.
- The template records a small footprint for this node: 1 CPU, 256 MB RAM, 128 MB disk.
