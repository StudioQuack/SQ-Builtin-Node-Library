MINIO

What this node is for

Use MinIO for S3-compatible object storage. MinIO S3-compatible object storage.

How it works

One node; pick operation. Downloaded payloads may appear as output file. The node signs each
call with AWS Signature Version 4 using the access key and secret in settings. You set the
service address on the node. The catalog leaves the host blank or fills it from settings. Choose
the operation in settings, or send operation on the input to override it for one run. Fill the
fields that operation needs. Secrets stay in settings. Do not put them on the input.

Operations

bucket_create
The call is PUT /{bucket}. Required on this operation: bucket.

bucket_delete
The call is DELETE /{bucket}. Required on this operation: bucket.

bucket_list
The call is GET /. This operation does not mark an extra required field beyond the credential
and the operation name.

object_get
The call is GET /{bucket}/{key}. Required on this operation: bucket, key.

object_put
The call is PUT /{bucket}/{key}. Required on this operation: bucket, key, file. The content type
is application/octet-stream.

object_delete
The call is DELETE /{bucket}/{key}. Required on this operation: bucket, key.

object_list
The call is GET /{bucket}. Required on this operation: bucket. Query fields: list-type, prefix,
delimiter, continuation-token, max-keys.

presign
The call is GET /{bucket}/{key}. Required on this operation: bucket, key. Query fields:
X-Amz-Expires.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets on this port.
File bytes are type file.

operation
Overrides settings operation. Accepted: bucket_create, bucket_delete, bucket_list, object_get,
object_put, object_delete, object_list, presign.
Optional. Text. The stored default is bucket_create.
Allowed values: text, as described above.

bucket
S3 bucket name for all object/bucket ops. Example: invoices.
Optional. Text.
Allowed values: text, as described above.

key
Object key for object_get/put/delete/presign. Example: 2026/q1.pdf.
Optional. Text.
Allowed values: text, as described above.

file
Object bytes for object_put. Platform file list. Sent as the raw PUT body (S3 PutObject).
Optional. A file.
Allowed values: a file, as described above.

list-type
object_list ListObjects version. Official S3: 2 = ListObjectsV2. Example: 2.
Optional. A number. The stored default is 2.
Allowed values: a number, as described above.

prefix
object_list key prefix. Example: 2026/.
Optional. Text.
Allowed values: text, as described above.

delimiter
object_list delimiter (usually /) to group common prefixes. Example: /.
Optional. Text.
Allowed values: text, as described above.

continuation-token
object_list ListObjectsV2 continuation token from a previous response.
Optional. Text.
Allowed values: text, as described above.

max-keys
object_list max keys to return. S3 default 1000. Example: 100.
Optional. A number.
Allowed values: a number, as described above.

X-Amz-Expires
presign expiry in seconds (SigV4). Example: 3600.
Optional. A number.
Allowed values: a number, as described above.

Output port: output

You receive one object on this port. Success {status, http_status, data, file?}. Secrets
redacted. A failed call raises an error the workflow can catch on an error boundary.

status
ok on success.
Required. Text.
Allowed values: text, as described above.

http_status
Upstream HTTP status.
Optional. A number.
Allowed values: a number, as described above.

data
Parsed JSON body or text.
Optional. An object.
Allowed values: an object, as described above.

file
Downloaded or converted bytes. Platform file ref-id (sq-file: / sq-ref:gridfs:). Never inline
bytes or base64 as the stored type.
Optional. A file.
Allowed values: a file, as described above.

Settings

Operation
The stored name is operation. Official HTTP verb for this invoke. listen/webhook_listen are
ingress, use a BPMN message event.
Required. A choice. The stored default is bucket_create.
Allowed values: bucket_create, bucket_delete, bucket_list, object_get, object_put,
object_delete, object_list, presign.

Secret Key
The stored name is secret_key. MinIO secret key for AWS SigV4. a secret stored on the node
binding. Never log.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Access Key
The stored name is access_key. MinIO access key for AWS SigV4. a secret stored on the node.
Never log. Never put on input.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Endpoint
The stored name is endpoint. MinIO S3 API origin including scheme, e.g.
https://minio.example.com:9000. This value is the service address.
Required. Text. The stored default is https://localhost:9000.
Allowed values: text, as described above.

Region
The stored name is region. S3 region for SigV4 signing. MinIO default us-east-1.
Required. Text. The stored default is us-east-1.
Allowed values: text, as described above.

Timeout Seconds
The stored name is timeout_seconds. Connect+read timeout seconds. Default 60.
Optional. A number. The stored default is 60.
Allowed values: a number, as described above.

When the call fails

On success, status is ok. data is the payload when the operation returns one. http_status is
present when the call used HTTP, and it is absent for work that stays inside the workflow. When
the operation produces a file, the file field is set. A failed call raises an error the workflow
can catch on an error boundary. Look for INVALID_INPUT when a required field is missing or a
value is not allowed, AUTH_FAILED when the credential was rejected, RATE_LIMITED when the
service is throttling, HTTP_ followed by the status when the service returned an error status,
REQUEST_FAILED when the call could not be completed. The error does not include secrets. Check
the operation, the required fields for that operation, the credential, and the identifiers the
call needs, such as an id or a host. If the service returns a message inside data, read that
message before you retry. If the status is unauthorized or forbidden, replace the credential in
settings. Do not paste it into the input.
