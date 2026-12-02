APILayer

What this node is for

APILayer. Fixer official API via the engine (the operation list). Operations: fixer_latest, fixer_convert, fixer_historical, fixer_timeseries, fixer_fluctuation, fixer_symbols.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting access_key is sent on the query string. The service address starts at https://data.fixer.io/api. Docs: https://fixer.io/documentation. Base https://data.fixer.io/api. The marketplace gateway https://api.apilayer.com and header apikey are deliberately unused. JSONP callback is deliberately unused. Fixer's marketplace page is a separate gateway. This node calls data.fixer.io and sends access_key on the query string. It does not send an apikey header.

The calls you can run

fixer_latest
Fixer latest. Method GET. Path /latest. Query fields: base, symbols, and spread.

fixer_convert
Fixer convert. Method GET. Path /convert. The call requires from, to, and amount. Query fields: from, to, amount, and date.

fixer_historical
Fixer historical. Method GET. Path /{date}. The call requires date. Query fields: base, symbols, and spread.

fixer_timeseries
Fixer timeseries. Method GET. Path /timeseries. The call requires start_date and end_date. Query fields: start_date, end_date, base, symbols, and spread.

fixer_fluctuation
Fixer fluctuation. Method GET. Path /fluctuation. The call requires start_date and end_date. Query fields: start_date, end_date, base, and symbols.

fixer_symbols
Fixer symbols. Method GET. Path /symbols.

Input port: input

This port is required. Send one object. One APILayer request. Set operation plus the fields that operation requires. Delivered as the input. Do not put secrets on this port. Example: {"operation":"fixer_latest"}.

operation
Which official HTTP operation to run. Accepted values: fixer_latest, fixer_convert, fixer_historical, fixer_timeseries, fixer_fluctuation, fixer_symbols. Default: first listed or instance operation. Example: 'fixer_latest'.
Optional.
Allowed values: fixer_latest, fixer_convert, fixer_historical, fixer_timeseries, fixer_fluctuation, or fixer_symbols. Default is first.

amount
Amount to convert for fixer_convert. Example: 10.5.
Optional.
Allowed values: a number. Default is 0.

base
Base currency for fixer_latest. Example: USD.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

date
Historical date YYYY-MM-DD for fixer_historical. Example: 2026-01-15.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

end_date
Range end YYYY-MM-DD for fixer_timeseries.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

from
Source currency for fixer_convert. Example: USD.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

spread
Optional FX spread for convert. Example: 2.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

start_date
Range start YYYY-MM-DD for fixer_timeseries.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

symbols
Comma-separated quote currencies. Example: EUR,GBP.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

to
Target currency for fixer_convert. Example: EUR.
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
Default operation when input.operation is omitted. Accepted values: fixer_latest, fixer_convert, fixer_historical, fixer_timeseries, fixer_fluctuation, fixer_symbols.
Required.
Allowed values: fixer_latest, fixer_convert, fixer_historical, fixer_timeseries, fixer_fluctuation, or fixer_symbols. Default is fixer_latest.

Access Key
Provider secret. the engine auth type query parameter access_key. Bind a StudioQuack secret. Never log, never put on INPUT.
Required.
Allowed values: the secret value.

Timeout Seconds
Connect+read timeout seconds. Default 20. Keep under the daemon sandbox request budget.
Optional.
Allowed values: a number. Default is 20.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
