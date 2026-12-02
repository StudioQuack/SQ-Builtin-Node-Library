HIVE

What this node is for

This node creates and updates Hive actions, projects, and messages. Inbound webhooks: selecting the :listen operation (listen) via webhook_key (the webhook key) hides the input port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

The node calls https://app.hive.com/api/v2. The access token in settings is sent as a Bearer authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port. Listen operations do not call the provider. An incoming webhook starts the workflow, and the event is on the output port.

action_create
Sends POST https://app.hive.com/api/v2/actions. No input field is required beyond the settings.

action_get
Sends GET https://app.hive.com/api/v2/actions/{action_id}. You must send action_id.

action_list
Sends GET https://app.hive.com/api/v2/actions. No input field is required beyond the settings.

action_update
Sends PUT https://app.hive.com/api/v2/actions/{action_id}. You must send action_id.

action_delete
Sends DELETE https://app.hive.com/api/v2/actions/{action_id}. You must send action_id.

project_create
Sends POST https://app.hive.com/api/v2/projects. No input field is required beyond the settings.

project_get
Sends GET https://app.hive.com/api/v2/projects/{project_id}. You must send project_id.

project_list
Sends GET https://app.hive.com/api/v2/projects. No input field is required beyond the settings.

project_delete
Sends DELETE https://app.hive.com/api/v2/projects/{project_id}. You must send project_id.

message_create
Sends POST https://app.hive.com/api/v2/messages. No input field is required beyond the settings.

listen
Incoming webhook. The node does not call the provider. Set the webhook key and the provider secret in settings. The event arrives on the output port.

Input port: input

This port is required. Send one object. One Hive official API call. Delivered as the input. Set operation plus the path/query/body fields that operation lists in the operation list. Do not put secrets on this port. Example: {"operation":"action_create"}.

operation
Which official HTTP verb to run. Overrides instance operation when non-blank. EXACT accepted values: 'action_create', 'action_get', 'action_list', 'action_update', 'action_delete', 'project_create', 'project_get', 'project_list', 'project_delete', 'message_create', 'listen'. listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (hides the input port). Example: 'action_create'.
Optional. Text.
Allowed values: action_create (Action Create), action_get (Action Get), action_list (Action List), action_update (Action Update), action_delete (Action Delete), project_create (Project Create), project_get (Project Get), project_list (Project List), project_delete (Project Delete), message_create (Message Create), or listen (Listen (Incoming)).

title
The title. The node sends it in the JSON body for action_create or action_update. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

workspace
The node sends it in the JSON body for action_create, project_create, or message_create, and in the query string for action_list or project_list. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

projectId
The node sends it in the JSON body for action_create or action_update, and in the query string for action_list. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

assignees
The node sends it in the JSON body for action_create or action_update. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

action_id
The node sends it in the URL path for action_get, action_update, or action_delete. Leave it blank to omit it.
Optional. Text. Required when you run action_get, action_update, or action_delete.
Allowed values: Text this field accepts. Leave it empty to omit it.

first
The node sends it in the query string for action_list or project_list. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

after
The newer-page cursor, or the start of a time window, as the field description says. The node sends it in the query string for action_list or project_list. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

status
The node sends it in the JSON body for action_update. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

name
The name of this record. The node sends it in the JSON body for project_create. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

members
The node sends it in the JSON body for project_create. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

project_id
The node sends it in the URL path for project_get or project_delete. Leave it blank to omit it.
Optional. Text. Required when you run project_get or project_delete.
Allowed values: Text this field accepts. Leave it empty to omit it.

body
The node sends it in the JSON body for message_create. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

containerId
The node sends it in the JSON body for message_create. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

description
action_create / action_update description (HTML/text).
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

deadline
action_create / action_update deadline ISO-8601. Example: 2026-12-01T17:00:00.000Z.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

labels
action_create labels (label ids).
Optional. List.
Allowed values: A list. Leave it empty to omit it.

priority
action_create / action_update priority. EXACT: low or medium or high or urgent.
Optional. Text.
Allowed values: low or medium or high or urgent.

mentions
message_create mentions (user ids).
Optional. List.
Allowed values: A list. Leave it empty to omit it.

user_id
Hive user_id query param required on every request. Example: '5f8a...'.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Handler result object. Success: status='ok', http_status, data (parsed JSON). Example: {"status":"ok","http_status":200,"data":{}}. Inbound webhook events (:listen) emit normalized event data on output. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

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
Default official API call for this instance when input.operation is blank. EXACT accepted values: action_create, action_get, action_list, action_update, action_delete, project_create, project_get, project_list, project_delete, message_create, listen. Default: action_create. Selecting listen (:listen role) reveals webhook_key (the webhook key), hides the input port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event. Example: action_create.
Required. Choice. Default is action_create.
Allowed values: action_create (Action Create), action_get (Action Get), action_list (Action List), action_update (Action Update), action_delete (Action Delete), project_create (Project Create), project_get (Project Get), project_list (Project List), project_delete (Project Delete), message_create (Message Create), or listen (Listen (Incoming)).

Api Key
Provider credential for auth.type=bearer (configKey api_key). REQUIRED secret, StudioQuack secret binding only; never put this on input. Never logged. Example: 'redacted-token'.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

User Id
Hive user_id query param sent on every request. REQUIRED. Example: '5f8a1b2c3d4e5f6a7b8c9d0e'.
Required. Text.
Allowed values: Text this field accepts.

Timeout (seconds)
Stored as timeout_seconds. Connect+read timeout for the official HTTPS call. Positive integer. Blank/0/negative then 25. Example: 25.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

Webhook Key
Stored as webhook_key. Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional. Webhook key.
Allowed values: The webhook key issued for this node.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
