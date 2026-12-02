COINGECKO

What this node is for

This node is for CoinGecko. CoinGecko.
Operations: coin_list, coin_get, coin_price, coin_markets, coin_market_chart, coin_ohlc, coin_history.
Docs: https://docs.coingecko.com/demo/reference/authentication.
CoinGecko API terms.
Demo host https://api.coingecko.com/api/v3 + header x-cg-demo-api-key.
Events endpoints omitted (deprecated).
CoinGecko Pro uses the host pro-api.coingecko.com. This node calls the demo host api.coingecko.com and sends the key in the header x-cg-demo-api-key. That is what the product sends.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting api_key is sent on the x-cg-demo-api-key header.
The base address is https://api.coingecko.com/api/v3.

Operations

coin_list
GET https://api.coingecko.com/api/v3/coins/list
Required fields: none.
Query fields: include_platform.

coin_get
GET https://api.coingecko.com/api/v3/coins/{id}
Required fields: id.
Query fields: localization.

coin_price
GET https://api.coingecko.com/api/v3/simple/price
Required fields: ids, vs_currencies.
Query fields: ids, vs_currencies, include_24hr_change.

coin_markets
GET https://api.coingecko.com/api/v3/coins/markets
Required fields: vs_currency.
Query fields: vs_currency, per_page, page, order.

coin_market_chart
GET https://api.coingecko.com/api/v3/coins/{id}/market_chart
Required fields: id, vs_currency, days.
Query fields: vs_currency, days.

coin_ohlc
GET https://api.coingecko.com/api/v3/coins/{id}/ohlc
Required fields: id, vs_currency, days.
Query fields: vs_currency, days.

coin_history
GET https://api.coingecko.com/api/v3/coins/{id}/history
Required fields: id, date.
Query fields: date.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
One CoinGecko request.
Set operation plus the fields that operation requires.

operation
Optional. Text. Which official HTTP operation to run. Default: first listed or instance operation. Example: 'coin_list'.
Allowed values:
coin_list
coin_get
coin_price
coin_markets
coin_market_chart
coin_ohlc
coin_history
Leave this blank to use the Operation setting.

date
Optional. Text. The calendar date for coin history. Required for coin history. This node sends the text you set.
Allowed values: The date text that operation expects.
Required when the operation is coin_history.

days
Optional. Text. How many days of history for market chart and ohlc. Required for those two operations. This node sends the text you set.
Allowed values: The days value CoinGecko documents for that endpoint.
Required when the operation is coin_market_chart or coin_ohlc.

id
Optional. Text. The coin id, such as bitcoin. Required for coin get, market chart, ohlc, and history.
Allowed values: A coin id from coin list.
Required when the operation is coin_get, coin_market_chart, coin_ohlc, or coin_history.

ids
Optional. Text. Coin ids separated by commas, such as bitcoin,ethereum. Required for coin price.
Allowed values: Comma-separated coin ids.
Required when the operation is coin_price.

include_24hr_change
Optional. Text. Whether coin price should include the 24 hour change. CoinGecko uses true or false. Its own default is false.
Allowed values: true or false.
Also sent on coin_price as query.

include_platform
Optional. Text. Whether coin list should include platform contract addresses. Use true or false.
Allowed values: true or false.
Also sent on coin_list as query.

localization
Optional. Text. Whether coin get should include translated names. Use true or false.
Allowed values: true or false.
Also sent on coin_get as query.

order
Optional. Text. How to sort coin markets. CoinGecko's own default is market_cap_desc.
Allowed values: market_cap_asc, market_cap_desc, volume_asc, volume_desc, id_asc, or id_desc.
Also sent on coin_markets as query.

page
Optional. Text. Which markets page to return. CoinGecko's own default is 1.
Allowed values: A whole number starting at 1.
Also sent on coin_markets as query.

per_page
Optional. Text. How many coins on one markets page. CoinGecko allows from 1 to 250. Its own default is 100.
Allowed values: A whole number from 1 to 250.
Also sent on coin_markets as query.

vs_currencies
Optional. Text. Target currencies separated by commas, such as usd,eur. Required for coin price.
Allowed values: Comma-separated currency codes.
Required when the operation is coin_price.

vs_currency
Optional. Text. The target currency, such as usd. Required for markets, market chart, and ohlc.
Allowed values: A currency code such as usd.
Required when the operation is coin_markets, coin_market_chart, or coin_ohlc.

Output port: output

This port is required. You receive one object when the call succeeds.
Success: {status:'ok', http_status, data}.
Secrets never echoed.

status
Returned when the call succeeds. Text. The node passes this value through.
Allowed values: ok on HTTP 2xx.

http_status
Returned when the call succeeds. A number. Provider HTTP status code.
Allowed values: a number.

data
Returned when the call succeeds. An object. Parsed JSON body (or raw text if not JSON). Never includes the API secret.
Allowed values: an object.

Settings

Operation
Required. A choice. Default operation when input.operation is omitted. EXACT: coin_list, coin_get, coin_price, coin_markets, coin_market_chart, coin_ohlc, coin_history.
Allowed values:
coin_list
coin_get
coin_price
coin_markets
coin_market_chart
coin_ohlc
coin_history
Default: coin_list.

Api Key
Required. Secret text. Provider secret. Bind a StudioQuack secret. Never log, never put on INPUT.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Timeout Seconds
Optional. A number. Connect+read timeout seconds. Default 25. Keep under the daemon sandbox request budget.
Allowed values: a number.
Default: 25.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
