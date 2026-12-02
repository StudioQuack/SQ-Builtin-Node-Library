Rundeck

What this node is for

Rundeck API 59 via this node. (current 59, minimum 17). Operations: job_run, job_get, execution_get, execution_list. Packaged example host is rundeck.example.com. Point the path version at a version your server supports. Auth secret api_token is instance config only (never on INPUT, never logged). Listen/trigger are an inbound event. Use a workflow message start/catch/boundary event. Failures are output.error. JDK HTTP, official API only.

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is {base_url}/api/59. The node sends the api_token setting in the X-Rundeck-Auth-Token header.

Rundeck documents the token in the X-Rundeck-Auth-Token header. Running a job is a POST to the job run path.

Operations

job_run

Sends POST to /job/{id}/run. Required input: id. Body fields: options, argString, filter, asUser.

job_get

Sends GET to /job/{id}. Required input: id.

execution_get

Sends GET to /execution/{id}. Required input: id.

execution_list

Sends GET to /project/{project}/executions. Required input: project. Query fields: max, offset, status, jobIdFilter.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here. Path params such as id match the operation list placeholders.

operation
Which official API call to run. Prefer the instance config operation select. listen/trigger are an inbound event: they do not call HTTP. use a workflow message event. Example: 'job_run'.
Optional.
Allowed values: job_run, job_get, execution_get, or execution_list.

id
Job or execution id.
Optional.
Allowed values: text.

options
Request-body parameter options for operation: job_run.
Optional.
Allowed values: an object.

argString
job_run command-line style args, e.g. -opt value. Alternative to options.
Optional.
Allowed values: text.

filter
job_run node filter. Example: name: web-.
Optional.
Allowed values: text.

asUser
job_run run-as user (admin).
Optional.
Allowed values: text.

status
execution_list filter. Example: running.
Optional.
Allowed values: running, succeeded, failed, or aborted.

jobIdFilter
execution_list job id filter.
Optional.
Allowed values: text.

max
Query-string parameter max for operation: execution_list.
Optional.
Allowed values: a number.

offset
Query-string parameter offset for operation: execution_list.
Optional.
Allowed values: a number.

Output port: output

You receive one object on this port when the node finishes. Success {status:ok, http_status, data}. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
Absent on failure.
Optional.
Allowed values: ok on HTTP 2xx.

http_status
Provider HTTP status code.
Optional.
Allowed values: a number.

data
Parsed JSON body from the official API, or raw text.
Optional.
Allowed values: an object.

Settings

Operation
Official API operation. listen is workflow an inbound event, not a socket.
Required.
Default: job_run.
Allowed values: job_run, job_get, execution_get, or execution_list.

Api Token
Rundeck API token. Header X-Rundeck-Auth-Token.
Required.
Allowed values: a secret. Do not put this value on the input port.

Server URL
Rundeck server URL (scheme + host[:port], no trailing slash, without /api). The node appends /api/59. Required. Example:.
Required.
Allowed values: text.

Project
Rundeck project name.
Required.
Allowed values: text.

Timeout (seconds)
Connect + read timeout. Default 25. Keep at or below the daemon stateful budget (~300s).
Optional.
Default: 25.
Allowed values: a number.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
