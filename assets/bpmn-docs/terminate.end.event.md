# Terminate End

## Overview

Terminate End (`terminate.end.event`) is the BPMN 2.0 Terminate End Event. Template version 1.0.0. Category: BPMN Events. Node type: `end`.

BPMN Terminate End Event: cancels ALL tokens of the run immediately when reached. Unlike a None End (which ends only the current token), this terminates the entire process instance and any parallel paths.

## BPMN 2.0 semantics

Notation is a single thick circle with a solid inner disc. The disc is what distinguishes terminate from a none end.

The catalog maps `terminate.end.event` to an `EndEvent` plus a `TerminateEventDefinition`.

## Ports

| Name | Direction | Value | Required | Connections |
| --- | --- | --- | --- | --- |
| Termination Context | INPUT | `termination_context` | no | 1 |

### Termination Context

Inbound context recorded when the terminate end cancels ALL tokens of the run immediately. Exact value set: object with optional reason (string) and payload (object). Example: {"reason":"AbortRequested","payload":{"by":"ops"}}.

| Field | Label | Type | Required | Meaning |
| --- | --- | --- | --- | --- |
| `reason` | Reason | string | no | Optional reason the run was terminated. Exact value set: free-form string. Usage example: "AbortRequested". |
| `payload` | Payload | object | no | Optional context captured at terminate. Exact value set: JSON object with dynamic keys (no fixed key set). Usage example: {"by":"ops","ticket":"T-9"}. |

## Configuration Parameters

Terminate End has no configuration parameters.

## Usage notes

- Use Terminate End when reaching this path must cancel every token in the run, including parallel branches.
- None End stops only the token that arrived. Terminate End stops the process instance.
- Map an optional `reason` and `payload` onto Termination Context when the run record should say why.
- The template records a small footprint for this node: 1 CPU, 256 MB RAM, 128 MB disk.
