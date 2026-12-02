JENKINS

What this node is for

This node builds a Jenkins job, reads the queue, copies or creates a job, and can quiet down or restart the controller. The user and API token are sent as basic authentication. job_create posts config.xml as application/xml; job_build takes token/delay query params. Inbound webhooks: selecting the :listen operation (listen) via webhook_key (the webhook key) + provider signing/verification config (webhook_secret, webhook_header_name) hides the input port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

The node calls the address in settings. The address shape is {jenkins_url}. The username and secret in settings are sent as basic authentication. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port. Listen operations do not call the provider. An incoming webhook starts the workflow, and the event is on the output port.

job_build
Sends POST {jenkins_url}/job/{jobPath}/build. You must send jobPath.

job_build_wait
Sends POST {jenkins_url}/job/{jobPath}/build. You must send jobPath.

job_get
Sends GET {jenkins_url}/job/{jobPath}/api/json. You must send jobPath.

job_copy
Sends POST {jenkins_url}/createItem. You must send name and from.

job_create
Sends POST {jenkins_url}/createItem. You must send name and configXml.

build_list
Sends GET {jenkins_url}/job/{jobPath}/api/json. You must send jobPath.

queue_get
Sends GET {jenkins_url}/queue/api/json. No input field is required beyond the settings.

queue_item_get
Sends GET {jenkins_url}/queue/item/{queue_id}/api/json. You must send queue_id.

quiet_down
Sends POST {jenkins_url}/quietDown. No input field is required beyond the settings.

restart
Sends POST {jenkins_url}/safeRestart. No input field is required beyond the settings.

listen
Incoming webhook. The node does not call the provider. Set the webhook key and the provider secret in settings. The event arrives on the output port.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here. Path params such as id match the operation list placeholders.

operation
Which official API call to run. EXACT values: job_build or job_build_wait or job_get or job_copy or job_create or build_list or queue_get or queue_item_get or quiet_down or restart or listen. Prefer the instance config operation select. listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (hides the input port). Example: 'job_build'.
Optional. Text.
Allowed values: job_build (Job Build), job_build_wait (Job Build Wait), job_get (Job Get), job_copy (Job Copy), job_create (Job Create), build_list (Build List), queue_get (Queue Get), queue_item_get (Queue Item Get), quiet_down (Quiet Down), restart, or listen (Listen (Incoming)).

jobPath
Job path for build/get/list. Folders: Folder/job/Name. Example: my-job.
Optional. Text. Required when you run job_build, job_build_wait, job_get, or build_list.
Allowed values: Text this field accepts. Leave it empty to omit it.

name
New job name query for job_create / job_copy. Example: pipeline-2.
Optional. Text. Required when you run job_copy or job_create.
Allowed values: Text this field accepts. Leave it empty to omit it.

mode
job_copy query mode. EXACT: copy.
Optional. Text.
Allowed values: copy.

from
Source job name for job_copy query from. Example: pipeline-1.
Optional. Text. Required when you run job_copy.
Allowed values: Text this field accepts. Leave it empty to omit it.

tree
Jenkins tree query for build_list. Example: builds[number,result,timestamp].
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

token
Remote-build token query for job_build / job_build_wait. Configure the same token on the job.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

delay
Optional build delay query (Jenkins delay, e.g. 0sec) for job_build / job_build_wait.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

configXml
Job config.xml for job_create. Sent as raw application/xml body. Official Jenkins createItem body.
Optional. Text. Required when you run job_create.
Allowed values: Text this field accepts. Leave it empty to omit it.

queue_id
Queue item id for queue_item_get. Jenkins returns it in the Location header of job_build (/queue/item/id/). Example: 1042.
Optional. Text. Required when you run queue_item_get.
Allowed values: Text this field accepts. Leave it empty to omit it.

jenkins_url
Jenkins origin including scheme, no trailing slash. Overrides config. Example: https://ci.example.com.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

config_xml
Job config.xml for job_create. Sent as raw application/xml body (alias of configXml). Official Jenkins createItem body.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Success {status:ok, http_status, data}. Inbound webhook events (:listen) emit normalized event data on output. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Exact ok on HTTP 2xx. Absent on failure.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

http_status
Provider HTTP status code.
Present when the result includes it. Number.
Allowed values: A number.

data
Parsed JSON body from the official API, or raw text.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Official API operation. EXACT: job_build, job_build_wait, job_get, job_copy, job_create, build_list, queue_get, queue_item_get, quiet_down, restart, listen. Selecting listen (:listen role) reveals webhook_key (the webhook key) and provider verification fields (webhook_secret, webhook_header_name), hides the input port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required. Choice. Default is job_build.
Allowed values: job_build (Job Build), job_build_wait (Job Build Wait), job_get (Job Get), job_copy (Job Copy), job_create (Job Create), build_list (Build List), queue_get (Queue Get), queue_item_get (Queue Item Get), quiet_down (Quiet Down), restart, or listen (Listen (Incoming)).

Api Token
Stored as api_token. Jenkins user API token (not account password). Basic user:token. CSRF crumb is not auto-fetched by the connector. Store this as a secret. Keep it off the input.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

User
Jenkins username.
Required. Text.
Allowed values: Text this field accepts.

Jenkins URL
Jenkins origin including scheme (baseUrl {jenkins_url}). Example: https://ci.example.com. No trailing slash.
Optional. Text. Default is https://ci.example.com.
Allowed values: Text this field accepts. Leave it empty to omit it.

Timeout (seconds)
Stored as timeout_seconds. Connect + read timeout. Default 25. Keep at or below the daemon stateful budget (~300s).
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

Config Xml
Stored as config_xml. Job config.xml for job_create. Sent as raw application/xml body (alias of configXml). Official Jenkins createItem body.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Webhook Key
Stored as webhook_key. Engine Node-scoped API Key binding (the webhook key) routing inbound HTTP webhooks to this node via full URL key (.../the webhook address for this node webhook key) or X-SQ-WEBHOOK-KEY header (verified alongside the provider's secret header).
Optional. Webhook key.
Allowed values: The webhook key issued for this node.

Webhook Auth Token
Stored as webhook_secret. Provider webhook secret verified in constant time against inbound header X-Jenkins-Token. Never logged.
Optional. Secret text.
Allowed values: Secret text. Keep it in settings.

Webhook Auth Header Name
Stored as webhook_header_name. HTTP header name carrying the provider webhook secret (default: X-Jenkins-Token).
Optional. Text. Default is X-Jenkins-Token.
Allowed values: Text this field accepts. Leave it empty to omit it.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
