Onfleet

What this node is for

onfleet.com/api/v2. HTTP Basic with api_key as username and empty password (auth.basicKeyPosition=username). Driver/recipient PII, do not log.

How it works

The node calls https://onfleet.com/api/v2. The node signs in with HTTP basic authentication. The password stays on the node. Do not put it on the input. The default wait is 25 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. task_create sends POST /tasks. Required fields: destination. Body fields: destination, recipients, notes, completeAfter, completeBefore, pickupTask, merchant, executor, quantity, serviceTime, autoAssign, container, metadata. task_get sends GET /tasks/{taskId}. Required fields: taskId. task_update sends PUT /tasks/{taskId}. Required fields: taskId. Body fields: notes, completeAfter, completeBefore, pickupTask, quantity, serviceTime, metadata. destination_create sends POST /destinations. Required fields: address. Body fields: address, notes. worker_list sends GET /workers. Query fields: states, teams, phones.

trigger does not call the service over HTTP. It receives an inbound event. Start the workflow from a message event. The input port is not the HTTP request for that run.

Input port: input

This port is required. One official API operation. Secrets stay in configurationParameters.

operation

Official API verb. EXACT: task_create, task_get, task_update, destination_create, worker_list, trigger. Blank uses configurationParameters.operation. trigger (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port).
Text. Optional. Default: task_create.

taskId

Onfleet task id for task_get / task_update. Example: ~2JTzU1TqPqJ6k7a.
Text. Optional. Required for task_get, task_update.

states

worker_list filter. Comma-separated worker states: 0=off, 1=idle, 2=active. Example: 1,2.
Text. Optional. Used by worker_list.

teams

worker_list filter. Comma-separated team ids.
Text. Optional. Used by worker_list.

phones

worker_list filter. Comma-separated E.164 phones. Example: +15551234567.
Text. Optional. Used by worker_list.

destination

task_create destination: existing id string or Destination object. Official: {"address":{"unparsed":"543 Howard St, San Francisco, CA, USA"}}. Required for task_create.
Object. Optional. Required for task_create.

recipients

task_create recipients: zero or one recipient id or Recipient object. Example: [{"name":"Jane Doe","phone":"+15551234567"}].
List. Optional. Used by task_create.

notes

Task or destination notes. Max 10000 chars on tasks. Used by task_create, task_update, destination_create.
Text. Optional. Used by task_create, task_update, destination_create.

completeAfter

Earliest completion time, Unix ms. task_create / task_update. Example: 1735689600000.
Number. Optional. Used by task_create, task_update. Default: 0.

completeBefore

Latest completion time, Unix ms. task_create / task_update.
Number. Optional. Used by task_create, task_update. Default: 0.

pickupTask

Whether the task is a pickup. task_create / task_update. Example: false.
Boolean. Optional. Used by task_create, task_update. Default: false.

merchant

Organization id shown to the recipient (task_create).
Text. Optional. Used by task_create.

executor

Organization id that fulfills the task (task_create).
Text. Optional. Used by task_create.

quantity

Drop-off units for routing (task_create / task_update).
Number. Optional. Used by task_create, task_update. Default: 0.

serviceTime

Minutes on site for routing (task_create / task_update).
Number. Optional. Used by task_create, task_update. Default: 0.

autoAssign

Automatic assignment options for task_create. Do not send with container.
Object. Optional. Used by task_create.

container

Container to append the task to (task_create). Official: {"type":"WORKER","worker":""}.
Object. Optional. Used by task_create.

metadata

Task metadata array [{name, type, value}] for task_create / task_update.
List. Optional. Used by task_create, task_update.

address

destination_create address. Official: {"unparsed":"543 Howard St, San Francisco, CA, USA"} or {"number","street","city","state","postalCode","country"}.
Object. Optional. Required for destination_create.

Output port: output

This port is required. status=ok + data on 2xx. Inbound webhook events (:listen) emit normalized event data on output. Secrets never present. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted.

status

Exact ok on HTTP 2xx.
Text. Optional.

http_status

Provider HTTP status. Never includes secrets.
Number. Optional. Default: 0.

data

Parsed JSON body. May contain order PII, do not log values.
Object. Optional.

Settings

Operation

HTTP verb for this node. EXACT: task_create, task_get, task_update, destination_create, worker_list, trigger. Selecting trigger (:listen role) reveals webhook_key (the webhook key), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Stored as operation. Required. Choice. Default: task_create. Allowed values: task_create, task_get, task_update, destination_create, worker_list, trigger.

Api Key

Onfleet API key. HTTP Basic username with empty password (auth.basicKeyPosition=username). Never log. Customer owns the merchant account.
Stored as api_key. Required. Secret.

Timeout Seconds

Per-request HTTP timeout seconds (connect + read). <=0 uses api_spec defaultTimeout.
Stored as timeout_seconds. Optional. Number. Default: 25.

Webhook Key

Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Stored as webhook_key. Optional. Webhook key.

When the call fails

status=ok + data on 2xx. Inbound webhook events (:listen) emit normalized event data on output. Secrets never present. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
