Plaid

What this node is for

Official Plaid API 2020-09-14. Docs: https://plaid.com/docs/api/. One node; operations via operation.

How it works

The node calls https://{environment}. The secret is sent in the Plaid-Secret header and stays on the node. The header value has no extra prefix. Do not put it on the input. The default wait is 25 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. link_token_create sends POST /link/token/create. Body fields: client_id, secret, user, client_name, products, country_codes, language. item_public_token_exchange sends POST /item/public_token/exchange. Required fields: public_token. Body fields: client_id, secret, public_token. accounts_get sends POST /accounts/get. Required fields: access_token. Body fields: client_id, secret, access_token. transactions_sync sends POST /transactions/sync. Required fields: access_token. Body fields: client_id, secret, access_token, cursor. auth_get sends POST /auth/get. Required fields: access_token. Body fields: client_id, secret, access_token. identity_get sends POST /identity/get. Required fields: access_token. Body fields: client_id, secret, access_token. processor_token_create sends POST /processor/token/create. Required fields: access_token, account_id, processor. Body fields: client_id, secret, access_token, account_id, processor.

trigger does not call the service over HTTP. It receives an inbound event. Start the workflow from a message event. The input port is not the HTTP request for that run.

Input port: input

This port is required. Per-operation fields for Plaid. Secrets never on this port.

operation

Overrides config operation. EXACT: link_token_create, item_public_token_exchange, accounts_get, transactions_sync, auth_get, identity_get, processor_token_create, trigger. trigger (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port).
Text. Optional. Default: link_token_create.

environment

sandbox.plaid.com vs production.plaid.com. Substituted into baseUrl as https://{environment}.
Text. Optional. Default: production.plaid.com.

user

Request-body parameter user for operation: link_token_create.
Text. Optional. Used by link_token_create.

client_name

Request-body parameter client_name for operation: link_token_create.
Text. Optional. Used by link_token_create.

products

Request-body parameter products for operation: link_token_create.
Text. Optional. Used by link_token_create.

country_codes

Request-body parameter country_codes for operation: link_token_create.
Text. Optional. Used by link_token_create.

language

Request-body parameter language for operation: link_token_create.
Text. Optional. Used by link_token_create.

public_token

Request-body parameter public_token for operation: item_public_token_exchange. Required by: item_public_token_exchange.
Text. Optional. Required for item_public_token_exchange.

access_token

Request-body parameter access_token for operations: accounts_get, transactions_sync, auth_get, identity_get, processor_token_create. Required by: accounts_get, transactions_sync, auth_get, identity_get, processor_token_create.
Text. Optional. Required for accounts_get, transactions_sync, auth_get, identity_get, processor_token_create.

cursor

Request-body parameter cursor for operation: transactions_sync.
Text. Optional. Used by transactions_sync.

account_id

Request-body parameter account_id for operation: processor_token_create. Required by: processor_token_create.
Text. Optional. Required for processor_token_create.

processor

Request-body parameter processor for operation: processor_token_create. Required by: processor_token_create.
Text. Optional. Required for processor_token_create.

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

HTTP verb to run. EXACT: link_token_create, item_public_token_exchange, accounts_get, transactions_sync, auth_get, identity_get, processor_token_create, trigger. Default link_token_create. Selecting trigger (:listen role) reveals webhook_key (the webhook key), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Stored as operation. Required. Choice. Default: link_token_create. Allowed values: link_token_create, item_public_token_exchange, accounts_get, transactions_sync, auth_get, identity_get, processor_token_create, trigger.

Secret

Plaid credential (header Plaid-Secret). StudioQuack secret. Never INPUT, never logged.
Stored as secret. Required. Secret.

Client Id

Plaid client_id (also send on JSON body). Not a bank password.
Stored as client_id. Required. Text.

Environment

sandbox.plaid.com vs production.plaid.com. Substituted into baseUrl as https://{environment}.
Stored as environment. Optional. Choice. Default: production.plaid.com. Allowed values: production.plaid.com, sandbox.plaid.com.

Timeout Seconds

Connect+read timeout seconds. Default 25.
Stored as timeout_seconds. Optional. Number. Default: 25.

Webhook Key

Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Stored as webhook_key. Optional. Webhook key.

When the call fails

this node result: {status,http_status,data}. Inbound webhook events (:listen) emit normalized event data on output. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
