MICROSOFT TO DO

What this node is for

Use Microsoft To Do for Microsoft Graph To Do. Tasks.Read / Tasks.ReadWrite.

How it works

App-only uses /users/{id}, this spec uses /me (delegated). Secrets never appear on output. The
node sends access_token on the Authorization header, using the prefix Bearer. Calls go to
https://graph.microsoft.com/v1.0. Choose the operation in settings, or send operation on the
input to override it for one run. Fill the fields that operation needs. Secrets stay in
settings. Do not put them on the input.

Operations

task_create
The call is POST /me/todo/lists/{list_id}/tasks. Required on this operation: list_id. Body
fields: title, body, dueDateTime, importance.

task_get
The call is GET /me/todo/lists/{list_id}/tasks/{task_id}. Required on this operation: list_id,
task_id.

task_list
The call is GET /me/todo/lists/{list_id}/tasks. Required on this operation: list_id.

task_update
The call is PATCH /me/todo/lists/{list_id}/tasks/{task_id}. Required on this operation: list_id,
task_id. Body fields: title, status, body.

task_delete
The call is DELETE /me/todo/lists/{list_id}/tasks/{task_id}. Required on this operation:
list_id, task_id.

list_create
The call is POST /me/todo/lists. This operation does not mark an extra required field beyond the
credential and the operation name. Body fields: displayName.

list_get
The call is GET /me/todo/lists/{list_id}. Required on this operation: list_id.

list_list
The call is GET /me/todo/lists. This operation does not mark an extra required field beyond the
credential and the operation name.

list_update
The call is PATCH /me/todo/lists/{list_id}. Required on this operation: list_id. Body fields:
displayName.

list_delete
The call is DELETE /me/todo/lists/{list_id}. Required on this operation: list_id.

linked_resource_create
The call is POST /me/todo/lists/{list_id}/tasks/{task_id}/linkedResources. Required on this
operation: list_id, task_id. Body fields: webUrl, applicationName, displayName.

linked_resource_get
The call is GET /me/todo/lists/{list_id}/tasks/{task_id}/linkedResources/{linked_id}. Required
on this operation: list_id, task_id, linked_id.

linked_resource_list
The call is GET /me/todo/lists/{list_id}/tasks/{task_id}/linkedResources. Required on this
operation: list_id, task_id.

linked_resource_update
The call is PATCH /me/todo/lists/{list_id}/tasks/{task_id}/linkedResources/{linked_id}. Required
on this operation: list_id, task_id, linked_id. Body fields: displayName, webUrl.

linked_resource_delete
The call is DELETE /me/todo/lists/{list_id}/tasks/{task_id}/linkedResources/{linked_id}.
Required on this operation: list_id, task_id, linked_id.

Input port: input

This port is required. Send one object. One Microsoft To Do official API call. Delivered as
inputVariables.input. Set operation plus the path/query/body fields that operation lists in the
catalog. Do not put secrets on this port. Example: {"operation":"task_create"}.

operation
Which official HTTP verb to run. Overrides instance operation when non-blank. Accepted values:
'task_create', 'task_get', 'task_list', 'task_update', 'task_delete', 'list_create', 'list_get',
'list_list', 'list_update', 'list_delete', 'linked_resource_create', 'linked_resource_get',
'linked_resource_list', 'linked_resource_update', 'linked_resource_delete'.
listen/trigger/webhook_listen never open a socket, they return an error telling you to use a
BPMN message event. Example: 'task_create'.
Optional. Text. The stored default is task_create.
Allowed values: task_create', 'task_get', 'task_list', 'task_update', 'task_delete',
'list_create', 'list_get', 'list_list', 'list_update', 'list_delete', 'linked_resource_create',
'linked_resource_get', 'linked_resource_list', 'linked_resource_update',
'linked_resource_delete.

list_id
To Do task-list id for task_ and list_. Example: AAMkAGI2...
Optional. Text.
Allowed values: text, as described above.

title
Task title for task_create / task_update. Example: Review invoice.
Optional. Text.
Allowed values: text, as described above.

body
Task body {contentType, content} for task_create / task_update. Example:
{"contentType":"text","content":"Follow up"}.
Optional. An object.
Allowed values: an object, as described above.

dueDateTime
task_create dueDateTime {dateTime, timeZone}. Example:
{"dateTime":"2026-11-01T17:00:00","timeZone":"UTC"}.
Optional. An object.
Allowed values: an object, as described above.

importance
task_create importance. Accepted values: low or normal or high.
Optional. Text.
Allowed values: low or normal or high.

task_id
To Do task id. Example: AAMkAGI2...AAA=
Optional. Text.
Allowed values: text, as described above.

status
task_update status. Accepted values: notStarted or inProgress or completed or waitingOnOthers or
deferred.
Optional. Text.
Allowed values: notStarted or inProgress or completed or waitingOnOthers or deferred.

displayName
List displayName (list_create/update) or linked-resource display name.
Optional. Text.
Allowed values: text, as described above.

webUrl
linked_resource_create/update webUrl. HTTPS.
Optional. Text.
Allowed values: text, as described above.

applicationName
linked_resource_create applicationName.
Optional. Text.
Allowed values: text, as described above.

linked_id
Linked resource id for linked_resource_get/update/delete.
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
is blank. Accepted values: task_create, task_get, task_list, task_update, task_delete,
list_create, list_get, list_list, list_update, list_delete, linked_resource_create,
linked_resource_get, linked_resource_list, linked_resource_update, linked_resource_delete.
Default: task_create. Example: task_create.
Required. A choice. The stored default is task_create.
Allowed values: task_create, task_get, task_list, task_update, task_delete, list_create,
list_get, list_list, list_update, list_delete, linked_resource_create, linked_resource_get,
linked_resource_list, linked_resource_update, linked_resource_delete.

Access Token
The stored name is access_token. Provider credential for auth.type=bearer (configKey
access_token). REQUIRED secret, a secret stored on the node binding only; never put this on
input. Never logged. Example: 'redacted-token'.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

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
