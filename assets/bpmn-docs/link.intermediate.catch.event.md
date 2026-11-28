# Link Catch

## Overview

Link Catch (`link.intermediate.catch.event`) is the BPMN 2.0 Link Intermediate Catch Event. Template version 1.1.0. Category: BPMN Events. Node type: `intermediate`.

BPMN Link Intermediate Catch Event: receives an in-process jump from a paired Link Intermediate Throw Event. The configured name must equal the paired Link Throw's name (deploy-time pairing; the jump is validated and materialised as a sequence flow at generation). Emits link_payload ({name, payload?}) to its downstream when the link is taken — payload is whatever the throw carried on its Link input.

## BPMN 2.0 semantics

Notation is a double thin circle with a hollow arrow pointing right.

The catalog maps `link.intermediate.catch.event` to an `IntermediateCatchEvent` plus a `LinkEventDefinition`.

## Ports

| Name | Direction | Value | Required | Connections |
| --- | --- | --- | --- | --- |
| Link Payload | OUTPUT | `link_payload` | yes | unlimited |

### Link Payload

Outbound link jump payload. Purpose: delivers the link identity and any payload carried across the throw-to-catch jump; written by the paired throw's jump listener the moment the token leaves the throw. Exact value set: object with name (string, always) plus payload (object, present only when the throw's Link input carried one). Usage example: {"name":"resumeAfterReview","payload":{"step":"approved"}}.

| Field | Label | Type | Required | Meaning |
| --- | --- | --- | --- | --- |
| `name` | Link Name | string | yes | Purpose: name of the link that was taken. Exact value set: non-empty string equal to the paired throw/catch link name. Usage example: "resumeAfterReview". |
| `payload` | Sealed Payload | object | no | Purpose: sealed fields carried from the Link Throw; forwarded without reshaping. Exact value set: JSON object with sender-defined keys (no fixed key set). Usage example: {"step":"approved"}. |

## Configuration Parameters

| Short code | Label | Type | Required | Instance-editable |
| --- | --- | --- | --- | --- |
| `name` | Link Name | string | yes | yes |

**`name`** — Purpose: link name this catch listens for; must equal the paired Link Intermediate Throw Event's name. Exact value set: required non-empty string. Usage example: "resumeAfterReview".

## Usage notes

- Set Link Name to the exact name of the paired Link Throw. The pair is checked when the process is generated and becomes a sequence flow.
- Read `name` and the optional `payload` from Link Payload. The payload is whatever the throw carried.
- A link does not message another process. It only jumps inside this diagram.
- The template records a small footprint for this node: 1 CPU, 256 MB RAM, 128 MB disk.
