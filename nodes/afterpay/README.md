Afterpay

What this node is for

Afterpay, Afterpay / Clearpay Online API v2. Official Afterpay / Clearpay Online API v2 (Block). Docs: https://developers.afterpay.com/afterpay-online-developer/api-reference/reference/introduction.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The settings merchant_id and secret_key are sent as HTTP Basic authentication. The service address starts at https://{environment}.afterpay.com. Production host https://global-api.afterpay.com (regions AU, NZ, US, CA, UK, FR, IT, ES). One node; operations via operation. HARD PCI: cardholder data never enters the graph. Use processor tokens (pm_, nonce, encryptedCard, vault id) only. Afterpay's introduction lists production at global-api.afterpay.com and sandbox at global-api-sandbox.afterpay.com for AU, NZ, CA, and UK. It also says older region-specific hosts still work for merchants already using them. This node only accepts the environment values global-api and global-api-sandbox.

The calls you can run

order_create
Order Create. Method POST. Path /v2/checkouts. Body fields: amount, consumer, merchant, amount_value, and currency.

order_auth
Order Auth. Method POST. Path /v2/payments/auth. Body fields: token.

order_capture
Order Capture. Method POST. Path /v2/payments/{id}/capture. The call requires id.

order_void
Order Void. Method POST. Path /v2/payments/{id}/void. The call requires id.

refund
Refund. Method POST. Path /v2/payments/{id}/refund. The call requires id. Body fields: amount, amount_value, and currency.

trigger
Trigger (Incoming). This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. Per-operation fields for Afterpay. Secrets never on this port. HARD PCI: cardholder data never enters the graph. Use processor tokens (pm_, nonce, encryptedCard, vault id) only. Never PAN, CVC, track data, or raw bank account numbers on INPUT/OUTPUT/logs. API keys are StudioQuack password secrets.

operation
Overrides config operation. Accepted values: order_create, order_auth, order_capture, order_void, refund, trigger. trigger (incoming webhook) is configured on the node via webhook_key (the webhook key) for inbound webhooks (does not use the input port).
Optional.
Allowed values: order_create (Order Create), order_auth (Order Auth), order_capture (Order Capture), order_void (Order Void), refund, or trigger (Trigger (Incoming)). Default is order_create.

id
Resource id when the path uses {id}.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

amount
Afterpay Money envelope escape hatch {amount, currency}. Purpose fields amount_value/currency merge as amount.amount / amount.currency via mapped fields. Example: {"amount":"100.00","currency":"USD"}.
Optional.
Allowed values: an object. Default is an empty object.

amount_value
Money amount string on order_create / refund. Nested as amount.amount (Afterpay's inner key; not Adyen's value). Example: 100.00.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

currency
ISO-4217 currency on order_create / refund. Nested as amount.currency. Example: USD.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

consumer
Consumer {phoneNumber, givenNames, surname, email} for order_create.
Optional.
Allowed values: an object. Default is an empty object.

merchant
Merchant {redirectConfirmUrl, redirectCancelUrl} for order_create.
Optional.
Allowed values: an object. Default is an empty object.

token
Checkout token for order_auth. Example: 002.abc…
Optional.
Allowed values: any text. Leave it empty when you do not need it.

environment
API host. sandbox to global-api-sandbox.afterpay.com; production to global-api.afterpay.com. Select via config.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. the engine result: {status,http_status,data}. Inbound webhook events () emit normalized event data on output. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Ok on HTTP 2xx.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Upstream HTTP status.
Optional.
Allowed values: a number. Default is 0.

data
Parsed JSON body. Never secrets or PAN.
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
HTTP verb to run. Accepted values: order_create, order_auth, order_capture, order_void, refund, trigger. Default order_create. Selecting trigger (incoming webhook) reveals webhook_key (the webhook key), does not use the input port, and The incoming webhook is delivered to this node.
Required.
Allowed values: order_create (Order Create), order_auth (Order Auth), order_capture (Order Capture), order_void (Order Void), refund, or trigger (Trigger (Incoming)). Default is order_create.

Secret Key
Afterpay credential (basic Authorization). StudioQuack secret. Never INPUT, never logged.
Required.
Allowed values: the secret value.

Merchant Id
Basic-auth username field merchant_id.
Required.
Allowed values: the secret value.

environment
Sandbox uses global-api-sandbox.afterpay.com; production uses global-api.afterpay.com.
Optional.
Allowed values: global-api-sandbox or global-api. Default is global-api.

Timeout Seconds
Connect+read timeout seconds. Default 25.
Optional.
Allowed values: a number. Default is 25.

Webhook Key
Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional. The form shows this when the operation is trigger.
Allowed values: a webhook key for this node. Leave it empty when you do not need it.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
