# None Start

## Overview

None Start (`start.event`) is the BPMN 2.0 none start event. Template version 1.0.0. Category: BPMN Events. Node type: `start`.

The process begins when a run is triggered manually or through the API. There is no message, timer, or signal to correlate. The event places the inbound run-trigger context on its output port so downstream nodes can read the trigger payload and file references.

## BPMN 2.0 semantics

Notation is a single thin circle: a start event with no inner marker.

The catalog maps `start.event` to an Activiti `StartEvent` with no event definition (a plain start). The token is created when the run starts. This event does not catch a message, a signal, or a timer, and it does not throw one.

## Ports

| Name | Direction | Value | Required | Connections |
| --- | --- | --- | --- | --- |
| Start Context | OUTPUT | `start_context` | yes | unlimited |

Connect Start Context to the first sequence flow after the start event. The port carries one object.

### Start Context schema

| Field | Label | Type | Required | Meaning |
| --- | --- | --- | --- | --- |
| `msg` | Message Payload | object | no | Run-trigger message payload. A JSON object with dynamic keys and no fixed key set. Example: `{"orderId":"O-1"}`. |
| `files` | Files | list | no | Uploaded or trigger file references for downstream nodes that need file content or ref keys. Each item is an object with at least `name` (string) and `refKey` (string). Example: `[{"name":"a.pdf","refKey":"fk-abc123"}]`. |

Example envelope: `{"msg":{"orderId":"O-1"},"files":[{"name":"a.pdf","refKey":"fk-1"}]}`.

## Configuration Parameters

None Start has no configuration parameters.

## Usage notes

- Use None Start when a person or an API call starts the run and the process should begin immediately.
- Map `msg` and `files` into the next node when that node needs the trigger payload or the trigger files.
- A process that should start on a schedule uses Timer Start. A process that should start when a message or a signal arrives uses that start event instead.
- The template records a small footprint for this event: 1 CPU, 256 MB RAM, 128 MB disk.
