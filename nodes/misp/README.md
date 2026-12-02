MISP

What this node is for

Use MISP for REST API, events, attributes, feeds, galaxies, orgs. Event data is often personal
or law-enforcement sensitive.

How it works

Sharing groups / TLP apply. TLS is always verified. The node sends api_key on the Authorization
header. You set the service address on the node. The catalog leaves the host blank or fills it
from settings. Choose the operation in settings, or send operation on the input to override it
for one run. Fill the fields that operation needs. Secrets stay in settings. Do not put them on
the input.

Operations

create-attribute
The call is POST {mispHost}/attributes/add/{eventId}. Required on this operation: eventId. Body
fields: Attribute.

get-attribute
The call is GET {mispHost}/attributes/view/{attributeId}. Required on this operation:
attributeId.

list-attributes
The call is GET {mispHost}/attributes. This operation does not mark an extra required field
beyond the credential and the operation name.

search-attributes
The call is POST {mispHost}/attributes/restSearch. This operation does not mark an extra
required field beyond the credential and the operation name.

update-attribute
The call is PUT {mispHost}/attributes/edit/{attributeId}. Required on this operation:
attributeId. Body fields: Attribute.

delete-attribute
The call is DELETE {mispHost}/attributes/delete/{attributeId}. Required on this operation:
attributeId.

create-event
The call is POST {mispHost}/events/add. This operation does not mark an extra required field
beyond the credential and the operation name. Body fields: Event.

get-event
The call is GET {mispHost}/events/view/{eventId}. Required on this operation: eventId.

list-events
The call is GET {mispHost}/events. This operation does not mark an extra required field beyond
the credential and the operation name.

search-events
The call is POST {mispHost}/events/restSearch. This operation does not mark an extra required
field beyond the credential and the operation name.

update-event
The call is PUT {mispHost}/events/edit/{eventId}. Required on this operation: eventId. Body
fields: Event.

delete-event
The call is DELETE {mispHost}/events/delete/{eventId}. Required on this operation: eventId.

publish-event
The call is POST {mispHost}/events/publish/{eventId}. Required on this operation: eventId.

unpublish-event
The call is POST {mispHost}/events/unpublish/{eventId}. Required on this operation: eventId.

add-event-tag
The call is POST {mispHost}/events/addTag/{eventId}/{tagId}/local:{local}. Required on this
operation: eventId, tagId, local.

remove-event-tag
The call is POST {mispHost}/events/removeTag/{eventId}/{tagId}. Required on this operation:
eventId, tagId.

create-feed
The call is POST {mispHost}/feeds/add. This operation does not mark an extra required field
beyond the credential and the operation name. Body fields: Feed.

get-feed
The call is GET {mispHost}/feeds/view/{feedId}. Required on this operation: feedId.

list-feeds
The call is GET {mispHost}/feeds. This operation does not mark an extra required field beyond
the credential and the operation name.

update-feed
The call is PUT {mispHost}/feeds/edit/{feedId}. Required on this operation: feedId. Body fields:
Feed.

enable-feed
The call is POST {mispHost}/feeds/enable/{feedId}. Required on this operation: feedId.

disable-feed
The call is POST {mispHost}/feeds/disable/{feedId}. Required on this operation: feedId.

get-galaxy
The call is GET {mispHost}/galaxies/view/{galaxyId}. Required on this operation: galaxyId.

list-galaxies
The call is GET {mispHost}/galaxies. This operation does not mark an extra required field beyond
the credential and the operation name.

delete-galaxy
The call is DELETE {mispHost}/galaxies/delete/{galaxyId}. Required on this operation: galaxyId.

get-noticelist
The call is GET {mispHost}/noticelists/view/{noticelistId}. Required on this operation:
noticelistId.

list-noticelists
The call is GET {mispHost}/noticelists. This operation does not mark an extra required field
beyond the credential and the operation name.

search-objects
The call is POST {mispHost}/objects/restsearch. This operation does not mark an extra required
field beyond the credential and the operation name.

create-org
The call is POST {mispHost}/admin/organisations/add. This operation does not mark an extra
required field beyond the credential and the operation name. Body fields: Organisation.

get-org
The call is GET {mispHost}/organisations/view/{organisationId}. Required on this operation:
organisationId.

list-orgs
The call is GET {mispHost}/organisations. This operation does not mark an extra required field
beyond the credential and the operation name.

update-org
The call is PUT {mispHost}/admin/organisations/edit/{organisationId}. Required on this
operation: organisationId. Body fields: Organisation.

delete-org
The call is DELETE {mispHost}/admin/organisations/delete/{organisationId}. Required on this
operation: organisationId.

create-tag
The call is POST {mispHost}/tags/add. This operation does not mark an extra required field
beyond the credential and the operation name. Body fields: Tag.

list-tags
The call is GET {mispHost}/tags. This operation does not mark an extra required field beyond the
credential and the operation name.

update-tag
The call is POST {mispHost}/tags/edit/{tagId}. Required on this operation: tagId. Body fields:
Tag.

delete-tag
The call is POST {mispHost}/tags/delete/{tagId}. Required on this operation: tagId.

create-user
The call is POST {mispHost}/admin/users/add. This operation does not mark an extra required
field beyond the credential and the operation name. Body fields: User.

get-user
The call is GET {mispHost}/admin/users/view/{userId}. Required on this operation: userId.

list-users
The call is GET {mispHost}/admin/users. This operation does not mark an extra required field
beyond the credential and the operation name.

update-user
The call is PUT {mispHost}/admin/users/edit/{userId}. Required on this operation: userId. Body
fields: User.

delete-user
The call is DELETE {mispHost}/admin/users/delete/{userId}. Required on this operation: userId.

get-warninglist
The call is GET {mispHost}/warninglists/view/{warninglistId}. Required on this operation:
warninglistId.

list-warninglists
The call is GET {mispHost}/warninglists. This operation does not mark an extra required field
beyond the credential and the operation name.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here.

operation
Overrides settings operation when non-blank. Accepted values: create-attribute or get-attribute
or list-attributes or search-attributes or update-attribute or delete-attribute or create-event
or get-event or list-events or search-events or update-event or delete-event or publish-event or
unpublish-event or add-event-tag or remove-event-tag or create-feed or get-feed or list-feeds or
update-feed or enable-feed or disable-feed or get-galaxy or list-galaxies or delete-galaxy or
get-noticelist or list-noticelists or search-objects or create-org or get-org or list-orgs or
update-org or delete-org or create-tag or list-tags or update-tag or delete-tag or create-user
or get-user or list-users or update-user or delete-user or get-warninglist or list-warninglists.
Optional. Text. The stored default is create-attribute.
Allowed values: create-attribute or get-attribute or list-attributes or search-attributes or
update-attribute or delete-attribute or create-event or get-event or list-events or
search-events or update-event or delete-event or publish-event or unpublish-event or
add-event-tag or remove-event-tag or create-feed or get-feed or list-feeds or update-feed or
enable-feed or disable-feed or get-galaxy or list-galaxies or delete-galaxy or get-noticelist or
list-noticelists or search-objects or create-org or get-org or list-orgs or update-org or
delete-org or create-tag or list-tags or update-tag or delete-tag or create-user or get-user or
list-users or update-user or delete-user or get-warninglist or list-warninglists.

eventId
MISP event id for attribute/event/tag ops.
Optional. Text.
Allowed values: text, as described above.

attributeId
MISP attribute id.
Optional. Text.
Allowed values: text, as described above.

tagId
MISP tag id.
Optional. Text.
Allowed values: text, as described above.

local
add-event-tag local flag. 0 or 1.
Optional. A number.
Allowed values: a number, as described above.

feedId
Feed id.
Optional. Text.
Allowed values: text, as described above.

galaxyId
Galaxy id.
Optional. Text.
Allowed values: text, as described above.

noticelistId
Noticelist id.
Optional. Text.
Allowed values: text, as described above.

organisationId
Organisation id.
Optional. Text.
Allowed values: text, as described above.

userId
User id.
Optional. Text.
Allowed values: text, as described above.

warninglistId
Warninglist id.
Optional. Text.
Allowed values: text, as described above.

Event
Official Event object wrapper for create-event / update-event / search-events. Example:
{"info":"Phishing","distribution":"0"}.
Optional. An object.
Allowed values: an object, as described above.

Attribute
Official Attribute object wrapper for create-attribute / update-attribute. Example:
{"type":"ip-dst","value":"1.2.3.4"}.
Optional. An object.
Allowed values: an object, as described above.

Feed
Official Feed object for create-feed / update-feed.
Optional. An object.
Allowed values: an object, as described above.

Organisation
Official Organisation object for create-org / update-org.
Optional. An object.
Allowed values: an object, as described above.

Tag
Official Tag object {name, colour} for create-tag / update-tag.
Optional. An object.
Allowed values: an object, as described above.

User
Official User object for create-user / update-user.
Optional. An object.
Allowed values: an object, as described above.

Output port: output

You receive one object on this port. Success {status:ok, http_status, data}. A failed call
raises an error the workflow can catch on an error boundary.

status
Exact ok on HTTP 2xx. Absent on failure.
Optional. Text.
Allowed values: text, as described above.

http_status
Provider HTTP status code.
Optional. A number.
Allowed values: a number, as described above.

data
Parsed JSON body from the official API, or raw text.
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. Default verb when input.operation is blank. Paths from MISP
OpenAPI 2.5.
Required. A choice. The stored default is search-events.
Allowed values: create-attribute, get-attribute, list-attributes, search-attributes,
update-attribute, delete-attribute, create-event, get-event, list-events, search-events,
update-event, delete-event, publish-event, unpublish-event, add-event-tag, remove-event-tag,
create-feed, get-feed, list-feeds, update-feed, enable-feed, disable-feed, get-galaxy,
list-galaxies, delete-galaxy, get-noticelist, list-noticelists, search-objects, create-org,
get-org, list-orgs, update-org, delete-org, create-tag, list-tags, update-tag, delete-tag,
create-user, get-user, list-users, update-user, delete-user, get-warninglist, list-warninglists.

MISP host
The stored name is mispHost. MISP host without scheme. Example: misp.example.com. this node
URL-encodes path placeholders.
Required. Text.
Allowed values: text, as described above.

API key
The stored name is api_key. MISP auth key. Header Authorization with empty prefix (raw key). a
secret stored on the node. Never on input or in logs.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Timeout (seconds)
The stored name is timeout_seconds. Per-request HTTP timeout. Positive; <=0 becomes 25.
Optional. A number. The stored default is 25.
Allowed values: a number, as described above.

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
