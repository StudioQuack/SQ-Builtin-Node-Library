ADYEN

What this node is for
This node takes a payment, captures a payment, and refunds a payment on Adyen Checkout version 72. It does not pay out funds. Transfers are a different Adyen API and are not this node. Card numbers, card verification codes, track data, and raw bank account numbers must never be sent. Send an encrypted card, a stored payment method id, or another processor token inside paymentMethod.

How it works
The API key is sent in the header X-API-Key. The default host is the test Checkout host https://checkout-test.adyen.com/v72. Leave Live Url Prefix empty for test. The node description says a live call uses https:// and your company prefix, then -checkout-live.adyenpayments.com/checkout/v72.

Create is POST /payments. Capture is POST /payments/ and the PSP reference /captures. Refund is POST /payments/ and the PSP reference /refunds. The Checkout payments page describes amount.value as minor units. 1000 with currency USD is 10.00 USD. value and currency are nested under amount. You can also send an amount object yourself.

The merchant account on the input is used when you set it. When it is blank, the merchant account setting is used.

If you choose trigger, the node does not call Adyen. It waits for an inbound webhook. Set Webhook Key. The input port is not used in that mode.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required for the HTTP calls. Send one object. Do not put the API key or card data on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: payment_create, payment_capture, payment_refund, trigger.

amount
The amount object. Optional. Sent on payment_create, payment_capture, and payment_refund.
Allowed values: an object with value and currency. value is minor units. An example is value 1000 and currency USD.

value
The amount in minor units. Optional. Nested as amount.value on create, capture, and refund. The stored default is 0. The payments page says a card verification can use 0.
Allowed values: a number, such as 1000 for 10.00 in a two-decimal currency.

currency
The currency. Optional. Nested as amount.currency on create, capture, and refund.
Allowed values: an ISO 4217 code, such as USD.

reference
Your reference for the payment. Optional. Sent on payment_create.
Allowed values: text, such as order-42.

merchantAccount
The Adyen merchant account. Optional on the input. A blank value uses the setting. Sent on create, capture, and refund.
Allowed values: the merchant account code.

paymentMethod
How the shopper pays. Optional. Sent on payment_create.
Allowed values: an object. Use a type such as scheme with encrypted card fields, or a stored payment method id. Never put a PAN or a CVC in this object or in a log.

pspReference
The payment to capture or refund. Optional on the port. Required for payment_capture and payment_refund.
Allowed values: the PSP reference Adyen returned, such as a long numeric id.

returnUrl
Where the shopper returns after create. Optional. Sent on payment_create. The payments page requires a return address for browser 3D Secure when the channel is Web.
Allowed values: an address, such as https://example.com/return.

shopperReference
Your id for the shopper, used when you store payment details. Optional. Sent on payment_create.
Allowed values: text, such as shopper-42.

shopperEmail
The shopper email. Optional. Sent on payment_create. This is personal data. Do not log it.
Allowed values: an email address.

countryCode
The shopper country. Optional. Sent on payment_create.
Allowed values: an ISO 3166-1 alpha-2 code, such as NL.

channel
Where the shopper is paying. Optional. Sent on payment_create. The payments page lists the same three values.
Allowed values: iOS, Android, or Web.

live_url_prefix
The company prefix for the live Checkout host. Optional. Leave it blank to stay on the test host.
Allowed values: the prefix from the Adyen Customer Area, or empty.

Output port: output
You receive this object when the call succeeds. A webhook event uses the same object. The API key and card data are never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when Adyen returns a status from 200 to 299. A payment can still be refused inside data. Read the result code in data.

http_status
The status code from Adyen.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body, or the webhook event. It must not contain a card number.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default payment_create.
Allowed values: payment_create, payment_capture, payment_refund, trigger.

Api Key
Required. Sent as X-API-Key. Never log it.
Allowed values: the Checkout API key from Adyen.

Merchant Account
Required. Used when the input merchant account is empty.
Allowed values: the merchant account code.

Live Url Prefix
Optional. Empty stays on checkout-test.adyen.com. A value selects the live host described above.
Allowed values: the company prefix, or empty.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses 25 seconds.
Allowed values: a number of seconds.

Webhook Key
Optional. Required when operation is trigger. Routes the inbound webhook to this node.
Allowed values: a webhook key from the engine.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the API key is removed from the message.

INVALID_INPUT means the PSP reference is missing on capture or refund, the amount is not minor units, or paymentMethod contains raw card data. This node rejects that data. Use encrypted fields or a stored id.

AUTH_FAILED means the API key was rejected, or the key is a test key against the live host.

RATE_LIMITED means Adyen asked you to slow down.

A name that starts with HTTP_ and a status number means Adyen returned an error status. Read http_status. A refusal with a success HTTP status is in data, not in this error.

REQUEST_FAILED means the call did not finish, such as a timeout. A shopper redirect is not a failure of this call. Follow returnUrl and the result in data.
