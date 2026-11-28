# Signal Catch

## Overview

Signal Catch (`signal.intermediate.catch.event`) is the BPMN 2.0 Signal Intermediate Catch Event. Template version 1.3.0. Category: BPMN Events. Node type: `intermediate`.

BPMN Signal Intermediate Catch Event: waits mid-process until a named signal is broadcast. Arms a subscription for the configured signal name, then emits signal_payload when the signal is received.

## BPMN 2.0 semantics

Notation is a double thin circle with a hollow triangle.

The catalog maps `signal.intermediate.catch.event` to an `IntermediateCatchEvent` plus a `SignalEventDefinition`.

## Ports

| Name | Direction | Value | Required | Connections |
| --- | --- | --- | --- | --- |
| Subscription | INPUT | `subscription` | no | 1 |
| Signal Payload | OUTPUT | `signal_payload` | yes | unlimited |

### Subscription

Flow connection handle only — carries no data fields. The signal name this catch waits for is set in the node's configuration parameters; the broadcast payload arrives sealed under this run's businessKey when the signal fires.

This port has no schema fields.

### Signal Payload

Outbound caught signal payload. Purpose: delivers the signal identity and any sealed payload fields to downstream flows. Exact value set: object with signalName (string) plus optional sealed payload object from the broadcaster — the daemon writes no name twin (F3 unified on signalName). Usage example: {"signalName":"shipment.ready","payload":{"trackingId":"T-9"}}.

| Field | Label | Type | Required | Meaning |
| --- | --- | --- | --- | --- |
| `signalName` | Signal Name | string | yes | Purpose: name of the signal that woke this catch. Canonical shortCode is signalName — aligned with the signal start OUT envelope (F3 unification; the daemon writes only signalName). Exact value set: non-empty string. Usage example: "GlobalAbort". |
| `payload` | Sealed Payload | object | no | Purpose: sealed signal body fields from the broadcaster; forwarded without reshaping. Exact value set: JSON object with sender-defined keys (no fixed key set). Usage example: {"trackingId":"T-9"}. |

## Configuration Parameters

| Short code | Label | Type | Required | Instance-editable |
| --- | --- | --- | --- | --- |
| `name` | Signal Name | string | yes | yes |

**`name`** — Purpose: the signal name this intermediate catch waits for. Deploy-time only — baked into the deployed BPMN subscription; the Subscription input port is a flow handle and carries no data fields. Exact value set: required non-empty string. Usage example: "shipment.ready".

## Usage notes

- Set Signal Name at deploy. The Subscription port is a flow handle and does not carry a name override.
- Read `signalName` and the optional sealed `payload` from Signal Payload after the broadcast.
- Use a message catch when the wait must be addressed to one correlation key. A signal wakes every subscriber of that name.
- The template records a small footprint for this node: 1 CPU, 256 MB RAM, 128 MB disk.
