# DuckBot End

## Overview

DuckBot End is the conversation boundary that returns the DuckBot reply and closes the turn. Category: `conversion`. Version 1. Node role: end. Job type: `custom-script-executor`.

The template is stamped `message.end.event` because the turn ends by publishing the reply. That stamp is not the BPMN Message End node. BPMN Message End lives in category BPMN Events. DuckBot End lives in category `conversion`. Match by name and category together.

Seeded agent workflows map the agent `final_answer` onto `msg` and `output_files` onto `files` into DuckBot End.

## Execution

Generation treats this node as the conversation boundary because of its category and end role. Attachments wired here are the files the reply exposes. A store rejection on an attachment does not by itself fail the node.

## Ports

Seeded flows write these inbound fields on DuckBot End:

| Field | Meaning |
| --- | --- |
| `msg` | The reply text shown for the turn. |
| `files` | Files attached to the reply. |

## Usage notes

- Map the agent's final answer to `msg`. Map produced documents to `files` when the person should receive them.
- Docling's file output is a normal attachment source for this node.
- Do not replace this node with BPMN Message End. Message End publishes a correlated BPMN message and ends a token. DuckBot End ends a chat turn.
