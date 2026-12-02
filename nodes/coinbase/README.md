COINBASE

What this node is for

Official Coinbase Advanced Trade REST v3 (CDP). Docs: https://docs.cdp.coinbase.com/api-reference/advanced-trade-api/rest-api/introduction.

How it works

Use it for Coinbase. Advanced Trade REST v3 (CDP); INTX cutover 2026-09-09. Calls go to https://api.coinbase.com. The node sends an Authorization Bearer header using the api_key setting. Store that value as a secret. It is never logged. Pick an operation, then send the fields that operation needs. trigger does not call the service. It waits for a workflow message on a message start, catch, or boundary event. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

account_list
GET /api/v3/brokerage/accounts.

transaction_list
GET /api/v3/brokerage/orders/historical/fills. Query fields: product_id and limit.

order_create
POST /api/v3/brokerage/orders. Also sends client_order_id, product_id, side, and order_configuration.

order_get
GET /api/v3/brokerage/orders/historical/{id}. Requires id.

price_get
GET /api/v3/brokerage/market/products/{product_id}. Requires product_id.

trigger
This does not call the service. It waits for a workflow message. Use a message start event, a message catch event, or a message boundary event.

Input port: input

This port is required. Send one object. Per-operation fields for Coinbase. Secrets never on this port.

operation
Overrides config operation. EXACT: account_list, transaction_list, order_create, order_get, price_get, trigger. trigger is ingress (workflow message event), not HTTP.
Optional.
Allowed values: text.

id
Resource id when the path uses {id}.
Optional on the form. Required for order_get.
Allowed values: text.

product_id
URL path/query-string/request-body parameter product_id for operations: transaction_list, order_create, price_get. Required by: price_get.
Optional on the form. Required for price_get.
Also sent on transaction_list, order_create, and price_get.
Allowed values: a number.

limit
limit goes on the query string for transaction_list.
Optional.
Also sent on transaction_list.
Allowed values: a number.

client_order_id
client_order_id goes in the request body for order_create.
Optional.
Also sent on order_create.
Allowed values: text.

side
side goes in the request body for order_create.
Optional.
Also sent on order_create.
Allowed values: text.

order_configuration
order_configuration goes in the request body for order_create.
Optional.
Also sent on order_create.
Allowed values: text.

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
HTTP verb to run. EXACT: account_list, transaction_list, order_create, order_get, price_get, trigger. Default account_list.
Required.
Default: account_list.
Allowed values: account_list, transaction_list, order_create, order_get, price_get, trigger.

Api Key
CDP JWT minted outside StudioQuack (engine does not sign with an API secret). Bearer Authorization. Never INPUT, never logged.
Required.
Allowed values: a secret value. It is never logged.

Timeout Seconds
Connect+read timeout seconds. Default 25.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later. The message operation does not use HTTP, so an HTTP status does not apply to it.
