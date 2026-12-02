PINECONE

What this node is for

This node is for Pinecone. Pinecone, indexes and vectors (REST 2026-04).
Official Pinecone REST 2026-04.
Control plane https://api.pinecone.io (index.list/create/delete).
Data-plane vector operations use https://{host} (index host from describe_index).
Auth: Api-Key from secret api_key.
Every request sends X-Pinecone-Api-Version: 2026-04.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting api_key is sent on the Api-Key header.
The base address is https://api.pinecone.io.
Every request also sends X-Pinecone-Api-Version set to 2026-04.

Operations

index.list
GET https://api.pinecone.io/indexes
Required fields: none.

index.create
POST https://api.pinecone.io/indexes
Required fields: name, spec.
Body fields: name, dimension, metric, spec, vector_type, deletion_protection, tags.

index.delete
DELETE https://api.pinecone.io/indexes/{name}
Required fields: name.

vector.upsert
POST https://{host}/vectors/upsert
Required fields: vectors.
Body fields: vectors, namespace.
This operation uses its own base address, shown above.

vector.query
POST https://{host}/query
Required fields: none.
Body fields: vector, id, topK, namespace, filter, includeValues, includeMetadata, sparseVector.
This operation uses its own base address, shown above.

vector.fetch
GET https://{host}/vectors/fetch
Required fields: ids.
Query fields: ids, namespace.
This operation uses its own base address, shown above.

vector.delete
POST https://{host}/vectors/delete
Required fields: none.
Body fields: ids, deleteAll, namespace, filter.
This operation uses its own base address, shown above.

vector.update
POST https://{host}/vectors/update
Required fields: id.
Body fields: id, values, setMetadata, namespace, sparseValues.
This operation uses its own base address, shown above.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.
Do not put api_key here.

operation
Optional. Text. Overrides config operation when non-blank. Do not put api_key here. Example: 'index.list'.
Allowed values:
index.list
index.create
index.delete
vector.upsert
vector.query
vector.fetch
vector.delete
vector.update

name
Optional. Text. Index name for index.create and index.delete. Path {name} on delete.
Allowed values: text. Leave it empty to omit it.
Required when the operation is index.create or index.delete.

host
Optional. Text. Index data-plane host for vector operations (from describe_index.host, no scheme). Example: my-index-abc.svc.aped-4627-b74a.pinecone.io. Required on vector operations when config host is empty.
Allowed values: text. Leave it empty to omit it.

dimension
Optional. A number. Dense vector dimension for index.create. Official CreateIndexRequest: required when vector_type is dense (default); omit for sparse. Range 1-20000.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on index.create as body.

metric
Optional. Text. Similarity metric for index.create. Dense defaults to cosine. Sparse requires dotproduct.
Allowed values: cosine, euclidean, or dotproduct.
Also sent on index.create as body.

spec
Optional. An object. Official spec object. Required. Docs: https://docs.pinecone.io/reference/api/2026-04/control-plane/create_index.
Allowed values: ly one of serverless.{cloud,region}, pod, or byoc.
Stored default: an empty object.
Required when the operation is index.create.

vector_type
Optional. Text. index.create vector_type. Default dense. Sparse: omit dimension; metric must be dotproduct.
Allowed values: dense or sparse.
Also sent on index.create as body.

vectors
Optional. A list. vector.upsert records: {id, values, metadata?}[]. Official max 1000 records or 2 MB per request. Do not log values.
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Required when the operation is vector.upsert.

vector
Optional. A list. Query embedding number[] for vector.query (or use id).
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Also sent on vector.query as body.

id
Optional. Text. Existing vector id for query-by-id or vector.update.
Allowed values: text. Leave it empty to omit it.
Required when the operation is vector.update.
Also sent on vector.query as body.

ids
Optional. Text. vector.fetch query param.
Allowed values: text. Leave it empty to omit it.
Required when the operation is vector.fetch.
Also sent on vector.delete as body.

namespace
Optional. Text. Optional namespace (default empty).
Allowed values: text. Leave it empty to omit it.
Also sent on vector.upsert as body, vector.query as body, vector.fetch as query, vector.delete as body, vector.update as body.

topK
Optional. A number. Neighbors for vector.query (official JSON topK).
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on vector.query as body.

filter
Optional. An object. Metadata filter for query/delete.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on vector.query as body, vector.delete as body.

values
Optional. A list. Replacement dense vector for vector.update.
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Also sent on vector.update as body.

setMetadata
Optional. An object. Metadata fields to set on vector.update.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on vector.update as body.

deletion_protection
Optional. Text. Request-body parameter deletion_protection for operation: index.create.
Allowed values: text. Leave it empty to omit it.
Also sent on index.create as body.

tags
Optional. Text. Request-body parameter tags for operation: index.create.
Allowed values: text. Leave it empty to omit it.
Also sent on index.create as body.

includeValues
Optional. Text. Request-body parameter includeValues for operation: vector.query.
Allowed values: text. Leave it empty to omit it.
Also sent on vector.query as body.

includeMetadata
Optional. Text. Request-body parameter includeMetadata for operation: vector.query.
Allowed values: text. Leave it empty to omit it.
Also sent on vector.query as body.

sparseVector
Optional. Text. Request-body parameter sparseVector for operation: vector.query.
Allowed values: text. Leave it empty to omit it.
Also sent on vector.query as body.

deleteAll
Optional. Text. Request-body parameter deleteAll for operation: vector.delete.
Allowed values: text. Leave it empty to omit it.
Also sent on vector.delete as body.

sparseValues
Optional. Text. Request-body parameter sparseValues for operation: vector.update.
Allowed values: text. Leave it empty to omit it.
Also sent on vector.update as body.

Output port: output

This port is required. You receive one object when the call succeeds.
Success: status=ok, http_status, data (provider JSON).

status
Returned when the call succeeds. Text. The node passes this value through.
Allowed values: ok' on HTTP 2xx.

http_status
Returned when the call succeeds. A number. Upstream status code.
Allowed values: a number.

data
Returned when the call succeeds. An object. Provider JSON. Never includes secrets.
Allowed values: an object.

Settings

Operation
Required. A choice. Default operation when input.operation is blank.
Allowed values:
index.list
index.create
index.delete
vector.upsert
vector.query
vector.fetch
vector.delete
vector.update
Default: index.list.

API key
Required. Secret text. Pinecone project API key. Sent as header Api-Key. StudioQuack secret. Never on INPUT.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Index host
Optional. Text. Stored name: host. Default Pinecone index host for vector operations (describe_index.host). INPUT host wins. Example: my-index-abc.svc.aped-4627-b74a.pinecone.io.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Timeout (seconds)
Optional. A number. Stored name: timeout_seconds. Per-request HTTP timeout. Positive number; <=0 → 25. Keep below the daemon invoke budget.
Allowed values: a number.
Default: 25.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
