# Docling Document Converter

## Overview

Docling Document Converter turns uploaded documents into text on the engine's own Docling server. Category: `tool`. Version 1.0.0. BPMN type: `docling.converter`. Node type: `serviceTask`. Job type: `docling-converter`.

The conversion runs on the daemon. Document bytes are not sent to the control plane. Drop it between DuckBot Start (files) and an AI Agent when the model should read a PDF, a DOCX, or an image. The engine is the one the workflow is deployed to, or another engine you own when you pick one under Docling Engine.

Docling is installed with the engine and turned on per environment from Engine Settings → General. When it is off, the node fails with `DOCLING_DISABLED` and names that setting. A conversion that breaks fails with `DOCLING_FAILED`. Those are different outcomes: one means the feature is switched off, the other means the converter did not finish.

## Ports

| Name | Direction | Value | Required | Meaning |
| --- | --- | --- | --- | --- |
| Files | INPUT | `docling_input` | yes | Files to convert. |
| Texts | OUTPUT | `docling_output` | yes | Converted text, and the same content as a file. |

### Files

| Field | Label | Type | Required | Meaning |
| --- | --- | --- | --- | --- |
| `files` | Files | file | yes | One file item per document. The shape matches an AI Agent file: kind, mime type, source, data, and name. |

### Texts

| Field | Label | Type | Required | Meaning |
| --- | --- | --- | --- | --- |
| `texts` | Texts | file | yes | One converted item per input file, in the same order. `data` is the converted text (markdown by default, plain text when Output format is text). Map this into prompts. |
| `files` | Files | file | no | The same converted content as a `.md` or `.txt` file, for file consumers such as a sandbox input or DuckBot End attachments. |

## Configuration Parameters

| Short code | Label | Type | Required | Instance-editable |
| --- | --- | --- | --- | --- |
| `target_env` | Docling Engine | select | no | yes |
| `output_format` | Output format | select | no | yes |

**`target_env`** — Which engine converts the document. The list is the caller's own engines that have Docling enabled (Engine Settings → General) in this workflow's context. There is no implicit host choice: pick an engine. Picking an engine other than the one the workflow runs on converts there instead. The request travels daemon-to-daemon, and that engine must allow this one on the Docling port (Engine Settings → Access & Security → Network Access Control).

**`output_format`** — `markdown` (the default) keeps headings and tables and publishes a markdown file. `text` asks for the plain-text body and publishes a `.txt` file. An AI Agent prompt expects markdown.

The old free-text endpoint parameter is not part of this node. The server address is the engine's local Docling service.

## Usage notes

- Turn Docling on for the engine before deploying a flow that converts documents.
- Map DuckTape on the edge into this node the same way as any other node. A failed edge transform fails the node and does not convert the unmapped payload.
- Wire `texts` into a prompt. Wire `files` into DuckBot End when the person should receive the converted file.
- The template records the converter as a service task with job type `docling-converter`.
