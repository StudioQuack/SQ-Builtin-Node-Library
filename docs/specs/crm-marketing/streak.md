STREAK

What this node is for

This node is for Streak. Streak REST v1, pipelines, boxes, contacts.
Official Streak REST v1 at https://api.streak.com/api/v1.
Boxes = deals.
Auth: HTTP Basic with api_key.
Supports pipeline webhooks.
Customer owns the Gmail/Streak account.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
HTTP Basic uses the setting api_key.
The base address is https://api.streak.com/api/v1.
Choosing trigger.listen waits for an incoming webhook and does not use the input port.

Operations

pipeline.list
GET https://api.streak.com/api/v1/pipelines
Required fields: none.

pipeline.get
GET https://api.streak.com/api/v1/pipelines/{pipeline_key}
Required fields: pipeline_key.

box.create
POST https://api.streak.com/api/v1/pipelines/{pipeline_key}/boxes
Required fields: pipeline_key, name.
Body fields: name, stage_key, assigned_to.

box.get
GET https://api.streak.com/api/v1/boxes/{box_key}
Required fields: box_key.

box.list
GET https://api.streak.com/api/v1/pipelines/{pipeline_key}/boxes
Required fields: pipeline_key.
Query fields: page, limit, stage_key, sort_by.

box.update
POST https://api.streak.com/api/v1/boxes/{box_key}
Required fields: box_key.
Body fields: name, stage_key, notes, fields.

box.delete
DELETE https://api.streak.com/api/v1/boxes/{box_key}
Required fields: box_key.

contact.create
POST https://api.streak.com/api/v2/teams/{team_key}/contacts
Required fields: team_key, email.
Body fields: email, given_name, family_name, fields.
This operation uses its own base address, shown above.

contact.get
GET https://api.streak.com/api/v1/contacts/{key}
Required fields: key.

contact.update
POST https://api.streak.com/api/v1/contacts/{key}
Required fields: key.
Body fields: email, given_name, family_name, fields.

field.update
POST https://api.streak.com/api/v1/boxes/{box_key}
Required fields: box_key, field_key.
Body fields: field_key, value, fields.

task.create
POST https://api.streak.com/api/v1/boxes/{box_key}/tasks
Required fields: box_key, text.
Body fields: text, due_date.

comment.create
POST https://api.streak.com/api/v1/boxes/{box_key}/comments
Required fields: box_key, message.
Body fields: message.

file.get
GET https://api.streak.com/api/v1/boxes/{box_key}/files
Required fields: box_key.

trigger.listen
This operation waits for an incoming webhook. It does not call the vendor when the workflow reaches the node.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.

operation
Optional. Text. Overrides config operation when non-blank.
Allowed values:
pipeline.list (Pipeline List)
pipeline.get (Pipeline Get)
box.create (Box Create)
box.get (Box Get)
box.list (Box List)
box.update (Box Update)
box.delete (Box Delete)
contact.create (Contact Create)
contact.get (Contact Get)
contact.update (Contact Update)
field.update (Field Update)
task.create (Task Create)
comment.create (Comment Create)
file.get (File Get)
trigger.listen (Listen (Incoming))

pipeline_key
Optional. Text. Pipeline key. Required for pipeline.get, box.create, box.list.
Allowed values: text. Leave it empty to omit it.
Required when the operation is pipeline.get, box.create, or box.list.

box_key
Optional. Text. Box (deal) key. Required for box.get/update/delete, field.update, task.create, comment.create, file.get.
Allowed values: text. Leave it empty to omit it.
Required when the operation is box.get, box.update, box.delete, field.update, task.create, comment.create, or file.get.

name
Optional. Text. Box name (create/update).
Allowed values: text. Leave it empty to omit it.
Required when the operation is box.create.
Also sent on box.update as body.

stage_key
Optional. Text. Stage key for create/update/list filter.
Allowed values: text. Leave it empty to omit it.
Also sent on box.create as body, box.list as query, box.update as body.

assigned_to
Optional. A list. box.create assignees as official [{email}].
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Also sent on box.create as body.

notes
Optional. Text. box.update notes (PII).
Allowed values: text. Leave it empty to omit it.
Also sent on box.update as body.

fields
Optional. An object. Custom field key → value on a box or contact.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on box.update as body, contact.create as body, contact.update as body, field.update as body.

page
Optional. A number. box.list page (0-indexed).
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on box.list as query.

limit
Optional. A number. box.list page size.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on box.list as query.

sort_by
Optional. Text. box.list sort: creationTimestamp or lastUpdatedTimestamp.
Allowed values: text. Leave it empty to omit it.
Also sent on box.list as query.

key
Optional. Text. Contact key for contact.get / contact.update.
Allowed values: text. Leave it empty to omit it.
Required when the operation is contact.get or contact.update.

email
Optional. Text. contact.create email (PII).
Allowed values: text. Leave it empty to omit it.
Required when the operation is contact.create.
Also sent on contact.update as body.

given_name
Optional. Text. Contact given name.
Allowed values: text. Leave it empty to omit it.
Also sent on contact.create as body, contact.update as body.

family_name
Optional. Text. Contact family name.
Allowed values: text. Leave it empty to omit it.
Also sent on contact.create as body, contact.update as body.

field_key
Optional. Text. field.update custom field key.
Allowed values: text. Leave it empty to omit it.
Required when the operation is field.update.

value
Optional. Text. field.update value.
Allowed values: text. Leave it empty to omit it.
Also sent on field.update as body.

text
Optional. Text. task.create text.
Allowed values: text. Leave it empty to omit it.
Required when the operation is task.create.

due_date
Optional. A number. task.create due date (epoch ms).
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on task.create as body.

message
Optional. Text. comment.create message (PII). Do not log.
Allowed values: text. Leave it empty to omit it.
Required when the operation is comment.create.

team_key
Optional. Text. Streak team key for contact.create (POST /api/v2/teams/{team_key}/contacts). Example: agxzfm1 and similar values.
Allowed values: text. Leave it empty to omit it.
Required when the operation is contact.create.

Output port: output

This port is required. You receive one object when the call succeeds.
Success: status=ok, http_status, data (provider JSON).
Inbound webhook events (:listen) emit normalized event data on output.

status
Returned when the call succeeds. Text. The node passes this value through.
Allowed values: ok' on HTTP 2xx.

http_status
Returned when the call succeeds. A number. Upstream status code.
Allowed values: a number.

data
Returned when the call succeeds. An object. Provider JSON. PII may be present, do not log bodies.
Allowed values: an object.

Settings

Operation
Required. A choice. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values:
pipeline.list (Pipeline List)
pipeline.get (Pipeline Get)
box.create (Box Create)
box.get (Box Get)
box.list (Box List)
box.update (Box Update)
box.delete (Box Delete)
contact.create (Contact Create)
contact.get (Contact Get)
contact.update (Contact Update)
field.update (Field Update)
task.create (Task Create)
comment.create (Comment Create)
file.get (File Get)
trigger.listen (Listen (Incoming))
Default: box.list.
Choosing trigger.listen waits for an incoming webhook and does not use the input port.

API key
Required. Secret text. Streak user API key (StudioQuack secret). Official Basic username with empty password. This node uses HTTP Basic. Same privileges as the Gmail user who created the key.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Team Key
Optional. Text. Streak team key for contact.create (POST /api/v2/teams/{team_key}/contacts). Example: agxzfm1 and similar values.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Timeout (seconds)
Optional. A number. Stored name: timeout_seconds. Per-request HTTP timeout. Keep below the daemon invoke budget.
Allowed values: a number.
Default: 30.

Webhook Key
Optional. A webhook key. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values: a webhook key from this environment.
Default: empty.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
