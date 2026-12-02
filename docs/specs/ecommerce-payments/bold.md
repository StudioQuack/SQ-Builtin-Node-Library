BOLD COMMERCE

What this node is for

This node is for Bold Commerce. Bold Subscriptions API v1.
Bold Subscriptions API v1.
Docs: https://developer.boldcommerce.com/api/subscriptions PATCH wraps fields in {subscription:{ and similar values}}.
Header Bold-API-Version-Date from config.
Bearer api_token.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting api_token is sent on the Authorization header as Bearer, then the token.
The base address is https://api.boldcommerce.com.
Every request also sends Bold-API-Version-Date taken from the settings.
Choosing trigger waits for an incoming webhook and does not use the input port.

Operations

subscription_get
GET https://api.boldcommerce.com/subscriptions/v1/shops/{shop}/subscriptions/{subscription_id}
Required fields: subscription_id.
Query fields: expand.

subscription_update
PATCH https://api.boldcommerce.com/subscriptions/v1/shops/{shop}/subscriptions/{subscription_id}
Required fields: subscription_id.
Body fields: subscription_status, next_order_datetime, note, order_note, payment_method_token.
subscription_status is sent as subscription.subscription_status.
next_order_datetime is sent as subscription.next_order_datetime.
note is sent as subscription.note.
order_note is sent as subscription.order_note.
payment_method_token is sent as subscription.payment_method_token.

trigger
This operation waits for an incoming webhook. It does not call the vendor when the workflow reaches the node.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
One official API operation.

operation
Optional. Text. Official Bold Subscriptions verb. Example: subscription_update.
Allowed values: subscription_get (Subscription Get), subscription_update (Subscription Update), or trigger (Trigger (Incoming)).
Leave this blank to use the Operation setting.

subscription_id
Optional. Text. Path subscription id. Required for get and update. Example: 15274.
Allowed values: text. Leave it empty to omit it.
Required when the operation is subscription_get or subscription_update.

expand
Optional. Text. subscription_get query expand (comma-separated relations). Example: line_items,customer.
Allowed values: text. Leave it empty to omit it.
Also sent on subscription_get as query.

subscription_status
Optional. Text. subscription_update subscription.subscription_status. Example: active.
Allowed values:
active
inactive
paused
scheduled
processing
app_uninstalled
waiting_sca_authorization
Also sent on subscription_update as body.

next_order_datetime
Optional. Text. subscription_update subscription.next_order_datetime (ISO-8601). Example: 2026-11-15T00:00:00Z.
Allowed values: text. Leave it empty to omit it.
Also sent on subscription_update as body.

note
Optional. Text. subscription_update subscription.note (internal). Shopify Checkout only.
Allowed values: text. Leave it empty to omit it.
Also sent on subscription_update as body.

order_note
Optional. Text. subscription_update subscription.order_note (customer-facing). Shopify Checkout only.
Allowed values: text. Leave it empty to omit it.
Also sent on subscription_update as body.

payment_method_token
Optional. Text. subscription_update subscription.payment_method_token.
Allowed values: text. Leave it empty to omit it.
Also sent on subscription_update as body.

Output port: output

This port is required. You receive one object when the call succeeds.
status=ok + data on 2xx.
Inbound webhook events (:listen) emit normalized event data on output.

status
Returned when the call succeeds. Text. The node passes this value through.
Allowed values: text.

http_status
Returned when the call succeeds. A number. Provider HTTP status. Never includes secrets.
Allowed values: a number.

data
Returned when the call succeeds. An object. Parsed JSON body. May contain order PII, do not log values.
Allowed values: an object.

Settings

Operation
Required. A choice. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values: subscription_get (Subscription Get), subscription_update (Subscription Update), or trigger (Trigger (Incoming)).
Default: subscription_get.
Choosing trigger waits for an incoming webhook and does not use the input port.

Api Token
Required. Secret text. StudioQuack secret. Auth type bearer. Never log. Customer owns the merchant account.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Shop
Required. Text. Bold shop_identifier GUID or shop domain.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Api Version Date
Optional. Text. Bold-API-Version-Date header, YYYY-MM-DD. Default 2022-05-01 (Bold fallback version). Do not use a future date on production stores.
Allowed values: text, unless the description above names a tighter set.
Default: 2022-05-01.

Timeout Seconds
Optional. A number. Per-request HTTP timeout seconds (connect + read).
Allowed values: a number.
Default: 25.

Webhook Key
Optional. A webhook key. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values: a webhook key from this environment.
Default: empty.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
