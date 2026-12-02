RUNDECK

What this node is for

This node is for Rundeck. Rundeck API.
Docs: https://docs.rundeck.com/docs/api/ (current 59, minimum 17).
Operations: job_run, job_get, execution_get, execution_list.
Packaged example host is rundeck.example.com, point the path version at a version your server supports.
Auth secret api_token is instance config only (never on INPUT, never logged).
Failures are output.error.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting api_token is sent on the X-Rundeck-Auth-Token header.
The base address is {base_url}/api/59.

Operations

job_run
POST {base_url}/api/59/job/{id}/run
Required fields: id.
Body fields: options, argString, filter, asUser.

job_get
GET {base_url}/api/59/job/{id}
Required fields: id.

execution_get
GET {base_url}/api/59/execution/{id}
Required fields: id.

execution_list
GET {base_url}/api/59/project/{project}/executions
Required fields: project.
Query fields: max, offset, status, jobIdFilter.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.

operation
Optional. Text. Which official API call to run. Prefer the instance config operation select. Example: 'job_run'.
Allowed values: job_run, job_get, execution_get, or execution_list.

id
Optional. Text. Job or execution id.
Allowed values: text. Leave it empty to omit it.
Required when the operation is job_run, job_get, or execution_get.

options
Optional. An object. Request-body parameter options for operation: job_run.
Allowed values: an object. Leave it empty when you are not setting it.
Also sent on job_run as body.

argString
Optional. Text. job_run command-line style args, e.g. -opt value. Alternative to options.
Allowed values: text. Leave it empty to omit it.
Also sent on job_run as body.

filter
Optional. Text. job_run node filter. Example: name: web- followed by anything.
Allowed values: text. Leave it empty to omit it.
Also sent on job_run as body.

asUser
Optional. Text. job_run run-as user (admin).
Allowed values: text. Leave it empty to omit it.
Also sent on job_run as body.

status
Optional. Text. execution_list filter. Example: running.
Allowed values: running, succeeded, failed, or aborted.
Also sent on execution_list as query.

jobIdFilter
Optional. Text. execution_list job id filter.
Allowed values: text. Leave it empty to omit it.
Also sent on execution_list as query.

max
Optional. A number. Query-string parameter max for operation: execution_list.
Allowed values: a number. Leave it empty when you are not setting it.
Also sent on execution_list as query.

offset
Optional. A number. Query-string parameter offset for operation: execution_list.
Allowed values: a number. Leave it empty when you are not setting it.
Also sent on execution_list as query.

Output port: output

This port is required. You receive one object when the call succeeds.
Success {status:ok, http_status, data}.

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
Required. A choice. Official API operation.
Allowed values: job_run, job_get, execution_get, or execution_list.
Default: job_run.

Api Token
Required. Secret text. Rundeck API token. Header X-Rundeck-Auth-Token.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Server URL
Required. Text. Stored name: base_url. Rundeck server URL (scheme + host[:port], no trailing slash, without /api). The node appends /api/59. Required. Example: https://rundeck.example.com.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Project
Required. Text. Rundeck project name.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Timeout (seconds)
Optional. A number. Stored name: timeout_seconds. Connect + read timeout. Default 25. Keep at or below the daemon stateful budget (~300s).
Allowed values: a number.
Default: 25.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
