BEEHIIV

What this node is for

Official Beehiiv REST v2 at https://api.beehiiv.com/v2. Bearer api_token.

How it works

Use it for Beehiiv. publications, subscriptions, posts (REST v2). Calls go to https://api.beehiiv.com. The node sends an Authorization Bearer header using the api_token setting. Store that value as a secret. It is never logged. Pick an operation, then send the fields that operation needs. trigger.listen does not call the service. It waits for a workflow message on a message start, catch, or boundary event. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

subscription.create
POST /v2/publications/{publicationId}/subscriptions. Requires publicationId and email. Also sends reactivate_existing, send_welcome_email, utm_source, custom_fields, double_opt_override, and tier.

subscription.get
GET /v2/publications/{publicationId}/subscriptions/{subscriptionId}. Requires publicationId and subscriptionId. Query fields: expand.

subscription.update
PUT /v2/publications/{publicationId}/subscriptions/{subscriptionId}. Requires publicationId and subscriptionId. Also sends email, tier, premium_tier_ids, and custom_fields.

subscription.delete
DELETE /v2/publications/{publicationId}/subscriptions/{subscriptionId}. Requires publicationId and subscriptionId.

post.list
GET /v2/publications/{publicationId}/posts. Requires publicationId. Query fields: limit, page, cursor, status, platform, order_by, and expand.

post.get
GET /v2/publications/{publicationId}/posts/{postId}. Requires publicationId and postId. Query fields: expand.

publication.get
GET /v2/publications/{publicationId}. Requires publicationId. Query fields: expand.

webhook.create
POST /v2/publications/{publicationId}/webhooks. Requires publicationId. Also sends url, event_types, and description.

trigger.listen
This does not call the service. It waits for a workflow message. Use a message start event, a message catch event, or a message boundary event.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here.

operation
Overrides config operation when non-blank. EXACT catalog verb.
Optional.
Allowed values: text.

publicationId
Prefixed pub_ id.
Optional on the form. Required for subscription.create, subscription.get, subscription.update, subscription.delete, post.list, post.get, publication.get, and webhook.create.
Allowed values: text.

email
Subscriber email for create. Consent/double opt-in is the caller’s responsibility.
Optional on the form. Required for subscription.create.
Also sent on subscription.create and subscription.update.
Allowed values: text.

reactivate_existing
Per-operation field reactivate_existing. Omit when unused. Never put secrets here.
Optional.
Also sent on subscription.create.
Allowed values: text.

send_welcome_email
Per-operation field send_welcome_email. Omit when unused. Never put secrets here.
Optional.
Also sent on subscription.create.
Allowed values: text.

utm_source
Per-operation field utm_source. Omit when unused. Never put secrets here.
Optional.
Also sent on subscription.create.
Allowed values: text.

custom_fields
Per-operation field custom_fields. Omit when unused. Never put secrets here.
Optional.
Also sent on subscription.create and subscription.update.
Allowed values: an object.

double_opt_override
Per-operation field double_opt_override. Omit when unused. Never put secrets here.
Optional.
Also sent on subscription.create.
Allowed values: text.

tier
Per-operation field tier. Omit when unused. Never put secrets here.
Optional.
Also sent on subscription.create and subscription.update.
Allowed values: text.

subscriptionId
Prefixed sub_ id.
Optional on the form. Required for subscription.get, subscription.update, and subscription.delete.
Allowed values: text.

expand
Optional expansions (stats, custom_fields, …).
Optional.
Also sent on subscription.get, post.list, post.get, and publication.get.
Allowed values: text.

premium_tier_ids
Per-operation field premium_tier_ids. Omit when unused. Never put secrets here.
Optional.
Also sent on subscription.update.
Allowed values: an object.

limit
Per-operation field limit. Omit when unused. Never put secrets here.
Optional.
Also sent on post.list.
Allowed values: a number.

page
Offset page (deprecated by beehiiv; max 100 pages). Prefer cursor. https://developers.beehiiv.com/welcome/pagination
Optional.
Also sent on post.list.
Allowed values: a number.

cursor
Cursor-based pagination token (preferred). https://developers.beehiiv.com/welcome/pagination
Optional.
Also sent on post.list.
Allowed values: text.

status
Per-operation field status. Omit when unused. Never put secrets here.
Optional.
Also sent on post.list.
Allowed values: text.

platform
Per-operation field platform. Omit when unused. Never put secrets here.
Optional.
Also sent on post.list.
Allowed values: text.

order_by
Per-operation field order_by. Omit when unused. Never put secrets here.
Optional.
Also sent on post.list.
Allowed values: text.

postId
Post id.
Optional on the form. Required for post.get.
Allowed values: text.

url
Webhook callback URL (Scale+).
Optional.
Also sent on webhook.create.
Allowed values: text.

event_types
Webhook event type list (subscription.created, post.sent, …).
Optional.
Also sent on webhook.create.
Allowed values: an object.

description
Per-operation field description. Omit when unused. Never put secrets here.
Optional.
Also sent on webhook.create.
Allowed values: text.

Output port: output

You receive this object when the call succeeds. Success: status=ok, http_status, data (provider JSON). Inbound webhook events (:listen) emit normalized event data on output.

status
Exact 'ok' on HTTP 2xx.
Optional.
Also sent on post.list.
Allowed values: text.

http_status
Upstream status code.
Optional.
Allowed values: a number.

data
Provider JSON body. Minimize retained PII.
Optional.
Allowed values: an object.

Settings

Operation
Default operation when input.operation is blank. EXACT: subscription.create, subscription.get, subscription.update, subscription.delete, post.list, post.get, publication.get, webhook.create, trigger.listen.
Required.
Default: subscription.create.
Allowed values: subscription.create:Subscription Create, subscription.get:Subscription Get, subscription.update:Subscription Update, subscription.delete:Subscription Delete, post.list:Post List, post.get:Post Get, publication.get:Publication Get, webhook.create:Webhook Create, trigger.listen:Listen (Incoming):listen.

Api Token
Beehiiv API token (Bearer). Never log.
Required.
Allowed values: a secret value. It is never logged.

Publication Id
Prefixed publication id (pub_…). Used as path {publicationId} when INPUT omits it.
Required.
Allowed values: text.

Timeout Seconds
Per-request HTTP timeout. Positive number; 0 or less to 25. Keep below the daemon invoke budget.
Optional.
Default: 25.
Allowed values: a number.

Webhook Key
A setting for this node.
Optional.
Allowed values: text.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later. The message operation does not use HTTP, so an HTTP status does not apply to it.
