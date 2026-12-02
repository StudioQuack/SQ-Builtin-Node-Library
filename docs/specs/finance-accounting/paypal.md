PAYPAL

What this node is for
This node creates and captures a PayPal order, refunds a capture, and creates, reads, and cancels payouts. Card numbers, card verification codes, track data, and raw bank account numbers must never be sent. Use a PayPal wallet, a vault token, or another processor token.

How it works
Set the host. The default is api-m.paypal.com. The sandbox host is api-m.sandbox.paypal.com. The access token is sent as a bearer token. Mint it outside this node with POST /v1/oauth2/token. This node does not mint the token.

Create order is POST /v2/checkout/orders. The orders page lists that create call. Capture is POST /v2/checkout/orders/ and the id /capture. Refund is POST /v2/payments/captures/ and the capture id /refund. Create payout is POST /v1/payments/payouts. Read a batch is GET /v1/payments/payouts/ and the batch id. Read one item is GET /v1/payments/payouts-item/ and the item id. Cancel one item is POST that item path /cancel.

If you choose trigger, the node does not call PayPal. It waits for an inbound webhook. Set Webhook Key. The input port is not used in that mode.

If the input leaves operation blank, the operation setting is used. The environment on the input overrides the environment setting when you set it.

Input port: input
This port is required for the HTTP calls. Send one object. Do not put the token or card data on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: order_create, order_capture, refund, payout_create, payout_get, payout_item_get, payout_item_cancel, trigger.

environment
Which PayPal host to call. Optional. Default api-m.paypal.com. The host becomes https:// and this value.
Allowed values: api-m.paypal.com or api-m.sandbox.paypal.com.

id
The order id for a capture, or the capture id for a refund. Optional on the port. Required for order_capture and refund.
Allowed values: the PayPal id for that call.

intent
What the order should do. Optional on the port. Required for order_create.
Allowed values: CAPTURE or AUTHORIZE.

purchase_units
What is being paid. Optional on the port. Required for order_create.
Allowed values: a list. Each item has an amount with currency_code and value. Value is a decimal string, such as 10.00, not minor units.

payer
The payer, when you already know them. Optional. Sent on order_create.
Allowed values: an object with name and email_address.

payment_source
How the order is funded. Optional. Sent on order_create.
Allowed values: an object such as paypal or a card token. Never a PAN.

application_context
How the payer returns and what they see. Optional. Sent on order_create.
Allowed values: an object. It can include return_url, cancel_url, brand_name, and user_action. user_action PAY_NOW is one value the node names.

invoice_id
Your invoice id on a refund. Optional. Sent on refund.
Allowed values: text, such as INV-1001.

note_to_payer
A note on the refund. Optional. Sent on refund.
Allowed values: text.

amount
A partial refund amount. Optional. Sent on refund. Leave it empty for a full refund.
Allowed values: an object with currency_code and value, such as currency_code USD and value 5.00.

sender_batch_header
The batch header for a payout. Optional. Sent on payout_create. The port type is text.
Allowed values: text that carries the sender batch header PayPal expects, including your sender_batch_id.

items
The payout lines. Optional. Sent on payout_create.
Allowed values: a list of payout items.

payout_batch_id
The batch to read. Optional on the port. Required for payout_get.
Allowed values: the payout batch id.

payout_item_id
The payout item. Optional on the port. Required for payout_item_get and payout_item_cancel.
Allowed values: the payout item id.

Output port: output
You receive this object when the call succeeds. A webhook event uses the same object. The token and card data are never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when PayPal returns a status from 200 to 299. An order can still need the payer to approve it. Read the order status in data.

http_status
The status code from PayPal.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body, or the webhook event.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default order_create.
Allowed values: order_create, order_capture, refund, payout_create, payout_get, payout_item_get, payout_item_cancel, trigger.

Access Token
Required. An OAuth access token minted outside this node. Sent as a bearer token. Never log it. Use a sandbox token with the sandbox host.
Allowed values: the access token.

Environment
Optional. The host. Default api-m.paypal.com.
Allowed values: api-m.paypal.com or api-m.sandbox.paypal.com.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses 25 seconds.
Allowed values: a number of seconds.

Webhook Key
Optional. Required when operation is trigger. Routes the inbound webhook to this node.
Allowed values: a webhook key from the engine.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the token is removed from the message.

INVALID_INPUT means an order is missing intent or purchase_units, a capture or refund is missing id, a payout read is missing the batch or item id, or card data was placed on the input.

AUTH_FAILED means the token was rejected, it expired, or a live token was sent to the sandbox host.

RATE_LIMITED means PayPal asked you to slow down.

A name that starts with HTTP_ and a status number means PayPal returned an error status. Read http_status. A capture before the payer approves the order fails even when the id looks right.

REQUEST_FAILED means the call did not finish, such as a timeout.
