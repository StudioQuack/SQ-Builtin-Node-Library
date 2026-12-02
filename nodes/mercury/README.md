MERCURY

What this node is for

Use Mercury for Mercury API v1. One node; operations via operation.

How it works

US business banking. Prefer recipientId over raw routing numbers. The node sends api_token on
the Authorization header, using the prefix Bearer. Calls go to https://api.mercury.com/api/v1.
Choose the operation in settings, or send operation on the input to override it for one run.
Fill the fields that operation needs. Secrets stay in settings. Do not put them on the input.
The listen operation is different. The node waits for the vendor to call in, and that callback
starts the workflow. Set the webhook key for that mode.

Operations

account_list
The call is GET /accounts. This operation does not mark an extra required field beyond the
credential and the operation name.

transaction_list
The call is GET /account/{id}/transactions. Required on this operation: id. Query fields: limit,
offset.

recipient_create
The call is POST /recipients. This operation does not mark an extra required field beyond the
credential and the operation name. Body fields: name, emails, electronicRoutingInfo.

payment_create
The call is POST /account/{id}/transactions. Required on this operation: id. Body fields:
amount, recipientId, paymentMethod, idempotencyKey.

trigger
This operation waits for an inbound webhook. It does not send an outbound request. Put the
webhook key in settings so the callback is routed to this node. The input port is not what
starts the run.

Input port: input

This port is required. Send one object. Per-operation fields for Mercury. Secrets never on this
port.

operation
Overrides settings operation. Accepted values: account_list or transaction_list or
recipient_create or payment_create or trigger. trigger (:listen role) is configured on the node
via webhook_key (the webhook key) for inbound webhooks (blocks the canvas input port).
Optional. Text. The stored default is account_list.
Allowed values: account_list or transaction_list or recipient_create or payment_create or
trigger.

id
Account id for transaction_list / payment_create.
Optional. Text.
Allowed values: text, as described above.

limit
transaction_list page size.
Optional. A number.
Allowed values: a number, as described above.

offset
transaction_list offset.
Optional. A number.
Allowed values: a number, as described above.

name
Recipient legal name for recipient_create.
Optional. Text.
Allowed values: text, as described above.

emails
Recipient emails for recipient_create.
Optional. A list.
Allowed values: a list, as described above.

electronicRoutingInfo
Official electronicRoutingInfo {accountNumber, routingNumber, electronicAccountType} for
recipient_create.
Optional. An object.
Allowed values: an object, as described above.

amount
Payment amount for payment_create. Example: 25.5.
Optional. A number.
Allowed values: a number, as described above.

recipientId
Recipient id for payment_create.
Optional. Text.
Allowed values: text, as described above.

paymentMethod
payment_create paymentMethod. Typical: ach or check or domesticWire.
Optional. Text.
Allowed values: text, as described above.

idempotencyKey
Official idempotencyKey for payment_create.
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
The stored name is operation. HTTP verb to run. Accepted values: account_list or
transaction_list or recipient_create or payment_create or trigger. Default account_list.
Selecting trigger (:listen role) reveals webhook_key (the webhook key), blocks the canvas input
port, and starts the workflow when a webhook arrives or Activity MESSAGE Boundary Event.
Required. A choice. The stored default is account_list.
Allowed values: account_list, transaction_list, recipient_create, payment_create, trigger
(Trigger (Incoming)).

Api Token
The stored name is api_token. Mercury credential (bearer Authorization). a secret stored on the
node. Never input, never logged.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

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
