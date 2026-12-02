CLOCKIFY

What this node is for

Clockify API v1 via this node. Base https://{region_host}/api/v1.

How it works

Calls go to https://{region_host}/api/v1. A name in braces is filled from the setting with that name. The node sends the header X-Api-Key set to the api_key setting, with no scheme added in front. Store it as a secret. It is never logged. Pick an operation. This node has 19 calls. The names are listed on the Operation setting. Each field below says which calls use it. listen does not call the service. It waits for a workflow message on a message start, catch, or boundary event. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Input port: input

This port is required. Send one object. One Clockify official API call. Do not put secrets on this port.

operation
Which official HTTP verb to run. Overrides instance operation when non-blank. EXACT accepted values: 'project_create', 'project_get', 'project_list', 'project_update', 'project_delete', 'tag_create', 'tag_list', 'tag_update', 'tag_delete', 'task_create', 'task_get', 'task_list', 'task_update', 'task_delete', 'time_entry_create', 'time_entry_get', 'time_entry_update', 'time_entry_delete', 'listen'.
Optional.
Allowed values: project_create, project_get, project_list, project_update, project_delete, tag_create, tag_list, tag_update, tag_delete, task_create, task_get, task_list, task_update, task_delete, time_entry_create, time_entry_get, time_entry_update, time_entry_delete, listen.

workspace_id
Request field for operations that declare workspace_id as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional on the form. Required for project_create, project_get, project_list, project_update, project_delete, tag_create, and 12 more.
Allowed values: text.

name
Request field for operations that declare name as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Also sent on project_create, project_update, tag_create, tag_update, task_create, and task_update.
Allowed values: text.

clientId
Request field for operations that declare clientId as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Also sent on project_create.
Allowed values: text.

billable
project_create / time_entry_ body billable. Example: true.
Optional.
Also sent on project_create, time_entry_create, and time_entry_update.
Allowed values: true or false.

project_id
Request field for operations that declare project_id as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional on the form. Required for project_get, project_update, project_delete, task_create, task_get, task_list, task_update, and task_delete.
Allowed values: text.

page
Request field for operations that declare page as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Also sent on project_list.
Allowed values: text.

page-size
Request field for operations that declare page-size as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Also sent on project_list.
Allowed values: text.

archived
Request field for operations that declare archived as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Also sent on project_update.
Allowed values: text.

tag_id
Request field for operations that declare tag_id as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional on the form. Required for tag_update and tag_delete.
Allowed values: text.

task_id
Request field for operations that declare task_id as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional on the form. Required for task_get, task_update, and task_delete.
Allowed values: text.

start
Request field for operations that declare start as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Also sent on time_entry_create and time_entry_update.
Allowed values: text.

end
Request field for operations that declare end as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Also sent on time_entry_create and time_entry_update.
Allowed values: text.

description
Request field for operations that declare description as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Also sent on time_entry_create and time_entry_update.
Allowed values: text.

projectId
Request field for operations that declare projectId as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Also sent on time_entry_create and time_entry_update.
Allowed values: text.

id
Request field for operations that declare id as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional on the form. Required for time_entry_get, time_entry_update, and time_entry_delete.
Allowed values: text.

taskId
time_entry_create / time_entry_update body taskId. Example: 5a0ab5acb079870357854319.
Optional.
Also sent on time_entry_create and time_entry_update.
Allowed values: text.

tagIds
time_entry_ body tagIds (Clockify tag id strings).
Optional.
Also sent on time_entry_create and time_entry_update.
Allowed values: a list.

color
project_create hex color. Example: 0000FF.
Optional.
Also sent on project_create.
Allowed values: text.

isPublic
project_create isPublic. Example: false.
Optional.
Also sent on project_create.
Allowed values: true or false.

Output port: output

You receive this object when the call succeeds. Handler result object. Success: status='ok', http_status, data (parsed JSON).

status
Present on HTTP 2xx. EXACT value: 'ok'. Example: 'ok'.
Optional.
Allowed values: text.

http_status
Provider HTTP status code. Example: 200.
Optional.
Allowed values: a number.

data
Parsed JSON body from the official API, or the raw string when not JSON. Example: {}.
Optional.
Allowed values: an object.

Settings

Operation
Default official API call for this instance when input.operation is blank. EXACT accepted values: project_create, project_get, project_list, project_update, project_delete, tag_create, tag_list, tag_update, tag_delete, task_create, task_get, task_list, task_update, task_delete, time_entry_create, time_entry_get, time_entry_update, time_entry_delete, listen. Default: project_create.
Required.
Default: project_create.
Allowed values: project_create:Project Create, project_get:Project Get, project_list:Project List, project_update:Project Update, project_delete:Project Delete, tag_create:Tag Create, tag_list:Tag List, tag_update:Tag Update, tag_delete:Tag Delete, task_create:Task Create, task_get:Task Get, task_list:Task List, task_update:Task Update, task_delete:Task Delete, time_entry_create:Time Entry Create, time_entry_get:Time Entry Get, time_entry_update:Time Entry Update, time_entry_delete:Time Entry Delete, listen:Listen (Incoming):listen.

Api Key
Provider credential for auth.type=header (configKey api_key). REQUIRED secret. StudioQuack secret binding only; never put this on INPUT.
Required.
Allowed values: a secret value. It is never logged.

Workspace Id
Default workspace id. Example: '64abc…'.
Optional.
Allowed values: text.

Region host
Clockify API host without scheme. Default api.clockify.me. EU: euc1.clockify.me.
Required.
Default: api.clockify.me.
Allowed values: text.

Timeout (seconds)
Connect+read timeout for the official HTTPS call. Positive integer. Blank/0/negative to 25.
Optional.
Default: 25.
Allowed values: a number.

Webhook Key
A setting for this node.
Optional.
Allowed values: text.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later. The message operation does not use HTTP, so an HTTP status does not apply to it.
