ZOHO BOOKS

What this node is for

Official Zoho Books API v3. https://www.zoho.com/books/api/v3/introduction/. One node;
operations via operation. Distinct from Zoho CRM. No PAN. organization_id required. Data
centers: com or eu or in or com.au or jp or sa or ca or com.cn.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://www.zohoapis.{dc}/books/v3. The Access Token setting is sent in the
Authorization header after the prefix Zoho-oauthtoken. On success the output has status
ok, the HTTP status, and data with the parsed body. Leave optional fields blank when you
are not using them. Keep credentials in the settings. A listen or trigger operation does
not call the vendor. The input port is not used. Set the webhook key. The event starts a
message event. Every Books call needs organization_id. The token is sent as
Authorization: Zoho-oauthtoken, not the word Bearer. The host is
https://www.zohoapis.{dc}/books/v3. The vendor also publishes zohoapis.ae for the United
Arab Emirates. The data centers named for this node are com, eu, in, com.au, jp, sa, ca,
and com.cn.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

contact_create

POST https://www.zohoapis.{dc}/books/v3/contacts. No input field is marked required.
Body fields: contact_name, contact_type, company_name, email, phone, billing_address,
shipping_address, contact_persons, and payment_terms. Query fields: organization_id.

invoice_create

POST https://www.zohoapis.{dc}/books/v3/invoices. No input field is marked required.
Body fields: customer_id, line_items, invoice_number, date, due_date, payment_terms,
notes, and currency_id. Query fields: organization_id.

invoice_get

GET https://www.zohoapis.{dc}/books/v3/invoices/{invoice_id}. Requires invoice_id. Path
fields: invoice_id. Query fields: organization_id.

payment_create

POST https://www.zohoapis.{dc}/books/v3/customerpayments. No input field is marked
required. Body fields: customer_id, amount, payment_mode, date, invoices,
reference_number, description, and account_id. Query fields: organization_id.

bill_create

POST https://www.zohoapis.{dc}/books/v3/bills. No input field is marked required. Body
fields: vendor_id, line_items, bill_number, date, due_date, and notes. Query fields:
organization_id.

trigger

This choice does not call the vendor. It receives an inbound webhook and the workflow
starts from a message event. The input port is not used on that path. Set the webhook
key so the engine can route the call.

Input port: input

This port is required. Send one object. Do not put secrets on this port. Per-operation
fields for Zoho Books. Secrets never on this port.

operation

Overrides config operation. Accepted values: contact_create or invoice_create or
invoice_get or payment_create or bill_create or trigger. Optional.
Allowed values: contact_create, invoice_create, invoice_get, payment_create, bill_create, and trigger.

contact_name

Display name. Required on contact_create. Example: Acme Corp. Optional.
Allowed values: text.

customer_id

Customer contact id. Required on invoice_create and payment_create. Example:
8527119000000099001. Optional.
Allowed values: text.

line_items

Line items [{item_id, quantity, rate}] for invoice_create / bill_create. Required.
Example: [{"item_id":"…","quantity":1,"rate":100}]. Optional.
Allowed values: text.

invoice_id

URL path parameter invoice_id for operation: invoice_get. Required by: invoice_get.
Optional here. Required for invoice_get.
Allowed values: text.

amount

Payment amount. Required on payment_create. Example: 150.00. Optional.
Allowed values: text.

vendor_id

Vendor contact id. Required on bill_create. Optional.
Allowed values: text.

contact_type

Zoho Books contact type. Accepted values: customer or vendor. contact_create. Example:
customer. https://www.zoho.com/books/api/v3/contacts/ Optional.
Allowed values: customer and vendor.

company_name

Legal company name. contact_create. Example: Acme Corp. Optional.
Allowed values: text.

email

Contact email. contact_create. PII, do not log. Example: billing@example.com. Optional.
Allowed values: text.

phone

Contact phone. contact_create. PII, do not log. Optional.
Allowed values: text.

billing_address

Billing address {address,city,state,zip,country}. contact_create. Optional.
Allowed values: an object.

shipping_address

Shipping address {address,city,state,zip,country}. contact_create. Optional.
Allowed values: an object.

contact_persons

Contact persons [{first_name,last_name,email,phone}]. contact_create. Optional.
Allowed values: a list.

payment_terms

Net payment days. contact_create and invoice_create. Example: 15. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

invoice_number

Invoice number. invoice_create. Auto-generated when omitted. Max 100 chars. Optional.
Allowed values: text.

date

Document date YYYY-MM-DD. invoice_create, payment_create, bill_create. Example:
2026-01-15. Optional.
Allowed values: text.

due_date

Due date YYYY-MM-DD. invoice_create / bill_create. Optional.
Allowed values: text.

notes

Notes on invoice_create or bill_create. Optional.
Allowed values: text.

currency_id

Zoho currency id for invoice_create when not using the org default. Optional.
Allowed values: text.

payment_mode

payment_create. Accepted values: check or cash or creditcard or banktransfer or
bankremittance or autotransaction or others. Required by Zoho. Example: banktransfer.
Optional.
Allowed values: check, cash, creditcard, banktransfer, bankremittance, autotransaction, and others.

invoices

payment_create invoices [{invoice_id, amount_applied}]. Required by Zoho. Example:
[{"invoice_id":"123","amount_applied":50}]. Optional.
Allowed values: a list.

reference_number

Payment reference. payment_create. Max 100 chars. Optional.
Allowed values: text.

account_id

Deposit account id for payment_create. Optional.
Allowed values: text.

bill_number

Vendor bill number. bill_create. Example: BILL-001. Optional.
Allowed values: text.

description

Payment description / notes. payment_create. Example: Invoice settlement. Optional.
Allowed values: text.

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

HTTP verb to run. Accepted values: contact_create or invoice_create or invoice_get or
payment_create or bill_create or trigger. Default contact_create. Required.
Allowed values: contact_create, invoice_create, invoice_get, payment_create, bill_create, and trigger.
Default: contact_create.

Access Token

Zoho Books credential (header Authorization). StudioQuack secret. Never INPUT, never
logged. Store this as a credential. Do not send it on the input. Required.
Allowed values: a secret.

Organization Id

organization_id query on every call. Required.
Allowed values: text.

Dc

Data center TLD interpolated into https://www.zohoapis.{dc}/books/v3. Accepted values:
com or eu or in or com.au or jp or sa or ca or com.cn. Official:
https://www.zoho.com/books/api/v3/introduction/. Optional.
Allowed values: com, eu, and in.
Default: com.

Payment Terms

Net payment days. contact_create and invoice_create. Example: 15. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

Billing Address

Billing address {address,city,state,zip,country}. contact_create. Optional.
Allowed values: an object.

Shipping Address

Shipping address {address,city,state,zip,country}. contact_create. Optional.
Allowed values: an object.

Company Name

Legal company name. contact_create. Example: Acme Corp. Optional.
Allowed values: text.

Contact Name

Display name. Required on contact_create. Example: Acme Corp. Optional.
Allowed values: text.

Email

Contact email. contact_create. PII, do not log. Example: billing@example.com. Optional.
Allowed values: text.

Contact Type

Zoho Books contact type. Accepted values: customer or vendor. contact_create. Example:
customer. https://www.zoho.com/books/api/v3/contacts/ Optional.
Allowed values: customer and vendor.

Contact Persons

Contact persons [{first_name,last_name,email,phone}]. contact_create. Optional.
Allowed values: a list.

Phone

Contact phone. contact_create. PII, do not log. Optional.
Allowed values: text.

Customer ID

Customer contact id. Required on invoice_create and payment_create. Example:
8527119000000099001. Optional.
Allowed values: text.

Notes

Notes on invoice_create or bill_create. Optional.
Allowed values: text.

Due Date

Due date YYYY-MM-DD. invoice_create / bill_create. Optional.
Allowed values: text.

Date

Document date YYYY-MM-DD. invoice_create, payment_create, bill_create. Example:
2026-01-15. Optional.
Allowed values: text.

Currency ID

Zoho currency id for invoice_create when not using the org default. Optional.
Allowed values: text.

Line Items

Line items [{item_id, quantity, rate}] for invoice_create / bill_create. Required.
Example: [{"item_id":"…","quantity":1,"rate":100}]. Optional.
Allowed values: text.

Invoice Number

Invoice number. invoice_create. Auto-generated when omitted. Max 100 chars. Optional.
Allowed values: text.

Invoice ID

URL path parameter invoice_id for operation: invoice_get. Required by: invoice_get.
Optional here. Required for invoice_get.
Allowed values: text.

Payment Mode

payment_create. Accepted values: check or cash or creditcard or banktransfer or
bankremittance or autotransaction or others. Required by Zoho. Example: banktransfer.
Optional.
Allowed values: check, cash, creditcard, banktransfer, bankremittance, autotransaction, and others.

Reference Number

Payment reference. payment_create. Max 100 chars. Optional.
Allowed values: text.

Amount

Payment amount. Required on payment_create. Example: 150.00. Optional.
Allowed values: text.

Description

Payment description / notes. payment_create. Example: Invoice settlement. Optional.
Allowed values: text.

Invoices

payment_create invoices [{invoice_id, amount_applied}]. Required by Zoho. Example:
[{"invoice_id":"123","amount_applied":50}]. Optional.
Allowed values: a list.

Account ID

Deposit account id for payment_create. Optional.
Allowed values: text.

Bill Number

Vendor bill number. bill_create. Example: BILL-001. Optional.
Allowed values: text.

Vendor ID

Vendor contact id. Required on bill_create. Optional.
Allowed values: text.

Timeout Seconds

Connect+read timeout seconds. Default 25. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

Webhook Key

Webhook key. The engine uses this key to route an inbound webhook to this node.
Optional.
Allowed values: a webhook key.

Webhook Custom Header Secret

Provider webhook secret verified in constant time against inbound header
X-Zoho-Webhook-Token. Never logged. Store this as a credential. Do not send it on the
input. Optional.
Allowed values: a secret.

Webhook Auth Header Name

HTTP header name carrying the provider webhook secret (default: X-Zoho-Webhook-Token).
Optional.
Allowed values: text.
Default: X-Zoho-Webhook-Token.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Inbound webhook events
(:listen) emit normalized event data on output. Errors raise a workflow error for the
error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code,
REQUEST_FAILED); secrets are redacted.
