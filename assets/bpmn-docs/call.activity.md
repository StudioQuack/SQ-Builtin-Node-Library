# Call Activity

## Overview

Call Activity (`call.activity`) is the BPMN 2.0 Call Activity. Template version 1.2.0. Category: BPMN Tasks. Node type: `serviceTask`.

BPMN Call Activity: invokes another process definition on the daemon (never routed through the control plane), addressed by EITHER Process Id (a bare workflow id — minted to Process_<id> — or a full Process_… key) OR Workflow Short Code (the target workflow's stable short code, which survives project-version cloning unlike a workflow id; resolves to the same project version's deployed sibling when the enclosing deploy carries one, and the deploy fails loudly when the code is unknown or ambiguous on the target daemon). A Designer Run stays inside its own draft namespace. Input: a mapped main_input row delivers {variables, document} to the child start event's downstream (the child shares the parent's sealed context via the inherited studioquackRef, so delivery requires propagateAllParentVariables=true, the default), and a mapped businessKey starts the child under that key so the run stays addressable (e.g. by the TASK completion seam). Output: when the child completes, main_output fans out {childProcessInstanceId, result} — result is the child's terminal outputs (the sealed rows its last nodes addressed to the child's end event). A child FAILURE never produces a main_output row: the child's BpmnError propagates to the parent's error boundary (or fails the parent run) — the boundary path is the failure channel, so there is deliberately no status/error field.

## BPMN 2.0 semantics

Notation is a thick-bordered rounded rectangle with a small boxed plus centered on the bottom edge. The plus marks a call to another process.

The catalog maps `call.activity` to a `CallActivity`. The called process runs on the daemon. The call does not travel to the control plane.

## Ports

| Name | Direction | Value | Required | Connections |
| --- | --- | --- | --- | --- |
| Main Input | INPUT | `main_input` | yes | 1 |
| Main Output | OUTPUT | `main_output` | yes | unlimited |

### Main Input

Inbound parent context for the called process. Purpose: variables and document mapped into the child run. Exact value set: object with dynamic fields. Usage example: {"orderId":"O-1","lineItems":[{"sku":"A"}]}.

| Field | Label | Type | Required | Meaning |
| --- | --- | --- | --- | --- |
| `document` | Document | object | no | Purpose: parent document mapped into the child when propagateAllParentVariables is true or via explicit mapping. Exact value set: JSON object with dynamic keys. Usage example: {"orderId":"O-1"}. |
| `variables` | Variables | object | no | Purpose: explicit variable map for the child start. Exact value set: JSON object of name→value. Usage example: {"mode":"strict","limit":10}. |
| `businessKey` | Business Key | string | no | Purpose: optional business key for the child run. Exact value set: non-empty string when set. Usage example: "O-1". |

### Main Output

Outbound child completion. Purpose: child process instance id and the child terminal result/payload, delivered when the called process completes. Exact value set: object with childProcessInstanceId and result. Usage example: {"childProcessInstanceId":"pi-abc123","result":{"fulfillmentId":"F-2"}}. Child failure propagates as a BpmnError to the parent's error boundary instead — no status/error row is ever written.

| Field | Label | Type | Required | Meaning |
| --- | --- | --- | --- | --- |
| `result` | Result | object | no | Purpose: the child terminal outputs, merged into one flat object — the sealed rows the child last nodes addressed to the child end event (a map-valued row spreads its entries; a scalar row lands under its port/field name). Exact value set: JSON object with child-defined keys. Usage example: {"fulfillmentId":"F-2","shipped":true}. |
| `childProcessInstanceId` | Child Process Instance Id | string | no | Purpose: engine id of the completed child run for audit. Exact value set: non-empty instance id string. Usage example: "pi-abc123". |

## Configuration Parameters

| Short code | Label | Type | Required | Instance-editable |
| --- | --- | --- | --- | --- |
| `processId` | Process Id | string | no | yes |
| `workflowShortCode` | Workflow Short Code | string | no | yes |
| `propagateAllParentVariables` | Propagate All Parent Variables | string | no | yes |

**`processId`** — Purpose: process definition key of the called process on this daemon (never routed through the control plane). Exact value set: a bare workflow id — minted to Process_<id> — or a full Process_… key (e.g. Process_SubProc_<rootId>); a ${…} expression resolves at runtime and skips deploy validation. A Designer Run calls the same draft namespace (Process_<id>__draft_<token>), never the published process. Deploy fails loudly when a literal target is not deployed on this daemon. Required UNLESS Workflow Short Code is set — exactly one of the two addresses the target; Process Id wins when both are filled. Usage example: "fulfillment-subprocess".

**`workflowShortCode`** — Purpose: call the target workflow by its stable short code instead of a Process Id — the short code survives project-version cloning, so a versioned deploy resolves to the SAME version's deployed sibling automatically. Exact value set: an existing workflow short code (lowercase letters/digits/underscores), picked from the autosuggest list of workflows you are authorized to see. Resolution happens on the target daemon at deploy time: unknown or ambiguous (shared across projects/versions) codes fail the deploy loudly — disambiguate with Process Id then. Required UNLESS Process Id is set; Process Id wins when both are filled. Usage example: "order_fulfillment".

**`propagateAllParentVariables`** — Purpose: when true, copy all parent variables into the child start. Exact value set: 'true' or 'false' (boolean-as-string). Usage example: "true".

## Usage notes

- Set either Process Id or Workflow Short Code. The short code survives project-version cloning; a bare workflow id is minted to a process key. A Designer Run stays in its own draft namespace.
- Map `variables`, `document`, and an optional `businessKey` on Main Input. Parent variables reach the child when Propagate All Parent Variables is `true` (the default).
- On success, Main Output carries `childProcessInstanceId` and `result` (the child's terminal outputs). A child failure does not produce Main Output. It propagates to the parent error boundary, or fails the parent run.
- The template records a small footprint for this node: 1 CPU, 256 MB RAM, 128 MB disk.
