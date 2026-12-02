XERO

What this node is for

Official Xero Accounting API 2.0.
https://developer.xero.com/documentation/api/accounting/overview. One node; operations
via operation. Expense Claims / Receipts / Employees decommissioned 2026-04-28, omitted.
Partner review required for Custom Connections.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://api.xero.com/api.xro/2.0. The Access Token setting is sent as an
Authorization Bearer token. On success the output has status ok, the HTTP status, and
data with the parsed body. Leave optional fields blank when you are not using them. Keep
credentials in the settings. Every call also sends Xero-Tenant-Id set from {tenant_id}.
A listen or trigger operation does not call the vendor. The input port is not used. Set
the webhook key. The event starts a message event. The Accounting API root is
https://api.xero.com/api.xro/2.0. OAuth 2.0 is required, and the vendor expects the
Xero-Tenant-Id header. This node sends that header from the tenant id setting. The
published OpenAPI creates contacts with PUT /Contacts and invoices with PUT /Invoices,
wrapped in a list object. This node creates them with POST and a flat JSON body. Expense
claims, receipts, and employees are not operations on this node.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

contact_create

POST https://api.xero.com/api.xro/2.0/Contacts. No input field is marked required. Body
fields: Name, EmailAddress, FirstName, LastName, Phones, Addresses, IsCustomer, and
IsSupplier.

contact_get

GET https://api.xero.com/api.xro/2.0/Contacts/{ContactID}. Requires ContactID. Path
fields: ContactID.

contact_list

GET https://api.xero.com/api.xro/2.0/Contacts. No input field is marked required. Query
fields: where, order, and page.

contact_update

POST https://api.xero.com/api.xro/2.0/Contacts. No input field is marked required. Body
fields: ContactID and Name.

invoice_create

POST https://api.xero.com/api.xro/2.0/Invoices. No input field is marked required. Body
fields: Type, Contact, LineItems, Date, DueDate, LineAmountTypes, InvoiceNumber,
Reference, Status, and CurrencyCode.

invoice_get

GET https://api.xero.com/api.xro/2.0/Invoices/{InvoiceID}. Requires InvoiceID. Path
fields: InvoiceID.

invoice_list

GET https://api.xero.com/api.xro/2.0/Invoices. No input field is marked required. Query
fields: where, Statuses, and page.

invoice_update

POST https://api.xero.com/api.xro/2.0/Invoices. No input field is marked required. Body
fields: InvoiceID, Status, Type, Contact, LineItems, Date, and DueDate.

payment_create

PUT https://api.xero.com/api.xro/2.0/Payments. No input field is marked required. Body
fields: Invoice, Account, Amount, Date, and Reference.

trigger

This choice does not call the vendor. It receives an inbound webhook and the workflow
starts from a message event. The input port is not used on that path. Set the webhook
key so the engine can route the call.

Input port: input

This port is required. Send one object. Do not put secrets on this port. Per-operation
fields for Xero. Secrets never on this port.

operation

Overrides config operation. Accepted values: contact_create or contact_get or
contact_list or contact_update or invoice_create or invoice_get or invoice_list or
invoice_update or payment_create or trigger. Optional.
Allowed values: contact_create, contact_get, contact_list, contact_update, invoice_create, invoice_get, invoice_list, invoice_update, payment_create, and trigger.

Name

Name. Contact_create can send it in the JSON body. contact_update can send it in the
JSON body. Optional.
Allowed values: text.

EmailAddress

EmailAddress. Contact_create can send it in the JSON body. Optional.
Allowed values: text.

ContactID

ContactID. Contact_get requires it in the URL path. contact_update can send it in the
JSON body. Optional here. Required for contact_get.
Allowed values: text.

where

Where. Contact_list can send it as a query parameter. invoice_list can send it as a
query parameter. Optional.
Allowed values: text.

order

Order. Contact_list can send it as a query parameter. Optional.
Allowed values: text.

page

Page. Contact_list can send it as a query parameter. invoice_list can send it as a query
parameter. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

Type

Type. Invoice_create can send it in the JSON body. invoice_update can send it in the
JSON body. Optional.
Allowed values: text.

Contact

Contact. Invoice_create can send it in the JSON body. invoice_update can send it in the
JSON body. Optional.
Allowed values: text.

LineItems

LineItems. Invoice_create can send it in the JSON body. invoice_update can send it in
the JSON body. Optional.
Allowed values: text.

InvoiceID

InvoiceID. Invoice_get requires it in the URL path. invoice_update can send it in the
JSON body. Optional here. Required for invoice_get.
Allowed values: text.

Statuses

Statuses. Invoice_list can send it as a query parameter. Optional.
Allowed values: text.

Status

Status. Invoice_create can send it in the JSON body. invoice_update can send it in the
JSON body. Optional.
Allowed values: text.

Invoice

Invoice. Payment_create can send it in the JSON body. Optional.
Allowed values: text.

Account

Account. Payment_create can send it in the JSON body. Optional.
Allowed values: text.

Amount

Amount. Payment_create can send it in the JSON body. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

Date

Invoice or payment date YYYY-MM-DD. invoice_create/update, payment_create. Example:
2026-01-15. https://developer.xero.com/documentation/api/accounting/invoices Optional.
Allowed values: text.

DueDate

Invoice due date YYYY-MM-DD. invoice_create/update. Example: 2026-02-14. Optional.
Allowed values: text.

LineAmountTypes

invoice_create. Accepted values: Exclusive or Inclusive or NoTax. Example: Exclusive.
Optional.
Allowed values: Exclusive, Inclusive, and NoTax.

InvoiceNumber

Invoice number. invoice_create. Example: INV-0100. Optional.
Allowed values: text.

Reference

Invoice or payment reference. invoice_create / payment_create. Optional.
Allowed values: text.

CurrencyCode

ISO 4217 currency. invoice_create. Example: USD. Optional.
Allowed values: text.

FirstName

Contact first name. contact_create. Example: Ada. Optional.
Allowed values: text.

LastName

Contact last name. contact_create. Example: Lovelace. Optional.
Allowed values: text.

Phones

Contact phones [{PhoneType, PhoneNumber}]. contact_create. PhoneType: DEFAULT or DDI or
MOBILE or FAX. Optional.
Allowed values: DEFAULT, DDI, MOBILE, and FAX.

Addresses

Contact addresses [{AddressType, AddressLine1, City, PostalCode, Country}]. AddressType:
POBOX or STREET. Optional.
Allowed values: POBOX and STREET.

IsCustomer

Mark contact as a customer. contact_create. Optional.
Allowed values: true or false.

IsSupplier

Mark contact as a supplier. contact_create. Optional.
Allowed values: true or false.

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

HTTP verb to run. Accepted values: contact_create or contact_get or contact_list or
contact_update or invoice_create or invoice_get or invoice_list or invoice_update or
payment_create or trigger. Default contact_create. Required.
Allowed values: contact_create, contact_get, contact_list, contact_update, invoice_create, invoice_get, invoice_list, invoice_update, payment_create, and trigger.
Default: contact_create.

Access Token

OAuth access token minted outside StudioQuack (bearer Authorization). StudioQuack
secret. Never INPUT, never logged. Store this as a credential. Do not send it on the
input. Required.
Allowed values: a secret.

Tenant Id

Xero organisation tenant id. Sent as Xero-Tenant-Id on every Accounting API call.
Required.
Allowed values: text.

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
