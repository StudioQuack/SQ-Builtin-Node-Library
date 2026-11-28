# Signal Start

## Overview

Signal Start (`signal.start.event`) is the BPMN 2.0 Signal Start Event. Template version 1.1.0. Category: BPMN Events. Node type: `start`.

BPMN Signal Start Event: the process starts when a named broadcast signal is received. Unlike messages, signals are not point-to-point; any waiting signal start with a matching name may start. Configure the signal name. Note: a signal-started run carries no addressable run context (no businessKey at broadcast time), so the output port is a routing handle only — no data envelope is delivered on start.

## BPMN 2.0 semantics

Notation is a single thin circle with a hollow triangle. The triangle is the signal marker.

The catalog maps `signal.start.event` to a `StartEvent` plus a `SignalEventDefinition`.

## Ports

| Name | Direction | Value | Required | Connections |
| --- | --- | --- | --- | --- |
| Signal Payload | OUTPUT | `signal_payload` | yes | unlimited |

### Signal Payload

Routing handle for the started run's outgoing sequence flow. No data envelope is delivered: a signal start fires via broadcast (signalEventReceived), which starts every subscribed instance without a per-instance businessKey, so there is no run context to seal a payload under. Standing limitation — see T-42.

This port has no schema fields.

## Configuration Parameters

| Short code | Label | Type | Required | Instance-editable |
| --- | --- | --- | --- | --- |
| `name` | Signal Name | string | yes | yes |

**`name`** — BPMN signal name this start event listens for. Used to match broadcast signals that should start a new process instance. Exact value set: non-empty string identifier. Usage example: "InventoryUpdated".

## Usage notes

- Set Signal Name to the broadcast name that should start a run. Every subscribed signal start with that name may start. Signals are not addressed to one instance.
- Signal Payload is a routing handle. A signal start does not deliver a data envelope, because the broadcast has no per-run business key.
- The template records a small footprint for this node: 1 CPU, 256 MB RAM, 128 MB disk.
