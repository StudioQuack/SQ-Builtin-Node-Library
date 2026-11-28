# User Task

## Overview

User Task (`user.task`) is the BPMN 2.0 user task used as an approval. Template version 1.0.0. Category: BPMN Tasks. Node type: `task`.

When the token arrives, the run parks as a persisted Activiti wait state. No thread, container, or poll is held while it waits. The engine reports the pending approval addressed by the environment (engine) id, the workflow id, this node's canvas node id, and the run instance id, together with the optional Values wrapper from Task Input.

The canvas node id is the node on this workflow, not the shared template. One workflow can hold many user tasks built from this template.

The control plane raises an in-app notification carrying this node's Subject and Message. Opening the notification shows the subject, the message, and the Values, with Approve and Reject buttons. The first answer wins: it resumes this task in this instance on this engine, publishes `decision` as `"approved"` or `"rejected"` on Task Output, and retires the other recipients' notifications.

The same answer can arrive from outside the app: an external call authenticated with the environment's API key that supplies the same address (engine id, workflow, canvas node id, instance id) and the decision.

## BPMN 2.0 semantics

Notation is a rounded rectangle with a person marker.

The catalog maps `user.task` to an Activiti `UserTask`. This built-in is the approval wait state described above. Recipients are the Assignees and the members of the selected Teams, resolved inside the workflow's own organization.

- In a personal workflow, Assignees and Teams are fixed to `personal` and locked. The notification goes to the workflow owner only.
- In an organization workflow, at least one of Assignees or Teams must be set. Otherwise the workflow cannot be deployed or run.

## Ports

| Name | Direction | Value | Required | Default | Expandable | Connections |
| --- | --- | --- | --- | --- | --- | --- |
| Task Input | INPUT | `task_input` | yes | yes | no | unlimited |
| Task Output | OUTPUT | `task_output` | no | yes | yes | unlimited |

### Task Input schema

Task Input is the incoming control-flow edge that parks the run.

| Field | Label | Type | Required | Meaning |
| --- | --- | --- | --- | --- |
| `values` | Values | wrapper | no | Facts the recipient reviews before deciding. A wrapper absorbs every field connected to it as a child, so mapping an upstream `customer_age` into it shows `customer_age = 18` in the approval modal. Blank or unmapped shows no Values section. Example: `{"customer_age":18,"order_id":"ORD-42"}`. |

Example input: `{"values":{"customer_age":18}}`.

### Task Output schema

Task Output is the outgoing edge taken once the recipient answers. A downstream exclusive gateway or another node can branch on it.

| Field | Label | Type | Required | Meaning |
| --- | --- | --- | --- | --- |
| `decision` | Decision | string | yes | The recipient's answer. Approve publishes `"approved"`. Reject publishes `"rejected"`. Exact set: `"approved"` or `"rejected"`. |

Example output: `{"decision":"approved"}`.

## Configuration Parameters

All four parameters are visible and instance-editable.

| Short code | Label | Type | Required | Rules |
| --- | --- | --- | --- | --- |
| `assignees` | Assignees | string | no | Organization members who receive the notification. The auto-suggest offers only members of the workflow's own organization and hides members already in the field. Several members are comma-separated. Each member is `Name (email)` so two people with the same name stay distinct. Personal workflows are fixed to `personal`. Example: `Jane Doe (jane@example.com), Ali Yilmaz (ali@example.com)`. |
| `teams` | Teams | string | no | Teams of the workflow's own organization. Every member of each selected team receives the notification. The auto-suggest offers only that organization's teams and hides teams already in the field. Several teams are comma-separated. Personal workflows are fixed to `personal`. Example: `Finance, Operations`. |
| `subject` | Subject | string | yes | Title of the in-app notification and heading of the approval modal. At most 256 characters. Example: `Approve order ORD-42`. |
| `message` | Message | longtext | no | Body under the subject in the notification and the approval modal. At most 2048 characters. Blank shows no message. Example: `The customer is under the automatic-approval age. Approve to ship the order.` |

In an organization workflow, Assignees and Teams are each optional, and at least one of them must be set.

## Usage notes

- Write a subject that tells the recipient what they are approving. Put the decision context in the message, and map the facts they should see into Task Input's Values wrapper.
- Branch after the task with an exclusive gateway on Task Output `decision`, for example `@approval.task_output.decision == 'approved'`, using that user task's short code.
- Only the first Approve or Reject is applied. Later answers find the task already completed, and the other recipients' notifications are retired.
- The wait holds no worker. The run stays parked until the answer arrives.
- The template records a small footprint for this task: 1 CPU, 256 MB RAM, 128 MB disk.
