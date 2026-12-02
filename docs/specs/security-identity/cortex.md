CORTEX

What this node is for
This node runs an analyzer or a responder on a Cortex server you host, and it reads a job or a job report. The observable you send may be shared with the scanners that Cortex is configured to call. Do not log indicators or file bytes.

How it works
Set the Cortex host with no scheme, such as cortex.example.com:9001. The usual listen port is 9001. Calls use HTTPS to that host. The API key is sent as the Authorization header with no extra prefix. The raw key is the header value.

Run analyzer is POST /api/analyzer/ and the analyzer id /run. The query force set to 1 skips the job cache. Run responder is POST /api/responder/ and the responder id /run. Get job is GET /api/job/ and the job id. The report is GET that job /report.

There is no webhook listener.

If the input leaves operation blank, the operation setting is used. The default is execute-analyzer.

Input port: input
This port is required. Send one object. Do not put the API key on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: execute-analyzer, get-job, get-job-report, execute-responder.

analyzerId
The analyzer to run. Optional on the port. Required for execute-analyzer.
Allowed values: the id of an enabled analyzer.

responderId
The responder to run. Optional on the port. Required for execute-responder.
Allowed values: the id of an enabled responder.

jobId
The job. Optional on the port. Required for get-job and get-job-report.
Allowed values: the job id Cortex returned.

dataType
The kind of observable, or the responder data type. Optional.
Allowed values: text, such as ip, domain, hash, or file.

data
The observable value, or the responder JSON. Optional. Do not log it.
Allowed values: text or JSON, depending on the analyzer. A file observable is not inline bytes in a log.

tlp
The traffic light marking. Optional. Sent on both run calls.
Allowed values: a number from 0 to 3.

force
Whether to ignore a cached analyzer job. Optional. Sent on execute-analyzer.
Allowed values: 1 to bypass the cache. Leave it empty to allow the cache.

message
A note stored with the job. Optional. Sent on both run calls.
Allowed values: text.

parameters
Extra analyzer or responder parameters. Optional. Sent on both run calls.
Allowed values: the parameter object that analyzer expects.

pap
The PAP marking on a responder run. Optional. Sent on execute-responder.
Allowed values: the value that responder expects.

Output port: output
You receive this object when the call succeeds. The key is never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when Cortex returns a status from 200 to 299. It is absent when the call fails. A job can still be waiting. Read the job status in data.

http_status
The status code from Cortex.
Allowed values: a number.

data
The parsed body. It can contain indicators. Do not log them.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default execute-analyzer.
Allowed values: execute-analyzer, get-job, get-job-report, execute-responder.

Cortex host
Required. The host only, with no scheme.
Allowed values: a host and optional port, such as cortex.example.com:9001.

API key
Required. Sent as the Authorization header value, with no prefix added. Never log it.
Allowed values: the Cortex API key.

Timeout (seconds)
Optional. How long to wait. Default 60. Analyzer jobs can be slow.
Allowed values: a positive number of seconds.

When the call fails
Success sets status to ok and puts the body in data. A running job is not a failure. Read the job, then the report. A failure raises an error the workflow can catch, and the key is removed from the message.

INVALID_INPUT means the analyzer id, responder id, or job id is missing, or tlp is outside 0 to 3.

AUTH_FAILED means the API key was rejected.

RATE_LIMITED means Cortex asked you to slow down.

A name that starts with HTTP_ and a status number means Cortex returned an error status. An analyzer that is not enabled is a common cause.

REQUEST_FAILED means the call did not finish. Raise Timeout Seconds for a slow analyzer, or poll get-job instead of waiting on the run call.
