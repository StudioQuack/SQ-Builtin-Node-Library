MOLLIE

What this node is for

Use Mollie for Mollie API v2. One node; operations via operation.

How it works

HARD PCI: cardholder data never enters the graph. Use processor tokens (pm_, nonce,
encryptedCard, vault id) only. The node sends api_key on the Authorization header, using the
prefix Bearer. Calls go to https://api.mollie.com/v2. Choose the operation in settings, or send
operation on the input to override it for one run. Fill the fields that operation needs. Secrets
stay in settings. Do not put them on the input. The listen operation is different. The node
waits for the vendor to call in, and that callback starts the workflow. Set the webhook key for
that mode.

Operations

payment_create
The call is POST /payments. Required on this operation: amount, redirectUrl. Body fields:
amount, description, redirectUrl, webhookUrl, method, profile_id.

payment_get
The call is GET /payments/{id}. Required on this operation: id.

refund_create
The call is POST /payments/{id}/refunds. Required on this operation: id. Body fields: amount.

customer_create
The call is POST /customers. This operation does not mark an extra required field beyond the
credential and the operation name. Body fields: name, email.

mandate_create
The call is POST /customers/{customerId}/mandates. Required on this operation: customerId. Body
fields: method, consumerName, consumerAccount, consumerBic.

trigger
This operation waits for an inbound webhook. It does not send an outbound request. Put the
webhook key in settings so the callback is routed to this node. The input port is not what
starts the run.

Input port: input

This port is required. Send one object. Per-operation fields for Mollie. Secrets never on this
port. HARD PCI: cardholder data never enters the graph. Use processor tokens (pm_, nonce,
encryptedCard, vault id) only. Never PAN, CVC, track data, or raw bank account numbers on
input/output/logs. API keys are StudioQuack password secrets.

operation
Overrides settings operation. Accepted values: payment_create or payment_get or refund_create or
customer_create or mandate_create or trigger. trigger (:listen role) is configured on the node
via webhook_key (the webhook key) for inbound webhooks (blocks the canvas input port).
Optional. Text. The stored default is payment_create.
Allowed values: payment_create or payment_get or refund_create or customer_create or
mandate_create or trigger.

id
Mollie payment id for payment_get / refund_create. Example: tr_WDqYK6vllg.
Optional. Text.
Allowed values: text, as described above.

amount
Mollie Amount object {currency, value} for payment_create and refund_create. Example:
{"currency":"EUR","value":"10.00"}. Never send card PAN.
Optional. An object.
Allowed values: an object, as described above.

description
payment_create description shown to the customer. Example: Order 1042.
Optional. Text.
Allowed values: text, as described above.

redirectUrl
payment_create URL the customer is sent to after payment. HTTPS. Example:
https://shop.example/orders/1042.
Optional. Text.
Allowed values: text, as described above.

webhookUrl
payment_create webhook URL Mollie calls with the payment id. HTTPS.
Optional. Text.
Allowed values: text, as described above.

method
payment_create payment method (ideal, creditcard, …) or mandate_create method (directdebit).
Example: ideal.
Optional. Text.
Allowed values: text, as described above.

name
customer_create full name. Example: Ada Lovelace.
Optional. Text.
Allowed values: text, as described above.

email
customer_create email. Example: ada@example.com.
Optional. Text.
Allowed values: text, as described above.

customerId
Mollie customer id for mandate_create. Example: cst_8wmqcHMN4U.
Optional. Text.
Allowed values: text, as described above.

consumerName
mandate_create account holder name. Example: Ada Lovelace.
Optional. Text.
Allowed values: text, as described above.

consumerAccount
mandate_create IBAN (directdebit). Never log. Example: NL55INGB0000000000.
Optional. Text.
Allowed values: text, as described above.

consumerBic
mandate_create BIC when required. Example: INGBNL2A.
Optional. Text.
Allowed values: text, as described above.

Output port: output

You receive one object on this port. this node result: {status,http_status,data}. Inbound
webhook events (:listen) emit normalized event data on output. A failed call raises an error the
workflow can catch on an error boundary.

status
ok on HTTP 2xx.
Optional. Text.
Allowed values: text, as described above.

http_status
Upstream HTTP status.
Optional. A number.
Allowed values: a number, as described above.

data
Parsed JSON body. Never secrets or PAN.
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. HTTP verb to run. Accepted values: payment_create or payment_get
or refund_create or customer_create or mandate_create or trigger. Default payment_create.
Selecting trigger (:listen role) reveals webhook_key (the webhook key), blocks the canvas input
port, and starts the workflow when a webhook arrives or Activity MESSAGE Boundary Event.
Required. A choice. The stored default is payment_create.
Allowed values: payment_create, payment_get, refund_create, customer_create, mandate_create,
trigger (Trigger (Incoming)).

Api Key
The stored name is api_key. Mollie credential (bearer Authorization). a secret stored on the
node. Never input, never logged.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Profile Id
The stored name is profile_id. Optional profile id.
Optional. Text.
Allowed values: text, as described above.

Timeout Seconds
The stored name is timeout_seconds. Connect+read timeout seconds. Default 25.
Optional. A number. The stored default is 25.
Allowed values: a number, as described above.

Webhook Key
The stored name is webhook_key. Engine Webhook API Key binding (the webhook key) routing inbound
HTTP webhooks to this node.
Optional. A webhook key.
Allowed values: a webhook key, as described above.
The form shows this when the operation is trigger. Use this when the operation is a listen
operation. It routes the inbound call to this node.

When the call fails

On success, status is ok. data is the payload when the operation returns one. http_status is
present when the call used HTTP, and it is absent for work that stays inside the workflow. A
failed call raises an error the workflow can catch on an error boundary. Look for INVALID_INPUT
when a required field is missing or a value is not allowed, AUTH_FAILED when the credential was
rejected, RATE_LIMITED when the service is throttling, HTTP_ followed by the status when the
service returned an error status, REQUEST_FAILED when the call could not be completed. The error
does not include secrets. Check the operation, the required fields for that operation, the
credential, and the identifiers the call needs, such as an id or a host. If the service returns
a message inside data, read that message before you retry. If the status is unauthorized or
forbidden, replace the credential in settings. Do not paste it into the input.
