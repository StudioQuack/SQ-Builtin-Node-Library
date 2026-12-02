WIKIDATA SPARQL

What this node is for

Operations: sparql_query. https://query.wikidata.org/. WDQS official SPARQL. Wikidata
CC0. WMF UA policy, identifying UA required (WDQS UA exception ended 2026-02-18). 60s
deadline. Heavy queries are killed. Scholarly split is query-scholarly.wikidata.org.
Secrets stay in settings.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://query.wikidata.org. This call does not send an API key. On success
the output has status ok, the HTTP status, and data with the parsed body. Leave optional
fields blank when you are not using them. Keep credentials in the settings.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

sparql_query

GET https://query.wikidata.org/sparql. Requires query. Query fields: query and format.

Input port: input

This port is required. Send one object. Do not put secrets on this port. One Wikidata
SPARQL request. Set operation plus the fields that operation requires. Do not put
secrets on this port. Example: {"operation":"sparql_query"}.

operation

Which official HTTP operation to run. Accepted values: sparql_query. Default: first
listed or instance operation. Example: 'sparql_query'. Optional.
Allowed values: sparql_query.
Default: first listed or instance operation.

format

Format. Sparql_query can send it as a query parameter. Optional.
Allowed values: text.

query

Query. Sparql_query requires it as a query parameter. Optional here. Required for
sparql_query.
Allowed values: text.

Output port: output

The node returns one object on this port. Success: {status:'ok', http_status, data}.
Secrets never echoed. Errors raise a workflow error for the error boundary event
(INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets
are redacted.

status

Exact ok on HTTP 2xx. Optional.
Allowed values: text.

http_status

Provider HTTP status code. Optional.
Allowed values: a number.

data

Parsed JSON body (or raw text if not JSON). Never includes the API secret. Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Default operation when input.operation is omitted. Accepted values: sparql_query.
Required.
Allowed values: sparql_query.
Default: sparql_query.

User Agent

Identifying User-Agent with contact. Required.
Allowed values: text.
Default: StudioQuack-WDQS/1.0 (https://studioquack.com legal@studioquack.com).

Timeout Seconds

Connect+read timeout seconds. Default 60. Keep under the daemon sandbox request budget.
Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 60.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Success: {status:'ok',
http_status, data}. Secrets never echoed. Errors raise a workflow error for the error
boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code,
REQUEST_FAILED); secrets are redacted.
