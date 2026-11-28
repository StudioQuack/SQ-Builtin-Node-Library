# Escalation End

## Overview

Escalation End (`escalation.end.event`) is the BPMN 2.0 Escalation End Event. Template version 1.0.0. Category: BPMN Events. Node type: `end`.

BPMN Escalation End Event: raises a named escalation (code) and ends the current branch. The escalation fires every matching escalation boundary event in the SAME run; delivery is listener-driven and instance-scoped, interrupting vs non-interrupting is the boundary's own setting. Use for non-error business escalations that should still terminate the branch. Exact value set: engine-managed end with bpmnType escalation.end.event. Example: end with code ESC_L2, caught by an escalation boundary configured with code ESC_L2.

## BPMN 2.0 semantics

Notation is a single thick circle with a filled upward chevron.

The catalog maps `escalation.end.event` to an `EndEvent` plus an `EscalationEventDefinition`.

## Ports

| Name | Direction | Value | Required | Connections |
| --- | --- | --- | --- | --- |
| Escalation | INPUT | `escalation` | yes | 1 |

### Escalation

Inbound escalation raised when this end event is reached. Purpose: optionally override the escalation code at runtime. Exact value set: object with schema field code (string). Example: {"code":"ESC_L2"}.

| Field | Label | Type | Required | Meaning |
| --- | --- | --- | --- | --- |
| `code` | Escalation Code | string | no | Escalation code raised at runtime; overrides the configured code when provided. Used to match escalation boundary handlers in the same run. Exact value set: non-empty string identifier. Usage example: "ESC_L2". |

## Configuration Parameters

| Short code | Label | Type | Required | Instance-editable |
| --- | --- | --- | --- | --- |
| `code` | Escalation Code | string | yes | yes |

**`code`** — Escalation code raised when this end event is reached. Used so escalation catchers can match; may be overridden by inbound escalation.code. Exact value set: non-empty string identifier. Usage example: "ESC_L2".

## Usage notes

- Set Escalation Code to the code on the escalation boundary that should fire. Map `code` on the Escalation input to override it for one run.
- The current branch ends. Matching escalation boundaries in the same run fire. Interrupting versus non-interrupting is the boundary's own setting.
- Use Error End for a failure. Use Escalation End for a business escalation that still ends the branch.
- The template records a small footprint for this node: 1 CPU, 256 MB RAM, 128 MB disk.
