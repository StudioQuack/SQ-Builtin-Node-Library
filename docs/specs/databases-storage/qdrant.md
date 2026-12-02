QDRANT

What this node is for

This node is for Qdrant. Qdrant, points REST (:6333).
Official Qdrant REST at http://localhost:6333.
Points upsert/query/get/scroll/delete.
Auth header api-key from secret api_key (empty prefix).
Customer owns the cluster.
Never log api_key or vectors.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting api_key is sent on the api-key header.
The base address is http://localhost:6333.

Operations

collection.upsert
PUT http://localhost:6333/collections/{collection}/points
Required fields: collection, points.
Body fields: points.

collection.search
POST http://localhost:6333/collections/{collection}/points/query
Required fields: collection, query.
Body fields: query, limit, filter, with_payload, with_vector.

collection.get
POST http://localhost:6333/collections/{collection}/points
Required fields: collection, ids.
Body fields: ids, with_payload, with_vector.

collection.scroll
POST http://localhost:6333/collections/{collection}/points/scroll
Required fields: collection.
Body fields: limit, offset, filter, with_payload, with_vector.

collection.delete
POST http://localhost:6333/collections/{collection}/points/delete
Required fields: collection.
Body fields: points, filter.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.
Do not put api_key here.

operation
Optional. Text. Overrides config operation when non-blank. Do not put api_key here. Example: 'collection.search'.
Allowed values: collection.upsert, collection.search, collection.get, collection.scroll, or collection.delete.

collection
Optional. Text. Collection name. Path {collection}.
Allowed values: text. Leave it empty to omit it.
Required when the operation is collection.upsert, collection.search, collection.get, collection.scroll, or collection.delete.

points
Optional. A list. Upsert: {id, vector, payload?}[]. Delete: official id list field points.
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Required when the operation is collection.upsert.
Also sent on collection.delete as body.

query
Optional. An object. Official Query API query (dense vector, id, or formula). Prefer this over legacy /points/search.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Required when the operation is collection.search.

ids
Optional. A list. Point ids for collection.get (official body ids).
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Required when the operation is collection.get.

limit
Optional. A number. search/scroll page size.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on collection.search as body, collection.scroll as body.

offset
Optional. Text. Scroll offset (id or number as official).
Allowed values: text. Leave it empty to omit it.
Also sent on collection.scroll as body.

filter
Optional. An object. Qdrant filter. Delete requires points or filter.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on collection.search as body, collection.scroll as body, collection.delete as body.

with_payload
Optional. Yes or no. Include payload (default true server-side).
Allowed values: yes or no.
Stored default: no.
Also sent on collection.search as body, collection.get as body, collection.scroll as body.

with_vector
Optional. Yes or no. Include vectors (default false). Do not log vectors.
Allowed values: yes or no.
Stored default: no.
Also sent on collection.search as body, collection.get as body, collection.scroll as body.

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
Allowed values: collection.upsert, collection.search, collection.get, collection.scroll, or collection.delete.
Default: collection.search.

API key
Required. Secret text. Qdrant API key. Sent as header api-key. StudioQuack secret. Never on INPUT.
Allowed values: the secret from the vendor. It is not shown again after you save it.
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
