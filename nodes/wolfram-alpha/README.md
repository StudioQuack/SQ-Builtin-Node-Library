WOLFRAM ALPHA

What this node is for

Operations: query (Full Results v2), spoken (Spoken Results v1), short_answer (Short
Answers v1 /result). https://products.wolframalpha.com/api/documentation
https://products.wolframalpha.com/spoken-results-api/documentation. AppID query appid=.
Results licensed, no unlimited republish. Secrets stay in settings.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://api.wolframalpha.com. The Appid setting is sent as the query
parameter appid. On success the output has status ok, the HTTP status, and data with the
parsed body. Leave optional fields blank when you are not using them. Keep credentials
in the settings.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

query

GET https://api.wolframalpha.com/v2/query?output=json. Requires input. Query fields:
input, units, format, podstate, and assumption.

spoken

GET https://api.wolframalpha.com/v1/spoken. Requires i. Query fields: i and units.

short_answer

GET https://api.wolframalpha.com/v1/result. Requires i. Query fields: i and units.

Input port: input

This port is required. Send one object. Do not put secrets on this port. One Wolfram
Alpha request. Set operation plus the fields that operation requires. Do not put secrets
on this port. Example: {"operation":"query"}.

operation

Which official HTTP operation to run. Accepted values: query or spoken or short_answer.
Default: first listed or instance operation. Example: 'query'. Optional.
Allowed values: query, spoken, and short_answer.
Default: first listed or instance operation.

input

Full Results query string. Required on query. Example: pi. Optional here. Required for
query.
Allowed values: text.

units

Accepted values: metric or nonmetric. All ops. Optional.
Allowed values: metric and nonmetric.

i

Spoken / short-answer input. Required on spoken and short_answer. Example: weather in
paris. Optional here. Required for spoken and short_answer.
Allowed values: text.

format

Full results formats, comma-separated. query. Example: plaintext,image.
https://products.wolframalpha.com/api/documentation Optional.
Allowed values: text.

podstate

Pod state for query (e.g. Result__Step-by-step solution). Optional.
Allowed values: text.

assumption

Assumption token from a previous query. Optional.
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

Default operation when input.operation is blank. Accepted values: query or spoken or
short_answer. Example: 'query'. Required.
Allowed values: query, spoken, and short_answer.
Default: query.

Appid

Provider secret. Bind a StudioQuack secret. Never log, never put on INPUT. Store this as
a credential. Do not send it on the input. Required.
Allowed values: a secret.

Timeout Seconds

Connect+read timeout seconds. Default 30. Keep under the daemon sandbox request budget.
Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 30.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Success: {status:'ok',
http_status, data}. Secrets never echoed. Errors raise a workflow error for the error
boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code,
REQUEST_FAILED); secrets are redacted.
