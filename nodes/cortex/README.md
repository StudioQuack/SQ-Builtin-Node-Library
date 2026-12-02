CORTEX

What this node is for

Official Cortex REST (Cortex 2+) via this node. Docs: https://docs.strangebee.com/cortex/api/api-guide/.

How it works

Use it for Cortex analyzers/responders API (customer-hosted). The service host is not a fixed address. The path supplies the host, usually from a host field on the input or in the settings. The node sends the header Authorization set to the api_key setting, with no scheme added in front. Store it as a secret. It is never logged. Pick an operation, then send the fields that operation needs. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

execute-analyzer
POST {cortexHost}/api/analyzer/{analyzerId}/run. Requires analyzerId. Also sends data, dataType, tlp, message, and parameters. Query fields: force.

get-job
GET {cortexHost}/api/job/{jobId}. Requires jobId.

get-job-report
GET {cortexHost}/api/job/{jobId}/report. Requires jobId.

execute-responder
POST {cortexHost}/api/responder/{responderId}/run. Requires responderId. Also sends data, dataType, tlp, pap, message, and parameters.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here.

operation
Overrides config operation when non-blank. EXACT: execute-analyzer, get-job, get-job-report, execute-responder.
Optional.
Allowed values: text.

analyzerId
Enabled analyzer instance id for execute-analyzer.
Optional on the form. Required for execute-analyzer.
Allowed values: text.

responderId
Enabled responder instance id for execute-responder.
Optional on the form. Required for execute-responder.
Allowed values: text.

jobId
Job id for get-job / get-job-report.
Optional on the form. Required for get-job and get-job-report.
Allowed values: text.

dataType
Observable type (ip, domain, hash, file, …) or responder datatype.
Optional.
Also sent on execute-analyzer and execute-responder.
Allowed values: text.

data
Observable value or responder JSON. Do not log IOCs.
Optional.
Also sent on execute-analyzer and execute-responder.
Allowed values: text.

tlp
TLP 0 to 3.
Optional.
Also sent on execute-analyzer and execute-responder.
Allowed values: a number.

force
execute-analyzer: 1 to bypass job cache.
Optional.
Also sent on execute-analyzer.
Allowed values: text.

message
message goes in the request body for execute-analyzer, execute-responder.
Optional.
Also sent on execute-analyzer and execute-responder.
Allowed values: text.

parameters
parameters goes in the request body for execute-analyzer, execute-responder.
Optional.
Also sent on execute-analyzer and execute-responder.
Allowed values: an object.

pap
pap goes in the request body for execute-responder.
Optional.
Also sent on execute-responder.
Allowed values: text.

Output port: output

You receive this object when the call succeeds. Success {status:ok, http_status, data}. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact ok on HTTP 2xx. Absent on failure.
Optional.
Allowed values: text.

http_status
Provider HTTP status code.
Optional.
Allowed values: a number.

data
Parsed JSON body from the official API, or raw text.
Optional.
Also sent on execute-analyzer and execute-responder.
Allowed values: an object.

Settings

Operation
Default verb when input.operation is blank.
Required.
Default: execute-analyzer.
Allowed values: execute-analyzer, get-job, get-job-report, execute-responder.

Cortex host
Cortex host without scheme. Example: cortex.example.com:9001. this node URL-encodes path placeholders.
Required.
Allowed values: text.

API key
Cortex API key. Header Authorization with empty prefix (raw key). StudioQuack secret.
Required.
Allowed values: a secret value. It is never logged.

Timeout (seconds)
Per-request HTTP timeout. Analyzer jobs can be slow. Default 60.
Optional.
Default: 60.
Allowed values: a number.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later.
