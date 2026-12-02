MARKETSTACK

What this node is for

This node reads marketstack end-of-day prices, exchanges, and tickers from the version 2 API.

How it works

Operations: eod_list, exchange_get, ticker_get. REST v2 (https://api.marketstack.com/v2). The
node sends access_key as a query parameter. Calls go to https://api.marketstack.com/v2. Choose
the operation in settings, or send operation on the input to override it for one run. Fill the
fields that operation needs. Secrets stay in settings. Do not put them on the input.

Operations

eod_list
The call is GET /eod. Required on this operation: symbols. Query fields: symbols, date_from,
date_to, limit, offset.

exchange_get
The call is GET /exchanges/{mic}. Required on this operation: mic.

ticker_get
The call is GET /tickers/{symbol}. Required on this operation: symbol.

Input port: input

This port is required. Send one object. One marketstack request. Set operation plus the fields
that operation requires. Delivered as inputVariables.input. Do not put secrets on this port.
Example: {"operation":"eod_list"}.

operation
Which official HTTP operation to run. Accepted values: eod_list or exchange_get or ticker_get.
Default: first listed or instance operation. Example: 'eod_list'.
Optional. Text. The stored default is first.
Allowed values: eod_list or exchange_get or ticker_get.

date_from
YYYY-MM-DD start for eod_list.
Optional. Text.
Allowed values: text, as described above.

date_to
YYYY-MM-DD end for eod_list.
Optional. Text.
Allowed values: text, as described above.

limit
Page size for eod_list.
Optional. A number.
Allowed values: a number, as described above.

mic
Exchange MIC path for exchange_get. Example: XNAS.
Optional. Text.
Allowed values: text, as described above.

offset
Offset for eod_list.
Optional. A number.
Allowed values: a number, as described above.

symbol
Ticker path for ticker_get. Example: AAPL.
Optional. Text.
Allowed values: text, as described above.

symbols
Comma-separated tickers for eod_list. Official symbols. Example: AAPL,MSFT.
Optional. Text.
Allowed values: text, as described above.

Output port: output

You receive one object on this port. Success: {status:'ok', http_status, data}. Secrets never
echoed. A failed call raises an error the workflow can catch on an error boundary.

status
Exact ok on HTTP 2xx.
Optional. Text.
Allowed values: text, as described above.

http_status
Provider HTTP status code.
Optional. A number.
Allowed values: a number, as described above.

data
Parsed JSON body (or raw text if not JSON). Never includes the API secret.
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. Default operation when input.operation is omitted. Accepted
values: eod_list, exchange_get, ticker_get.
Required. A choice. The stored default is eod_list.
Allowed values: eod_list, exchange_get, ticker_get.

Access Key
The stored name is access_key. Provider secret. this node auth type query. Bind a a secret
stored on the node. Never log, never put on input.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Timeout Seconds
The stored name is timeout_seconds. Connect+read timeout seconds. Default 25. Keep under the
daemon sandbox request budget.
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
