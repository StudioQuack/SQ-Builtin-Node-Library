ITERABLE

What this node is for

Official Iterable REST. Server-side project key as header Api-Key (not browser JWT
keys). baseUrl is https://{region} (api.iterable.com USDC and api.eu.iterable.com EDC,
https://support.iterable.com/hc/en-us/articles/41044692130196-Getting-Started-with-Iterable-s-API).
Email/SMS consent lives on the user profile, set lawful consent fields before
campaign.trigger.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the API key on the Api-Key header.

The vendor address starts from https://{region}. Fill the braced name from the matching
setting. Use HTTPS.

Timeout (seconds) limits how long the node waits. A blank or non-positive value uses 25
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
the x-iterable-token header.

Iterable documents the API key in the Api-Key header. A JWT-enabled key is a different
sign-in. This node sends the API key header and does not build a JWT.

Operations

user.upsert
Create/update profile (email and/or userId + dataFields). The node calls POST
https://{region}/api/users/update. Text in braces is filled from the setting or the
input field with that name. The body also includes email, userId, dataFields, and
preferUserId when those values are set.

user.get
Fetch profile. The node calls GET https://{region}/api/users/{email}. Text in braces is
filled from the setting or the input field with that name. Required: email.

user.delete
GDPR-style delete. The node calls DELETE https://{region}/api/users/{email}. Text in
braces is filled from the setting or the input field with that name. Required: email.

event.track
Custom event (triggers journeys). The node calls POST https://{region}/api/events/track.
Text in braces is filled from the setting or the input field with that name. Required:
eventName. The body also includes email, userId, dataFields, createdAt, and campaignId
when those values are set.

list.add
Subscribe emails/userIds to a static list. The node calls POST
https://{region}/api/lists/subscribe. Text in braces is filled from the setting or the
input field with that name. Required: listId and subscribers.

list.remove
Unsubscribe from a static list. The node calls POST
https://{region}/api/lists/unsubscribe. Text in braces is filled from the setting or the
input field with that name. Required: listId and subscribers.

catalog.upsert
Replace catalog item. The node calls PUT
https://{region}/api/catalogs/{catalogName}/items/{itemId}. Text in braces is filled
from the setting or the input field with that name. Required: catalogName and itemId.
The body also includes update when those values are set.

campaign.trigger
Send/trigger campaign to listed users. The node calls POST
https://{region}/api/campaigns/trigger. Text in braces is filled from the setting or the
input field with that name. Required: campaignId and recipients. The body also includes
allowRepeatMarketingSends when those values are set.

trigger.listen
Listen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
Iterable JSON keys (email, userId, dataFields, eventName, listId, subscribers,
catalogName, itemId, campaignId, recipients). user.get/delete path uses {email}.
trigger.listen does not call HTTP. Do not put api_key here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: user.upsert (User Upsert), user.get (User Get), user.delete (User
Delete), event.track (Event Track), list.add (List Add), list.remove (List Remove),
catalog.upsert (Catalog Upsert), campaign.trigger (Campaign Trigger), trigger.listen
(Listen (Incoming)). Default is user.upsert.

email
User email for user.upsert and user.get and user.delete and event.track. Example:
ada@example.com. Required for user.get and user.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

userId
Your user id. Official userId. user.upsert and event.track. Used when the operation is
user.upsert and event.track.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

dataFields
Custom fields for user.upsert and event.track. Official dataFields. Used when the
operation is user.upsert and event.track.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

preferUserId
user.upsert preferUserId, create/lookup by userId instead of email. Used when the
operation is user.upsert.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

eventName
Event name for event.track. Official eventName. Example: Viewed Product. Required for
event.track.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

createdAt
Unix timestamp for event.track. Official createdAt. Used when the operation is
event.track.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

campaignId
Campaign id for event.track and campaign.trigger. Required for campaign.trigger.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

listId
List id for list.add and list.remove. Required for list.add and list.remove.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

subscribers
[{email, userId, dataFields}] for list.add and list.remove. Required for list.add and
list.remove.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

catalogName
Catalog name path for catalog.upsert. Required for catalog.upsert.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

itemId
Catalog item id path for catalog.upsert. Required for catalog.upsert.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

update
Catalog item field map for catalog.upsert. Official update. Used when the operation is
catalog.upsert.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

recipients
campaign.trigger recipients {listIds, userIds, emails} or similar official shape.
Required for campaign.trigger.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

allowRepeatMarketingSends
campaign.trigger allowRepeatMarketingSends. Used when the operation is campaign.trigger.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (Iterable code/msg).
Inbound webhook events ( listen) emit normalized event data on output.

status
Value for this call.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON. Secrets never included.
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
Allowed values: user.upsert (User Upsert), user.get (User Get), user.delete (User
Delete), event.track (Event Track), list.add (List Add), list.remove (List Remove),
catalog.upsert (Catalog Upsert), campaign.trigger (Campaign Trigger), trigger.listen
(Listen (Incoming)). Default is user.upsert.

API key
Stored as api_key. Server-side project API key. Sent as header Api-Key. Do not use
client-side keys. Iterable project settings. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Region
Data-center API host without scheme. USDC: api.iterable.com. EDC: api.eu.iterable.com.
Substituted into baseUrl https://{region}. Wrong DC for the key to 401.
Required. The value is one of the listed choices.
Allowed values: api.iterable.com and api.eu.iterable.com. Default is api.iterable.com.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 25. Allow
at least 60s between user update and campaign send (provider guidance).
Optional. The value is a number.
Allowed values: a number. Default is 25.

Webhook Key
Stored as webhook_key. The webhook key that routes an inbound call to this node.
Optional. The value is a webhook key.
Allowed values: a webhook key. Leave it empty to omit it.

Webhook Auth Header Secret
Stored as webhook_secret. Provider webhook secret verified in constant time against
inbound header X-Iterable-Token. Never logged.
Optional. The value is a secret.
Allowed values: a secret. Leave it empty to omit it.

Webhook Auth Header Name
Stored as webhook_header_name. HTTP header name carrying the provider webhook secret
(default: X-Iterable-Token).
Optional. The value is text.
Allowed values: text. Default is X-Iterable-Token.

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
