QUICKBOOKS

What this node is for
This node creates, reads, lists, updates, and deletes bills, customers, estimates, invoices, payments, and vendors in QuickBooks Online. It also creates and reads employees, reads and lists purchases, sends an estimate or an invoice, voids a payment, and runs the transaction list report. An employee here is a payroll record, not an Intuit login. Do not send a card number on a payment.

How it works
The default host is https://quickbooks.api.intuit.com. The sandbox host is https://sandbox-quickbooks.api.intuit.com. The access token is sent as a bearer token. Mint it outside this node. Every path starts with /v3/company/ and the realm id, which is the company id.

A create or update is POST /v3/company/ and the realm id / and the entity name, such as invoice or bill. A read is GET that path plus the id. A list is GET /v3/company/ and the realm id /query. Send a QuickBooks SELECT statement in query. The node is built for minorversion 75. List calls send minorversion when you set it. Put 75 there.

Send estimate is POST the estimate path, the id, and /send. Send invoice is the same under invoice. The transaction report is GET /reports/TransactionList with start_date and end_date.

An update needs Id and SyncToken. Intuit says SyncToken is the version, it increases on every save, and an older token fails. Read the record first and send the SyncToken you just got. A stale update is error 5010. sparse true updates only the fields you send. On this node sparse is text, and it is sent on bill update. Other updates also accept Id and SyncToken.

Delete bill, delete payment, and void payment are POST on the entity with Id and SyncToken, and they add a query named operation. The only operation field on this node is the verb, so that query is filled with the verb, such as bill_delete or payment_void. QuickBooks expects the query value delete or void. This node does not have a separate field for that query value.

Line, VendorRef, and CustomerRef are text on this port. Intuit describes Line as the line items and CustomerRef as the customer. An invoice needs at least one line and a customer. Send the JSON text this field accepts.

If you choose trigger, the node does not call QuickBooks. It waits for an inbound webhook. Set Webhook Key. The input port is not used in that mode.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required for the HTTP calls. Send one object. Do not put the token on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: bill_create, bill_get, bill_list, bill_update, bill_delete, customer_create, customer_get, customer_list, customer_update, employee_create, employee_get, employee_list, estimate_create, estimate_get, estimate_list, estimate_update, estimate_send, invoice_create, invoice_get, invoice_list, invoice_update, invoice_send, payment_create, payment_get, payment_list, payment_update, payment_delete, payment_void, purchase_get, purchase_list, report_transaction, vendor_create, vendor_get, vendor_list, vendor_update, trigger.

environment
Which host to call. Optional. Default quickbooks.api.intuit.com.
Allowed values: quickbooks.api.intuit.com or sandbox-quickbooks.api.intuit.com.

id
The entity id in the path for a get or a send. Optional on the port. Required for every get and for estimate_send and invoice_send.
Allowed values: the QuickBooks id.

query
The SELECT statement for a list. Optional. Sent on every list call.
Allowed values: a QuickBooks query, such as a select from Invoice. Leave it empty only if you accept the default query behavior of the company.

Line
The line items. Optional on the port. Required for bill_create, estimate_create, and invoice_create. Also sent on invoice and estimate updates and on payment create. The port type is text.
Allowed values: text that carries the line list. Intuit requires at least one line on an invoice.

VendorRef
The vendor on a bill. Optional on the port. Required for bill_create. The port type is text.
Allowed values: text that carries the vendor reference, usually a value with the vendor id.

minorversion
The QuickBooks minor version on a list. Optional. Sent on bill, customer, employee, estimate, invoice, payment, purchase, and vendor lists.
Allowed values: text. This node is built for 75. Send 75.

Id
The entity id in an update, delete, or void body. Optional. Sent on bill update and delete, customer update, estimate update, invoice update, payment update, delete, and void, and vendor update.
Allowed values: the QuickBooks id. This is the body id. The path id for a get is the lowercase id field.

SyncToken
The version you read. Optional. Sent on the same update, delete, and void calls as Id. Intuit requires it for an update. An old value fails with stale object 5010.
Allowed values: the SyncToken from the latest read.

sparse
Whether the bill update changes only the fields you send. Optional. Sent on bill_update. The port type is text.
Allowed values: text. Send true for a partial update. Intuit uses sparse true the same way on an invoice.

DisplayName
The name shown for a customer or vendor. Optional. Sent on customer create and update, and vendor create and update.
Allowed values: text. QuickBooks often requires a display name on a customer.

GivenName
The person's first name. Optional. Sent on customer create and update, vendor create and update, and employee create.
Allowed values: text.

FamilyName
The person's last name. Optional. Sent on the same calls as GivenName, including employee create.
Allowed values: text.

PrimaryEmailAddr
The email object. Optional. Sent on customer and vendor create and update.
Allowed values: an object with Address, such as Address ada@example.com.

PrimaryPhone
The phone object. Optional. Sent on customer and vendor create and update.
Allowed values: an object with FreeFormNumber.

CompanyName
The company name. Optional. Sent on customer and vendor create and update.
Allowed values: text.

BillAddr
The billing address. Optional. Sent on customer create and update.
Allowed values: an object with Line1, City, CountrySubDivisionCode, PostalCode, and Country.

TxnDate
The transaction date. Optional. Sent on bill, estimate, invoice, and payment create, and on bill, estimate, and invoice update.
Allowed values: a date in year-month-day form, such as 2026-10-31.

DueDate
The due date. Optional. Sent on bill, estimate, and invoice create and on those updates.
Allowed values: a date in year-month-day form.

PrivateNote
A private note. Optional. Sent on estimate and invoice create and update.
Allowed values: text.

BillEmail
Where to email the estimate or invoice. Optional. Sent on estimate and invoice create and update.
Allowed values: an object with Address.

PaymentRefNum
Your payment reference. Optional. Sent on payment_create.
Allowed values: text.

CustomerRef
The customer. Optional on the port. Required for estimate_create and invoice_create. Also sent on payment_create and on estimate and invoice update. The port type is text.
Allowed values: text that carries the customer reference. Intuit requires a customer on an invoice.

TotalAmt
The payment amount. Optional. Sent on payment_create. The port type is text. This is not a card number.
Allowed values: a decimal as text.

start_date
The first day of the transaction report. Optional. Sent on report_transaction.
Allowed values: a date.

end_date
The last day of the transaction report. Optional. Sent on report_transaction.
Allowed values: a date.

Output port: output
You receive this object when the call succeeds. A webhook event uses the same object. Secrets are never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when QuickBooks returns a status from 200 to 299.

http_status
The status code from QuickBooks.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body, or the webhook event. Customers and invoices contain personal data. Do not write those values to a log. After a write, read SyncToken from data before the next update.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default bill_create.
Allowed values: the same list as the input operation, including trigger.

Access Token
Required. An OAuth access token minted outside this node. Sent as a bearer token. Never log it. Use a sandbox token with the sandbox host.
Allowed values: the QuickBooks access token.

Realm Id
Required. The company id in the path.
Allowed values: the realm id from the QuickBooks connection.

Environment
Optional. The host. Default quickbooks.api.intuit.com.
Allowed values: quickbooks.api.intuit.com or sandbox-quickbooks.api.intuit.com.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses 25 seconds.
Allowed values: a number of seconds.

Webhook Key
Optional. Required when operation is trigger. Routes the inbound webhook to this node.
Allowed values: a webhook key from the engine.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the token is removed from the message.

INVALID_INPUT means a create is missing Line, VendorRef, or CustomerRef, a get is missing id, or an update is missing Id or SyncToken. A list without minorversion 75 is not the version this node is built for.

AUTH_FAILED means the token was rejected, it expired, or the realm id is not on that token.

RATE_LIMITED means QuickBooks asked you to slow down.

A name that starts with HTTP_ and a status number means QuickBooks returned an error status. 5010 means the SyncToken is stale. Read the entity and try again. A delete or void can also fail because the operation query is the verb name rather than delete or void.

REQUEST_FAILED means the call did not finish, such as a timeout.
