# Error End

## Overview

Error End (`error.end.event`) is the BPMN 2.0 Error End Event. Template version 1.0.0. Category: BPMN Events. Node type: `end`.

BPMN Error End Event: terminates the current token and throws a named error. The error code must match an error boundary's Error Code to be caught; unmatched codes fall through to a catch-all error boundary if present, otherwise the run fails.

## BPMN 2.0 semantics

Notation is a single thick circle with a filled lightning bolt.

The catalog maps `error.end.event` to an `EndEvent` plus an `ErrorEventDefinition`.

## Ports

| Name | Direction | Value | Required | Connections |
| --- | --- | --- | --- | --- |
| Error | INPUT | `error` | yes | 1 |

### Error

Inbound error thrown when this end event is reached. Exact value set: object with code (string) and message (string). Example: {"code":"PAYMENT_FAILED","message":"Card declined"}.

| Field | Label | Type | Required | Meaning |
| --- | --- | --- | --- | --- |
| `code` | Error Code | string | yes | Error code thrown at end. Must match an error boundary's Error Code to be caught; unmatched codes are handled by a catch-all boundary if configured. Exact value set: non-empty string identifier. Usage example: "PAYMENT_FAILED". |
| `message` | Error Message | string | no | Human-readable error detail carried with the thrown error. Exact value set: free-form string. Usage example: "Card declined". |

## Configuration Parameters

| Short code | Label | Type | Required | Instance-editable |
| --- | --- | --- | --- | --- |
| `name` | Error Name | string | yes | yes |
| `code` | Error Code | string | yes | yes |

**`name`** — Display/logical name of the error thrown by this end event. Used for designer clarity and may appear in logs. Exact value set: non-empty string identifier. Usage example: "PaymentFailed".

**`code`** — Error code thrown when this end event is reached. Must match an error boundary's Error Code to be caught; unmatched → catch-all. May be overridden by inbound error.code. Exact value set: non-empty string identifier. Usage example: "PAYMENT_FAILED".

## Usage notes

- Set Error Name for logs and Error Code to the code an error boundary matches. Map `code` and `message` on the Error input when the throw should carry runtime detail.
- An unmatched code falls through to a catch-all error boundary when one is configured. Otherwise the run fails.
- Use Terminate End to cancel every token without an error code. Use None End when the path succeeded.
- The template records a small footprint for this node: 1 CPU, 256 MB RAM, 128 MB disk.
