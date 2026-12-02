COINBASE

What this node is for
This node lists brokerage accounts, lists fills, creates an order, reads one historical order, and reads one product on Coinbase Advanced Trade REST v3. It is not Coinbase Pro. Pro was retired and this node does not call api.pro.coinbase.com. It also does not call the international derivatives gateway. That cutover is a different host and is not this node. This is not investment advice.

How it works
Calls go to https://api.coinbase.com. You bind a CDP JWT as the API key. This node sends it as a bearer token. It does not sign Coinbase access headers for you. Mint the JWT outside this node.

Account list is GET /api/v3/brokerage/accounts. Fills are GET /api/v3/brokerage/orders/historical/fills. Create order is POST /api/v3/brokerage/orders. One order is GET /api/v3/brokerage/orders/historical/ and the id. One product is GET /api/v3/brokerage/market/products/ and the product id.

The create order page requires client_order_id, product_id, side, and order_configuration. product_id on that page is text, with an example BTC-USD. For equities it says to use the canonical product id from the products API, not the display ticker. Side is BUY or SELL. order_configuration is an object that picks the order type and the size.

This node types product_id as a number and order_configuration as text. That is what the port accepts. The create order page uses a text product id and an object for the configuration. Send values this port can hold. A text product id such as BTC-USD does not fit a number field.

Trigger does not call Coinbase. It is an inbound event. There is no webhook key setting on this node.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required for the HTTP calls. Send one object. Do not put the JWT on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: account_list, transaction_list, order_create, order_get, price_get, trigger.

id
The order id. Optional on the port. Required for order_get.
Allowed values: the historical order id.

product_id
The product. Optional on the port. Required for price_get. Also sent on transaction_list and order_create. The port type is a number.
Allowed values: a number, because that is the type on this node. The create order page uses a text id such as BTC-USD. This node does not accept that text in this field.

limit
How many fills to return. Optional. Sent on transaction_list.
Allowed values: a number. Leave it empty to skip the query.

client_order_id
Your id for the order. Optional. Sent on order_create. The create order page requires it, and it must be unique. If you reuse an id, Coinbase returns the existing order instead of creating another.
Allowed values: text.

side
Which side of the book. Optional. Sent on order_create. The create order page requires it.
Allowed values: text. The page says BUY or SELL.

order_configuration
The order type and size. Optional. Sent on order_create. The port type is text. The create order page requires an object, for example a market or limit configuration. This node accepts text.
Allowed values: text. The page describes this as the order type and the size, and it is required there.

Output port: output
You receive this object when the call succeeds. Secrets are never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when Coinbase returns a status from 200 to 299.

http_status
The status code from Coinbase.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body. Orders and accounts can identify the holder. Do not write secrets to a log.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default account_list.
Allowed values: account_list, transaction_list, order_create, order_get, price_get, trigger. Trigger does not call Coinbase.

Api Key
Required. A CDP JWT minted outside this node. Sent as a bearer token. Never log it. This is not a Coinbase Pro key.
Allowed values: the JWT.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses 25 seconds.
Allowed values: a number of seconds.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the JWT is removed from the message.

INVALID_INPUT means price_get or order_get is missing its id, or an order is missing client_order_id, side, or order_configuration. product_id is a number on this node, so a text product id such as BTC-USD will not match the create order page.

AUTH_FAILED means the JWT was rejected, expired, or was signed for a different host. This node does not build the JWT.

RATE_LIMITED means Coinbase asked you to slow down.

A name that starts with HTTP_ and a status number means Coinbase returned an error status. Read http_status. A reused client_order_id returns the old order rather than an error.

REQUEST_FAILED means the call did not finish, such as a timeout. Some products are geo-restricted. A refusal for that reason is in the response, not a timeout.
