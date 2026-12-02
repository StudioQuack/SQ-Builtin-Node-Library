DBPEDIA

What this node is for
Operations: sparql_query, lookup, spotlight_annotate. Docs: https://www.dbpedia.org/.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address comes from the settings
and the operation. The call does not use an authorization header. A successful call returns
status ok, the HTTP status, and the provider body in data. The public SPARQL endpoint is
dbpedia.org/sparql. A query that is cut short for size or time can still come back with HTTP 200
and a partial result. Lookup and Spotlight use the other hosts named on the operations below.

Operations

sparql_query
The node sends GET dbpedia.org/sparql. Required: query.

lookup
The node sends GET lookup.dbpedia.org/api/search. Required: query.

spotlight_annotate
The node sends GET api.dbpedia-spotlight.org/en/annotate. Required: text.

Input port: input
This port is required. Send one object.

operation
Which official HTTP operation to run. Accepted values: sparql_query, lookup, spotlight_annotate.
Default: first listed or instance operation. Example: 'sparql_query'.
Optional. Text.
Allowed values: sparql_query, lookup, spotlight_annotate.

confidence
Sent with the call as confidence. Used by spotlight_annotate.
Optional. Text.

format
Sent with the call as format. Used by sparql_query, lookup.
Optional. Text.

maxResults
Sent with the call as maxResults. Used by lookup.
Optional. Text.

query
Sent with the call as query. Required for sparql_query, lookup.
Optional. Text.

text
Sent with the call as text. Required for spotlight_annotate.
Optional. Text.

timeout
Sent with the call as timeout. Used by sparql_query.
Optional. Text.

Output port: output
This port is required. You receive one object.

status
Exact ok on HTTP 2xx.
Optional. Text.

http_status
Provider HTTP status code.
Optional. A number.

data
Parsed JSON body (or raw text if not JSON). Never includes the API secret.
Optional. An object.

Settings

Operation
Default operation when input.operation is omitted. Accepted values: sparql_query, lookup,
spotlight_annotate.
Required. A choice.
Allowed values: sparql_query, lookup, spotlight_annotate.

Timeout Seconds
Connect+read timeout seconds. Default 45. Keep under the engine sandbox request budget.
Optional. A number.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
