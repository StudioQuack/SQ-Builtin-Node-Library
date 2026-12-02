Alpha Vantage

What this node is for

Alpha Vantage official API via the engine (the operation list). Operations: quote, time_series_intraday, time_series_daily, time_series_weekly, search, fx_rate, crypto_daily.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting apikey is sent on the query string. The service address starts at https://www.alphavantage.co. Docs: https://www.alphavantage.co/documentation/. Alpha Vantage terms. Free key: 25 requests/day (https://www.alphavantage.co/support/). TIME_SERIES_INTRADAY is Premium.

The calls you can run

quote
Quote. Method GET. Path /query?function=GLOBAL_QUOTE. The call requires symbol. Query fields: symbol and datatype.

time_series_intraday
Time series intraday. Method GET. Path /query?function=TIME_SERIES_INTRADAY. The call requires symbol and interval. Query fields: symbol, interval, outputsize, and datatype.

time_series_daily
Time series daily. Method GET. Path /query?function=TIME_SERIES_DAILY. The call requires symbol. Query fields: symbol, outputsize, and datatype.

time_series_weekly
Time series weekly. Method GET. Path /query?function=TIME_SERIES_WEEKLY. The call requires symbol. Query fields: symbol and datatype.

search
Search. Method GET. Path /query?function=SYMBOL_SEARCH. The call requires keywords. Query fields: keywords.

fx_rate
Fx rate. Method GET. Path /query?function=CURRENCY_EXCHANGE_RATE. The call requires from_currency and to_currency. Query fields: from_currency and to_currency.

crypto_daily
Crypto daily. Method GET. Path /query?function=DIGITAL_CURRENCY_DAILY. The call requires symbol and market. Query fields: symbol and market.

Input port: input

This port is required. Send one object. One Alpha Vantage request. Set operation plus the fields that operation requires. Delivered as the input. Do not put secrets on this port. Example: {"operation":"quote"}.

operation
Which official HTTP operation to run. Accepted values: quote, time_series_intraday, time_series_daily, time_series_weekly, search, fx_rate, crypto_daily. Default: first listed or instance operation. Example: 'quote'.
Optional.
Allowed values: quote, time_series_intraday, time_series_daily, time_series_weekly, search, fx_rate, or crypto_daily. Default is first.

datatype
Response datatype.
Optional.
Allowed values: json or csv. Leave it empty when you do not need it.

from_currency
From currency for fx. Example: USD.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

interval
TIME_SERIES_INTRADAY interval.
Optional.
Allowed values: 1min, 5min, 15min, 30min, or 60min. Leave it empty when you do not need it.

keywords
Symbol search keywords. Example: microsoft.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

market
Crypto market quote currency. Example: USD.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

outputsize
TIME_SERIES_INTRADAY / DAILY outputsize.
Optional.
Allowed values: compact or full. Leave it empty when you do not need it.

symbol
Ticker for quote / time_series_ / symbol_search. Example: IBM.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

to_currency
To currency for fx. Example: EUR.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. Success: {status:'ok', http_status, data}. Secrets never echoed. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact ok on HTTP 2xx.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Provider HTTP status code.
Optional.
Allowed values: a number. Default is 0.

data
Parsed JSON body (or raw text if not JSON). Never includes the API secret.
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Default operation when input.operation is omitted. Accepted values: quote, time_series_intraday, time_series_daily, time_series_weekly, search, fx_rate, crypto_daily.
Required.
Allowed values: quote, time_series_intraday, time_series_daily, time_series_weekly, search, fx_rate, or crypto_daily. Default is quote.

apikey
Provider secret. the engine auth type query. Bind a StudioQuack secret. Never log, never put on INPUT.
Required.
Allowed values: the secret value.

Timeout Seconds
Connect+read timeout seconds. Default 25. Keep under the daemon sandbox request budget.
Optional.
Allowed values: a number. Default is 25.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
