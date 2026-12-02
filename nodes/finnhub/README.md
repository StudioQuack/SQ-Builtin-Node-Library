FINNHUB

What this node is for
Operations: quote, candle, company_profile, news, forex_rate. Docs: https://finnhub.io/docs/api.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://finnhub.io/api/v1. The node sends Token as a query parameter. A successful call returns
status ok, the HTTP status, and the provider body in data.

Operations

quote
The node sends GET /quote. Required: symbol.

candle
The node sends GET /stock/candle. Required: symbol, resolution, from, to.

company_profile
The node sends GET /stock/profile2. Required: symbol.

news
The node sends GET /company-news. Required: symbol, from, to.

forex_rate
The node sends GET /forex/rates. No extra field is required.

Input port: input
This port is required. Send one object.

operation
Which official HTTP operation to run. Accepted values: quote, candle, company_profile, news,
forex_rate. Default: first listed or instance operation. Example: 'quote'.
Optional. Text.
Allowed values: quote, candle, company_profile, news, forex_rate.

base
Sent with the call as base. Used by forex_rate.
Optional. Text.

from
Sent with the call as from. Required for candle, news.
Optional. Text.

resolution
Sent with the call as resolution. Required for candle.
Optional. Text.

symbol
Sent with the call as symbol. Required for quote, candle, company_profile, news.
Optional. Text.

to
Sent with the call as to. Required for candle, news.
Optional. Text.

date
forex_rate historical date YYYY-MM-DD. Official date. Used by forex_rate.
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
Default operation when input.operation is omitted. Accepted values: quote, candle,
company_profile, news, forex_rate.
Required. A choice.
Allowed values: quote, candle, company_profile, news, forex_rate.

Token
Provider secret. Bind a StudioQuack secret. Do not log it, and do not put it on the input. Store
this as a secret. Do not send it on the input.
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
