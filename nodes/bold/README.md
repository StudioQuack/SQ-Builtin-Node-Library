BOLD COMMERCE

What this node is for

Bold Subscriptions API v1. Docs: https://developer.boldcommerce.com/api/subscriptions PATCH wraps fields in {subscription:{…}}.

How it works

Calls go to https://api.boldcommerce.com. The node sends an Authorization Bearer header using the api_token setting. Store that value as a secret. It is never logged. Pick an operation, then send the fields that operation needs. trigger does not call the service. It waits for a workflow message on a message start, catch, or boundary event. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

subscription_get
GET /subscriptions/v1/shops/{shop}/subscriptions/{subscription_id}. Requires subscription_id. Query fields: expand.

subscription_update
PATCH /subscriptions/v1/shops/{shop}/subscriptions/{subscription_id}. Requires subscription_id. Also sends subscription_status, next_order_datetime, note, order_note, and payment_method_token. Subscription_status is sent as subscription.subscription_status. Next_order_datetime is sent as subscription.next_order_datetime. Note is sent as subscription.note. Order_note is sent as subscription.order_note. Payment_method_token is sent as subscription.payment_method_token.

trigger
This does not call the service. It waits for a workflow message. Use a message start event, a message catch event, or a message boundary event.

Input port: input

This port is required. Send one object. One official API operation. Secrets stay in configurationParameters.

operation
Official Bold Subscriptions verb. EXACT: subscription_get, subscription_update, trigger. Example: subscription_update.
Optional.
Allowed values: text.

subscription_id
Path subscription id. Required for get and update. Example: 15274.
Optional on the form. Required for subscription_get and subscription_update.
Allowed values: text.

expand
subscription_get query expand (comma-separated relations). Example: line_items,customer.
Optional.
Also sent on subscription_get.
Allowed values: text.

subscription_status
subscription_update subscription.subscription_status. EXACT: active, inactive, paused, scheduled, processing, app_uninstalled, waiting_sca_authorization. Example: active.
Optional.
Also sent on subscription_update.
Allowed values: text.

next_order_datetime
subscription_update subscription.next_order_datetime (ISO-8601). Example: 2026-11-15T00:00:00Z.
Optional.
Also sent on subscription_update.
Allowed values: text.

note
subscription_update subscription.note (internal). Shopify Checkout only.
Optional.
Also sent on subscription_update.
Allowed values: text.

order_note
subscription_update subscription.order_note (customer-facing). Shopify Checkout only.
Optional.
Also sent on subscription_update.
Allowed values: text.

payment_method_token
subscription_update subscription.payment_method_token.
Optional.
Also sent on subscription_update.
Allowed values: text.

Output port: output

You receive this object when the call succeeds. status=ok + data on 2xx. Inbound webhook events (:listen) emit normalized event data on output.

status
Exact ok on HTTP 2xx.
Optional.
Allowed values: text.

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
HTTP verb for this node. EXACT: subscription_get, subscription_update, trigger.
Required.
Default: subscription_get.
Allowed values: subscription_get:Subscription Get, subscription_update:Subscription Update, trigger:Trigger (Incoming):listen.

Api Token
StudioQuack secret. Auth type bearer. Never log.
Required.
Allowed values: a secret value. It is never logged.

Shop
Bold shop_identifier GUID or shop domain.
Required.
Allowed values: text.

Api Version Date
Bold-API-Version-Date header, YYYY-MM-DD. Default 2022-05-01 (Bold fallback version). Do not use a future date on production stores.
Optional.
Default: 2022-05-01.
Allowed values: text.

Timeout Seconds
Per-request HTTP timeout seconds (connect + read).
Optional.
Default: 25.
Allowed values: a number.

Webhook Key
A setting for this node.
Optional.
Allowed values: text.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later. The message operation does not use HTTP, so an HTTP status does not apply to it.
