COINGECKO

What this node is for

Operations: coin_list, coin_get, coin_price, coin_markets, coin_market_chart, coin_ohlc, coin_history. Docs: https://docs.coingecko.com/demo/reference/authentication.

How it works

Calls go to https://api.coingecko.com/api/v3. The node sends the header x-cg-demo-api-key set to the api_key setting, with no scheme added in front. Store it as a secret. It is never logged. Pick an operation, then send the fields that operation needs. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

coin_list
GET /coins/list. Query fields: include_platform.

coin_get
GET /coins/{id}. Requires id. Query fields: localization.

coin_price
GET /simple/price. Requires ids and vs_currencies. Query fields: ids, vs_currencies, and include_24hr_change.

coin_markets
GET /coins/markets. Requires vs_currency. Query fields: vs_currency, per_page, page, and order.

coin_market_chart
GET /coins/{id}/market_chart. Requires id, vs_currency, and days. Query fields: vs_currency and days.

coin_ohlc
GET /coins/{id}/ohlc. Requires id, vs_currency, and days. Query fields: vs_currency and days.

coin_history
GET /coins/{id}/history. Requires id and date. Query fields: date.

Input port: input

This port is required. Send one object. One CoinGecko request. Set operation plus the fields that operation requires.

operation
Which official HTTP operation to run. EXACT values: coin_list, coin_get, coin_price, coin_markets, coin_market_chart, coin_ohlc, coin_history. Default: first listed or instance operation.
Optional.
Default: first.
Allowed values: text.

date
Sent as path, query, or JSON body field date for the selected operation. Omit when unused. Do not put secrets here.
Optional on the form. Required for coin_history.
Allowed values: text.

days
Sent as path, query, or JSON body field days for the selected operation. Omit when unused. Do not put secrets here.
Optional on the form. Required for coin_market_chart and coin_ohlc.
Allowed values: text.

id
Sent as path, query, or JSON body field id for the selected operation. Omit when unused. Do not put secrets here.
Optional on the form. Required for coin_get, coin_market_chart, coin_ohlc, and coin_history.
Allowed values: text.

ids
Sent as path, query, or JSON body field ids for the selected operation. Omit when unused. Do not put secrets here.
Optional on the form. Required for coin_price.
Allowed values: text.

include_24hr_change
Sent as path, query, or JSON body field include_24hr_change for the selected operation. Omit when unused. Do not put secrets here.
Optional.
Also sent on coin_price.
Allowed values: text.

include_platform
Sent as path, query, or JSON body field include_platform for the selected operation. Omit when unused. Do not put secrets here.
Optional.
Also sent on coin_list.
Allowed values: text.

localization
Sent as path, query, or JSON body field localization for the selected operation. Omit when unused. Do not put secrets here.
Optional.
Also sent on coin_get.
Allowed values: text.

order
Sent as path, query, or JSON body field order for the selected operation. Omit when unused. Do not put secrets here.
Optional.
Also sent on coin_markets.
Allowed values: text.

page
Sent as path, query, or JSON body field page for the selected operation. Omit when unused. Do not put secrets here.
Optional.
Also sent on coin_markets.
Allowed values: text.

per_page
Sent as path, query, or JSON body field per_page for the selected operation. Omit when unused. Do not put secrets here.
Optional.
Also sent on coin_markets.
Allowed values: text.

vs_currencies
Sent as path, query, or JSON body field vs_currencies for the selected operation. Omit when unused. Do not put secrets here.
Optional on the form. Required for coin_price.
Allowed values: text.

vs_currency
Sent as path, query, or JSON body field vs_currency for the selected operation. Omit when unused. Do not put secrets here.
Optional on the form. Required for coin_markets, coin_market_chart, and coin_ohlc.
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
Default operation when input.operation is omitted. EXACT: coin_list, coin_get, coin_price, coin_markets, coin_market_chart, coin_ohlc, coin_history.
Required.
Default: coin_list.
Allowed values: coin_list, coin_get, coin_price, coin_markets, coin_market_chart, coin_ohlc, coin_history.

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
