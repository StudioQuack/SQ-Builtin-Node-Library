COINMARKETCAP

What this node is for

Operations: listings_latest, quotes_latest, info, global_metrics. Docs: https://coinmarketcap.com/api/documentation/guides/quick-start.

How it works

Calls go to https://pro-api.coinmarketcap.com. The node sends the header X-CMC_PRO_API_KEY set to the api_key setting, with no scheme added in front. Store it as a secret. It is never logged. Pick an operation, then send the fields that operation needs. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

listings_latest
GET /v1/cryptocurrency/listings/latest. Query fields: start, limit, and convert.

quotes_latest
GET /v2/cryptocurrency/quotes/latest. Requires symbol. Query fields: symbol and convert.

info
GET /v2/cryptocurrency/info. Requires symbol. Query fields: symbol.

global_metrics
GET /v1/global-metrics/quotes/latest. Query fields: convert.

Input port: input

This port is required. Send one object. One CoinMarketCap request. Set operation plus the fields that operation requires.

operation
Which official HTTP operation to run. EXACT values: listings_latest, quotes_latest, info, global_metrics. Default: first listed or instance operation.
Optional.
Default: first.
Allowed values: text.

convert
Sent as path, query, or JSON body field convert for the selected operation. Omit when unused. Do not put secrets here.
Optional.
Also sent on listings_latest, quotes_latest, and global_metrics.
Allowed values: text.

limit
Sent as path, query, or JSON body field limit for the selected operation. Omit when unused. Do not put secrets here.
Optional.
Also sent on listings_latest.
Allowed values: text.

start
Sent as path, query, or JSON body field start for the selected operation. Omit when unused. Do not put secrets here.
Optional.
Also sent on listings_latest.
Allowed values: text.

symbol
Sent as path, query, or JSON body field symbol for the selected operation. Omit when unused. Do not put secrets here.
Optional on the form. Required for quotes_latest and info.
Allowed values: text.

Output port: output

You receive this object when the call succeeds. Success: {status:'ok', http_status, data}. Secrets never echoed.

status
Exact ok on HTTP 2xx.
Optional.
Allowed values: text.

http_status
Provider HTTP status code.
Optional.
Allowed values: a number.

data
Parsed JSON body (or raw text if not JSON). Never includes the API secret.
Optional.
Allowed values: an object.

Settings

Operation
Default operation when input.operation is omitted. EXACT: listings_latest, quotes_latest, info, global_metrics.
Required.
Default: listings_latest.
Allowed values: listings_latest, quotes_latest, info, global_metrics.

Api Key
Provider secret. this node auth type header. Bind a StudioQuack secret.
Required.
Allowed values: a secret value. It is never logged.

Timeout Seconds
Connect+read timeout seconds. Default 25. Keep under the daemon sandbox request budget.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later.
