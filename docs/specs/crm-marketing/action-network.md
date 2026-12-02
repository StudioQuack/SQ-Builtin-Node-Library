ACTION NETWORK

What this node is for

Official Action Network REST API v2 (OSDI 1.1.1 and HAL+JSON) at
https://actionnetwork.org/api/v2. Partner API key header OSDI-API-Token. person.create
uses the person signup helper (POST /people/). Advocacy PII, minimize fields.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the Api Key on the OSDI-API-Token header.

Calls go to https://actionnetwork.org.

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

person.create
Create or update a person by email/phone; optional add_tags and remove_tags. The node
calls POST https://actionnetwork.org/api/v2/people/. Required: person. The body also
includes add_tags, remove_tags, given_name, family_name, email, and postal_code when
those values are set. The query string includes background_request. Placement:
given_name is placed at person.given_name, family_name is placed at person.family_name,
email is placed at person.email_addresses[0].address, and postal_code is placed at
person.postal_addresses[0].postal_code. The body is JSON.

person.get
Fetch one person (UUID without action_network: prefix). The node calls GET
https://actionnetwork.org/api/v2/people/{personId}. Text in braces is filled from the
setting or the input field with that name. Required: personId.

person.list
Page the list tied to the API key (page, per_page max 25). The node calls GET
https://actionnetwork.org/api/v2/people. The query string includes page, per_page, and
filter.

person.update
Update an existing person. The node calls PUT
https://actionnetwork.org/api/v2/people/{personId}. Text in braces is filled from the
setting or the input field with that name. Required: personId. The body also includes
person, given_name, family_name, email, and postal_code when those values are set.
Placement: given_name is placed at person.given_name, family_name is placed at
person.family_name, email is placed at person.email_addresses[0].address, and
postal_code is placed at person.postal_addresses[0].postal_code. The body is JSON.

event.create
Create an event. The node calls POST https://actionnetwork.org/api/v2/events. Required:
title. The body also includes start_date, end_date, browser_url, capacity, and
origin_system when those values are set. The node always sends origin_system to
StudioQuack. The body is JSON.

event.get
Fetch one event. The node calls GET https://actionnetwork.org/api/v2/events/{eventId}.
Text in braces is filled from the setting or the input field with that name. Required:
eventId.

event.list
List events (optional start_date and end_date filters). The node calls GET
https://actionnetwork.org/api/v2/events. The query string includes page, per_page,
start_date, and end_date.

attendance.create
RSVP a person to an event. The node calls POST
https://actionnetwork.org/api/v2/events/{eventId}/attendances. Text in braces is filled
from the setting or the input field with that name. Required: eventId. The body also
includes person, add_tags, remove_tags, given_name, family_name, email, and postal_code
when those values are set. Placement: given_name is placed at person.given_name,
family_name is placed at person.family_name, email is placed at
person.email_addresses[0].address, and postal_code is placed at
person.postal_addresses[0].postal_code. The body is JSON.

attendance.get
Fetch one attendance. The node calls GET
https://actionnetwork.org/api/v2/events/{eventId}/attendances/{attendanceId}. Text in
braces is filled from the setting or the input field with that name. Required: eventId
and attendanceId.

attendance.list
List RSVPs for an event. The node calls GET
https://actionnetwork.org/api/v2/events/{eventId}/attendances. Text in braces is filled
from the setting or the input field with that name. Required: eventId. The query string
includes page and per_page.

petition.create
Create a petition. The node calls POST https://actionnetwork.org/api/v2/petitions.
Required: title. The body also includes description, browser_url, and origin_system when
those values are set. The node always sends origin_system to StudioQuack. The body is
JSON.

petition.get
Fetch one petition. The node calls GET
https://actionnetwork.org/api/v2/petitions/{petitionId}. Text in braces is filled from
the setting or the input field with that name. Required: petitionId.

petition.list
List petitions. The node calls GET https://actionnetwork.org/api/v2/petitions. The query
string includes page and per_page.

petition.update
Update petition metadata. The node calls PUT
https://actionnetwork.org/api/v2/petitions/{petitionId}. Text in braces is filled from
the setting or the input field with that name. Required: petitionId. The body also
includes title, description, and browser_url when those values are set. The body is
JSON.

signature.create
Record a signature + inline person. The node calls POST
https://actionnetwork.org/api/v2/petitions/{petitionId}/signatures. Text in braces is
filled from the setting or the input field with that name. Required: petitionId. The
body also includes person, comments, add_tags, remove_tags, triggers, given_name,
family_name, email, and postal_code when those values are set. Placement: given_name is
placed at person.given_name, family_name is placed at person.family_name, email is
placed at person.email_addresses[0].address, and postal_code is placed at
person.postal_addresses[0].postal_code. The body is JSON.

signature.get
Fetch one signature. The node calls GET
https://actionnetwork.org/api/v2/petitions/{petitionId}/signatures/{signatureId}. Text
in braces is filled from the setting or the input field with that name. Required:
petitionId and signatureId.

signature.list
List signatures. The node calls GET
https://actionnetwork.org/api/v2/petitions/{petitionId}/signatures. Text in braces is
filled from the setting or the input field with that name. Required: petitionId. The
query string includes page and per_page.

signature.update
Update signature comments/fields. The node calls PUT
https://actionnetwork.org/api/v2/petitions/{petitionId}/signatures/{signatureId}. Text
in braces is filled from the setting or the input field with that name. Required:
petitionId and signatureId. The body also includes comments when those values are set.
The body is JSON.

tag.create
Create a tag (group keys only; deduped by name). The node calls POST
https://actionnetwork.org/api/v2/tags. Required: name. The body is JSON.

tag.get
Fetch one tag. The node calls GET https://actionnetwork.org/api/v2/tags/{tagId}. Text in
braces is filled from the setting or the input field with that name. Required: tagId.

tag.list
List tags (group keys only). The node calls GET https://actionnetwork.org/api/v2/tags.
The query string includes page and per_page.

personTag.add
Attach a person to a tag. The node calls POST
https://actionnetwork.org/api/v2/tags/{tagId}/taggings. Text in braces is filled from
the setting or the input field with that name. Required: tagId. The body also includes
person, given_name, family_name, email, and postal_code when those values are set.
Placement: given_name is placed at person.given_name, family_name is placed at
person.family_name, email is placed at person.email_addresses[0].address, and
postal_code is placed at person.postal_addresses[0].postal_code. The body is JSON.

personTag.remove
Remove a tagging. The node calls DELETE
https://actionnetwork.org/api/v2/people/{personId}/taggings/{taggingId}. Text in braces
is filled from the setting or the input field with that name. Required: personId and
taggingId.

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
Allowed values: person.create (Person Create), person.get (Person Get), person.list
(Person List), person.update (Person Update), event.create (Event Create), event.get
(Event Get), event.list (Event List), attendance.create (Attendance Create),
attendance.get (Attendance Get), attendance.list (Attendance List), petition.create
(Petition Create), petition.get (Petition Get), petition.list (Petition List),
petition.update (Petition Update), signature.create (Signature Create), signature.get
(Signature Get), signature.list (Signature List), signature.update (Signature Update),
tag.create (Tag Create), tag.get (Tag Get), tag.list (Tag List), personTag.add
(PersonTag Add), personTag.remove (PersonTag Remove), trigger.listen (Listen
(Incoming)). Default is person.create.

person
OSDI person envelope escape hatch for person.create/update, attendance.create,
signature.create, personTag.add. Purpose fields (email, given_name, family_name,
postal_code) merge into person via bodyMap. Example:
{"phone_numbers":[{"number":"12025550100"}]}. Required for person.create.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

given_name
OSDI given_name on person.create/update, attendance.create, signature.create,
personTag.add. Nested as person.given_name. Example: Ada. Used when the operation is
person.create, person.update, attendance.create, signature.create, and personTag.add. On
person.create the node places it at person.given_name. On person.update the node places
it at person.given_name. On attendance.create the node places it at person.given_name.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

family_name
OSDI family_name on person.create/update, attendance.create, signature.create,
personTag.add. Nested as person.family_name. Example: Lovelace. Used when the operation
is person.create, person.update, attendance.create, signature.create, and personTag.add.
On person.create the node places it at person.family_name. On person.update the node
places it at person.family_name. On attendance.create the node places it at
person.family_name.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

email
Primary email on person writes. Nested as person.email_addresses[0].address. Required by
Action Network on person.create unless a phone is supplied inside person. Example:
ada@example.com. Used when the operation is person.create, person.update,
attendance.create, signature.create, and personTag.add. On person.create the node places
it at person.email_addresses[0].address. On person.update the node places it at
person.email_addresses[0].address. On attendance.create the node places it at
person.email_addresses[0].address.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

postal_code
Postal/ZIP on person writes. Nested as person.postal_addresses[0].postal_code. Example:
20009. Used when the operation is person.create, person.update, attendance.create,
signature.create, and personTag.add. On person.create the node places it at
person.postal_addresses[0].postal_code. On person.update the node places it at
person.postal_addresses[0].postal_code. On attendance.create the node places it at
person.postal_addresses[0].postal_code.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

background_request
background_request=true to process person.create asynchronously. Used when the operation
is person.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

add_tags
Tag names to add on person.create and attendance.create. Example: ["volunteer"]. Used
when the operation is person.create, attendance.create, and signature.create.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

remove_tags
Tag names to remove on person.create and attendance.create. Example: ["lapsed"]. Used
when the operation is person.create, attendance.create, and signature.create.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

personId
Person UUID without action_network: prefix. UUID without action_network: prefix. Person
UUID. Required for person.get, person.update, and personTag.remove.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

page
1-based page. per_page max 25. Used when the operation is person.list, event.list,
attendance.list, petition.list, signature.list, and tag.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

per_page
Page size; API hard cap 25. Used when the operation is person.list, event.list,
attendance.list, petition.list, signature.list, and tag.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

filter
oData filter (e.g. modified_date) when listing people. Used when the operation is
person.list.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

title
Event or petition title for event.create and petition.create/update. Example: Town hall.
Required for event.create and petition.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

start_date
Event start ISO-8601 for event.create. Example: 2026-12-01T18:00:00Z. Used when the
operation is event.create and event.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

end_date
Event end ISO-8601 for event.create. Used when the operation is event.create and
event.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

browser_url
Public URL for event.create and petition.create/update. Used when the operation is
event.create, petition.create, and petition.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

capacity
Event capacity for event.create. Example: 100. Used when the operation is event.create.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

origin_system
Human-readable name of the system that created the record, sent on event.create and
petition.create (Action Network requires it on POST). Free text; blank falls back to
StudioQuack. Example: StudioQuack. Used when the operation is event.create and
petition.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

eventId
Event UUID. Parent event. Required for event.get, attendance.create, attendance.get, and
attendance.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

attendanceId
Attendance UUID. Required for attendance.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

description
Petition description for petition.create/update. Used when the operation is
petition.create and petition.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

petitionId
Petition UUID. Parent petition. Required for petition.get, petition.update,
signature.create, signature.get, signature.list, and signature.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

comments
Signature comments for signature.create. Used when the operation is signature.create and
signature.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

triggers
Per-operation field triggers. Never put secrets here. Used when the operation is
signature.create.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

signatureId
Signature UUID. Required for signature.get and signature.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

name
Tag name for tag.create (deduped by name). Example: volunteer. Required for tag.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

tagId
Tag UUID. Tag to attach. Required for tag.get and personTag.add.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

taggingId
Tagging UUID for personTag.remove. Tagging UUID to delete. Required for
personTag.remove.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (provider JSON). Inbound
webhook events ( listen) emit normalized event data on output.

status
HTTP status (typically 200).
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
webhook_key (the webhook key), blocks the input port, and compiles as a
webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required. The value is one of the listed choices.
Allowed values: person.create (Person Create), person.get (Person Get), person.list
(Person List), person.update (Person Update), event.create (Event Create), event.get
(Event Get), event.list (Event List), attendance.create (Attendance Create),
attendance.get (Attendance Get), attendance.list (Attendance List), petition.create
(Petition Create), petition.get (Petition Get), petition.list (Petition List),
petition.update (Petition Update), signature.create (Signature Create), signature.get
(Signature Get), signature.list (Signature List), signature.update (Signature Update),
tag.create (Tag Create), tag.get (Tag Get), tag.list (Tag List), personTag.add
(PersonTag Add), personTag.remove (PersonTag Remove), trigger.listen (Listen
(Incoming)). Default is person.create.

Api Key
Stored as api_key. Partner API key from Start Organizing to API & Sync. Header
OSDI-API-Token. Scopes one list (personal or group). This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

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
