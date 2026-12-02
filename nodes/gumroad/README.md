GUMROAD

What this node is for

This node lists Gumroad sales, products, and subscribers. The token is sent as the access_token query parameter. The trigger operation receives an incoming sale webhook instead of calling Gumroad. HARD PCI: cardholder data never enters the graph. Use processor tokens (pm_, nonce, encryptedCard, vault id) only.

How it works

The node calls https://api.gumroad.com/v2. The credential in settings is sent as the query parameter access_token. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port. Listen operations do not call the provider. An incoming webhook starts the workflow, and the event is on the output port.

sale_list
Sends GET https://api.gumroad.com/v2/sales. No input field is required beyond the settings.

product_list
Sends GET https://api.gumroad.com/v2/products. No input field is required beyond the settings.

subscriber_list
Sends GET https://api.gumroad.com/v2/products/{product_id}/subscribers. You must send product_id.

trigger
Incoming webhook. The node does not call the provider. Set the webhook key and the provider secret in settings. The event arrives on the output port.

Input port: input

This port is required. Send one object. Per-operation fields for Gumroad. Secrets never on this port. HARD PCI: cardholder data never enters the graph. Use processor tokens (pm_, nonce, encryptedCard, vault id) only. Never PAN, CVC, track data, or raw bank account numbers on input/OUTPUT/logs. API keys are StudioQuack password secrets.

operation
Overrides config operation. EXACT: sale_list or product_list or subscriber_list or trigger. trigger (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (hides the input port).
Optional. Text.
Allowed values: sale_list (Sale List), product_list (Product List), subscriber_list (Subscriber List), or trigger (Trigger (Incoming)).

page
Which page to return. The node sends it in the query string for sale_list or subscriber_list. Leave it blank to omit it.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

product_id
Gumroad product id for subscriber_list (from product_list). Required on input or settings when operation is subscriber_list.
Optional. Text. Required when you run subscriber_list.
Allowed values: Text this field accepts. Leave it empty to omit it.

after
sale_list after (YYYY-MM-DD), sales on or after this date. Example: 2026-01-01.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

before
sale_list before (YYYY-MM-DD), sales on or before this date.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

email
sale_list / subscriber_list email filter. Example: ada@example.com. PII.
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
Stored as operation. HTTP verb to run. EXACT: sale_list or product_list or subscriber_list or trigger. Default sale_list. Selecting trigger (:listen role) reveals webhook_key (the webhook key), hides the input port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required. Choice. Default is sale_list.
Allowed values: sale_list (Sale List), product_list (Product List), subscriber_list (Subscriber List), or trigger (Trigger (Incoming)).

Access Token
Gumroad OAuth access token. Query access_token still works; official preferred is Authorization: Bearer. StudioQuack secret. Never input, never logged.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Default product id
Default Gumroad product id for subscriber_list when input omits product_id. Obtain from product_list.
Optional. Text. Required when you run subscriber_list.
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
