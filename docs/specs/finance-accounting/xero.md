XERO

What this node is for
This node creates, reads, lists, and updates contacts and invoices, and creates a payment, in the Xero Accounting API. Expense claims, receipts, and the old employees resource are not on this node. A custom connection may need Xero partner review before it can call a live organisation.

How it works
Calls go to https://api.xero.com/api.xro/2.0. The access token is sent as a bearer token. Mint it outside this node. Every call also sends the organisation id in the header Xero-Tenant-Id.

Create contact is POST /Contacts. Get contact is GET /Contacts/ and the contact id. List contacts is GET /Contacts. Update contact is POST /Contacts with the contact id in the body. Create invoice is POST /Invoices. Get invoice is GET /Invoices/ and the invoice id. List invoices is GET /Invoices. Update invoice is POST /Invoices. Create payment is PUT /Payments.

If you choose trigger, the node does not call Xero. It waits for an inbound webhook. Set Webhook Key. The input port is not used in that mode.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required for the HTTP calls. Send one object. Do not put the token on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: contact_create, contact_get, contact_list, contact_update, invoice_create, invoice_get, invoice_list, invoice_update, payment_create, trigger.

Name
The contact name. Optional. Sent on contact_create and contact_update.
Allowed values: text.

EmailAddress
The contact email. Optional. Sent on contact_create. This is personal data. Do not log it.
Allowed values: an email address.

ContactID
The contact id. Optional on the port. Required for contact_get. Also sent on contact_update.
Allowed values: the Xero contact id.

where
A filter. Optional. Sent on contact_list and invoice_list.
Allowed values: a Xero where expression. Leave it empty to skip the filter.

order
The contact list order. Optional. Sent on contact_list.
Allowed values: text the list accepts. Leave it empty to skip it.

page
Which page to return. Optional. Sent on contact_list and invoice_list.
Allowed values: a number.

Type
The invoice type. Optional. Sent on invoice_create and invoice_update. The port type is text.
Allowed values: text. The node does not list a closed set here. Use the invoice type the organisation expects, such as a sales invoice or a bill, in the form Xero accepts.

Contact
The contact on the invoice. Optional. Sent on invoice_create and invoice_update. The port type is text.
Allowed values: text that carries the contact, usually a ContactID.

LineItems
The invoice lines. Optional. Sent on invoice_create and invoice_update. The port type is text.
Allowed values: text that carries the line list. Each line normally has a description, a quantity, and a unit amount.

InvoiceID
The invoice id. Optional on the port. Required for invoice_get. Also sent on invoice_update.
Allowed values: the Xero invoice id.

Statuses
Which invoice statuses to list. Optional. Sent on invoice_list.
Allowed values: text, a comma-separated status list. Leave it empty to skip the filter.

Status
The invoice status on an update. Optional. Sent on invoice_update and also on invoice_create when you set it.
Allowed values: text, the status you want to set.

Invoice
The invoice a payment applies to. Optional. Sent on payment_create. The port type is text.
Allowed values: text that carries the invoice id.

Account
The bank account the payment uses. Optional. Sent on payment_create. The port type is text.
Allowed values: text that carries the account code or id.

Amount
The payment amount. Optional. Sent on payment_create.
Allowed values: a number. This is not a card number.

Date
The invoice date or the payment date. Optional. Sent on invoice_create, invoice_update, and payment_create.
Allowed values: a date in year-month-day form, such as 2026-01-15.

DueDate
The invoice due date. Optional. Sent on invoice_create and invoice_update.
Allowed values: a date in year-month-day form, such as 2026-02-14.

LineAmountTypes
How tax sits on the line amounts. Optional. Sent on invoice_create.
Allowed values: Exclusive, Inclusive, or NoTax.

InvoiceNumber
The invoice number. Optional. Sent on invoice_create.
Allowed values: text, such as INV-0100.

Reference
A reference on the invoice or the payment. Optional. Sent on invoice_create and payment_create.
Allowed values: text.

CurrencyCode
The invoice currency. Optional. Sent on invoice_create.
Allowed values: an ISO 4217 code, such as USD.

FirstName
The contact first name. Optional. Sent on contact_create.
Allowed values: text.

LastName
The contact last name. Optional. Sent on contact_create.
Allowed values: text.

Phones
The contact phone numbers. Optional. Sent on contact_create.
Allowed values: a list. Each item has PhoneType and PhoneNumber. PhoneType is DEFAULT, DDI, MOBILE, or FAX.

Addresses
The contact addresses. Optional. Sent on contact_create.
Allowed values: a list. Each item can include AddressType, AddressLine1, City, PostalCode, and Country. AddressType is POBOX or STREET.

IsCustomer
Whether the contact is a customer. Optional. Sent on contact_create. Default false.
Allowed values: true or false.

IsSupplier
Whether the contact is a supplier. Optional. Sent on contact_create. Default false.
Allowed values: true or false.

Output port: output
You receive this object when the call succeeds. A webhook event uses the same object. Secrets are never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when Xero returns a status from 200 to 299. Xero can also put a validation error in the body of a success response. Read data.

http_status
The status code from Xero.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body, or the webhook event. Contacts and invoices contain personal data. Do not write those values to a log.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default contact_create.
Allowed values: contact_create, contact_get, contact_list, contact_update, invoice_create, invoice_get, invoice_list, invoice_update, payment_create, trigger.

Access Token
Required. An OAuth access token minted outside this node. Sent as a bearer token. Never log it.
Allowed values: the Xero access token. A custom connection may need partner review.

Tenant Id
Required. Sent as Xero-Tenant-Id on every call.
Allowed values: the organisation tenant id.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses 25 seconds.
Allowed values: a number of seconds.

Webhook Key
Optional. Required when operation is trigger. Routes the inbound webhook to this node.
Allowed values: a webhook key from the engine.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the token is removed from the message.

INVALID_INPUT means a get is missing ContactID or InvoiceID, or a payment is missing Invoice, Account, or Amount. LineAmountTypes must be Exclusive, Inclusive, or NoTax. PhoneType and AddressType must be one of the values above.

AUTH_FAILED means the token was rejected, it expired, or Xero-Tenant-Id is not an organisation on that token.

RATE_LIMITED means Xero asked you to slow down.

A name that starts with HTTP_ and a status number means Xero returned an error status. Read http_status and data.

REQUEST_FAILED means the call did not finish, such as a timeout.
