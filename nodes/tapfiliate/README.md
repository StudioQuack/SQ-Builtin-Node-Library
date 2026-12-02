Tapfiliate

What this node is for

Tapfiliate REST 1.6. Conversion_create requires external_id plus click_id or referral_code. Auth header X-Api-Key. Never log api_key.

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://api.tapfiliate.com/1.6. The node sends the api_key setting in the X-Api-Key header.

Operations

affiliate_create

Sends POST to /affiliates/. Required input: firstname, lastname, email. Body fields: firstname, lastname, email, company, address. Body format: application/json.

click_create

Sends POST to /clicks/. Required input: referral_code. Body fields: referral_code, source_id, referrer. Body format: application/json.

conversion_create

Sends POST to /conversions/. Required input: external_id. Body fields: click_id, referral_code, coupon, external_id, amount, currency, commission_type, customer_id, meta_data. Body format: application/json.

program_list

Sends GET to /programs/. Query fields: asset_id.

Input port: input

This port is required. Send one object. One official API operation. Secrets stay in settings.

operation
Official API verb. Blank uses settings.operation. trigger is an inbound event (workflow message event), not an HTTP call.
Optional.
Allowed values: affiliate_create, click_create, conversion_create, or program_list.

firstname
Affiliate first name. Required on affiliate_create.
Optional.
Allowed values: text.

lastname
Affiliate last name. Required on affiliate_create.
Optional.
Allowed values: text.

email
Affiliate email. Required on affiliate_create.
Optional.
Allowed values: text.

referral_code
Referral code on click_create (required) and conversion_create (when click_id omitted).
Optional.
Allowed values: text.

asset_id
program_list query asset_id to filter programs.
Optional.
Allowed values: text.

company
Affiliate company on affiliate_create.
Optional.
Allowed values: text.

address
Affiliate address object on affiliate_create (address, city, country, zipcode).
Optional.
Allowed values: an object.

source_id
Optional source_id on click_create.
Optional.
Allowed values: text.

referrer
Referrer URL on click_create.
Optional.
Allowed values: text.

click_id
Existing click id on conversion_create. Alternative to referral_code.
Optional.
Allowed values: text.

coupon
Coupon code on conversion_create.
Optional.
Allowed values: text.

external_id
Your unique conversion id on conversion_create. Required. Used for idempotency. Example: order-1001.
Optional.
Allowed values: text.

amount
Conversion amount on conversion_create. Example: 99.00.
Optional.
Allowed values: a number.

currency
ISO currency on conversion_create. Example: EUR.
Optional.
Allowed values: text.

commission_type
conversion_create commission_type. standard or first-promoter or recurring.
Optional.
Allowed values: text.

customer_id
Your customer id on conversion_create.
Optional.
Allowed values: text.

meta_data
conversion_create meta_data object.
Optional.
Allowed values: an object.

Output port: output

You receive one object on this port when the node finishes. status=ok + data on 2xx. Secrets never present. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
This is the status value.
Optional.
Allowed values: ok on HTTP 2xx.

http_status
Provider HTTP status. Never includes secrets.
Optional.
Allowed values: a number.

data
Parsed JSON body. May contain order PII. do not log values.
Optional.
Allowed values: an object.

Settings

Operation
HTTP verb for this node. trigger does not open a socket.
Required.
Default: affiliate_create.
Allowed values: affiliate_create, click_create, conversion_create, or program_list.

Api Key
StudioQuack secret. Auth type header. Never log. Customer owns the merchant account.
Required.
Allowed values: a secret. Do not put this value on the input port.

Timeout Seconds
Per-request HTTP timeout seconds (connect + read). =0 uses api_spec defaultTimeout.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
