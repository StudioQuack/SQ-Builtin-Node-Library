MONDAY

What this node is for

Official monday.com platform GraphQL API. Single HTTP endpoint POST
https://api.monday.com/v2 (not REST). Auth: header Authorization with the raw token (no
Bearer prefix). extraHeaders send API-Version: {api_version} (default 2026-07, Current
until 2026-10-01; then 2026-10).
https://developer.monday.com/api-reference/docs/api-versioning.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the API token on the Authorization header.

Calls go to https://api.monday.com.

Every call also sends API-Version from the API version setting.

Timeout (seconds) limits how long the node waits. A blank or non-positive value uses 30
seconds.

Send one object on the input with the fields that operation needs. Leave out fields you
are not using. Do not put secrets on the input.

A successful call returns status, http_status, and data. status is ok. http_status is
the vendor status code. data is the vendor body. JSON is parsed into an object. Any
other body is returned as text.

A listen operation does not call the vendor. Selecting it blocks the input port. The
inbound event is returned on the output. The workflow starts from a message start or a
message boundary event.

monday.com documents one GraphQL endpoint, POST https://api.monday.com/v2. The token is
the Authorization header with no Bearer prefix. You send the query text. The API version
header comes from the version setting.

Operations

board.create
New board (board_name, board_kind, optional workspace_id). The node calls POST
https://api.monday.com/v2. Required: query. The body also includes variables and
board_kind when those values are set. Placement: board_kind is placed at
variables.board_kind.

board.get
One board + columns/groups. The node calls POST https://api.monday.com/v2. Required:
query. The body also includes variables when those values are set.

board.list
Page boards. The node calls POST https://api.monday.com/v2. Required: query. The body
also includes variables when those values are set.

board.archive
Archive. The node calls POST https://api.monday.com/v2. Required: query. The body also
includes variables when those values are set.

column.create
Add column. The node calls POST https://api.monday.com/v2. Required: query. The body
also includes variables, title, and column_type when those values are set. Placement:
title is placed at variables.title and column_type is placed at variables.column_type.

column.list
Column schema. The node calls POST https://api.monday.com/v2. Required: query. The body
also includes variables when those values are set.

group.create
Add group. The node calls POST https://api.monday.com/v2. Required: query. The body also
includes variables and group_name when those values are set. Placement: group_name is
placed at variables.group_name.

group.list
Groups. The node calls POST https://api.monday.com/v2. Required: query. The body also
includes variables when those values are set.

group.delete
Delete group. The node calls POST https://api.monday.com/v2. Required: query. The body
also includes variables when those values are set.

item.create
Create item (column_values JSON string). The node calls POST https://api.monday.com/v2.
Required: query. The body also includes variables when those values are set.

item.get
One item. The node calls POST https://api.monday.com/v2. Required: query. The body also
includes variables when those values are set.

item.list
Cursor page (max 500). The node calls POST https://api.monday.com/v2. Required: query.
The body also includes variables when those values are set.

item.update
Multi-column update (preferred). The node calls POST https://api.monday.com/v2.
Required: query. The body also includes variables when those values are set.

item.delete
Delete item. The node calls POST https://api.monday.com/v2. Required: query. The body
also includes variables when those values are set.

item.move
Move group. The node calls POST https://api.monday.com/v2. Required: query. The body
also includes variables when those values are set.

item.changeColumn
Single column. The node calls POST https://api.monday.com/v2. Required: query. The body
also includes variables when those values are set.

item.changeColumns
Alias of item.update. The node calls POST https://api.monday.com/v2. Required: query.
The body also includes variables when those values are set.

item.addUpdate
Item comment/update. The node calls POST https://api.monday.com/v2. Required: query. The
body also includes variables and body when those values are set. Placement: body is
placed at variables.body.

item.byColumn
Filter by column values (items_by_column_values removed). The node calls POST
https://api.monday.com/v2. Required: query. The body also includes variables when those
values are set.

trigger.listen
Listen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
Per-operation fields. Do not put secrets here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: board.create (Board Create), board.get (Board Get), board.list (Board
List), board.archive (Board Archive), column.create (Column Create), column.list (Column
List), group.create (Group Create), group.list (Group List), group.delete (Group
Delete), item.create (Item Create), item.get (Item Get), item.list (Item List),
item.update (Item Update), item.delete (Item Delete), item.move (Item Move),
item.changeColumn (Item ChangeColumn), item.changeColumns (Item ChangeColumns),
item.addUpdate (Item AddUpdate), item.byColumn (Item ByColumn), trigger.listen (Listen
(Incoming)). Default is board.create.

query
GraphQL query or mutation string for every Monday API call (POST /v2). Official
Monday.com API is GraphQL-only. Example: mutation { create_item(board_id: 123,
item_name: "Task") { id } }. Required for board.create, board.get, board.list,
board.archive, column.create, column.list, group.create, group.list, group.delete,
item.create, item.get, item.list, item.update, item.delete, item.move,
item.changeColumn, item.changeColumns, item.addUpdate, and item.byColumn.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

variables
GraphQL variables object matching the query. Example: {"board_id":123,
"item_name":"Task"}. Used by 19 operations, including board.create, board.get,
board.list, and board.archive.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

board_kind
Board kind for board.create (public, private, share). Wired to variables.board_kind.
Used when the operation is board.create. On board.create the node places it at
variables.board_kind.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

title
Column title for column.create. Wired to variables.title. Used when the operation is
column.create. On column.create the node places it at variables.title.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

column_type
Column type for column.create (e.g. text, status, date). Wired to variables.column_type.
Used when the operation is column.create. On column.create the node places it at
variables.column_type.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

group_name
Group name for group.create. Wired to variables.group_name. Used when the operation is
group.create. On group.create the node places it at variables.group_name.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

body
Update body text for item.addUpdate. Wired to variables.body. Used when the operation is
item.addUpdate. On item.addUpdate the node places it at variables.body.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (provider JSON). Inbound
webhook events ( listen) emit normalized event data on output.

status
Value for this call.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON. Size-capped. Never log secrets or raw PII.
Returned with the result. The value is an object.
Allowed values: an object.

Settings

Settings stay on the node. A secret is not returned on the output and should not be sent
on the input.

Operation
Default operation when input.operation is blank. Selecting trigger.listen reveals
webhook_key (the webhook key), blocks the input port, and compiles as a
webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required. The value is one of the listed choices.
Allowed values: board.create (Board Create), board.get (Board Get), board.list (Board
List), board.archive (Board Archive), column.create (Column Create), column.list (Column
List), group.create (Group Create), group.list (Group List), group.delete (Group
Delete), item.create (Item Create), item.get (Item Get), item.list (Item List),
item.update (Item Update), item.delete (Item Delete), item.move (Item Move),
item.changeColumn (Item ChangeColumn), item.changeColumns (Item ChangeColumns),
item.addUpdate (Item AddUpdate), item.byColumn (Item ByColumn), trigger.listen (Listen
(Incoming)). Default is board.list.

API token
Stored as token. Personal API token or OAuth access token minted outside this node. Sent
as Authorization: {token} with no Bearer prefix. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

API version
Stored as api_version. API-Version header YYYY-MM. Current is 2026-07 until 2026-10-01,
then 2026-10. extraHeaders sends this on every GraphQL call.
https://developer.monday.com/api-reference/docs/api-versioning.
Optional. The value is text.
Allowed values: text. Default is 2026-07.

Board Kind
Stored as board_kind. Board kind for board.create (public, private, share). Wired to
variables.board_kind.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Title
Column title for column.create. Wired to variables.title.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Column Type
Stored as column_type. Column type for column.create (e.g. text, status, date). Wired to
variables.column_type.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Group Name
Stored as group_name. Group name for group.create. Wired to variables.group_name.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Body
Update body text for item.addUpdate. Wired to variables.body.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 30.
Optional. The value is a number.
Allowed values: a number. Default is 30.

Webhook Key
Stored as webhook_key. The webhook key that routes an inbound call to this node.
Optional. The value is a webhook key.
Allowed values: a webhook key. Leave it empty to omit it.

When the call fails

The output does not include secret settings. A failure is a workflow error you can catch
with an error boundary event.

Invalid input means a required value is missing or a value is not one this node accepts.
The node does not call the vendor.

Authentication failed means the vendor rejected the credential. Check the secret
settings, the account permissions, and the host.

Rate limited means the vendor is throttling the account. Wait, then try again.

An HTTP error means the vendor returned an error status. The error name includes that
status, such as HTTP_400, HTTP_401, or HTTP_422. Read the vendor message to see which
field it rejected.

Request failed means the call did not finish. Check the timeout setting, the address,
and that the vendor can be reached.

A listen operation fails closed when the shared secret or signature does not match. The
event is not delivered.
