FRESHBOOKS

What this node is for
This node uses the official FreshBooks REST (accounting/account/{accountid}). Docs:
https://www.freshbooks.com/api/start. FreshBooks . FreshBooks REST
(accounting/account/{accountid}).

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://api.freshbooks.com. The node sends Access Token as a bearer token. A successful call
returns status ok, the HTTP status, and the provider body in data. Listen or trigger operations
wait for an incoming event instead of calling out.

Operations

client_create
The node sends POST /accounting/account/account_id/users/clients. Required: account_id.

invoice_create
The node sends POST /accounting/account/account_id/invoices/invoices. Required: account_id.

invoice_get
The node sends GET /accounting/account/account_id/invoices/invoices/id. Required: account_id,
id.

invoice_list
The node sends GET /accounting/account/account_id/invoices/invoices. Required: account_id.

payment_create
The node sends POST /accounting/account/account_id/payments/payments. Required: account_id.

expense_create
The node sends POST /accounting/account/account_id/expenses/expenses. Required: account_id.

trigger
Trigger (Incoming). This waits for an incoming event and does not call out.

Input port: input
This port is required. Send one object.

operation
Overrides config operation. Accepted values: client_create, invoice_create, invoice_get,
invoice_list, payment_create, expense_create, trigger.
Optional. Text.
Allowed values: client_create (Client Create), invoice_create (Invoice Create), invoice_get
(Invoice Get), invoice_list (Invoice List), payment_create (Payment Create), expense_create
(Expense Create), trigger (Trigger (Incoming)).

id
Resource id when the path uses {id}. Required for invoice_get.
Optional. Text.

client
Client envelope escape hatch for client_create. Example: {"p_city":"Toronto"}. Used by
client_create.
Optional. An object.

invoice
Invoice envelope escape hatch for invoice_create. Example: {"notes":"Net 30"}. Used by
invoice_create.
Optional. An object.

page
Sent with the call as page. Used by invoice_list.
Optional. A number.

per_page
Sent with the call as per page. Used by invoice_list.
Optional. A number.

payment
Payment envelope escape hatch for payment_create. Example: {"note":"Check 1042"}. Used by
payment_create.
Optional. An object.

expense
Expense envelope escape hatch for expense_create. Example: {"vendor":"Staples"}. Used by
expense_create.
Optional. An object.

email
Client email on client_create. Nested as client.email. Example: ada@example.com. Used by
client_create.
Optional. Text.

fname
Client first name on client_create. Nested as client.fname. Example: Ada. Used by client_create.
Optional. Text.

lname
Client last name on client_create. Nested as client.lname. Example: Lovelace. Used by
client_create.
Optional. Text.

organization
Client organization on client_create. Nested as client.organization. Example: Analytical
Engines. Used by client_create.
Optional. Text.

customerid
Invoice customer id on invoice_create (required). Nested as invoice.customerid. Example: 123.
Used by invoice_create.
Optional. A number.

create_date
Invoice date YYYY-MM-DD on invoice_create (required). Nested as invoice.create_date. Example:
2026-11-01. Used by invoice_create.
Optional. Text.

currency_code
Invoice ISO-4217 currency on invoice_create. Nested as invoice.currency_code. Example: USD. Used
by invoice_create.
Optional. Text.

lines
Invoice line items on invoice_create. Nested as invoice.lines. Example:
[{"name":"Hours","qty":1,"unit_cost":{"amount":"100.00","code":"USD"}}]. Used by invoice_create.
Optional. A list.

invoiceid
Invoice id on payment_create. Nested as payment.invoiceid. Example: 456. Used by payment_create.
Optional. A number.

amount
Money object {amount, code} on payment_create (payment.amount) and expense_create
(expense.amount). Example: {"amount":"39.99","code":"USD"}. Used by payment_create,
expense_create.
Optional. An object.

date
YYYY-MM-DD on payment_create (payment.date) and expense_create (expense.date). Example:
2026-11-01. Used by payment_create, expense_create.
Optional. Text.

type
Payment type on payment_create. Nested as payment.type. Accepted common: Check, Credit, Cash,
Bank Transfer, PayPal, Credit Card. Example: Check. Used by payment_create.
Optional. Text.

categoryid
Expense category id on expense_create (required). Nested as expense.categoryid. Example: 1. Used
by expense_create.
Optional. A number.

staffid
Expense staff id on expense_create (required). Nested as expense.staffid. Example: 1. Used by
expense_create.
Optional. A number.

Output port: output
This port is required. You receive one object.

status
ok on HTTP 2xx.
Optional. Text.

http_status
Upstream HTTP status.
Optional. A number.

data
Parsed JSON body. Never secrets or PAN.
Optional. An object.

Settings

Operation
HTTP verb to run. Accepted values: client_create, invoice_create, invoice_get, invoice_list,
payment_create, expense_create, trigger. Default client_create.
Required. A choice.
Allowed values: client_create (Client Create), invoice_create (Invoice Create), invoice_get
(Invoice Get), invoice_list (Invoice List), payment_create (Payment Create), expense_create
(Expense Create), trigger (Trigger (Incoming)).

Access Token
FreshBooks credential (bearer Authorization). StudioQuack secret. Never INPUT, never logged.
Store this as a secret. Do not send it on the input.
Required. A secret.

Account Id
FreshBooks accountid in the path.
Required. Text.

Timeout Seconds
Connect+read timeout seconds. Default 25.
Optional. A number.

Webhook Key
Identifies the incoming address for this node so an outside service can deliver events here. Use
it with a listen or trigger operation. Do not send this value on the input.
Optional. A webhook binding.
Shown when the operation is trigger.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
