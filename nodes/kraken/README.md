KRAKEN

What this node is for

Use Kraken for Kraken REST 0. One node; operations via operation.

How it works

Crypto exchange ToS; geo KYC. Not investment advice. The node sends api_key on the API-Key
header. Calls go to https://api.kraken.com. Choose the operation in settings, or send operation
on the input to override it for one run. Fill the fields that operation needs. Secrets stay in
settings. Do not put them on the input.

Operations

ticker
The call is GET /0/public/Ticker. This operation does not mark an extra required field beyond
the credential and the operation name. Query fields: pair.

ohlc
The call is GET /0/public/OHLC. This operation does not mark an extra required field beyond the
credential and the operation name. Query fields: pair, interval.

balance
The call is POST /0/private/Balance. This operation does not mark an extra required field beyond
the credential and the operation name. Body fields: nonce.

add_order
The call is POST /0/private/AddOrder. This operation does not mark an extra required field
beyond the credential and the operation name. Body fields: nonce, ordertype, type, volume, pair.

cancel_order
The call is POST /0/private/CancelOrder. This operation does not mark an extra required field
beyond the credential and the operation name. Body fields: nonce, txid.

ledgers
The call is POST /0/private/Ledgers. This operation does not mark an extra required field beyond
the credential and the operation name. Body fields: nonce.

Input port: input

This port is required. Send one object. Per-operation fields for Kraken. Secrets never on this
port.

operation
Overrides settings operation. Accepted values: ticker or ohlc or balance or add_order or
cancel_order or ledgers. trigger is ingress (BPMN message event), not HTTP.
Optional. Text. The stored default is ticker.
Allowed values: ticker or ohlc or balance or add_order or cancel_order or ledgers.

pair
Asset pair for ticker / ohlc / add_order. Example: XBTUSD.
Optional. Text.
Allowed values: text, as described above.

interval
OHLC interval minutes. Official interval. Typical: 1 or 5 or 15 or 60 or 1440.
Optional. A number.
Allowed values: a number, as described above.

nonce
Increasing nonce for private POSTs (balance, add_order, cancel_order, ledgers). Kraken also
requires API-Sign HMAC which this handler cannot compute, private ops will 401 without an
external signer.
Optional. Text.
Allowed values: text, as described above.

ordertype
add_order ordertype. Accepted values: market or limit or stop-loss or take-profit or
stop-loss-limit or take-profit-limit.
Optional. Text.
Allowed values: market or limit or stop-loss or take-profit or stop-loss-limit or
take-profit-limit.

type
add_order side. Accepted values: buy or sell.
Optional. Text.
Allowed values: buy or sell.

volume
Order volume in base currency for add_order. Example: 0.01.
Optional. Text.
Allowed values: text, as described above.

txid
Transaction id for cancel_order.
Optional. Text.
Allowed values: text, as described above.

Output port: output

You receive one object on this port. this node result: {status,http_status,data}. A failed call
raises an error the workflow can catch on an error boundary.

status
ok on HTTP 2xx.
Optional. Text.
Allowed values: text, as described above.

http_status
Upstream HTTP status.
Optional. A number.
Allowed values: a number, as described above.

data
Parsed JSON body. Never secrets or PAN.
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. HTTP verb to run. Accepted values: ticker or ohlc or balance or
add_order or cancel_order or ledgers. Default ticker. operation=trigger is kind:ingress, it does
not open a socket. Use a BPMN message start / catch / boundary event; StudioQuack webhook
ingress correlates onto those events. There is no Webhook node.
Required. A choice. The stored default is ticker.
Allowed values: ticker, ohlc, balance, add_order, cancel_order, ledgers.

Api Key
The stored name is api_key. Kraken API-Key header. a secret stored on the node. Never input,
never logged. Private endpoints also require API-Sign (HMAC of the private secret); this node
cannot HMAC, so signed private methods cannot work.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Timeout Seconds
The stored name is timeout_seconds. Connect+read timeout seconds. Default 25.
Optional. A number. The stored default is 25.
Allowed values: a number, as described above.

When the call fails

On success, status is ok. data is the payload when the operation returns one. http_status is
present when the call used HTTP, and it is absent for work that stays inside the workflow. A
failed call raises an error the workflow can catch on an error boundary. Look for INVALID_INPUT
when a required field is missing or a value is not allowed, AUTH_FAILED when the credential was
rejected, RATE_LIMITED when the service is throttling, HTTP_ followed by the status when the
service returned an error status, REQUEST_FAILED when the call could not be completed. The error
does not include secrets. Check the operation, the required fields for that operation, the
credential, and the identifiers the call needs, such as an id or a host. If the service returns
a message inside data, read that message before you retry. If the status is unauthorized or
forbidden, replace the credential in settings. Do not paste it into the input.
