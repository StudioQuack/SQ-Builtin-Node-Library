# Event-Based Gateway

## Overview

Event-Based Gateway (`event.based.gateway`) is the BPMN 2.0 Event-Based Gateway. Template version 1.0.0. Category: BPMN Gateways. Node type: `gateway`.

BPMN Event-Based Gateway: waits on competing catch events attached to outgoing flows; each outgoing flow must land on a catch event, and the first event that occurs wins (other waiting catches are cancelled). Gateways publish nothing; payloads bypass via the sealed execution context.

## BPMN 2.0 semantics

Notation is a diamond containing a double circle and a hollow pentagon. Each outgoing path leads to a catch event. The first catch that fires wins, and the other waits are cancelled.

The catalog maps `event.based.gateway` to an `EventGateway` followed by catch events.

## Ports

| Name | Direction | Value | Required | Connections |
| --- | --- | --- | --- | --- |
| In | INPUT | `in` | yes | unlimited |
| Out | OUTPUT | `out` | yes | unlimited |

### In

Inbound sequence flow into the event-based gateway. Purpose: arm the race among outgoing catch events; DuckTape may map an upstream field onto msg (passthrough). Exact value set: sealed execution context plus optional advisory msg object. Usage example: connect any upstream OUTPUT to this INPUT and map onto msg.

| Field | Label | Type | Required | Meaning |
| --- | --- | --- | --- | --- |
| `msg` | Message (passthrough) | object | no | Purpose: inbound payload bypass into the sealed store — map an upstream field when this gateway should carry that binding. Exact value set: arbitrary JSON object (not emitted as an engine variable). Usage example: {"orderId":"O-1"}. |

### Out

Outbound sequence flow from the event-based gateway. Purpose: advisory documentation only — each edge must target a catch event; first event wins. Gateways publish nothing. Exact value set: advisory msg (object passthrough); condition is N/A. Usage example: {"msg":{}}.

| Field | Label | Type | Required | Meaning |
| --- | --- | --- | --- | --- |
| `msg` | Message (passthrough advisory) | object | no | Purpose: documentation that payloads bypass the gateway via the sealed store — the gateway publishes nothing. Exact value set: arbitrary JSON object (advisory only; not emitted as an engine variable). Usage example: {"orderId":"O-1"}. |

## Configuration Parameters

Event-Based Gateway has no configuration parameters.

## Usage notes

- Connect every outgoing edge to a catch event (message, signal, timer, or another catch). The first event that occurs takes the token and cancels the other waits.
- Do not place a task or a gateway directly on an outgoing edge.
- The gateway publishes nothing. The winning catch publishes its own payload.
- The template records a small footprint for this node: 1 CPU, 256 MB RAM, 128 MB disk.
