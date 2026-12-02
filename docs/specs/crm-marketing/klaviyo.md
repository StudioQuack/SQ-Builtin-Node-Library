KLAVIYO

What this node is for

Official Klaviyo REST JSON:API at https://a.klaviyo.com. Auth Authorization:
Klaviyo-API-Key {private_api_key}. Every call sends header revision (config default
2026-07-15).

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the Private API key on the Authorization header, with the prefix
Klaviyo-API-Key.

Calls go to https://a.klaviyo.com.

Every call also sends revision from the API revision setting and Accept set to
application/vnd.api+json.

Timeout (seconds) limits how long the node waits. A blank or non-positive value uses 30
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

profile.create
Create a profile (JSON:API type: profile). The node calls POST
https://a.klaviyo.com/api/profiles/. The body also includes type, email, phone_number,
external_id, first_name, last_name, organization, title, image, location, and properties
when those values are set. The node nests 11 named fields into the vendor body shape.
The body is JSON.

profile.upsert
Create or update by attributes and id (max body 100 KB). The node calls POST
https://a.klaviyo.com/api/profile-import/. The body also includes type, email,
phone_number, external_id, first_name, last_name, organization, title, image, location,
properties, and profile_id when those values are set. The node nests 12 named fields
into the vendor body shape. The body is JSON.

profile.get
Fetch one profile. The node calls GET https://a.klaviyo.com/api/profiles/{profile_id}/.
Text in braces is filled from the setting or the input field with that name. Required:
profile_id.

profile.update
Patch attributes (null clears a field). The node calls PATCH
https://a.klaviyo.com/api/profiles/{profile_id}/. Text in braces is filled from the
setting or the input field with that name. Required: profile_id. The body also includes
type, email, phone_number, external_id, first_name, last_name, organization, title,
image, location, and properties when those values are set. The node nests 11 named
fields into the vendor body shape. The body is JSON.

profile.search
Filter e.g. equals(email, "."). The node calls GET https://a.klaviyo.com/api/profiles/.
The query string includes filter, page_cursor, and page_size.

list.addProfiles
Attach existing profiles (max 1000). For consent, prefer Subscribe Profiles. The node
calls POST https://a.klaviyo.com/api/lists/{list_id}/relationships/profiles/. Text in
braces is filled from the setting or the input field with that name. Required: list_id
and profile_id. The body also includes data and type when those values are set.
Placement: data is placed at data[0], type is placed at data[0].type, and profile_id is
placed at data[0].id. The body is JSON.

list.removeProfiles
Detach profiles. The node calls DELETE
https://a.klaviyo.com/api/lists/{list_id}/relationships/profiles/. Text in braces is
filled from the setting or the input field with that name. Required: list_id and
profile_id. The body also includes data and type when those values are set. Placement:
data is placed at data[0], type is placed at data[0].type, and profile_id is placed at
data[0].id. The body is JSON.

list.get
Fetch list. The node calls GET https://a.klaviyo.com/api/lists/{list_id}/. Text in
braces is filled from the setting or the input field with that name. Required: list_id.

event.create
Record an event. Optional backfill: true (revision 2026-07-15) skips flow triggers. The
node calls POST https://a.klaviyo.com/api/events/. The body also includes type,
metric_name, email, phone_number, profile_id, properties, time, value, and unique_id
when those values are set. The node nests 9 named fields into the vendor body shape. The
body is JSON.

campaign.get
Fetch campaign. The node calls GET https://a.klaviyo.com/api/campaigns/{campaign_id}/.
Text in braces is filled from the setting or the input field with that name. Required:
campaign_id.

campaign.list
List campaigns. The node calls GET https://a.klaviyo.com/api/campaigns/. The query
string includes filter and page_cursor.

campaign.send
Async send job for an existing campaign. The node calls POST
https://a.klaviyo.com/api/campaign-send-jobs/. The body also includes type and
campaign_id when those values are set. Placement: type is placed at data.type and
campaign_id is placed at data.id. The body is JSON.

segment.get
Fetch segment. The node calls GET https://a.klaviyo.com/api/segments/{segment_id}/. Text
in braces is filled from the setting or the input field with that name. Required:
segment_id.

template.list
List templates. The node calls GET https://a.klaviyo.com/api/templates/. The query
string includes filter and page_cursor.

catalog.item.upsert
Bulk catalog items (job). Single-item create is /api/catalog-items/ when the payload is
one item. The node calls POST https://a.klaviyo.com/api/catalog-item-bulk-create-jobs/.
Required: external_id and title. The body also includes data, type, description, url,
image_full_url, price, and published when those values are set. The node nests 8 named
fields into the vendor body shape. The body is JSON.

trigger.listen
Listen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
Per-operation fields. JSON:API writes use data.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: profile.create (Profile Create), profile.upsert (Profile Upsert),
profile.get (Profile Get), profile.update (Profile Update), profile.search (Profile
Search), list.addProfiles (List AddProfiles), list.removeProfiles (List RemoveProfiles),
list.get (List Get), event.create (Event Create), campaign.get (Campaign Get),
campaign.list (Campaign List), campaign.send (Campaign Send), segment.get (Segment Get),
template.list (Template List), catalog.item.upsert (Catalog Item Upsert), trigger.listen
(Listen (Incoming)). Default is profile.create.

data
JSON:API document escape hatch. Profile/event/campaign writes merge purpose fields into
data. list.addProfiles and list.removeProfiles: one {type, id} object merged into
data[0]. catalog.item.upsert: official catalog-item-bulk-create-job document; purpose
fields merge into items.data[0].attributes. Used when the operation is list.addProfiles,
list.removeProfiles, and catalog.item.upsert. On list.addProfiles the node places it at
data[0]. On list.removeProfiles the node places it at data[0].
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

email
Profile email. profile operations to data.attributes.email; event.create to
data.attributes.profile.data.attributes.email. Example: ada@example.com. Used when the
operation is profile.create, profile.upsert, profile.update, and event.create. On
profile.create the node places it at data.attributes.email. On profile.upsert the node
places it at data.attributes.email. On profile.update the node places it at
data.attributes.email.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

phone_number
E.164 phone. Same nesting as email. Example: +15551234567. Used when the operation is
profile.create, profile.upsert, profile.update, and event.create. On profile.create the
node places it at data.attributes.phone_number. On profile.upsert the node places it at
data.attributes.phone_number. On profile.update the node places it at
data.attributes.phone_number.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

external_id
Profile external_id (profile writes to data.attributes.external_id) or
catalog.item.upsert item external_id to
data.attributes.items.data[0].attributes.external_id. Required for catalog.item.upsert.
On profile.create the node places it at data.attributes.external_id. On profile.upsert
the node places it at data.attributes.external_id. On profile.update the node places it
at data.attributes.external_id.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

first_name
Profile first name. Wired to data.attributes.first_name on profile writes. Used when the
operation is profile.create, profile.upsert, and profile.update. On profile.create the
node places it at data.attributes.first_name. On profile.upsert the node places it at
data.attributes.first_name. On profile.update the node places it at
data.attributes.first_name.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

last_name
Profile last name. Wired to data.attributes.last_name on profile writes. Used when the
operation is profile.create, profile.upsert, and profile.update. On profile.create the
node places it at data.attributes.last_name. On profile.upsert the node places it at
data.attributes.last_name. On profile.update the node places it at
data.attributes.last_name.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

properties
Custom profile properties (profile operations) or event properties (event.create). Used
when the operation is profile.create, profile.upsert, profile.update, and event.create.
On profile.create the node places it at data.attributes.properties. On profile.upsert
the node places it at data.attributes.properties. On profile.update the node places it
at data.attributes.properties.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

profile_id
Profile id. Path for profile.get/update; data.id on profile.upsert; event.create profile
relationship id; list.addProfiles and list.removeProfiles to data[0].id. Required for
profile.get, profile.update, list.addProfiles, and list.removeProfiles. On
profile.upsert the node places it at data.id. On list.addProfiles the node places it at
data[0].id. On list.removeProfiles the node places it at data[0].id.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

filter
Klaviyo filter for profile.search, campaign.list, template.list. Example: equals(email,
"ada@example.com"). Used when the operation is profile.search, campaign.list, and
template.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

page_cursor
page[cursor] from a previous list response. profile.search, campaign.list,
template.list. Used when the operation is profile.search, campaign.list, and
template.list. On profile.search the node places it on the query page[cursor]. On
campaign.list the node places it on the query page[cursor]. On template.list the node
places it on the query page[cursor].
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

page_size
page[size] for profile.search. Positive integer, typical max 100. Used when the
operation is profile.search. On profile.search the node places it on the query
page[size].
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

list_id
List id for list.get and list.addProfiles and list.removeProfiles. Example: Y6nRLr.
Required for list.addProfiles, list.removeProfiles, and list.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

campaign_id
Campaign id. Path for campaign.get; data.id for campaign.send (type campaign-send-job).
Required for campaign.get. On campaign.send the node places it at data.id.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

segment_id
Segment id for segment.get. Required for segment.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

type
JSON:API resource type. profile operations to data.type (profile); event.create to
event; campaign.send to campaign-send-job; list.add/removeProfiles to data[0].type
(profile); catalog.item.upsert to data.type (catalog-item-bulk-create-job). Example:
profile. Used by 8 operations, including profile.create, profile.upsert, profile.update,
and list.addProfiles. On profile.create the node places it at data.type. On
profile.upsert the node places it at data.type. On profile.update the node places it at
data.type.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

organization
Profile organization. Wired to data.attributes.organization on profile writes. Used when
the operation is profile.create, profile.upsert, and profile.update. On profile.create
the node places it at data.attributes.organization. On profile.upsert the node places it
at data.attributes.organization. On profile.update the node places it at
data.attributes.organization.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

title
Profile title (profile writes) or catalog.item.upsert item title to
data.attributes.items.data[0].attributes.title. Required for catalog.item.upsert. On
profile.create the node places it at data.attributes.title. On profile.upsert the node
places it at data.attributes.title. On profile.update the node places it at
data.attributes.title.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

image
Profile image URL. Wired to data.attributes.image on profile writes. Used when the
operation is profile.create, profile.upsert, and profile.update. On profile.create the
node places it at data.attributes.image. On profile.upsert the node places it at
data.attributes.image. On profile.update the node places it at data.attributes.image.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

location
Profile location object {address1, city, region, zip, country}. Wired to
data.attributes.location on profile writes. Used when the operation is profile.create,
profile.upsert, and profile.update. On profile.create the node places it at
data.attributes.location. On profile.upsert the node places it at
data.attributes.location. On profile.update the node places it at
data.attributes.location.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

metric_name
Event metric name for event.create. Wired to
data.attributes.metric.data.attributes.name. Example: Viewed Product. Used when the
operation is event.create. On event.create the node places it at
data.attributes.metric.data.attributes.name.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

time
ISO-8601 event timestamp for event.create. Wired to data.attributes.time. Example:
2026-10-31T12:00:00Z. Used when the operation is event.create. On event.create the node
places it at data.attributes.time.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

value
Numeric value for event.create (e.g. order total). Wired to data.attributes.value. Used
when the operation is event.create. On event.create the node places it at
data.attributes.value.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

unique_id
Idempotency id for event.create. Wired to data.attributes.unique_id. Example: a UUID v4.
Used when the operation is event.create. On event.create the node places it at
data.attributes.unique_id.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

revision
Klaviyo revision header YYYY-MM-DD. Required by every call. Default from config
(2026-07-15). Example: 2026-07-15.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

description
catalog.item.upsert item description. Wired to
data.attributes.items.data[0].attributes.description. Used when the operation is
catalog.item.upsert. On catalog.item.upsert the node places it at
data.attributes.items.data[0].attributes.description.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

url
catalog.item.upsert item URL. Wired to data.attributes.items.data[0].attributes.url.
Used when the operation is catalog.item.upsert. On catalog.item.upsert the node places
it at data.attributes.items.data[0].attributes.url.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

image_full_url
catalog.item.upsert image URL. Wired to
data.attributes.items.data[0].attributes.image_full_url. Used when the operation is
catalog.item.upsert. On catalog.item.upsert the node places it at
data.attributes.items.data[0].attributes.image_full_url.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

price
catalog.item.upsert price. Wired to data.attributes.items.data[0].attributes.price. Used
when the operation is catalog.item.upsert. On catalog.item.upsert the node places it at
data.attributes.items.data[0].attributes.price.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

published
catalog.item.upsert published flag. Wired to
data.attributes.items.data[0].attributes.published. Used when the operation is
catalog.item.upsert. On catalog.item.upsert the node places it at
data.attributes.items.data[0].attributes.published.
Optional. The value is true or false.
Allowed values: true or false. Default is true.

Output port: output

You receive one object. Success: status=ok, http_status, data (provider JSON). Inbound
webhook events ( listen) emit normalized event data on output.

status
Value for this call.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code. Provider status.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON. Do not log emails, phones, or secrets.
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
Allowed values: profile.create (Profile Create), profile.upsert (Profile Upsert),
profile.get (Profile Get), profile.update (Profile Update), profile.search (Profile
Search), list.addProfiles (List AddProfiles), list.removeProfiles (List RemoveProfiles),
list.get (List Get), event.create (Event Create), campaign.get (Campaign Get),
campaign.list (Campaign List), campaign.send (Campaign Send), segment.get (Segment Get),
template.list (Template List), catalog.item.upsert (Catalog Item Upsert), trigger.listen
(Listen (Incoming)). Default is profile.get.

Private API key
Stored as private_api_key. Klaviyo private key pk_. Sent as Authorization:
Klaviyo-API-Key {key}. Do not put it on the input. Engine must also send revision:
2026-07-15. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

API revision
Stored as revision. Klaviyo revision header sent on every call (extraHeaders revision).
Format YYYY-MM-DD. Default 2026-07-15. Invalid revision to 404.
Optional. The value is text.
Allowed values: text. Default is 2026-07-15.

Phone Number
Stored as phone_number. E.164 phone. Same nesting as email. Example: +15551234567.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Organization
Profile organization. Wired to data.attributes.organization on profile writes.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

First Name
Stored as first_name. Profile first name. Wired to data.attributes.first_name on profile
writes.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

External ID
Stored as external_id. Profile external_id (profile writes to
data.attributes.external_id) or catalog.item.upsert item external_id to
data.attributes.items.data[0].attributes.external_id.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Location
Profile location object {address1, city, region, zip, country}. Wired to
data.attributes.location on profile writes.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

Title
Profile title (profile writes) or catalog.item.upsert item title to
data.attributes.items.data[0].attributes.title.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Email
Profile email. profile operations to data.attributes.email; event.create to
data.attributes.profile.data.attributes.email. Example: ada@example.com.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Image
Profile image URL. Wired to data.attributes.image on profile writes.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Properties
Custom profile properties (profile operations) or event properties (event.create).
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

Type
JSON:API resource type. profile operations to data.type (profile); event.create to
event; campaign.send to campaign-send-job; list.add/removeProfiles to data[0].type
(profile); catalog.item.upsert to data.type (catalog-item-bulk-create-job). Example:
profile.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Last Name
Stored as last_name. Profile last name. Wired to data.attributes.last_name on profile
writes.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Profile ID
Stored as profile_id. Profile id. Path for profile.get/update; data.id on
profile.upsert; event.create profile relationship id; list.addProfiles and
list.removeProfiles to data[0].id.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Page Cursor
Stored as page_cursor. page[cursor] from a previous list response. profile.search,
campaign.list, template.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Filter
Klaviyo filter for profile.search, campaign.list, template.list. Example: equals(email,
"ada@example.com").
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Page Size
Stored as page_size. page[size] for profile.search. Positive integer, typical max 100.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

List ID
Stored as list_id. List id for list.get and list.addProfiles and list.removeProfiles.
Example: Y6nRLr.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Data
JSON:API document escape hatch. Profile/event/campaign writes merge purpose fields into
data. list.addProfiles and list.removeProfiles: one {type, id} object merged into
data[0]. catalog.item.upsert: official catalog-item-bulk-create-job document; purpose
fields merge into items.data[0].attributes.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

Unique ID
Stored as unique_id. Idempotency id for event.create. Wired to
data.attributes.unique_id. Example: a UUID v4.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Time
ISO-8601 event timestamp for event.create. Wired to data.attributes.time. Example:
2026-10-31T12:00:00Z.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Metric Name
Stored as metric_name. Event metric name for event.create. Wired to
data.attributes.metric.data.attributes.name. Example: Viewed Product.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Value
Numeric value for event.create (e.g. order total). Wired to data.attributes.value.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

Campaign ID
Stored as campaign_id. Campaign id. Path for campaign.get; data.id for campaign.send
(type campaign-send-job).
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Segment ID
Stored as segment_id. Segment id for segment.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Price
catalog.item.upsert price. Wired to data.attributes.items.data[0].attributes.price.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

Description
catalog.item.upsert item description. Wired to
data.attributes.items.data[0].attributes.description.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

URL
catalog.item.upsert item URL. Wired to data.attributes.items.data[0].attributes.url.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Image Full URL
Stored as image_full_url. catalog.item.upsert image URL. Wired to
data.attributes.items.data[0].attributes.image_full_url.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Published
catalog.item.upsert published flag. Wired to
data.attributes.items.data[0].attributes.published.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 30.
Optional. The value is a number.
Allowed values: a number. Default is 30.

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
