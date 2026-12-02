WRIKE

What this node is for

Base https://{datacenter}/api/v4 (www.wrike.com, app-eu.wrike.com, app-us2.wrike.com,
https://developers.wrike.com/docs/faq). Bearer access_token. OUTPUT is {status,
http_status, data} or {error}. Secrets never appear on OUTPUT.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://{datacenter}/api/v4. The Access Token setting is sent as an
Authorization Bearer token. On success the output has status ok, the HTTP status, and
data with the parsed body. Leave optional fields blank when you are not using them. Keep
credentials in the settings. A listen or trigger operation does not call the vendor. The
input port is not used. Set the webhook key. The event starts a message event. Wrike API
v4 prefers a Bearer access token and also accepts access_token as a query parameter.
This node sends the Authorization Bearer header.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

folder_create

POST https://{datacenter}/api/v4/folders/{folderId}/folders. Requires folderId. Path
fields: folderId. Body fields: title.

folder_delete

DELETE https://{datacenter}/api/v4/folders/{folderId}. Requires folderId. Path fields:
folderId.

task_create

POST https://{datacenter}/api/v4/folders/{folderId}/tasks. Requires folderId. Path
fields: folderId. Body fields: title, description, and status.

task_get

GET https://{datacenter}/api/v4/tasks/{taskId}. Requires taskId. Path fields: taskId.

task_find

GET https://{datacenter}/api/v4/tasks. No input field is marked required. Query fields:
title, status, and responsibles.

task_list_in_folder

GET https://{datacenter}/api/v4/folders/{folderId}/tasks. Requires folderId. Path
fields: folderId.

task_delete

DELETE https://{datacenter}/api/v4/tasks/{taskId}. Requires taskId. Path fields: taskId.

task_update

PUT https://{datacenter}/api/v4/tasks/{taskId}. Requires taskId. Path fields: taskId.
Body fields: title, description, and status.

timelog_create

POST https://{datacenter}/api/v4/tasks/{taskId}/timelogs. Requires taskId. Path fields:
taskId. Body fields: hours and trackedDate.

listen

This choice does not call the vendor. It receives an inbound webhook and the workflow
starts from a message event. The input port is not used on that path. Set the webhook
key so the engine can route the call.

Input port: input

This port is required. Send one object. Do not put secrets on this port. One Wrike
official API call. Do not put secrets on this port. Example:
{"operation":"folder_create"}.

operation

Which official HTTP verb to run. Overrides instance operation when non-blank. Accepted
values: 'folder_create', 'folder_delete', 'task_create', 'task_get', 'task_find',
'task_list_in_folder', 'task_delete', 'task_update', 'timelog_create', 'listen'.
Example: 'folder_create'. Optional.
Allowed values: folder_create, folder_delete, task_create, task_get, task_find, task_list_in_folder, task_delete, task_update, timelog_create, and listen.

folderId

Wrike folder id. Path for folder_create, folder_delete, task_create,
task_list_in_folder. Example: IEAAAAA. Optional here. Required for folder_create,
folder_delete, task_create, and task_list_in_folder.
Allowed values: text.

title

Folder or task title. Required on folder_create / task_create; used on task_update /
task_find. Example: Launch plan. Optional.
Allowed values: text.

description

Task description. task_create / task_update. Optional.
Allowed values: text.

status

Task status. Accepted values: Active or Completed or Deferred or Cancelled. task_create
/ task_update / task_find. Example: Active. Optional.
Allowed values: Active, Completed, Deferred, and Cancelled.

taskId

Wrike task id. Path for task_get / task_update / task_delete / timelog_create. Example:
IEAAAAAT. Optional here. Required for task_get, task_delete, task_update, and
timelog_create.
Allowed values: text.

responsibles

Comma-separated contact ids. task_find filter. Example: KUAAAA,KUAAAB. Optional.
Allowed values: text.

hours

Hours logged. timelog_create. Example: 1.5. Optional.
Allowed values: text.

trackedDate

Date worked YYYY-MM-DD. timelog_create. Example: 2026-01-15. Optional.
Allowed values: text.

Output port: output

The node returns one object on this port. node result object. Success: status='ok',
http_status, data (parsed JSON). Example: {"status":"ok","http_status":200,"data":{}}.
Inbound webhook events (:listen) emit normalized event data on output. Errors raise a
workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED,
an HTTP status code, REQUEST_FAILED); secrets are redacted.

status

Present on HTTP 2xx. Accepted values: 'ok'. Example: 'ok'. Optional.
Allowed values: ok.

http_status

Provider HTTP status code. Example: 200. Optional.
Allowed values: a number.

data

Parsed JSON body from the official API, or the raw string when not JSON. Example: {}.
Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Default official API call for this instance when input.operation is blank. Accepted
values: folder_create, folder_delete, task_create, task_get, task_find,
task_list_in_folder, task_delete, task_update, timelog_create, listen. Default:
folder_create. Example: folder_create. Required.
Allowed values: folder_create, folder_delete, task_create, task_get, task_find, task_list_in_folder, task_delete, task_update, timelog_create, and listen.
Default: folder_create.

Access Token

Provider credential for auth.type=bearer (configKey access_token). REQUIRED secret,
StudioQuack secret binding only; never put this on INPUT. Never logged. Example:
'redacted-token'. Store this as a credential. Do not send it on the input.
Allowed values: a secret.

Datacenter host

Wrike API host without scheme. Default www.wrike.com. EU: app-eu.wrike.com. US2:
app-us2.wrike.com. Use the host from OAuth token exchange.
https://developers.wrike.com/docs/oauth-20-authorization Required.
Allowed values: text.
Default: www.wrike.com.

Timeout (seconds)

Connect+read timeout for the official HTTPS call. Positive integer. Blank/0/negative →
25. Example: 25. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

Webhook Key

Webhook key. The engine uses this key to route an inbound webhook to this node.
Optional.
Allowed values: a webhook key.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. node result object.
Success: status='ok', http_status, data (parsed JSON). Example:
{"status":"ok","http_status":200,"data":{}}. Inbound webhook events (:listen) emit
normalized event data on output. Errors raise a workflow error for the error boundary
event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED);
secrets are redacted.
