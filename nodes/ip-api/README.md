IP-API

What this node is for

This node looks up the location of an IP address, or a batch of addresses, with ip-api. The calls use http://ip-api.com, which is not encrypted.

How it works

The node calls http://ip-api.com. These calls do not send an authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port.

lookup
Sends GET http://ip-api.com/json/{ip}. You must send ip.

batch
Sends POST http://ip-api.com/batch. You must send ips.

Input port: input

This port is required. Send one object. One ip-api request. Set operation plus the fields that operation requires. Delivered as the input. Do not put secrets on this port. Example: {"operation":"lookup"}.

operation
Which official HTTP operation to run. EXACT values: lookup or batch. Default: first listed or instance operation. Example: 'lookup'.
Optional. Text.
Allowed values: lookup or batch.

fields
Sent as path, query, or JSON body field fields for the selected operation. Do not put secrets here.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

ip
Sent as path, query, or JSON body field ip for the selected operation. Do not put secrets here.
Optional. Text. Required when you run lookup.
Allowed values: Text this field accepts. Leave it empty to omit it.

ips
Required for batch: JSON array sent as the whole POST /batch body, up to 100 entries (more returns HTTP 422). Each entry is an IP string or an object {query, fields?, lang?} that overrides the query-string fields for that IP. Example: ["208.80.152.201", {"query":"8.8.8.8","fields":"country,city"}]. On batch, the node writes it to the entire request body.
Optional. List. Required when you run batch.
Allowed values: A list. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Success: {status:'ok', http_status, data}. Secrets never echoed. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Exact ok on HTTP 2xx.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

http_status
Provider HTTP status code.
Present when the result includes it. Number.
Allowed values: A number.

data
Parsed JSON body (or raw text if not JSON). Never includes the API secret.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Default operation when input.operation is omitted. EXACT: lookup, batch.
Required. Choice. Default is lookup.
Allowed values: lookup or batch.

Timeout Seconds
Stored as timeout_seconds. Connect+read timeout seconds. Default 15. Keep under the daemon sandbox request budget.
Optional. Number. Default is 15.
Allowed values: A number. Leave it empty to omit it.

When the call fails

Secrets never echoed. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
