KLARNA

What this node is for

This node creates a Klarna payment session and can read, capture, or refund an order. The username and password are sent as basic authentication. The host depends on the region in settings. Amounts on the official order API are in minor currency units. HARD PCI: cardholder data never enters the graph. Use processor tokens (pm_, nonce, encryptedCard, vault id) only.

How it works

The node calls https://{region}. The username and secret in settings are sent as basic authentication. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port. Listen operations do not call the provider. An incoming webhook starts the workflow, and the event is on the output port.

session_create
Sends POST https://{region}/payments/v1/sessions. No input field is required beyond the settings.

order_get
Sends GET https://{region}/ordermanagement/v1/orders/{id}. You must send id.

order_capture
Sends POST https://{region}/ordermanagement/v1/orders/{id}/captures. You must send id.

order_refund
Sends POST https://{region}/ordermanagement/v1/orders/{id}/refunds. You must send id.

trigger
Incoming webhook. The node does not call the provider. Set the webhook key and the provider secret in settings. The event arrives on the output port.

Input port: input

This port is required. Send one object. Per-operation fields for Klarna. Secrets never on this port. HARD PCI: cardholder data never enters the graph. Use processor tokens (pm_, nonce, encryptedCard, vault id) only. Never PAN, CVC, track data, or raw bank account numbers on input/OUTPUT/logs. API keys are StudioQuack password secrets.

operation
Overrides config operation. EXACT: session_create or order_get or order_capture or order_refund or trigger. trigger (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (hides the input port).
Optional. Text.
Allowed values: session_create (Session Create), order_get (Order Get), order_capture (Order Capture), order_refund (Order Refund), or trigger (Trigger (Incoming)).

id
Klarna order id for order_get / order_capture / order_refund.
Optional. Text. Required when you run order_get, order_capture, or order_refund.
Allowed values: Text this field accepts. Leave it empty to omit it.

purchase_country
ISO 3166-1 alpha-2. Official purchase_country for session_create. Example: US.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

purchase_currency
ISO 4217. Official purchase_currency. Example: USD.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

order_amount
Minor units (cents). Official order_amount. Example: 2599.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

order_lines
Official order_lines [{name, quantity, unit_price, tax_rate, total_amount, type}]. session_create / capture / refund.
Optional. List.
Allowed values: A list. Leave it empty to omit it.

captured_amount
Capture amount minor units for order_capture.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

refunded_amount
Refund amount minor units for order_refund.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

order_tax_amount
Tax minor units. Official order_tax_amount for session_create.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

locale
Klarna locale for session_create. Example: en-US.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

merchant_urls
Official merchant_urls {confirmation, notification, push} for session_create.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

billing_address
Official billing_address for session_create.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

shipping_address
Official shipping_address for session_create.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

description
Capture/refund description.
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
Stored as operation. HTTP verb to run. EXACT: session_create or order_get or order_capture or order_refund or trigger. Default session_create. Selecting trigger (:listen role) reveals webhook_key (the webhook key), hides the input port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required. Choice. Default is session_create.
Allowed values: session_create (Session Create), order_get (Order Get), order_capture (Order Capture), order_refund (Order Refund), or trigger (Trigger (Incoming)).

Password
Stored as password. Klarna credential (basic Authorization). StudioQuack secret. Never input, never logged.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Username
Basic-auth username field username. Store this as a secret. Keep it off the input.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Region
Official Klarna API hostname (live EU/NA/OC or playground). Substituted into baseUrl as https://{region}.
Required. Choice. Default is api.klarna.com.
Allowed values: api.klarna.com, api-na.klarna.com, api-oc.klarna.com, api.playground.klarna.com, api-na.playground.klarna.com, or api-oc.playground.klarna.com.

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
