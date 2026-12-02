Ramp

What this node is for

Official Ramp Developer API v1. One node; operations via operation. HARD PCI: cardholder data never enters the graph. Use processor tokens (pm_, nonce, encryptedCard, vault id) only. Never PAN, CVC, track data, or raw bank account numbers on INPUT/OUTPUT/logs. API keys are StudioQuack password secrets. Card_list is metadata/last4 only. Never PAN. Inbound webhooks: selecting the :listen operation (trigger) via webhook_key (the webhook key) blocks the canvas INPUT port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://{environment}. The node sends the access_token setting as a bearer token in the Authorization header.

Ramp documents bearer access tokens on the developer API. Card calls return metadata. Do not send a full card number.

Operations

transaction_list

Sends GET to /transactions. Query fields: page_size, start, from_date, to_date, state.

reimbursement_list

Sends GET to /reimbursements. Query fields: page_size, from_date, to_date.

vendor_create

Sends POST to /vendors. Required input: name. Body fields: name, country, email, phone, tax_id.

card_list

Sends GET to /cards. Query fields: page_size, user_id, state.

trigger

This operation does not send an HTTP request. An inbound message starts the workflow, and the input port is not used for that call.

Input port: input

This port is required. Send one object. Per-operation fields for Ramp. Secrets never on this port. HARD PCI: cardholder data never enters the graph. Use processor tokens (pm_, nonce, encryptedCard, vault id) only. Never PAN, CVC, track data, or raw bank account numbers on INPUT/OUTPUT/logs. API keys are StudioQuack password secrets.

operation
Overrides config operation. trigger (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port).
Optional.
Allowed values: transaction_list, reimbursement_list, vendor_create, card_list, or trigger.

environment
demo-api.ramp.com vs api.ramp.com (separate apps per env). Host+path prefix substituted into baseUrl as.
Optional.
Allowed values: text.

page_size
Query-string parameter page_size for operations: transaction_list, reimbursement_list, card_list.
Optional.
Allowed values: a number.

start
Query-string parameter start for operation: transaction_list.
Optional.
Allowed values: text.

name
Request-body parameter name for operation: vendor_create.
Optional.
Allowed values: text.

country
vendor_create ISO 3166-1 alpha-2. Example: US.
Optional.
Allowed values: text.

email
vendor_create contact email. Example: ap@example.com.
Optional.
Allowed values: text.

phone
vendor_create phone.
Optional.
Allowed values: text.

tax_id
vendor_create tax id. Never log.
Optional.
Allowed values: text.

from_date
transaction_list / reimbursement_list start (ISO 8601). Example: 2026-01-01T00:00:00Z.
Optional.
Allowed values: text.

to_date
transaction_list / reimbursement_list end. Example: 2026-01-31T23:59:59Z.
Optional.
Allowed values: text.

state
transaction_list / card_list status filter. Example: CLEARED.
Optional.
Allowed values: text.

user_id
card_list filter by Ramp user id.
Optional.
Allowed values: text.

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
HTTP verb to run. Default transaction_list. Selecting trigger (:listen role) reveals webhook_key (the webhook key), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required.
Default: transaction_list.
Allowed values: transaction_list:Transaction List, reimbursement_list:Reimbursement List, vendor_create:Vendor Create, card_list:Card List, or trigger:Trigger (Incoming):listen.

Access Token
Ramp OAuth access token minted outside StudioQuack (bearer Authorization). StudioQuack secret. Never INPUT, never logged.
Required.
Allowed values: a secret. Do not put this value on the input port.

Environment
demo-api.ramp.com vs api.ramp.com (separate apps per env). Host+path prefix substituted into baseUrl as.
Optional.
Default: api.ramp.com/developer/v1.
Allowed values: api.ramp.com/developer/v1 or demo-api.ramp.com/developer/v1.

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
