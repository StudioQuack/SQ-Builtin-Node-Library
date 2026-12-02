MIRO

What this node is for

Use Miro for REST API. Miro REST API.

How it works

App review for production OAuth. Board export may be restricted. The node sends access_token on
the Authorization header, using the prefix Bearer. Calls go to https://api.miro.com/v2. Choose
the operation in settings, or send operation on the input to override it for one run. Fill the
fields that operation needs. Secrets stay in settings. Do not put them on the input. The listen
operation is different. The node waits for the vendor to call in, and that callback starts the
workflow. Set the webhook key for that mode.

Operations

board_create
The call is POST /boards. This operation does not mark an extra required field beyond the
credential and the operation name. Body fields: name, description, policy.

board_get
The call is GET /boards/{board_id}. Required on this operation: board_id.

board_update
The call is PATCH /boards/{board_id}. Required on this operation: board_id. Body fields: name,
description.

board_copy
The call is PUT /boards. Required on this operation: copy_from. Query fields: copy_from. Body
fields: name.

board_list
The call is GET /boards. This operation does not mark an extra required field beyond the
credential and the operation name. Query fields: limit, offset.

item_create_shape
The call is POST /boards/{board_id}/shapes. Required on this operation: board_id. Body fields:
data, position, geometry.

item_get
The call is GET /boards/{board_id}/items/{item_id}. Required on this operation: board_id,
item_id.

item_list
The call is GET /boards/{board_id}/items. Required on this operation: board_id. Query fields:
limit, cursor.

listen
This operation waits for an inbound webhook. It does not send an outbound request. Put the
webhook key in settings so the callback is routed to this node. The input port is not what
starts the run.

Input port: input

This port is required. Send one object. One Miro official API call. Delivered as
inputVariables.input. Set operation plus the path/query/body fields that operation lists in the
catalog. Do not put secrets on this port. Example: {"operation":"board_create"}.

operation
Which official HTTP verb to run. Overrides instance operation when non-blank. Accepted values:
'board_create', 'board_get', 'board_update', 'board_copy', 'board_list', 'item_create_shape',
'item_get', 'item_list', 'listen'. listen/trigger/webhook_listen never open a socket, they
return an error telling you to use a BPMN message event. Example: 'board_create'.
Optional. Text. The stored default is board_create.
Allowed values: board_create', 'board_get', 'board_update', 'board_copy', 'board_list',
'item_create_shape', 'item_get', 'item_list', 'listen.

name
Board name for board_create / board_update / board_copy. Example: Sprint board.
Optional. Text.
Allowed values: text, as described above.

description
Board description for board_create / board_update.
Optional. Text.
Allowed values: text, as described above.

policy
board_create sharing policy object. Official:
{"sharingPolicy":{"access":"private","inviteToAccountAndBoardLinkAccess":"no_access"}}.
Optional. An object.
Allowed values: an object, as described above.

board_id
Miro board id for board_ and item_. Example: uXjVPxxxx=
Optional. Text.
Allowed values: text, as described above.

limit
Page size for board_list and item_list. Positive integer, max 50. Example: 20.
Optional. A number.
Allowed values: a number, as described above.

offset
board_list offset. Example: 0.
Optional. A number.
Allowed values: a number, as described above.

data
item_create_shape data object. Official: {"shape":"rectangle","content":"Hello"}.
Optional. An object.
Allowed values: an object, as described above.

position
item_create_shape position. Official: {"x":0,"y":0,"origin":"center"}.
Optional. An object.
Allowed values: an object, as described above.

geometry
item_create_shape geometry. Official: {"width":200,"height":100}.
Optional. An object.
Allowed values: an object, as described above.

item_id
Board item id for item_get. Example: 3458764512345678901.
Optional. Text.
Allowed values: text, as described above.

cursor
item_list pagination cursor from a previous response.
Optional. Text.
Allowed values: text, as described above.

copy_from
Source board id for board_copy (PUT /boards?copy_from=id). Example: 'uXjVOabc'.
Optional. Text.
Allowed values: text, as described above.

Output port: output

You receive one object on this port. Handler result object. Success: status='ok', http_status,
data (parsed JSON). Example: {"status":"ok","http_status":200,"data":{}}. A failed call raises
an error the workflow can catch on an error boundary.

status
Present on HTTP 2xx. The only accepted value is 'ok'. Example: 'ok'.
Optional. Text.
Allowed values: ok.

http_status
Provider HTTP status code. Example: 200.
Optional. A number.
Allowed values: a number, as described above.

data
Parsed JSON body from the official API, or the raw string when not JSON. Example: {}.
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. Default official API call for this instance when input.operation
is blank. Accepted values: board_create, board_get, board_update, board_copy, board_list,
item_create_shape, item_get, item_list, listen. Default: board_create. Example: board_create.
Required. A choice. The stored default is board_create.
Allowed values: board_create, board_get, board_update, board_copy, board_list,
item_create_shape, item_get, item_list, listen.

Access Token
The stored name is access_token. Provider credential for auth.type=bearer (configKey
access_token). REQUIRED secret, a secret stored on the node binding only; never put this on
input. Never logged. Example: 'redacted-token'.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Copy From
The stored name is copy_from. Source board id for board_copy (PUT /boards?copy_from=id).
Example: 'uXjVOabc'.
Optional. Text.
Allowed values: text, as described above.

Timeout (seconds)
The stored name is timeout_seconds. Connect+read timeout for the official HTTPS call. Positive
integer. Blank/0/negative becomes 25. Example: 25.
Optional. A number. The stored default is 25.
Allowed values: a number, as described above.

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
