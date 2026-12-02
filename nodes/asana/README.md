Asana

What this node is for

Asana API 1.0 via the engine (nodes/asana/the operation list). Official Asana REST 1.0 (app.asana.com/api/1.0).

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting personal_access_token is sent as Authorization Bearer. The service address starts at https://app.asana.com/api/1.0. PAT or OAuth access token as bearer. OAuth app review for production distribution. Official docs: https://developers.asana.com/reference/rest-api-reference. Secrets never appear on OUTPUT.

The calls you can run

project_create
Project Create. Method POST. Path /projects. Body fields: data, name, notes, html_notes, color, privacy_setting, archived, due_on, and start_on. The body is sent as application/json.

project_get
Project Get. Method GET. Path /projects/{project_gid}. The call requires project_gid. Query fields: opt_fields.

project_list
Project List. Method GET. Path /projects. Query fields: limit, offset, and opt_fields.

project_update
Project Update. Method PUT. Path /projects/{project_gid}. The call requires project_gid. Body fields: data, name, notes, html_notes, color, privacy_setting, archived, due_on, and start_on. The body is sent as application/json.

project_delete
Project Delete. Method DELETE. Path /projects/{project_gid}. The call requires project_gid.

task_create
Task Create. Method POST. Path /tasks. Body fields: data, name, notes, html_notes, due_on, due_at, start_on, assignee, and completed. The body is sent as application/json.

task_get
Task Get. Method GET. Path /tasks/{task_gid}. The call requires task_gid. Query fields: opt_fields.

task_list
Task List. Method GET. Path /tasks. Query fields: project, assignee, limit, and offset.

task_search
Task Search. Method GET. Path /workspaces/{workspace_gid}/tasks/search. The call requires workspace_gid. Query fields: text, completed, and limit.

task_update
Task Update. Method PUT. Path /tasks/{task_gid}. The call requires task_gid. Body fields: data, name, notes, html_notes, due_on, due_at, start_on, assignee, and completed. The body is sent as application/json.

task_delete
Task Delete. Method DELETE. Path /tasks/{task_gid}. The call requires task_gid.

task_move
Task Move. Method POST. Path /tasks/{task_gid}/addProject. The call requires task_gid. Body fields: data, project, section, insert_before, and insert_after. The body is sent as application/json.

subtask_create
Subtask Create. Method POST. Path /tasks/{task_gid}/subtasks. The call requires task_gid. Body fields: data, name, notes, html_notes, due_on, due_at, start_on, assignee, and completed. The body is sent as application/json.

subtask_list
Subtask List. Method GET. Path /tasks/{task_gid}/subtasks. The call requires task_gid.

comment_add
Comment Add. Method POST. Path /tasks/{task_gid}/stories. The call requires task_gid. Body fields: data, text, and html_text. The body is sent as application/json.

comment_remove
Comment Remove. Method DELETE. Path /stories/{story_gid}. The call requires story_gid.

tag_add
Tag Add. Method POST. Path /tasks/{task_gid}/addTag. The call requires task_gid. Body fields: data and tag. The body is sent as application/json.

tag_remove
Tag Remove. Method POST. Path /tasks/{task_gid}/removeTag. The call requires task_gid. Body fields: data and tag. The body is sent as application/json.

project_add_task
Project Add Task. Method POST. Path /projects/{project_gid}/addTask. The call requires project_gid. Body fields: data, task, section, insert_before, and insert_after. The body is sent as application/json.

project_remove_task
Project Remove Task. Method POST. Path /projects/{project_gid}/removeTask. The call requires project_gid. Body fields: data and task. The body is sent as application/json.

user_get
User Get. Method GET. Path /users/{user_gid}. The call requires user_gid.

user_list
User List. Method GET. Path /users. Query fields: limit and offset.

listen
Listen (Incoming). This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. One Asana official API call. Delivered as the input. Set operation plus the path/query/body fields that operation lists in the operation list. Do not put secrets on this port. Example: {"operation":"project_create"}.

operation
Which official HTTP verb to run. Overrides instance operation when non-blank. Accepted values: 'project_create', 'project_get', 'project_list', 'project_update', 'project_delete', 'task_create', 'task_get', 'task_list', 'task_search', 'task_update', 'task_delete', 'task_move', 'subtask_create', 'subtask_list', 'comment_add', 'comment_remove', 'tag_add', 'tag_remove', 'project_add_task', 'project_remove_task', 'user_get', 'user_list', 'listen'. listen (incoming webhook) is configured on the node via webhook_key (the webhook key) for inbound webhooks (does not use the input port). Example: 'project_create'.
Optional.
Allowed values: project_create (Project Create), project_get (Project Get), project_list (Project List), project_update (Project Update), project_delete (Project Delete), task_create (Task Create), task_get (Task Get), task_list (Task List), task_search (Task Search), task_update (Task Update), task_delete (Task Delete), task_move (Task Move), subtask_create (Subtask Create), subtask_list (Subtask List), comment_add (Comment Add), comment_remove (Comment Remove), tag_add (Tag Add), tag_remove (Tag Remove), project_add_task (Project Add Task), project_remove_task (Project Remove Task), user_get (User Get), user_list (User List), or listen (Listen (Incoming)). Default is project_create.

data
Asana data envelope escape hatch for write ops. Purpose fields (name, notes, due_on, assignee, tag, text, …) merge into data via mapped fields and win on conflict. Custom/rare keys stay here. Example: {"custom_fields":{"123":"x"}}.
Optional. The form shows this for 11 operations, including project_create, project_update, or task_create.
Allowed values: an object. Default is an empty object.

name
Task or project name. Required by Asana on project_create / task_create / subtask_create unless supplied inside data. Nested as data.name. Example: Q4 launch.
Optional. The form shows this when the operation is project_create, project_update, task_create, task_update, or subtask_create.
Allowed values: any text. Leave it empty when you do not need it.

notes
Plain-text notes for project_create/update, task_create/update, subtask_create. Nested as data.notes. Example: Kickoff Friday.
Optional. The form shows this when the operation is project_create, project_update, task_create, task_update, or subtask_create.
Allowed values: any text. Leave it empty when you do not need it.

html_notes
HTML notes (Asana rich text) for project/task writes. Nested as data.html_notes. Example: Kickoff.
Optional. The form shows this when the operation is project_create, project_update, task_create, task_update, or subtask_create.
Allowed values: any text. Leave it empty when you do not need it.

due_on
Due date YYYY-MM-DD for project/task writes. Nested as data.due_on. Do not send with due_at on the same task. Example: 2026-12-01.
Optional. The form shows this when the operation is project_create, project_update, task_create, task_update, or subtask_create.
Allowed values: any text. Leave it empty when you do not need it.

due_at
Due date-time ISO-8601 UTC for task_create/update and subtask_create. Nested as data.due_at. Example: 2026-12-01T17:00:00.000Z.
Optional. The form shows this when the operation is task_create, task_update, or subtask_create.
Allowed values: any text. Leave it empty when you do not need it.

start_on
Start date YYYY-MM-DD for project/task writes. Nested as data.start_on. Example: 2026-11-01.
Optional. The form shows this when the operation is project_create, project_update, task_create, task_update, or subtask_create.
Allowed values: any text. Leave it empty when you do not need it.

color
Project color on project_create/update.  Nested as data.color. Example: dark-blue.
Optional. The form shows this when the operation is project_create or project_update.
Allowed values: dark-pink, dark-green, dark-blue, dark-red, dark-teal, dark-brown, dark-orange, dark-purple, dark-warm-gray, light-pink, light-green, light-blue, light-red, light-teal, light-brown, light-orange, light-purple, light-warm-gray, or none. Leave it empty when you do not need it.

privacy_setting
Project privacy on project_create/update.  Nested as data.privacy_setting. Example: private_to_team.
Optional. The form shows this when the operation is project_create or project_update.
Allowed values: public_to_workspace, private_to_team, or private. Leave it empty when you do not need it.

archived
Archive flag on project_update. Nested as data.archived. Example: false.
Optional. The form shows this when the operation is project_create or project_update.
Allowed values: yes or no. Default is no.

html_text
HTML comment body on comment_add. Nested as data.html_text. Use instead of text. Example: Looks good.
Optional. The form shows this when the operation is comment_add.
Allowed values: any text. Leave it empty when you do not need it.

tag
Tag GID for tag_add / tag_remove. Nested as data.tag. Example: 1234567890.
Optional. The form shows this when the operation is tag_add or tag_remove.
Allowed values: any text. Leave it empty when you do not need it.

section
Section GID on task_move and project_add_task. Nested as data.section. Example: 1234567890.
Optional. The form shows this when the operation is task_move or project_add_task.
Allowed values: any text. Leave it empty when you do not need it.

insert_before
Neighbor task GID on task_move / project_add_task. Nested as data.insert_before. Example: 1234567890.
Optional. The form shows this when the operation is task_move or project_add_task.
Allowed values: any text. Leave it empty when you do not need it.

insert_after
Neighbor task GID on task_move / project_add_task. Nested as data.insert_after. Example: 1234567890.
Optional. The form shows this when the operation is task_move or project_add_task.
Allowed values: any text. Leave it empty when you do not need it.

task
Task GID on project_add_task (required) and project_remove_task (required). Nested as data.task. Example: 1234567890.
Optional. The form shows this when the operation is project_add_task or project_remove_task.
Allowed values: any text. Leave it empty when you do not need it.

project_gid
Project GID path for project_get/update/delete and project_add_task/remove_task. Example: 1234567890.
Optional. The form shows this when the operation is project_get, project_update, project_delete, project_add_task, or project_remove_task.
Allowed values: any text. Leave it empty when you do not need it.

opt_fields
Comma-separated Asana opt_fields for project_get/list and task_get. Example: name,due_on,assignee.name.
Optional. The form shows this when the operation is project_get, project_list, or task_get.
Allowed values: any text. Leave it empty when you do not need it.

limit
Page size 1 to 100 for project_list, task_list, task_search, user_list. Example: 50.
Optional. The form shows this when the operation is project_list, task_list, task_search, or user_list.
Allowed values: a number. Default is 0.

offset
Pagination offset token from the previous list response (not a number). Example: eyJ0eXAiOiJKV1QifQ.
Optional. The form shows this when the operation is project_list, task_list, or user_list.
Allowed values: any text. Leave it empty when you do not need it.

task_gid
Task GID path for task_get/update/delete/move, subtask_, comment_add, tag_add/remove. Example: 1234567890.
Optional. The form shows this when the operation is task_get, task_update, task_delete, task_move, subtask_create, subtask_list, comment_add, tag_add, or tag_remove.
Allowed values: any text. Leave it empty when you do not need it.

project
Project GID. Query filter on task_list. Body data.project (required) on task_move (addProject). Example: 1234567890.
Optional. The form shows this when the operation is task_list or task_move.
Allowed values: any text. Leave it empty when you do not need it.

assignee
User GID, email, or me. Query filter on task_list. Body data.assignee on task_create/update and subtask_create. Example: me.
Optional. The form shows this when the operation is task_create, task_list, task_update, or subtask_create.
Allowed values: any text. Leave it empty when you do not need it.

workspace_gid
Workspace GID path for task_search. Example: 1234567890.
Optional. The form shows this when the operation is task_search.
Allowed values: any text. Leave it empty when you do not need it.

text
Search text for task_search (query). Comment body for comment_add (data.text). Example: kickoff notes.
Optional. The form shows this when the operation is task_search or comment_add.
Allowed values: any text. Leave it empty when you do not need it.

completed
Task completed flag for task_create/update and subtask_create (data.completed). Also query filter for task_search (true, false). Example: false.
Optional. The form shows this when the operation is task_create, task_search, task_update, or subtask_create.
Allowed values: yes or no. Default is no.

story_gid
Story/comment GID path for comment_remove. Example: 1234567890.
Optional. The form shows this when the operation is comment_remove.
Allowed values: any text. Leave it empty when you do not need it.

user_gid
User GID path for user_get. me is accepted. Example: me.
Optional. The form shows this when the operation is user_get.
Allowed values: any text. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. Handler result object. Success: status='ok', http_status, data (parsed JSON). Example: {"status":"ok","http_status":200,"data":{}}. Inbound webhook events () emit normalized event data on output. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Present on HTTP 2xx.  Example: 'ok'.
Optional.
Allowed values: ok. Leave it empty when you do not need it.

http_status
Provider HTTP status code. Example: 200.
Optional.
Allowed values: a number. Default is 0.

data
Parsed JSON body from the official API, or the raw string when not JSON. Example: {}.
Optional. The form shows this for 11 operations, including project_create, project_update, or task_create.
Allowed values: an object. Default is an empty object.

Settings

operation
Default official API call for this instance when input.operation is blank. Accepted values: project_create, project_get, project_list, project_update, project_delete, task_create, task_get, task_list, task_search, task_update, task_delete, task_move, subtask_create, subtask_list, comment_add, comment_remove, tag_add, tag_remove, project_add_task, project_remove_task, user_get, user_list, listen. Default: project_create. Selecting listen (incoming webhook) reveals webhook_key (the webhook key) and provider verification fields (webhook_secret), does not use the input port, and The incoming webhook is delivered to this node. Example: project_create.
Required.
Allowed values: project_create (Project Create), project_get (Project Get), project_list (Project List), project_update (Project Update), project_delete (Project Delete), task_create (Task Create), task_get (Task Get), task_list (Task List), task_search (Task Search), task_update (Task Update), task_delete (Task Delete), task_move (Task Move), subtask_create (Subtask Create), subtask_list (Subtask List), comment_add (Comment Add), comment_remove (Comment Remove), tag_add (Tag Add), tag_remove (Tag Remove), project_add_task (Project Add Task), project_remove_task (Project Remove Task), user_get (User Get), user_list (User List), or listen (Listen (Incoming)). Default is project_create.

Personal Access Token
Provider credential for auth.type=bearer (configKey personal_access_token). REQUIRED secret, StudioQuack secret binding only; never put this on INPUT. Never logged. Example: 'redacted-token'.
Required.
Allowed values: the secret value.

Due On
Due date YYYY-MM-DD for project/task writes. Nested as data.due_on. Do not send with due_at on the same task. Example: 2026-12-01.
Optional. The form shows this when the operation is project_create, project_update, task_create, task_update, or subtask_create.
Allowed values: any text. Leave it empty when you do not need it.

notes
Plain-text notes for project_create/update, task_create/update, subtask_create. Nested as data.notes. Example: Kickoff Friday.
Optional. The form shows this when the operation is project_create, project_update, task_create, task_update, or subtask_create.
Allowed values: any text. Leave it empty when you do not need it.

archived
Archive flag on project_update. Nested as data.archived. Example: false.
Optional. The form shows this when the operation is project_create or project_update.
Allowed values: yes or no. Leave it empty when you do not need it.

Start On
Start date YYYY-MM-DD for project/task writes. Nested as data.start_on. Example: 2026-11-01.
Optional. The form shows this when the operation is project_create, project_update, task_create, task_update, or subtask_create.
Allowed values: any text. Leave it empty when you do not need it.

name
Task or project name. Required by Asana on project_create / task_create / subtask_create unless supplied inside data. Nested as data.name. Example: Q4 launch.
Optional. The form shows this when the operation is project_create, project_update, task_create, task_update, or subtask_create.
Allowed values: any text. Leave it empty when you do not need it.

color
Project color on project_create/update.  Nested as data.color. Example: dark-blue.
Optional. The form shows this when the operation is project_create or project_update.
Allowed values: dark-pink, dark-green, dark-blue, dark-red, dark-teal, dark-brown, dark-orange, dark-purple, dark-warm-gray, light-pink, light-green, light-blue, light-red, light-teal, light-brown, light-orange, light-purple, light-warm-gray, or none. Leave it empty when you do not need it.

Privacy Setting
Project privacy on project_create/update.  Nested as data.privacy_setting. Example: private_to_team.
Optional. The form shows this when the operation is project_create or project_update.
Allowed values: public_to_workspace, private_to_team, or private. Leave it empty when you do not need it.

Html Notes
HTML notes (Asana rich text) for project/task writes. Nested as data.html_notes. Example: Kickoff.
Optional. The form shows this when the operation is project_create, project_update, task_create, task_update, or subtask_create.
Allowed values: any text. Leave it empty when you do not need it.

data
Asana data envelope escape hatch for write ops. Purpose fields (name, notes, due_on, assignee, tag, text, …) merge into data via mapped fields and win on conflict. Custom/rare keys stay here. Example: {"custom_fields":{"123":"x"}}.
Optional. The form shows this for 11 operations, including project_create, project_update, or task_create.
Allowed values: an object. Leave it empty when you do not need it.

Opt Fields
Comma-separated Asana opt_fields for project_get/list and task_get. Example: name,due_on,assignee.name.
Optional. The form shows this when the operation is project_get, project_list, or task_get.
Allowed values: any text. Leave it empty when you do not need it.

Project Gid
Project GID path for project_get/update/delete and project_add_task/remove_task. Example: 1234567890.
Optional. The form shows this when the operation is project_get, project_update, project_delete, project_add_task, or project_remove_task.
Allowed values: any text. Leave it empty when you do not need it.

limit
Page size 1 to 100 for project_list, task_list, task_search, user_list. Example: 50.
Optional. The form shows this when the operation is project_list, task_list, task_search, or user_list.
Allowed values: a number. Leave it empty when you do not need it.

offset
Pagination offset token from the previous list response (not a number). Example: eyJ0eXAiOiJKV1QifQ.
Optional. The form shows this when the operation is project_list, task_list, or user_list.
Allowed values: any text. Leave it empty when you do not need it.

assignee
User GID, email, or me. Query filter on task_list. Body data.assignee on task_create/update and subtask_create. Example: me.
Optional. The form shows this when the operation is task_create, task_list, task_update, or subtask_create.
Allowed values: any text. Leave it empty when you do not need it.

completed
Task completed flag for task_create/update and subtask_create (data.completed). Also query filter for task_search (true, false). Example: false.
Optional. The form shows this when the operation is task_create, task_search, task_update, or subtask_create.
Allowed values: yes or no. Leave it empty when you do not need it.

Due At
Due date-time ISO-8601 UTC for task_create/update and subtask_create. Nested as data.due_at. Example: 2026-12-01T17:00:00.000Z.
Optional. The form shows this when the operation is task_create, task_update, or subtask_create.
Allowed values: any text. Leave it empty when you do not need it.

Task Gid
Task GID path for task_get/update/delete/move, subtask_, comment_add, tag_add/remove. Example: 1234567890.
Optional. The form shows this when the operation is task_get, task_update, task_delete, task_move, subtask_create, subtask_list, comment_add, tag_add, or tag_remove.
Allowed values: any text. Leave it empty when you do not need it.

project
Project GID. Query filter on task_list. Body data.project (required) on task_move (addProject). Example: 1234567890.
Optional. The form shows this when the operation is task_list or task_move.
Allowed values: any text. Leave it empty when you do not need it.

text
Search text for task_search (query). Comment body for comment_add (data.text). Example: kickoff notes.
Optional. The form shows this when the operation is task_search or comment_add.
Allowed values: any text. Leave it empty when you do not need it.

section
Section GID on task_move and project_add_task. Nested as data.section. Example: 1234567890.
Optional. The form shows this when the operation is task_move or project_add_task.
Allowed values: any text. Leave it empty when you do not need it.

Insert Before
Neighbor task GID on task_move / project_add_task. Nested as data.insert_before. Example: 1234567890.
Optional. The form shows this when the operation is task_move or project_add_task.
Allowed values: any text. Leave it empty when you do not need it.

Insert After
Neighbor task GID on task_move / project_add_task. Nested as data.insert_after. Example: 1234567890.
Optional. The form shows this when the operation is task_move or project_add_task.
Allowed values: any text. Leave it empty when you do not need it.

Html Text
HTML comment body on comment_add. Nested as data.html_text. Use instead of text. Example: Looks good.
Optional. The form shows this when the operation is comment_add.
Allowed values: any text. Leave it empty when you do not need it.

Story Gid
Story/comment GID path for comment_remove. Example: 1234567890.
Optional. The form shows this when the operation is comment_remove.
Allowed values: any text. Leave it empty when you do not need it.

tag
Tag GID for tag_add / tag_remove. Nested as data.tag. Example: 1234567890.
Optional. The form shows this when the operation is tag_add or tag_remove.
Allowed values: any text. Leave it empty when you do not need it.

task
Task GID on project_add_task (required) and project_remove_task (required). Nested as data.task. Example: 1234567890.
Optional. The form shows this when the operation is project_add_task or project_remove_task.
Allowed values: any text. Leave it empty when you do not need it.

User Gid
User GID path for user_get. me is accepted. Example: me.
Optional. The form shows this when the operation is user_get.
Allowed values: any text. Leave it empty when you do not need it.

Timeout (seconds)
Connect+read timeout for the official HTTPS call. Positive integer. Blank/0/negative to 25. Example: 25.
Optional.
Allowed values: a number. Default is 25.

workspace_gid
Default workspace GID for task_search when INPUT workspace_gid is empty.
Optional. The form shows this when the operation is task_search.
Allowed values: any text. Leave it empty when you do not need it.

Webhook Key
Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional. The form shows this when the operation is listen.
Allowed values: a webhook key for this node. Leave it empty when you do not need it.

Asana Webhook Secret
Secret received in X-Hook-Secret during handshake, used for constant-time X-Hook-Signature HMAC-SHA256 verification. Never logged.
Optional. The form shows this when the operation is listen.
Allowed values: the secret value. Leave it empty when you do not need it.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
