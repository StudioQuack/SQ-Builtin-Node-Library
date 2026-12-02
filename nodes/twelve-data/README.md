TWELVE DATA

What this node is for

Operations: quote, time_series, eod, fx_rate, crypto_quote. https://twelvedata.com/docs.
Twelve Data REST terms. apikey query. Credit meter. Delayed/realtime per plan. Secrets
stay in settings.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://api.twelvedata.com. The Apikey setting is sent as the query parameter
apikey. On success the output has status ok, the HTTP status, and data with the parsed
body. Leave optional fields blank when you are not using them. Keep credentials in the
settings.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

quote

GET https://api.twelvedata.com/quote. Requires symbol. Query fields: symbol, interval,
timezone, and dp.

time_series

GET https://api.twelvedata.com/time_series. Requires symbol and interval. Query fields:
symbol, interval, outputsize, start_date, end_date, timezone, format, and dp.

eod

GET https://api.twelvedata.com/eod. Requires symbol. Query fields: symbol and date.

fx_rate

GET https://api.twelvedata.com/exchange_rate. Requires symbol. Query fields: symbol and
timezone.

crypto_quote

GET https://api.twelvedata.com/quote. Requires symbol. Query fields: symbol, interval,
timezone, and dp.

Input port: input

This port is required. Send one object. Do not put secrets on this port. One Twelve Data
request. Set operation plus the fields that operation requires. Do not put secrets on
this port. Example: {"operation":"quote"}.

operation

Which official HTTP operation to run. Accepted values: quote or time_series or eod or
fx_rate or crypto_quote. Default: first listed or instance operation. Example: 'quote'.
Optional.
Allowed values: quote, time_series, eod, fx_rate, and crypto_quote.
Default: first listed or instance operation.

date

Date. Eod can send it as a query parameter. Optional.
Allowed values: text.

end_date

End date. Time_series can send it as a query parameter. Optional.
Allowed values: text.

interval

Bar size. Required on time_series. Accepted: 1min or 5min or 15min or 30min or 45min or
1h or 2h or 4h or 1day or 1week or 1month. Optional here. Required for time_series.
Allowed values: 1min, 5min, 15min, 30min, 45min, 1h, 2h, 4h, 1day, 1week, and 1month.

outputsize

Outputsize. Time_series can send it as a query parameter. Optional.
Allowed values: text.

start_date

Start date. Time_series can send it as a query parameter. Optional.
Allowed values: text.

symbol

Ticker. Required. Stocks: AAPL. FX: USD/EUR. Crypto: BTC/USD. All ops. Optional here.
Required for quote, time_series, eod, fx_rate, and crypto_quote.
Allowed values: text.

timezone

Exchange timezone or UTC. time_series / quote. Example: Exchange or UTC.
https://twelvedata.com/docs Optional.
Allowed values: text.

format

time_series response format. Accepted values: JSON or CSV. Default JSON. Optional.
Allowed values: JSON and CSV.

dp

Decimal places for quote / time_series. Example: 2. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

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

Default operation when input.operation is omitted. Accepted values: quote, time_series,
eod, fx_rate, crypto_quote. Required.
Allowed values: quote, time_series, eod, fx_rate, and crypto_quote.
Default: quote.

Apikey

Provider secret. Bind a StudioQuack secret. Never log, never put on INPUT. Store this as
a credential. Do not send it on the input. Required.
Allowed values: a secret.

Timeout Seconds

Connect+read timeout seconds. Default 25. Keep under the daemon sandbox request budget.
Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Success: {status:'ok',
http_status, data}. Secrets never echoed. Errors raise a workflow error for the error
boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code,
REQUEST_FAILED); secrets are redacted.
