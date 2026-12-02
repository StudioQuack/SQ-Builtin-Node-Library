JENKINS

What this node is for

This node is for Jenkins. Jenkins Remote Access API.
Jenkins Remote Access API.
baseUrl is {jenkins_url}.
job_create posts config.xml as application/xml; job_build takes token/delay query params.
Docs: https://www.jenkins.io/doc/book/using/remote-access-api/.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
HTTP Basic uses the setting user as the username and api_token as the password.
The base address is {jenkins_url}.
Choosing listen waits for an incoming webhook and does not use the input port. The incoming request must carry the secret in the x-jenkins-token header.

Operations

job_build
POST {jenkins_url}/job/{jobPath}/build
Required fields: jobPath.
Query fields: token, delay.

job_build_wait
POST {jenkins_url}/job/{jobPath}/build
Required fields: jobPath.
Query fields: token, delay.

job_get
GET {jenkins_url}/job/{jobPath}/api/json
Required fields: jobPath.

job_copy
POST {jenkins_url}/createItem
Required fields: name, from.
Query fields: name, mode, from.

job_create
POST {jenkins_url}/createItem
Required fields: name, configXml.
Query fields: name.
Content type: application/xml.
The body is the raw value of configXml, not a JSON object of every field.

build_list
GET {jenkins_url}/job/{jobPath}/api/json
Required fields: jobPath.
Query fields: tree.

queue_get
GET {jenkins_url}/queue/api/json
Required fields: none.

queue_item_get
GET {jenkins_url}/queue/item/{queue_id}/api/json
Required fields: queue_id.

quiet_down
POST {jenkins_url}/quietDown
Required fields: none.

restart
POST {jenkins_url}/safeRestart
Required fields: none.

listen
This operation waits for an incoming webhook. It does not call the vendor when the workflow reaches the node.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.

operation
Optional. Text. Which official API call to run. Prefer the instance config operation select. Example: 'job_build'.
Allowed values:
job_build (Job Build)
job_build_wait (Job Build Wait)
job_get (Job Get)
job_copy (Job Copy)
job_create (Job Create)
build_list (Build List)
queue_get (Queue Get)
queue_item_get (Queue Item Get)
quiet_down (Quiet Down)
restart
listen (Listen (Incoming))

jobPath
Optional. Text. Job path for build/get/list. Folders: Folder/job/Name. Example: my-job.
Allowed values: text. Leave it empty to omit it.
Required when the operation is job_build, job_build_wait, job_get, or build_list.

name
Optional. Text. New job name query for job_create / job_copy. Example: pipeline-2.
Allowed values: text. Leave it empty to omit it.
Required when the operation is job_copy or job_create.

mode
Optional. Text. job_copy query mode.
Allowed values: copy.
Also sent on job_copy as query.

from
Optional. Text. Source job name for job_copy query from. Example: pipeline-1.
Allowed values: text. Leave it empty to omit it.
Required when the operation is job_copy.

tree
Optional. Text. Jenkins tree query for build_list. Example: builds[number,result,timestamp].
Allowed values: text. Leave it empty to omit it.
Also sent on build_list as query.

token
Optional. Text. Remote-build token query for job_build / job_build_wait. Configure the same token on the job.
Allowed values: text. Leave it empty to omit it.
Also sent on job_build as query, job_build_wait as query.

delay
Optional. Text. Optional build delay query (Jenkins delay, e.g. 0sec) for job_build / job_build_wait.
Allowed values: text. Leave it empty to omit it.
Also sent on job_build as query, job_build_wait as query.

configXml
Optional. Text. Job config.xml for job_create. Sent as raw application/xml body. Official Jenkins createItem body.
Allowed values: text. Leave it empty to omit it.
Required when the operation is job_create.

queue_id
Optional. Text. Queue item id for queue_item_get. Jenkins returns it in the Location header of job_build (/queue/item/the id/). Example: 1042.
Allowed values: text. Leave it empty to omit it.
Required when the operation is queue_item_get.

jenkins_url
Optional. Text. Jenkins origin including scheme, no trailing slash. Overrides config. Example: https://ci.example.com.
Allowed values: text. Leave it empty to omit it.

config_xml
Optional. Text. Job config.xml for job_create. Sent as raw application/xml body (alias of configXml). Official Jenkins createItem body.
Allowed values: text. Leave it empty to omit it.

Output port: output

This port is required. You receive one object when the call succeeds.
Success {status:ok, http_status, data}.
Inbound webhook events (:listen) emit normalized event data on output.

status
Returned when the call succeeds. Text. The node passes this value through.
Allowed values: text.

http_status
Returned when the call succeeds. A number. Provider HTTP status code.
Allowed values: a number.

data
Returned when the call succeeds. An object. Parsed JSON body from the official API, or raw text.
Allowed values: an object.

Settings

Operation
Required. A choice. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values:
job_build (Job Build)
job_build_wait (Job Build Wait)
job_get (Job Get)
job_copy (Job Copy)
job_create (Job Create)
build_list (Build List)
queue_get (Queue Get)
queue_item_get (Queue Item Get)
quiet_down (Quiet Down)
restart
listen (Listen (Incoming))
Default: job_build.
Choosing listen waits for an incoming webhook and does not use the input port.

Api Token
Required. Secret text. Jenkins user API token (not account password). Basic user:token.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

User
Required. Text. Jenkins username.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Jenkins URL
Optional. Text. Jenkins origin including scheme (baseUrl {jenkins_url}). Example: https://ci.example.com. No trailing slash.
Allowed values: text, unless the description above names a tighter set.
Default: https://ci.example.com.

Timeout (seconds)
Optional. A number. Stored name: timeout_seconds. Connect + read timeout. Default 25. Keep at or below the daemon stateful budget (~300s).
Allowed values: a number.
Default: 25.

Config Xml
Optional. Text. Job config.xml for job_create. Sent as raw application/xml body (alias of configXml). Official Jenkins createItem body.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Webhook Key
Optional. A webhook key. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values: a webhook key from this environment.
Default: empty.

Webhook Auth Token
Optional. Secret text. Stored name: webhook_secret. Provider webhook secret verified in constant time against inbound header X-Jenkins-Token. Never logged.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Webhook Auth Header Name
Optional. Text. Stored name: webhook_header_name. HTTP header name carrying the provider webhook secret (default: X-Jenkins-Token).
Allowed values: text, unless the description above names a tighter set.
Default: X-Jenkins-Token.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
