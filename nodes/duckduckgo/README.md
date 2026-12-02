DUCKDUCKGO

What this node is for
Operations: instant_answer. Docs: https://duckduckgo.com/api.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://api.duckduckgo.com. The call does not use an authorization header. A successful call
returns status ok, the HTTP status, and the provider body in data.

Operations

instant_answer
The node sends GET /?format=json&t=studioquack. Required: q.

Input port: input
This port is required. Send one object.

operation
Which official HTTP operation to run. Accepted values: instant_answer. Default: first listed or
instance operation. Example: 'instant_answer'.
Optional. Text.
Allowed values: instant_answer.

no_html
Sent with the call as no html. Used by instant_answer.
Optional. Text.

no_redirect
Sent with the call as no redirect. Used by instant_answer.
Optional. Text.

q
Sent with the call as q. Required for instant_answer.
Optional. Text.

skip_disambig
Sent with the call as skip disambig. Used by instant_answer.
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
Default operation when input.operation is omitted. Accepted values: instant_answer.
Required. A choice.
Allowed values: instant_answer.

Timeout Seconds
Connect+read timeout seconds. Default 20. Keep under the engine sandbox request budget.
Optional. A number.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
