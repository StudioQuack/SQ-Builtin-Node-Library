BRAZE

What this node is for

Official Braze REST API. Bearer rest API key.

How it works

Use it for Braze.. Calls go to https://{rest_endpoint}. A name in braces is filled from the setting with that name. The node sends an Authorization Bearer header using the api_key setting. Store that value as a secret. It is never logged. Pick an operation, then send the fields that operation needs. trigger.listen does not call the service. It waits for a workflow message on a message start, catch, or boundary event. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

user.track
POST /users/track. Also sends attributes, events, and purchases.

user.delete
POST /users/delete. Also sends external_ids, user_aliases, braze_ids, email_addresses, and phone_numbers.

user.export
POST /users/export/ids. Also sends external_ids, user_aliases, braze_id, email_address, phone, and fields_to_export.

campaign.trigger
POST /campaigns/trigger/send. Requires campaign_id. Also sends send_id, trigger_properties, broadcast, audience, and recipients.

canvas.trigger
POST /canvas/trigger/send. Requires canvas_id. Also sends context, broadcast, audience, and recipients.

subscription.set
POST /subscription/status/set. Requires subscription_group_id and subscription_state. Also sends external_id, email, phone, and use_double_opt_in_logic.

catalog.upsert
PUT /catalogs/{catalog_name}/items. Requires catalog_name and items.

message.send
POST /messages/send. Also sends external_user_ids, user_aliases, segment_id, audience, campaign_id, messages, and broadcast.

trigger.listen
This does not call the service. It waits for a workflow message. Use a message start event, a message catch event, or a message boundary event.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here.

operation
Overrides config operation when non-blank. EXACT catalog verb.
Optional.
Allowed values: text.

attributes
User attributes array for /users/track (external_id or alias; minimize PII).
Optional.
Also sent on user.track.
Allowed values: an object.

events
Custom events array.
Optional.
Also sent on user.track.
Allowed values: an object.

purchases
Purchases array.
Optional.
Also sent on user.track.
Allowed values: an object.

external_ids
External user ids (delete/export).
Optional.
Also sent on user.delete and user.export.
Allowed values: an object.

user_aliases
Per-operation field user_aliases. Omit when unused. Never put secrets here.
Optional.
Also sent on user.delete, user.export, and message.send.
Allowed values: an object.

braze_ids
Per-operation field braze_ids. Omit when unused. Never put secrets here.
Optional.
Also sent on user.delete.
Allowed values: text.

email_addresses
Per-operation field email_addresses. Omit when unused. Never put secrets here.
Optional.
Also sent on user.delete.
Allowed values: an object.

phone_numbers
Per-operation field phone_numbers. Omit when unused. Never put secrets here.
Optional.
Also sent on user.delete.
Allowed values: an object.

braze_id
Per-operation field braze_id. Omit when unused. Never put secrets here.
Optional.
Also sent on user.export.
Allowed values: text.

email_address
Per-operation field email_address. Omit when unused. Never put secrets here.
Optional.
Also sent on user.export.
Allowed values: text.

phone
Per-operation field phone. Omit when unused. Never put secrets here.
Optional.
Also sent on user.export and subscription.set.
Allowed values: text.

fields_to_export
Per-operation field fields_to_export. Omit when unused. Never put secrets here.
Optional.
Also sent on user.export.
Allowed values: text.

campaign_id
API-triggered campaign id.
Optional on the form. Required for campaign.trigger.
Also sent on campaign.trigger and message.send.
Allowed values: text.

send_id
Per-operation field send_id. Omit when unused. Never put secrets here.
Optional.
Also sent on campaign.trigger.
Allowed values: text.

trigger_properties
Per-operation field trigger_properties. Omit when unused. Never put secrets here.
Optional.
Also sent on campaign.trigger.
Allowed values: an object.

broadcast
Per-operation field broadcast. Omit when unused. Never put secrets here.
Optional.
Also sent on campaign.trigger, canvas.trigger, and message.send.
Allowed values: text.

audience
Per-operation field audience. Omit when unused. Never put secrets here.
Optional.
Also sent on campaign.trigger, canvas.trigger, and message.send.
Allowed values: an object.

recipients
Trigger recipients (external_user_id / email + prioritization).
Optional.
Also sent on campaign.trigger and canvas.trigger.
Allowed values: an object.

canvas_id
A value for this string.
Optional on the form. Required for canvas.trigger.
Allowed values: text.

context
Per-operation field context. Omit when unused. Never put secrets here.
Optional.
Also sent on canvas.trigger.
Allowed values: an object.

subscription_group_id
Subscription group id.
Optional on the form. Required for subscription.set.
Allowed values: text.

subscription_state
subscribed or unsubscribed.
Optional on the form. Required for subscription.set.
Allowed values: text.

external_id
Per-operation field external_id. Omit when unused. Never put secrets here.
Optional.
Also sent on subscription.set.
Allowed values: text.

email
Per-operation field email. Omit when unused. Never put secrets here.
Optional.
Also sent on subscription.set.
Allowed values: text.

use_double_opt_in_logic
Per-operation field use_double_opt_in_logic. Omit when unused. Never put secrets here.
Optional.
Also sent on subscription.set.
Allowed values: text.

catalog_name
Catalog name for item upsert (PUT /catalogs/{catalog_name}/items, up to 50 items).
Optional on the form. Required for catalog.upsert.
Allowed values: text.

items
Catalog item objects (must include id).
Optional on the form. Required for catalog.upsert.
Allowed values: an object.

external_user_ids
Per-operation field external_user_ids. Omit when unused. Never put secrets here.
Optional.
Also sent on message.send.
Allowed values: text.

segment_id
Per-operation field segment_id. Omit when unused. Never put secrets here.
Optional.
Also sent on message.send.
Allowed values: text.

messages
Channel message objects for /messages/send.
Optional.
Also sent on message.send.
Allowed values: an object.

Output port: output

You receive this object when the call succeeds. Success: status=ok, http_status, data (provider JSON). Inbound webhook events (:listen) emit normalized event data on output.

status
Exact 'ok' on HTTP 2xx.
Optional.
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
Default operation when input.operation is blank.
Required.
Default: user.track.
Allowed values: user.track:User Track, user.delete:User Delete, user.export:User Export, campaign.trigger:Campaign Trigger, canvas.trigger:Canvas Trigger, subscription.set:Subscription Set, catalog.upsert:Catalog Upsert, message.send:Message Send, trigger.listen:Listen (Incoming):listen.

Api Key
Braze REST API key (workspace). Authorization: Bearer. Never log.
Required.
Allowed values: a secret value. It is never logged.

Rest Endpoint
Braze REST endpoint host of your instance, interpolated into https://{rest_endpoint}. Copy it from the Braze dashboard (Settings APIs and Identifiers / API docs cluster table); host only, no scheme or path. Examples: rest.iad-01.braze.com (US-01, default), rest.iad-05.braze.com (US-05), rest.fra-01.braze.eu (EU-01), rest.au-01.braze.com (AU-01).
Optional.
Default: rest.iad-01.braze.com.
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

Webhook Auth Header Secret
Provider webhook secret verified in constant time against inbound header X-Braze-Webhook-Token. Never logged.
Optional.
Allowed values: a secret value. It is never logged.

Webhook Auth Header Name
HTTP header name carrying the provider webhook secret (default: X-Braze-Webhook-Token).
Optional.
Default: X-Braze-Webhook-Token.
Allowed values: text.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later. The message operation does not use HTTP, so an HTTP status does not apply to it.
