# Link Throw

## Overview

Link Throw (`link.intermediate.throw.event`) is the BPMN 2.0 Link Intermediate Throw Event. Template version 1.1.0. Category: BPMN Events. Node type: `intermediate`.

BPMN Link Intermediate Throw Event: off-page connector that jumps the token to a paired Link Catch with the same link name. Use to simplify diagrams without changing business semantics. The link name is the DEPLOY-time pairing key (configuration parameter); a mapped payload on the Link input is carried across the jump and delivered as the paired catch's link_payload output. Exact value set: engine-managed throw with bpmnType link.intermediate.throw.event. Example: throw link name ContinueFulfillment that matches a Link Catch named ContinueFulfillment.

## BPMN 2.0 semantics

Notation is a double thin circle with a filled arrow pointing right.

The catalog maps `link.intermediate.throw.event` to an `IntermediateThrowEvent` plus a `LinkEventDefinition`.

## Ports

| Name | Direction | Value | Required | Connections |
| --- | --- | --- | --- | --- |
| Link | INPUT | `link` | yes | 1 |

### Link

Inbound link throw payload. Purpose: an optional payload mapped here is carried across the jump and re-published as the paired Link Catch's link_payload output. The link name itself is NOT set here — it is the deploy-time pairing key taken from the node's configuration parameters. Exact value set: object with optional payload (object). Example: {"payload":{"orderId":"O-1"}}.

| Field | Label | Type | Required | Meaning |
| --- | --- | --- | --- | --- |
| `payload` | Payload | object | no | Purpose: token/context data carried across the link jump; delivered verbatim as the paired catch's link_payload.payload. Exact value set: JSON object with dynamic keys (no fixed key set). Example: {"orderId":"O-1"}. |

## Configuration Parameters

| Short code | Label | Type | Required | Instance-editable |
| --- | --- | --- | --- | --- |
| `name` | Link Name | string | yes | yes |

**`name`** — Purpose: BPMN link name for this throw; must exactly match the paired Link Catch name. Exact value set: non-empty string shared by the throw/catch pair. Example: "ContinueFulfillment".

## Usage notes

- Set Link Name to the exact name of one Link Catch in the same process.
- Map an optional object onto Link `payload` when the catch should receive it as `link_payload.payload`.
- Use a link to keep a long diagram readable. It does not change who runs or what is correlated.
- The template records a small footprint for this node: 1 CPU, 256 MB RAM, 128 MB disk.
