# None End

## Overview

None End (`end.event`) is the BPMN 2.0 None End Event. Template version 1.0.0. Category: BPMN Events. Node type: `end`.

BPMN None End Event: terminates the current token when reached. No message, signal, error, escalation, compensation, or terminate semantics are published. Use when a path simply completes successfully.

## BPMN 2.0 semantics

Notation is a single thick circle: an end event with no inner marker.

The catalog maps `end.event` to an `EndEvent` with no event definition.

## Ports

| Name | Direction | Value | Required | Connections |
| --- | --- | --- | --- | --- |
| Completion Context | INPUT | `completion_context` | no | 1 |

### Completion Context

Inbound completion context for the ending token. Carries optional final payload or status from the upstream path before the token terminates. Exact value set: object with dynamic keys (no fixed key set). Example: {"status":"completed","orderId":"O-1"}.

| Field | Label | Type | Required | Meaning |
| --- | --- | --- | --- | --- |
| `payload` | Payload | object | no | Optional final payload associated with path completion. Used to record or audit what the path produced before ending. Exact value set: JSON object with dynamic keys (no fixed key set). Usage example: {"orderId":"O-1","result":"ok"}. |

## Configuration Parameters

None End has no configuration parameters.

## Usage notes

- Use None End when a path finishes successfully and should not publish a message, a signal, an error, an escalation, or a terminate.
- Map an optional final payload onto Completion Context when that payload should be recorded with the ending token.
- A path that must cancel every other token uses Terminate End. A path that must throw a catchable error uses Error End.
- The template records a small footprint for this node: 1 CPU, 256 MB RAM, 128 MB disk.
