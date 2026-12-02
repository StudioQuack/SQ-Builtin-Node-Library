QuickBooks

What this node is for

Official QuickBooks Online Accounting API v3, minorversion=75. One node; operations via operation. Pin minorversion=75 on query. Employee is a payroll/HR record, not an Intuit login. Sandbox host sandbox-quickbooks.api.intuit.com. No PAN on payment_create. Inbound webhooks: selecting the :listen operation (trigger) via webhook_key (the webhook key) blocks the canvas INPUT port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://{environment}. The node sends the access_token setting as a bearer token in the Authorization header.

Operations

bill_create

Sends POST to /v3/company/{realm_id}/bill. Required input: Line, VendorRef. Body fields: Line, VendorRef, TxnDate, DueDate, Id, SyncToken, sparse.

bill_get

Sends GET to /v3/company/{realm_id}/bill/{id}. Required input: realm_id, id.

bill_list

Sends GET to /v3/company/{realm_id}/query. Required input: realm_id. Query fields: query, minorversion.

bill_update

Sends POST to /v3/company/{realm_id}/bill. Required input: realm_id. Body fields: Id, SyncToken, sparse.

bill_delete

Sends POST to /v3/company/{realm_id}/bill. Required input: realm_id. Body fields: Id, SyncToken. Query fields: operation.

customer_create

Sends POST to /v3/company/{realm_id}/customer. Required input: realm_id. Body fields: DisplayName, GivenName, FamilyName, PrimaryEmailAddr, PrimaryPhone, CompanyName, BillAddr, Id, SyncToken, sparse.

customer_get

Sends GET to /v3/company/{realm_id}/customer/{id}. Required input: realm_id, id.

customer_list

Sends GET to /v3/company/{realm_id}/query. Required input: realm_id. Query fields: query, minorversion.

customer_update

Sends POST to /v3/company/{realm_id}/customer. Required input: realm_id. Body fields: DisplayName, GivenName, FamilyName, PrimaryEmailAddr, PrimaryPhone, CompanyName, BillAddr, Id, SyncToken, sparse.

employee_create

Sends POST to /v3/company/{realm_id}/employee. Required input: realm_id. Body fields: GivenName, FamilyName.

employee_get

Sends GET to /v3/company/{realm_id}/employee/{id}. Required input: realm_id, id.

employee_list

Sends GET to /v3/company/{realm_id}/query. Required input: realm_id. Query fields: query, minorversion.

estimate_create

Sends POST to /v3/company/{realm_id}/estimate. Required input: Line, CustomerRef. Body fields: Line, CustomerRef, TxnDate, DueDate, PrivateNote, BillEmail, Id, SyncToken, sparse.

estimate_get

Sends GET to /v3/company/{realm_id}/estimate/{id}. Required input: realm_id, id.

estimate_list

Sends GET to /v3/company/{realm_id}/query. Required input: realm_id. Query fields: query, minorversion.

estimate_update

Sends POST to /v3/company/{realm_id}/estimate. Required input: realm_id. Body fields: Line, CustomerRef, TxnDate, DueDate, PrivateNote, BillEmail, Id, SyncToken, sparse.

estimate_send

Sends POST to /v3/company/{realm_id}/estimate/{id}/send. Required input: realm_id, id.

invoice_create

Sends POST to /v3/company/{realm_id}/invoice. Required input: Line, CustomerRef. Body fields: Line, CustomerRef, TxnDate, DueDate, PrivateNote, BillEmail, Id, SyncToken, sparse.

invoice_get

Sends GET to /v3/company/{realm_id}/invoice/{id}. Required input: realm_id, id.

invoice_list

Sends GET to /v3/company/{realm_id}/query. Required input: realm_id. Query fields: query, minorversion.

invoice_update

Sends POST to /v3/company/{realm_id}/invoice. Required input: realm_id. Body fields: Line, CustomerRef, TxnDate, DueDate, PrivateNote, BillEmail, Id, SyncToken, sparse.

invoice_send

Sends POST to /v3/company/{realm_id}/invoice/{id}/send. Required input: realm_id, id.

payment_create

Sends POST to /v3/company/{realm_id}/payment. Required input: realm_id. Body fields: CustomerRef, TotalAmt, TxnDate, PaymentRefNum, Line, Id, SyncToken, sparse.

payment_get

Sends GET to /v3/company/{realm_id}/payment/{id}. Required input: realm_id, id.

payment_list

Sends GET to /v3/company/{realm_id}/query. Required input: realm_id. Query fields: query, minorversion.

payment_update

Sends POST to /v3/company/{realm_id}/payment. Required input: realm_id. Body fields: Id, SyncToken.

payment_delete

Sends POST to /v3/company/{realm_id}/payment. Required input: realm_id. Body fields: Id, SyncToken. Query fields: operation.

payment_void

Sends POST to /v3/company/{realm_id}/payment. Required input: realm_id. Body fields: Id, SyncToken. Query fields: operation.

purchase_get

Sends GET to /v3/company/{realm_id}/purchase/{id}. Required input: realm_id, id.

purchase_list

Sends GET to /v3/company/{realm_id}/query. Required input: realm_id. Query fields: query, minorversion.

report_transaction

Sends GET to /v3/company/{realm_id}/reports/TransactionList. Required input: realm_id. Query fields: start_date, end_date.

vendor_create

Sends POST to /v3/company/{realm_id}/vendor. Required input: realm_id. Body fields: DisplayName, GivenName, FamilyName, PrimaryEmailAddr, PrimaryPhone, CompanyName, Id, SyncToken, sparse.

vendor_get

Sends GET to /v3/company/{realm_id}/vendor/{id}. Required input: realm_id, id.

vendor_list

Sends GET to /v3/company/{realm_id}/query. Required input: realm_id. Query fields: query, minorversion.

vendor_update

Sends POST to /v3/company/{realm_id}/vendor. Required input: realm_id. Body fields: DisplayName, GivenName, FamilyName, PrimaryEmailAddr, PrimaryPhone, CompanyName, Id, SyncToken, sparse.

trigger

This operation does not send an HTTP request. An inbound message starts the workflow, and the input port is not used for that call.

Input port: input

This port is required. Send one object. Per-operation fields for QuickBooks. Secrets never on this port.

operation
Overrides config operation. trigger (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port).
Optional.
Allowed values: bill_create, bill_get, bill_list, bill_update, bill_delete, customer_create, customer_get, customer_list, customer_update, employee_create, employee_get, employee_list, estimate_create, estimate_get, estimate_list, estimate_update, estimate_send, invoice_create, invoice_get, invoice_list, invoice_update, invoice_send, payment_create, payment_get, payment_list, payment_update, payment_delete, payment_void, purchase_get, purchase_list, report_transaction, vendor_create, vendor_get, vendor_list, vendor_update, or trigger.

environment
sandbox-quickbooks.api.intuit.com vs quickbooks.api.intuit.com. Substituted into baseUrl as.
Optional.
Allowed values: text.

id
Resource id when the path uses {id}.
Optional.
Allowed values: text.

query
QuickBooks SELECT query or generic filter string.
Optional.
Allowed values: text.

Line
Request-body parameter Line for operations: bill_create, estimate_create, invoice_create.
Optional.
Allowed values: text.

VendorRef
Request-body parameter VendorRef for operation: bill_create.
Optional.
Allowed values: text.

minorversion
Query-string parameter minorversion for operations: bill_list, customer_list, employee_list, estimate_list, invoice_list, payment_list, purchase_list, vendor_list.
Optional.
Allowed values: text.

Id
Request-body parameter Id for operations: bill_update, bill_delete, customer_update, estimate_update, invoice_update, payment_update, payment_delete, payment_void, vendor_update.
Optional.
Allowed values: text.

SyncToken
Request-body parameter SyncToken for operations: bill_update, bill_delete, customer_update, estimate_update, invoice_update, payment_update, payment_delete, payment_void, vendor_update.
Optional.
Allowed values: text.

sparse
Request-body parameter sparse for operation: bill_update.
Optional.
Allowed values: text.

DisplayName
Request-body parameter DisplayName for operations: customer_create, customer_update, vendor_create, vendor_update.
Optional.
Allowed values: text.

GivenName
Request-body parameter GivenName for operation: employee_create.
Optional.
Allowed values: text.

FamilyName
Request-body parameter FamilyName for operation: employee_create.
Optional.
Allowed values: text.

PrimaryEmailAddr
customer/vendor create-update {Address}. Example: {"Address":"ada@example.com"}.
Optional.
Allowed values: an object.

PrimaryPhone
customer/vendor create-update {FreeFormNumber}.
Optional.
Allowed values: an object.

CompanyName
customer/vendor company name.
Optional.
Allowed values: text.

BillAddr
customer create-update billing address {Line1, City, CountrySubDivisionCode, PostalCode, Country}.
Optional.
Allowed values: an object.

TxnDate
invoice/estimate/payment/bill date YYYY-MM-DD. Example: 2026-10-31.
Optional.
Allowed values: text.

DueDate
invoice/estimate/bill due date YYYY-MM-DD.
Optional.
Allowed values: text.

PrivateNote
invoice/estimate private note.
Optional.
Allowed values: text.

BillEmail
invoice/estimate_send {Address}.
Optional.
Allowed values: an object.

PaymentRefNum
payment_create reference number.
Optional.
Allowed values: text.

CustomerRef
Request-body parameter CustomerRef for operations: estimate_create, invoice_create, payment_create.
Optional.
Allowed values: text.

TotalAmt
Request-body parameter TotalAmt for operation: payment_create.
Optional.
Allowed values: text.

start_date
Query-string parameter start_date for operation: report_transaction.
Optional.
Allowed values: text.

end_date
Query-string parameter end_date for operation: report_transaction.
Optional.
Allowed values: text.

Output port: output

You receive one object on this port when the node finishes. this node result: {status,http_status,data}. Inbound webhook events (:listen) emit normalized event data on output. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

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
HTTP verb to run. Default bill_create. Selecting trigger (:listen role) reveals webhook_key (the webhook key), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required.
Default: bill_create.
Allowed values: bill_create:Bill Create, bill_get:Bill Get, bill_list:Bill List, bill_update:Bill Update, bill_delete:Bill Delete, customer_create:Customer Create, customer_get:Customer Get, customer_list:Customer List, customer_update:Customer Update, employee_create:Employee Create, employee_get:Employee Get, employee_list:Employee List, estimate_create:Estimate Create, estimate_get:Estimate Get, estimate_list:Estimate List, estimate_update:Estimate Update, estimate_send:Estimate Send, invoice_create:Invoice Create, invoice_get:Invoice Get, invoice_list:Invoice List, invoice_update:Invoice Update, invoice_send:Invoice Send, payment_create:Payment Create, payment_get:Payment Get, payment_list:Payment List, payment_update:Payment Update, payment_delete:Payment Delete, payment_void:Payment Void, purchase_get:Purchase Get, purchase_list:Purchase List, report_transaction:Report Transaction, vendor_create:Vendor Create, vendor_get:Vendor Get, vendor_list:Vendor List, vendor_update:Vendor Update, or trigger:Trigger (Incoming):listen.

Access Token
OAuth access token minted outside StudioQuack (bearer Authorization). StudioQuack secret. Never INPUT, never logged.
Required.
Allowed values: a secret. Do not put this value on the input port.

Realm Id
Company realmId. Also accepted as path/input realm_id.
Required.
Allowed values: text.

Environment
sandbox-quickbooks.api.intuit.com vs quickbooks.api.intuit.com. Substituted into baseUrl as.
Optional.
Default: quickbooks.api.intuit.com.
Allowed values: quickbooks.api.intuit.com or sandbox-quickbooks.api.intuit.com.

Timeout Seconds
Connect+read timeout seconds. Default 25.
Optional.
Default: 25.
Allowed values: a number.

Webhook Key
Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional.
Allowed values: a webhook key for this environment.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
