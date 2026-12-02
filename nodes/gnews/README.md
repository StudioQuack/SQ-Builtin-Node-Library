GNEWS

What this node is for
Operations: search, top_headlines. Docs: https://docs.gnews.io/.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://gnews.io/api/v4. The node sends Token in the X-Api-Key header. A successful call returns
status ok, the HTTP status, and the provider body in data. The vendor quick start shows the key
as an apikey query parameter. This node sends it in the X-Api-Key header, which is what its
definition configures. For top headlines, the vendor documents these categories: general, world,
nation, business, technology, entertainment, sports, science, and health.

Operations

search
The node sends GET /search. Required: q.

top_headlines
The node sends GET /top-headlines. No extra field is required.

Input port: input
This port is required. Send one object.

operation
Which official HTTP operation to run. Accepted values: search, top_headlines. Default: first
listed or instance operation. Example: 'search'.
Optional. Text.
Allowed values: search, top_headlines.

category
Sent with the call as category. Used by top_headlines.
Optional. Text.

country
Sent with the call as country. Used by search, top_headlines. If you set this, it overrides the
setting with the same name.
Optional. Text.

from
Sent with the call as from. Used by search, top_headlines.
Optional. Text.

in
Sent with the call as in. Used by search.
Optional. Text.

lang
Sent with the call as lang. Used by search, top_headlines. If you set this, it overrides the
setting with the same name.
Optional. Text.

max
Max articles from 1 to 100 (paid) / from 1 to 10 (free). Official max. Example: 10. Used by
search, top_headlines.
Optional. A number.

q
Sent with the call as q. Required for search.
Optional. Text.

to
Sent with the call as to. Used by search, top_headlines.
Optional. Text.

nullable
Sent with the call as nullable. Used by search, top_headlines.
Optional. Text.

sortby
Sent with the call as sortby. Used by search.
Optional. Text.

page
Sent with the call as page. Used by search, top_headlines.
Optional. A number.

truncate
Sent with the call as truncate. Used by search, top_headlines.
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
Default operation when input.operation is blank. Accepted values: search, top_headlines.
Example: 'search'.
Required. A choice.
Allowed values: search, top_headlines.

Token
Provider secret. Bind a StudioQuack secret. Do not log it, and do not put it on the input. Store
this as a secret. Do not send it on the input.
Required. A secret.

Lang
Default ISO from 639 to 1 language. The input value overrides this when both are set.
Optional. Text.

Country
Default ISO 3166-1 country. The input value overrides this when both are set.
Optional. Text.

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
