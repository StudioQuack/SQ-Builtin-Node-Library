Action Network

What this node is for

Action Network, advocacy CRM (OSDI REST v2). Official Action Network REST API v2 (OSDI 1.1.1 / HAL+JSON) at https://actionnetwork.org/api/v2. Partner API key header OSDI-API-Token. person.create uses the person signup helper (POST /people/).

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting api_key is sent in the OSDI-API-Token header. The service address starts at https://actionnetwork.org. Advocacy PII, minimize fields. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

The calls you can run

person.create
Person Create. Method POST. Path /api/v2/people/. The call requires person. Query fields: background_request. Body fields: person, add_tags, remove_tags, given_name, family_name, email, and postal_code. The body is sent as application/json.

person.get
Person Get. Method GET. Path /api/v2/people/{personId}. The call requires personId.

person.list
Person List. Method GET. Path /api/v2/people. Query fields: page, per_page, and filter.

person.update
Person Update. Method PUT. Path /api/v2/people/{personId}. The call requires personId. Body fields: person, given_name, family_name, email, and postal_code. The body is sent as application/json.

event.create
Event Create. Method POST. Path /api/v2/events. The call requires title. Body fields: title, start_date, end_date, browser_url, capacity, and origin_system. The body is sent as application/json.

event.get
Event Get. Method GET. Path /api/v2/events/{eventId}. The call requires eventId.

event.list
Event List. Method GET. Path /api/v2/events. Query fields: page, per_page, start_date, and end_date.

attendance.create
Attendance Create. Method POST. Path /api/v2/events/{eventId}/attendances. The call requires eventId. Body fields: person, add_tags, remove_tags, given_name, family_name, email, and postal_code. The body is sent as application/json.

attendance.get
Attendance Get. Method GET. Path /api/v2/events/{eventId}/attendances/{attendanceId}. The call requires eventId and attendanceId.

attendance.list
Attendance List. Method GET. Path /api/v2/events/{eventId}/attendances. The call requires eventId. Query fields: page and per_page.

petition.create
Petition Create. Method POST. Path /api/v2/petitions. The call requires title. Body fields: title, description, browser_url, and origin_system. The body is sent as application/json.

petition.get
Petition Get. Method GET. Path /api/v2/petitions/{petitionId}. The call requires petitionId.

petition.list
Petition List. Method GET. Path /api/v2/petitions. Query fields: page and per_page.

petition.update
Petition Update. Method PUT. Path /api/v2/petitions/{petitionId}. The call requires petitionId. Body fields: title, description, and browser_url. The body is sent as application/json.

signature.create
Signature Create. Method POST. Path /api/v2/petitions/{petitionId}/signatures. The call requires petitionId. Body fields: person, comments, add_tags, remove_tags, triggers, given_name, family_name, email, and postal_code. The body is sent as application/json.

signature.get
Signature Get. Method GET. Path /api/v2/petitions/{petitionId}/signatures/{signatureId}. The call requires petitionId and signatureId.

signature.list
Signature List. Method GET. Path /api/v2/petitions/{petitionId}/signatures. The call requires petitionId. Query fields: page and per_page.

signature.update
Signature Update. Method PUT. Path /api/v2/petitions/{petitionId}/signatures/{signatureId}. The call requires petitionId and signatureId. Body fields: comments. The body is sent as application/json.

tag.create
Tag Create. Method POST. Path /api/v2/tags. The call requires name. Body fields: name. The body is sent as application/json.

tag.get
Tag Get. Method GET. Path /api/v2/tags/{tagId}. The call requires tagId.

tag.list
Tag List. Method GET. Path /api/v2/tags. Query fields: page and per_page.

personTag.add
PersonTag Add. Method POST. Path /api/v2/tags/{tagId}/taggings. The call requires tagId. Body fields: person, given_name, family_name, email, and postal_code. The body is sent as application/json.

personTag.remove
PersonTag Remove. Method DELETE. Path /api/v2/people/{personId}/taggings/{taggingId}. The call requires personId and taggingId.

trigger.listen
Listen (Incoming). This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here. Set operation to override config.

operation
When this is not empty, it overrides the setting. Accepted catalog verb. trigger.listen (incoming webhook) is configured on the node via webhook_key (the webhook key) for inbound webhooks (does not use the input port).
Optional.
Allowed values: person.create (Person Create), person.get (Person Get), person.list (Person List), person.update (Person Update), event.create (Event Create), event.get (Event Get), event.list (Event List), attendance.create (Attendance Create), attendance.get (Attendance Get), attendance.list (Attendance List), petition.create (Petition Create), petition.get (Petition Get), petition.list (Petition List), petition.update (Petition Update), signature.create (Signature Create), signature.get (Signature Get), signature.list (Signature List), signature.update (Signature Update), tag.create (Tag Create), tag.get (Tag Get), tag.list (Tag List), personTag.add (PersonTag Add), personTag.remove (PersonTag Remove), or trigger.listen (Listen (Incoming)). Default is person.create.

person
OSDI person envelope escape hatch for person.create/update, attendance.create, signature.create, personTag.add. Purpose fields (email, given_name, family_name, postal_code) merge into person via mapped fields. Example: {"phone_numbers":[{"number":"12025550100"}]}.
Optional.
Allowed values: an object. Default is an empty object.

given_name
OSDI given_name on person.create/update, attendance.create, signature.create, personTag.add. Nested as person.given_name. Example: Ada.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

family_name
OSDI family_name on person.create/update, attendance.create, signature.create, personTag.add. Nested as person.family_name. Example: Lovelace.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

email
Primary email on person writes. Nested as person.email_addresses[0].address. Required by Action Network on person.create unless a phone is supplied inside person. Example: ada@example.com.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

postal_code
Postal/ZIP on person writes. Nested as person.postal_addresses[0].postal_code. Example: 20009.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

background_request
Background_request=true to process person.create asynchronously.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

add_tags
Tag names to add on person.create / attendance.create. Example: ["volunteer"].
Optional.
Allowed values: a list. Default is an empty list.

remove_tags
Tag names to remove on person.create / attendance.create. Example: ["lapsed"].
Optional.
Allowed values: a list. Default is an empty list.

personId
Person UUID without action_network: prefix.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

page
1-based page. per_page max 25.
Optional.
Allowed values: a number. Default is 0.

per_page
Page size; API hard cap 25.
Optional.
Allowed values: a number. Default is 0.

filter
OData filter (e.g. modified_date) when listing people.
Optional.
Allowed values: an object. Default is an empty object.

title
Event or petition title for event.create and petition.create/update. Example: Town hall.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

start_date
Event start ISO-8601 for event.create. Example: 2026-12-01T18:00:00Z.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

end_date
Event end ISO-8601 for event.create.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

browser_url
Public URL for event.create and petition.create/update.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

capacity
Event capacity for event.create. Example: 100.
Optional.
Allowed values: a number. Default is 0.

origin_system
Human-readable name of the system that created the record, sent on event.create and petition.create (Action Network requires it on POST). Free text; blank falls back to StudioQuack. Example: StudioQuack.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

eventId
Event UUID.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

attendanceId
Attendance UUID.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

description
Petition description for petition.create/update.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

petitionId
Petition UUID.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

comments
Signature comments for signature.create.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

triggers
Per-operation field triggers. Omit when unused. Never put secrets here.
Optional.
Allowed values: a list. Default is an empty list.

signatureId
Signature UUID.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

name
Tag name for tag.create (deduped by name). Example: volunteer.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

tagId
Tag UUID.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

taggingId
Tagging UUID for personTag.remove.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (provider JSON). Inbound webhook events () emit normalized event data on output. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Upstream status code.
Optional.
Allowed values: a number. Default is 0.

data
Provider JSON body. Minimize retained PII.
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Default operation when input.operation is blank. Accepted values: person.create, person.get, person.list, person.update, event.create, event.get, event.list, attendance.create, attendance.get, attendance.list, petition.create, petition.get, petition.list, petition.update, signature.create, signature.get, signature.list, signature.update, tag.create, tag.get, tag.list, personTag.add, personTag.remove, trigger.listen. Selecting trigger.listen (incoming webhook) reveals webhook_key (the webhook key), does not use the input port, and The incoming webhook is delivered to this node.
Required.
Allowed values: person.create (Person Create), person.get (Person Get), person.list (Person List), person.update (Person Update), event.create (Event Create), event.get (Event Get), event.list (Event List), attendance.create (Attendance Create), attendance.get (Attendance Get), attendance.list (Attendance List), petition.create (Petition Create), petition.get (Petition Get), petition.list (Petition List), petition.update (Petition Update), signature.create (Signature Create), signature.get (Signature Get), signature.list (Signature List), signature.update (Signature Update), tag.create (Tag Create), tag.get (Tag Get), tag.list (Tag List), personTag.add (PersonTag Add), personTag.remove (PersonTag Remove), or trigger.listen (Listen (Incoming)). Default is person.create.

Api Key
Partner API key from Start Organizing to API & Sync. Header OSDI-API-Token. Scopes one list (personal or group). Never log.
Required.
Allowed values: the secret value.

Timeout Seconds
Per-request HTTP timeout. Positive number; <=0 to 25. Keep below the daemon invoke budget.
Optional.
Allowed values: a number. Default is 25.

Webhook Key
Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional. The form shows this when the operation is trigger.listen.
Allowed values: a webhook key for this node. Leave it empty when you do not need it.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
