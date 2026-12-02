ONFLEET

What this node is for

This node is for Onfleet. Onfleet REST v2, tasks, destinations, workers.
onfleet.com/api/v2.
HTTP Basic with api_key as username and empty password (auth.basicKeyPosition=username).
Driver/recipient PII, do not log.
Docs: https://docs.onfleet.com/reference/authentication.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting api_key is sent as HTTP Basic, with the key as the username and an empty password.
The base address is https://onfleet.com/api/v2.
Choosing trigger waits for an incoming webhook and does not use the input port. This node does not check a webhook signature. The vendor first sends a check request, and the node answers with that check value as plain text.

Operations

task_create
POST https://onfleet.com/api/v2/tasks
Required fields: destination.
Body fields: destination, recipients, notes, completeAfter, completeBefore, pickupTask, merchant, executor, quantity, serviceTime, autoAssign, container, metadata.

task_get
GET https://onfleet.com/api/v2/tasks/{taskId}
Required fields: taskId.

task_update
PUT https://onfleet.com/api/v2/tasks/{taskId}
Required fields: taskId.
Body fields: notes, completeAfter, completeBefore, pickupTask, quantity, serviceTime, metadata.

destination_create
POST https://onfleet.com/api/v2/destinations
Required fields: address.
Body fields: address, notes.

worker_list
GET https://onfleet.com/api/v2/workers
Required fields: none.
Query fields: states, teams, phones.

trigger
This operation waits for an incoming webhook. It does not call the vendor when the workflow reaches the node.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
One official API operation.

operation
Optional. Text. Official API verb.
Allowed values: task_create (Task Create), task_get (Task Get), task_update (Task Update), destination_create (Destination Create), worker_list (Worker List), or trigger (Trigger (Incoming)).

taskId
Optional. Text. Onfleet task id for task_get / task_update. Example: ~2JTzU1TqPqJ6k7a.
Allowed values: text. Leave it empty to omit it.
Required when the operation is task_get or task_update.

states
Optional. Text. worker_list filter. Comma-separated worker states: 0=off, 1=idle, 2=active. Example: 1,2.
Allowed values: text. Leave it empty to omit it.
Also sent on worker_list as query.

teams
Optional. Text. worker_list filter. Comma-separated team ids.
Allowed values: text. Leave it empty to omit it.
Also sent on worker_list as query.

phones
Optional. Text. worker_list filter. Comma-separated E.164 phones. Example: +15551234567.
Allowed values: text. Leave it empty to omit it.
Also sent on worker_list as query.

destination
Optional. An object. task_create destination: existing id string or Destination object. Official: {"address":{"unparsed":"543 Howard St, San Francisco, CA, USA"}}. Required for task_create.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Required when the operation is task_create.

recipients
Optional. A list. task_create recipients: zero or one recipient id or Recipient object. Example: [{"name":"Jane Doe","phone":"+15551234567"}].
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Also sent on task_create as body.

notes
Optional. Text. Task or destination notes. Max 10000 chars on tasks. Used by task_create, task_update, destination_create.
Allowed values: text. Leave it empty to omit it.
Also sent on task_create as body, task_update as body, destination_create as body.

completeAfter
Optional. A number. Earliest completion time, Unix ms. task_create / task_update. Example: 1735689600000.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on task_create as body, task_update as body.

completeBefore
Optional. A number. Latest completion time, Unix ms. task_create / task_update.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on task_create as body, task_update as body.

pickupTask
Optional. Yes or no. Whether the task is a pickup. task_create / task_update. Example: false.
Allowed values: yes or no.
Stored default: no.
Also sent on task_create as body, task_update as body.

merchant
Optional. Text. Organization id shown to the recipient (task_create).
Allowed values: text. Leave it empty to omit it.
Also sent on task_create as body.

executor
Optional. Text. Organization id that fulfills the task (task_create).
Allowed values: text. Leave it empty to omit it.
Also sent on task_create as body.

quantity
Optional. A number. Drop-off units for routing (task_create / task_update).
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on task_create as body, task_update as body.

serviceTime
Optional. A number. Minutes on site for routing (task_create / task_update).
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on task_create as body, task_update as body.

autoAssign
Optional. An object. Automatic assignment options for task_create. Do not send with container.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on task_create as body.

container
Optional. An object. Container to append the task to (task_create). Official: {"type":"WORKER","worker":"the id"}.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on task_create as body.

metadata
Optional. A list. Task metadata array [{name, type, value}] for task_create / task_update.
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Also sent on task_create as body, task_update as body.

address
Optional. An object. destination_create address. Official: {"unparsed":"543 Howard St, San Francisco, CA, USA"} or {"number","street","city","state","postalCode","country"}.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Required when the operation is destination_create.

Output port: output

This port is required. You receive one object when the call succeeds.
status=ok + data on 2xx.
Inbound webhook events (:listen) emit normalized event data on output.

status
Returned when the call succeeds. Text. The node passes this value through.
Allowed values: text.

http_status
Returned when the call succeeds. A number. Provider HTTP status. Never includes secrets.
Allowed values: a number.

data
Returned when the call succeeds. An object. Parsed JSON body. May contain order PII, do not log values.
Allowed values: an object.

Settings

Operation
Required. A choice. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values: task_create (Task Create), task_get (Task Get), task_update (Task Update), destination_create (Destination Create), worker_list (Worker List), or trigger (Trigger (Incoming)).
Default: task_create.
Choosing trigger waits for an incoming webhook and does not use the input port.

Api Key
Required. Secret text. Onfleet API key. HTTP Basic username with empty password (auth.basicKeyPosition=username). Never log. Customer owns the merchant account.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Timeout Seconds
Optional. A number. Per-request HTTP timeout seconds (connect + read).
Allowed values: a number.
Default: 25.

Webhook Key
Optional. A webhook key. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values: a webhook key from this environment.
Default: empty.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
