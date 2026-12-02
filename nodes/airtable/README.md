Airtable

What this node is for

Airtable Web API via the engine (nodes/airtable/the operation list). Official Airtable Web API.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting api_key is sent as Authorization Bearer. The service address starts at https://api.airtable.com/v0. Legacy API keys retired, use PAT or OAuth access token. Official docs: https://airtable.com/developers/web/api/introduction. Secrets never appear on OUTPUT. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

The calls you can run

create
Create. Method POST. Path /{base_id}/{table_id}. The call requires base_id and table_id. Body fields: fields and typecast.

list
List. Method GET. Path /{base_id}/{table_id}. The call requires base_id and table_id. Query fields: maxRecords, offset, filterByFormula, view, pageSize, and sort.

get
Get. Method GET. Path /{base_id}/{table_id}/{record_id}. The call requires base_id, table_id, and record_id.

update
Update. Method PATCH. Path /{base_id}/{table_id}/{record_id}. The call requires base_id, table_id, and record_id. Body fields: fields and typecast.

upsert
Upsert. Method PATCH. Path /{base_id}/{table_id}. The call requires base_id and table_id. Body fields: performUpsert and records.

delete
Delete. Method DELETE. Path /{base_id}/{table_id}/{record_id}. The call requires base_id, table_id, and record_id.

listen
Listen (Incoming). This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. One Airtable official API call. Delivered as the input. Set operation plus the path/query/body fields that operation lists in the operation list. Do not put secrets on this port. Example: {"operation":"create"}.

operation
Which official HTTP verb to run. Overrides instance operation when non-blank. Accepted values: 'create', 'list', 'get', 'update', 'upsert', 'delete', 'listen'. listen (incoming webhook) is configured on the node via webhook_key (the webhook key) for inbound webhooks (does not use the input port). Example: 'create'.
Optional.
Allowed values: create, list, get, update, upsert, delete, or listen (Listen (Incoming)). Default is create.

base_id
Airtable base id path (app…). Required for every HTTP op. Example: appXXXXXXXXXXXXXX.
Optional. The form shows this when the operation is create, list, get, update, upsert, or delete.
Allowed values: any text. Leave it empty when you do not need it.

table_id
Table id or name path (tbl… or the table name). Required for every HTTP op. Example: tblXXXXXXXXXXXXXX.
Optional. The form shows this when the operation is create, list, get, update, upsert, or delete.
Allowed values: any text. Leave it empty when you do not need it.

fields
Airtable field name to value map for create and update (POST/PATCH record). Example: {"Name":"Ada","Status":"Active"}. Keep as the official write body; list-column filter is not this field.
Optional. The form shows this when the operation is create or update.
Allowed values: an object. Default is an empty object.

typecast
Coerce string values to the field type on create/update. Example: true.
Optional. The form shows this when the operation is create or update.
Allowed values: yes or no. Default is no.

maxRecords
Max records to return on list. Example: 100.
Optional. The form shows this when the operation is list.
Allowed values: a number. Default is 0.

offset
List pagination offset token from the previous response.
Optional. The form shows this when the operation is list.
Allowed values: any text. Leave it empty when you do not need it.

filterByFormula
Airtable formula filter for list. Example: {Status}='Active'.
Optional. The form shows this when the operation is list.
Allowed values: any text. Leave it empty when you do not need it.

view
View name or id for list. Example: Grid view.
Optional. The form shows this when the operation is list.
Allowed values: any text. Leave it empty when you do not need it.

record_id
Record id path (rec…) for get / update / delete. Example: recXXXXXXXXXXXXXX.
Optional. The form shows this when the operation is get, update, or delete.
Allowed values: any text. Leave it empty when you do not need it.

performUpsert
Upsert options for upsert. Official: {fieldsToMergeOn: ["Email"]}. Example: {"fieldsToMergeOn":["Email"]}.
Optional. The form shows this when the operation is upsert.
Allowed values: an object. Default is an empty object.

records
Record array for upsert: [{id?, fields}]. Used with performUpsert. Example: [{"fields":{"Email":"ada@example.com","Name":"Ada"}}].
Optional. The form shows this when the operation is upsert.
Allowed values: a list. Default is an empty list.

pageSize
List page size 1 to 100 (official pageSize query). Example: 50.
Optional. The form shows this when the operation is list.
Allowed values: a number. Default is 0.

sort
List sort: [{field, direction}]. direction asc, desc. Example: [{"field":"Name","direction":"asc"}].
Optional. The form shows this when the operation is list.
Allowed values: a list. Default is an empty list.

Output port: output

This port is required. You receive one object. Handler result object. Success: status='ok', http_status, data (parsed JSON). Example: {"status":"ok","http_status":200,"data":{}}. Inbound webhook events () emit normalized event data on output. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Present on HTTP 2xx.  Example: 'ok'.
Optional.
Allowed values: ok. Leave it empty when you do not need it.

http_status
Provider HTTP status code. Example: 200.
Optional.
Allowed values: a number. Default is 0.

data
Parsed JSON body from the official API, or the raw string when not JSON. Example: {}.
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Default official API call for this instance when input.operation is blank. Accepted values: create, list, get, update, upsert, delete, listen. Default: create. Selecting listen (incoming webhook) reveals webhook_key (the webhook key), does not use the input port, and The incoming webhook is delivered to this node. Example: create.
Required.
Allowed values: create, list, get, update, upsert, delete, or listen (Listen (Incoming)). Default is create.

Api Key
Provider credential for auth.type=bearer (configKey api_key). REQUIRED secret, StudioQuack secret binding only; never put this on INPUT. Never logged. Example: 'redacted-token'.
Required.
Allowed values: the secret value.

Base Id
Default Airtable base id (app…) when INPUT base_id is empty.
Optional. The form shows this when the operation is create, list, get, update, upsert, or delete.
Allowed values: any text. Leave it empty when you do not need it.

Table Id
Default table id or name when INPUT table_id is empty.
Optional. The form shows this when the operation is create, list, get, update, upsert, or delete.
Allowed values: any text. Leave it empty when you do not need it.

typecast
Coerce string values to the field type on create/update. Example: true.
Optional. The form shows this when the operation is create or update.
Allowed values: yes or no. Leave it empty when you do not need it.

fields
Airtable field name to value map for create and update (POST/PATCH record). Example: {"Name":"Ada","Status":"Active"}. Keep as the official write body; list-column filter is not this field.
Optional. The form shows this when the operation is create or update.
Allowed values: an object. Leave it empty when you do not need it.

maxRecords
Max records to return on list. Example: 100.
Optional. The form shows this when the operation is list.
Allowed values: a number. Leave it empty when you do not need it.

sort
List sort: [{field, direction}]. direction asc, desc. Example: [{"field":"Name","direction":"asc"}].
Optional. The form shows this when the operation is list.
Allowed values: a list. Leave it empty when you do not need it.

offset
List pagination offset token from the previous response.
Optional. The form shows this when the operation is list.
Allowed values: any text. Leave it empty when you do not need it.

filterByFormula
Airtable formula filter for list. Example: {Status}='Active'.
Optional. The form shows this when the operation is list.
Allowed values: any text. Leave it empty when you do not need it.

pageSize
List page size 1 to 100 (official pageSize query). Example: 50.
Optional. The form shows this when the operation is list.
Allowed values: a number. Leave it empty when you do not need it.

view
View name or id for list. Example: Grid view.
Optional. The form shows this when the operation is list.
Allowed values: any text. Leave it empty when you do not need it.

Record ID
Record id path (rec…) for get / update / delete. Example: recXXXXXXXXXXXXXX.
Optional. The form shows this when the operation is get, update, or delete.
Allowed values: any text. Leave it empty when you do not need it.

records
Record array for upsert: [{id?, fields}]. Used with performUpsert. Example: [{"fields":{"Email":"ada@example.com","Name":"Ada"}}].
Optional. The form shows this when the operation is upsert.
Allowed values: a list. Leave it empty when you do not need it.

performUpsert
Upsert options for upsert. Official: {fieldsToMergeOn: ["Email"]}. Example: {"fieldsToMergeOn":["Email"]}.
Optional. The form shows this when the operation is upsert.
Allowed values: an object. Leave it empty when you do not need it.

Timeout (seconds)
Connect+read timeout for the official HTTPS call. Positive integer. Blank/0/negative to 25. Example: 25.
Optional.
Allowed values: a number. Default is 25.

Webhook Key
Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional. The form shows this when the operation is listen.
Allowed values: a webhook key for this node. Leave it empty when you do not need it.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
