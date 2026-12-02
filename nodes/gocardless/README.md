GOCARDLESS

What this node is for
This node uses the official GoCardless Bank Debits API (GoCardless-Version 2015-07-06). Docs:
https://developer.gocardless.com/api-reference. GoCardless . GoCardless Bank Debits API
(GoCardless-Version 2015-07-06).

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is filled from your
settings. The pattern is https://environment. The node sends Access Token as a bearer token.
Every call also sends GoCardless-Version set to 2015-07-06, Accept set to application/json. A
successful call returns status ok, the HTTP status, and the provider body in data. Listen or
trigger operations wait for an incoming event instead of calling out. The vendor live host is
https://api.gocardless.com and the sandbox host is https://api-sandbox.gocardless.com. Both use
a bearer token. This node takes the host from the environment setting.

Operations

customer_create
The node sends POST /customers. No extra field is required.

mandate_create
The node sends POST /mandates. No extra field is required.

payment_create
The node sends POST /payments. No extra field is required.

payout_list
The node sends GET /payouts. No extra field is required.

trigger
Trigger (Incoming). This waits for an incoming event and does not call out.

Input port: input
This port is required. Send one object.

operation
Overrides config operation. Accepted values: customer_create, mandate_create, payment_create,
payout_list, trigger.
Optional. Text.
Allowed values: customer_create (Customer Create), mandate_create (Mandate Create),
payment_create (Payment Create), payout_list (Payout List), trigger (Trigger (Incoming)).

environment
Live api.gocardless.com vs sandbox api-sandbox.gocardless.com. Substituted into baseUrl as
https://{environment}. If you set this, it overrides the setting with the same name.
Optional. Text.

email
customer_create email. Nested to customers.email. Required. Example: ada@example.com. Used by
customer_create.
Optional. Text.

given_name
customer_create given_name. Nested to customers.given_name. Used by customer_create.
Optional. Text.

family_name
customer_create family_name. Nested to customers.family_name. Used by customer_create.
Optional. Text.

country_code
ISO 3166-1 alpha-2 for customer_create. Example: GB. Used by customer_create.
Optional. Text.

scheme
mandate_create scheme. Accepted values: bacs, sepa_core, sepa_cor1, becs, becs_nz, autogiro,
pad, pay_to. Nested to mandates.scheme. Used by mandate_create.
Optional. Text.

links
mandate_create {customer, customer_bank_account} or payment_create {mandate}. Nested into
mandates.links / payments.links. Used by mandate_create, payment_create.
Optional. An object.

amount
payment_create amount in pence/cents. Nested to payments.amount. Example: 1000. Used by
payment_create.
Optional. A number.

currency
payment_create ISO currency. Nested to payments.currency. Example: GBP. Used by payment_create.
Optional. Text.

limit
Sent with the call as limit. Used by payout_list.
Optional. A number.

company_name
customer_create company_name. Used by customer_create.
Optional. Text.

address_line1
customer_create address_line1. Used by customer_create.
Optional. Text.

address_line2
customer_create address_line2. Used by customer_create.
Optional. Text.

city
customer_create city. Used by customer_create.
Optional. Text.

region
customer_create region. Used by customer_create.
Optional. Text.

postal_code
customer_create postal_code. Used by customer_create.
Optional. Text.

phone_number
customer_create phone_number. Used by customer_create.
Optional. Text.

metadata
Key/value metadata on customer_create, mandate_create, payment_create. Used by customer_create,
mandate_create, payment_create.
Optional. An object.

description
payment_create description. Used by payment_create.
Optional. Text.

charge_date
payment_create charge_date YYYY-MM-DD. Used by payment_create.
Optional. Text.

after
payout_list cursor after. Used by payout_list.
Optional. Text.

before
payout_list cursor before. Used by payout_list.
Optional. Text.

status
payout_list status filter. Used by payout_list.
Optional. Text.

Output port: output
This port is required. You receive one object.

status
ok on HTTP 2xx.
Optional. Text.

http_status
Upstream HTTP status.
Optional. A number.

data
Parsed JSON body. Never secrets or PAN.
Optional. An object.

Settings

Operation
HTTP verb to run. Accepted values: customer_create, mandate_create, payment_create, payout_list,
trigger. Default customer_create.
Required. A choice.
Allowed values: customer_create (Customer Create), mandate_create (Mandate Create),
payment_create (Payment Create), payout_list (Payout List), trigger (Trigger (Incoming)).

Access Token
GoCardless credential (bearer Authorization). StudioQuack secret. Never INPUT, never logged.
Store this as a secret. Do not send it on the input.
Required. A secret.

Environment
Live api.gocardless.com vs sandbox api-sandbox.gocardless.com. Substituted into baseUrl as
https://{environment}. The input value overrides this when both are set.
Optional. A choice.
Allowed values: api.gocardless.com, api-sandbox.gocardless.com.
Default: api.gocardless.com.

Timeout Seconds
Connect+read timeout seconds. Default 25.
Optional. A number.

Webhook Key
Identifies the incoming address for this node so an outside service can deliver events here. Use
it with a listen or trigger operation. Do not send this value on the input.
Optional. A webhook binding.
Shown when the operation is trigger.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
