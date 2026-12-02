ProfitWell

What this node is for

Official ProfitWell Metrics API v2 (Paddle-owned). Docs: https://profitwellapiv2.docs.apiary.io/, setup: https://www.paddle.com/help/profitwell-metrics/setup/get-started/profit-well-api. One node; operations via operation.

How it works

The node calls https://api.profitwell.com/v2. The secret is sent in the Authorization header and stays on the node. The header value has no extra prefix. Do not put it on the input. The default wait is 25 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. metric_get sends GET /metrics/. Query fields: day. plan_list sends GET /metrics/plans/. transaction_list sends GET /metrics/transactions/. Query fields: start_date.

Input port: input

This port is required. Per-operation fields for ProfitWell. Secrets never on this port.

operation

Overrides config operation. EXACT: metric_get, plan_list, transaction_list. trigger is ingress (BPMN message event), not HTTP.
Text. Optional. Default: metric_get.

body

Request payload object for create/update-style calls when an operation accepts a JSON body. Example: {"email":"a@b.com"}.
Object. Optional.

day

Query-string parameter day for operation: metric_get.
Text. Optional. Used by metric_get.

start_date

Query-string parameter start_date for operation: transaction_list.
Text. Optional. Used by transaction_list.

Output port: output

This port is required. this node result: {status,http_status,data}. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted.

status

ok on HTTP 2xx.
Text. Optional.

http_status

Upstream HTTP status.
Number. Optional. Default: 0.

data

Parsed JSON body. Never secrets or PAN.
Object. Optional.

Settings

Operation

HTTP verb to run. EXACT: metric_get, plan_list, transaction_list. Default metric_get. operation=trigger is kind:ingress, it does not open a socket. Use a BPMN message start / catch / boundary event; StudioQuack webhook ingress correlates onto those events. There is no Webhook node.
Stored as operation. Required. Choice. Default: metric_get. Allowed values: metric_get, plan_list, transaction_list.

Api Token

ProfitWell credential (header Authorization). StudioQuack secret. Never INPUT, never logged.
Stored as api_token. Required. Secret.

Body

Request payload object for create/update-style calls when an operation accepts a JSON body. Example: {"email":"a@b.com"}.
Stored as body. Optional. Object. Default: {}.

Timeout Seconds

Connect+read timeout seconds. Default 25.
Stored as timeout_seconds. Optional. Number. Default: 25.

When the call fails

this node result: {status,http_status,data}. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
