# Signal End

## Overview

Signal End (`signal.end.event`) is the BPMN 2.0 Signal End Event. Template version 1.0.0. Category: BPMN Events. Node type: `end`.

BPMN Signal End Event: terminates the current token and broadcasts a named signal when the path completes. Configure the signal name; catchers subscribed to that signal may react across the process scope.

## BPMN 2.0 semantics

Notation is a single thick circle with a filled triangle.

The catalog maps `signal.end.event` to an `EndEvent` plus a `SignalEventDefinition`.

## Ports

| Name | Direction | Value | Required | Connections |
| --- | --- | --- | --- | --- |
| Signal | INPUT | `signal` | yes | 1 |

### Signal

Inbound signal to broadcast when this end event is reached. Exact value set: object with optional payload (object), sealed into every parked signal catch subscriber's context store (REF-only) before the broadcast. Example: {"payload":{"sku":"A-1"}}.

| Field | Label | Type | Required | Meaning |
| --- | --- | --- | --- | --- |
| `payload` | Payload | object | no | Optional data broadcast with the signal. Exact value set: JSON object with dynamic keys (no fixed key set). Usage example: {"sku":"A-1","qty":10}. |

## Configuration Parameters

| Short code | Label | Type | Required | Instance-editable |
| --- | --- | --- | --- | --- |
| `name` | Signal Name | string | yes | yes |

**`name`** — BPMN signal name broadcast when this end event is reached. Used so signal catchers can subscribe to the broadcast. Exact value set: non-empty string identifier. Usage example: "InventoryUpdated".

## Usage notes

- Set Signal Name to the name signal catchers subscribe to. Map an optional payload onto the Signal input.
- The token ends here. Catchers waiting on that name receive the broadcast. Use Signal Throw instead when this path must continue.
- The template records a small footprint for this node: 1 CPU, 256 MB RAM, 128 MB disk.
