FRED

What this node is for
Operations: series_search, series_get, series_observations, category_get, release_get. Docs:
https://fred.stlouisfed.org/docs/api/fred/.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://api.stlouisfed.org/fred. The node sends Api Key as a query parameter. A successful call
returns status ok, the HTTP status, and the provider body in data.

Operations

series_search
The node sends GET /series/search?file_type=json. Required: search_text.

series_get
The node sends GET /series?file_type=json. Required: series_id.

series_observations
The node sends GET /series/observations?file_type=json. Required: series_id.

category_get
The node sends GET /category?file_type=json. No extra field is required.

release_get
The node sends GET /release?file_type=json. Required: release_id.

Input port: input
This port is required. Send one object.

operation
Which official HTTP operation to run. Accepted values: series_search, series_get,
series_observations, category_get, release_get. Default: first listed or instance operation.
Example: 'series_search'.
Optional. Text.
Allowed values: series_search, series_get, series_observations, category_get, release_get.

category_id
Sent with the call as category id. Used by category_get.
Optional. Text.

frequency
Sent with the call as frequency. Used by series_observations.
Optional. Text.

limit
series_search page size (FRED max 1000). Official limit. Used by series_search.
Optional. A number.

observation_end
Sent with the call as observation end. Used by series_observations.
Optional. Text.

observation_start
Sent with the call as observation start. Used by series_observations.
Optional. Text.

offset
series_search offset. Official offset. Used by series_search.
Optional. A number.

release_id
Sent with the call as release id. Required for release_get.
Optional. Text.

search_text
Sent with the call as search text. Required for series_search.
Optional. Text.

series_id
Sent with the call as series id. Required for series_get, series_observations.
Optional. Text.

units
Sent with the call as units. Used by series_observations.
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
Default operation when input.operation is omitted. Accepted values: series_search, series_get,
series_observations, category_get, release_get.
Required. A choice.
Allowed values: series_search, series_get, series_observations, category_get, release_get.

Api Key
FRED API key: exactly 32 lowercase letters and digits (register at fred.stlouisfed.org). Query
auth only; bind a secret here, never on INPUT. Store this as a secret. Do not send it on the
input.
Required. A secret.

Timeout Seconds
Connect+read timeout seconds. Default 25. Keep under the engine sandbox request budget.
Optional. A number.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
