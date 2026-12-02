BEEHIIV

What this node is for

Official Beehiiv REST v2 at https://api.beehiiv.com/v2. Bearer api_token. Offset page is
deprecated (max 100 pages); prefer cursor.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the Api Token on the Authorization header, with the prefix Bearer.

Calls go to https://api.beehiiv.com.

Timeout Seconds limits how long the node waits. A blank or non-positive value uses 25
seconds.

Send one object on the input with the fields that operation needs. Leave out fields you
are not using. Do not put secrets on the input.

A successful call returns status, http_status, and data. status is ok. http_status is
the vendor status code. data is the vendor body. JSON is parsed into an object. Any
other body is returned as text.

A listen operation does not call the vendor. Selecting it blocks the input port. The
inbound event is returned on the output. The workflow starts from a message start or a
message boundary event.

Operations

subscription.create
Add a subscriber (subscriptions:write). The node calls POST
https://api.beehiiv.com/v2/publications/{publicationId}/subscriptions. Text in braces is
filled from the setting or the input field with that name. Required: publicationId and
email. The body also includes reactivate_existing, send_welcome_email, utm_source,
custom_fields, double_opt_override, and tier when those values are set. The body is
JSON.

subscription.get
Fetch by id or email. The node calls GET
https://api.beehiiv.com/v2/publications/{publicationId}/subscriptions/{subscriptionId}.
Text in braces is filled from the setting or the input field with that name. Required:
publicationId and subscriptionId. The query string includes expand.

subscription.update
Subscription Update. The node calls PUT
https://api.beehiiv.com/v2/publications/{publicationId}/subscriptions/{subscriptionId}.
Text in braces is filled from the setting or the input field with that name. Required:
publicationId and subscriptionId. The body also includes email, tier, premium_tier_ids,
and custom_fields when those values are set. The body is JSON.

subscription.delete
Delete and GDPR-style removal. The node calls DELETE
https://api.beehiiv.com/v2/publications/{publicationId}/subscriptions/{subscriptionId}.
Text in braces is filled from the setting or the input field with that name. Required:
publicationId and subscriptionId.

post.list
List posts (posts:read). The node calls GET
https://api.beehiiv.com/v2/publications/{publicationId}/posts. Text in braces is filled
from the setting or the input field with that name. Required: publicationId. The query
string includes limit, page, cursor, status, platform, order_by, and expand.

post.get
One post. The node calls GET
https://api.beehiiv.com/v2/publications/{publicationId}/posts/{postId}. Text in braces
is filled from the setting or the input field with that name. Required: publicationId
and postId. The query string includes expand.

publication.get
Publication metadata (publications:read). The node calls GET
https://api.beehiiv.com/v2/publications/{publicationId}. Text in braces is filled from
the setting or the input field with that name. Required: publicationId. The query string
includes expand.

webhook.create
Register endpoint + event_types (webhooks:write). The node calls POST
https://api.beehiiv.com/v2/publications/{publicationId}/webhooks. Text in braces is
filled from the setting or the input field with that name. Required: publicationId. The
body also includes url, event_types, and description when those values are set. The body
is JSON.

trigger.listen
Listen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
Per-operation fields. Do not put secrets here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: subscription.create (Subscription Create), subscription.get
(Subscription Get), subscription.update (Subscription Update), subscription.delete
(Subscription Delete), post.list (Post List), post.get (Post Get), publication.get
(Publication Get), webhook.create (Webhook Create), trigger.listen (Listen (Incoming)).
Default is subscription.create.

publicationId
Prefixed pub_ id. pub_ prefixed id (config default; INPUT may override). Required for
subscription.create, subscription.get, subscription.update, subscription.delete,
post.list, post.get, publication.get, and webhook.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

email
Subscriber email for create. Consent/double opt-in is the caller's responsibility.
Required for subscription.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

reactivate_existing
Per-operation field reactivate_existing. Never put secrets here. Used when the operation
is subscription.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

send_welcome_email
Per-operation field send_welcome_email. Never put secrets here. Used when the operation
is subscription.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

utm_source
Per-operation field utm_source. Never put secrets here. Used when the operation is
subscription.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

custom_fields
Per-operation field custom_fields. Never put secrets here. Used when the operation is
subscription.create and subscription.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

double_opt_override
Per-operation field double_opt_override. Never put secrets here. Used when the operation
is subscription.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

tier
Per-operation field tier. Never put secrets here. Used when the operation is
subscription.create and subscription.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

subscriptionId
Prefixed sub_ id. Prefixed subscription id. Required for subscription.get,
subscription.update, and subscription.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

expand
Optional expansions (stats, custom_fields,.). Used when the operation is
subscription.get, post.list, post.get, and publication.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

premium_tier_ids
Per-operation field premium_tier_ids. Never put secrets here. Used when the operation is
subscription.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

limit
Per-operation field limit. Never put secrets here. Used when the operation is post.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

page
Offset page (deprecated by beehiiv; max 100 pages). Prefer cursor.
https://developers.beehiiv.com/welcome/pagination. Used when the operation is post.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

cursor
Cursor-based pagination token (preferred).
https://developers.beehiiv.com/welcome/pagination. Used when the operation is post.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

status
Per-operation field status. Never put secrets here. Used when the operation is
post.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

platform
Per-operation field platform. Never put secrets here. Used when the operation is
post.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

order_by
Per-operation field order_by. Never put secrets here. Used when the operation is
post.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

postId
Post id. Required for post.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

url
Webhook callback URL (Scale+). Inbound webhook deliveries are received via the
trigger.listen ( listen) operation and webhook_key. Used when the operation is
webhook.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

event_types
Webhook event type list (subscription.created, post.sent,.). Used when the operation is
webhook.create.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

description
Per-operation field description. Never put secrets here. Used when the operation is
webhook.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (provider JSON). Inbound
webhook events ( listen) emit normalized event data on output.

status
Subscription status when changing state. Filter (draft/confirmed/archived as
documented). HTTP 200.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON body. Minimize retained PII. Posts or subscriptions.
Returned with the result. The value is an object.
Allowed values: an object.

Settings

Settings stay on the node. A secret is not returned on the output and should not be sent
on the input.

Operation
Default operation when input.operation is blank. Selecting trigger.listen reveals
webhook_key (the webhook key), blocks the input port, and compiles as a
webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required. The value is one of the listed choices.
Allowed values: subscription.create (Subscription Create), subscription.get
(Subscription Get), subscription.update (Subscription Update), subscription.delete
(Subscription Delete), post.list (Post List), post.get (Post Get), publication.get
(Publication Get), webhook.create (Webhook Create), trigger.listen (Listen (Incoming)).
Default is subscription.create.

Api Token
Stored as api_token. Beehiiv API token (Bearer). This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Publication Id
Stored as publicationId. Prefixed publication id (pub_.). Used as path {publicationId}
when INPUT omits it.
Required. The value is text.
Allowed values: text. There is no default.

Timeout Seconds
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 25.
Optional. The value is a number.
Allowed values: a number. Default is 25.

Webhook Key
Stored as webhook_key. The webhook key that routes an inbound call to this node.
Optional. The value is a webhook key.
Allowed values: a webhook key. Leave it empty to omit it.

When the call fails

The output does not include secret settings. A failure is a workflow error you can catch
with an error boundary event.

Invalid input means a required value is missing or a value is not one this node accepts.
The node does not call the vendor.

Authentication failed means the vendor rejected the credential. Check the secret
settings, the account permissions, and the host.

Rate limited means the vendor is throttling the account. Wait, then try again.

An HTTP error means the vendor returned an error status. The error name includes that
status, such as HTTP_400, HTTP_401, or HTTP_422. Read the vendor message to see which
field it rejected.

Request failed means the call did not finish. Check the timeout setting, the address,
and that the vendor can be reached.

A listen operation fails closed when the shared secret or signature does not match. The
event is not delivered.
