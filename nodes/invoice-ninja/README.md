INVOICE NINJA

What this node is for

This node creates and manages clients, expenses, and invoices on your Invoice Ninja site, and it can email an invoice. You set the site address. The token is sent in the X-API-TOKEN header. Self-host: the connector baseUrl is invoicing.co; self-host URL must be the engine egress target. Inbound webhooks: selecting the :listen operation (trigger) via webhook_key (the webhook key) hides the input port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

The node calls the address in settings. The address shape is {base_url}. The credential in settings is sent in the X-API-TOKEN header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port. Listen operations do not call the provider. An incoming webhook starts the workflow, and the event is on the output port.

client_create
Sends POST {base_url}/api/v1/clients. No input field is required beyond the settings.

client_delete
Sends DELETE {base_url}/api/v1/clients/{id}. You must send id.

client_get
Sends GET {base_url}/api/v1/clients/{id}. You must send id.

client_list
Sends GET {base_url}/api/v1/clients. No input field is required beyond the settings.

expense_create
Sends POST {base_url}/api/v1/expenses. No input field is required beyond the settings.

expense_delete
Sends DELETE {base_url}/api/v1/expenses/{id}. You must send id.

expense_get
Sends GET {base_url}/api/v1/expenses/{id}. You must send id.

expense_list
Sends GET {base_url}/api/v1/expenses. No input field is required beyond the settings.

invoice_create
Sends POST {base_url}/api/v1/invoices. No input field is required beyond the settings.

invoice_delete
Sends DELETE {base_url}/api/v1/invoices/{id}. You must send id.

invoice_email
Sends POST {base_url}/api/v1/emails. No input field is required beyond the settings.

invoice_get
Sends GET {base_url}/api/v1/invoices/{id}. You must send id.

invoice_list
Sends GET {base_url}/api/v1/invoices. No input field is required beyond the settings.

payment_create
Sends POST {base_url}/api/v1/payments. No input field is required beyond the settings.

payment_delete
Sends DELETE {base_url}/api/v1/payments/{id}. You must send id.

payment_get
Sends GET {base_url}/api/v1/payments/{id}. You must send id.

payment_list
Sends GET {base_url}/api/v1/payments. No input field is required beyond the settings.

quote_create
Sends POST {base_url}/api/v1/quotes. No input field is required beyond the settings.

quote_delete
Sends DELETE {base_url}/api/v1/quotes/{id}. You must send id.

quote_email
Sends POST {base_url}/api/v1/emails. No input field is required beyond the settings.

quote_get
Sends GET {base_url}/api/v1/quotes/{id}. You must send id.

quote_list
Sends GET {base_url}/api/v1/quotes. No input field is required beyond the settings.

task_create
Sends POST {base_url}/api/v1/tasks. No input field is required beyond the settings.

task_delete
Sends DELETE {base_url}/api/v1/tasks/{id}. You must send id.

task_get
Sends GET {base_url}/api/v1/tasks/{id}. You must send id.

task_list
Sends GET {base_url}/api/v1/tasks. No input field is required beyond the settings.

trigger
Incoming webhook. The node does not call the provider. Set the webhook key and the provider secret in settings. The event arrives on the output port.

Input port: input

This port is required. Send one object. Per-operation fields for Invoice Ninja. Secrets never on this port.

operation
Overrides config operation. EXACT: client_create or client_delete or client_get or client_list or expense_create or expense_delete or expense_get or expense_list or invoice_create or invoice_delete or invoice_email or invoice_get or invoice_list or payment_create or payment_delete or payment_get or payment_list or quote_create or quote_delete or quote_email or quote_get or quote_list or task_create or task_delete or task_get or task_list or trigger. trigger (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (hides the input port).
Optional. Text.
Allowed values: client_create (Client Create), client_delete (Client Delete), client_get (Client Get), client_list (Client List), expense_create (Expense Create), expense_delete (Expense Delete), expense_get (Expense Get), expense_list (Expense List), invoice_create (Invoice Create), invoice_delete (Invoice Delete), invoice_email (Invoice Email), invoice_get (Invoice Get), invoice_list (Invoice List), payment_create (Payment Create), payment_delete (Payment Delete), payment_get (Payment Get), payment_list (Payment List), quote_create (Quote Create), quote_delete (Quote Delete), quote_email (Quote Email), quote_get (Quote Get), quote_list (Quote List), task_create (Task Create), task_delete (Task Delete), task_get (Task Get), task_list (Task List), or trigger (Trigger (Incoming)).

x_requested_with
X-Requested-With header (Invoice Ninja marks XMLHttpRequest required). Default XMLHttpRequest.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

base_url
Self-hosted Invoice Ninja instance URL (scheme + host, no trailing slash). Empty uses https://invoicing.co. Example: https://ninja.example.com.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

id
Hashed resource id for get/delete.
Optional. Text. Required when you run client_delete, client_get, expense_delete, expense_get, invoice_delete, or invoice_get and 6 more.
Allowed values: Text this field accepts. Leave it empty to omit it.

name
Client display name for client_create. Example: Contoso.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

contacts
Client contacts [{first_name, last_name, email}] for client_create.
Optional. List.
Allowed values: A list. Leave it empty to omit it.

per_page
Page size for list operations. Example: 20.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

page
Page number for client_list. Example: 1.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

amount
Amount for expense_create / payment_create. Example: 99.5.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

client_id
Client hashed id for invoice/quote/expense/payment/task create.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

line_items
Line items [{product_key, notes, cost, qty}] for invoice_create / quote_create.
Optional. List.
Allowed values: A list. Leave it empty to omit it.

entity
Email entity type for invoice_email / quote_email. EXACT: invoice or quote.
Optional. Text.
Allowed values: invoice or quote.

entity_id
Hashed id for invoice_email / quote_email.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

invoices
Payment invoices [{invoice_id, amount}] for payment_create.
Optional. List.
Allowed values: A list. Leave it empty to omit it.

description
Task description for task_create.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

website
Client website for client_create.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

vat_number
Client VAT number for client_create.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

address1
Client street for client_create.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

city
Client city for client_create.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

state
Client state for client_create.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

postal_code
Client postal code for client_create.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

country_id
Invoice Ninja country id for client_create. Example: 840.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

number
Document number for invoice_create / quote_create. Example: INV-0012.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

due_date
Due date YYYY-MM-DD for invoice_create / quote_create.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

discount
Discount for invoice_create / quote_create.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

po_number
PO number for invoice_create.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

public_notes
Public notes for invoice/quote/expense create.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

status_id
Invoice status id for invoice_create. Typical: 1 draft, 2 sent, 3 viewed.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

date
Date YYYY-MM-DD for expense_create / payment_create.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

category_id
Expense category id for expense_create.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

type_id
Payment type id for payment_create.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

time_log
Task time log JSON for task_create.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

rate
Task hourly rate for task_create.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

template
Email template for invoice_email / quote_email. Example: invoice.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. the connector result: {status,http_status,data}. Inbound webhook events (:listen) emit normalized event data on output. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
ok on HTTP 2xx.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

http_status
Upstream HTTP status.
Present when the result includes it. Number.
Allowed values: A number.

data
Parsed JSON body. Never secrets or PAN.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Stored as operation. HTTP verb to run. EXACT: client_create or client_delete or client_get or client_list or expense_create or expense_delete or expense_get or expense_list or invoice_create or invoice_delete or invoice_email or invoice_get or invoice_list or payment_create or payment_delete or payment_get or payment_list or quote_create or quote_delete or quote_email or quote_get or quote_list or task_create or task_delete or task_get or task_list or trigger. Default client_create. Selecting trigger (:listen role) reveals webhook_key (the webhook key), hides the input port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required. Choice. Default is client_create.
Allowed values: client_create (Client Create), client_delete (Client Delete), client_get (Client Get), client_list (Client List), expense_create (Expense Create), expense_delete (Expense Delete), expense_get (Expense Get), expense_list (Expense List), invoice_create (Invoice Create), invoice_delete (Invoice Delete), invoice_email (Invoice Email), invoice_get (Invoice Get), invoice_list (Invoice List), payment_create (Payment Create), payment_delete (Payment Delete), payment_get (Payment Get), payment_list (Payment List), quote_create (Quote Create), quote_delete (Quote Delete), quote_email (Quote Email), quote_get (Quote Get), quote_list (Quote List), task_create (Task Create), task_delete (Task Delete), task_get (Task Get), task_list (Task List), or trigger (Trigger (Incoming)).

Api Token
Stored as api_token. Invoice Ninja credential (header X-API-TOKEN). StudioQuack secret. Never input, never logged.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Base Url
Stored as base_url. Self-hosted Invoice Ninja instance URL (scheme + host, no trailing slash). Empty uses https://invoicing.co. Example: https://ninja.example.com.
Optional. Text. Default is https://invoicing.co.
Allowed values: Text this field accepts. Leave it empty to omit it.

X Requested With
Stored as x_requested_with. X-Requested-With header (Invoice Ninja marks XMLHttpRequest required). Default XMLHttpRequest.
Optional. Text. Default is XMLHttpRequest.
Allowed values: Text this field accepts. Leave it empty to omit it.

Timeout Seconds
Stored as timeout_seconds. Connect+read timeout seconds. Default 25.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

Webhook Key
Stored as webhook_key. Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional. Webhook key.
Allowed values: The webhook key issued for this node.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
