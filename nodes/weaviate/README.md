WEAVIATE

What this node is for

Official Weaviate REST + GraphQL at http://localhost:8080. collection.insert POST
/v1/objects; collection.getMany GET /v1/objects; collection.query and collection.hybrid
POST /v1/graphql; collection.deleteByClass DELETE /v1/objects/{class}/{id} (current).
collection.delete DELETE /v1/objects/{id} is deprecated by Weaviate. Auth Bearer
api_key. Customer owns the cluster. Never log api_key.
https://docs.weaviate.io/weaviate/api/rest.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls {base_url}. The API key setting is sent as an Authorization Bearer token. On
success the output has status ok, the HTTP status, and data with the parsed body. Leave
optional fields blank when you are not using them. Keep credentials in the settings.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

collection.insert

POST {base_url}/v1/objects. Requires class and properties. Body fields: class,
properties, id, vector, and tenant.

collection.getMany

GET {base_url}/v1/objects. No input field is marked required. Query fields: class,
limit, and tenant.

collection.query

POST {base_url}/v1/graphql. Requires query. Body fields: query and variables.

collection.hybrid

POST {base_url}/v1/graphql. Requires query. Body fields: query and variables.

collection.delete

DELETE {base_url}/v1/objects/{id}. Requires id. Path fields: id. Query fields: tenant.

collection.deleteByClass

DELETE {base_url}/v1/objects/{class}/{id}. Requires class and id. Path fields: class and
id. Query fields: tenant.

Input port: input

This port is required. Send one object. Do not put secrets on this port. Per-operation
fields. Do not put api_key here. Example:
{"operation":"collection.getMany","class":"Article","limit":10}.

operation

Overrides config operation when non-blank. Accepted values: collection.insert or
collection.getMany or collection.query or collection.hybrid or collection.delete or
collection.deleteByClass. collection.delete is deprecated (DELETE /v1/objects/{id});
prefer collection.deleteByClass. trigger.listen is ingress (workflow message event), not
HTTP. Do not put api_key here. Example: 'collection.getMany'. Optional.
Allowed values: collection.insert, collection.getMany, collection.query, collection.hybrid, collection.delete, and collection.deleteByClass.

class

Collection/class name. insert, getMany, deleteByClass. Example: Article. Optional here.
Required for collection.insert and collection.deleteByClass.
Allowed values: text.

properties

Official Weaviate object properties map for collection.insert. Keys are class property
names. Example: {"title":"Hello","body":"…"}.
https://weaviate.io/developers/weaviate/api/rest/objects/POST/v1/objects Optional here.
Required for collection.insert.
Allowed values: an object.

id

Object UUID. Path on collection.delete and collection.deleteByClass; optional on insert.
Optional here. Required for collection.delete and collection.deleteByClass.
Allowed values: text.

vector

Optional vector list for collection.insert when not using a vectorizer. Optional.
Allowed values: a list.

tenant

Multi-tenant collection tenant name (insert body; query param on getMany/delete).
Optional.
Allowed values: text.

limit

getMany page size (default 25 server-side). Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

query

GraphQL query document for collection.query / collection.hybrid POST /v1/graphql.
Optional here. Required for collection.query and collection.hybrid.
Allowed values: text.

variables

Optional GraphQL variables. Optional.
Allowed values: an object.

Output port: output

The node returns one object on this port. Success: status=ok, http_status, data
(provider JSON). Errors raise a workflow error for the error boundary event
(INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets
are redacted.

status

Exact 'ok' on HTTP 2xx. Optional.
Allowed values: ok.

http_status

Upstream status code. Optional.
Allowed values: a number.

data

Provider JSON. Never includes secrets. Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Default operation when input.operation is blank. Accepted values: collection.insert or
collection.getMany or collection.query or collection.hybrid or collection.delete or
collection.deleteByClass. collection.delete is deprecated. Required.
Allowed values: collection.insert, collection.getMany, collection.query, collection.hybrid, collection.delete, and collection.deleteByClass.
Default: collection.getMany.

API key

Weaviate API key. Sent as Authorization: Bearer. StudioQuack secret. Never on INPUT.
Cloud Console or AUTHENTICATION_APIKEY_ALLOWED_KEYS. Store this as a credential. Do not
send it on the input. Required.
Allowed values: a secret.

Base URL

Weaviate server origin including scheme and port, no trailing slash. Self-hosted default
http://localhost:8080 Weaviate Cloud uses the cluster REST endpoint. Example:
https://my-cluster.c0.europe-west3.gcp.weaviate.cloud. Required.
Allowed values: text.
Default: http://localhost:8080.

Timeout (seconds)

Per-request HTTP timeout. Positive number; =0 → 25. Keep below the daemon invoke budget.
Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Success: status=ok,
http_status, data (provider JSON). Errors raise a workflow error for the error boundary
event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED);
secrets are redacted.
