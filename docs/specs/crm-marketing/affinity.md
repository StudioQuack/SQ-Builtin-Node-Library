AFFINITY

What this node is for

Official Affinity API at https://api.affinity.co. Reads/search use v2
(X-Affinity-Api-Version 2026-07-15). Person/organization CRUD and list-entry
create/delete use v1 paths because v2 is not at write parity.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the Api Key on the Authorization header, with the prefix Bearer.

Calls go to https://api.affinity.co.

Every call also sends X-Affinity-Api-Version from the Api Version setting.

Timeout Seconds limits how long the node waits. A blank or non-positive value uses 25
seconds.

Send one object on the input with the fields that operation needs. Leave out fields you
are not using. Do not put secrets on the input.

A successful call returns status, http_status, and data. status is ok. http_status is
the vendor status code. data is the vendor body. JSON is parsed into an object. Any
other body is returned as text.

Operations

person.create
Create a person (first_name, last_name, emails). The node calls POST
https://api.affinity.co/persons. Required: first_name and last_name. The body also
includes emails and organization_ids when those values are set. The body is JSON.

person.get
One person; pass fieldIds and fieldTypes for field data. The node calls GET
https://api.affinity.co/v2/persons/{personId}. Text in braces is filled from the setting
or the input field with that name. Required: personId. The query string includes
fieldIds and fieldTypes.

person.list
Page persons (cursor, limit 1, 100). The node calls GET
https://api.affinity.co/v2/persons. The query string includes cursor, limit, ids,
fieldIds, and fieldTypes.

person.update
Partial update. The node calls PUT https://api.affinity.co/persons/{personId}. Text in
braces is filled from the setting or the input field with that name. Required: personId.
The body also includes first_name, last_name, emails, and organization_ids when those
values are set. The body is JSON.

person.delete
Delete person. The node calls DELETE https://api.affinity.co/persons/{personId}. Text in
braces is filled from the setting or the input field with that name. Required: personId.

organization.create
Create an organization. The node calls POST https://api.affinity.co/organizations.
Required: name. The body also includes domain and person_ids when those values are set.
The body is JSON.

organization.get
v2 companies = organizations. The node calls GET
https://api.affinity.co/v2/companies/{organizationId}. Text in braces is filled from the
setting or the input field with that name. Required: organizationId. The query string
includes fieldIds and fieldTypes.

organization.list
Page companies. The node calls GET https://api.affinity.co/v2/companies. The query
string includes cursor, limit, fieldIds, and fieldTypes.

organization.update
Update organization. The node calls PUT
https://api.affinity.co/organizations/{organizationId}. Text in braces is filled from
the setting or the input field with that name. Required: organizationId. The body also
includes name, domain, and person_ids when those values are set. The body is JSON.

organization.delete
Delete organization. The node calls DELETE
https://api.affinity.co/organizations/{organizationId}. Text in braces is filled from
the setting or the input field with that name. Required: organizationId.

list.get
One list. The node calls GET https://api.affinity.co/v2/lists/{listId}. Text in braces
is filled from the setting or the input field with that name. Required: listId.

list.list
All lists the key can see. The node calls GET https://api.affinity.co/v2/lists. The
query string includes cursor and limit.

listEntry.create
Add a person/org/opp to a list. The node calls POST
https://api.affinity.co/lists/{listId}/list-entries. Text in braces is filled from the
setting or the input field with that name. Required: listId. The body also includes
entity_id when those values are set. The body is JSON.

listEntry.get
One list entry + fields. The node calls GET
https://api.affinity.co/v2/lists/{listId}/list-entries/{listEntryId}. Text in braces is
filled from the setting or the input field with that name. Required: listId and
listEntryId. The query string includes fieldIds.

listEntry.list
Page entries; use fieldIds for values. The node calls GET
https://api.affinity.co/v2/lists/{listId}/list-entries. Text in braces is filled from
the setting or the input field with that name. Required: listId. The query string
includes cursor, limit, and fieldIds.

listEntry.delete
Remove from list. The node calls DELETE
https://api.affinity.co/lists/{listId}/list-entries/{listEntryId}. Text in braces is
filled from the setting or the input field with that name. Required: listId and
listEntryId.

Input port: input

This port is required. Send one object.
Per-operation fields. Do not put secrets here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: person.create, person.get, person.list, person.update, person.delete,
organization.create, organization.get, organization.list, organization.update,
organization.delete, list.get, list.list, listEntry.create, listEntry.get,
listEntry.list, listEntry.delete. Default is person.create.

first_name
Person first name for person.create/update. Example: Ada. Required for person.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

last_name
Person last name for person.create/update. Example: Lovelace. Required for
person.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

emails
Email strings for person.create/update. JSON array. Example: ["ada@example.com"]. Used
when the operation is person.create and person.update.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

organization_ids
Organization ids to attach on person.create/update. JSON array of integers. Used when
the operation is person.create and person.update.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

personId
Affinity person id. Person id. Required for person.get, person.update, and
person.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

fieldIds
Without fieldIds, v2 returns no field data. Used when the operation is person.get,
person.list, organization.get, organization.list, listEntry.get, and listEntry.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

fieldTypes
Per-operation field fieldTypes. Never put secrets here. Used when the operation is
person.get, person.list, organization.get, and organization.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

cursor
Per-operation field cursor. Never put secrets here. Used when the operation is
person.list, organization.list, list.list, and listEntry.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

limit
Per-operation field limit. Never put secrets here. Used when the operation is
person.list, organization.list, list.list, and listEntry.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

ids
Per-operation field ids. Never put secrets here. Used when the operation is person.list.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

name
Organization name for organization.create/update. Example: Analytical Engines. Required
for organization.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

person_ids
Person ids to attach on organization.create/update. JSON array of integers. Used when
the operation is organization.create and organization.update.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

organizationId
Organization and v2 company id. Org id. Company id on v2. Required for organization.get,
organization.update, and organization.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

listId
List id. List. Required for list.get, listEntry.create, listEntry.get, listEntry.list,
and listEntry.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

entity_id
Person, organization, or opportunity id for listEntry.create. Used when the operation is
listEntry.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

listEntryId
List-entry id. Required for listEntry.get and listEntry.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

domain
Organization domain for organization.create/update. Example: example.com. Used when the
operation is organization.create and organization.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (provider JSON).

status
HTTP status.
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
Default operation when input.operation is blank.
Required. The value is one of the listed choices.
Allowed values: person.create, person.get, person.list, person.update, person.delete,
organization.create, organization.get, organization.list, organization.update,
organization.delete, list.get, list.list, listEntry.create, listEntry.get,
listEntry.list, listEntry.delete. Default is person.list.

Api Version
Stored as api_version. Documented X-Affinity-Api-Version for v2 (current stable
2026-07-15). Sent as extraHeaders {api_version} on every request. Override per instance
or per INPUT. https://developer.affinity.co/pages/external-api-v2/versioning.
Optional. The value is text.
Allowed values: text. Default is 2026-07-15.

Api Key
Stored as api_key. Affinity API key (Settings to Manage Apps). Authorization: Bearer. v1
also accepts Basic empty-user. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Timeout Seconds
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 25.
Optional. The value is a number.
Allowed values: a number. Default is 25.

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
