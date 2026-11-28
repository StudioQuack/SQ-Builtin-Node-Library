# DuckBot Start

## Overview

DuckBot Start is the conversation boundary that begins a DuckBot flow when a chat message arrives. Category: `conversion`. Version 1. Node role: start. Job type: `custom-script-executor`.

The template is stamped `message.start.event` because a chat message starts the flow. That stamp is not the BPMN Message Start node. BPMN Message Start lives in category BPMN Events. DuckBot Start lives in category `conversion`. Matching an icon or a document to this node must use the name and the category together, or the BPMN message start is overwritten.

Seeded agent workflows (Workflow Designer, Node Developer, Duct Tape Connector Agent) begin at DuckBot Start and map `msg`, `files`, and `voices` into the AI Agent prompt, files, and voices.

## Execution

Generation treats this node as the conversation boundary because of its category and start role, not because of the message-start display stamp. The run executes on the daemon. The chat trigger does not start a separate BPMN message-subscription process.

## Ports

Seeded flows read these outbound fields from DuckBot Start:

| Field | Meaning |
| --- | --- |
| `msg` | The chat message that started the turn. |
| `files` | Files attached to the turn. |
| `voices` | Voice attachments on the turn. |

## Usage notes

- Pair DuckBot Start with DuckBot End. Start opens the turn. End returns the reply.
- Map `files` into Docling when the model should read an uploaded document.
- Keep this node in category `conversion`. Moving it onto the BPMN Message Start template makes it a different node.
