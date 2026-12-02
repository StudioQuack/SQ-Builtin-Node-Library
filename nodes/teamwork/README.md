Teamwork

What this node is for

Teamwork Projects API v3. Project_create / task_create / person_add nest official project / task / person objects. Bearer api_token. Never log api_token. Inbound webhooks: selecting the :listen operation (listen) via webhook_key (the webhook key) blocks the canvas INPUT port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://{site_host}/projects/api/v3. The node sends the api_token setting as a bearer token in the Authorization header.

Teamwork documents API v3 under /projects/api/v3 on your site host, with a bearer token. Creating a project or a task sends a nested object.

Operations

project_create

Sends POST to /projects.json. Body fields: project, name, description. Body format: application/json.

person_add

Sends POST to /people.json. Body fields: person, firstName, lastName, email. Body format: application/json.

task_create

Sends POST to /tasklists/{tasklist_id}/tasks.json. Required input: tasklist_id. Body fields: task, name, description, dueAt, startAt. Body format: application/json.

task_complete

Sends PATCH to /tasks/{task_id}.json. Required input: task_id. Body fields: task, name, description, dueAt, startAt. Body format: application/json.

subtask_create

Sends POST to /tasks/{task_id}/subtasks.json. Required input: task_id. Body fields: todo-item, content, description.

milestone_create

Sends POST to /projects/{project_id}/milestones.json. Required input: project_id. Body fields: milestone.

company_create

Sends POST to /companies.json. Body fields: company.

calendar_event_create

Sends POST to /calendarevents.json. Body fields: event.

link_create

Sends POST to /projects/{project_id}/links.json. Required input: project_id. Body fields: link.

listen

This operation does not send an HTTP request. An inbound message starts the workflow, and the input port is not used for that call.

Input port: input

This port is required. Send one object. One Teamwork official API call. Delivered as the input object. Set operation plus the path/query/body fields that operation lists in the operation list. Do not put secrets on this port. Example: {"operation":"project_create"}.

operation
Which official HTTP verb to run. Overrides instance operation when non-blank. listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port). Example: 'project_create'.
Optional.
Allowed values: text.

project
Project envelope escape hatch for project_create. Purpose fields name/description merge as project. via bodyMap.
Optional.
Allowed values: an object.

person
Person envelope escape hatch for person_add. Purpose fields firstName/lastName/email merge as person. via bodyMap.
Optional.
Allowed values: an object.

project_id
Request field for operations that declare project_id as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Allowed values: text.

tasklist_id
Task list id for task_create (POST /tasklists/{tasklist_id}/tasks.json). Required for that op. Example: '2859633'.
Optional.
Allowed values: text.

todo-item
v1 todo-item envelope escape hatch for subtask_create. Purpose fields content/description merge as todo-item. via bodyMap.
Optional.
Allowed values: an object.

task
Task envelope escape hatch for task_create / task_complete. Purpose fields name/description/dueAt/startAt merge as task. via bodyMap.
Optional.
Allowed values: an object.

task_id
Request field for operations that declare task_id as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Allowed values: text.

milestone
Official milestone wrapper for milestone_create. Keys: title, deadline (YYYYMMDD).
Optional.
Allowed values: an object.

company
Official company wrapper for company_create. Keys: name (required).
Optional.
Allowed values: an object.

event
Official event wrapper for calendar_event_create. Keys: title, start, end.
Optional.
Allowed values: an object.

link
Official link wrapper for link_create. Keys: name, code (URL).
Optional.
Allowed values: an object.

name
Project name on project_create (project.name) or task name on task_create/complete (task.name). Example: Website redesign.
Optional.
Allowed values: text.

description
Description on project_create (project.description), task_create/complete (task.description), or subtask_create (todo-item.description). Example: Kickoff Friday.
Optional.
Allowed values: text.

firstName
Person first name on person_add. Nested as person.firstName (Teamwork v3). Example: Ada.
Optional.
Allowed values: text.

lastName
Person last name on person_add. Nested as person.lastName. Example: Lovelace.
Optional.
Allowed values: text.

email
Person email on person_add. Nested as person.email. Example: ada@example.com.
Optional.
Allowed values: text.

dueAt
Task due date YYYY-MM-DD on task_create/complete. Nested as task.dueAt. Example: 2026-12-01.
Optional.
Allowed values: text.

startAt
Task start date YYYY-MM-DD on task_create/complete. Nested as task.startAt. Example: 2026-11-01.
Optional.
Allowed values: text.

content
Subtask title on subtask_create (v1 todo-item.content). Example: Write copy.
Optional.
Allowed values: text.

Output port: output

You receive one object on this port when the node finishes. result object. Success: status='ok', http_status, data (parsed JSON). Example: {"status":"ok","http_status":200,"data":{}}. Inbound webhook events (:listen) emit normalized event data on output. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
Present on HTTP 2xx. Example: 'ok'.
Optional.
Allowed values: ok.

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
Default official API call for this instance when input.operation is blank. Default: project_create. Selecting listen (:listen role) reveals webhook_key (the webhook key), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event. Example: project_create.
Required.
Default: project_create.
Allowed values: project_create:Project Create, person_add:Person Add, task_create:Task Create, task_complete:Task Complete, subtask_create:Subtask Create, milestone_create:Milestone Create, company_create:Company Create, calendar_event_create:Calendar Event Create, link_create:Link Create, or listen:Listen (Incoming):listen.

Api Token
Provider credential for auth.type=bearer (configKey api_token). REQUIRED secret. StudioQuack secret binding only; never put this on INPUT. Never logged. Example: 'redacted-token'.
Required.
Allowed values: a secret. Do not put this value on the input port.

Site Host
Teamwork site hostname only (no scheme). Interpolated as Example: 'acme.teamwork.com'.
Required.
Allowed values: text.

Timeout (seconds)
Connect+read timeout for the official HTTPS call. Positive integer. Blank/0/negative becomes 25. Example: 25.
Optional.
Default: 25.
Allowed values: a number.

Webhook Key
Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional.
Allowed values: a webhook key for this environment.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
