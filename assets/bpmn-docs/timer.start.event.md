# Timer Start

## Overview

Timer Start (`timer.start.event`) is the BPMN 2.0 timer start event. Template version 1.1.0. Category: BPMN Events. Node type: `start`.

The process starts when the configured timer fires. The timer is one of three kinds:

- `date` — an absolute instant
- `duration` — a relative delay
- `cycle` — a repeating interval

Only bounded ISO-8601 values are accepted. Cron expressions are refused. The engine enforces a minimum cycle interval and a maximum repeat count.

## BPMN 2.0 semantics

Notation is a thin circle with a clock marker inside.

The catalog maps `timer.start.event` to an Activiti `StartEvent` plus a `TimerEventDefinition`. Parameters are `type` and `value`. The timer runs on the async job executor. Each fire starts its own run.

`type` selects the Activiti expression:

| `type` | Activiti field | Accepted value |
| --- | --- | --- |
| `date` | `timeDate` | ISO-8601 date-time, with a zone offset (`2026-12-01T09:00:00Z`) or without (`2026-12-01T09:00:00`) |
| `duration` | `timeDuration` | Positive ISO-8601 duration in days, hours, minutes, and seconds, such as `PT5M` or `P1DT2H`. Zero and negative durations are refused. |
| `cycle` | `timeCycle` | Repeating interval `R[n]/<duration>`, or a bare duration such as `PT5M` (read as `R/PT5M`) |

A cycle is rewritten before deploy so it cannot storm the scheduler:

- Repeat count is capped at 10. An omitted count (`R/PT1H`, or a bare `PT1H`) becomes 10.
- An interval shorter than 60 seconds is raised to 60 seconds (`PT1M`).
- `due` reported later is this effective expression, which can differ from the text you typed. `R3/PT1H` stays `R3/PT1H`. `R/PT30S` becomes `R10/PT1M`.

Cron and any other free-form text fail deploy.

## Ports

| Name | Direction | Value | Required | Connections |
| --- | --- | --- | --- | --- |
| Timer Info | OUTPUT | `timer_info` | yes | unlimited |

Connect Timer Info to the first node of the process. The template's declared schema list is empty: these fields are not designer schema children. At runtime, when a fire starts a run, the engine writes one `timer_info` object for each downstream node:

| Field | Meaning |
| --- | --- |
| `firedAt` | ISO-8601 UTC timestamp of the fire |
| `kind` | `date`, `duration`, or `cycle` |
| `due` | Effective expression on the deployed definition. A cycle reports the bounded form, for example `R10/PT1H`. |

Fan-out is best-effort. The timer has already fired, so a failure to write the object does not roll the fire back; the run continues without that row.

## Configuration Parameters

Both parameters are required, visible, and instance-editable.

| Short code | Label | Type | Required | Values |
| --- | --- | --- | --- | --- |
| `type` | Timer Type | string | yes | Exactly `date`, `duration`, or `cycle`. |
| `value` | Timer Value | string | yes | ISO-8601 expression interpreted by `type`. A blank value cannot arm the timer. |

Examples:

- duration: `PT5M`
- date: `2026-12-01T09:00:00Z`
- cycle: `R3/PT1H`

## Usage notes

- Set `type` and `value` before deploy. A blank value, a cron expression, an unsupported type, a non-positive duration, or a date that is not an ISO-8601 date-time fails deploy.
- A `duration` waits once from the moment the timer is armed, then starts a single run.
- A `date` starts a run at that instant.
- A `cycle` starts a new run on every fire, up to the capped repeat count. It does not loop inside one run.
- The minimum interval and the repeat cap apply to cycles. A one-shot `duration` of `PT30S` is still a 30-second delay.
- Do not put secrets in `value`.
- The template records a small footprint for this event: 1 CPU, 256 MB RAM, 128 MB disk.
