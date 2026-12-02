Qdrant

What this node is for

Official Qdrant REST. Points upsert/query/get/scroll/delete. Auth header api-key from secret api_key (empty prefix). Customer owns the cluster. Never log api_key or vectors.

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The node sends the api_key setting in the api-key header.

Qdrant documents upsert as PUT on the points path, query as POST on the points query path, and scroll as POST on the points scroll path. Cloud clusters expect an api-key header. This node sends that header.

Operations

collection.upsert

Sends PUT to /collections/{collection}/points. Required input: collection, points. Body fields: points.

collection.search

Sends POST to /collections/{collection}/points/query. Required input: collection, query. Body fields: query, limit, filter, with_payload, with_vector.

collection.get

Sends POST to /collections/{collection}/points. Required input: collection, ids. Body fields: ids, with_payload, with_vector.

collection.scroll

Sends POST to /collections/{collection}/points/scroll. Required input: collection. Body fields: limit, offset, filter, with_payload, with_vector.

collection.delete

Sends POST to /collections/{collection}/points/delete. Required input: collection. Body fields: points, filter.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put api_key here. Example: {"operation":"collection.search","collection":"docs","query":[0.1,0.2],"limit":10}.

operation
Overrides config operation when non-blank. trigger.listen is an inbound event (workflow message event), not HTTP. Do not put api_key here. Example: 'collection.search'.
Optional.
Allowed values: collection.upsert, collection.search, collection.get, collection.scroll, or collection.delete.

collection
Collection name. Path {collection}.
Optional.
Allowed values: text.

points
Upsert: {id, vector, payload?}[]. Delete: official id list field points.
Optional.
Allowed values: a list.

query
Official Query API query (dense vector, id, or formula). Prefer this over legacy /points/search.
Optional.
Allowed values: an object.

ids
Point ids for collection.get (official body ids).
Optional.
Allowed values: a list.

limit
search/scroll page size.
Optional.
Allowed values: a number.

offset
Scroll offset (id or number as official).
Optional.
Allowed values: text.

filter
Qdrant filter. Delete requires points or filter.
Optional.
Allowed values: an object.

with_payload
Include payload (default true server-side).
Optional.
Default: false.
Allowed values: true or false.

with_vector
Include vectors (default false). Do not log vectors.
Optional.
Default: false.
Allowed values: true or false.

Output port: output

You receive one object on this port when the node finishes. Success: status=ok, http_status, data (provider JSON). Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
This is the Status value.
Optional.
Allowed values: ok' on HTTP 2xx.

http_status
Upstream status code.
Optional.
Allowed values: a number.

data
Provider JSON. Never includes secrets.
Optional.
Allowed values: an object.

Settings

Operation
Default operation when input.operation is blank.
Required.
Default: collection.search.
Allowed values: collection.upsert, collection.search, collection.get, collection.scroll, or collection.delete.

API key
Qdrant API key. Sent as header api-key. StudioQuack secret. Never on INPUT. Cloud: cluster API keys.
Required.
Allowed values: a secret. Do not put this value on the input port.

Timeout (seconds)
Per-request HTTP timeout. Positive number; =0 becomes 25. Keep below the daemon invoke budget.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
