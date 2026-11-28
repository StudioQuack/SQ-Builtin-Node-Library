# Timer Catch

## Overview

Timer Catch (`timer.intermediate.catch.event`) is the BPMN 2.0 Timer Intermediate Catch Event. Template version 1.2.0. Category: BPMN Events. Node type: `intermediate`.

BPMN Timer Intermediate Catch Event: waits mid-process until a date, duration, or cycle timer fires. Arms from the input/config, then emits timer_info when due. Cron expressions are refused; the engine enforces minimum interval and maximum repeat bounds.

## BPMN 2.0 semantics

Notation is a double thin circle with a clock face.

The catalog maps `timer.intermediate.catch.event` to an `IntermediateCatchEvent` plus a `TimerEventDefinition`. The wait runs on the async job executor.

## Ports

| Name | Direction | Value | Required | Connections |
| --- | --- | --- | --- | --- |
| Input | INPUT | `trigger` | no | 1 |
| Timer Info | OUTPUT | `timer_info` | yes | unlimited |

### Input

Flow connection handle only — carries no data fields. The timer type (date|duration|cycle) and value are set in the node's configuration parameters and arm the wait at deploy time.

This port has no schema fields.

### Timer Info

Outbound timer fire details. Purpose: tells downstream nodes when and how the catch timer fired. Exact value set: object with firedAt (ISO-8601 string), kind (date|duration|cycle), due (ISO-8601 string or duration/cycle echo as produced by the engine). Usage example: {"firedAt":"2026-08-11T12:05:00.000Z","kind":"duration","due":"PT5M"}.

| Field | Label | Type | Required | Meaning |
| --- | --- | --- | --- | --- |
| `firedAt` | Fired At | string | yes | Purpose: timestamp when the timer catch fired. Exact value set: ISO-8601 datetime string with timezone offset or Z. Usage example: "2026-08-11T12:05:00.000Z". |
| `kind` | Timer Kind | string | yes | Purpose: which timer kind produced this fire. Exact value set: one of "date", "duration", "cycle". Usage example: "duration". |
| `due` | Due | string | yes | Purpose: the due expression or resolved due instant associated with the fire. Exact value set: ISO-8601 datetime for date timers, or the duration/cycle value string used to arm the wait. Usage example: "PT5M". |

## Configuration Parameters

| Short code | Label | Type | Required | Instance-editable |
| --- | --- | --- | --- | --- |
| `type` | Timer Type | string | yes | yes |
| `value` | Timer Value | string | yes | yes |

**`type`** — Purpose: the timer kind for this catch. Deploy-time only — the Trigger input port is a flow handle and carries no data fields. Exact value set: required one of "date", "duration", "cycle". Cron expressions are refused. Min interval and max repeat for cycle are enforced by the engine. Usage example: "duration".

**`value`** — Purpose: default bounded timer value for the selected type. Exact value set: required string — date: ISO-8601 instant; duration: ISO-8601 duration (e.g. PT5M); cycle: bounded repeating form accepted by the engine (not cron). Engine enforces minimum interval and maximum repeat. Usage example: "PT5M".

## Usage notes

- Set Timer Type to `date`, `duration`, or `cycle`, and Timer Value to a bounded ISO-8601 expression. Cron is refused.
- A `duration` such as `PT5M` waits once from the moment the token arrives. A `date` waits until that instant. A `cycle` repeats under the engine minimum interval and repeat cap.
- The Trigger port only brings the token in. It carries no fields. Read `firedAt`, `kind`, and `due` from Timer Info after the fire.
- The template records a small footprint for this node: 1 CPU, 256 MB RAM, 128 MB disk.
