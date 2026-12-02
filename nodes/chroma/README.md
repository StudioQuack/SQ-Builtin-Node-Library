CHROMA

What this node is for

Official Chroma HTTP v2 at http://localhost:8000. Record add/query/get/update/delete under /api/v2/tenants/{tenant}/databases/{database}/collections/{collection_id}/….

How it works

Use it for Chroma HTTP v2. collection records. Calls go to http://localhost:8000. The node sends the header X-Chroma-Token set to the token setting, with no scheme added in front. Store it as a secret. It is never logged. Pick an operation, then send the fields that operation needs. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

collection.add
POST /api/v2/tenants/{tenant}/databases/{database}/collections/{collection_id}/add. Requires collection_id, ids, and embeddings. Also sends documents, metadatas, and uris.

collection.query
POST /api/v2/tenants/{tenant}/databases/{database}/collections/{collection_id}/query. Requires collection_id and query_embeddings. Also sends n_results, where, where_document, and include.

collection.get
POST /api/v2/tenants/{tenant}/databases/{database}/collections/{collection_id}/get. Requires collection_id. Also sends ids, where, where_document, include, limit, and offset.

collection.update
POST /api/v2/tenants/{tenant}/databases/{database}/collections/{collection_id}/update. Requires collection_id and ids. Also sends embeddings, documents, metadatas, and uris.

collection.delete
POST /api/v2/tenants/{tenant}/databases/{database}/collections/{collection_id}/delete. Requires collection_id. Also sends ids, where, and where_document.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put token here.

operation
Overrides config operation when non-blank. EXACT: collection.add, collection.query, collection.get, collection.update, collection.delete. trigger.listen is ingress (workflow message event), not HTTP.
Optional.
Allowed values: text.

collection_id
Collection UUID (path). Not the human name.
Optional on the form. Required for collection.add, collection.query, collection.get, collection.update, and collection.delete.
Allowed values: text.

ids
Record ids (add/update/get/delete).
Optional on the form. Required for collection.add and collection.update.
Also sent on collection.add, collection.get, collection.update, and collection.delete.
Allowed values: a list.

embeddings
add/update embeddings (f32 arrays). Official OpenAPI AddCollectionRecordsPayload still lists embeddings as required with ids (https://docs.trychroma.com/reference/chroma-api/record/add-records). Client add-data docs also allow documents-only when the collection has an embedding function.
Optional on the form. Required for collection.add.
Also sent on collection.add and collection.update.
Allowed values: a list.

query_embeddings
Query vectors for collection.query.
Optional on the form. Required for collection.query.
Allowed values: a list.

documents
Optional documents parallel to ids.
Optional.
Also sent on collection.add and collection.update.
Allowed values: a list.

metadatas
Optional metadata objects.
Optional.
Also sent on collection.add and collection.update.
Allowed values: a list.

n_results
Neighbors for query.
Optional.
Also sent on collection.query.
Allowed values: a number.

where
Metadata filter.
Optional.
Also sent on collection.query, collection.get, and collection.delete.
Allowed values: an object.

where_document
Document filter.
Optional.
Also sent on collection.query, collection.get, and collection.delete.
Allowed values: an object.

include
Fields to return (documents, metadatas, embeddings, distances, uris).
Optional.
Also sent on collection.query and collection.get.
Allowed values: a list.

uris
uris goes in the request body for collection.add, collection.update.
Optional.
Also sent on collection.add and collection.update.
Allowed values: a list.

limit
limit goes in the request body for collection.get.
Optional.
Also sent on collection.get.
Allowed values: a number.

offset
offset goes in the request body for collection.get.
Optional.
Also sent on collection.get.
Allowed values: a number.

Output port: output

You receive this object when the call succeeds. Success: status=ok, http_status, data (provider JSON). Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Optional.
Allowed values: text.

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
Default operation when input.operation is blank. EXACT: collection.add, collection.query, collection.get, collection.update, collection.delete.
Required.
Default: collection.query.
Allowed values: collection.add, collection.query, collection.get, collection.update, collection.delete.

Token
Chroma token. Sent as X-Chroma-Token (official OpenAPI: x-chroma-token). Not Bearer.
Required.
Allowed values: a secret value. It is never logged.

Tenant
Tenant path segment. Self-host default default_tenant. Cloud: tenant from the dashboard.
Required.
Default: default_tenant.
Allowed values: text.

Database
Database path segment. Self-host default default_database.
Required.
Default: default_database.
Allowed values: text.

Timeout (seconds)
Per-request HTTP timeout. Positive number; 0 or less to 25. Keep below the daemon invoke budget.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later.
