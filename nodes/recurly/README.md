Recurly

What this node is for

Official Recurly API v3 schema v2021-02-25. One node; operations via operation. HARD PCI: cardholder data never enters the graph. Use processor tokens (pm_, nonce, encryptedCard, vault id) only. Never PAN, CVC, track data, or raw bank account numbers on INPUT/OUTPUT/logs. API keys are StudioQuack password secrets. Bind api_key as Base64(api_key + ':'). Recurly.js tokens only. Never PAN. EU host eu.recurly.com when applicable. Subscription_cancel may send optional timeframe (bill_date or term_end). Inbound webhooks: selecting the :listen operation (trigger) via webhook_key (the webhook key) blocks the canvas INPUT port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://{region}. The node sends the api_key setting in the Authorization header, with the prefix Basic.

Recurly documents HTTP basic authentication with the private API key as the user name. This node sends the api_key setting with the Basic prefix.

Operations

account_create

Sends POST to /accounts. Required input: code. Body fields: code, email, first_name, last_name, company, billing_info.

subscription_create

Sends POST to /subscriptions. Required input: plan_code, currency. Body fields: plan_code, account_code, currency, unit_amount, quantity.

subscription_cancel

Sends PUT to /subscriptions/{id}/cancel. Required input: id. Body fields: timeframe.

invoice_list

Sends GET to /invoices. Query fields: limit, state.

trigger

This operation does not send an HTTP request. An inbound message starts the workflow, and the input port is not used for that call.

Input port: input

This port is required. Send one object. Per-operation fields for Recurly. Secrets never on this port. HARD PCI: cardholder data never enters the graph. Use processor tokens (pm_, nonce, encryptedCard, vault id) only. Never PAN, CVC, track data, or raw bank account numbers on INPUT/OUTPUT/logs. API keys are StudioQuack password secrets.

operation
Overrides config operation. trigger (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port).
Optional.
Allowed values: account_create, subscription_create, subscription_cancel, invoice_list, or trigger.

region
US v3.recurly.com vs EU v3.eu.recurly.com (site region fixed). Substituted into baseUrl as.
Optional.
Allowed values: text.

id
Resource id when the path uses {id}.
Optional.
Allowed values: text.

code
Request-body parameter code for operation: account_create.
Optional.
Allowed values: text.

email
Request-body parameter email for operation: account_create.
Optional.
Allowed values: text.

plan_code
Request-body parameter plan_code for operation: subscription_create.
Optional.
Allowed values: text.

account_code
Request-body parameter account_code for operation: subscription_create.
Optional.
Allowed values: text.

currency
Request-body parameter currency for operation: subscription_create.
Optional.
Allowed values: text.

timeframe
Request-body parameter timeframe for operation: subscription_cancel.
Optional.
Allowed values: text.

limit
Query-string parameter limit for operation: invoice_list.
Optional.
Allowed values: a number.

first_name
account_create first name. Example: Ada.
Optional.
Allowed values: text.

last_name
account_create last name. Example: Lovelace.
Optional.
Allowed values: text.

company
account_create company. Example: Acme.
Optional.
Allowed values: text.

billing_info
account_create billing_info. HARD PCI: token or Recurly.js token only, never PAN. Example: {"token_id":"xxx"}.
Optional.
Allowed values: an object.

unit_amount
subscription_create override amount. Example: 29.99.
Optional.
Allowed values: a number.

quantity
subscription_create quantity. Default 1. Example: 1.
Optional.
Default: 0.
Allowed values: a number.

state
invoice_list filter. Example: paid.
Optional.
Allowed values: pending, past_due, paid, or failed.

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
HTTP verb to run. Default account_create. Selecting trigger (:listen role) reveals webhook_key (the webhook key), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required.
Default: account_create.
Allowed values: account_create:Account Create, subscription_create:Subscription Create, subscription_cancel:Subscription Cancel, invoice_list:Invoice List, or trigger:Trigger (Incoming):listen.

Api Key
Recurly credential (header Authorization). StudioQuack secret. Never INPUT, never logged.
Required.
Allowed values: a secret. Do not put this value on the input port.

Region
US v3.recurly.com vs EU v3.eu.recurly.com (site region fixed). Substituted into baseUrl as.
Optional.
Default: v3.recurly.com.
Allowed values: v3.recurly.com or v3.eu.recurly.com.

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
