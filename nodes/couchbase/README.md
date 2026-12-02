COUCHBASE

What this node is for

Couchbase. Query Service REST SQL++ (operation id query.n1ql kept for compatibility).

How it works

Calls go to http://localhost:8093. The node sends HTTP Basic authentication using the credentials in the settings. The password or API key is a secret and is never logged. Pick an operation, then send the fields that operation needs. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

query.n1ql
POST /query/service. Requires statement. Also sends args, timeout, scan_consistency, query_context, client_context_id, readonly, and 3 more.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put password here.

statement
Official N1QL statement. Example: SELECT FROM travel-sample LIMIT 1.
Optional on the form. Required for query.n1ql.
Allowed values: text.

args
Positional or named N1QL args. Example: ["SFO"].
Optional.
Also sent on query.n1ql.
Allowed values: a list.

timeout
Query-service timeout (e.g. 5s). Distinct from HTTP timeout_seconds.
Optional.
Also sent on query.n1ql.
Allowed values: text.

scan_consistency
Official scan_consistency. EXACT: not_bounded, request_plus, statement_plus. Example: request_plus.
Optional.
Also sent on query.n1ql.
Allowed values: text.

query_context
Official query_context namespace:bucket.scope. Example: default:travel-sample.inventory.
Optional.
Also sent on query.n1ql.
Allowed values: text.

client_context_id
Official client_context_id for tracing.
Optional.
Also sent on query.n1ql.
Allowed values: text.

readonly
Official readonly flag. true rejects mutating statements.
Optional.
Also sent on query.n1ql.
Allowed values: true or false.

max_parallelism
Official max_parallelism. Example: 4.
Optional.
Also sent on query.n1ql.
Allowed values: a number.

pretty
Official pretty JSON formatting.
Optional.
Also sent on query.n1ql.
Allowed values: true or false.

metrics
Official metrics in the response.
Optional.
Also sent on query.n1ql.
Allowed values: true or false.

Output port: output

You receive this object when the call succeeds. Success: status=ok, http_status, data. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Optional.
Allowed values: text.

http_status
Upstream HTTP status code.
Optional.
Allowed values: a number.

data
Provider JSON body. Secrets never copied here.
Optional.
Allowed values: an object.

Settings

Password
Couchbase password. HTTP Basic with username.
Required.
Allowed values: a secret value. It is never logged.

Username
HTTP Basic username.
Required.
Allowed values: text.

Timeout Seconds
Per-request HTTP timeout. Positive number; 0 or less to 25.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later.
