BASECAMP

What this node is for

extraHeaders send required User-Agent: {user_agent} (app name + contact). Official docs: https://github.com/basecamp/bc3-api.

How it works

Use it for Basecamp 3 API. Calls go to https://3.basecampapi.com. The node sends an Authorization Bearer header using the access_token setting. Store that value as a secret. It is never logged. Pick an operation, then send the fields that operation needs. listen does not call the service. It waits for a workflow message on a message start, catch, or boundary event. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

project_list
GET /{account_id}/projects.json. Requires account_id.

project_get
GET /{account_id}/projects/{project_id}.json. Requires account_id and project_id.

todo_create
POST /{account_id}/buckets/{project_id}/todolists/{todolist_id}/todos.json. Requires account_id, project_id, and todolist_id. Also sends content and due_on.

todo_get
GET /{account_id}/buckets/{project_id}/todos/{todo_id}.json. Requires account_id, project_id, and todo_id.

todo_complete
POST /{account_id}/buckets/{project_id}/todos/{todo_id}/completion.json. Requires account_id, project_id, and todo_id.

todo_list_create
POST /{account_id}/buckets/{project_id}/todosets/{todoset_id}/todolists.json. Requires account_id, project_id, and todoset_id. Also sends name and description.

message_create
POST /{account_id}/buckets/{project_id}/message_boards/{message_board_id}/messages.json. Requires account_id, project_id, and message_board_id. Also sends subject and content.

document_create
POST /{account_id}/buckets/{project_id}/vaults/{vault_id}/documents.json. Requires account_id, project_id, and vault_id. Also sends title and content.

comment_create
POST /{account_id}/buckets/{project_id}/recordings/{recording_id}/comments.json. Requires account_id, project_id, and recording_id. Also sends content.

person_list
GET /{account_id}/people.json. Requires account_id.

campfire_line
POST /{account_id}/chats/{chat_id}/lines.json. Requires account_id and chat_id. Also sends content.

schedule_entry
POST /{account_id}/buckets/{project_id}/schedules/{schedule_id}/entries.json. Requires account_id, project_id, and schedule_id. Also sends summary, starts_at, and ends_at.

listen
This does not call the service. It waits for a workflow message. Use a message start event, a message catch event, or a message boundary event.

Input port: input

This port is required. Send one object. One Basecamp official API call. Do not put secrets on this port.

operation
Which official HTTP verb to run. Overrides instance operation when non-blank. EXACT accepted values: 'project_list', 'project_get', 'todo_create', 'todo_get', 'todo_complete', 'todo_list_create', 'message_create', 'document_create', 'comment_create', 'person_list', 'campfire_line', 'schedule_entry', 'listen'.
Optional.
Allowed values: project_list, project_get, todo_create, todo_get, todo_complete, todo_list_create, message_create, document_create, comment_create, person_list, campfire_line, schedule_entry, listen.

account_id
Basecamp account id path (from /my/profile.json). Example: 1234567.
Optional on the form. Required for project_list, project_get, todo_create, todo_get, todo_complete, todo_list_create, and 6 more.
Allowed values: text.

project_id
Project id path for every project-scoped op.
Optional on the form. Required for project_get, todo_create, todo_get, todo_complete, todo_list_create, message_create, and 3 more.
Allowed values: text.

vault_id
Vault id path for document_create (POST …/vaults/{vault_id}/documents.json). Example: 789.
Optional on the form. Required for document_create.
Allowed values: text.

message_board_id
Message board id path for message_create (POST …/message_boards/{message_board_id}/messages.json). Example: 456.
Optional on the form. Required for message_create.
Allowed values: text.

todoset_id
Todoset id path for todo_list_create (POST …/todosets/{todoset_id}/todolists.json). Example: 123.
Optional on the form. Required for todo_list_create.
Allowed values: text.

todolist_id
Todolist id path for todo_create.
Optional on the form. Required for todo_create.
Allowed values: text.

content
Todo title (todo_create), HTML body (message_create / document_create / comment_create), or campfire line (campfire_line). Example: Ship the invoice.
Optional.
Also sent on todo_create, message_create, document_create, comment_create, and campfire_line.
Allowed values: text.

due_on
Todo due date YYYY-MM-DD for todo_create. Example: 2026-12-01.
Optional.
Also sent on todo_create.
Allowed values: text.

todo_id
Request field for operations that declare todo_id as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional on the form. Required for todo_get and todo_complete.
Allowed values: text.

name
Todolist or schedule name when that op uses it.
Optional.
Also sent on todo_list_create.
Allowed values: text.

description
Todolist description.
Optional.
Also sent on todo_list_create.
Allowed values: text.

subject
Message subject for message_create. Example: Standup notes.
Optional.
Also sent on message_create.
Allowed values: text.

title
Document title for document_create. Example: Runbook.
Optional.
Also sent on document_create.
Allowed values: text.

recording_id
Request field for operations that declare recording_id as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional on the form. Required for comment_create.
Allowed values: text.

chat_id
Request field for operations that declare chat_id as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional on the form. Required for campfire_line.
Allowed values: text.

schedule_id
Request field for operations that declare schedule_id as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional on the form. Required for schedule_entry.
Allowed values: text.

summary
Schedule entry summary.
Optional.
Also sent on schedule_entry.
Allowed values: text.

starts_at
Schedule entry start ISO-8601.
Optional.
Also sent on schedule_entry.
Allowed values: text.

ends_at
Schedule entry end ISO-8601.
Optional.
Also sent on schedule_entry.
Allowed values: text.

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
Default official API call for this instance when input.operation is blank. EXACT accepted values: project_list, project_get, todo_create, todo_get, todo_complete, todo_list_create, message_create, document_create, comment_create, person_list, campfire_line, schedule_entry, listen. Default: project_list.
Required.
Default: project_list.
Allowed values: project_list:Project List, project_get:Project Get, todo_create:Todo Create, todo_get:Todo Get, todo_complete:Todo Complete, todo_list_create:Todo List Create, message_create:Message Create, document_create:Document Create, comment_create:Comment Create, person_list:Person List, campfire_line:Campfire Line, schedule_entry:Schedule Entry, listen:Listen (Incoming):listen.

Access Token
Provider credential for auth.type=bearer (configKey access_token). REQUIRED secret. StudioQuack secret binding only; never put this on INPUT.
Required.
Allowed values: a secret value. It is never logged.

Account Id
Default Basecamp account id when INPUT account_id is empty. From GET /my/profile.json.
Optional.
Allowed values: text.

User Agent
Required BC3 User-Agent: application name plus a contact URL or email. Missing this header returns HTTP 400. Example: 'StudioQuack (ops@example.com)'.
Required.
Allowed values: text.

Todoset Id
Todoset id path for todo_list_create (POST …/todosets/{todoset_id}/todolists.json). Example: 123.
Optional.
Allowed values: text.

Message Board Id
Message board id path for message_create (POST …/message_boards/{message_board_id}/messages.json). Example: 456.
Optional.
Allowed values: text.

Vault Id
Vault id path for document_create (POST …/vaults/{vault_id}/documents.json). Example: 789.
Optional.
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
