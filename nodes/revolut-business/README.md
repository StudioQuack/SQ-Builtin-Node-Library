Revolut Business

What this node is for

Official Revolut Business API 1.0. One node; operations via operation. Business accounts only (Grow+). No personal API. Prefer saved counterparty ids over raw account numbers on the graph. Inbound webhooks: selecting the :listen operation (trigger) via webhook_key (the webhook key) blocks the canvas INPUT port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://{environment}/api/1.0. The node sends the access_token setting as a bearer token in the Authorization header.

Revolut documents bearer access tokens. Some newer API keys also require Revolut-Api-Timestamp and Revolut-Api-Signature. This node sends the bearer token from the access_token setting and does not add those signing headers.

Operations

account_list

Sends GET to /accounts.

counterparty_create

Sends POST to /counterparty. Body fields: company_name, individual_name, bank_country, currency, account_no, sort_code, iban, bic, profile_type.

payment_create

Sends POST to /pay. Required input: request_id, account_id, receiver, amount, currency. Body fields: request_id, account_id, receiver, amount, currency, reference.

transaction_list

Sends GET to /transactions. Query fields: from, to, count, type.

trigger

This operation does not send an HTTP request. An inbound message starts the workflow, and the input port is not used for that call.

Input port: input

This port is required. Send one object. Per-operation fields for Revolut Business. Secrets never on this port.

operation
Overrides config operation. trigger (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port).
Optional.
Allowed values: account_list, counterparty_create, payment_create, transaction_list, or trigger.

environment
sandbox-b2b.revolut.com vs b2b.revolut.com. Substituted into baseUrl as.
Optional.
Allowed values: text.

jwt_issuer
Redirect URI domain used as JWT iss for client_assertion. Example:.
Optional.
Allowed values: text.

refresh_token
OAuth refresh token (access token valid ~40 min). StudioQuack secret. Prefer config; never log.
Optional.
Allowed values: text.

client_id
JWT sub for client_assertion when minting access tokens. Example: your Revolut Business API client id.
Optional.
Allowed values: text.

company_name
Request-body parameter company_name for operation: counterparty_create.
Optional.
Allowed values: text.

bank_country
Request-body parameter bank_country for operation: counterparty_create.
Optional.
Allowed values: text.

currency
Request-body parameter currency for operations: counterparty_create, payment_create.
Optional.
Allowed values: text.

account_no
Request-body parameter account_no for operation: counterparty_create.
Optional.
Allowed values: text.

sort_code
Request-body parameter sort_code for operation: counterparty_create.
Optional.
Allowed values: text.

request_id
Request-body parameter request_id for operation: payment_create.
Optional.
Allowed values: text.

account_id
Request-body parameter account_id for operation: payment_create.
Optional.
Allowed values: text.

receiver
Request-body parameter receiver for operation: payment_create.
Optional.
Allowed values: text.

amount
Request-body parameter amount for operation: payment_create.
Optional.
Allowed values: text.

individual_name
counterparty_create for individuals {first_name, last_name}.
Optional.
Allowed values: an object.

iban
counterparty_create IBAN. Example: GB29NWBK60161331926819.
Optional.
Allowed values: text.

bic
counterparty_create BIC/SWIFT.
Optional.
Allowed values: text.

profile_type
counterparty_create. Example: business.
Optional.
Allowed values: personal or business.

reference
payment_create payment reference. Example: Invoice 1001.
Optional.
Allowed values: text.

type
transaction_list type filter. Example: transfer.
Optional.
Allowed values: text.

from
Query-string parameter from for operation: transaction_list.
Optional.
Allowed values: text.

to
Query-string parameter to for operation: transaction_list.
Optional.
Allowed values: text.

count
Query-string parameter count for operation: transaction_list.
Optional.
Allowed values: a number.

Output port: output

You receive one object on this port when the node finishes. this node result: {status,http_status,data}. Inbound webhook events (:listen) emit normalized event data on output. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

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
HTTP verb to run. Default account_list. Selecting trigger (:listen role) reveals webhook_key (the webhook key), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required.
Default: account_list.
Allowed values: account_list:Account List, counterparty_create:Counterparty Create, payment_create:Payment Create, transaction_list:Transaction List, or trigger:Trigger (Incoming):listen.

Access Token
Revolut Business OAuth access token minted outside StudioQuack (JWT client assertion happens elsewhere). Bearer Authorization. StudioQuack secret. Never INPUT, never logged.
Required.
Allowed values: a secret. Do not put this value on the input port.

Client Id
JWT sub for client_assertion when minting access tokens. Example: your Revolut Business API client id.
Optional.
Allowed values: text.

Refresh Token
OAuth refresh token (access token valid ~40 min). StudioQuack secret. Prefer config; never log.
Optional.
Allowed values: a secret. Do not put this value on the input port.

Jwt Issuer
Redirect URI domain used as JWT iss for client_assertion. Example:.
Optional.
Allowed values: text.

Environment
sandbox-b2b.revolut.com vs b2b.revolut.com. Substituted into baseUrl as.
Optional.
Default: b2b.revolut.com.
Allowed values: b2b.revolut.com or sandbox-b2b.revolut.com.

Timeout Seconds
Connect+read timeout seconds. Default 25.
Optional.
Default: 25.
Allowed values: a number.

Webhook Key
Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional.
Allowed values: a webhook key for this environment.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
