RECHARGE

What this node is for
This node reads a Recharge customer, lists subscriptions and charges, skips a charge on an address, and updates a shipping address. Card data stays with Recharge and Shopify. This node does not take a card number.

How it works
Calls go to https://api.rechargeapps.com over HTTPS. The API key is sent in the header X-Recharge-Access-Token, which is the header Recharge documents. The version is sent in X-Recharge-Version when Api Version is set. The default version is 2021-11.

Customer read is GET /customers/ and the id. Subscription list is GET /subscriptions. Skip is POST /addresses/ and the address id /charges/skip. Charge list is GET /charges. Address update is PUT /addresses/ and the id.

If you choose trigger, the node does not call Recharge. It waits for an inbound webhook. Set Webhook Key. The input port is not used in that mode.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required for the HTTP calls. Send one object.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: customer_get, subscription_list, subscription_skip, charge_list, address_update, trigger.

id
The customer id or the address id, depending on the call. Optional on the port. Required for customer_get and address_update.
Allowed values: the Recharge id.

customer_id
Limits a list to one customer. Optional. Sent on subscription_list and charge_list.
Allowed values: text, the customer id. Leave it empty to skip this filter.

address_id
The address used in the path or as a list filter. Optional on the port. Required for subscription_skip. Also sent on subscription_list when set.
Allowed values: the address id.

status
A status filter. Optional. Sent on subscription_list and charge_list.
Allowed values: text the API accepts for that list. Leave it empty to skip the filter. The token must include the read scope for that resource.

limit
How many rows to return. Optional. Sent on subscription_list and charge_list.
Allowed values: a number. Leave it empty to skip the query.

first_name
Address first name. Optional. Sent on address_update.
Allowed values: text.

last_name
Address last name. Optional. Sent on address_update.
Allowed values: text.

address1
Street line 1. Optional. Sent on address_update.
Allowed values: text.

address2
Street line 2. Optional. Sent on address_update.
Allowed values: text.

city
City. Optional. Sent on address_update.
Allowed values: text.

province
State or province. Optional. Sent on address_update.
Allowed values: text.

zip
Postal code. Optional. Sent on address_update.
Allowed values: text.

country
Country. Optional. Sent on address_update.
Allowed values: text, such as United States.

company
Company on the address. Optional. Sent on address_update.
Allowed values: text.

phone
Phone on the address. Optional. Sent on address_update. This is personal data. Do not log it.
Allowed values: text.

date
The charge date to skip. Optional on the port. Sent on subscription_skip.
Allowed values: a date in year-month-day form, such as 2026-11-15.

Output port: output
You receive this object when the call succeeds. A webhook event uses the same object. Secrets are never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when Recharge returns a status from 200 to 299.

http_status
The status code from Recharge.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body, or the webhook event. It can contain a customer address. Do not write those values to a log.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default customer_get.
Allowed values: customer_get, subscription_list, subscription_skip, charge_list, address_update, trigger.

Api Key
Required. The store API token. Sent as X-Recharge-Access-Token. Never log it. Give the token only the scopes this workflow needs, such as read_customers, read_subscriptions, or write access for an address change.
Allowed values: the token from Recharge.

Api Version
Optional. Sent as X-Recharge-Version. Default 2021-11. Recharge also still documents 2021-01. This node pins 2021-11 unless you change it.
Allowed values: a version string. Leave the default unless you have a reason to pin another dated version.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses that same default of 25 seconds.
Allowed values: a number of seconds.

Webhook Key
Optional. Required when operation is trigger. Routes the inbound webhook to this node.
Allowed values: a webhook key from the engine.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the token is removed from the message.

INVALID_INPUT means a required id is missing. Customer read and address update need id. Skip needs address_id.

AUTH_FAILED means the token was rejected or it lacks the scope for that resource.

RATE_LIMITED means Recharge asked you to slow down.

A name that starts with HTTP_ and a status number means Recharge returned an error status. Read http_status.

REQUEST_FAILED means the call did not finish, such as a timeout.
