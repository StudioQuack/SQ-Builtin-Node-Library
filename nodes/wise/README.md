WISE

What this node is for

Official Wise Platform API. https://docs.wise.com. One node; operations via operation.
SCA and sanctions screening are Wise's. StudioQuack does not custody funds. Sandbox:
api.wise-sandbox.com (V1 api.sandbox.transferwise.tech retired 2026-06-30). Deprecated:
balance_list GET /v1/borderless-accounts, use balances_list GET
/v4/profiles/{profileId}/balances (types=STANDARD,SAVINGS). Deprecated: statement_get
borderless-accounts/./statement.json, use balance_statement_get GET
/v1/profiles/{profileId}/balance-statements/{balanceId}/statement.json.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://api.wise.com. The Api Token setting is sent as an Authorization
Bearer token. On success the output has status ok, the HTTP status, and data with the
parsed body. Leave optional fields blank when you are not using them. Keep credentials
in the settings. A listen or trigger operation does not call the vendor. The input port
is not used. Set the webhook key. The event starts a message event.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

balance_list

GET https://api.wise.com/v1/borderless-accounts. No input field is marked required.
Query fields: profileId.

balances_list

GET https://api.wise.com/v4/profiles/{profileId}/balances. Requires profileId. Path
fields: profileId. Query fields: types.

currency_list

GET https://api.wise.com/v1/currencies. No input field is marked required.

statement_get

GET
https://api.wise.com/v1/profiles/{profileId}/borderless-accounts/{accountId}/statement.json.
Requires profileId and accountId. Path fields: profileId and accountId. Query fields:
currency, intervalStart, and intervalEnd.

balance_statement_get

GET
https://api.wise.com/v1/profiles/{profileId}/balance-statements/{balanceId}/statement.json.
Requires profileId and balanceId. Path fields: profileId and balanceId. Query fields:
currency, intervalStart, and intervalEnd.

rate_get

GET https://api.wise.com/v1/rates. No input field is marked required. Query fields:
source and target.

profile_get

GET https://api.wise.com/v1/profiles/{profileId}. Requires profileId. Path fields:
profileId.

profile_list

GET https://api.wise.com/v1/profiles. No input field is marked required.

recipient_list

GET https://api.wise.com/v1/accounts. No input field is marked required. Query fields:
profileId.

quote_create

POST https://api.wise.com/v3/profiles/{profileId}/quotes. Requires profileId. Path
fields: profileId. Body fields: sourceCurrency, targetCurrency, sourceAmount, and
targetAmount.

quote_get

GET https://api.wise.com/v3/profiles/{profileId}/quotes/{quoteId}. Requires profileId
and quoteId. Path fields: profileId and quoteId.

transfer_create

POST https://api.wise.com/v1/transfers. No input field is marked required. Body fields:
targetAccount, quoteUuid, customerTransactionId, and details.

transfer_get

GET https://api.wise.com/v1/transfers/{transferId}. Requires transferId. Path fields:
transferId.

transfer_list

GET https://api.wise.com/v1/transfers. No input field is marked required. Query fields:
profileId and limit.

transfer_delete

PUT https://api.wise.com/v1/transfers/{transferId}/cancel. Requires transferId. Path
fields: transferId.

transfer_execute

POST https://api.wise.com/v3/profiles/{profileId}/transfers/{transferId}/payments.
Requires profileId and transferId. Path fields: profileId and transferId. Body fields:
type.

trigger

This choice does not call the vendor. It receives an inbound webhook and the workflow
starts from a message event. The input port is not used on that path. Set the webhook
key so the engine can route the call.

Input port: input

This port is required. Send one object. Do not put secrets on this port. Per-operation
fields for Wise. Secrets never on this port.

operation

Overrides config operation. Accepted values: balance_list or balances_list or
currency_list or statement_get or balance_statement_get or rate_get or profile_get or
profile_list or recipient_list or quote_create or quote_get or transfer_create or
transfer_get or transfer_list or transfer_delete or transfer_execute or trigger.
Optional.
Allowed values: balance_list, balances_list, currency_list, statement_get, balance_statement_get, rate_get, profile_get, profile_list, recipient_list, quote_create, quote_get, transfer_create, transfer_get, transfer_list, transfer_delete, transfer_execute, and trigger.

profileId

ProfileId. Balance_list can send it as a query parameter. balances_list requires it in
the URL path. statement_get requires it in the URL path. balance_statement_get requires
it in the URL path. profile_get requires it in the URL path. recipient_list can send it
as a query parameter. quote_create requires it in the URL path. quote_get requires it in
the URL path. 2 more operations also use it. Optional here. Required for balances_list,
statement_get, balance_statement_get, profile_get, quote_create, quote_get, and
transfer_execute.
Allowed values: text.

types

Types. Balances_list can send it as a query parameter. Optional.
Allowed values: text.

accountId

URL path parameter accountId for operation: statement_get. Required by: statement_get.
Optional here. Required for statement_get.
Allowed values: text.

currency

Currency. Statement_get can send it as a query parameter. balance_statement_get can send
it as a query parameter. Optional.
Allowed values: text.

intervalStart

IntervalStart. Statement_get can send it as a query parameter. balance_statement_get can
send it as a query parameter. Optional.
Allowed values: text.

intervalEnd

IntervalEnd. Statement_get can send it as a query parameter. balance_statement_get can
send it as a query parameter. Optional.
Allowed values: text.

balanceId

URL path parameter balanceId for operation: balance_statement_get. Required by:
balance_statement_get. Optional here. Required for balance_statement_get.
Allowed values: text.

source

Source. Rate_get can send it as a query parameter. Optional.
Allowed values: text.

target

Target. Rate_get can send it as a query parameter. Optional.
Allowed values: text.

sourceCurrency

SourceCurrency. Quote_create can send it in the JSON body. Optional.
Allowed values: text.

targetCurrency

TargetCurrency. Quote_create can send it in the JSON body. Optional.
Allowed values: text.

sourceAmount

SourceAmount. Quote_create can send it in the JSON body. Optional.
Allowed values: text.

targetAmount

TargetAmount. Quote_create can send it in the JSON body. Optional.
Allowed values: text.

quoteId

URL path parameter quoteId for operation: quote_get. Required by: quote_get. Optional
here. Required for quote_get.
Allowed values: text.

targetAccount

TargetAccount. Transfer_create can send it in the JSON body. Optional.
Allowed values: text.

quoteUuid

QuoteUuid. Transfer_create can send it in the JSON body. Optional.
Allowed values: text.

customerTransactionId

CustomerTransactionId. Transfer_create can send it in the JSON body. Optional.
Allowed values: text.

transferId

URL path parameter transferId for operations: transfer_get, transfer_delete,
transfer_execute. Required by: transfer_get, transfer_delete, transfer_execute. Optional
here. Required for transfer_get, transfer_delete, and transfer_execute.
Allowed values: text.

limit

Limit. Transfer_list can send it as a query parameter. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

type

Type. Transfer_execute can send it in the JSON body. Optional.
Allowed values: text.

details

transfer_create extra details (reference). Example: {"reference":"Invoice 123"}.
https://docs.wise.com/api-docs/api-reference/transfer Optional.
Allowed values: an object.

environment

API host environment. Accepted values: sandbox or production.
sandbox→api.wise-sandbox.com; production→api.wise.com. Example: sandbox. Optional.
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

HTTP verb to run. Accepted values: balance_list or balances_list or currency_list or
statement_get or balance_statement_get or rate_get or profile_get or profile_list or
recipient_list or quote_create or quote_get or transfer_create or transfer_get or
transfer_list or transfer_delete or transfer_execute or trigger. Default balance_list.
Required.
Allowed values: balance_list, balances_list, currency_list, statement_get, balance_statement_get, rate_get, profile_get, profile_list, recipient_list, quote_create, quote_get, transfer_create, transfer_get, transfer_list, transfer_delete, transfer_execute, and trigger.
Default: balance_list.

Api Token

Wise credential (bearer Authorization). StudioQuack secret. Never INPUT, never logged.
Store this as a credential. Do not send it on the input. Required.
Allowed values: a secret.

Environment

api.wise-sandbox.com (sandbox) vs api.wise.com (production). Select host environment;
set matching api_token. Optional.
Allowed values: sandbox and production.
Default: production.

Timeout Seconds

Connect+read timeout seconds. Default 25. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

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
