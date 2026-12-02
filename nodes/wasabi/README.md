WASABI

What this node is for

Wasabi S3-compatible object storage. Official API
https://docs.wasabi.com/docs/wasabi-api. One node; pick operation. Auth is AWS SigV4
(access_key + secret_key). Host is https://s3.{region}.wasabisys.com. The generic
s3.wasabisys.com host may allow GET but not PUT/DELETE. Do not claim unexpected egress
pricing in product copy.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://s3.{region}.wasabisys.com. The call is signed with AWS Signature
Version 4 using the access key and the secret key. On success the output has status ok,
the HTTP status, and data with the parsed body. Leave optional fields blank when you are
not using them. Keep credentials in the settings. When a file comes back, the file field
is a file reference, not the raw bytes. Wasabi documents the service as compatible with
S3. A call to the wrong regional host may allow a download and still reject an upload or
a delete. This node calls https://s3.{region}.wasabisys.com and signs with AWS Signature
Version 4.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

bucket_create

PUT https://s3.{region}.wasabisys.com/{bucket}. Requires bucket. Path fields: bucket.

bucket_list

GET https://s3.{region}.wasabisys.com/. No input field is marked required.

object_put

PUT https://s3.{region}.wasabisys.com/{bucket}/{key}. Requires bucket, key, and file.
Path fields: bucket and key. The body is sent as raw.

object_get

GET https://s3.{region}.wasabisys.com/{bucket}/{key}. Requires bucket and key. Path
fields: bucket and key. Content type: application/octet-stream.

object_delete

DELETE https://s3.{region}.wasabisys.com/{bucket}/{key}. Requires bucket and key. Path
fields: bucket and key.

object_list

GET https://s3.{region}.wasabisys.com/{bucket}. Requires bucket. Path fields: bucket.
Query fields: list-type, prefix, delimiter, max-keys, continuation-token, and
start-after.

Input port: input

This port is required. Send one object. Do not put secrets on this port. Per-operation
fields. Do not put secrets on this port.

operation

Overrides config operation. Accepted: bucket_create, bucket_list, object_put,
object_get, object_delete, object_list. Optional.
Allowed values: bucket_create, bucket_list, object_put, object_get, object_delete, and object_list.

bucket

Bucket or container name. Optional here. Required for bucket_create, object_put,
object_get, object_delete, and object_list.
Allowed values: text.

key

Key. Object_put requires it in the URL path. object_get requires it in the URL path.
object_delete requires it in the URL path. Optional here. Required for object_put,
object_get, and object_delete.
Allowed values: text.

list-type

S3 list API version for object_list. Use 2 for ListObjectsV2. Example: 2. Optional.
Allowed values: text.

prefix

Key prefix filter for object_list. Example: invoices/2026/. Optional.
Allowed values: text.

file

Object bytes for object_put (S3 PUT). Platform file block {mime_type, source, data,
name}. Required on object_put. Sent as the raw body. Optional.
Allowed values: a file reference from the platform.

delimiter

S3 list delimiter for object_list. Example: / to group common prefixes. Optional.
Allowed values: text.

max-keys

S3 list max keys for object_list. Example: 1000. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

continuation-token

S3 list-type=2 continuation token from a previous object_list. Optional.
Allowed values: text.

start-after

S3 list-type=2 start-after key for object_list. Optional.
Allowed values: text.

Output port: output

The node returns one object on this port. Success {status, http_status, data, file?}.
Secrets redacted. Errors raise a workflow error for the error boundary event
(INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets
are redacted.

status

ok on success. Required.
Allowed values: text.

http_status

Upstream HTTP status. Optional.
Allowed values: a number.

data

Parsed JSON body or text. Optional.
Allowed values: an object.

file

Downloaded or converted bytes. Never inline bytes or base64 as the stored type.
Optional.
Allowed values: a file reference from the platform.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Official HTTP verb for this invoke. listen/webhook_listen are ingress, use a workflow
message event. Required.
Allowed values: bucket_create, bucket_list, object_put, object_get, object_delete, and object_list.
Default: bucket_create.

Secret Key

Wasabi secret key used to sign SigV4. StudioQuack secret binding. Never log. Never put
on INPUT. Store this as a credential. Do not send it on the input. Required.
Allowed values: a secret.

Access Key

Wasabi access key used as the SigV4 credential. StudioQuack secret. Never logged. Never
put on INPUT. Store this as a credential. Do not send it on the input. Required.
Allowed values: a secret.

Region

Wasabi region for SigV4 signing and host s3.{region}.wasabisys.com (us-east-1,
eu-central-1, …). Official:
https://docs.wasabi.com/docs/service-urls-for-wasabis-storage-regions. Required.
Allowed values: text.
Default: us-east-1.

Timeout Seconds

Connect+read timeout seconds. Default 60. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 60.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Success {status,
http_status, data, file?}. Secrets redacted. Errors raise a workflow error for the error
boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code,
REQUEST_FAILED); secrets are redacted.
