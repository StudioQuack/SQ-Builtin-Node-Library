CLICKUP

What this node is for

Official ClickUp API v2. Personal tokens go in Authorization as the raw token (no Bearer prefix).

How it works

Calls go to https://api.clickup.com/api/v2. The node sends the header Authorization set to the api_token setting, with no scheme added in front. Store it as a secret. It is never logged. Pick an operation. This node has 41 calls. The names are listed on the Operation setting. Each field below says which calls use it. listen does not call the service. It waits for a workflow message on a message start, catch, or boundary event. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Input port: input

This port is required. Send one object. One ClickUp official API call. Do not put secrets on this port.

operation
Which official HTTP verb to run. Overrides instance operation when non-blank. EXACT accepted values: 'task_create', 'task_get', 'task_list', 'task_update', 'task_delete', 'task_members', 'task_custom_field', 'list_create', 'list_get', 'list_list', 'list_update', 'list_delete', 'folder_create', 'folder_get', 'folder_update', 'folder_delete', 'comment_create', 'comment_get', 'comment_update', 'comment_delete', 'checklist_create', 'checklist_delete', 'checklist_item_create', 'checklist_item_update', 'goal_create', 'goal_get', 'goal_update', 'goal_delete', 'key_result_create', 'key_result_delete', 'tag_add', 'tag_remove', 'dependency_create', 'dependency_delete', 'time_entry_create',.
Optional.
Allowed values: task_create, task_get, task_list, task_update, task_delete, task_members, task_custom_field, list_create, list_get, list_list, list_update, list_delete, folder_create, folder_get, folder_update, folder_delete, comment_create, comment_get, comment_update, comment_delete, checklist_create, checklist_delete, checklist_item_create, checklist_item_update, goal_create, goal_get, goal_update, goal_delete, key_result_create, key_result_delete, tag_add, tag_remove, dependency_create, dependency_delete, time_entry_create, time_entry_get, time_entry_update, time_entry_delete, time_start, time_stop, listen.

list_id
Request field for operations that declare list_id as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional on the form. Required for task_create, task_list, list_get, list_update, and list_delete.
Allowed values: text.

name
Request field for operations that declare name as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Also sent on task_create, task_update, list_create, list_update, folder_create, folder_update, and 6 more.
Allowed values: text.

description
Request field for operations that declare description as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Also sent on task_create and task_update.
Allowed values: text.

assignees
Request field for operations that declare assignees as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Also sent on task_create.
Allowed values: text.

priority
Request field for operations that declare priority as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Also sent on task_create.
Allowed values: text.

due_date
Request field for operations that declare due_date as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Also sent on task_create.
Allowed values: text.

task_id
Request field for operations that declare task_id as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional on the form. Required for task_get, task_update, task_delete, task_members, task_custom_field, comment_create, and 6 more.
Allowed values: text.

page
Request field for operations that declare page as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Also sent on task_list.
Allowed values: text.

include_closed
Request field for operations that declare include_closed as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Also sent on task_list.
Allowed values: text.

status
Request field for operations that declare status as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Also sent on task_update.
Allowed values: text.

field_id
Request field for operations that declare field_id as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional on the form. Required for task_custom_field.
Allowed values: text.

value
Request field for operations that declare value as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Also sent on task_custom_field.
Allowed values: text.

folder_id
Request field for operations that declare folder_id as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional on the form. Required for list_create, list_list, folder_get, folder_update, and folder_delete.
Allowed values: text.

space_id
Space id path parameter. Required for folder_create (set on INPUT or bind in configurationParameters when supported). Example: '90123456789'.
Optional on the form. Required for folder_create.
Allowed values: text.

comment_text
Request field for operations that declare comment_text as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Also sent on comment_create and comment_update.
Allowed values: text.

comment_id
Request field for operations that declare comment_id as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional on the form. Required for comment_update and comment_delete.
Allowed values: text.

checklist_id
Request field for operations that declare checklist_id as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional on the form. Required for checklist_delete, checklist_item_create, and checklist_item_update.
Allowed values: text.

checklist_item_id
Request field for operations that declare checklist_item_id as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional on the form. Required for checklist_item_update.
Allowed values: text.

resolved
Request field for operations that declare resolved as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Also sent on checklist_item_update.
Allowed values: text.

team_id
Workspace (team) id path parameter. Required for goal_create, time_entry_create/get/update/delete, time_start, time_stop. set on INPUT or use configurationParameters team_id.
Optional on the form. Required for goal_create, time_entry_create, time_entry_get, time_entry_update, time_entry_delete, time_start, and time_stop.
Allowed values: text.

goal_id
Request field for operations that declare goal_id as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional on the form. Required for goal_get, goal_update, goal_delete, and key_result_create.
Allowed values: text.

key_result_id
Request field for operations that declare key_result_id as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional on the form. Required for key_result_delete.
Allowed values: text.

tag_name
Request field for operations that declare tag_name as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional on the form. Required for tag_add and tag_remove.
Allowed values: text.

depends_on
Request field for operations that declare depends_on as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Also sent on dependency_create and dependency_delete.
Allowed values: text.

dependency_of
Request field for operations that declare dependency_of as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Also sent on dependency_create and dependency_delete.
Allowed values: text.

tid
Request field for operations that declare tid as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Also sent on time_entry_create and time_start.
Allowed values: text.

start
Request field for operations that declare start as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Also sent on time_entry_create.
Allowed values: text.

duration
Request field for operations that declare duration as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Also sent on time_entry_create and time_entry_update.
Allowed values: text.

timer_id
Request field for operations that declare timer_id as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional on the form. Required for time_entry_get, time_entry_update, and time_entry_delete.
Allowed values: text.

owners
goal_create owners (array of user ids). Example: [123].
Optional.
Also sent on goal_create.
Allowed values: a list.

multiple_owners
goal_create multiple_owners flag. Example: true.
Optional.
Also sent on goal_create.
Allowed values: true or false.

color
goal_create color hex. Example: ffffff.
Optional.
Also sent on goal_create.
Allowed values: text.

type
key_result_create type. Example: number, currency, boolean, percentage.
Optional.
Also sent on key_result_create.
Allowed values: text.

steps_start
key_result_create steps_start. Example: 0.
Optional.
Also sent on key_result_create.
Allowed values: a number.

steps_end
key_result_create steps_end. Example: 100.
Optional.
Also sent on key_result_create.
Allowed values: a number.

unit
key_result_create unit. Example: %.
Optional.
Also sent on key_result_create.
Allowed values: text.

task_ids
key_result_create linked task_ids. Example: ["abc"].
Optional.
Also sent on key_result_create.
Allowed values: a list.

list_ids
key_result_create linked list_ids. Example: ["xyz"].
Optional.
Also sent on key_result_create.
Allowed values: a list.

notify_all
comment_create notify_all. Example: true.
Optional.
Also sent on comment_create.
Allowed values: true or false.

Output port: output

You receive this object when the call succeeds. Handler result object. Success: status='ok', http_status, data (parsed JSON).

status
Present on HTTP 2xx. EXACT value: 'ok'. Example: 'ok'.
Optional.
Also sent on task_update.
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
Default official API call for this instance when input.operation is blank. EXACT accepted values: task_create, task_get, task_list, task_update, task_delete, task_members, task_custom_field, list_create, list_get, list_list, list_update, list_delete, folder_create, folder_get, folder_update, folder_delete, comment_create, comment_get, comment_update, comment_delete, checklist_create, checklist_delete, checklist_item_create, checklist_item_update, goal_create, goal_get, goal_update, goal_delete, key_result_create, key_result_delete, tag_add, tag_remove, dependency_create, dependency_delete, time_entry_create, time_entry_get, time_entry_update, time_entry_delete, time_start, time_stop,.
Required.
Default: task_create.
Allowed values: task_create:Task Create, task_get:Task Get, task_list:Task List, task_update:Task Update, task_delete:Task Delete, task_members:Task Members, task_custom_field:Task Custom Field, list_create:List Create, list_get:List Get, list_list:List List, list_update:List Update, list_delete:List Delete, folder_create:Folder Create, folder_get:Folder Get, folder_update:Folder Update, folder_delete:Folder Delete, comment_create:Comment Create, comment_get:Comment Get, comment_update:Comment Update, comment_delete:Comment Delete, checklist_create:Checklist Create, checklist_delete:Checklist Delete, checklist_item_create:Checklist Item Create, checklist_item_update:Checklist Item Update, goal_create:Goal Create, goal_get:Goal Get, goal_update:Goal Update, goal_delete:Goal Delete, key_result_create:Key Result Create, key_result_delete:Key Result Delete, tag_add:Tag Add, tag_remove:Tag Remove, dependency_create:Dependency Create, dependency_delete:Dependency Delete, time_entry_create:Time Entry Create, time_entry_get:Time Entry Get, time_entry_update:Time Entry Update, time_entry_delete:Time Entry Delete, time_start:Time Start, time_stop:Time Stop, listen:Listen (Incoming):listen.

Api Token
Provider credential for auth.type=header (configKey api_token). REQUIRED secret. StudioQuack secret binding only; never put this on INPUT.
Required.
Allowed values: a secret value. It is never logged.

Team Id
Default workspace (team) id for goal_create and time_entry_ / time_start / time_stop when INPUT team_id is blank. Example: '123456'.
Optional.
Allowed values: text.

Owners
goal_create owners (array of user ids). Example: [123].
Optional.
Allowed values: a list.

Multiple Owners
goal_create multiple_owners flag. Example: true.
Optional.
Allowed values: true or false.

Color
goal_create color hex. Example: ffffff.
Optional.
Allowed values: text.

Type
key_result_create type. Example: number, currency, boolean, percentage.
Optional.
Allowed values: text.

Steps Start
key_result_create steps_start. Example: 0.
Optional.
Allowed values: a number.

Steps End
key_result_create steps_end. Example: 100.
Optional.
Allowed values: a number.

Unit
key_result_create unit. Example: %.
Optional.
Allowed values: text.

Task Ids
key_result_create linked task_ids. Example: ["abc"].
Optional.
Allowed values: a list.

List Ids
key_result_create linked list_ids. Example: ["xyz"].
Optional.
Allowed values: a list.

Notify All
comment_create notify_all. Example: true.
Optional.
Allowed values: true or false.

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
