# DuckBot Approval

## Overview

DuckBot Approval (`duckbot.approval`) pauses the workflow instance the way a User Task does, and posts an interactive approval card in the active DuckBot conversation. Template version 1.0.0. Category: BPMN Tasks. Node type: `task`. The palette uses the same icon as DuckBot Start.

When the token arrives, the run parks as a persisted wait state. No thread, container, or poll is held while it waits. The card shows this node's subject, its message, and the Values from Task Input, with **Approve** and **Reject** actions. The first answer wins: it resumes this task in this instance, and publishes `decision` as `'approved'` or `'rejected'` on Task Output.

The card is part of the DuckBot conversation that started the run when **Approval in the same chat** is true. Assignees and team members also receive it under the notification bell, with the same subject, message, and values. It does not use the User Task approval record.

The canvas node id is the node on this workflow, not the shared template. One workflow can hold many DuckBot Approval steps built from this template.

## Audience

Recipients are the Assignees and the members of the selected Teams, resolved inside the workflow's own organization.

**Approval in the same chat** (`approval_in_same_chat`) is a select parameter on the Parameters tab, `true` or `false`, and defaults to `true`. When it is `true`, the DuckBot chat that started the run (the conversation DuckBot Start opened) shows the card to its participants, and the assigned users and team members receive it as well. When it is `false`, only the assigned users and the members of the assigned teams can see the card or answer it. They receive it under the notification bell, and they also see it in that DuckBot chat when they are participants. Other participants in that chat do not see it and cannot answer it.

Assignees and team members always receive the same subject, message, and values under the notification bell.

The first answer leaves Approve and Reject visible and disabled for everyone else. The update arrives on the live `duckbot-approval` event. Under the buttons the card shows the deciding user's first and last name (`decidedByName`). `approval_in_same_chat` is the node parameter; it is not a field on that event.

- In a personal workflow, Assignees and Teams are fixed to `personal` and locked. The card is shown to the workflow owner when that owner is in the conversation.
- In an organization workflow, at least one of Assignees or Teams must be set. Otherwise the workflow cannot be deployed or run.

A run that is not tied to a DuckBot conversation has nowhere to post the card, so the wait does not stay parked. If the conversation has participants and none of them is an assignee or a member of an assigned team, the card is not posted and the wait does not stay parked.

## Ports

| Name | Direction | Value | Required | Default | Expandable | Connections |
| --- | --- | --- | --- | --- | --- | --- |
| Task Input | INPUT | `task_input` | yes | yes | no | unlimited |
| Task Output | OUTPUT | `task_output` | no | yes | yes | unlimited |

### Task Input schema

Task Input is the incoming control-flow edge that parks the run.

| Field | Label | Type | Required | Meaning |
| --- | --- | --- | --- | --- |
| `values` | Values | wrapper | no | Facts the recipient reviews on the card. A wrapper absorbs every field connected to it as a child, so mapping an upstream `customer_age` into it shows `customer_age = 18` on the card. Blank or unmapped shows no Values section. Example: `{"customer_age":18,"order_id":"ORD-42"}`. |
| `subject` | Subject | string | no | Dynamic heading for this visit. See the override rule below. |
| `message` | Message | string | no | Dynamic body for this visit. See the override rule below. |

Example input: `{"values":{"customer_age":18},"subject":"Approve order ORD-42","message":"The customer is under the automatic-approval age."}`.

### Override rule

`subject` and `message` are decided independently.

When `subject` is provided on `task_input` and is not empty, that value overrides the Subject on the Parameters tab. When `subject` is omitted or empty, the Parameters tab Subject is used.

When `message` is provided on `task_input` and is not empty, that value overrides the Message on the Parameters tab. When `message` is omitted or empty, the Parameters tab Message is used.

A blank override does not clear a Parameters tab value. Whitespace-only text counts as empty.

### Task Output schema

Task Output is the outgoing edge taken once a recipient answers. A downstream exclusive gateway or another node can branch on it.

| Field | Label | Type | Required | Meaning |
| --- | --- | --- | --- | --- |
| `decision` | Decision | string | yes | The recipient's answer. Approve publishes `'approved'`. Reject publishes `'rejected'`. Exact set: `'approved'` or `'rejected'`. |

Example output: `{"decision":"approved"}`.

## Configuration Parameters

Assignees, Teams, Subject, and Message are on the Parameters tab. They are visible and instance-editable. Webhook Key is on the Secrets tab.

| Short code | Label | Type | Tab | Required | Rules |
| --- | --- | --- | --- | --- | --- |
| `assignees` | Assignees | string | Parameters | no | Organization members who may see and answer the card. The auto-suggest offers only members of the workflow's own organization and hides members already in the field. Several members are comma-separated. Each member is `Name (email)` so two people with the same name stay distinct. Personal workflows are fixed to `personal`. Example: `Jane Doe (jane@example.com), Ali Yilmaz (ali@example.com)`. |
| `teams` | Teams | string | Parameters | no | Teams of the workflow's own organization. Every member of each selected team may see and answer the card. The auto-suggest offers only that organization's teams and hides teams already in the field. Several teams are comma-separated. Personal workflows are fixed to `personal`. Example: `Finance, Operations`. |
| `subject` | Subject | string | Parameters | no | Heading of the approval card when Task Input does not supply a non-empty `subject`. At most 256 characters. Example: `Approve order ORD-42`. |
| `message` | Message | longtext | Parameters | no | Body under the subject when Task Input does not supply a non-empty `message`. At most 2048 characters. Blank shows no message. Example: `The customer is under the automatic-approval age. Approve to ship the order.` |
| `approval_in_same_chat` | Approval in the same chat | select | Parameters | no | `true` or `false`. Default `true`. `true` also posts the card into the DuckBot chat that DuckBot Start opened, in addition to Assignees and Teams. `false` limits who can see and answer the card to Assignees and Teams (notification bell, and the DuckBot chat when they are participants). |
| `webhook_key` | Webhook Key | webhook_key | Secrets | no | Optional node-scoped key for the DuckBot External API. A caller that presents this key can receive this approval step, including over a server-sent event stream, and submit Approve or Reject. The key is not a Parameters-tab field and is never written on Task Input or Task Output. Leave it empty when only people in the DuckBot conversation answer the card. |

In an organization workflow, Assignees and Teams are each optional, and at least one of them must be set.

## Usage notes

- Write a subject that tells the recipient what they are approving. Put the decision context in the message, and map the facts they should see into Task Input's Values wrapper.
- Map a per-visit heading or body onto Task Input `subject` or `message` when the Parameters tab text should change for that run. Leave those fields empty to keep the Parameters tab text.
- Branch after the task with an exclusive gateway on Task Output `decision`, for example `@approval.task_output.decision == 'approved'`, using that node's short code.
- Only the first Approve or Reject is applied. Later answers find the task already completed.
- The wait holds no worker. The run stays parked until the answer arrives, or until the step cannot post a card to anyone who is allowed to see it.
- The same answer can arrive from the DuckBot External API when this node's Webhook Key is set. The caller uses that key. The API can stream the card and the decision with server-sent events.
- The template records a small footprint for this task: 1 CPU, 256 MB RAM, 128 MB disk.
