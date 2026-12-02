Square

What this node is for

Square Connect v2. Payments use source_id + amount_money {amount,currency} + idempotency_key. Bearer access_token. Location_id from config. Never log access_token. Inbound webhooks: selecting the :listen operation (trigger) via webhook_key (the webhook key) blocks the canvas INPUT port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://{environment}. The node sends the access_token setting as a bearer token in the Authorization header.

Square documents payments with source_id, amount_money, and idempotency_key, and a bearer access token. Do not send a full card number.

Operations

payment_create

Sends POST to /v2/payments. Required input: source_id, idempotency_key, amount_money. Body fields: source_id, idempotency_key, amount_money, location_id, autocomplete, customer_id, reference_id, note. Body format: application/json.

payment_get

Sends GET to /v2/payments/{id}. Required input: id.

refund_create

Sends POST to /v2/refunds. Required input: idempotency_key, amount_money. Body fields: idempotency_key, payment_id, amount_money, reason. Body format: application/json.

order_create

Sends POST to /v2/orders. Required input: order. Body fields: order, idempotency_key. Body format: application/json.

order_get

Sends GET to /v2/orders/{id}. Required input: id.

customer_create

Sends POST to /v2/customers. Body fields: given_name, family_name, email_address, phone_number, company_name, note, reference_id. Body format: application/json.

customer_get

Sends GET to /v2/customers/{id}. Required input: id.

invoice_create

Sends POST to /v2/invoices. Required input: invoice. Body fields: invoice, idempotency_key. Body format: application/json.

catalog_list

Sends GET to /v2/catalog/list. Query fields: types.

trigger

This operation does not send an HTTP request. An inbound message starts the workflow, and the input port is not used for that call.

Input port: input

This port is required. Send one object. Per-operation fields for Square. Secrets never on this port. HARD PCI: cardholder data never enters the graph. Use processor tokens (pm_, nonce, encryptedCard, vault id) only. Never PAN, CVC, track data, or raw bank account numbers on INPUT/OUTPUT/logs. API keys are StudioQuack password secrets.

operation
Overrides config operation. trigger (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port).
Optional.
Allowed values: payment_create, payment_get, refund_create, order_create, order_get, customer_create, customer_get, invoice_create, catalog_list, or trigger.

environment
connect.squareupsandbox.com vs connect.squareup.com. Substituted into baseUrl as.
Optional.
Allowed values: text.

id
Resource id when the path uses {id}.
Optional.
Allowed values: text.

source_id
payment_create source_id (card nonce / payment token). Required.
Optional.
Allowed values: text.

idempotency_key
Idempotency key for payment_create / refund_create / order_create / invoice_create. Required on payment/refund. UUID.
Optional.
Allowed values: text.

amount_money
Money object for payment_create / refund_create. Official {"amount":100,"currency":"USD"} (amount in the smallest unit). Required on those ops.
Optional.
Allowed values: an object.

payment_id
Request-body parameter payment_id for operation: refund_create. Required by: refund_create.
Optional.
Allowed values: text.

order
Official Order object for order_create (required): location_id, line_items[{name,quantity,base_price_money}].
Optional.
Allowed values: an object.

given_name
Request-body parameter given_name for operation: customer_create.
Optional.
Allowed values: text.

family_name
Request-body parameter family_name for operation: customer_create.
Optional.
Allowed values: text.

email_address
Request-body parameter email_address for operation: customer_create.
Optional.
Allowed values: text.

invoice
Official Invoice object for invoice_create (required): location_id, order_id, primary_recipient, payment_requests.
Optional.
Allowed values: an object.

types
catalog_list query types. Comma-separated ITEM,ITEM_VARIATION,CATEGORY,TAX,DISCOUNT,MODIFIER,IMAGE.
Optional.
Allowed values: text.

autocomplete
payment_create autocomplete. true captures immediately (default). false authorizes only.
Optional.
Allowed values: true or false.

customer_id
payment_create customer_id.
Optional.
Allowed values: text.

reference_id
Your reference on payment_create / customer_create.
Optional.
Allowed values: text.

note
Note on payment_create / customer_create.
Optional.
Allowed values: text.

reason
refund_create reason.
Optional.
Allowed values: text.

phone_number
customer_create phone_number.
Optional.
Allowed values: text.

company_name
customer_create company_name.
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
HTTP verb to run. Default payment_create. Selecting trigger (:listen role) reveals webhook_key (the webhook key), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required.
Default: payment_create.
Allowed values: payment_create:Payment Create, payment_get:Payment Get, refund_create:Refund Create, order_create:Order Create, order_get:Order Get, customer_create:Customer Create, customer_get:Customer Get, invoice_create:Invoice Create, catalog_list:Catalog List, or trigger:Trigger (Incoming):listen.

Access Token
Square credential (bearer Authorization). StudioQuack secret. Never INPUT, never logged.
Required.
Allowed values: a secret. Do not put this value on the input port.

Location Id
Default location_id for Payments/Orders.
Optional.
Allowed values: text.

Environment
connect.squareupsandbox.com vs connect.squareup.com. Substituted into baseUrl as.
Optional.
Default: connect.squareup.com.
Allowed values: connect.squareup.com or connect.squareupsandbox.com.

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
