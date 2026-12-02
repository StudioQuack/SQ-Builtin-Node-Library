BREX

What this node is for

Brex Payments API. Docs: https://developer.brex.com/openapi/payments_api/ vendor_create takes company_name, email, phone, payment_accounts.

How it works

Use it for Brex. Brex REST api.brex.com. Calls go to https://api.brex.com. The node sends an Authorization Bearer header using the api_token setting. Store that value as a secret. It is never logged. Pick an operation, then send the fields that operation needs. trigger does not call the service. It waits for a workflow message on a message start, catch, or boundary event. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

transaction_list
GET /v2/transactions/card/primary. Query fields: limit and cursor.

vendor_create
POST /v1/vendors. Requires company_name. Also sends email, phone, and payment_accounts.

transfer_create
POST /v1/transfers. Requires amount, description, and external_memo. Also sends originating_account, external_bank_account_id, and approval_type. External_bank_account_id is sent as counterparty.payment_instrument_id.

card_list
GET /v2/cards. Query fields: limit.

expense_list
GET /v1/expenses. Query fields: limit and cursor.

trigger
This does not call the service. It waits for a workflow message. Use a message start event, a message catch event, or a message boundary event.

Input port: input

This port is required. Send one object. Per-operation fields for Brex. Secrets never on this port.

operation
Official Brex Payments API verb. EXACT: transaction_list, vendor_create, transfer_create, card_list, expense_list, trigger. Example: vendor_create.
Optional.
Allowed values: text.

limit
Page size for transaction_list, card_list, expense_list. Example: 50.
Optional.
Also sent on transaction_list, card_list, and expense_list.
Allowed values: a number.

cursor
Cursor for transaction_list and expense_list.
Optional.
Also sent on transaction_list and expense_list.
Allowed values: text.

company_name
vendor_create required unique vendor name. Example: Schrute Farms.
Optional on the form. Required for vendor_create.
Allowed values: text.

amount
transfer_create required amount {amount, currency}. amount is the smallest currency unit (USD cents). Example: {"amount":100000,"currency":"USD"}.
Optional on the form. Required for transfer_create.
Allowed values: an object.

external_bank_account_id
transfer_create counterparty.payment_instrument_id (from vendor create). Example: pdinstl_….
Optional.
Also sent on transfer_create.
Allowed values: text.

email
vendor_create vendor email. Example: vendor@example.com.
Optional.
Also sent on vendor_create.
Allowed values: text.

phone
vendor_create vendor phone.
Optional.
Also sent on vendor_create.
Allowed values: text.

payment_accounts
type EXACT: ACH, DOMESTIC_WIRE, CHEQUE.
Optional.
Also sent on vendor_create.
Allowed values: a list.

description
transfer_create required internal description (not shown to the vendor).
Optional on the form. Required for transfer_create.
Allowed values: text.

external_memo
transfer_create required external memo (ACH description / wire instructions). Max 90 chars ACH/WIRE, 40 CHEQUE.
Optional on the form. Required for transfer_create.
Allowed values: text.

originating_account
transfer_create originating_account {type, id}. type EXACT: BREX_CASH. Example: {"type":"BREX_CASH","id":"dpacc_…"}.
Optional.
Also sent on transfer_create.
Allowed values: an object.

approval_type
transfer_create approval_type. EXACT: MANUAL (cash admin must approve). Omit for default policy.
Optional.
Also sent on transfer_create.
Allowed values: text.

idempotency_key
Header Idempotency-Key (required by Brex on vendor_create and transfer_create). Example: a UUID.
Optional.
Allowed values: text.

Output port: output

You receive this object when the call succeeds. this node result: {status,http_status,data}. Inbound webhook events (:listen) emit normalized event data on output.

status
ok on HTTP 2xx.
Optional.
Allowed values: text.

http_status
Upstream HTTP status.
Optional.
Allowed values: a number.

data
Parsed JSON body. Never secrets or PAN.
Optional.
Allowed values: an object.

Settings

Operation
HTTP verb to run. EXACT: transaction_list, vendor_create, transfer_create, card_list, expense_list, trigger. Default transaction_list.
Required.
Default: transaction_list.
Allowed values: transaction_list:Transaction List, vendor_create:Vendor Create, transfer_create:Transfer Create, card_list:Card List, expense_list:Expense List, trigger:Trigger (Incoming):listen.

Api Token
Brex credential (bearer Authorization). StudioQuack secret. Never INPUT, never logged.
Required.
Allowed values: a secret value. It is never logged.

Timeout Seconds
Connect+read timeout seconds. Default 25.
Optional.
Default: 25.
Allowed values: a number.

Webhook Key
A setting for this node.
Optional.
Allowed values: text.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later. The message operation does not use HTTP, so an HTTP status does not apply to it.
