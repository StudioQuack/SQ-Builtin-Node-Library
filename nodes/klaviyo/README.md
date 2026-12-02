KLAVIYO

What this node is for

Use Klaviyo for API revision 2026-07-15, profiles, lists, events, campaigns. Every call sends
header revision (settings default 2026-07-15).

How it works

Profile/event/campaign writes accept purpose fields and nest them into data.attributes via the
mapped body. The node sends private_api_key on the Authorization header, prefixed with
Klaviyo-API-Key. Calls go to https://a.klaviyo.com. Every call also sends revision set to the
revision setting, Accept set to application/vnd.api+json. Choose the operation in settings, or
send operation on the input to override it for one run. Fill the fields that operation needs.
Secrets stay in settings. Do not put them on the input. The listen operation is different. The
node waits for the vendor to call in, and that callback starts the workflow. Set the webhook key
for that mode. The vendor reference is written for revision 2026-10-15, and it still lists
2026-07-15. This node sends the revision setting. The stored default is 2026-07-15, so calls use
2026-07-15 until you change the setting.

Operations

profile.create
The call is POST /api/profiles/. This operation does not mark an extra required field beyond the
credential and the operation name. Body fields: type, email, phone_number, external_id,
first_name, last_name, organization, title, image, location, properties.

profile.upsert
The call is POST /api/profile-import/. This operation does not mark an extra required field
beyond the credential and the operation name. Body fields: type, email, phone_number,
external_id, first_name, last_name, organization, title, image, location, properties,
profile_id.

profile.get
The call is GET /api/profiles/{profile_id}/. Required on this operation: profile_id.

profile.update
The call is PATCH /api/profiles/{profile_id}/. Required on this operation: profile_id. Body
fields: type, email, phone_number, external_id, first_name, last_name, organization, title,
image, location, properties.

profile.search
The call is GET /api/profiles/. This operation does not mark an extra required field beyond the
credential and the operation name. Query fields: filter, page_cursor, page_size.

list.addProfiles
The call is POST /api/lists/{list_id}/relationships/profiles/. Required on this operation:
list_id, profile_id. Body fields: data, type, profile_id.

list.removeProfiles
The call is DELETE /api/lists/{list_id}/relationships/profiles/. Required on this operation:
list_id, profile_id. Body fields: data, type, profile_id.

list.get
The call is GET /api/lists/{list_id}/. Required on this operation: list_id.

event.create
The call is POST /api/events/. This operation does not mark an extra required field beyond the
credential and the operation name. Body fields: type, metric_name, email, phone_number,
profile_id, properties, time, value, unique_id.

campaign.get
The call is GET /api/campaigns/{campaign_id}/. Required on this operation: campaign_id.

campaign.list
The call is GET /api/campaigns/. This operation does not mark an extra required field beyond the
credential and the operation name. Query fields: filter, page_cursor.

campaign.send
The call is POST /api/campaign-send-jobs/. This operation does not mark an extra required field
beyond the credential and the operation name. Body fields: type, campaign_id.

segment.get
The call is GET /api/segments/{segment_id}/. Required on this operation: segment_id.

template.list
The call is GET /api/templates/. This operation does not mark an extra required field beyond the
credential and the operation name. Query fields: filter, page_cursor.

catalog.item.upsert
The call is POST /api/catalog-item-bulk-create-jobs/. Required on this operation: external_id,
title. Body fields: data, type, external_id, title, description, url, image_full_url, price,
published.

trigger.listen
This operation waits for an inbound webhook. It does not send an outbound request. Put the
webhook key in settings so the callback is routed to this node. The input port is not what
starts the run.

Input port: input

This port is required. Send one object. Per-operation fields. JSON:API writes use data. Do not
put private_api_key here. Example: {"operation":"profile.get","profile_id":"01ABC"}.

operation
Overrides settings operation when non-blank. Use one of the operation names this node accepts,
including trigger.listen. trigger.listen (:listen role) is configured on the node via
webhook_key (the webhook key) for inbound webhooks (blocks the canvas input port).
Optional. Text. The stored default is profile.create.
Allowed values: text, as described above.

data
JSON:API document escape hatch. Profile/event/campaign writes merge purpose fields into data.
list.addProfiles / list.removeProfiles: one {type,id} object merged into data[0].
catalog.item.upsert: official catalog-item-bulk-create-job document; purpose fields merge into
items.data[0].attributes.
Optional. An object.
Allowed values: an object, as described above.
The form shows this when the operation is list.addProfiles, list.removeProfiles,
catalog.item.upsert.

email
Profile email. profile. to data.attributes.email; event.create to
data.attributes.profile.data.attributes.email. Example: ada@example.com.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is profile.create, profile.upsert, profile.update,
event.create.

phone_number
E.164 phone. Same nesting as email. Example: +15551234567.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is profile.create, profile.upsert, profile.update,
event.create.

external_id
Profile external_id (profile writes to data.attributes.external_id) or catalog.item.upsert item
external_id to data.attributes.items.data[0].attributes.external_id.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is profile.create, profile.upsert, profile.update,
catalog.item.upsert.

first_name
Profile first name. Wired to data.attributes.first_name on profile writes.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is profile.create, profile.upsert, profile.update.

last_name
Profile last name. Wired to data.attributes.last_name on profile writes.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is profile.create, profile.upsert, profile.update.

properties
Custom profile properties (profile.) or event properties (event.create).
Optional. An object.
Allowed values: an object, as described above.
The form shows this when the operation is profile.create, profile.upsert, profile.update,
event.create.

profile_id
Profile id. Path for profile.get/update; data.id on profile.upsert; event.create profile
relationship id; list.addProfiles / list.removeProfiles to data[0].id.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is profile.upsert, profile.get, profile.update,
list.addProfiles, list.removeProfiles, event.create.

filter
Klaviyo filter for profile.search, campaign.list, template.list. Example:
equals(email,"ada@example.com").
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is profile.search, campaign.list, template.list.

page_cursor
page[cursor] from a previous list response. profile.search, campaign.list, template.list.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is profile.search, campaign.list, template.list.

page_size
page[size] for profile.search. Positive integer, typical max 100.
Optional. A number.
Allowed values: a number, as described above.
The form shows this when the operation is profile.search.

list_id
List id for list.get / list.addProfiles / list.removeProfiles. Example: Y6nRLr.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is list.addProfiles, list.removeProfiles, list.get.

campaign_id
Campaign id. Path for campaign.get; data.id for campaign.send (type campaign-send-job).
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is campaign.get, campaign.send.

segment_id
Segment id for segment.get.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is segment.get.

type
JSON:API resource type. profile. to data.type (profile); event.create to event; campaign.send to
campaign-send-job; list.add/removeProfiles to data[0].type (profile); catalog.item.upsert to
data.type (catalog-item-bulk-create-job). Example: profile.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is profile.create, profile.upsert, profile.update,
list.addProfiles, list.removeProfiles, event.create, campaign.send, catalog.item.upsert.

organization
Profile organization. Wired to data.attributes.organization on profile writes.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is profile.create, profile.upsert, profile.update.

title
Profile title (profile writes) or catalog.item.upsert item title to
data.attributes.items.data[0].attributes.title.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is profile.create, profile.upsert, profile.update,
catalog.item.upsert.

image
Profile image URL. Wired to data.attributes.image on profile writes.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is profile.create, profile.upsert, profile.update.

location
Profile location object {address1, city, region, zip, country}. Wired to
data.attributes.location on profile writes.
Optional. An object.
Allowed values: an object, as described above.
The form shows this when the operation is profile.create, profile.upsert, profile.update.

metric_name
Event metric name for event.create. Wired to data.attributes.metric.data.attributes.name.
Example: Viewed Product.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is event.create.

time
ISO-8601 event timestamp for event.create. Wired to data.attributes.time. Example:
2026-10-31T12:00:00Z.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is event.create.

value
Numeric value for event.create (e.g. order total). Wired to data.attributes.value.
Optional. A number.
Allowed values: a number, as described above.
The form shows this when the operation is event.create.

unique_id
Idempotency id for event.create. Wired to data.attributes.unique_id. Example: a UUID v4.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is event.create.

revision
Klaviyo revision header YYYY-MM-DD. Required by every call. Default from settings (2026-07-15).
Example: 2026-07-15.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is profile.create, profile.upsert, profile.get,
profile.update, profile.search, list.addProfiles, list.removeProfiles, list.get, event.create,
campaign.get, campaign.list, campaign.send, segment.get, template.list, catalog.item.upsert.

description
catalog.item.upsert item description. Wired to
data.attributes.items.data[0].attributes.description.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is catalog.item.upsert.

url
catalog.item.upsert item URL. Wired to data.attributes.items.data[0].attributes.url.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is catalog.item.upsert.

image_full_url
catalog.item.upsert image URL. Wired to data.attributes.items.data[0].attributes.image_full_url.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is catalog.item.upsert.

price
catalog.item.upsert price. Wired to data.attributes.items.data[0].attributes.price.
Optional. A number.
Allowed values: a number, as described above.
The form shows this when the operation is catalog.item.upsert.

published
catalog.item.upsert published flag. Wired to data.attributes.items.data[0].attributes.published.
Optional. Yes or no. The stored default is true.
Allowed values: yes or no, as described above.
The form shows this when the operation is catalog.item.upsert.

Output port: output

You receive one object on this port. Success: status=ok, http_status, data (provider JSON).
Inbound webhook events (:listen) emit normalized event data on output. A failed call raises an
error the workflow can catch on an error boundary.

status
Exact 'ok' on HTTP 2xx.
Optional. Text.
Allowed values: text, as described above.

http_status
Upstream status code.
Optional. A number.
Allowed values: a number, as described above.

data
Provider JSON. Do not log emails, phones, or secrets.
Optional. An object.
Allowed values: an object, as described above.
The form shows this when the operation is list.addProfiles, list.removeProfiles,
catalog.item.upsert.

Settings

Operation
The stored name is operation. Default operation when input.operation is blank. EXACT Klaviyo
verbs. Selecting trigger.listen (:listen role) reveals webhook_key (the webhook key), blocks the
canvas input port, and starts the workflow when a webhook arrives or Activity MESSAGE Boundary
Event.
Required. A choice. The stored default is profile.get.
Allowed values: profile.create (Profile Create), profile.upsert (Profile Upsert), profile.get
(Profile Get), profile.update (Profile Update), profile.search (Profile Search),
list.addProfiles (List AddProfiles), list.removeProfiles (List RemoveProfiles), list.get (List
Get), event.create (Event Create), campaign.get (Campaign Get), campaign.list (Campaign List),
campaign.send (Campaign Send), segment.get (Segment Get), template.list (Template List),
catalog.item.upsert (Catalog Item Upsert), trigger.listen (Listen (Incoming)).

Private API key
The stored name is private_api_key. Klaviyo private key pk_… (a secret stored on the node). Sent
as Authorization: Klaviyo-API-Key {key}. Never log or place on input. Engine must also send
revision: 2026-07-15.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

API revision
The stored name is revision. Klaviyo revision header sent on every call (extraHeaders revision).
Format YYYY-MM-DD. Default 2026-07-15. Invalid revision becomes 404.
Optional. Text. The stored default is 2026-07-15.
Allowed values: text, as described above.
The form shows this when the operation is profile.create, profile.upsert, profile.get,
profile.update, profile.search, list.addProfiles, list.removeProfiles, list.get, event.create,
campaign.get, campaign.list, campaign.send, segment.get, template.list, catalog.item.upsert.

Phone Number
The stored name is phone_number. E.164 phone. Same nesting as email. Example: +15551234567.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is profile.create, profile.upsert, profile.update,
event.create.

Organization
The stored name is organization. Profile organization. Wired to data.attributes.organization on
profile writes.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is profile.create, profile.upsert, profile.update.

First Name
The stored name is first_name. Profile first name. Wired to data.attributes.first_name on
profile writes.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is profile.create, profile.upsert, profile.update.

External ID
The stored name is external_id. Profile external_id (profile writes to
data.attributes.external_id) or catalog.item.upsert item external_id to
data.attributes.items.data[0].attributes.external_id.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is profile.create, profile.upsert, profile.update,
catalog.item.upsert.

Location
The stored name is location. Profile location object {address1, city, region, zip, country}.
Wired to data.attributes.location on profile writes.
Optional. An object.
Allowed values: an object, as described above.
The form shows this when the operation is profile.create, profile.upsert, profile.update.

Title
The stored name is title. Profile title (profile writes) or catalog.item.upsert item title to
data.attributes.items.data[0].attributes.title.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is profile.create, profile.upsert, profile.update,
catalog.item.upsert.

Email
The stored name is email. Profile email. profile. to data.attributes.email; event.create to
data.attributes.profile.data.attributes.email. Example: ada@example.com.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is profile.create, profile.upsert, profile.update,
event.create.

Image
The stored name is image. Profile image URL. Wired to data.attributes.image on profile writes.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is profile.create, profile.upsert, profile.update.

Properties
The stored name is properties. Custom profile properties (profile.) or event properties
(event.create).
Optional. An object.
Allowed values: an object, as described above.
The form shows this when the operation is profile.create, profile.upsert, profile.update,
event.create.

Type
The stored name is type. JSON:API resource type. profile. to data.type (profile); event.create
to event; campaign.send to campaign-send-job; list.add/removeProfiles to data[0].type (profile);
catalog.item.upsert to data.type (catalog-item-bulk-create-job). Example: profile.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is profile.create, profile.upsert, profile.update,
list.addProfiles, list.removeProfiles, event.create, campaign.send, catalog.item.upsert.

Last Name
The stored name is last_name. Profile last name. Wired to data.attributes.last_name on profile
writes.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is profile.create, profile.upsert, profile.update.

Profile ID
The stored name is profile_id. Profile id. Path for profile.get/update; data.id on
profile.upsert; event.create profile relationship id; list.addProfiles / list.removeProfiles to
data[0].id.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is profile.upsert, profile.get, profile.update,
list.addProfiles, list.removeProfiles, event.create.

Page Cursor
The stored name is page_cursor. page[cursor] from a previous list response. profile.search,
campaign.list, template.list.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is profile.search, campaign.list, template.list.

Filter
The stored name is filter. Klaviyo filter for profile.search, campaign.list, template.list.
Example: equals(email,"ada@example.com").
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is profile.search, campaign.list, template.list.

Page Size
The stored name is page_size. page[size] for profile.search. Positive integer, typical max 100.
Optional. A number.
Allowed values: a number, as described above.
The form shows this when the operation is profile.search.

List ID
The stored name is list_id. List id for list.get / list.addProfiles / list.removeProfiles.
Example: Y6nRLr.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is list.addProfiles, list.removeProfiles, list.get.

Data
The stored name is data. JSON:API document escape hatch. Profile/event/campaign writes merge
purpose fields into data. list.addProfiles / list.removeProfiles: one {type,id} object merged
into data[0]. catalog.item.upsert: official catalog-item-bulk-create-job document; purpose
fields merge into items.data[0].attributes.
Optional. An object.
Allowed values: an object, as described above.
The form shows this when the operation is list.addProfiles, list.removeProfiles,
catalog.item.upsert.

Unique ID
The stored name is unique_id. Idempotency id for event.create. Wired to
data.attributes.unique_id. Example: a UUID v4.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is event.create.

Time
The stored name is time. ISO-8601 event timestamp for event.create. Wired to
data.attributes.time. Example: 2026-10-31T12:00:00Z.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is event.create.

Metric Name
The stored name is metric_name. Event metric name for event.create. Wired to
data.attributes.metric.data.attributes.name. Example: Viewed Product.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is event.create.

Value
The stored name is value. Numeric value for event.create (e.g. order total). Wired to
data.attributes.value.
Optional. A number.
Allowed values: a number, as described above.
The form shows this when the operation is event.create.

Campaign ID
The stored name is campaign_id. Campaign id. Path for campaign.get; data.id for campaign.send
(type campaign-send-job).
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is campaign.get, campaign.send.

Segment ID
The stored name is segment_id. Segment id for segment.get.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is segment.get.

Price
The stored name is price. catalog.item.upsert price. Wired to
data.attributes.items.data[0].attributes.price.
Optional. A number.
Allowed values: a number, as described above.
The form shows this when the operation is catalog.item.upsert.

Description
The stored name is description. catalog.item.upsert item description. Wired to
data.attributes.items.data[0].attributes.description.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is catalog.item.upsert.

URL
The stored name is url. catalog.item.upsert item URL. Wired to
data.attributes.items.data[0].attributes.url.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is catalog.item.upsert.

Image Full URL
The stored name is image_full_url. catalog.item.upsert image URL. Wired to
data.attributes.items.data[0].attributes.image_full_url.
Optional. Text.
Allowed values: text, as described above.
The form shows this when the operation is catalog.item.upsert.

Published
The stored name is published. catalog.item.upsert published flag. Wired to
data.attributes.items.data[0].attributes.published.
Optional. Yes or no.
Allowed values: yes or no, as described above.
The form shows this when the operation is catalog.item.upsert.

Timeout (seconds)
The stored name is timeout_seconds. Per-request HTTP timeout. Positive number; <=0 becomes 30.
Keep below the daemon invoke budget.
Optional. A number. The stored default is 30.
Allowed values: a number, as described above.

Webhook Key
The stored name is webhook_key. Engine Webhook API Key binding (the webhook key) routing inbound
HTTP webhooks to this node.
Optional. A webhook key.
Allowed values: a webhook key, as described above.
The form shows this when the operation is trigger.listen. Use this when the operation is a
listen operation. It routes the inbound call to this node.

When the call fails

On success, status is ok. data is the payload when the operation returns one. http_status is
present when the call used HTTP, and it is absent for work that stays inside the workflow. A
failed call raises an error the workflow can catch on an error boundary. Look for INVALID_INPUT
when a required field is missing or a value is not allowed, AUTH_FAILED when the credential was
rejected, RATE_LIMITED when the service is throttling, HTTP_ followed by the status when the
service returned an error status, REQUEST_FAILED when the call could not be completed. The error
does not include secrets. Check the operation, the required fields for that operation, the
credential, and the identifiers the call needs, such as an id or a host. If the service returns
a message inside data, read that message before you retry. If the status is unauthorized or
forbidden, replace the credential in settings. Do not paste it into the input.
