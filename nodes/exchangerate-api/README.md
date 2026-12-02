EXCHANGERATE-API

What this node is for
Operations: latest, historical, convert, quota. Docs:
https://www.exchangerate-api.com/docs/standard-requests.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://v6.exchangerate-api.com. The call does not use an authorization header. A successful
call returns status ok, the HTTP status, and the provider body in data. The vendor standard
request returns rates from one base code to the other codes. Pair conversion takes two codes and
an optional amount. Historical and enriched data depend on the plan.

Operations

latest
The node sends GET /v6/api_key/latest/base_code. Required: api_key, base_code.

historical
The node sends GET /v6/api_key/history/base_code/year/month/day. Required: api_key, base_code,
year, month, day.

convert
The node sends GET /v6/api_key/pair/base_code/target_code/amount. Required: api_key, base_code,
target_code.

quota
The node sends GET /v6/api_key/quota. Required: api_key.

Input port: input
This port is required. Send one object.

operation
Which official HTTP operation to run. Accepted values: latest, historical, convert, quota.
Default: first listed or instance operation. Example: 'latest'.
Optional. Text.
Allowed values: latest, historical, convert, quota.

amount
convert path amount. Optional (pair without amount still works). Example: 25.5. Used by convert.
Optional. A number.

base_code
Sent with the call as base code. Required for latest, historical, convert.
Optional. Text.

day
Sent with the call as day. Required for historical.
Optional. A number.

month
Sent with the call as month. Required for historical.
Optional. A number.

target_code
Sent with the call as target code. Required for convert.
Optional. Text.

year
Sent with the call as year. Required for historical.
Optional. A number.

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
Default operation when input.operation is omitted. Accepted values: latest, historical, convert,
quota.
Required. A choice.
Allowed values: latest, historical, convert, quota.

Api Key
v6 API key used in the path. Bind a StudioQuack secret. Store this as a secret. Do not send it
on the input.
Required. A secret.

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
