BINANCE

What this node is for

Binance Spot REST (https://api.binance.{site}). Docs: https://developers.binance.com/docs/binance-spot-api-docs/rest-api Header X-MBX-APIKEY.

How it works

Use it for Binance. Binance Spot REST /api/v3. Calls go to https://api.binance.{site}. A name in braces is filled from the setting with that name. The node sends the header X-MBX-APIKEY set to the api_key setting, with no scheme added in front. Store it as a secret. It is never logged. Pick an operation, then send the fields that operation needs. trigger does not call the service. It waits for a workflow message on a message start, catch, or boundary event. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

ticker
GET /api/v3/ticker/price. Query fields: symbol and symbols.

klines
GET /api/v3/klines. Requires symbol and interval. Query fields: symbol, interval, limit, startTime, and endTime.

account
GET /api/v3/account. Query fields: timestamp, signature, and recvWindow.

order_create
POST /api/v3/order. Query fields: symbol, side, type, quantity, quoteOrderQty, price, and 6 more.

order_cancel
DELETE /api/v3/order. Query fields: symbol, orderId, origClientOrderId, timestamp, signature, and recvWindow.

order_get
GET /api/v3/order. Query fields: symbol, orderId, origClientOrderId, timestamp, signature, and recvWindow.

listen_key
POST /api/v3/userDataStream.

trigger
This does not call the service. It waits for a workflow message. Use a message start event, a message catch event, or a message boundary event.

Input port: input

This port is required. Send one object. Per-operation fields for Binance. Secrets never on this port.

operation
Official Binance Spot REST verb. EXACT: ticker, klines, account, order_create, order_cancel, order_get, listen_key, trigger. Example: order_create.
Optional.
Allowed values: text.

symbol
Trading pair. ticker, klines, order_. Example: BTCUSDT.
Optional on the form. Required for klines.
Also sent on ticker, klines, order_create, order_cancel, and order_get.
Allowed values: text.

interval
klines interval. EXACT: 1s, 1m, 3m, 5m, 15m, 30m, 1h, 2h, 4h, 6h, 8h, 12h, 1d, 3d, 1w, 1M. Example: 1h.
Optional on the form. Required for klines.
Allowed values: text.

limit
klines limit (max 1000). Example: 100.
Optional.
Also sent on klines.
Allowed values: a number.

timestamp
Signed-request timestamp (epoch ms). this node does not mint this; caller must set it.
Optional.
Also sent on account, order_create, order_cancel, and order_get.
Allowed values: a number.

signature
Signed-request HMAC SHA256 signature. this node cannot sign; caller must compute it. Never log.
Optional.
Also sent on account, order_create, order_cancel, and order_get.
Allowed values: text.

side
order_create side. EXACT: BUY, SELL.
Optional.
Also sent on order_create.
Allowed values: text.

type
order_create type. EXACT: LIMIT, MARKET, STOP_LOSS, STOP_LOSS_LIMIT, TAKE_PROFIT, TAKE_PROFIT_LIMIT, LIMIT_MAKER. Example: LIMIT.
Optional.
Also sent on order_create.
Allowed values: text.

quantity
order_create quantity (base qty). Example: 0.001.
Optional.
Also sent on order_create.
Allowed values: text.

orderId
order_cancel / order_get exchange order id.
Optional.
Also sent on order_cancel and order_get.
Allowed values: text.

symbols
ticker query symbols JSON array of symbols. Example: ["BTCUSDT","ETHUSDT"].
Optional.
Also sent on ticker.
Allowed values: text.

startTime
klines startTime (epoch ms).
Optional.
Also sent on klines.
Allowed values: a number.

endTime
klines endTime (epoch ms).
Optional.
Also sent on klines.
Allowed values: a number.

quoteOrderQty
order_create MARKET quoteOrderQty (quote qty). Example: 20.
Optional.
Also sent on order_create.
Allowed values: text.

price
order_create LIMIT/stop price. Example: 68000.
Optional.
Also sent on order_create.
Allowed values: text.

timeInForce
order_create timeInForce (required for LIMIT). EXACT: GTC, IOC, FOK. Example: GTC.
Optional.
Also sent on order_create.
Allowed values: text.

newClientOrderId
order_create client order id.
Optional.
Also sent on order_create.
Allowed values: text.

origClientOrderId
order_cancel / order_get alternative to orderId.
Optional.
Also sent on order_cancel and order_get.
Allowed values: text.

stopPrice
order_create stop-loss / take-profit stopPrice.
Optional.
Also sent on order_create.
Allowed values: text.

recvWindow
Signed-request recvWindow ms (max 60000). Example: 5000.
Optional.
Also sent on account, order_create, order_cancel, and order_get.
Allowed values: a number.

Output port: output

You receive this object when the call succeeds. this node result: {status,http_status,data}. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ and the status code, REQUEST_FAILED); secrets are redacted.

status
ok on HTTP 2xx.
Optional.
Allowed values: text.

http_status
Upstream HTTP status.
Optional.
Allowed values: a number.

data
Parsed JSON body. Never secrets or PAN.
Optional.
Allowed values: an object.

Settings

Operation
HTTP verb to run. EXACT: ticker, klines, account, order_create, order_cancel, order_get, listen_key, trigger. Default ticker.
Required.
Default: ticker.
Allowed values: ticker, klines, account, order_create, order_cancel, order_get, listen_key, trigger.

Api Key
Binance credential (header X-MBX-APIKEY). StudioQuack secret. Never INPUT, never logged.
Required.
Allowed values: a secret value. It is never logged.

Site
Host TLD substituted into https://api.binance.{site}. Use com (global) or us (Binance.US). TR is not api.binance.tr.
Optional.
Default: com.
Allowed values: text.

Timeout Seconds
Connect+read timeout seconds. Default 25.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later. The message operation does not use HTTP, so an HTTP status does not apply to it.
