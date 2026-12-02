MILVUS

What this node is for

Use Milvus for / Zilliz REST v2. POST /v2/vectordb/collections/create and
/v2/vectordb/entities/{insert,search,query,delete}.

How it works

Customer owns the cluster. Never log token or vectors. The node sends token on the Authorization
header, using the prefix Bearer. Calls go to http://localhost:19530. Choose the operation in
settings, or send operation on the input to override it for one run. Fill the fields that
operation needs. Secrets stay in settings. Do not put them on the input.

Operations

collection.create
The call is POST /v2/vectordb/collections/create. Required on this operation: collectionName.
Body fields: collectionName, dimension, metricType, schema, indexParams.

collection.insert
The call is POST /v2/vectordb/entities/insert. Required on this operation: collectionName, data.
Body fields: collectionName, data, dbName, partitionName.

collection.search
The call is POST /v2/vectordb/entities/search. Required on this operation: collectionName, data.
Body fields: collectionName, data, annsField, filter, limit, outputFields, searchParams, dbName.

collection.query
The call is POST /v2/vectordb/entities/query. Required on this operation: collectionName,
filter. Body fields: collectionName, filter, outputFields, limit, offset, dbName.

collection.delete
The call is POST /v2/vectordb/entities/delete. Required on this operation: collectionName,
filter. Body fields: collectionName, filter, dbName.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put token here. Example:
{"operation":"collection.search","collectionName":"demo","data":[[0.1,0.2]],"annsField":"vector","limit":5}.

operation
Overrides settings operation when non-blank. Accepted values: collection.create or
collection.insert or collection.search or collection.query or collection.delete. trigger.listen
is ingress (BPMN message event), not HTTP. Do not put token here. Example: 'collection.search'.
Optional. Text. The stored default is collection.create.
Allowed values: collection.

collectionName
Collection name for every op. Example: movies.
Optional. Text.
Allowed values: text, as described above.

data
Entities to insert, or query vectors for search. Insert: [{id, vector, …}]. Search:
[[0.1,0.2,…]].
Optional. A list.
Allowed values: a list, as described above.

filter
Boolean expression for search / query / delete. Example: id in [1,2,3].
Optional. Text.
Allowed values: text, as described above.

dimension
collection.create vector dimension when using quick setup. Example: 768.
Optional. A number.
Allowed values: a number, as described above.

metricType
collection.create metric. Accepted values: L2 or IP or COSINE.
Optional. Text.
Allowed values: L2 or IP or COSINE.

schema
collection.create full schema object when not using dimension shortcut.
Optional. An object.
Allowed values: an object, as described above.

indexParams
collection.create index params list.
Optional. A list.
Allowed values: a list, as described above.

annsField
search vector field name. Example: vector.
Optional. Text.
Allowed values: text, as described above.

limit
search / query max results. Example: 10.
Optional. A number.
Allowed values: a number, as described above.

outputFields
Fields to return. Example: ["id","title"].
Optional. A list.
Allowed values: a list, as described above.

dbName
Optional database name.
Optional. Text.
Allowed values: text, as described above.

partitionName
Optional partition for insert.
Optional. Text.
Allowed values: text, as described above.

searchParams
search extra params object. Example: {"metricType":"COSINE"}.
Optional. An object.
Allowed values: an object, as described above.

offset
query offset. Example: 0.
Optional. A number.
Allowed values: a number, as described above.

Output port: output

You receive one object on this port. Success: status=ok, http_status, data (provider JSON). A
failed call raises an error the workflow can catch on an error boundary.

status
Exact 'ok' on HTTP 2xx.
Optional. Text.
Allowed values: text, as described above.

http_status
Upstream status code.
Optional. A number.
Allowed values: a number, as described above.

data
Provider JSON. Never includes secrets.
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. Default operation when input.operation is blank. Accepted values:
collection.create or collection.insert or collection.search or collection.query or
collection.delete.
Required. A choice. The stored default is collection.search.
Allowed values: collection.create, collection.insert, collection.search, collection.query,
collection.delete.

Token
The stored name is token. Milvus REST token. Sent as Authorization: Bearer. Official
username:password (e.g. root:Milvus) or Zilliz API key. Never on input.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Timeout (seconds)
The stored name is timeout_seconds. Per-request HTTP timeout. Positive number; <=0 becomes 25.
Keep below the daemon invoke budget.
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
