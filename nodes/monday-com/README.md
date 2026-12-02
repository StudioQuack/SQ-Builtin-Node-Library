MONDAY.COM

What this node is for

Use Monday.com for GraphQL API. Secrets never appear on output.

How it works

The node sends api_token on the Authorization header, using the prefix Bearer. Calls go to
https://api.monday.com/v2. Every call also sends API-Version set to the api_version setting.
Choose the operation in settings, or send operation on the input to override it for one run.
Fill the fields that operation needs. Secrets stay in settings. Do not put them on the input.
The listen operation is different. The node waits for the vendor to call in, and that callback
starts the workflow. Set the webhook key for that mode. The vendor versioning page lists 2026-10
as the current version and 2026-07 as a maintenance version. This node sends the API version
setting. The stored default is 2026-07, so calls stay on the maintenance version until you
change it.

Operations

board_create
The method is POST. This operation does not mark an extra required field beyond the credential
and the operation name. Body fields: query, variables.

board_get
The method is POST. This operation does not mark an extra required field beyond the credential
and the operation name. Body fields: query, variables.

board_list
The method is POST. This operation does not mark an extra required field beyond the credential
and the operation name. Body fields: query, variables.

board_archive
The method is POST. This operation does not mark an extra required field beyond the credential
and the operation name. Body fields: query, variables.

column_create
The method is POST. This operation does not mark an extra required field beyond the credential
and the operation name. Body fields: query, variables.

column_list
The method is POST. This operation does not mark an extra required field beyond the credential
and the operation name. Body fields: query, variables.

group_create
The method is POST. This operation does not mark an extra required field beyond the credential
and the operation name. Body fields: query, variables.

group_list
The method is POST. This operation does not mark an extra required field beyond the credential
and the operation name. Body fields: query, variables.

group_delete
The method is POST. This operation does not mark an extra required field beyond the credential
and the operation name. Body fields: query, variables.

item_create
The method is POST. This operation does not mark an extra required field beyond the credential
and the operation name. Body fields: query, variables.

item_get
The method is POST. This operation does not mark an extra required field beyond the credential
and the operation name. Body fields: query, variables.

item_list
The method is POST. This operation does not mark an extra required field beyond the credential
and the operation name. Body fields: query, variables.

item_delete
The method is POST. This operation does not mark an extra required field beyond the credential
and the operation name. Body fields: query, variables.

item_by_column
The method is POST. This operation does not mark an extra required field beyond the credential
and the operation name. Body fields: query, variables.

column_change
The method is POST. This operation does not mark an extra required field beyond the credential
and the operation name. Body fields: query, variables.

columns_change
The method is POST. This operation does not mark an extra required field beyond the credential
and the operation name. Body fields: query, variables.

item_move
The method is POST. This operation does not mark an extra required field beyond the credential
and the operation name. Body fields: query, variables.

item_update_add
The method is POST. This operation does not mark an extra required field beyond the credential
and the operation name. Body fields: query, variables.

listen
This operation waits for an inbound webhook. It does not send an outbound request. Put the
webhook key in settings so the callback is routed to this node. The input port is not what
starts the run.

Input port: input

This port is required. Send one object. One Monday.com official API call. Delivered as
inputVariables.input. Set operation plus the path/query/body fields that operation lists in the
catalog. Do not put secrets on this port. Example: {"operation":"board_create"}.

operation
Which official HTTP verb to run. Overrides instance operation when non-blank. Accepted values:
'board_create', 'board_get', 'board_list', 'board_archive', 'column_create', 'column_list',
'group_create', 'group_list', 'group_delete', 'item_create', 'item_get', 'item_list',
'item_delete', 'item_by_column', 'column_change', 'columns_change', 'item_move',
'item_update_add', 'listen'. listen (:listen role) is configured on the node via webhook_key
(the webhook key) for inbound webhooks (blocks the canvas input port). Example: 'board_create'.
Optional. Text. The stored default is board_create.
Allowed values: board_create', 'board_get', 'board_list', 'board_archive', 'column_create',
'column_list', 'group_create', 'group_list', 'group_delete', 'item_create', 'item_get',
'item_list', 'item_delete', 'item_by_column', 'column_change', 'columns_change', 'item_move',
'item_update_add', 'listen.

query
GraphQL query or mutation string for every Monday.com call (POST https://api.monday.com/v2).
Official API is GraphQL-only. Example: query { boards(ids: 123) { name } }.
Optional. Text.
Allowed values: text, as described above.

variables
GraphQL variables object matching the query. Example: {"ids":[123]}.
Optional. An object.
Allowed values: an object, as described above.

Output port: output

You receive one object on this port. Handler result object. Success: status='ok', http_status,
data (parsed JSON). Example: {"status":"ok","http_status":200,"data":{}}. Inbound webhook events
(:listen) emit normalized event data on output. A failed call raises an error the workflow can
catch on an error boundary.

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
is blank. Accepted values: board_create, board_get, board_list, board_archive, column_create,
column_list, group_create, group_list, group_delete, item_create, item_get, item_list,
item_delete, item_by_column, column_change, columns_change, item_move, item_update_add, listen.
Default: board_create. Selecting listen (:listen role) reveals webhook_key (the webhook key),
blocks the canvas input port, and starts the workflow when a webhook arrives or Activity MESSAGE
Boundary Event. Example: board_create.
Required. A choice. The stored default is board_create.
Allowed values: board_create, board_get, board_list, board_archive, column_create, column_list,
group_create, group_list, group_delete, item_create, item_get, item_list, item_delete,
item_by_column, column_change, columns_change, item_move, item_update_add, listen (Listen
(Incoming)).

Api Token
The stored name is api_token. Provider credential for auth.type=bearer (configKey api_token).
REQUIRED secret, a secret stored on the node binding only; never put this on input. Never
logged. Example: 'redacted-token'.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

API Version
The stored name is api_version. monday.com API-Version header. Current (default) is 2026-07
until 2026-10-01, then 2026-10 becomes Current.
https://developer.monday.com/api-reference/docs/api-versioning
Optional. Text. The stored default is 2026-07.
Allowed values: text, as described above.

Timeout (seconds)
The stored name is timeout_seconds. Connect+read timeout for the official HTTPS call. Positive
integer. Blank/0/negative becomes 25. Example: 25.
Optional. A number. The stored default is 25.
Allowed values: a number, as described above.

Webhook Key
The stored name is webhook_key. Engine Webhook API Key binding (the webhook key) routing inbound
HTTP webhooks to this node.
Optional. A webhook key.
Allowed values: a webhook key, as described above.
The form shows this when the operation is listen. Use this when the operation is a listen
operation. It routes the inbound call to this node.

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
