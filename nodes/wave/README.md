WAVE

What this node is for

Official Wave public GraphQL.
https://developer.waveapps.com/hc/en-us/articles/360019968212-API-Reference. One node;
operations via operation. Single GraphQL endpoint. US/CA-centric. Supply official
mutations in query; never PAN.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://gql.waveapps.com/graphql. The Access Token setting is sent as an
Authorization Bearer token. On success the output has status ok, the HTTP status, and
data with the parsed body. Leave optional fields blank when you are not using them. Keep
credentials in the settings. A listen or trigger operation does not call the vendor. The
input port is not used. Set the webhook key. The event starts a message event.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

customer_create

POST https://gql.waveapps.com/graphql/public. No input field is marked required. Body
fields: query, businessId, name, firstName, lastName, email, currency, phone, mobile,
and website. Field placement: businessId is sent as variables.input.businessId, name is
sent as variables.input.name, firstName is sent as variables.input.firstName, lastName
is sent as variables.input.lastName, email is sent as variables.input.email, currency is
sent as variables.input.currency, phone is sent as variables.input.phone, mobile is sent
as variables.input.mobile, and website is sent as variables.input.website.

invoice_create

POST https://gql.waveapps.com/graphql/public. No input field is marked required. Body
fields: query, businessId, customerId, items, invoiceNumber, invoiceDate, dueDate,
currency, and memo. Field placement: businessId is sent as variables.input.businessId,
customerId is sent as variables.input.customerId, items is sent as
variables.input.items, invoiceNumber is sent as variables.input.invoiceNumber,
invoiceDate is sent as variables.input.invoiceDate, dueDate is sent as
variables.input.dueDate, currency is sent as variables.input.currency, and memo is sent
as variables.input.memo.

invoice_list

POST https://gql.waveapps.com/graphql/public. No input field is marked required. Body
fields: query, businessId, page, and pageSize. Field placement: businessId is sent as
variables.businessId, page is sent as variables.page, and pageSize is sent as
variables.pageSize.

transaction_list

POST https://gql.waveapps.com/graphql/public. No input field is marked required. Body
fields: query, businessId, page, and pageSize. Field placement: businessId is sent as
variables.businessId, page is sent as variables.page, and pageSize is sent as
variables.pageSize.

trigger

This choice does not call the vendor. It receives an inbound webhook and the workflow
starts from a message event. The input port is not used on that path. Set the webhook
key so the engine can route the call.

Input port: input

This port is required. Send one object. Do not put secrets on this port. Per-operation
fields for Wave. Secrets never on this port.

operation

Overrides config operation. Accepted values: customer_create or invoice_create or
invoice_list or transaction_list or trigger. Optional.
Allowed values: customer_create, invoice_create, invoice_list, transaction_list, and trigger.

query

GraphQL document. Required unless you rely on a stored default. customer_create uses
customerCreate; invoice_create uses invoiceCreate. See
https://developer.waveapps.com/hc/en-us/articles/360032569232-Mutation-Create-customer
Optional.
Allowed values: text.

businessId

Wave business id (GraphQL ID). Nested as variables.input.businessId on customer_create /
invoice_create, or variables.businessId on list ops. Required by Wave mutations.
https://developer.waveapps.com/hc/en-us/articles/360019968212-API-Reference Optional.
Allowed values: text.

name

Customer name (business or person). Required on customer_create. Nested as
variables.input.name. Example: Santa. Optional.
Allowed values: text.

firstName

Customer first name. customer_create. Nested as variables.input.firstName. Example:
Saint. Optional.
Allowed values: text.

lastName

Customer last name. customer_create. Nested as variables.input.lastName. Example:
Nicholas. Optional.
Allowed values: text.

email

Customer email. customer_create. PII, do not log. Nested as variables.input.email.
Optional.
Allowed values: text.

currency

ISO currency code. customer_create (customer default) or invoice_create. Example: CAD.
Optional.
Allowed values: text.

phone

Customer phone. customer_create. Nested as variables.input.phone. Optional.
Allowed values: text.

mobile

Customer mobile. customer_create. Nested as variables.input.mobile. Optional.
Allowed values: text.

website

Customer website. customer_create. Nested as variables.input.website. Optional.
Allowed values: text.

customerId

Wave customer id. Required on invoice_create. Nested as variables.input.customerId.
Optional.
Allowed values: text.

items

Invoice line items [{productId, quantity, price, description}]. invoice_create. Nested
as variables.input.items. Example: [{"productId":""}]. Optional.
Allowed values: a list.

invoiceNumber

Invoice number. invoice_create. Auto-assigned when omitted. Nested as
variables.input.invoiceNumber. Optional.
Allowed values: text.

invoiceDate

Invoice date YYYY-MM-DD. invoice_create. Nested as variables.input.invoiceDate.
Optional.
Allowed values: text.

dueDate

Invoice due date YYYY-MM-DD. invoice_create. Nested as variables.input.dueDate.
Optional.
Allowed values: text.

memo

Invoice memo. invoice_create. Nested as variables.input.memo. Optional.
Allowed values: text.

page

List page (1-based) for invoice_list / transaction_list. Nested as variables.page.
Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

pageSize

List page size for invoice_list / transaction_list. Nested as variables.pageSize.
Example: 20. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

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

HTTP verb to run. Accepted values: customer_create or invoice_create or invoice_list or
transaction_list or trigger. Default customer_create. Required.
Allowed values: customer_create, invoice_create, invoice_list, transaction_list, and trigger.
Default: customer_create.

Access Token

Wave credential (bearer Authorization). StudioQuack secret. Never INPUT, never logged.
Store this as a credential. Do not send it on the input. Required.
Allowed values: a secret.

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
