Pinecone

What this node is for

Official Pinecone REST 2026-04. Control plane https://api.pinecone.io (index.list/create/delete). Data-plane vector.

How it works

The node calls https://api.pinecone.io. The secret is sent in the Api-Key header and stays on the node. The header value has no extra prefix. Do not put it on the input. The default wait is 25 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. index.list sends GET /indexes. index.create sends POST /indexes. Required fields: name, spec. Body fields: name, dimension, metric, spec, vector_type, deletion_protection, tags. index.delete sends DELETE /indexes/{name}. Required fields: name. vector.upsert sends POST /vectors/upsert. Required fields: vectors. Body fields: vectors, namespace. vector.query sends POST /query. Body fields: vector, id, topK, namespace, filter, includeValues, includeMetadata, sparseVector. vector.fetch sends GET /vectors/fetch. Required fields: ids. Query fields: ids, namespace. vector.delete sends POST /vectors/delete. Body fields: ids, deleteAll, namespace, filter. vector.update sends POST /vectors/update. Required fields: id. Body fields: id, values, setMetadata, namespace, sparseValues.

Every request also sends X-Pinecone-Api-Version.

Input port: input

This port is required. Per-operation fields. Do not put api_key here. Example: {"operation":"index.list"}.

operation

Overrides config operation when non-blank. EXACT: index.list, index.create, index.delete, vector.upsert, vector.query, vector.fetch, vector.delete, vector.update. trigger.listen is ingress (BPMN message event), not HTTP. Do not put api_key here. Example: 'index.list'.
Text. Optional. Default: index.list.

name

Index name for index.create and index.delete. Path {name} on delete.
Text. Optional. Required for index.create, index.delete.

host

Index data-plane host for vector. (from describe_index.host, no scheme). Example: my-index-abc.svc.aped-4627-b74a.pinecone.io. Required on vector ops when config host is empty.
Text. Optional.

dimension

Dense vector dimension for index.create. Official CreateIndexRequest: required when vector_type is dense (default); omit for sparse. Range 1 20000. Docs: https://docs.pinecone.io/reference/api/2026-04/control-plane/create_index
Number. Optional. Used by index.create. Default: 0.

metric

Similarity metric for index.create. EXACT: cosine, euclidean, dotproduct. Dense defaults to cosine. Sparse requires dotproduct.
Text. Optional. Used by index.create.

spec

Official spec object. Required. Exactly one of serverless.{cloud,region}, pod, or byoc. Docs: https://docs.pinecone.io/reference/api/2026-04/control-plane/create_index
Object. Optional. Required for index.create.

vector_type

index.create vector_type. EXACT: dense, sparse. Default dense. Sparse: omit dimension; metric must be dotproduct.
Text. Optional. Used by index.create.

vectors

vector.upsert records: {id, values, metadata?}[]. Official max 1000 records or 2 MB per request. Do not log values. Docs: https://docs.pinecone.io/reference/api/database-limits
List. Optional. Required for vector.upsert.

vector

Query embedding number[] for vector.query (or use id).
List. Optional. Used by vector.query.

id

Existing vector id for query-by-id or vector.update.
Text. Optional. Required for vector.update.

ids

vector.fetch query param. Official API repeats ids=; this node sends one ids= value, pass a comma-separated list.
Text. Optional. Required for vector.fetch.

namespace

Optional namespace (default empty).
Text. Optional. Used by vector.upsert, vector.query, vector.fetch, vector.delete, vector.update.

topK

Neighbors for vector.query (official JSON topK).
Number. Optional. Used by vector.query. Default: 0.

filter

Metadata filter for query/delete.
Object. Optional. Used by vector.query, vector.delete.

values

Replacement dense vector for vector.update.
List. Optional. Used by vector.update.

setMetadata

Metadata fields to set on vector.update.
Object. Optional. Used by vector.update.

deletion_protection

Request-body parameter deletion_protection for operation: index.create.
Text. Optional. Used by index.create.

tags

Request-body parameter tags for operation: index.create.
Text. Optional. Used by index.create.

includeValues

Request-body parameter includeValues for operation: vector.query.
Text. Optional. Used by vector.query.

includeMetadata

Request-body parameter includeMetadata for operation: vector.query.
Text. Optional. Used by vector.query.

sparseVector

Request-body parameter sparseVector for operation: vector.query.
Text. Optional. Used by vector.query.

deleteAll

Request-body parameter deleteAll for operation: vector.delete.
Text. Optional. Used by vector.delete.

sparseValues

Request-body parameter sparseValues for operation: vector.update.
Text. Optional. Used by vector.update.

Output port: output

This port is required. Success: status=ok, http_status, data (provider JSON). Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted.

status

Exact 'ok' on HTTP 2xx.
Text. Optional.

http_status

Upstream status code.
Number. Optional. Default: 0.

data

Provider JSON. Never includes secrets.
Object. Optional.

Settings

Operation

Default operation when input.operation is blank. EXACT: index.list, index.create, index.delete, vector.upsert, vector.query, vector.fetch, vector.delete, vector.update.
Stored as operation. Required. Choice. Default: index.list. Allowed values: index.list, index.create, index.delete, vector.upsert, vector.query, vector.fetch, vector.delete, vector.update.

API key

Pinecone project API key. Sent as header Api-Key. StudioQuack secret. Never on INPUT. Console: https://app.pinecone.io/
Stored as api_key. Required. Secret.

Index host

Default Pinecone index host for vector. (describe_index.host). INPUT host wins. Example: my-index-abc.svc.aped-4627-b74a.pinecone.io.
Stored as host. Optional. Text.

Timeout (seconds)

Per-request HTTP timeout. Positive number; <=0 to 25. Keep below the daemon invoke budget.
Stored as timeout_seconds. Optional. Number. Default: 25.

When the call fails

Success: status=ok, http_status, data (provider JSON). Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
