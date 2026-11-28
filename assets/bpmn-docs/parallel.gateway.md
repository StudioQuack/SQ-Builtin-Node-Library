# Parallel Gateway

## Overview

Parallel Gateway (`parallel.gateway`) is the BPMN 2.0 Parallel Gateway (AND). Template version 1.0.0. Category: BPMN Gateways. Node type: `gateway`.

BPMN Parallel Gateway (AND): unconditional fork/join of sequence flows. All outgoing edges are taken together (fork) and all incoming edges must arrive before the join continues. The engine also auto-inserts synthetic forks/joins for high-degree nodes. Gateways publish nothing; payloads bypass via the sealed execution context.

## BPMN 2.0 semantics

Notation is a diamond with a plus marker. A fork sends a token down every outgoing path. A join waits until every incoming path has arrived.

The catalog maps `parallel.gateway` to a `ParallelGateway`.

## Ports

| Name | Direction | Value | Required | Connections |
| --- | --- | --- | --- | --- |
| In | INPUT | `in` | yes | unlimited |
| Out | OUTPUT | `out` | yes | unlimited |

### In

Inbound sequence flow into the parallel gateway. Purpose: receive tokens for fork (one arrival) or join (all arrivals); DuckTape may map an upstream field onto msg (passthrough). Exact value set: sealed execution context plus optional advisory msg object. Usage example: connect upstream OUTPUTs to this INPUT for a join and map onto msg.

| Field | Label | Type | Required | Meaning |
| --- | --- | --- | --- | --- |
| `msg` | Message (passthrough) | object | no | Purpose: inbound payload bypass into the sealed store — map an upstream field when this gateway should carry that binding. Exact value set: arbitrary JSON object (not emitted as an engine variable). Usage example: {"orderId":"O-1"}. |

### Out

Outbound sequence flow from the parallel gateway. Purpose: advisory documentation only — gateways publish nothing; all outgoing edges carry the sealed context forward unconditionally. Exact value set: advisory msg (object passthrough); condition is N/A for parallel. Usage example: {"msg":{}}.

| Field | Label | Type | Required | Meaning |
| --- | --- | --- | --- | --- |
| `msg` | Message (passthrough advisory) | object | no | Purpose: documentation that payloads bypass the gateway via the sealed store — the gateway publishes nothing. Exact value set: arbitrary JSON object (advisory only; not emitted as an engine variable). Usage example: {"orderId":"O-1"}. |

## Configuration Parameters

Parallel Gateway has no configuration parameters.

## Usage notes

- Use one parallel gateway to fork, and a second to join. The join continues only after every incoming path has arrived.
- Do not put conditions on the outgoing edges. Every edge is taken.
- The gateway publishes nothing. Downstream nodes read the sealed execution context of the nodes that already ran.
- The template records a small footprint for this node: 1 CPU, 256 MB RAM, 128 MB disk.
