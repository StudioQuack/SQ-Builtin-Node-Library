Affinity

What this node is for

Affinity, relationship CRM (API v2 2026-07-15 + v1 writes). Official Affinity API at https://api.affinity.co. Reads/search use v2 (X-Affinity-Api-Version 2026-07-15).

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting api_key is sent as Authorization Bearer. The service address starts at https://api.affinity.co. Every call also sends X-Affinity-Api-Version set to {api_version}. Person/organization CRUD and list-entry create/delete use v1 paths because v2 is not at write parity. Bearer api_key (v1 also accepts Bearer). Relationship data is sensitive, minimize fieldIds. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

The calls you can run

person.create
Person.create. Method POST. Path /persons. The call requires first_name and last_name. Body fields: first_name, last_name, emails, and organization_ids. The body is sent as application/json.

person.get
Person.get. Method GET. Path /v2/persons/{personId}. The call requires personId. Query fields: fieldIds and fieldTypes.

person.list
Person.list. Method GET. Path /v2/persons. Query fields: cursor, limit, ids, fieldIds, and fieldTypes.

person.update
Person.update. Method PUT. Path /persons/{personId}. The call requires personId. Body fields: first_name, last_name, emails, and organization_ids. The body is sent as application/json.

person.delete
Person.delete. Method DELETE. Path /persons/{personId}. The call requires personId.

organization.create
Organization.create. Method POST. Path /organizations. The call requires name. Body fields: name, domain, and person_ids. The body is sent as application/json.

organization.get
Organization.get. Method GET. Path /v2/companies/{organizationId}. The call requires organizationId. Query fields: fieldIds and fieldTypes.

organization.list
Organization.list. Method GET. Path /v2/companies. Query fields: cursor, limit, fieldIds, and fieldTypes.

organization.update
Organization.update. Method PUT. Path /organizations/{organizationId}. The call requires organizationId. Body fields: name, domain, and person_ids. The body is sent as application/json.

organization.delete
Organization.delete. Method DELETE. Path /organizations/{organizationId}. The call requires organizationId.

list.get
List.get. Method GET. Path /v2/lists/{listId}. The call requires listId.

list.list
List.list. Method GET. Path /v2/lists. Query fields: cursor and limit.

listEntry.create
Listentry.create. Method POST. Path /lists/{listId}/list-entries. The call requires listId. Body fields: entity_id. The body is sent as application/json.

listEntry.get
Listentry.get. Method GET. Path /v2/lists/{listId}/list-entries/{listEntryId}. The call requires listId and listEntryId. Query fields: fieldIds.

listEntry.list
Listentry.list. Method GET. Path /v2/lists/{listId}/list-entries. The call requires listId. Query fields: cursor, limit, and fieldIds.

listEntry.delete
Listentry.delete. Method DELETE. Path /lists/{listId}/list-entries/{listEntryId}. The call requires listId and listEntryId.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here. Set operation to override config.

operation
When this is not empty, it overrides the setting. Accepted catalog verb.
Optional.
Allowed values: person.create, person.get, person.list, person.update, person.delete, organization.create, organization.get, organization.list, organization.update, organization.delete, list.get, list.list, listEntry.create, listEntry.get, listEntry.list, or listEntry.delete. Default is person.create.

first_name
Person first name for person.create/update. Example: Ada.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

last_name
Person last name for person.create/update. Example: Lovelace.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

emails
Email strings for person.create/update. JSON array. Example: ["ada@example.com"].
Optional.
Allowed values: a list. Default is an empty list.

organization_ids
Organization ids to attach on person.create/update. JSON array of integers.
Optional.
Allowed values: a list. Default is an empty list.

personId
Affinity person id.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

fieldIds
Without fieldIds, v2 returns no field data.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

fieldTypes
Per-operation field fieldTypes. Omit when unused. Never put secrets here.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

cursor
Per-operation field cursor. Omit when unused. Never put secrets here.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

limit
Per-operation field limit. Omit when unused. Never put secrets here.
Optional.
Allowed values: a number. Default is 0.

ids
Per-operation field ids. Omit when unused. Never put secrets here.
Optional.
Allowed values: a list. Default is an empty list.

name
Organization name for organization.create/update. Example: Analytical Engines.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

person_ids
Person ids to attach on organization.create/update. JSON array of integers.
Optional.
Allowed values: a list. Default is an empty list.

organizationId
Organization / v2 company id.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

listId
List id.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

entity_id
Person, organization, or opportunity id for listEntry.create.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

listEntryId
List-entry id.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

domain
Organization domain for organization.create/update. Example: example.com.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (provider JSON). A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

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
Default operation when input.operation is blank. Accepted values: person.create, person.get, person.list, person.update, person.delete, organization.create, organization.get, organization.list, organization.update, organization.delete, list.get, list.list, listEntry.create, listEntry.get, listEntry.list, listEntry.delete.
Required.
Allowed values: person.create, person.get, person.list, person.update, person.delete, organization.create, organization.get, organization.list, organization.update, organization.delete, list.get, list.list, listEntry.create, listEntry.get, listEntry.list, or listEntry.delete. Default is person.list.

Api Version
Documented X-Affinity-Api-Version for v2 (current stable 2026-07-15). Sent as extra headers {api_version} on every request. Override per instance or per INPUT. https://developer.affinity.co/pages/external-api-v2/versioning
Optional.
Allowed values: any text. Default is 2026-07-15.

Api Key
Affinity API key (Settings to Manage Apps). Authorization: Bearer. v1 also accepts Basic empty-user. Never log.
Required.
Allowed values: the secret value.

Timeout Seconds
Per-request HTTP timeout. Positive number; <=0 to 25. Keep below the daemon invoke budget.
Optional.
Allowed values: a number. Default is 25.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
