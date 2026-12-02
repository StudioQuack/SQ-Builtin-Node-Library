Streak

What this node is for

Official Streak REST v1. Boxes = deals. Auth: HTTP Basic with api_key. Supports pipeline webhooks. Customer owns the Gmail/Streak account. Minimize emails and comments. Api_key is never logged or returned. Inbound webhooks: selecting the :listen operation (trigger.listen) via webhook_key (the webhook key) blocks the canvas INPUT port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://api.streak.com/api/v1. The node uses HTTP basic authentication. The user name and the password are both the api_key setting.

Streak documents pipelines and boxes. A box is a deal. Requests use HTTP basic authentication with the API key.

Operations

pipeline.list

Sends GET to /pipelines.

pipeline.get

Sends GET to /pipelines/{pipeline_key}. Required input: pipeline_key.

box.create

Sends POST to /pipelines/{pipeline_key}/boxes. Required input: pipeline_key, name. Body fields: name, stage_key, assigned_to.

box.get

Sends GET to /boxes/{box_key}. Required input: box_key.

box.list

Sends GET to /pipelines/{pipeline_key}/boxes. Required input: pipeline_key. Query fields: page, limit, stage_key, sort_by.

box.update

Sends POST to /boxes/{box_key}. Required input: box_key. Body fields: name, stage_key, notes, fields.

box.delete

Sends DELETE to /boxes/{box_key}. Required input: box_key.

contact.create

Sends POST to /teams/{team_key}/contacts. Required input: team_key, email. Body fields: email, given_name, family_name, fields.

contact.get

Sends GET to /contacts/{key}. Required input: key.

contact.update

Sends POST to /contacts/{key}. Required input: key. Body fields: email, given_name, family_name, fields.

field.update

Sends POST to /boxes/{box_key}. Required input: box_key, field_key. Body fields: field_key, value, fields.

task.create

Sends POST to /boxes/{box_key}/tasks. Required input: box_key, text. Body fields: text, due_date.

comment.create

Sends POST to /boxes/{box_key}/comments. Required input: box_key, message. Body fields: message.

file.get

Sends GET to /boxes/{box_key}/files. Required input: box_key.

trigger.listen

This operation does not send an HTTP request. An inbound message starts the workflow, and the input port is not used for that call.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets (api_key) here. Example: {"operation":"box.list"}.

operation
Overrides config operation when non-blank. trigger.listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port).
Optional.
Allowed values: pipeline.list, pipeline.get, box.create, box.get, box.list, box.update, box.delete, contact.create, contact.get, contact.update, field.update, task.create, comment.create, file.get, or trigger.listen.

pipeline_key
Pipeline key. Required for pipeline.get, box.create, box.list.
Optional.
Allowed values: text.

box_key
Box (deal) key. Required for box.get/update/delete, field.update, task.create, comment.create, file.get.
Optional.
Allowed values: text.

name
Box name (create/update).
Optional.
Allowed values: text.

stage_key
Stage key for create/update/list filter.
Optional.
Allowed values: text.

assigned_to
box.create assignees as official [{email}]. PII.
Optional.
Allowed values: a list.

notes
box.update notes (PII).
Optional.
Allowed values: text.

fields
Custom field key becomes value on a box or contact.
Optional.
Allowed values: an object.

page
box.list page (0-indexed).
Optional.
Allowed values: a number.

limit
box.list page size.
Optional.
Allowed values: a number.

sort_by
box.list sort: creationTimestamp or lastUpdatedTimestamp.
Optional.
Allowed values: text.

key
Contact key for contact.get / contact.update.
Optional.
Allowed values: text.

email
contact.create email (PII).
Optional.
Allowed values: text.

given_name
Contact given name.
Optional.
Allowed values: text.

family_name
Contact family name.
Optional.
Allowed values: text.

field_key
field.update custom field key.
Optional.
Allowed values: text.

value
field.update value.
Optional.
Allowed values: text.

text
task.create text.
Optional.
Allowed values: text.

due_date
task.create due date (epoch ms).
Optional.
Allowed values: a number.

message
comment.create message (PII). Do not log.
Optional.
Allowed values: text.

team_key
Streak team key for contact.create (POST /api/v2/teams/{team_key}/contacts). Example: agxzfm1.
Optional.
Allowed values: text.

Output port: output

You receive one object on this port when the node finishes. Success: status=ok, http_status, data (provider JSON). Inbound webhook events (:listen) emit normalized event data on output. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
This is the status value.
Optional.
Allowed values: ok' on HTTP 2xx.

http_status
Upstream status code.
Optional.
Allowed values: a number.

data
Provider JSON. PII may be present. do not log bodies.
Optional.
Allowed values: an object.

Settings

Operation
Default operation when input.operation is blank. Selecting trigger.listen (:listen role) reveals webhook_key (the webhook key), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required.
Default: box.list.
Allowed values: pipeline.list:Pipeline List, pipeline.get:Pipeline Get, box.create:Box Create, box.get:Box Get, box.list:Box List, box.update:Box Update, box.delete:Box Delete, contact.create:Contact Create, contact.get:Contact Get, contact.update:Contact Update, field.update:Field Update, task.create:Task Create, comment.create:Comment Create, file.get:File Get, or trigger.listen:Listen (Incoming):listen.

API key
Streak user API key (StudioQuack secret). Official Basic username with empty password. This node uses HTTP Basic. Same privileges as the Gmail user who created the key. Never log or place on INPUT.
Required.
Allowed values: a secret. Do not put this value on the input port.

Team Key
Streak team key for contact.create (POST /api/v2/teams/{team_key}/contacts). Example: agxzfm1.
Optional.
Allowed values: text.

Timeout (seconds)
Per-request HTTP timeout. Positive number; =0 uses api_spec default. Keep below the daemon invoke budget.
Optional.
Default: 30.
Allowed values: a number.

Webhook Key
Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional.
Allowed values: a webhook key for this environment.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
