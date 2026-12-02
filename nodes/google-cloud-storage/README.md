GOOGLE CLOUD STORAGE

What this node is for

This node creates and manages Cloud Storage buckets and objects. File bodies are stored file references, not raw bytes pasted into the field. Never inline bytes or base64 as the stored type.) connector + the operation list.

How it works

The node calls https://storage.googleapis.com/storage/v1. The access token in settings is sent as a Bearer authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port.

bucket_create
Sends POST https://storage.googleapis.com/storage/v1/b. You must send project.

bucket_delete
Sends DELETE https://storage.googleapis.com/storage/v1/b/{bucket}. You must send bucket.

bucket_get
Sends GET https://storage.googleapis.com/storage/v1/b/{bucket}. You must send bucket.

bucket_list
Sends GET https://storage.googleapis.com/storage/v1/b. You must send project.

bucket_update
Sends PATCH https://storage.googleapis.com/storage/v1/b/{bucket}. You must send bucket.

object_create
Sends POST https://storage.googleapis.com/storage/v1/b/{bucket}/o. You must send bucket and name.

object_delete
Sends DELETE https://storage.googleapis.com/storage/v1/b/{bucket}/o/{object}. You must send bucket and object.

object_get
Sends GET https://storage.googleapis.com/storage/v1/b/{bucket}/o/{object}. You must send bucket and object.

object_list
Sends GET https://storage.googleapis.com/storage/v1/b/{bucket}/o. You must send bucket.

object_update
Sends PATCH https://storage.googleapis.com/storage/v1/b/{bucket}/o/{object}. You must send bucket and object.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets on this port.

operation
Overrides config operation. Accepted: bucket_create, bucket_delete, bucket_get, bucket_list, bucket_update, object_create, object_delete, object_get, object_list, object_update.
Optional. Text.
Allowed values: bucket_create, bucket_delete, bucket_get, bucket_list, bucket_update, object_create, object_delete, object_get, object_list, or object_update.

name
File, folder, bucket, or display name.
Optional. Text. Required when you run object_create.
Allowed values: Text this field accepts. Leave it empty to omit it.

bucket
Bucket or container name.
Optional. Text. Required when you run bucket_delete, bucket_get, bucket_update, object_create, object_delete, or object_get and 2 more.
Allowed values: Text this field accepts. Leave it empty to omit it.

project
The node sends it in the query string for bucket_create or bucket_list. Leave it blank to omit it.
Optional. Text. Required when you run bucket_create or bucket_list.
Allowed values: Text this field accepts. Leave it empty to omit it.

location
The node sends it in the JSON body for bucket_create or bucket_update. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

storageClass
The node sends it in the JSON body for bucket_create or bucket_update. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

pageToken
The token from the previous page. The node sends it in the query string for bucket_list or object_list. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

iamConfiguration
The node sends it in the JSON body for bucket_update. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

uploadType
object_create uploadType. This node sends media (raw object bytes). EXACT: media. Default media.
Optional. Text.
Allowed values: media.

object
The node sends it in the URL path for object_delete, object_get, or object_update. Leave it blank to omit it.
Optional. Text. Required when you run object_delete, object_get, or object_update.
Allowed values: Text this field accepts. Leave it empty to omit it.

alt
The node sends it in the query string for object_get. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

prefix
The node sends it in the query string for bucket_list or object_list. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

delimiter
The node sends it in the query string for object_list. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

maxResults
The node sends it in the query string for bucket_list or object_list. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

contentType
The node sends it in the JSON body for object_create or object_update, and in the query string for object_create. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

metadata
Extra data stored with the record. The node sends it in the JSON body for object_create or object_update. Leave it blank to omit it.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

startOffset
object_list startOffset, list objects whose names are >= this value.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

endOffset
object_list endOffset, list objects whose names are < this value.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

matchGlob
object_list matchGlob. Example: /.json.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Success {status, http_status, data, file?}. Secrets redacted. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Returned with the result.
Present on success. Text.
Allowed values: Text this field accepts.

http_status
Upstream HTTP status.
Present when the result includes it. Number.
Allowed values: A number.

data
Parsed JSON body or text.
Present when the result includes it. Object.
Allowed values: One object.

file
Downloaded or converted bytes. a stored file reference (a stored file reference a stored file reference). Never inline bytes or base64 as the stored type.
Present when the result includes it. File reference.
Allowed values: A file reference the product already stores, not the raw file bytes.

Settings

Operation
Stored as operation. Official HTTP verb for this invoke. listen/webhook_listen are ingress, use a workflow message event.
Required. Choice. Default is bucket_create.
Allowed values: bucket_create, bucket_delete, bucket_get, bucket_list, bucket_update, object_create, object_delete, object_get, object_list, or object_update.

Access Token
Stored as access_token. OAuth access token minted outside StudioQuack. StudioQuack secret binding. Never log.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

GCP project
Default project number/id for bucket_create / bucket_list when input project is empty.
Optional. Text. Required when you run bucket_create or bucket_list.
Allowed values: Text this field accepts. Leave it empty to omit it.

Default bucket
Default bucket name when input bucket is empty.
Optional. Text. Required when you run bucket_delete, bucket_get, bucket_update, object_create, object_delete, or object_get and 2 more.
Allowed values: Text this field accepts. Leave it empty to omit it.

Timeout Seconds
Stored as timeout_seconds. Connect+read timeout seconds. Default 60.
Optional. Number. Default is 60.
Allowed values: A number. Leave it empty to omit it.

When the call fails

Secrets redacted. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
