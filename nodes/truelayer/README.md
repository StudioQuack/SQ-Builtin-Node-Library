TRUELAYER

What this node is for

Official TrueLayer Payments API v3 + Data API v3 (recommended for new data integrations;
Data v1 remains documented separately).
https://docs.truelayer.com/docs/enable-your-users-to-connect-their-bank-account.
auth_link = POST /v3/data-connections. accounts_list = GET /v3/connected-accounts with
Connection-Id. transactions_list = GET
/v3/connected-accounts/{account_id}/transactions/requests/{request_id} (v3 is async;
pass request_id from a prior create-request). Payments stay /v3/payments. UK only for
Data v3. Consent receipts required. Verify Tl-Signature on inbound webhooks. Sandbox:
api.truelayer-sandbox.com.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://api.truelayer.com. The Access Token setting is sent as an
Authorization Bearer token. On success the output has status ok, the HTTP status, and
data with the parsed body. Leave optional fields blank when you are not using them. Keep
credentials in the settings. A listen or trigger operation does not call the vendor. The
input port is not used. Set the webhook key. The event starts a message event.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

auth_link

POST https://api.truelayer.com/v3/data-connections. No input field is marked required.
Body fields: user, user_consent, hosted_page, authorization_flow, provider_selection,
data_access_type, and scopes.

accounts_list

GET https://api.truelayer.com/v3/connected-accounts. No input field is marked required.
Query fields: cursor and type. This call also sends Connection-Id is {connection_id}.

transactions_list

GET
https://api.truelayer.com/v3/connected-accounts/{account_id}/transactions/requests/{request_id}.
Requires account_id and request_id. Path fields: account_id and request_id. This call
also sends Connection-Id is {connection_id}.

payment_create

POST https://api.truelayer.com/v3/payments. No input field is marked required. Body
fields: amount_in_minor, currency, and payment_method.

payment_get

GET https://api.truelayer.com/v3/payments/{id}. Requires id. Path fields: id.

trigger

This choice does not call the vendor. It receives an inbound webhook and the workflow
starts from a message event. The input port is not used on that path. Set the webhook
key so the engine can route the call.

Input port: input

This port is required. Send one object. Do not put secrets on this port. Per-operation
fields for TrueLayer. Secrets never on this port.

operation

Overrides config operation. Accepted values: auth_link or accounts_list or
transactions_list or payment_create or payment_get or trigger. Data ops are Data API v3.
Optional.
Allowed values: auth_link, accounts_list, transactions_list, payment_create, payment_get, and trigger.

id

Resource id when the path uses {id}. Optional here. Required for payment_get.
Allowed values: text.

connection_id

Data API v3 Connection-Id header. Overrides config connection_id for accounts_list /
transactions_list. Optional.
Allowed values: text.

request_id

Data API v3 transactions request id. Required for transactions_list
GET./transactions/requests/{request_id}. Optional here. Required for transactions_list.
Allowed values: text.

account_id

Connected-account id for transactions_list path {account_id}. Optional here. Required
for transactions_list.
Allowed values: text.

user

Data API v3 user {id} for auth_link POST /v3/data-connections. Example:
{"id":"user-123"}. https://docs.truelayer.com/docs/create-a-data-connection Optional.
Allowed values: an object.

user_consent

auth_link user_consent {agreed, timestamp}. Example: {"agreed":true}. Optional.
Allowed values: an object.

hosted_page

auth_link hosted_page {return_uri, language}. Example:
{"return_uri":"https://example.com/cb"}. Optional.
Allowed values: an object.

authorization_flow

auth_link authorization_flow {provider_selection, redirect}. Official Data Connections
body. Optional.
Allowed values: an object.

provider_selection

auth_link provider_selection {type, filter}. Example: {"type":"user_selected"}.
Optional.
Allowed values: an object.

data_access_type

auth_link. Accepted values: ONETIME or RECURRING. Example: ONETIME. Optional.
Allowed values: ONETIME and RECURRING.

scopes

auth_link scopes. Example: ["accounts","transactions","balance"]. Optional.
Allowed values: a list.

cursor

Cursor. Accounts_list can send it as a query parameter. Optional.
Allowed values: text.

type

Type. Accounts_list can send it as a query parameter. Optional.
Allowed values: text.

amount_in_minor

payment_create amount in minor units. Example: 100 = 1.00 GBP. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

currency

payment_create ISO 4217. Example: GBP. Optional.
Allowed values: text.

payment_method

payment_create payment_method {type, provider_selection, beneficiary}. Required.
https://docs.truelayer.com/docs/create-a-payment Optional.
Allowed values: an object.

signing_key_id

KID for Tl-Signature on Payments v3 POSTs. Example: key-id-from-console. Optional.
Allowed values: text.

signing_private_key

ES512 private key PEM used to sign Payments v3 POSTs (Tl-Signature). Prefer config
secret. Example: -----BEGIN EC PRIVATE KEY-----… Optional.
Allowed values: text.

environment

API host environment. Accepted values: sandbox or production.
sandbox→api.truelayer-sandbox.com; production→api.truelayer.com. Example: sandbox.
Optional.
Allowed values: sandbox and production.

Output port: output

The node returns one object on this port. Inbound webhook events (:listen) emit
normalized event data on output. Errors raise a workflow error for the error boundary
event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED);
secrets are redacted.

status

ok on HTTP 2xx. Optional.
Allowed values: text.

http_status

Upstream HTTP status. Optional.
Allowed values: a number.

data

Parsed JSON body. Never secrets or PAN. Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

HTTP verb to run. Accepted values: auth_link or accounts_list or transactions_list or
payment_create or payment_get or trigger. Default auth_link = POST /v3/data-connections.
Data list ops require config/input connection_id (Connection-Id header). Required.
Allowed values: auth_link, accounts_list, transactions_list, payment_create, payment_get, and trigger.
Default: auth_link.

Access Token

TrueLayer bearer access token minted outside StudioQuack (Console
client_id/client_secret). Never INPUT, never logged. Store this as a credential. Do not
send it on the input. Required.
Allowed values: a secret.

Signing Key Id

KID required in Tl-Signature for Payments v3. From TrueLayer Console signing keys.
Optional.
Allowed values: text.

Signing Private Key

ES512 private key to sign all Payments v3 POSTs (Tl-Signature). Never log. Store this as
a credential. Do not send it on the input. Optional.
Allowed values: a secret.

Environment

api.truelayer-sandbox.com (sandbox) vs api.truelayer.com (production). Select host
environment; set matching access_token. Optional.
Allowed values: sandbox and production.
Default: production.

Timeout Seconds

Connect+read timeout seconds. Default 25. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

Connection Id

Data API v3 Connection-Id header. Returned by POST /v3/data-connections after the user
authorises. Required for accounts_list and transactions_list. Overridable on INPUT.
Optional.
Allowed values: text.

Webhook Key

Webhook key. The engine uses this key to route an inbound webhook to this node.
Optional.
Allowed values: a webhook key.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Inbound webhook events
(:listen) emit normalized event data on output. Errors raise a workflow error for the
error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code,
REQUEST_FAILED); secrets are redacted.
