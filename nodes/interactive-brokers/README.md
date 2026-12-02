INTERACTIVE BROKERS

What this node is for

This node reads an account summary and positions, places or cancels an order, and requests market data through the Interactive Brokers Client Portal Web API. You set the gateway address. These calls do not add an authorization header of their own. The gateway session has to already be authenticated. Use a workflow message start / catch / boundary event; StudioQuack webhook ingress correlates onto those events. DO NOT BUILD unofficial gateways or TWS socket as this HTTP node.

How it works

The node calls the address in settings. The address shape is {base_url}. These calls do not send an authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port. Listen operations do not call the provider. An incoming webhook starts the workflow, and the event is on the output port.

account_summary
Sends GET {base_url}/portfolio/accounts. No input field is required beyond the settings.

place_order
Sends POST {base_url}/iserver/account/{accountId}/orders. You must send accountId.

cancel_order
Sends DELETE {base_url}/iserver/account/{accountId}/order/{orderId}. You must send accountId and orderId.

positions
Sends GET {base_url}/portfolio/{accountId}/positions/0. You must send accountId.

market_data
Sends GET {base_url}/iserver/marketdata/snapshot. No input field is required beyond the settings.

trigger
Incoming webhook. The node does not call the provider. Set the webhook key and the provider secret in settings. The event arrives on the output port.

Input port: input

This port is required. Send one object. Per-operation fields for Interactive Brokers. Secrets never on this port.

operation
Overrides config operation. EXACT: account_summary or place_order or cancel_order or positions or market_data or trigger. trigger is ingress (workflow message event), not HTTP.
Optional. Text.
Allowed values: account_summary, place_order, cancel_order, positions, market_data, or trigger.

base_url
Client Portal Gateway or api.ibkr.com host origin including path prefix. Example: https://localhost:5000/v1/api.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

accountId
The node sends it in the URL path for place_order, cancel_order, or positions. Leave it blank to omit it.
Optional. Text. Required when you run place_order, cancel_order, or positions.
Allowed values: Text this field accepts. Leave it empty to omit it.

orders
place_order body.orders, list of {conid, orderType, side, tif, quantity, price?}. EXACT orderType: MKT or LMT or STP or STP_LIMIT or MIDPRICE. side: BUY or SELL. tif: DAY or GTC or IOC or OPG. The engine cannot flatten a single order (orders is an array). Example: [{"conid":265598,"orderType":"MKT","side":"BUY","tif":"DAY","quantity":1}].
Optional. List.
Allowed values: A list. Leave it empty to omit it.

orderId
The node sends it in the URL path for cancel_order. Leave it blank to omit it.
Optional. Text. Required when you run cancel_order.
Allowed values: Text this field accepts. Leave it empty to omit it.

conids
The node sends it in the query string for market_data. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

fields
market_data query fields, comma-separated IBKR field ids (e.g. 31,84,86). Example: 31,84.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. the connector result: {status,http_status,data}. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
ok on HTTP 2xx.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

http_status
Upstream HTTP status.
Present when the result includes it. Number.
Allowed values: A number.

data
Parsed JSON body. Never secrets or PAN.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
HTTP verb to run. EXACT: account_summary or place_order or cancel_order or positions or market_data or trigger. Default account_summary. operation=trigger is an incoming event, it does not open a socket. Use a workflow message start / catch / boundary event; StudioQuack webhook ingress correlates onto those events. There is no Webhook node.
Required. Choice. Default is account_summary.
Allowed values: account_summary, place_order, cancel_order, positions, market_data, or trigger.

Default account
Default IBKR accountId when input is empty (place_order / cancel_order / positions).
Optional. Text. Required when you run place_order, cancel_order, or positions.
Allowed values: Text this field accepts. Leave it empty to omit it.

Base Url
Stored as base_url. Client Portal Gateway or api.ibkr.com host origin including path prefix. Example: https://localhost:5000/v1/api.
Optional. Text. Default is https://localhost:5000/v1/api.
Allowed values: Text this field accepts. Leave it empty to omit it.

Timeout Seconds
Stored as timeout_seconds. Connect+read timeout seconds. Default 25.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
