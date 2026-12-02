Alpaca

What this node is for

Alpaca, Alpaca Trading API v2 + Market Data. Official Alpaca Trading API v2 + Market Data. Docs: https://docs.alpaca.markets.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting api_key_id is sent in the APCA-API-KEY-ID header. The service address starts at https://{environment}. Every call also sends APCA-API-SECRET-KEY set to {api_secret}. One node; operations via operation. operation=trigger is kind:ingress. Not unlicensed advisory. Paper host is default; live is api.alpaca.markets. DO NOT BUILD trade-updates WebSocket; trigger is workflow ingress. bars uses per-op baseUrl https://data.alpaca.markets.

The calls you can run

account_get
Account get. Method GET. Path /v2/account.

order_create
Order create. Method POST. Path /v2/orders. Body fields: symbol, qty, side, type, and time_in_force.

order_get
Order get. Method GET. Path /v2/orders/{id}. The call requires id.

order_cancel
Order cancel. Method DELETE. Path /v2/orders/{id}. The call requires id.

position_list
Position list. Method GET. Path /v2/positions.

bars
Bars. Method GET. Path /v2/stocks/{symbol}/bars. The call requires symbol. Query fields: timeframe and limit.

clock
Clock. Method GET. Path /v2/clock.

trigger
Trigger. This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. Per-operation fields for Alpaca. Secrets never on this port.

operation
Overrides config operation. Accepted values: account_get, order_create, order_get, order_cancel, position_list, bars, clock, trigger. trigger is ingress (workflow message event), not HTTP.
Optional.
Allowed values: account_get, order_create, order_get, order_cancel, position_list, bars, clock, or trigger. Default is account_get.

id
Resource id when the path uses {id}.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

symbol
Ticker for order_create and bars. Example: AAPL.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

qty
Order quantity for order_create. Example: 1.
Optional.
Allowed values: a number. Leave it empty when you do not need it.

side
Order_create side.
Optional.
Allowed values: buy or sell. Leave it empty when you do not need it.

type
Order_create type.
Optional.
Allowed values: market, limit, stop, stop_limit, or trailing_stop. Leave it empty when you do not need it.

time_in_force
Order_create time_in_force.
Optional.
Allowed values: day, gtc, opg, cls, ioc, or fok. Leave it empty when you do not need it.

timeframe
Bars timeframe. Example: 1Day, 1Hour, 1Min.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

limit
Query-string parameter limit for operation: bars.
Optional.
Allowed values: a number. Leave it empty when you do not need it.

environment
Trading API host. Paper: paper-api.alpaca.markets; live: api.alpaca.markets.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. the engine result: {status,http_status,data}. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Ok on HTTP 2xx.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Upstream HTTP status.
Optional.
Allowed values: a number. Default is 0.

data
Parsed JSON body. Never secrets or PAN.
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
HTTP verb to run. Accepted values: account_get, order_create, order_get, order_cancel, position_list, bars, clock, trigger. Default account_get. operation=trigger is kind:ingress, it does not open its own listener. Use a workflow message start / catch / boundary event; StudioQuack webhook ingress correlates onto those events. There is no Webhook node.
Required.
Allowed values: account_get, order_create, order_get, order_cancel, position_list, bars, clock, or trigger. Default is account_get.

Api Key Id
Alpaca credential (header APCA-API-KEY-ID). StudioQuack secret. Never INPUT, never logged.
Required.
Allowed values: the secret value.

Api Secret
APCA-API-SECRET-KEY. Sent via extra headers on every request together with APCA-API-KEY-ID.
Required.
Allowed values: the secret value.

environment
Paper trading (paper-api.alpaca.markets) or live (api.alpaca.markets).
Optional.
Allowed values: paper-api.alpaca.markets or api.alpaca.markets. Default is paper-api.alpaca.markets.

Timeout Seconds
Connect+read timeout seconds. Default 25.
Optional.
Allowed values: a number. Default is 25.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
