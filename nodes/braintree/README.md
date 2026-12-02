BRAINTREE

What this node is for

Official Braintree GraphQL (Braintree-Version 2019-01-01). Docs: https://developer.paypal.com/braintree/graphql/guides/making_api_calls.

How it works

Use it for Braintree. Braintree GraphQL (Braintree-Version 2019-01-01). Calls go to https://{environment}. A name in braces is filled from the setting with that name. The node sends HTTP Basic authentication using the credentials in the settings. The password or API key is a secret and is never logged. Pick an operation, then send the fields that operation needs. trigger does not call the service. It waits for a workflow message on a message start, catch, or boundary event. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

client_token_create
POST /graphql. Also sends variables, query, paymentMethodId, transactionId, amount, merchantAccountId, and 5 more. PaymentMethodId is sent as variables.paymentMethodId. TransactionId is sent as variables.transactionId. Amount is sent as variables.transaction.amount. MerchantAccountId is sent as variables.transaction.merchantAccountId. CustomerId is sent as variables.customerId. PlanId is sent as variables.subscription.planId. FirstName is sent as variables.customer.firstName. LastName is sent as variables.customer.lastName. Email is sent as variables.customer.email.

transaction_sale
POST /graphql. Also sends variables, query, paymentMethodId, transactionId, amount, merchantAccountId, and 5 more. PaymentMethodId is sent as variables.paymentMethodId. TransactionId is sent as variables.transactionId. Amount is sent as variables.transaction.amount. MerchantAccountId is sent as variables.transaction.merchantAccountId. CustomerId is sent as variables.customerId. PlanId is sent as variables.subscription.planId. FirstName is sent as variables.customer.firstName. LastName is sent as variables.customer.lastName. Email is sent as variables.customer.email.

transaction_void
POST /graphql. Also sends variables, query, paymentMethodId, transactionId, amount, merchantAccountId, and 5 more. PaymentMethodId is sent as variables.paymentMethodId. TransactionId is sent as variables.transactionId. Amount is sent as variables.transaction.amount. MerchantAccountId is sent as variables.transaction.merchantAccountId. CustomerId is sent as variables.customerId. PlanId is sent as variables.subscription.planId. FirstName is sent as variables.customer.firstName. LastName is sent as variables.customer.lastName. Email is sent as variables.customer.email.

transaction_refund
POST /graphql. Also sends variables, query, paymentMethodId, transactionId, amount, merchantAccountId, and 5 more. PaymentMethodId is sent as variables.paymentMethodId. TransactionId is sent as variables.transactionId. Amount is sent as variables.transaction.amount. MerchantAccountId is sent as variables.transaction.merchantAccountId. CustomerId is sent as variables.customerId. PlanId is sent as variables.subscription.planId. FirstName is sent as variables.customer.firstName. LastName is sent as variables.customer.lastName. Email is sent as variables.customer.email.

customer_create
POST /graphql. Also sends variables, query, paymentMethodId, transactionId, amount, merchantAccountId, and 5 more. PaymentMethodId is sent as variables.paymentMethodId. TransactionId is sent as variables.transactionId. Amount is sent as variables.transaction.amount. MerchantAccountId is sent as variables.transaction.merchantAccountId. CustomerId is sent as variables.customerId. PlanId is sent as variables.subscription.planId. FirstName is sent as variables.customer.firstName. LastName is sent as variables.customer.lastName. Email is sent as variables.customer.email.

subscription_create
POST /graphql. Also sends variables, query, paymentMethodId, transactionId, amount, merchantAccountId, and 5 more. PaymentMethodId is sent as variables.paymentMethodId. TransactionId is sent as variables.transactionId. Amount is sent as variables.transaction.amount. MerchantAccountId is sent as variables.transaction.merchantAccountId. CustomerId is sent as variables.customerId. PlanId is sent as variables.subscription.planId. FirstName is sent as variables.customer.firstName. LastName is sent as variables.customer.lastName. Email is sent as variables.customer.email.

trigger
This does not call the service. It waits for a workflow message. Use a message start event, a message catch event, or a message boundary event.

Input port: input

This port is required. Send one object. Per-operation fields for Braintree. Secrets never on this port.

operation
Overrides config operation. EXACT: client_token_create, transaction_sale, transaction_void, transaction_refund, customer_create, subscription_create, trigger.
Optional.
Allowed values: text.

environment
Sandbox vs production GraphQL host. Example: payments.sandbox.braintree-api.com.
Optional.
Allowed values: text.

query
Official GraphQL document (body query). Example: mutation Charge($input: ChargePaymentMethodInput!) { chargePaymentMethod(input: $input) { transaction { id status } } }.
Optional.
Also sent on client_token_create, transaction_sale, transaction_void, transaction_refund, customer_create, and subscription_create.
Allowed values: text.

variables
GraphQL variables envelope escape hatch. Purpose fields paymentMethodId/transactionId/amount/customerId/… merge into variables via bodyMap. The GraphQL query document is still required.
Optional.
Also sent on client_token_create, transaction_sale, transaction_void, transaction_refund, customer_create, and subscription_create.
Allowed values: an object.

paymentMethodId
Payment method id or nonce from Drop-in / client SDK (pm_ / fake-valid-nonce). NEVER a PAN. transaction_sale variables.paymentMethodId.
Optional.
Also sent on client_token_create, transaction_sale, transaction_void, transaction_refund, customer_create, and subscription_create.
Allowed values: text.

transactionId
transaction_void / transaction_refund GraphQL transaction id.
Optional.
Also sent on client_token_create, transaction_sale, transaction_void, transaction_refund, customer_create, and subscription_create.
Allowed values: text.

amount
transaction_sale / transaction_refund amount as a decimal string. Nested as variables.transaction.amount. Example: 10.00.
Optional.
Also sent on client_token_create, transaction_sale, transaction_void, transaction_refund, customer_create, and subscription_create.
Allowed values: text.

merchantAccountId
transaction_sale variables.transaction.merchantAccountId.
Optional.
Also sent on client_token_create, transaction_sale, transaction_void, transaction_refund, customer_create, and subscription_create.
Allowed values: text.

customerId
Vault customer id for sale / subscription / customer ops.
Optional.
Also sent on client_token_create, transaction_sale, transaction_void, transaction_refund, customer_create, and subscription_create.
Allowed values: text.

planId
subscription_create variables.subscription.planId.
Optional.
Also sent on client_token_create, transaction_sale, transaction_void, transaction_refund, customer_create, and subscription_create.
Allowed values: text.

firstName
customer_create variables.customer.firstName. Example: Ada.
Optional.
Also sent on client_token_create, transaction_sale, transaction_void, transaction_refund, customer_create, and subscription_create.
Allowed values: text.

lastName
customer_create variables.customer.lastName.
Optional.
Also sent on client_token_create, transaction_sale, transaction_void, transaction_refund, customer_create, and subscription_create.
Allowed values: text.

email
customer_create variables.customer.email. Not a card number.
Optional.
Also sent on client_token_create, transaction_sale, transaction_void, transaction_refund, customer_create, and subscription_create.
Allowed values: text.

Output port: output

You receive this object when the call succeeds. this node result: {status,http_status,data}. Inbound webhook events (:listen) emit normalized event data on output.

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
HTTP verb to run. EXACT: client_token_create, transaction_sale, transaction_void, transaction_refund, customer_create, subscription_create, trigger. Default client_token_create.
Required.
Default: client_token_create.
Allowed values: client_token_create:Client Token Create, transaction_sale:Transaction Sale, transaction_void:Transaction Void, transaction_refund:Transaction Refund, customer_create:Customer Create, subscription_create:Subscription Create, trigger:Trigger (Incoming):listen.

Private Key
Braintree credential (basic Authorization). StudioQuack secret. Never INPUT, never logged.
Required.
Allowed values: a secret value. It is never logged.

Public Key
Basic-auth username field public_key.
Required.
Allowed values: a secret value. It is never logged.

Environment
Sandbox vs production GraphQL host. Example: payments.sandbox.braintree-api.com.
Optional.
Default: payments.braintree-api.com.
Allowed values: payments.braintree-api.com, payments.sandbox.braintree-api.com.

Timeout Seconds
Connect+read timeout seconds. Default 25.
Optional.
Default: 25.
Allowed values: a number.

Webhook Key
A setting for this node.
Optional.
Allowed values: text.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later. The message operation does not use HTTP, so an HTTP status does not apply to it.
