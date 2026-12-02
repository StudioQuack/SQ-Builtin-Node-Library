EXA

What this node is for
Operations: search, find_similar, contents, answer. Docs: https://docs.exa.ai/reference/search.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is https://api.exa.ai.
The node sends Api Key in the x-api-key header. A successful call returns status ok, the HTTP
status, and the provider body in data.

Operations

search
The node sends POST /search. Required: query.

find_similar
The node sends POST /findSimilar. Required: url.

contents
The node sends POST /contents. Required: ids.

answer
The node sends POST /answer. Required: query.

Input port: input
This port is required. Send one object.

operation
Which official HTTP operation to run. Accepted values: search, find_similar, contents, answer.
Default: first listed or instance operation. Example: 'search'.
Optional. Text.
Allowed values: search, find_similar, contents, answer.

category
Sent with the call as category. Used by search.
Optional. Text.

excludeDomains
Sent with the call as excludeDomains. Used by search.
Optional. A list.

excludeSourceDomain
Sent with the call as excludeSourceDomain. Used by find_similar.
Optional. Text.

ids
contents document ids (required). Required for contents.
Optional. A list.

includeDomains
Sent with the call as includeDomains. Used by search.
Optional. A list.

numResults
search / find_similar page size. Official numResults. Used by search, find_similar.
Optional. A number.

query
Sent with the call as query. Required for search, answer.
Optional. Text.

type
Sent with the call as type. Used by search.
Optional. Text.

url
Sent with the call as url. Required for find_similar.
Optional. Text.

startPublishedDate
search startPublishedDate ISO-8601. Used by search.
Optional. Text.

endPublishedDate
search endPublishedDate ISO-8601. Used by search.
Optional. Text.

contents
search contents {text, highlights, summary} extras. Used by search.
Optional. An object.

text
answer / contents include text. Used by contents, answer.
Optional. Yes or no.

highlights
contents highlights. Used by contents.
Optional. Yes or no.

summary
contents summary {query}. Used by contents.
Optional. An object.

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
Default operation when input.operation is omitted. Accepted values: search, find_similar,
contents, answer.
Required. A choice.
Allowed values: search, find_similar, contents, answer.

Api Key
Provider secret. Bind a StudioQuack secret. Do not log it, and do not put it on the input. Store
this as a secret. Do not send it on the input.
Required. A secret.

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
