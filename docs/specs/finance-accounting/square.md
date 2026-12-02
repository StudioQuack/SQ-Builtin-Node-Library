SQUARE

What this node is for
This node takes a payment, reads a payment, refunds a payment, creates and reads an order, creates and reads a customer, creates an invoice, and lists catalog objects in Square. Card numbers must never be sent. source_id is a payment token, or the words CASH or EXTERNAL when you are recording money the seller already received.

How it works
The default host is https://connect.squareup.com. The sandbox host is https://connect.squareupsandbox.com. The access token is sent as a bearer token. The node is labeled Square API 2026-07-15. The create payment page sends a Square-Version header, and the example on that page used 2026-11-18. This node's operation list does not add that header.

Create payment is POST /v2/payments. The page requires source_id and idempotency_key. amount_money is the amount to accept, in the smallest currency unit, plus the currency. Get payment is GET /v2/payments/ and the id. Refund is POST /v2/refunds. Create order is POST /v2/orders. Get order is GET /v2/orders/ and the id. Create customer is POST /v2/customers. Get customer is GET /v2/customers/ and the id. Create invoice is POST /v2/invoices. List catalog is GET /v2/catalog/list.

The location id setting is sent on payment create. It is not an input field.

If you choose trigger, the node does not call Square. It waits for an inbound webhook. Set Webhook Key. The input port is not used in that mode.

If the input leaves operation blank, the operation setting is used. The environment on the input overrides the setting when you set it.

Input port: input
This port is required for the HTTP calls. Send one object. Do not put the token or a card number on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: payment_create, payment_get, refund_create, order_create, order_get, customer_create, customer_get, invoice_create, catalog_list, trigger.

environment
Which Square host to call. Optional. Default connect.squareup.com.
Allowed values: connect.squareup.com or connect.squareupsandbox.com.

id
The payment, order, or customer id. Optional on the port. Required for payment_get, order_get, and customer_get.
Allowed values: the Square id for that call.

source_id
Where the payment funds come from. Optional on the port. Required for payment_create.
Allowed values: a payment token from the Web Payments SDK, a card on file id, CASH, or EXTERNAL. The create payment page documents those. Never a card number. Minimum length 1.

idempotency_key
A unique key so a retry does not create a second payment, refund, order, or invoice. Optional on the port. Required for payment_create and refund_create. Also sent on order_create and invoice_create.
Allowed values: a unique string. The node describes it as a UUID. The create payment page allows any unique string from 1 to 45 characters. Use the same key when you retry a failed payment.

amount_money
How much to take or refund. Optional on the port. Required for payment_create and refund_create.
Allowed values: an object with amount and currency. amount is the smallest unit. An example is amount 100 and currency USD for 1.00 USD.

payment_id
The payment to refund. Optional on the port. Required for refund_create.
Allowed values: the payment id.

order
The order to create. Optional on the port. Required for order_create.
Allowed values: an object with location_id and line_items. Each line item can include name, quantity, and base_price_money.

given_name
Customer first name. Optional. Sent on customer_create.
Allowed values: text.

family_name
Customer last name. Optional. Sent on customer_create.
Allowed values: text.

email_address
Customer email. Optional. Sent on customer_create. This is personal data. Do not log it.
Allowed values: an email address.

invoice
The invoice to create. Optional on the port. Required for invoice_create.
Allowed values: an object with location_id, order_id, primary_recipient, and payment_requests.

types
Which catalog types to list. Optional. Sent on catalog_list.
Allowed values: a comma-separated list. The node names ITEM, ITEM_VARIATION, CATEGORY, TAX, DISCOUNT, MODIFIER, and IMAGE.

autocomplete
Whether to capture the payment immediately. Optional. Sent on payment_create.
Allowed values: true or false. True captures now. The node says that is the default. False only authorizes. The create payment page says a delayed capture uses false, and some gift-card options cannot be combined with true.

customer_id
A Square customer on the payment. Optional. Sent on payment_create.
Allowed values: the customer id.

reference_id
Your own reference. Optional. Sent on payment_create and customer_create.
Allowed values: text.

note
A note. Optional. Sent on payment_create and customer_create.
Allowed values: text.

reason
Why you are refunding. Optional. Sent on refund_create.
Allowed values: text.

phone_number
Customer phone. Optional. Sent on customer_create. This is personal data. Do not log it.
Allowed values: text.

company_name
Customer company. Optional. Sent on customer_create.
Allowed values: text.

Output port: output
You receive this object when the call succeeds. A webhook event uses the same object. The token and card data are never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when Square returns a status from 200 to 299. A payment can still be declined inside data.

http_status
The status code from Square.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body, or the webhook event.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default payment_create.
Allowed values: payment_create, payment_get, refund_create, order_create, order_get, customer_create, customer_get, invoice_create, catalog_list, trigger.

Access Token
Required. Sent as a bearer token. Never log it. Use a sandbox token with the sandbox host.
Allowed values: the Square access token.

Location Id
Optional. Sent as location_id on payment create. Orders and invoices carry their own location_id inside the order or invoice object.
Allowed values: the Square location id, or empty.

Environment
Optional. The host. Default connect.squareup.com.
Allowed values: connect.squareup.com or connect.squareupsandbox.com.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses 25 seconds.
Allowed values: a number of seconds.

Webhook Key
Optional. Required when operation is trigger. Routes the inbound webhook to this node.
Allowed values: a webhook key from the engine.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the token is removed from the message.

INVALID_INPUT means a payment is missing source_id, idempotency_key, or amount_money, a refund is missing the payment id or the key, an order or invoice object is missing, or a get is missing id. An idempotency key longer than 45 characters is rejected by the create payment page.

AUTH_FAILED means the token was rejected or it does not match the host.

RATE_LIMITED means Square asked you to slow down.

A name that starts with HTTP_ and a status number means Square returned an error status. Read http_status. Retry a payment with the same idempotency key. Do not mint a new key for the same attempt.

REQUEST_FAILED means the call did not finish, such as a timeout. The create payment page says a temporary internal error can be retried with the same key.
