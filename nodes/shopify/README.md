Shopify

What this node is for

Shopify Admin GraphQL. Every verb sends official {query, variables}. The Admin REST product/order resources are not used. Header X-Shopify-Access-Token. Never log access_token. Inbound webhooks: selecting the :listen operation (trigger) via webhook_key (the webhook key) + provider signing/verification secret (webhook_secret) blocks the canvas INPUT port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The node sends the access_token setting in the X-Shopify-Access-Token header.

Shopify documents the Admin API as a GraphQL POST with the access token in X-Shopify-Access-Token. A response can be HTTP 200 and still include errors in the body. Check data.

Operations

These operations use the same call.

Sends POST to {shop}.myshopify.com/admin/api/{api_version}/graphql.json. Required input: query. Body fields: query, variables.

Operation names: order_create, order_delete, order_get, order_list, order_update, product_create, product_delete, product_get, product_list, product_update, customer_get, inventory_adjust, fulfillment_create.

trigger

This operation does not send an HTTP request. An inbound message starts the workflow, and the input port is not used for that call.

Input port: input

This port is required. Send one object. One official API operation. Secrets stay in settings.

operation
Official API verb. Blank uses settings.operation. trigger (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port).
Optional.
Allowed values: order_create, order_delete, order_get, order_list, order_update, product_create, product_delete, product_get, product_list, product_update, customer_get, inventory_adjust, fulfillment_create, or trigger.

query
Admin GraphQL document for every HTTP op (order_, product_, customer_get, inventory_adjust, fulfillment_create). Required. Official POST {shop}.myshopify.com/admin/api/{api_version}/graphql.json body query. Example: mutation { orderCreate(order: {…}) { order { id } } }.
Optional.
Allowed values: text.

variables
Admin GraphQL variables object matching the query. Example: {"id":"gid://shopify/Order/1"}.
Optional.
Allowed values: an object.

Output port: output

You receive one object on this port when the node finishes. status=ok + data on 2xx. Inbound webhook events (:listen) emit normalized event data on output. Secrets never present. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
This is the status value.
Optional.
Allowed values: ok on HTTP 2xx.

http_status
Provider HTTP status. Never includes secrets.
Optional.
Allowed values: a number.

data
Parsed JSON body. May contain order PII. do not log values.
Optional.
Allowed values: an object.

Settings

Operation
HTTP verb for this node. Selecting trigger (:listen role) reveals webhook_key (the webhook key) and provider verification fields (webhook_secret), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required.
Default: order_create.
Allowed values: order_create:Order Create, order_delete:Order Delete, order_get:Order Get, order_list:Order List, order_update:Order Update, product_create:Product Create, product_delete:Product Delete, product_get:Product Get, product_list:Product List, product_update:Product Update, customer_get:Customer Get, inventory_adjust:Inventory Adjust, fulfillment_create:Fulfillment Create, or trigger:Trigger (Incoming):listen.

Access Token
StudioQuack secret. Auth type header. Never log. Customer owns the merchant account.
Required.
Allowed values: a secret. Do not put this value on the input port.

Shop
Shop subdomain only (example becomes example.myshopify.com).
Required.
Allowed values: text.

Api Version
Year-month Admin API version. Pin. Do not send unstable.
Optional.
Default: 2026-07.
Allowed values: text.

Timeout Seconds
Per-request HTTP timeout seconds (connect + read). =0 uses api_spec defaultTimeout.
Optional.
Default: 25.
Allowed values: a number.

Webhook Key
Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional.
Allowed values: a webhook key for this environment.

Webhook Signing Secret
Shopify App Client Secret / Webhook Signing Secret for constant-time X-Shopify-Hmac-Sha256 Base64 HMAC verification. Never logged.
Optional.
Allowed values: a secret. Do not put this value on the input port.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
