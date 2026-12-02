GCP SECRET MANAGER

What this node is for
Docs: https://cloud.google.com/secret-manager/docs/reference/rest. Operations:
access-secret-version, add-secret-version, create-secret, get-secret, list-secrets,
destroy-secret-version, delete-secret, listen. Google Secret Manager API v1.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://secretmanager.googleapis.com/v1. The node sends Access token in the Authorization
header, after Bearer. A successful call returns status ok, the HTTP status, and the provider
body in data. Listen or trigger operations wait for an incoming event instead of calling out.

Operations

access-secret-version
The node sends GET /projects/projectId/secrets/secretId/versions/version:access. Required:
projectId, secretId, version.

add-secret-version
The node sends POST /projects/projectId/secrets/secretId:addVersion. Required: projectId,
secretId.

create-secret
The node sends POST /projects/projectId/secrets. Required: projectId, secretId.

get-secret
The node sends GET /projects/projectId/secrets/secretId. Required: projectId, secretId.

list-secrets
The node sends GET /projects/projectId/secrets. Required: projectId.

destroy-secret-version
The node sends POST /projects/projectId/secrets/secretId/versions/version:destroy. Required:
projectId, secretId, version.

delete-secret
The node sends DELETE /projects/projectId/secrets/secretId. Required: projectId, secretId.

listen
This waits for an incoming event and does not call out.

Input port: input
This port is required. Send one object.

operation
Which official API call to run. Accepted values: access-secret-version, add-secret-version,
create-secret, get-secret, list-secrets, destroy-secret-version, delete-secret, listen. Prefer
the instance config operation select. listen is ingress: no HTTP . use a an incoming message.
Example: 'access-secret-version'.
Optional. Text.
Allowed values: access-secret-version, add-secret-version, create-secret, get-secret,
list-secrets, destroy-secret-version, delete-secret, listen.

secretId
Secret id path segment (not the payload). Required for access-secret-version,
add-secret-version, create-secret, get-secret, destroy-secret-version, delete-secret.
Optional. Text.

version
Version id or latest for access/destroy. Required for access-secret-version,
destroy-secret-version. If you set this, it overrides the setting with the same name.
Optional. Text.

payload
Full SecretPayload escape hatch for add-secret-version: {data, dataCrc32c}. Used when INPUT data
is empty. Official request.payload.
Optional. An object.

replication
create-secret replication policy. Official: {"automatic":{}} or
{"userManaged":{"replicas":[{"location":"us-central1"}]}}. Required by the API for
create-secret. Used by create-secret.
Optional. An object.

labels
create-secret labels map. Example: {"env":"prod"}. Used by create-secret.
Optional. An object.

expireTime
Sent with the call as expireTime. Used by create-secret.
Optional. Text.

pageSize
Sent with the call as pageSize. Used by list-secrets.
Optional. A number.

pageToken
Sent with the call as pageToken. Used by list-secrets.
Optional. Text.

filter
Sent with the call as filter. Used by list-secrets.
Optional. Text.

etag
Sent with the call as etag. Used by destroy-secret-version, delete-secret.
Optional. Text.

data
Secret bytes for add-secret-version, base64-encoded, max 64 KiB. Nested to payload.data.
Official SecretPayload.data. Example: c2VjcmV0. Keep payload as the full SecretPayload object
when you already have one. Used by add-secret-version.
Optional. A secret.

dataCrc32c
Optional CRC32C of the raw (not base64) secret bytes, decimal int64 string. Nested to
payload.dataCrc32c. Example: 163439259. Used by add-secret-version.
Optional. Text.

ttl
create-secret time-to-live duration (e.g. 86400s). Official Secret.ttl. Mutually exclusive with
expireTime. Used by create-secret.
Optional. Text.

annotations
create-secret annotations map. Official Secret.annotations. Used by create-secret.
Optional. An object.

Output port: output
This port is required. You receive one object.

status
Exact ok on HTTP 2xx. Absent on failure.
Optional. Text.

http_status
Provider HTTP status code.
Optional. A number.

data
Parsed JSON from the official API. May contain secret material . never log; bind into
StudioQuack secrets.
Optional. An object.

Settings

Operation
Official API operation. Accepted values: access-secret-version, add-secret-version,
create-secret, get-secret, list-secrets, destroy-secret-version, delete-secret, listen.
Required. A choice.
Allowed values: access-secret-version, add-secret-version, create-secret, get-secret,
list-secrets, destroy-secret-version, delete-secret, listen.
Default: access-secret-version.

Access token
OAuth 2.0 access token (cloud-platform scope). Sent as Authorization: Bearer. StudioQuack
secret. Never logged. Store this as a secret. Do not send it on the input.
Required. A secret.

Project ID
GCP project id (path projects/{projectId}).
Required. Text.

Version
Default version id for access-secret-version. Default latest. The input value overrides this
when both are set.
Optional. Text.

Timeout (seconds)
Connect + read timeout. Default 25. Keep at or below the engine invoke budget (~300s).
Optional. A number.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
