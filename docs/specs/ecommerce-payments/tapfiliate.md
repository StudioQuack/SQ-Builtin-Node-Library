TAPFILIATE

What this node is for
This node creates an affiliate, records a click, records a conversion, and lists programs in Tapfiliate REST 1.6.

How it works
Calls go to https://api.tapfiliate.com/1.6. The API key is sent in the header X-Api-Key.

Create affiliate is POST /affiliates/. Create click is POST /clicks/. Create conversion is POST /conversions/. List programs is GET /programs/.

A conversion needs your own external id. It also needs a click id or a referral code so Tapfiliate can attribute it. The node requires the external id. Send click_id or referral_code with it.

There is no webhook listener on this node.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required. Send one object.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: affiliate_create, click_create, conversion_create, program_list.

firstname
Affiliate first name. Optional on the port. Required for affiliate_create.
Allowed values: text.

lastname
Affiliate last name. Optional on the port. Required for affiliate_create.
Allowed values: text.

email
Affiliate email. Optional on the port. Required for affiliate_create. This is personal data. Do not log it.
Allowed values: an email address.

referral_code
The affiliate referral code. Optional on the port. Required for click_create. On conversion_create, send this when you do not send click_id.
Allowed values: the referral code.

asset_id
A program filter. Optional. Sent on program_list.
Allowed values: the asset id. Leave it empty to list without that filter.

company
Affiliate company. Optional. Sent on affiliate_create.
Allowed values: text.

address
Affiliate address. Optional. Sent on affiliate_create.
Allowed values: an object with address, city, country, and zipcode.

source_id
A source id stored on the click. Optional. Sent on click_create.
Allowed values: text.

referrer
The page that sent the visitor. Optional. Sent on click_create.
Allowed values: an address.

click_id
An existing click. Optional. Sent on conversion_create. Use this or referral_code.
Allowed values: the click id.

coupon
A coupon on the conversion. Optional. Sent on conversion_create.
Allowed values: the coupon code.

external_id
Your id for the conversion. Optional on the port. Required for conversion_create. Tapfiliate uses it so the same conversion is not created twice.
Allowed values: text, such as order-1001.

amount
The conversion amount. Optional. Sent on conversion_create. The stored default is 0.
Allowed values: a number, such as 99.00.

currency
The currency of the amount. Optional. Sent on conversion_create.
Allowed values: an ISO currency code, such as EUR.

commission_type
How the commission is classed. Optional. Sent on conversion_create.
Allowed values: standard, first-promoter, or recurring.

customer_id
Your id for the customer. Optional. Sent on conversion_create.
Allowed values: text.

meta_data
Extra data stored on the conversion. Optional. Sent on conversion_create.
Allowed values: an object.

Output port: output
You receive this object when the call succeeds. Secrets are never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when Tapfiliate returns a status from 200 to 299.

http_status
The status code from Tapfiliate.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body. Affiliates and conversions can contain personal data. Do not write those values to a log.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default affiliate_create.
Allowed values: affiliate_create, click_create, conversion_create, program_list.

Api Key
Required. Sent as X-Api-Key. Never log it. The key can change commissions, so keep it on the server.
Allowed values: the API key from the Tapfiliate account.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses that same default of 25 seconds.
Allowed values: a number of seconds.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the key is removed from the message.

INVALID_INPUT means a required field is missing. An affiliate needs firstname, lastname, and email. A click needs referral_code. A conversion needs external_id, and it needs click_id or referral_code to attribute the sale.

AUTH_FAILED means the API key was rejected.

RATE_LIMITED means Tapfiliate asked you to slow down.

A name that starts with HTTP_ and a status number means Tapfiliate returned an error status. Read http_status.

REQUEST_FAILED means the call did not finish, such as a timeout.
