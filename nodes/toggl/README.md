TOGGL

What this node is for

Official Toggl Track API v9. Basic auth: username is the API token, password is the
literal 'api_token'. time_entry_create requires created_with (client identifier) in the
JSON body. Official docs: https://engineering.toggl.com/docs/track/api/time_entries/.
OUTPUT is {status, http_status, data} or {error}. Secrets never appear on OUTPUT.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://api.track.toggl.com/api/v9. The call uses HTTP basic authentication.
The username is Api Token. The password is Api Token Password. On success the output has
status ok, the HTTP status, and data with the parsed body. Leave optional fields blank
when you are not using them. Keep credentials in the settings. A listen or trigger
operation does not call the vendor. The input port is not used. Set the webhook key. The
event starts a message event. A running time entry uses a negative duration, usually -1.
Create and start send created_with in the JSON body. The vendor tracking example shows
basic auth with an email and a password. This node sends the API token as the username
and the literal word api_token as the password.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

time_entry_create

POST https://api.track.toggl.com/api/v9/workspaces/{workspace_id}/time_entries. Requires
workspace_id. Path fields: workspace_id. Body fields: description, start, stop,
duration, project_id, created_with, billable, tags, tag_ids, and workspace_id.

time_entry_get

GET
https://api.track.toggl.com/api/v9/workspaces/{workspace_id}/time_entries/{time_entry_id}.
Requires workspace_id and time_entry_id. Path fields: workspace_id and time_entry_id.

time_entry_update

PUT
https://api.track.toggl.com/api/v9/workspaces/{workspace_id}/time_entries/{time_entry_id}.
Requires workspace_id and time_entry_id. Path fields: workspace_id and time_entry_id.
Body fields: description, start, stop, duration, project_id, created_with, billable,
tags, tag_ids, and workspace_id.

time_entry_delete

DELETE
https://api.track.toggl.com/api/v9/workspaces/{workspace_id}/time_entries/{time_entry_id}.
Requires workspace_id and time_entry_id. Path fields: workspace_id and time_entry_id.

time_entry_start

POST https://api.track.toggl.com/api/v9/workspaces/{workspace_id}/time_entries. Requires
workspace_id. Path fields: workspace_id. Body fields: description, start, stop,
duration, project_id, created_with, billable, tags, tag_ids, and workspace_id.

time_entry_stop

PATCH
https://api.track.toggl.com/api/v9/workspaces/{workspace_id}/time_entries/{time_entry_id}/stop.
Requires workspace_id and time_entry_id. Path fields: workspace_id and time_entry_id.

project_list

GET https://api.track.toggl.com/api/v9/workspaces/{workspace_id}/projects. Requires
workspace_id. Path fields: workspace_id.

client_list

GET https://api.track.toggl.com/api/v9/workspaces/{workspace_id}/clients. Requires
workspace_id. Path fields: workspace_id.

workspace_list

GET https://api.track.toggl.com/api/v9/workspaces. No input field is marked required.

listen

This choice does not call the vendor. It receives an inbound webhook and the workflow
starts from a message event. The input port is not used on that path. Set the webhook
key so the engine can route the call.

Input port: input

This port is required. Send one object. Do not put secrets on this port. One Toggl
official API call. Do not put secrets on this port. Example:
{"operation":"time_entry_create"}.

operation

Which official HTTP verb to run. Overrides instance operation when non-blank. Accepted
values: 'time_entry_create', 'time_entry_get', 'time_entry_update', 'time_entry_delete',
'time_entry_start', 'time_entry_stop', 'project_list', 'client_list', 'workspace_list',
'listen'. Example: 'time_entry_create'. Optional.
Allowed values: time_entry_create, time_entry_get, time_entry_update, time_entry_delete, time_entry_start, time_entry_stop, project_list, client_list, workspace_list, and listen.

workspace_id

Workspace id. Time_entry_create requires it in the JSON body. time_entry_create requires
it in the URL path. time_entry_get requires it in the URL path. time_entry_update
requires it in the JSON body. time_entry_update requires it in the URL path.
time_entry_delete requires it in the URL path. time_entry_start requires it in the JSON
body. time_entry_start requires it in the URL path. 3 more operations also use it.
Optional here. Required for time_entry_create, time_entry_get, time_entry_update,
time_entry_delete, and time_entry_start.
Allowed values: text.

description

Time entry description. create / start / update. Example: Design review. Optional.
Allowed values: text.

start

Start datetime ISO8601. create / start / update. Example: 2026-01-15T09:00:00Z. For
start, duration should be -1. Optional.
Allowed values: text.

duration

Duration in seconds. Negative (typically -1) means running. create / start. Example:
3600. Optional.
Allowed values: text.

project_id

Toggl project id. create / start / update. Example: 123456789. Optional.
Allowed values: text.

time_entry_id

Time entry id. Time_entry_get requires it in the URL path. time_entry_update requires it
in the URL path. time_entry_delete requires it in the URL path. time_entry_stop requires
it in the URL path. Optional here. Required for time_entry_get, time_entry_update,
time_entry_delete, and time_entry_stop.
Allowed values: text.

stop

Stop datetime ISO8601. time_entry_update. Example: 2026-01-15T10:00:00Z. Optional.
Allowed values: text.

created_with

Client name required by Toggl on create/start. Example: studioquack. Optional.
Allowed values: text.

billable

Billable flag. time_entry_create / start / update. Default false.
https://developers.track.toggl.com/docs/api/time_entries Optional.
Allowed values: true or false.

tags

Tag names. time_entry_create / start / update. Example: ["client-a"]. Optional.
Allowed values: a list.

tag_ids

Tag ids. time_entry_create / start / update. Example: [123,456]. Optional.
Allowed values: a list.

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
values: time_entry_create, time_entry_get, time_entry_update, time_entry_delete,
time_entry_start, time_entry_stop, project_list, client_list, workspace_list, listen.
Default: time_entry_create. Example: time_entry_create. Required.
Allowed values: time_entry_create, time_entry_get, time_entry_update, time_entry_delete, time_entry_start, time_entry_stop, project_list, client_list, workspace_list, and listen.
Default: time_entry_create.

Api Token Password

Provider credential for auth.type=basic (configKey api_token_password). REQUIRED secret,
StudioQuack secret binding only; never put this on INPUT. Never logged. Example:
'redacted-token'. Store this as a credential. Do not send it on the input.
Allowed values: a secret.

Api Token

Basic-auth username field (api_token). Toggl API token used as the Basic username.
Secret. Example: 'xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx'. Store this as a credential. Do not
send it on the input. Required.
Allowed values: a secret.

Workspace Id

Default workspace id. Example: '1234567'. Optional here. Required for time_entry_create,
time_entry_get, time_entry_update, time_entry_delete, and time_entry_start.
Allowed values: text.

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
