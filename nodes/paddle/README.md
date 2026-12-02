Paddle

What this node is for

Official Paddle Billing API v1 (Paddle-Version 1). Docs: https://developer.paddle.com/api-reference/about. One node; operations via operation.

How it works

The node calls https://{environment}. The credential is sent as a bearer token and stays on the node. Do not put it on the input. The default wait is 25 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. transaction_list sends GET /transactions. Query fields: after, per_page, status, customer_id. product_list sends GET /products. Query fields: per_page, status. subscription_get sends GET /subscriptions/{id}. Required fields: id. subscription_cancel sends POST /subscriptions/{id}/cancel. Required fields: id. Body fields: effective_from. customer_list sends GET /customers. Query fields: per_page, email. discount_create sends POST /discounts. Required fields: amount, type, description. Body fields: amount, type, description, code, enabled_for_checkout, recur, currency_code, expires_at, usage_limit. discount_list sends GET /discounts. Query fields: per_page.

trigger does not call the service over HTTP. It receives an inbound event. Start the workflow from a message event. The input port is not the HTTP request for that run.

Input port: input

This port is required. Per-operation fields for Paddle. Secrets never on this port. HARD PCI: cardholder data never enters the graph. Use processor tokens (pm_, nonce, encryptedCard, vault id) only. Never PAN, CVC, track data, or raw bank account numbers on INPUT/OUTPUT/logs. API keys are StudioQuack password secrets.

operation

Overrides config operation. EXACT: transaction_list, product_list, subscription_get, subscription_cancel, customer_list, discount_create, discount_list, trigger. trigger (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port).
Text. Optional. Default: transaction_list.

environment

sandbox-api.paddle.com vs api.paddle.com (keys are env-specific). Substituted into baseUrl as https://{environment}.
Text. Optional. Default: api.paddle.com.

id

Resource id when the path uses {id}.
Text. Optional. Required for subscription_get, subscription_cancel.

after

Query-string parameter after for operation: transaction_list.
Text. Optional. Used by transaction_list.

per_page

Query-string parameter per_page for operations: transaction_list, product_list, customer_list, discount_list.
Number. Optional. Used by transaction_list, product_list, customer_list, discount_list.

effective_from

Request-body parameter effective_from for operation: subscription_cancel.
Text. Optional. Used by subscription_cancel.

amount

Request-body parameter amount for operation: discount_create.
Text. Optional. Required for discount_create.

type

Request-body parameter type for operation: discount_create.
Text. Optional. Required for discount_create.

description

Request-body parameter description for operation: discount_create.
Text. Optional. Required for discount_create.

code

discount_create unique checkout code. Example: SAVE20.
Text. Optional. Used by discount_create.

enabled_for_checkout

discount_create. Whether the code can be entered at checkout. Example: true.
Boolean. Optional. Used by discount_create. Default: false.

recur

discount_create. true applies to recurring prices. Example: false.
Boolean. Optional. Used by discount_create. Default: false.

currency_code

discount_create ISO 4217 when type is flat (not percentage). Example: USD.
Text. Optional. Used by discount_create.

expires_at

discount_create RFC 3339 expiry. Example: 2026-12-31T00:00:00Z.
Text. Optional. Used by discount_create.

usage_limit

discount_create max redemptions. Example: 100.
Number. Optional. Used by discount_create. Default: 0.

status

transaction_list / product_list filter. Transactions: draft, ready, billed, paid, completed, canceled, past_due. Products: active, archived. Example: paid.
Text. Optional. Used by transaction_list, product_list.

customer_id

transaction_list filter. Example: ctm_01h.
Text. Optional. Used by transaction_list.

email

customer_list filter (customer email). Example: ada@example.com.
Text. Optional. Used by customer_list.

Output port: output

This port is required. this node result: {status,http_status,data}. Inbound webhook events (:listen) emit normalized event data on output. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted.

status

ok on HTTP 2xx.
Text. Optional. Used by transaction_list, product_list.

http_status

Upstream HTTP status.
Number. Optional. Default: 0.

data

Parsed JSON body. Never secrets or PAN.
Object. Optional.

Settings

Operation

HTTP verb to run. EXACT: transaction_list, product_list, subscription_get, subscription_cancel, customer_list, discount_create, discount_list, trigger. Default transaction_list. Selecting trigger (:listen role) reveals webhook_key (the webhook key) and provider verification fields (webhook_secret), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Stored as operation. Required. Choice. Default: transaction_list. Allowed values: transaction_list, product_list, subscription_get, subscription_cancel, customer_list, discount_create, discount_list, trigger.

Api Key

Paddle credential (bearer Authorization). StudioQuack secret. Never INPUT, never logged.
Stored as api_key. Required. Secret.

Environment

sandbox-api.paddle.com vs api.paddle.com (keys are env-specific). Substituted into baseUrl as https://{environment}.
Stored as environment. Optional. Choice. Default: api.paddle.com. Allowed values: api.paddle.com, sandbox-api.paddle.com.

Timeout Seconds

Connect+read timeout seconds. Default 25.
Stored as timeout_seconds. Optional. Number. Default: 25.

Webhook Key

Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Stored as webhook_key. Optional. Webhook key.

Notification Secret Key

Paddle notification secret key for constant-time Paddle-Signature (ts=...;h1=...) HMAC-SHA256 verification. Never logged.
Stored as webhook_secret. Optional. Secret.

When the call fails

this node result: {status,http_status,data}. Inbound webhook events (:listen) emit normalized event data on output. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
