Sage

What this node is for

Official Sage Business Cloud Accounting API v3.1. Bodies nest under contact / sales_invoice / contact_payment. X-Business header from config business_id. Access token minted outside this node (~5 min). Never log access_token.

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://api.accounting.sage.com/v3.1. The node sends the access_token setting as a bearer token in the Authorization header. The node also sends these headers: X-Business set to {business_id}.

Sage Accounting documents a bearer access token and the X-Business header to pick the business. This node sends that header from business_id.

Operations

contact_create

Sends POST to /contacts. Required input: name, contact_type_ids. Body fields: name, contact_type_ids, reference, tax_number, notes, email, telephone, main_address.

invoice_create

Sends POST to /sales_invoices. Required input: contact_id, date, invoice_lines. Body fields: contact_id, date, invoice_lines, reference, notes.

invoice_get

Sends GET to /sales_invoices/{id}. Required input: id.

payment_create

Sends POST to /contact_payments. Required input: transaction_type_id, contact_id, bank_account_id, date, total_amount. Body fields: transaction_type_id, contact_id, bank_account_id, date, total_amount, reference.

Input port: input

This port is required. Send one object. Per-operation fields for Sage. Secrets never on this port.

operation
Overrides config operation. trigger is an inbound event (workflow message event), not HTTP.
Optional.
Allowed values: contact_create, invoice_create, invoice_get, or payment_create.

id
Sales invoice GUID for invoice_get path /sales_invoices/{id}.
Optional.
Allowed values: text.

name
Contact display name. Nested as contact.name on contact_create. Required. Example: Acme Ltd.
Optional.
Allowed values: text.

contact_type_ids
Sage contact type GUIDs. Nested as contact.contact_type_ids on contact_create. Required. Customer CUSTOMER, supplier VENDOR. Example: ["CUSTOMER"].
Optional.
Allowed values: a list.

contact_id
Sage contact GUID. Required on invoice_create (sales_invoice.contact_id) and payment_create (contact_payment.contact_id).
Optional.
Allowed values: text.

invoice_lines
Official invoice line objects for invoice_create (sales_invoice.invoice_lines). Each line: description, ledger_account_id, quantity, unit_price, tax_rate_id. Required.
Optional.
Allowed values: a list.

transaction_type_id
Payment type GUID or key for payment_create (contact_payment.transaction_type_id). CUSTOMER_RECEIPT or VENDOR_PAYMENT. Required.
Optional.
Allowed values: text.

total_amount
Payment total. Nested as contact_payment.total_amount on payment_create. Required. Example: 100.00.
Optional.
Allowed values: a number.

reference
Your reference. contact_create becomes contact.reference; invoice_create becomes sales_invoice.reference; payment_create becomes contact_payment.reference.
Optional.
Allowed values: text.

tax_number
VAT/tax number. Nested as contact.tax_number on contact_create. Example: GB123456789.
Optional.
Allowed values: text.

notes
Free-text notes. contact_create becomes contact.notes; invoice_create becomes sales_invoice.notes.
Optional.
Allowed values: text.

email
Contact email. Nested as contact.email on contact_create. Example: billing@example.com.
Optional.
Allowed values: text.

telephone
Contact phone. Nested as contact.telephone on contact_create.
Optional.
Allowed values: text.

main_address
Official address object for contact_create (contact.main_address): address_line_1, city, postal_code, country_id.
Optional.
Allowed values: an object.

date
ISO date YYYY-MM-DD. Required on invoice_create (sales_invoice.date) and payment_create (contact_payment.date). Example: 2026-10-31.
Optional.
Allowed values: text.

bank_account_id
Sage bank account GUID. Required on payment_create (contact_payment.bank_account_id).
Optional.
Allowed values: text.

Output port: output

You receive one object on this port when the node finishes. this node result: {status,http_status,data}. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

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
HTTP verb to run. Default contact_create. operation=trigger is an inbound event. it does not open a socket. Use a workflow message start / catch / boundary event; StudioQuack webhook an inbound event correlates onto those events. There is no Webhook node.
Required.
Default: contact_create.
Allowed values: contact_create, invoice_create, invoice_get, or payment_create.

Access Token
Sage credential (bearer Authorization). StudioQuack secret. Never INPUT, never logged.
Required.
Allowed values: a secret. Do not put this value on the input port.

Business Id
Sage Business Cloud Accounting X-Business header. Required for multi-business tokens. Sent on every request.
Required.
Allowed values: text.

Timeout Seconds
Connect+read timeout seconds. Default 25.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
