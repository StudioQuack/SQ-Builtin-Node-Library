Polygon.io

What this node is for

Operations: aggregates, ticker_details, snapshot, news. Docs: https://polygon.io/docs/rest/stocks/aggregates/custom-bars. Polygon/Massive terms.

How it works

The node calls https://api.polygon.io. The credential is sent as a bearer token and stays on the node. Do not put it on the input. The default wait is 25 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. aggregates sends GET /v2/aggs/ticker/{ticker}/range/{multiplier}/{timespan}/{from}/{to}. Required fields: ticker, multiplier, timespan, from, to. Query fields: adjusted, limit. ticker_details sends GET /v3/reference/tickers/{ticker}. Required fields: ticker. snapshot sends GET /v2/snapshot/locale/us/markets/stocks/tickers/{ticker}. Required fields: ticker. news sends GET /v2/reference/news. Query fields: ticker, limit.

Input port: input

This port is required. One Polygon.io request. Set operation plus the fields that operation requires. Delivered as the input. Do not put secrets on this port. Example: {"operation":"aggregates"}.

operation

Which official HTTP operation to run. EXACT values: aggregates, ticker_details, snapshot, news. Default: first listed or instance operation. Example: 'aggregates'.
Text. Optional.

adjusted

Sent as path, query, or JSON body field adjusted for the selected operation. Omit when unused. Do not put secrets here.
Text. Optional. Used by aggregates.

from

aggregates: path segment YYYY-MM-DD (e.g. 2024-01-02). Other ops: omit when unused.
Text. Optional. Required for aggregates.

limit

Sent as path, query, or JSON body field limit for the selected operation. Omit when unused. Do not put secrets here.
Text. Optional. Used by aggregates, news.

multiplier

Sent as path, query, or JSON body field multiplier for the selected operation. Omit when unused. Do not put secrets here.
Text. Optional. Required for aggregates.

ticker

Sent as path, query, or JSON body field ticker for the selected operation. Omit when unused. Do not put secrets here.
Text. Optional. Required for aggregates, ticker_details, snapshot.

timespan

Sent as path, query, or JSON body field timespan for the selected operation. Omit when unused. Do not put secrets here.
Text. Optional. Required for aggregates.

to

aggregates: path segment YYYY-MM-DD. Must not be before from. Other ops: omit when unused.
Text. Optional. Required for aggregates.

Output port: output

This port is required. Success: {status:'ok', http_status, data}. Secrets never echoed. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted.

status

Exact ok on HTTP 2xx.
Text. Optional.

http_status

Provider HTTP status code.
Number. Optional. Default: 0.

data

Parsed JSON body (or raw text if not JSON). Never includes the API secret.
Object. Optional.

Settings

Operation

Default operation when input.operation is omitted. EXACT: aggregates, ticker_details, snapshot, news.
Stored as operation. Required. Choice. Default: aggregates. Allowed values: aggregates, ticker_details, snapshot, news.

Api Key

Provider secret. this node auth type bearer. Bind a StudioQuack secret. Never log, never put on INPUT.
Stored as api_key. Required. Secret.

Timeout Seconds

Connect+read timeout seconds. Default 25. Keep under the daemon sandbox request budget.
Stored as timeout_seconds. Optional. Number. Default: 25.

When the call fails

Success: {status:'ok', http_status, data}. Secrets never echoed. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
