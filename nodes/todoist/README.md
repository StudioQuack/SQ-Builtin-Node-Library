TODOIST

What this node is for

Todoist REST API v1 at https://api.todoist.com/api/v1.
https://developer.todoist.com/rest/v2/. create requires content; due via due_string or
due_date/due_datetime. Bearer api_token. Never log api_token.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://api.todoist.com/api/v1. The Api Token setting is sent as an
Authorization Bearer token. On success the output has status ok, the HTTP status, and
data with the parsed body. Leave optional fields blank when you are not using them. Keep
credentials in the settings. This node calls Todoist API v1 at
https://api.todoist.com/api/v1. A new task needs content. Use due_string, or due_date,
or due_datetime. Do not send those due forms together.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

create

POST https://api.todoist.com/api/v1/tasks. Requires content. Body fields: content,
description, project_id, section_id, parent_id, order, labels, priority, assignee_id,
due_string, due_date, due_datetime, due_lang, duration, and duration_unit.

get

GET https://api.todoist.com/api/v1/tasks/{id}. Requires id. Path fields: id.

list

GET https://api.todoist.com/api/v1/tasks. No input field is marked required. Query
fields: project_id, section_id, parent_id, lang, cursor, and limit.

update

POST https://api.todoist.com/api/v1/tasks/{id}. Requires id. Path fields: id. Body
fields: content, description, labels, priority, assignee_id, due_string, due_date,
due_datetime, due_lang, duration, and duration_unit.

close

POST https://api.todoist.com/api/v1/tasks/{id}/close. Requires id. Path fields: id.

reopen

POST https://api.todoist.com/api/v1/tasks/{id}/reopen. Requires id. Path fields: id.

delete

DELETE https://api.todoist.com/api/v1/tasks/{id}. Requires id. Path fields: id.

Input port: input

This port is required. Send one object. Do not put secrets on this port. One Todoist
official API call. Do not put secrets on this port. Example: {"operation":"create"}.

operation

Which official HTTP verb to run. Overrides instance operation when non-blank. Accepted
values: 'create', 'get', 'list', 'update', 'close', 'reopen', 'delete'.
listen/trigger/webhook_listen never open a socket, they return an error telling you to
use a workflow message event. Example: 'create'. Optional.
Allowed values: create, get, list, update, close, reopen, and delete.

content

Task text. Required on create. Used on update. Example: Buy milk. Optional here.
Required for create.
Allowed values: text.

project_id

Project id on create and list. Optional.
Allowed values: text.

due_string

Human due string on create / update. Example: tomorrow at 16:00. Mutually exclusive with
due_date/due_datetime. Optional.
Allowed values: text.

priority

Priority 1 to 4 (4 is urgent) on create / update. Default 1. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

description

Task description (markdown) on create / update. Optional.
Allowed values: text.

id

Id. Get requires it in the URL path. update requires it in the URL path. close requires
it in the URL path. reopen requires it in the URL path. delete requires it in the URL
path. Optional here. Required for get, update, close, reopen, and delete.
Allowed values: text.

section_id

Section id on create and list. Optional.
Allowed values: text.

parent_id

Parent task id on create (subtask). Optional.
Allowed values: text.

order

Task order among siblings on create. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

labels

Label names on create / update. Example: ["work","today"]. Optional.
Allowed values: a list.

assignee_id

Responsible user id on create / update (shared projects). Optional.
Allowed values: text.

due_date

Due date YYYY-MM-DD on create / update. Example: 2026-11-01. Optional.
Allowed values: text.

due_datetime

Due RFC3339 datetime on create / update. Optional.
Allowed values: text.

due_lang

Language hint for due_string, e.g. en. Optional.
Allowed values: text.

duration

Duration amount on create / update. Requires duration_unit. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

duration_unit

Duration unit on create / update. minute or day. Optional.
Allowed values: Duration and day.

lang

list query lang for filter language. Optional.
Allowed values: text.

Output port: output

The node returns one object on this port. node result object. Success: status='ok',
http_status, data (parsed JSON). Example: {"status":"ok","http_status":200,"data":{}}.
Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED,
RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets are redacted.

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
values: create, get, list, update, close, reopen, delete. Default: create. Example:
create. Required.
Allowed values: create, get, list, update, close, reopen, and delete.
Default: create.

Api Token

Provider credential for auth.type=bearer (configKey api_token). REQUIRED secret,
StudioQuack secret binding only; never put this on INPUT. Never logged. Example:
'redacted-token'. Store this as a credential. Do not send it on the input.
Allowed values: a secret.

Timeout (seconds)

Connect+read timeout for the official HTTPS call. Positive integer. Blank/0/negative →
25. Example: 25. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. node result object.
Success: status='ok', http_status, data (parsed JSON). Example:
{"status":"ok","http_status":200,"data":{}}. Errors raise a workflow error for the error
boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code,
REQUEST_FAILED); secrets are redacted.
