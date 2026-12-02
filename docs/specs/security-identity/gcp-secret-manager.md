GCP SECRET MANAGER

What this node is for
This node reads a secret version, adds a version, creates a secret, reads secret metadata, lists secrets, destroys a version, and deletes a secret in Google Secret Manager. The payload is secret material. Do not log it. Bind it into the secret store.

How it works
Calls go to https://secretmanager.googleapis.com/v1. The token is sent as a bearer token. This node does not mint a token from a service account file. Paths start with /projects/ and the project id.

Access is GET .../secrets/ and the secret id /versions/ and the version, then :access. The version default in settings is latest. Add version is POST .../secrets/ and the secret id :addVersion. The bytes are nested as payload.data. Create is POST .../secrets with the secret id on the query. Get is GET the secret. List is GET the secrets collection. Destroy is POST the version :destroy. Delete is DELETE the secret.

Listen does not call Secret Manager. It is an inbound event. There is no webhook key on this node.

If the input leaves operation blank, the operation setting is used. A blank version on access uses the Version setting, whose default is latest.

Input port: input
This port is required for the HTTP calls. Send one object. Do not put the token or the secret bytes in a log.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: access-secret-version, add-secret-version, create-secret, get-secret, list-secrets, destroy-secret-version, delete-secret, listen.

secretId
The secret id. This is the name, not the payload. Optional on the port. Required for every call except list-secrets and listen.
Allowed values: the secret id.

version
The version. Optional. Required for access and destroy. A blank access uses the setting, default latest.
Allowed values: a version number or the word latest.

payload
A full payload object for add-secret-version. Optional. Used when the data field is empty.
Allowed values: an object with data and dataCrc32c.

replication
Where the secret is stored. Optional on the port. The API requires it for create-secret.
Allowed values: an object. Automatic is an object with automatic. User managed is an object with userManaged and a replicas list. A replica has a location such as us-central1.

labels
Labels on a new secret. Optional. Sent on create-secret.
Allowed values: an object, such as env prod.

expireTime
When the secret expires. Optional. Sent on create-secret. Do not send this and ttl together.
Allowed values: a time the API accepts, or empty.

pageSize
How many secrets to list. Optional. Sent on list-secrets.
Allowed values: a number.

pageToken
The next page. Optional. Sent on list-secrets.
Allowed values: the token from the previous list.

filter
A list filter. Optional. Sent on list-secrets.
Allowed values: a filter string.

etag
A precondition. Optional. Sent on destroy as a body field and on delete as a query.
Allowed values: the etag from a previous read, or empty.

data
The secret bytes, base64 encoded. Optional. The field type is a password. Nested as payload.data. Maximum 64 KiB.
Allowed values: base64 text. An example of the encoding shape is c2VjcmV0. Never log it.

dataCrc32c
A checksum of the raw bytes, not the base64 text. Optional. Nested as payload.dataCrc32c.
Allowed values: a decimal integer as text, such as 163439259.

ttl
How long the secret lives. Optional. Sent on create-secret. Do not send this and expireTime together.
Allowed values: a duration such as 86400s.

annotations
Annotations on a new secret. Optional. Sent on create-secret.
Allowed values: an object.

Output port: output
You receive this object when the call succeeds. The token is never included. Access puts the payload in data. Do not log it.

status
Whether the call succeeded.
Allowed values: the exact word ok when Secret Manager returns a status from 200 to 299. It is absent when the call fails.

http_status
The status code from Secret Manager.
Allowed values: a number.

data
The parsed body. Bind the secret. Do not print it.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default access-secret-version.
Allowed values: access-secret-version, add-secret-version, create-secret, get-secret, list-secrets, destroy-secret-version, delete-secret, listen.

Access token
Required. An OAuth token with the cloud-platform scope. Sent as a bearer token. Never log it.
Allowed values: the access token.

Project ID
Required. The project in the path.
Allowed values: the GCP project id.

Version
Optional. The version used for access when the input version is empty. Default latest.
Allowed values: latest or a version id.

Timeout (seconds)
Optional. How long to wait. Default 25.
Allowed values: a number of seconds.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the token is removed from the message. Do not log an access body.

INVALID_INPUT means project, secret, or version is missing, create is missing replication, or both ttl and expireTime are set. The payload must be base64 and at most 64 KiB.

AUTH_FAILED means the token was rejected or it cannot access that secret.

RATE_LIMITED means Secret Manager asked you to slow down.

A name that starts with HTTP_ and a status number means Secret Manager returned an error status. A destroyed version cannot be read. A stale etag fails a delete or destroy.

REQUEST_FAILED means the call did not finish, such as a timeout.
