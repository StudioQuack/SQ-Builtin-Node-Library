# None Throw

## Overview

None Throw (`none.intermediate.throw.event`) is the BPMN 2.0 None Intermediate Throw Event. Template version 1.0.0. Category: BPMN Events. Node type: `intermediate`.

BPMN None Intermediate Throw Event: a pass-through / documentation point on the sequence flow. It does not correlate a message, signal, escalation, compensation, or link; the token continues with the inbound context. Exact value set: engine-managed throw with bpmnType none.intermediate.throw.event. Example: place after a milestone label in the diagram to mark "payment authorized" without changing runtime routing.

## BPMN 2.0 semantics

Notation is a double thin circle with an open center. There is no inner marker because the event throws nothing.

The catalog maps `none.intermediate.throw.event` to an `IntermediateThrowEvent` with no event definition.

## Ports

| Name | Direction | Value | Required | Connections |
| --- | --- | --- | --- | --- |
| In | INPUT | `in` | yes | 1 |
| Out | OUTPUT | `out` | yes | unlimited |

### In

Inbound pass-through context. Purpose: accept the current token/data so it can be forwarded unchanged for documentation or milestone marking. Exact value set: JSON object with dynamic keys (no fixed key set). Example: {"orderId":"O-1","milestone":"payment_authorized"}.

| Field | Label | Type | Required | Meaning |
| --- | --- | --- | --- | --- |
| `payload` | Payload | object | no | Purpose: arbitrary process context entering the none throw. Exact value set: JSON object with dynamic keys (no fixed key set). Example: {"orderId":"O-1","milestone":"payment_authorized"}. |

### Out

Outbound pass-through context. Purpose: forward the inbound token/data to the next sequence flow without correlation side effects. Exact value set: JSON object mirroring the inbound context. Example: {"orderId":"O-1","milestone":"payment_authorized"}.

| Field | Label | Type | Required | Meaning |
| --- | --- | --- | --- | --- |
| `payload` | Payload | object | no | Purpose: process context exiting the none throw (same shape as input). Exact value set: JSON object with dynamic keys (no fixed key set). Example: {"orderId":"O-1","milestone":"payment_authorized"}. |

## Configuration Parameters

None Throw has no configuration parameters.

## Usage notes

- Use None Throw as a milestone marker on the sequence flow. It does not catch or throw a message, signal, escalation, or link.
- The outbound payload mirrors the inbound payload. Routing does not change.
- The template records a small footprint for this node: 1 CPU, 256 MB RAM, 128 MB disk.
