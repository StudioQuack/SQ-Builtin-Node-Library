BRAZE

What this node is for

Official Braze REST API. Bearer rest API key. Packaged host is US-01
https://rest.iad-01.braze.com (document your cluster). user.delete is irreversible GDPR
deletion.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the Api Key on the Authorization header, with the prefix Bearer.

The vendor address starts from https://{rest_endpoint}. Fill the braced name from the
matching setting. Use HTTPS.

When a host or version setting is blank, rest_endpoint defaults to
rest.iad-01.braze.com.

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

Inbound calls are checked against the shared secret in settings. The secret is read from
the x-braze-webhook-token header.

Operations

user.track
Attributes, custom events, purchases. The node calls POST
https://{rest_endpoint}/users/track. Text in braces is filled from the setting or the
input field with that name. The body also includes attributes, events, and purchases
when those values are set. The body is JSON.

user.delete
GDPR/CCPA deletion by external_ids and braze_ids and aliases. The node calls POST
https://{rest_endpoint}/users/delete. Text in braces is filled from the setting or the
input field with that name. The body also includes external_ids, user_aliases,
braze_ids, email_addresses, and phone_numbers when those values are set. The body is
JSON.

user.export
Export profiles by ids (segment export is a different permission, out of catalog). The
node calls POST https://{rest_endpoint}/users/export/ids. Text in braces is filled from
the setting or the input field with that name. The body also includes external_ids,
user_aliases, braze_id, email_address, phone, and fields_to_export when those values are
set. The body is JSON.

campaign.trigger
API-triggered campaign. The node calls POST
https://{rest_endpoint}/campaigns/trigger/send. Text in braces is filled from the
setting or the input field with that name. Required: campaign_id. The body also includes
send_id, trigger_properties, broadcast, audience, and recipients when those values are
set. The body is JSON.

canvas.trigger
API-triggered Canvas. The node calls POST https://{rest_endpoint}/canvas/trigger/send.
Text in braces is filled from the setting or the input field with that name. Required:
canvas_id. The body also includes context, broadcast, audience, and recipients when
those values are set. The body is JSON.

subscription.set
Email/SMS/RCS group subscribe/unsubscribe (v1; v2 /v2/subscription/status/set optional).
The node calls POST https://{rest_endpoint}/subscription/status/set. Text in braces is
filled from the setting or the input field with that name. Required:
subscription_group_id and subscription_state. The body also includes external_id, email,
phone, and use_double_opt_in_logic when those values are set. The body is JSON.

catalog.upsert
Synchronous replace-or-create one item. The node calls PUT
https://{rest_endpoint}/catalogs/{catalog_name}/items. Text in braces is filled from the
setting or the input field with that name. Required: catalog_name and items. The body is
JSON.

message.send
Immediate message; body defined in the request. The node calls POST
https://{rest_endpoint}/messages/send. Text in braces is filled from the setting or the
input field with that name. The body also includes external_user_ids, user_aliases,
segment_id, audience, campaign_id, messages, and broadcast when those values are set.
The body is JSON.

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
Allowed values: user.track (User Track), user.delete (User Delete), user.export (User
Export), campaign.trigger (Campaign Trigger), canvas.trigger (Canvas Trigger),
subscription.set (Subscription Set), catalog.upsert (Catalog Upsert), message.send
(Message Send), trigger.listen (Listen (Incoming)). Default is user.track.

attributes
User attributes array for /users/track (external_id or alias; minimize PII). Used when
the operation is user.track.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

events
Custom events array. Used when the operation is user.track.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

purchases
Purchases array. Used when the operation is user.track.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

external_ids
External user ids (delete/export). Used when the operation is user.delete and
user.export.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

user_aliases
Per-operation field user_aliases. Never put secrets here. Used when the operation is
user.delete, user.export, and message.send.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

braze_ids
Per-operation field braze_ids. Never put secrets here. Used when the operation is
user.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

email_addresses
Per-operation field email_addresses. Never put secrets here. Used when the operation is
user.delete.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

phone_numbers
Per-operation field phone_numbers. Never put secrets here. Used when the operation is
user.delete.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

braze_id
Per-operation field braze_id. Never put secrets here. Used when the operation is
user.export.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

email_address
Per-operation field email_address. Never put secrets here. Used when the operation is
user.export.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

phone
Per-operation field phone. Never put secrets here. Used when the operation is
user.export and subscription.set.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

fields_to_export
Per-operation field fields_to_export. Never put secrets here. Used when the operation is
user.export.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

campaign_id
API-triggered campaign id. Required for campaign.trigger.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

send_id
Per-operation field send_id. Never put secrets here. Used when the operation is
campaign.trigger.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

trigger_properties
Per-operation field trigger_properties. Never put secrets here. Used when the operation
is campaign.trigger.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

broadcast
Per-operation field broadcast. Never put secrets here. Used when the operation is
campaign.trigger, canvas.trigger, and message.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

audience
Per-operation field audience. Never put secrets here. Used when the operation is
campaign.trigger, canvas.trigger, and message.send.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

recipients
Trigger recipients (external_user_id and email + prioritization). Used when the
operation is campaign.trigger and canvas.trigger.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

canvas_id
API-triggered Canvas id. Required for canvas.trigger.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

context
Per-operation field context. Never put secrets here. Used when the operation is
canvas.trigger.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

subscription_group_id
Subscription group id. Required for subscription.set.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

subscription_state
subscribed or unsubscribed. Required for subscription.set.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

external_id
Per-operation field external_id. Never put secrets here. Used when the operation is
subscription.set.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

email
Per-operation field email. Never put secrets here. Used when the operation is
subscription.set.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

use_double_opt_in_logic
Per-operation field use_double_opt_in_logic. Never put secrets here. Used when the
operation is subscription.set.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

catalog_name
Catalog name for item upsert (PUT /catalogs/{catalog_name}/items, up to 50 items).
Required for catalog.upsert.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

items
Catalog item objects (must include id). Required for catalog.upsert.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

external_user_ids
Per-operation field external_user_ids. Never put secrets here. Used when the operation
is message.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

segment_id
Per-operation field segment_id. Never put secrets here. Used when the operation is
message.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

messages
Channel message objects for /messages/send. Channel payloads (email, android_push,.) as
documented on /messages/send. Used when the operation is message.send.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (provider JSON). Inbound
webhook events ( listen) emit normalized event data on output.

status
HTTP 200/201; Braze body often { "message": "success" }.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON body. Minimize retained PII.
Returned with the result. The value is an object.
Allowed values: an object.

Settings

Settings stay on the node. A secret is not returned on the output and should not be sent
on the input.

Operation
Default operation when input.operation is blank. Selecting trigger.listen reveals
webhook_key (the webhook key) and provider verification fields (webhook_secret,
webhook_header_name), blocks the input port, and compiles as a webhook-triggered Message
Start or Activity MESSAGE Boundary Event.
Required. The value is one of the listed choices.
Allowed values: user.track (User Track), user.delete (User Delete), user.export (User
Export), campaign.trigger (Campaign Trigger), canvas.trigger (Canvas Trigger),
subscription.set (Subscription Set), catalog.upsert (Catalog Upsert), message.send
(Message Send), trigger.listen (Listen (Incoming)). Default is user.track.

Api Key
Stored as api_key. Braze REST API key (workspace). Authorization: Bearer. Key
permissions must match the operation (users.track, users.delete,.). This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Rest Endpoint
Stored as rest_endpoint. Braze REST endpoint host of your instance, interpolated into
https://{rest_endpoint}. Copy it from the Braze dashboard (Settings > APIs and
Identifiers and API docs cluster table); host only, no scheme or path. Examples:
rest.iad-01.braze.com (US-01, default), rest.iad-05.braze.com (US-05),
rest.fra-01.braze.eu (EU-01), rest.au-01.braze.com (AU-01).
Optional. The value is text.
Allowed values: text. Default is rest.iad-01.braze.com.

Timeout Seconds
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 25.
Optional. The value is a number.
Allowed values: a number. Default is 25.

Webhook Key
Stored as webhook_key. The webhook key that routes an inbound call to this node.
Optional. The value is a webhook key.
Allowed values: a webhook key. Leave it empty to omit it.

Webhook Auth Header Secret
Stored as webhook_secret. Provider webhook secret verified in constant time against
inbound header X-Braze-Webhook-Token. Never logged.
Optional. The value is a secret.
Allowed values: a secret. Leave it empty to omit it.

Webhook Auth Header Name
Stored as webhook_header_name. HTTP header name carrying the provider webhook secret
(default: X-Braze-Webhook-Token).
Optional. The value is text.
Allowed values: text. Default is X-Braze-Webhook-Token.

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
