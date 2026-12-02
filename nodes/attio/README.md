Attio

What this node is for

Attio, CRM records, lists, tasks (REST v2). Official Attio REST API v2 (OpenAPI 2.0.0) at https://api.attio.com. Bearer workspace token (single-workspace API key).

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting api_key is sent as Authorization Bearer. The service address starts at https://api.attio.com. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

The calls you can run

record.create
Record Create. Method POST. Path /v2/objects/{object}/records. The call requires object and data. Body fields: data and values. The body is sent as application/json.

record.get
Record Get. Method GET. Path /v2/objects/{object}/records/{record_id}. The call requires object and record_id.

record.update
Record Update. Method PATCH. Path /v2/objects/{object}/records/{record_id}. The call requires object and record_id. Body fields: data and values. The body is sent as application/json.

record.search
Record Search. Method POST. Path /v2/objects/{object}/records/query. The call requires object. Body fields: filter, sorts, limit, and offset. The body is sent as application/json.

record.delete
Record Delete. Method DELETE. Path /v2/objects/{object}/records/{record_id}. The call requires object and record_id.

person.upsert
Person Upsert. Method PUT. Path /v2/objects/people/records. The call requires data. Query fields: matching_attribute. Body fields: data, email, and name. The body is sent as application/json.

company.upsert
Company Upsert. Method PUT. Path /v2/objects/companies/records. The call requires data. Query fields: matching_attribute. Body fields: data, name, and domains. The body is sent as application/json.

list.create
List Create. Method POST. Path /v2/lists. The call requires data. Body fields: data, name, parent_object, and api_slug. The body is sent as application/json.

list.entry.create
List Entry Create. Method POST. Path /v2/lists/{list}/entries. The call requires list. Body fields: data, parent_record_id, parent_object, and entry_values. The body is sent as application/json.

list.entry.update
List Entry Update. Method PATCH. Path /v2/lists/{list}/entries/{entry_id}. The call requires list and entry_id. Body fields: data, parent_record_id, parent_object, and entry_values. The body is sent as application/json.

list.entry.delete
List Entry Delete. Method DELETE. Path /v2/lists/{list}/entries/{entry_id}. The call requires list and entry_id.

list.entry.search
List Entry Search. Method POST. Path /v2/lists/{list}/entries/query. The call requires list. Body fields: filter, sorts, limit, and offset. The body is sent as application/json.

attribute.create
Attribute Create. Method POST. Path /v2/objects/{object}/attributes. The call requires object. Body fields: data, title, api_slug, and type. The body is sent as application/json.

attribute.archive
Attribute Archive. Method POST. Path /v2/objects/{object}/attributes/{attribute_id}/archive. The call requires object and attribute_id.

selectOption.create
SelectOption Create. Method POST. Path /v2/objects/{object}/attributes/{attribute_id}/options. The call requires object and attribute_id. Body fields: data and title. The body is sent as application/json.

task.create
Task Create. Method POST. Path /v2/tasks. The call requires data. Body fields: data, content, format, deadline_at, is_completed, and assignees. The body is sent as application/json.

task.update
Task Update. Method PATCH. Path /v2/tasks/{task_id}. The call requires task_id. Body fields: data, content, format, deadline_at, is_completed, and assignees. The body is sent as application/json.

trigger.listen
Listen (Incoming). This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here. Set operation to override config.

operation
When this is not empty, it overrides the setting. Accepted catalog verb. trigger.listen (incoming webhook) is configured on the node via webhook_key (the webhook key) for inbound webhooks (does not use the input port).
Optional.
Allowed values: record.create (Record Create), record.get (Record Get), record.update (Record Update), record.search (Record Search), record.delete (Record Delete), person.upsert (Person Upsert), company.upsert (Company Upsert), list.create (List Create), list.entry.create (List Entry Create), list.entry.update (List Entry Update), list.entry.delete (List Entry Delete), list.entry.search (List Entry Search), attribute.create (Attribute Create), attribute.archive (Attribute Archive), selectOption.create (SelectOption Create), task.create (Task Create), task.update (Task Update), or trigger.listen (Listen (Incoming)). Default is record.create.

object
Object slug or id for record., attribute., selectOption.create.  Example: people.
Optional.
Allowed values: people, companies, deals, or a custom slug. Leave it empty when you do not need it.

data
Attio data envelope escape hatch. Purpose fields merge into data / data.values via mapped fields and win on conflict. Custom attributes stay in values or here. Example: {"values":{"job_title":["Engineer"]}}.
Optional.
Allowed values: an object. Default is an empty object.

values
Record attribute map for record.create/update. Nested as data.values. Keys are attribute slugs. On person/company upsert use email/name/domains (or the data escape hatch), values is not sent on those ops. Example: {"email_addresses":["ada@example.com"]}.
Optional.
Allowed values: an object. Default is an empty object.

email
Person email on person.upsert. Nested as data.values.email_addresses[0] (Attio accepts a string). Example: ada@example.com.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

name
Person/company name (data.values.name) on person.upsert / company.upsert, or list name (data.name) on list.create. Example: Ada Lovelace.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

domains
Company domains on company.upsert. Nested as data.values.domains. Example: ["example.com"].
Optional.
Allowed values: a list. Default is an empty list.

parent_object
List parent object slug on list.create and list.entry.create/update. Nested as data.parent_object.  Example: people.
Optional.
Allowed values: people, companies, or deals. Leave it empty when you do not need it.

api_slug
API slug on list.create or attribute.create. Nested as data.api_slug. Example: hot_leads.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

parent_record_id
Parent record UUID on list.entry.create/update. Nested as data.parent_record_id. Example: 0f8c3e2a-….
Optional.
Allowed values: any text. Leave it empty when you do not need it.

entry_values
List-entry attribute values on list.entry.create/update. Nested as data.entry_values. Example: {"stage":["Qualified"]}.
Optional.
Allowed values: an object. Default is an empty object.

title
Attribute or select-option title on attribute.create / selectOption.create. Nested as data.title. Example: Industry.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

type
Attribute type on attribute.create. Nested as data.type.  Example: text.
Optional.
Allowed values: text, number, date, timestamp, checkbox, email-address, domain, or select. Leave it empty when you do not need it.

content
Task text on task.create/update (max 2000). Nested as data.content. Example: Follow up Monday.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

format
Task content format on task.create/update.  Nested as data.format. Example: plaintext.
Optional.
Allowed values: plaintext or markdown. Leave it empty when you do not need it.

deadline_at
Task deadline ISO-8601 on task.create/update. Nested as data.deadline_at. Example: 2026-12-01T17:00:00.000Z.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

is_completed
Task completed flag on task.create/update. Nested as data.is_completed. Example: false.
Optional.
Allowed values: yes or no. Default is no.

assignees
Task actor array on task.create/update. Nested as data.assignees. Example: [{"referenced_actor_type":"workspace-member","referenced_actor_id":"…"}].
Optional.
Allowed values: a list. Default is an empty list.

record_id
Record UUID for record.get/update/delete. Example: 0f8c3e2a-….
Optional.
Allowed values: any text. Leave it empty when you do not need it.

filter
Attio filter object for record.search and list.entry.search. Example: {"email_addresses":{"email_address":{"eq":"ada@example.com"}}}.
Optional.
Allowed values: an object. Default is an empty object.

sorts
Sort array for record.search / list.entry.search. Example: [{"attribute":"created_at","direction":"desc"}].
Optional.
Allowed values: a list. Default is an empty list.

limit
Page size for record.search / list.entry.search. Positive integer, Attio caps apply. Example: 50.
Optional.
Allowed values: a number. Default is 0.

offset
Offset for record.search / list.entry.search. Example: 0.
Optional.
Allowed values: a number. Default is 0.

matching_attribute
Unique attribute slug used as the upsert match query on person.upsert / company.upsert.  Example: email_addresses.
Optional.
Allowed values: email_addresses or domains. Leave it empty when you do not need it.

list
List id or slug for list.entry.. Example: hot_leads.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

entry_id
List entry UUID for list.entry.update/delete. Example: 0f8c3e2a-….
Optional.
Allowed values: any text. Leave it empty when you do not need it.

attribute_id
Attribute id or slug for attribute.archive and selectOption.create. Example: industry.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

task_id
Task UUID for task.update. Allowed body fields: deadline_at, is_completed, linked_records, assignees, content, format.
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
Default operation when input.operation is blank. Accepted values: record.create, record.get, record.update, record.search, record.delete, person.upsert, company.upsert, list.create, list.entry.create, list.entry.update, list.entry.delete, list.entry.search, attribute.create, attribute.archive, selectOption.create, task.create, task.update, trigger.listen. Selecting trigger.listen (incoming webhook) reveals webhook_key (the webhook key), does not use the input port, and The incoming webhook is delivered to this node.
Required.
Allowed values: record.create (Record Create), record.get (Record Get), record.update (Record Update), record.search (Record Search), record.delete (Record Delete), person.upsert (Person Upsert), company.upsert (Company Upsert), list.create (List Create), list.entry.create (List Entry Create), list.entry.update (List Entry Update), list.entry.delete (List Entry Delete), list.entry.search (List Entry Search), attribute.create (Attribute Create), attribute.archive (Attribute Archive), selectOption.create (SelectOption Create), task.create (Task Create), task.update (Task Update), or trigger.listen (Listen (Incoming)). Default is record.create.

Api Key
Workspace API token (developer settings) or OAuth access token. Authorization: Bearer. Admin API keys are 64 characters, partial copy causes HTTP 401. Never log.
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
