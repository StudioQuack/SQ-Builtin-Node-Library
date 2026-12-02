GOOGLE PROGRAMMABLE SEARCH

What this node is for

This node runs a Programmable Search Engine query, including a query limited to sites in that engine. Google has closed the JSON API to new customers. Existing engines still work with this node. Closed to new CSE JSON customers; existing pricing until 2027-01-01.

How it works

The node calls https://customsearch.googleapis.com. The credential in settings is sent as the query parameter key. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port.

cse_list
Sends GET https://customsearch.googleapis.com/customsearch/v1. You must send q and cx.

cse_siterestrict
Sends GET https://customsearch.googleapis.com/customsearch/v1/siterestrict. You must send q and cx.

Input port: input

This port is required. Send one object. One Google Programmable Search request. Set operation plus the fields that operation requires. Delivered as the input. Do not put secrets on this port. Example: {"operation":"cse_list"}.

operation
Which official HTTP operation to run. EXACT values: cse_list or cse_siterestrict. Default: first listed or instance operation. Example: 'cse_list'.
Optional. Text.
Allowed values: cse_list or cse_siterestrict.

cx
Sent as path, query, or JSON body field cx for the selected operation. Do not put secrets here.
Optional. Text. Required when you run cse_list or cse_siterestrict.
Allowed values: Text this field accepts. Leave it empty to omit it.

lr
Sent as path, query, or JSON body field lr for the selected operation. Do not put secrets here.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

num
Sent as path, query, or JSON body field num for the selected operation. Do not put secrets here.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

q
Sent as path, query, or JSON body field q for the selected operation. Do not put secrets here.
Optional. Text. Required when you run cse_list or cse_siterestrict.
Allowed values: Text this field accepts. Leave it empty to omit it.

safe
Sent as path, query, or JSON body field safe for the selected operation. Do not put secrets here.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

searchType
Sent as path, query, or JSON body field searchType for the selected operation. Do not put secrets here.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

start
Sent as path, query, or JSON body field start for the selected operation. Do not put secrets here.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

gl
CSE gl, 2-letter country to boost. cse_list / cse_siterestrict. Example: us.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

cr
CSE cr, e.g. countryUS. cse_list / cse_siterestrict.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

dateRestrict
CSE dateRestrict. EXACT form: d[N] or w[N] or m[N] or y[N]. Example: m3.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

exactTerms
CSE exactTerms, phrase that must appear. cse_list / cse_siterestrict.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

excludeTerms
CSE excludeTerms. cse_list / cse_siterestrict.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

fileType
CSE fileType. Example: pdf. cse_list / cse_siterestrict.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

filter
CSE filter. EXACT: 0 or 1. cse_list / cse_siterestrict.
Optional. Text.
Allowed values: 0 or 1.

orTerms
CSE orTerms, additional terms OR'd with q. cse_list / cse_siterestrict.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

siteSearch
CSE siteSearch host. cse_list / cse_siterestrict. Example: example.com.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

sort
CSE sort expression (e.g. date). cse_list / cse_siterestrict.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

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
Default operation when input.operation is omitted. EXACT: cse_list, cse_siterestrict.
Required. Choice. Default is cse_list.
Allowed values: cse_list or cse_siterestrict.

Key
Stored as key. Provider secret. the connector auth type query. Bind a StudioQuack secret. Never log, never put on input.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Cx
Programmable Search Engine ID (cx). Required. Example: 017576662512468239146:omuauf_lfve.
Required. Text.
Allowed values: Text this field accepts.

Timeout Seconds
Stored as timeout_seconds. Connect+read timeout seconds. Default 25. Keep under the daemon sandbox request budget.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

When the call fails

Secrets never echoed. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
