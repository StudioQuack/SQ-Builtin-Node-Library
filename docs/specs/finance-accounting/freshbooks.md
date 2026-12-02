FRESHBOOKS

What this node is for
This node creates a client, creates and reads invoices, lists invoices, records a payment, and creates an expense in FreshBooks. Payments record an amount. They do not take a card number.

How it works
Calls go to https://api.freshbooks.com. The access token is sent as a bearer token. Mint it with OAuth at auth.freshbooks.com, outside this node. Every path includes /accounting/account/ and the account id.

Client create is POST /users/clients. The email, first name, last name, and organization you send are nested under client. You can also send a client object for any other client fields.

Invoice create is POST /invoices/invoices. customerid, create_date, currency_code, and lines are nested under invoice. The invoices page uses those same names. customerid and create_date are required by the node description. create_date is a date in year-month-day form. One invoice is GET /invoices/invoices/ and the id. The list is GET on that collection with page and per_page.

Payment create is POST /payments/payments. invoiceid, amount, date, and type are nested under payment. Expense create is POST /expenses/expenses. amount, categoryid, staffid, and date are nested under expense. The node description says categoryid and staffid are required for an expense.

If you choose trigger, the node does not call FreshBooks. It waits for an inbound webhook. Set Webhook Key. The input port is not used in that mode.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required for the HTTP calls. Send one object. Do not put the token on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: client_create, invoice_create, invoice_get, invoice_list, payment_create, expense_create, trigger.

id
The invoice id. Optional on the port. Required for invoice_get.
Allowed values: the invoice id.

client
Extra client fields. Optional. Sent on client_create. The named fields below are merged into this object.
Allowed values: an object. An example extra field is p_city.

invoice
Extra invoice fields. Optional. Sent on invoice_create. The named fields below are merged into this object.
Allowed values: an object. An example extra field is notes.

page
Which page of invoices. Optional. Sent on invoice_list.
Allowed values: a number.

per_page
How many invoices on a page. Optional. Sent on invoice_list.
Allowed values: a number.

payment
Extra payment fields. Optional. Sent on payment_create. The named fields below are merged into this object.
Allowed values: an object. An example extra field is note.

expense
Extra expense fields. Optional. Sent on expense_create. The named fields below are merged into this object.
Allowed values: an object. An example extra field is vendor.

email
The client email. Optional. Nested as client.email on client_create. This is personal data. Do not log it.
Allowed values: an email address.

fname
The client first name. Optional. Nested as client.fname on client_create.
Allowed values: text.

lname
The client last name. Optional. Nested as client.lname on client_create.
Allowed values: text.

organization
The client organization. Optional. Nested as client.organization on client_create.
Allowed values: text.

customerid
The client the invoice is for. Optional on the port. The node description says it is required for invoice_create. Nested as invoice.customerid. The stored default is 0.
Allowed values: a number, the client id. The invoices page filters and stores this same id.

create_date
The invoice date. Optional on the port. The node description says it is required for invoice_create. Nested as invoice.create_date.
Allowed values: a date in year-month-day form, such as 2026-11-01. The invoices page uses that form for create_date.

currency_code
The invoice currency. Optional. Nested as invoice.currency_code.
Allowed values: an ISO 4217 code, such as USD.

lines
The invoice lines. Optional. Nested as invoice.lines. The invoices page says lines decide the invoice amount.
Allowed values: a list. Each line can include a name, a qty, and a unit_cost object with amount and code.

invoiceid
The invoice a payment applies to. Optional. Nested as payment.invoiceid. The stored default is 0.
Allowed values: a number, the invoice id.

amount
The money on a payment or an expense. Optional. Nested as payment.amount or expense.amount.
Allowed values: an object with amount and code, such as amount 39.99 and code USD. This is not a card number.

date
The payment date or the expense date. Optional. Nested as payment.date or expense.date.
Allowed values: a date in year-month-day form, such as 2026-11-01.

type
The payment type. Optional. Nested as payment.type.
Allowed values: Check, Credit, Cash, Bank Transfer, PayPal, or Credit Card. Those are the common values named on the node.

categoryid
The expense category. Optional on the port. The node description says it is required for expense_create. Nested as expense.categoryid. The stored default is 0.
Allowed values: a number.

staffid
The staff member on the expense. Optional on the port. The node description says it is required for expense_create. Nested as expense.staffid. The stored default is 0.
Allowed values: a number.

Output port: output
You receive this object when the call succeeds. A webhook event uses the same object. Secrets are never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when FreshBooks returns a status from 200 to 299.

http_status
The status code from FreshBooks.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body, or the webhook event. Clients and invoices contain personal data. Do not write those values to a log.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default client_create.
Allowed values: client_create, invoice_create, invoice_get, invoice_list, payment_create, expense_create, trigger.

Access Token
Required. An OAuth access token minted outside this node. Sent as a bearer token. Never log it.
Allowed values: the FreshBooks access token.

Account Id
Required. The account id in every path.
Allowed values: the FreshBooks account id.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses 25 seconds.
Allowed values: a number of seconds.

Webhook Key
Optional. Required when operation is trigger. Routes the inbound webhook to this node.
Allowed values: a webhook key from the engine.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the token is removed from the message.

INVALID_INPUT means the account id is missing, invoice get is missing id, an invoice is missing customerid or create_date, or an expense is missing categoryid or staffid. A stored 0 is not a real id.

AUTH_FAILED means the token was rejected or it cannot access that account id.

RATE_LIMITED means FreshBooks asked you to slow down.

A name that starts with HTTP_ and a status number means FreshBooks returned an error status. Read http_status.

REQUEST_FAILED means the call did not finish, such as a timeout.
