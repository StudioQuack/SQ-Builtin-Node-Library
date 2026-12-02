PayPal

What this node is for

Official PayPal REST Orders v2 + Payouts v1 + Payments captures. Docs: https://developer.paypal.com/docs/api/orders/v2/. One node; operations via operation.

How it works

The node calls https://{environment}. The credential is sent as a bearer token and stays on the node. Do not put it on the input. The default wait is 25 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. order_create sends POST /v2/checkout/orders. Required fields: intent, purchase_units. Body fields: intent, purchase_units, payer, payment_source, application_context. order_capture sends POST /v2/checkout/orders/{id}/capture. Required fields: id. refund sends POST /v2/payments/captures/{id}/refund. Required fields: id. Body fields: amount, invoice_id, note_to_payer. payout_create sends POST /v1/payments/payouts. Body fields: sender_batch_header, items. payout_get sends GET /v1/payments/payouts/{payout_batch_id}. Required fields: payout_batch_id. payout_item_get sends GET /v1/payments/payouts-item/{payout_item_id}. Required fields: payout_item_id. payout_item_cancel sends POST /v1/payments/payouts-item/{payout_item_id}/cancel. Required fields: payout_item_id.

trigger does not call the service over HTTP. It receives an inbound event. Start the workflow from a message event. The input port is not the HTTP request for that run.

Input port: input

This port is required. Per-operation fields for PayPal. Secrets never on this port. HARD PCI: cardholder data never enters the graph. Use processor tokens (pm_, nonce, encryptedCard, vault id) only. Never PAN, CVC, track data, or raw bank account numbers on INPUT/OUTPUT/logs. API keys are StudioQuack password secrets.

operation

Overrides config operation. EXACT: order_create, order_capture, refund, payout_create, payout_get, payout_item_get, payout_item_cancel, trigger. trigger (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port).
Text. Optional. Default: order_create.

environment

api-m.sandbox.paypal.com vs api-m.paypal.com. Substituted into baseUrl as https://{environment}.
Text. Optional. Default: api-m.paypal.com.

id

Resource id when the path uses {id}.
Text. Optional. Required for order_capture, refund.

intent

order_create: CAPTURE, AUTHORIZE. Required.
Text. Optional. Required for order_create.

purchase_units

order_create: purchase units, e.g. [{"amount":{"currency_code":"USD","value":"10.00"}}]. Required.
List. Optional. Required for order_create.

payer

order_create optional payer {name, email_address}. Example: {"email_address":"ada@example.com"}.
Object. Optional. Used by order_create.

payment_source

order_create payment_source (paypal, card token, never PAN).
Object. Optional. Used by order_create.

application_context

order_create {return_url, cancel_url, brand_name, user_action}. Example: {"user_action":"PAY_NOW"}.
Object. Optional. Used by order_create.

invoice_id

refund invoice id. Example: INV-1001.
Text. Optional. Used by refund.

note_to_payer

refund note to the payer.
Text. Optional. Used by refund.

amount

refund: optional partial amount {"currency_code":"USD","value":"5.00"}; omit for a full refund.
Object. Optional. Used by refund.

sender_batch_header

Request-body parameter sender_batch_header for operation: payout_create.
Text. Optional. Used by payout_create.

items

Request-body parameter items for operation: payout_create.
List. Optional. Used by payout_create.

payout_batch_id

URL path parameter payout_batch_id for operation: payout_get. Required by: payout_get.
Text. Optional. Required for payout_get.

payout_item_id

URL path parameter payout_item_id for operations: payout_item_get, payout_item_cancel. Required by: payout_item_get, payout_item_cancel.
Text. Optional. Required for payout_item_get, payout_item_cancel.

Output port: output

This port is required. this node result: {status,http_status,data}. Inbound webhook events (:listen) emit normalized event data on output. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted.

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

HTTP verb to run. EXACT: order_create, order_capture, refund, payout_create, payout_get, payout_item_get, payout_item_cancel, trigger. Default order_create. Selecting trigger (:listen role) reveals webhook_key (the webhook key), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Stored as operation. Required. Choice. Default: order_create. Allowed values: order_create, order_capture, refund, payout_create, payout_get, payout_item_get, payout_item_cancel, trigger.

Access Token

OAuth access token minted outside StudioQuack (POST /v1/oauth2/token). Bearer Authorization. Never INPUT, never logged.
Stored as access_token. Required. Secret.

Environment

api-m.sandbox.paypal.com vs api-m.paypal.com. Substituted into baseUrl as https://{environment}.
Stored as environment. Optional. Choice. Default: api-m.paypal.com. Allowed values: api-m.paypal.com, api-m.sandbox.paypal.com.

Timeout Seconds

Connect+read timeout seconds. Default 25.
Stored as timeout_seconds. Optional. Number. Default: 25.

Webhook Key

Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Stored as webhook_key. Optional. Webhook key.

When the call fails

this node result: {status,http_status,data}. Inbound webhook events (:listen) emit normalized event data on output. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
