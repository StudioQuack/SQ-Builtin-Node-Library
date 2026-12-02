MONDAY

What this node is for

Use monday for monday.com GraphQL API 2026-07, boards and items. Single HTTP endpoint POST
https://api.monday.com/v2 (not REST).

How it works

The Authorization header carries the raw token. Sales CRM is a board template on this same API.
The node sends token on the Authorization header. Calls go to https://api.monday.com. Every call
also sends API-Version set to the api_version setting. Choose the operation in settings, or send
operation on the input to override it for one run. Fill the fields that operation needs. Secrets
stay in settings. Do not put them on the input. The listen operation is different. The node
waits for the vendor to call in, and that callback starts the workflow. Set the webhook key for
that mode. The vendor versioning page lists 2026-10 as the current version and 2026-07 as a
maintenance version. This node sends the API version setting. The stored default is 2026-07, so
calls stay on the maintenance version until you change it.

Operations

board.create
The call is POST /v2. Required on this operation: query. Body fields: query, variables,
board_kind.

board.get
The call is POST /v2. Required on this operation: query. Body fields: query, variables.

board.list
The call is POST /v2. Required on this operation: query. Body fields: query, variables.

board.archive
The call is POST /v2. Required on this operation: query. Body fields: query, variables.

column.create
The call is POST /v2. Required on this operation: query. Body fields: query, variables, title,
column_type.

column.list
The call is POST /v2. Required on this operation: query. Body fields: query, variables.

group.create
The call is POST /v2. Required on this operation: query. Body fields: query, variables,
group_name.

group.list
The call is POST /v2. Required on this operation: query. Body fields: query, variables.

group.delete
The call is POST /v2. Required on this operation: query. Body fields: query, variables.

item.create
The call is POST /v2. Required on this operation: query. Body fields: query, variables.

item.get
The call is POST /v2. Required on this operation: query. Body fields: query, variables.

item.list
The call is POST /v2. Required on this operation: query. Body fields: query, variables.

item.update
The call is POST /v2. Required on this operation: query. Body fields: query, variables.

item.delete
The call is POST /v2. Required on this operation: query. Body fields: query, variables.

item.move
The call is POST /v2. Required on this operation: query. Body fields: query, variables.

item.changeColumn
The call is POST /v2. Required on this operation: query. Body fields: query, variables.

item.changeColumns
The call is POST /v2. Required on this operation: query. Body fields: query, variables.

item.addUpdate
The call is POST /v2. Required on this operation: query. Body fields: query, variables, body.

item.byColumn
The call is POST /v2. Required on this operation: query. Body fields: query, variables.

trigger.listen
This operation waits for an inbound webhook. It does not send an outbound request. Put the
webhook key in settings so the callback is routed to this node. The input port is not what
starts the run.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here.

operation
Overrides settings operation when non-blank. Accepted values: board.create or board.get or
board.list or board.archive or column.create or column.list or group.create or group.list or
group.delete or item.create or item.get or item.list or item.update or item.delete or item.move
or item.changeColumn or item.changeColumns or item.addUpdate or item.byColumn or trigger.listen.
trigger.listen (:listen role) is configured on the node via webhook_key (the webhook key) for
inbound webhooks (blocks the canvas input port).
Optional. Text. The stored default is board.create.
Allowed values: board.

query
GraphQL query or mutation string for every Monday API call (POST /v2). Official Monday.com API
is GraphQL-only. Example: mutation { create_item(board_id: 123, item_name: "Task") { id } }.
Optional. Text.
Allowed values: text, as described above.

variables
GraphQL variables object matching the query. Example: {"board_id":123,"item_name":"Task"}.
Optional. An object.
Allowed values: an object, as described above.

board_kind
Board kind for board.create (public or private or share). Wired to variables.board_kind.
Optional. Text.
Allowed values: text, as described above.

title
Column title for column.create. Wired to variables.title.
Optional. Text.
Allowed values: text, as described above.

column_type
Column type for column.create (e.g. text, status, date). Wired to variables.column_type.
Optional. Text.
Allowed values: text, as described above.

group_name
Group name for group.create. Wired to variables.group_name.
Optional. Text.
Allowed values: text, as described above.

body
Update body text for item.addUpdate. Wired to variables.body.
Optional. Text.
Allowed values: text, as described above.

Output port: output

You receive one object on this port. Success: status=ok, http_status, data (provider JSON).
Inbound webhook events (:listen) emit normalized event data on output. A failed call raises an
error the workflow can catch on an error boundary.

status
Exact 'ok' on HTTP 2xx.
Optional. Text.
Allowed values: text, as described above.

http_status
Upstream status code.
Optional. A number.
Allowed values: a number, as described above.

data
Provider JSON. Size-capped. Never log secrets or raw PII.
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. Default operation when input.operation is blank. Accepted values:
board.create or board.get or board.list or board.archive or column.create or column.list or
group.create or group.list or group.delete or item.create or item.get or item.list or
item.update or item.delete or item.move or item.changeColumn or item.changeColumns or
item.addUpdate or item.byColumn or trigger.listen. Selecting trigger.listen (:listen role)
reveals webhook_key (the webhook key), blocks the canvas input port, and starts the workflow
when a webhook arrives or Activity MESSAGE Boundary Event.
Required. A choice. The stored default is board.list.
Allowed values: board.create (Board Create), board.get (Board Get), board.list (Board List),
board.archive (Board Archive), column.create (Column Create), column.list (Column List),
group.create (Group Create), group.list (Group List), group.delete (Group Delete), item.create
(Item Create), item.get (Item Get), item.list (Item List), item.update (Item Update),
item.delete (Item Delete), item.move (Item Move), item.changeColumn (Item ChangeColumn),
item.changeColumns (Item ChangeColumns), item.addUpdate (Item AddUpdate), item.byColumn (Item
ByColumn), trigger.listen (Listen (Incoming)).

API token
The stored name is token. Personal API token or OAuth access token minted outside StudioQuack (a
secret stored on the node). Sent as Authorization: {token} with no Bearer prefix. Never log.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

API version
The stored name is api_version. API-Version header YYYY-MM. Current is 2026-07 until 2026-10-01,
then 2026-10. extraHeaders sends this on every GraphQL call.
https://developer.monday.com/api-reference/docs/api-versioning
Optional. Text. The stored default is 2026-07.
Allowed values: text, as described above.

Board Kind
The stored name is board_kind. Board kind for board.create (public or private or share). Wired
to variables.board_kind.
Optional. Text.
Allowed values: text, as described above.

Title
The stored name is title. Column title for column.create. Wired to variables.title.
Optional. Text.
Allowed values: text, as described above.

Column Type
The stored name is column_type. Column type for column.create (e.g. text, status, date). Wired
to variables.column_type.
Optional. Text.
Allowed values: text, as described above.

Group Name
The stored name is group_name. Group name for group.create. Wired to variables.group_name.
Optional. Text.
Allowed values: text, as described above.

Body
The stored name is body. Update body text for item.addUpdate. Wired to variables.body.
Optional. Text.
Allowed values: text, as described above.

Timeout (seconds)
The stored name is timeout_seconds. Per-request HTTP timeout. Positive number; <=0 becomes 30.
Keep below the daemon invoke budget.
Optional. A number. The stored default is 30.
Allowed values: a number, as described above.

Webhook Key
The stored name is webhook_key. Engine Webhook API Key binding (the webhook key) routing inbound
HTTP webhooks to this node.
Optional. A webhook key.
Allowed values: a webhook key, as described above.
The form shows this when the operation is trigger.listen. Use this when the operation is a
listen operation. It routes the inbound call to this node.

When the call fails

On success, status is ok. data is the payload when the operation returns one. http_status is
present when the call used HTTP, and it is absent for work that stays inside the workflow. A
failed call raises an error the workflow can catch on an error boundary. Look for INVALID_INPUT
when a required field is missing or a value is not allowed, AUTH_FAILED when the credential was
rejected, RATE_LIMITED when the service is throttling, HTTP_ followed by the status when the
service returned an error status, REQUEST_FAILED when the call could not be completed. The error
does not include secrets. Check the operation, the required fields for that operation, the
credential, and the identifiers the call needs, such as an id or a host. If the service returns
a message inside data, read that message before you retry. If the status is unauthorized or
forbidden, replace the credential in settings. Do not paste it into the input.
