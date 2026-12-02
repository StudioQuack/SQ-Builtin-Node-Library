GOOGLE TASKS

What this node is for

This node adds, reads, lists, updates, and deletes Google Tasks, and it lists or creates task lists. Google Tasks has no first-party webhook. The listen operation is only an incoming workflow message. No first-party webhooks; listen is ingress-only (workflow message event).

How it works

The node calls https://tasks.googleapis.com/tasks/v1. The access token in settings is sent as a Bearer authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port.

add_task
Sends POST https://tasks.googleapis.com/tasks/v1/lists/{tasklist}/tasks. You must send tasklist.

get_task
Sends GET https://tasks.googleapis.com/tasks/v1/lists/{tasklist}/tasks/{task}. You must send tasklist and task.

list_tasks
Sends GET https://tasks.googleapis.com/tasks/v1/lists/{tasklist}/tasks. You must send tasklist.

update_task
Sends PATCH https://tasks.googleapis.com/tasks/v1/lists/{tasklist}/tasks/{task}. You must send tasklist and task.

delete_task
Sends DELETE https://tasks.googleapis.com/tasks/v1/lists/{tasklist}/tasks/{task}. You must send tasklist and task.

list_tasklists
Sends GET https://tasks.googleapis.com/tasks/v1/users/@me/lists. No input field is required beyond the settings.

create_tasklist
Sends POST https://tasks.googleapis.com/tasks/v1/users/@me/lists. No input field is required beyond the settings.

Input port: input

This port is required. Send one object. One Google Tasks official API call. Delivered as the input. Set operation plus the path/query/body fields that operation lists in the operation list. Do not put secrets on this port. Example: {"operation":"add_task"}.

operation
Which official HTTP verb to run. Overrides instance operation when non-blank. EXACT accepted values: 'add_task', 'get_task', 'list_tasks', 'update_task', 'delete_task', 'list_tasklists', 'create_tasklist'. listen/trigger/webhook_listen never open a socket, they return an error telling you to use a workflow message event. Example: 'add_task'.
Optional. Text.
Allowed values: add_task, get_task, list_tasks, update_task, delete_task, list_tasklists, or create_tasklist.

tasklist
The node sends it in the URL path for add_task, get_task, list_tasks, update_task, or delete_task. Leave it blank to omit it.
Optional. Text. Required when you run add_task, get_task, list_tasks, update_task, or delete_task.
Allowed values: Text this field accepts. Leave it empty to omit it.

title
The title. The node sends it in the JSON body for add_task, update_task, or create_tasklist. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

notes
The node sends it in the JSON body for add_task or update_task. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

due
The node sends it in the JSON body for add_task or update_task. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

status
The node sends it in the JSON body for add_task or update_task. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

task
The node sends it in the URL path for get_task, update_task, or delete_task. Leave it blank to omit it.
Optional. Text. Required when you run get_task, update_task, or delete_task.
Allowed values: Text this field accepts. Leave it empty to omit it.

maxResults
The node sends it in the query string for list_tasks or list_tasklists. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

pageToken
The token from the previous page. The node sends it in the query string for list_tasks or list_tasklists. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

showCompleted
The node sends it in the query string for list_tasks. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

parent
Task parent id. add_task body + query. Creates a subtask. Example: Tk1.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

previous
add_task query previous, place this task after that sibling id.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

completed
Task.completed RFC3339. add_task / update_task. Set status=completed as well.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

deleted
Task.deleted. add_task / update_task.
Optional. Yes or no.
Allowed values: Yes or no.

showDeleted
list_tasks showDeleted.
Optional. Yes or no.
Allowed values: Yes or no.

showHidden
list_tasks showHidden.
Optional. Yes or no.
Allowed values: Yes or no.

dueMin
list_tasks dueMin RFC3339.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

dueMax
list_tasks dueMax RFC3339.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

completedMin
list_tasks completedMin RFC3339.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

completedMax
list_tasks completedMax RFC3339.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

updatedMin
list_tasks updatedMin RFC3339.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Handler result object. Success: status='ok', http_status, data (parsed JSON). Example: {"status":"ok","http_status":200,"data":{}}. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Present on HTTP 2xx. EXACT value: 'ok'. Example: 'ok'.
Present when the result includes it. Text.
Allowed values: 'ok'.

http_status
Provider HTTP status code. Example: 200.
Present when the result includes it. Number.
Allowed values: A number.

data
Parsed JSON body from the official API, or the raw string when not JSON. Example: {}.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Default official API call for this instance when input.operation is blank. EXACT accepted values: add_task, get_task, list_tasks, update_task, delete_task, list_tasklists, create_tasklist. Default: add_task. Example: add_task.
Required. Choice. Default is add_task.
Allowed values: add_task, get_task, list_tasks, update_task, delete_task, list_tasklists, or create_tasklist.

Access Token
Provider credential for auth.type=bearer (configKey access_token). REQUIRED secret, StudioQuack secret binding only; never put this on input. Never logged. Example: 'redacted-token'.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Default task list
Default tasklist id when input is empty. @default is the account's primary list.
Optional. Text. Default is @default. Required when you run add_task, get_task, list_tasks, update_task, or delete_task.
Allowed values: Text this field accepts. Leave it empty to omit it.

Timeout (seconds)
Stored as timeout_seconds. Connect+read timeout for the official HTTPS call. Positive integer. Blank/0/negative then 25. Example: 25.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
