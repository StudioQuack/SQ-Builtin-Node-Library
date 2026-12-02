FIREBASE

What this node is for
Firebase . Firestore REST v1. Firebase . Firestore REST v1.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://firestore.googleapis.com. The node sends Oauth Access Token in the Authorization header,
after Bearer. A successful call returns status ok, the HTTP status, and the provider body in
data. Listen or trigger operations wait for an incoming event instead of calling out. The
Firestore REST reference uses https://firestore.googleapis.com and a bearer token, which matches
this node. Document calls are the v1 document methods. This node runs only the operations in its
definition.

Operations

firestore.document.get
The node sends GET
/v1/projects/projectId/databases/databaseId/documents/collectionId/documentId. Required:
projectId, databaseId, collectionId, documentId.

firestore.document.create
The node sends POST /v1/projects/projectId/databases/databaseId/documents/collectionId.
Required: projectId, databaseId, collectionId, fields.

firestore.document.delete
The node sends DELETE
/v1/projects/projectId/databases/databaseId/documents/collectionId/documentId. Required:
projectId, databaseId, collectionId, documentId.

firestore.document.list
The node sends GET /v1/projects/projectId/databases/databaseId/documents/collectionId. Required:
projectId, databaseId, collectionId.

trigger.listen
This waits for an incoming event and does not call out.

Input port: input
This port is required. Send one object.

operation
Overrides config. Accepted values: firestore.document.get, firestore.document.create,
firestore.document.delete, firestore.document.list, trigger.listen.
Optional. Text.
Allowed values: firestore.document.get, firestore.document.create, firestore.document.delete,
firestore.document.list, trigger.listen.

projectId
GCP project id in the documents path. Same shortCode as config. Example: my-project. Required
for firestore.document.get, firestore.document.create, firestore.document.delete,
firestore.document.list. If you set this, it overrides the setting with the same name.
Optional. Text.

databaseId
Firestore database id. Default (default). Same shortCode as config. Required for
firestore.document.get, firestore.document.create, firestore.document.delete,
firestore.document.list. If you set this, it overrides the setting with the same name.
Optional. Text.

collectionId
Collection id. Path. Required for firestore.document.get, firestore.document.create,
firestore.document.delete, firestore.document.list.
Optional. Text.

documentId
Client-assigned document id query for firestore.document.create, and path id for get/delete.
Optional on create (Firestore generates one). Example: user_123. Required for
firestore.document.get, firestore.document.delete.
Optional. Text.

fields
Firestore Document.fields map for firestore.document.create. Each key is a field name; each
value is a Firestore Value object (stringValue, integerValue, booleanValue, timestampValue,
mapValue, arrayValue, nullValue, doubleValue, bytesValue, referenceValue, geoPointValue).
Example: {"name":{"stringValue":"Ada"},"age":{"integerValue":"36"}}. Official name; not a
generic blob. Required for firestore.document.create.
Optional. An object.

pageSize
Sent with the call as pageSize. Used by firestore.document.list.
Optional. A number.

pageToken
Sent with the call as pageToken. Used by firestore.document.list.
Optional. Text.

mask
DocumentMask fieldPaths for create/get, comma-separated. Query name mask.fieldPaths is not used;
send a JSON object {"fieldPaths":["name"]} or a comma list name,age. Example: name,age. Omit to
return all fields. Used by firestore.document.get, firestore.document.create.
Optional. Text.

orderBy
Order-by field for firestore.document.list. Example: name. Official query orderBy. Used by
firestore.document.list.
Optional. Text.

readTime
RFC3339 read timestamp for firestore.document.list. Example: 2026-01-01T00:00:00Z. Used by
firestore.document.list.
Optional. Text.

showMissing
When true, list returns missing documents with a key but no fields. firestore.document.list
only. Used by firestore.document.list.
Optional. Yes or no.

Output port: output
This port is required. You receive one object.

status
Exact 'ok' on HTTP 2xx.
Optional. Text.

http_status
Upstream HTTP status code.
Optional. A number.

data
Provider JSON body. Secrets never copied here.
Optional. An object.

Settings

Operation
Default operation when input.operation is blank. Accepted values: firestore.document.get,
firestore.document.create, firestore.document.delete, firestore.document.list, trigger.listen.
Required. A choice.
Allowed values: firestore.document.get, firestore.document.create, firestore.document.delete,
firestore.document.list, trigger.listen.

Oauth Access Token
Google OAuth access token (secret). Bearer. Never a host path to a service-account file. Store
this as a secret. Do not send it on the input.
Required. A secret.

projectId
GCP project id used when INPUT projectId is empty. The input value overrides this when both are
set.
Optional. Text.

databaseId
Firestore database id used when INPUT databaseId is empty. Example: (default). The input value
overrides this when both are set.
Optional. Text.

Timeout Seconds
Per-request HTTP timeout. Positive number; 0 or less becomes 25.
Optional. A number.
Default: 25.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
