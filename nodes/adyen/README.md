Adyen

What this node is for

Adyen, Adyen Checkout v72. Official Adyen Checkout v72. Docs: https://docs.adyen.com/api-explorer/Checkout/72/overview.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting api_key is sent in the X-API-Key header. The service address starts at https://checkout-test.adyen.com/v72. One node; operations via operation. HARD PCI: cardholder data never enters the graph. Use processor tokens (pm_, nonce, encryptedCard, vault id) only. Never PAN, CVC, track data, or raw bank account numbers on INPUT/OUTPUT/logs.

The calls you can run

payment_create
Payment Create. Method POST. Path /payments. Body fields: amount, reference, merchantAccount, paymentMethod, returnUrl, shopperReference, shopperEmail, countryCode, channel, value, and currency.

payment_capture
Payment Capture. Method POST. Path /payments/{pspReference}/captures. The call requires pspReference. Body fields: amount, merchantAccount, value, and currency.

payment_refund
Payment Refund. Method POST. Path /payments/{pspReference}/refunds. The call requires pspReference. Body fields: amount, merchantAccount, value, and currency.

trigger
Trigger (Incoming). This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. Per-operation fields for Adyen. Secrets never on this port. HARD PCI: cardholder data never enters the graph. Use processor tokens (pm_, nonce, encryptedCard, vault id) only. Never PAN, CVC, track data, or raw bank account numbers on INPUT/OUTPUT/logs. API keys are StudioQuack password secrets.

operation
Overrides config operation. Accepted values: payment_create, payment_capture, payment_refund, trigger. trigger (incoming webhook) is configured on the node via webhook_key (the webhook key) for inbound webhooks (does not use the input port).
Optional.
Allowed values: payment_create (Payment Create), payment_capture (Payment Capture), payment_refund (Payment Refund), or trigger (Trigger (Incoming)). Default is payment_create.

amount
Adyen Amount envelope escape hatch {value, currency}. Purpose fields value/currency merge as amount. via mapped fields. Example: {"value":1000,"currency":"USD"}.
Optional.
Allowed values: an object. Default is an empty object.

value
Amount in minor units on payment_create/capture/refund. Nested as amount.value. Example: 1000 (=$10.00 USD).
Optional.
Allowed values: a number. Default is 0.

currency
ISO-4217 currency on payment_create/capture/refund. Nested as amount.currency. Example: USD.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

reference
Merchant reference for payment_create. Example: order-42.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

merchantAccount
Adyen merchantAccount for payment_create / capture / refund. Example: YOUR_MERCHANT_ACCOUNT.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

paymentMethod
PaymentMethod object for payment_create. Example: {"type":"scheme","encryptedCardNumber":"..."}. Never log PAN/CVC.
Optional.
Allowed values: an object. Default is an empty object.

pspReference
PSP reference path for payment_capture / payment_refund. Example: 8535296650153317.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

returnUrl
URL the shopper is redirected to after payment_create. Example: https://example.com/return.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

shopperReference
Your shopper id for payment_create (tokenisation / stored details). Example: shopper-42.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

shopperEmail
Shopper email for payment_create. Example: ada@example.com.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

countryCode
ISO-3166-1 alpha-2 shopper country for payment_create. Example: NL.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

channel
Payment_create channel.  Example: Web.
Optional.
Allowed values: iOS, Android, or Web. Leave it empty when you do not need it.

live_url_prefix
Company-specific live Checkout host prefix. Live base: https://{live_url_prefix}-checkout-live.adyenpayments.com/checkout/v72. Leave blank for test (checkout-test.adyen.com).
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
HTTP verb to run. Accepted values: payment_create, payment_capture, payment_refund, trigger. Default payment_create. Selecting trigger (incoming webhook) reveals webhook_key (the webhook key), does not use the input port, and The incoming webhook is delivered to this node.
Required.
Allowed values: payment_create (Payment Create), payment_capture (Payment Capture), payment_refund (Payment Refund), or trigger (Trigger (Incoming)). Default is payment_create.

Api Key
Adyen credential (header X-API-Key). StudioQuack secret. Never INPUT, never logged.
Required.
Allowed values: the secret value.

Merchant Account
Default Adyen merchantAccount when INPUT merchantAccount is empty.
Required.
Allowed values: any text.

Live Url Prefix
Live Checkout URL prefix (company-specific). Empty = test endpoint checkout-test.adyen.com.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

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
