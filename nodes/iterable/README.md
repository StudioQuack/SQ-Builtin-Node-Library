ITERABLE

What this node is for

This node updates Iterable users, tracks events, edits list membership, upserts catalog items, and triggers a campaign. The key is sent in the Api-Key header. The host depends on the region in settings. Configure the webhook URL in Iterable (no POST /api/webhooks registration op). Never log api_key, emails, or dataFields.

How it works

The node calls https://{region}. The credential in settings is sent in the Api-Key header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port. Listen operations do not call the provider. An incoming webhook starts the workflow, and the event is on the output port.

user.upsert
Sends POST https://{region}/api/users/update. No input field is required beyond the settings.

user.get
Sends GET https://{region}/api/users/{email}. You must send email.

user.delete
Sends DELETE https://{region}/api/users/{email}. You must send email.

event.track
Sends POST https://{region}/api/events/track. You must send eventName.

list.add
Sends POST https://{region}/api/lists/subscribe. You must send listId and subscribers.

list.remove
Sends POST https://{region}/api/lists/unsubscribe. You must send listId and subscribers.

catalog.upsert
Sends PUT https://{region}/api/catalogs/{catalogName}/items/{itemId}. You must send catalogName and itemId.

campaign.trigger
Sends POST https://{region}/api/campaigns/trigger. You must send campaignId and recipients.

trigger.listen
Incoming webhook. The node does not call the provider. Set the webhook key and the provider secret in settings. The event arrives on the output port.

Input port: input

This port is required. Send one object. Iterable JSON keys (email, userId, dataFields, eventName, listId, subscribers, catalogName, itemId, campaignId, recipients). user.get/delete path uses {email}. trigger.listen does not call HTTP. Do not put api_key here. Example: {"operation":"user.upsert","email":"ada@example.com","dataFields":{"signupSource":"web"}}.

operation
Overrides config. EXACT catalog verb including trigger.listen. trigger.listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (hides the input port).
Optional. Text.
Allowed values: user.upsert (User Upsert), user.get (User Get), user.delete (User Delete), event.track (Event Track), list.add (List Add), list.remove (List Remove), catalog.upsert (Catalog Upsert), campaign.trigger (Campaign Trigger), or trigger.listen (Listen (Incoming)).

email
User email for user.upsert / user.get / user.delete / event.track. Example: ada@example.com.
Optional. Text. Required when you run user.get or user.delete.
Allowed values: Text this field accepts. Leave it empty to omit it.

userId
Your user id. Official userId. user.upsert / event.track.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

dataFields
Custom fields for user.upsert and event.track. Official dataFields.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

preferUserId
user.upsert preferUserId, create/lookup by userId instead of email.
Optional. Yes or no.
Allowed values: Yes or no.

eventName
Event name for event.track. Official eventName. Example: Viewed Product.
Optional. Text. Required when you run event.track.
Allowed values: Text this field accepts. Leave it empty to omit it.

createdAt
Unix timestamp for event.track. Official createdAt.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

campaignId
Campaign id for event.track / campaign.trigger.
Optional. Number. Required when you run campaign.trigger.
Allowed values: A number. Leave it empty to omit it.

listId
List id for list.add / list.remove.
Optional. Number. Required when you run list.add or list.remove.
Allowed values: A number. Leave it empty to omit it.

subscribers
[{email, userId, dataFields}] for list.add / list.remove.
Optional. List. Required when you run list.add or list.remove.
Allowed values: A list. Leave it empty to omit it.

catalogName
Catalog name path for catalog.upsert.
Optional. Text. Required when you run catalog.upsert.
Allowed values: Text this field accepts. Leave it empty to omit it.

itemId
Catalog item id path for catalog.upsert.
Optional. Text. Required when you run catalog.upsert.
Allowed values: Text this field accepts. Leave it empty to omit it.

update
Catalog item field map for catalog.upsert. Official update.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

recipients
campaign.trigger recipients {listIds, userIds, emails} or similar official shape.
Optional. Object. Required when you run campaign.trigger.
Allowed values: One object. Leave it empty to omit it.

allowRepeatMarketingSends
campaign.trigger allowRepeatMarketingSends.
Optional. Yes or no.
Allowed values: Yes or no.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (Iterable code/msg). Inbound webhook events (:listen) emit normalized event data on output. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

http_status
Upstream status code.
Present when the result includes it. Number.
Allowed values: A number.

data
Provider JSON. Secrets never included.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Default operation when input.operation is blank. Selecting trigger.listen (:listen role) reveals webhook_key (the webhook key) and provider verification fields (webhook_secret, webhook_header_name), hides the input port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required. Choice. Default is user.upsert.
Allowed values: user.upsert (User Upsert), user.get (User Get), user.delete (User Delete), event.track (Event Track), list.add (List Add), list.remove (List Remove), catalog.upsert (Catalog Upsert), campaign.trigger (Campaign Trigger), or trigger.listen (Listen (Incoming)).

API key
Stored as api_key. Server-side project API key. Sent as header Api-Key. Do not use client-side keys. Never log. Iterable project settings. Store this as a secret. Keep it off the input.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Region
Data-center API host without scheme. USDC: api.iterable.com. EDC: api.eu.iterable.com. Substituted into baseUrl https://{region}. Wrong DC for the key then 401.
Required. Choice. Default is api.iterable.com.
Allowed values: api.iterable.com or api.eu.iterable.com.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 then 25. Allow ≥60s between user update and campaign send (provider guidance).
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

Webhook Key
Stored as webhook_key. Engine Node-scoped API Key binding (the webhook key) routing inbound HTTP webhooks to this node via full URL key (.../the webhook address for this node webhook key) or X-SQ-WEBHOOK-KEY header (verified alongside the provider's secret header).
Optional. Webhook key.
Allowed values: The webhook key issued for this node.

Webhook Auth Header Secret
Stored as webhook_secret. Provider webhook secret verified in constant time against inbound header X-Iterable-Token. Never logged.
Optional. Secret text.
Allowed values: Secret text. Keep it in settings.

Webhook Auth Header Name
Stored as webhook_header_name. HTTP header name carrying the provider webhook secret (default: X-Iterable-Token).
Optional. Text. Default is X-Iterable-Token.
Allowed values: Text this field accepts. Leave it empty to omit it.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
