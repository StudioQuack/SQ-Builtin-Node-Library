# Escalation Throw

## Overview

Escalation Throw (`escalation.intermediate.throw.event`) is the BPMN 2.0 Escalation Intermediate Throw Event. Template version 1.0.0. Category: BPMN Events. Node type: `intermediate`.

BPMN Escalation Intermediate Throw Event: raises a named escalation (code) that fires every matching escalation boundary event in the SAME run while the token continues. Delivery is listener-driven and instance-scoped (the designer's flat graphs: the run is the scope); interrupting vs non-interrupting is the boundary's own setting. Exact value set: engine-managed throw with bpmnType escalation.intermediate.throw.event. Example: throw code LATE_APPROVAL, caught by an escalation boundary configured with code LATE_APPROVAL.

## BPMN 2.0 semantics

Notation is a double thin circle with a filled upward chevron.

The catalog maps `escalation.intermediate.throw.event` to an `IntermediateThrowEvent` plus an `EscalationEventDefinition`.

## Ports

| Name | Direction | Value | Required | Connections |
| --- | --- | --- | --- | --- |
| Escalation | INPUT | `escalation` | yes | 1 |
| Emit Result | OUTPUT | `emit_result` | yes | unlimited |

### Escalation

Inbound escalation throw request. Purpose: optionally override the escalation code at runtime. Exact value set: object with schema field code (string). Example: {"code":"LATE_APPROVAL"}.

| Field | Label | Type | Required | Meaning |
| --- | --- | --- | --- | --- |
| `code` | Escalation Code | string | no | Purpose: escalation code thrown at runtime; overrides the configured code when provided. Exact value set: non-empty string matching a catch-side escalation boundary code. Example: "LATE_APPROVAL". |

### Emit Result

Outbound emit acknowledgement after the escalation throw. Purpose: confirm the throw completed and when. Exact value set: object with schema fields success (boolean) and timestamp (string). Example: {"success":true,"timestamp":"2026-08-11T00:00:00.000Z"}.

| Field | Label | Type | Required | Meaning |
| --- | --- | --- | --- | --- |
| `success` | Success | boolean | yes | Purpose: whether the escalation was thrown successfully. Exact value set: true or false. Example: true. |
| `timestamp` | Timestamp | string | yes | Purpose: UTC instant when the throw completed. Exact value set: ISO-8601 datetime string. Example: "2026-08-11T00:00:00.000Z". |

## Configuration Parameters

| Short code | Label | Type | Required | Instance-editable |
| --- | --- | --- | --- | --- |
| `code` | Escalation Code | string | yes | yes |

**`code`** — Purpose: default escalation code thrown when the input code is empty. Exact value set: non-empty string matching catch-side escalation code filters. Example: "LATE_APPROVAL".

## Usage notes

- Set Escalation Code to the code on the escalation boundary that should fire. The token continues after the throw.
- Read `success` and `timestamp` from Emit Result.
- Delivery stays inside the same run. It does not broadcast to other process instances.
- The template records a small footprint for this node: 1 CPU, 256 MB RAM, 128 MB disk.
