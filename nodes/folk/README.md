FOLK

What this node is for
This node uses the official Folk External API REST v1 at https://api.folk.app (OpenAPI
2025-06-09). NOT GraphQL. Folk External API REST v1 . people, companies, notes.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is https://api.folk.app.
The node sends API key in the Authorization header, after Bearer. Every call also sends
X-API-Version set to {apiVersion}. A successful call returns status ok, the HTTP status, and the
provider body in data. Listen or trigger operations wait for an incoming event instead of
calling out.

Operations

person.create
Person Create. The node sends POST /v1/people. No extra field is required.

person.get
Person Get. The node sends GET /v1/people/personId. Required: personId.

person.update
Person Update. The node sends PATCH /v1/people/personId. Required: personId.

person.search
Person Search. The node sends GET /v1/people. No extra field is required.

company.create
Company Create. The node sends POST /v1/companies. Required: name.

company.get
Company Get. The node sends GET /v1/companies/companyId. Required: companyId.

company.update
Company Update. The node sends PATCH /v1/companies/companyId. Required: companyId.

group.list
Group List. The node sends GET /v1/groups. No extra field is required.

note.create
Note Create. The node sends POST /v1/notes. Required: content, entityId, visibility.

customField.set
CustomField Set. The node sends PATCH /v1/entityCollection/entityId. Required: entityCollection,
entityId, customFieldValues.

trigger.listen
Listen (Incoming). This waits for an incoming event and does not call out.

Input port: input
This port is required. Send one object.

operation
Overrides config operation when non-blank. Accepted values: 'person.create', 'person.get',
'person.update', 'person.search', 'company.create', 'company.get', 'company.update',
'group.list', 'note.create', 'customField.set', 'trigger.listen'.
Optional. Text.
Allowed values: person.create (Person Create), person.get (Person Get), person.update (Person
Update), person.search (Person Search), company.create (Company Create), company.get (Company
Get), company.update (Company Update), group.list (Group List), note.create (Note Create),
customField.set (CustomField Set), trigger.listen (Listen (Incoming)).

personId
Folk person id (per_…) for person.get / person.update. Example: per_01HZX. Required for
person.get, person.update.
Optional. Text.

companyId
Folk company id (com_…) for company.get / company.update. Required for company.get,
company.update.
Optional. Text.

entityCollection
customField.set path collection. Accepted values: 'people' or 'companies'. Required for
customField.set.
Optional. Text.

entityId
Target entity id: the person/company/object the note is linked to on note.create (sent as
entity.id), or the record patched by customField.set. Example: per_55175efrom 81 to 9afrom 52 to
4acfrom 3 to 930e-82792c23499b. Required for note.create, customField.set.
Optional. Text.

firstName
Given name for person.create / person.update. Max 500. Used by person.create, person.update.
Optional. Text.

lastName
Family name for person.create / person.update. Max 500. Used by person.create, person.update.
Optional. Text.

fullName
Combined name. Max 1000. Used by person.create, person.update.
Optional. Text.

emails
Email strings; first is primary. PII . minimize. Used by person.create, person.update,
company.create, company.update.
Optional. A list.

name
Company name for company.create (required) / company.update. Required for company.create.
Optional. Text.

content
note.create markdown/plain content. Official Folk content (the note text). Required with
entityId. Required for note.create.
Optional. Text.

customFieldValues
Per-group custom values (Folk schema). Required for customField.set. Required for
customField.set.
Optional. An object.

cursor
Pagination cursor for person.search / group.list. Used by person.search, group.list.
Optional. Text.

limit
Page size. Honor provider max. Used by person.search.
Optional. A number.

groups
[{ "id": "grp_…" }] on create/update. Max 100. Used by person.create, person.update,
company.create, company.update.
Optional. A list.

phones
Sent with the call as phones. Used by person.create, person.update, company.create,
company.update.
Optional. An object.

jobTitle
Sent with the call as jobTitle. Used by person.create, person.update.
Optional. Text.

companies
Sent with the call as companies. Used by person.create, person.update.
Optional. A list.

description
Sent with the call as description. Used by person.create, person.update, company.create,
company.update.
Optional. Text.

combinator
Sent with the call as combinator. Used by person.search.
Optional. Text.

urls
Sent with the call as urls. Used by company.create, company.update.
Optional. A list.

addresses
Sent with the call as addresses. Used by company.create, company.update.
Optional. A list.

industry
Sent with the call as industry. Used by company.create, company.update.
Optional. Text.

visibility
Note visibility on note.create (required there): public = visible to the whole workspace,
private = only the API key owner. Also an optional group.list query filter. Accepted values:
public, private. Example: public. Required for note.create.
Optional. Text.

Output port: output
This port is required. You receive one object.

status
Exact 'ok' on HTTP 2xx.
Optional. Text.

http_status
Upstream status code.
Optional. A number.

data
Provider JSON (people/companies/notes . PII, do not log bodies).
Optional. An object.

Settings

Operation
Default operation when input.operation is blank. Accepted values: person.create, person.get,
person.update, person.search, company.create, company.get, company.update, group.list,
note.create, customField.set, trigger.listen.
Required. A choice.
Allowed values: person.create (Person Create), person.get (Person Get), person.update (Person
Update), person.search (Person Search), company.create (Company Create), company.get (Company
Get), company.update (Company Update), group.list (Group List), note.create (Note Create),
customField.set (CustomField Set), trigger.listen (Listen (Incoming)).

API key
Folk workspace API key (StudioQuack secret). Sent as Authorization: Bearer. Never log or place
on INPUT. Paid-plan API access. Dashboard: https://app.folk.app Store this as a secret. Do not
send it on the input.
Required. A secret.

API version
Sent as X-API-Version. Official Folk date pin (default 2025-06-09). Invalid date becomes 400.
Paths stay /v1/…
Optional. Text.

Timeout (seconds)
Per-request HTTP timeout. Positive number; 0 or less becomes 25. Keep below the engine invoke
budget.
Optional. A number.
Default: 25.

Webhook Key
Identifies the incoming address for this node so an outside service can deliver events here. Use
it with a listen or trigger operation. Do not send this value on the input.
Optional. A webhook binding.
Shown when the operation is trigger.listen.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
