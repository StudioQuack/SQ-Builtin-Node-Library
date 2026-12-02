FOLK

What this node is for

Official Folk External API REST v1 at https://api.folk.app (OpenAPI 2025-06-09). NOT
GraphQL. Bearer workspace apiKey.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the API key on the Authorization header, with the prefix Bearer.

Calls go to https://api.folk.app.

Every call also sends X-API-Version from the API version setting.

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

Operations

person.create
Create a person (duplicate merge may run server-side). The node calls POST
https://api.folk.app/v1/people. The body also includes firstName, lastName, fullName,
emails, phones, jobTitle, groups, companies, customFieldValues, and description when
those values are set.

person.get
Fetch one person by per_. id. The node calls GET
https://api.folk.app/v1/people/{personId}. Text in braces is filled from the setting or
the input field with that name. Required: personId.

person.update
Partial update. The node calls PATCH https://api.folk.app/v1/people/{personId}. Text in
braces is filled from the setting or the input field with that name. Required: personId.
The body also includes firstName, lastName, fullName, emails, phones, jobTitle, groups,
companies, customFieldValues, and description when those values are set.

person.search
List/filter people (filter[.]). The node calls GET https://api.folk.app/v1/people. The
query string includes cursor, limit, and combinator.

company.create
Create a company. The node calls POST https://api.folk.app/v1/companies. Required: name.
The body also includes emails, phones, urls, addresses, groups, industry, description,
and customFieldValues when those values are set.

company.get
Fetch one company by com_. id. The node calls GET
https://api.folk.app/v1/companies/{companyId}. Text in braces is filled from the setting
or the input field with that name. Required: companyId.

company.update
Partial update. The node calls PATCH https://api.folk.app/v1/companies/{companyId}. Text
in braces is filled from the setting or the input field with that name. Required:
companyId. The body also includes name, emails, phones, urls, addresses, groups,
industry, description, and customFieldValues when those values are set.

group.list
List workspace groups. The node calls GET https://api.folk.app/v1/groups. The query
string includes cursor and visibility.

note.create
Create a note on a person/company/object. The node calls POST
https://api.folk.app/v1/notes. Required: content, entityId, and visibility. Placement:
entityId is placed at entity.id.

customField.set
Set customFieldValues on an entity (not a separate RPC). The node calls PATCH
https://api.folk.app/v1/{entityCollection}/{entityId}. Text in braces is filled from the
setting or the input field with that name. Required: entityCollection, entityId, and
customFieldValues.

trigger.listen
Listen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
Per-operation fields for Folk REST v1. Do not put apiKey here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: person.create (Person Create), person.get (Person Get), person.update
(Person Update), person.search (Person Search), company.create (Company Create),
company.get (Company Get), company.update (Company Update), group.list (Group List),
note.create (Note Create), customField.set (CustomField Set), trigger.listen (Listen
(Incoming)). Default is person.create.

personId
Folk person id (per_.) for person.get and person.update. Example: per_01HZX. Required
for person.get and person.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

companyId
Folk company id (com_.) for company.get and company.update. Required for company.get and
company.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

entityCollection
customField.set path collection. Required for customField.set.
Optional. The value is text.
Allowed values: 'people' or 'companies'. Leave it empty to omit it.

entityId
Target entity id: the person/company/object the note is linked to on note.create (sent
as entity.id), or the record patched by customField.set. Example:
per_55175e81-9a52-4ac3-930e-82792c23499b. Required for note.create and customField.set.
On note.create the node places it at entity.id.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

firstName
Given name for person.create and person.update. Max 500. Used when the operation is
person.create and person.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

lastName
Family name for person.create and person.update. Max 500. Used when the operation is
person.create and person.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

fullName
Combined name. Max 1000. Combined name (max 1000). Used when the operation is
person.create and person.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

emails
Email strings; first is primary. PII, minimize. Used when the operation is
person.create, person.update, company.create, and company.update.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

name
Company name for company.create (required) and company.update. Required for
company.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

content
note.create markdown/plain content. Official Folk content (the note text). Required with
entityId. Required for note.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

customFieldValues
Per-group custom values (Folk schema). Required for customField.set.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

cursor
Pagination cursor for person.search and group.list. Used when the operation is
person.search and group.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

limit
Page size. Honor provider max. Page size (honor provider max). Used when the operation
is person.search.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

groups
[{ "id": "grp_." }] on create/update. Max 100. Used when the operation is person.create,
person.update, company.create, and company.update.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

phones
Request-body parameter phones for operations: person.create, person.update,
company.create, company.update. Used when the operation is person.create, person.update,
company.create, and company.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

jobTitle
Request-body parameter jobTitle for operations: person.create, person.update. Used when
the operation is person.create and person.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

companies
Request-body parameter companies for operations: person.create, person.update. Used when
the operation is person.create and person.update.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

description
Request-body parameter description for operations: person.create, person.update,
company.create, company.update. Bio (max 5000). Used when the operation is
person.create, person.update, company.create, and company.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

combinator
Query-string parameter combinator for operation: person.search. Used when the operation
is person.search.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

urls
Request-body parameter urls for operations: company.create, company.update. Used when
the operation is company.create and company.update.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

addresses
Request-body parameter addresses for operations: company.create, company.update. Used
when the operation is company.create and company.update.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

industry
Request-body parameter industry for operations: company.create, company.update. Used
when the operation is company.create and company.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

visibility
Note visibility on note.create (required there): public = visible to the whole
workspace, private = only the API key owner. Also an optional group.list query filter.
Example: public. Required for note.create.
Optional. The value is text.
Allowed values: public, private. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (provider JSON). Inbound
webhook events ( listen) emit normalized event data on output.

status
HTTP status.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON (people/companies/notes, PII, do not log bodies).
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
Allowed values: person.create (Person Create), person.get (Person Get), person.update
(Person Update), person.search (Person Search), company.create (Company Create),
company.get (Company Get), company.update (Company Update), group.list (Group List),
note.create (Note Create), customField.set (CustomField Set), trigger.listen (Listen
(Incoming)). Default is person.get.

API key
Stored as apiKey. Folk workspace API key. Sent as Authorization: Bearer. Do not put it
on the input. Paid-plan API access. Dashboard: https://app.folk.app. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

API version
Stored as apiVersion. Sent as X-API-Version. Official Folk date pin (default
2025-06-09). Invalid date to 400. Paths stay /v1/.
Optional. The value is text.
Allowed values: text. Default is 2025-06-09.

Timeout (seconds)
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
