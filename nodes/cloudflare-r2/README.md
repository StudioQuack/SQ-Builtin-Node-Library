CLOUDFLARE R2

What this node is for

Cloudflare R2 S3-compatible API. Official API https://developers.cloudflare.com/r2/api/s3/api/.

How it works

Calls go to https://{account_id}.{jurisdiction}. A name in braces is filled from the setting with that name. The node signs the request with Signature Version 4. The access key and secret key are settings and are never logged. When a session token is set, the node sends the header x-amz-security-token. Pick an operation, then send the fields that operation needs. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

bucket_create
PUT /{bucket}. Requires bucket.

bucket_list
GET /.

object_put
PUT /{bucket}/{key}. Requires bucket, key, and file.

object_get
GET /{bucket}/{key}. Requires bucket and key. Query fields: versionId.

object_delete
DELETE /{bucket}/{key}. Requires bucket and key. Query fields: versionId.

object_list
GET /{bucket}. Requires bucket. Query fields: list-type, prefix, delimiter, max-keys, continuation-token, start-after, and encoding-type.

presign
GET /{bucket}/{key}. Requires bucket and key. Query fields: expires_in.

Input port: input

This port is required. Send one object. Per-operation S3 fields. object_put takes file plus optional PutObject headers (content_type, cache_control, …).

operation
Which official S3-compatible call to run. EXACT: bucket_create, bucket_list, object_put, object_get, object_delete, object_list, presign. Example: object_put.
Optional.
Allowed values: text.

bucket
S3 bucket name (path). Used by every object/bucket op except bucket_list. Example: invoices.
Optional on the form. Required for bucket_create, object_put, object_get, object_delete, object_list, and presign.
Allowed values: text.

key
Object key (path). object_put, object_get, object_delete, presign. Example: reports/2026-10.pdf.
Optional on the form. Required for object_put, object_get, object_delete, and presign.
Allowed values: text.

list-type
object_list query list-type. Use 2 for ListObjectsV2. Example: 2.
Optional.
Also sent on object_list.
Allowed values: text.

prefix
object_list query prefix to limit keys. Example: reports/.
Optional.
Also sent on object_list.
Allowed values: text.

expires_in
Presign URL expiry in seconds (maps to X-Amz-Expires). Example: 3600. Used by: presign.
Optional.
Also sent on presign.
Allowed values: text.

file
object_put body: official PutObject bytes. Never inline bytes. Required for object_put unless config file is set.
Optional on the form. Required for object_put.
Allowed values: a file reference. The file bytes stay in the file store.

content_type
PutObject header Content-Type. Official R2 system metadata. Example: application/pdf.
Optional.
Allowed values: text.

cache_control
PutObject header Cache-Control. Example: max-age=3600. object_put.
Optional.
Allowed values: text.

content_disposition
PutObject header Content-Disposition. Example: attachment; filename=report.pdf. object_put.
Optional.
Allowed values: text.

content_encoding
PutObject header Content-Encoding. Example: gzip. object_put.
Optional.
Allowed values: text.

content_language
PutObject header Content-Language. Example: en-US. object_put.
Optional.
Allowed values: text.

expires
PutObject header Expires (HTTP-date). Example: Wed, 21 Oct 2026 07:28:00 GMT. object_put.
Optional.
Allowed values: text.

content_md5
PutObject header Content-MD5 (base64 MD5 of the body). object_put.
Optional.
Allowed values: text.

storage_class
PutObject header x-amz-storage-class. EXACT: STANDARD, STANDARD_IA. object_put.
Optional.
Allowed values: text.

if_match
Conditional If-Match ETag. object_put and object_get. Example: "33a64df5".
Optional.
Allowed values: text.

if_none_match
Conditional If-None-Match. PutObject creates only if the key is absent. object_put and object_get.
Optional.
Allowed values: text.

range
object_get header Range. Example: bytes=0-1023.
Optional.
Allowed values: text.

versionId
S3 versionId query param for object_get and object_delete when versioning is on.
Optional.
Also sent on object_get and object_delete.
Allowed values: text.

delimiter
object_list query delimiter for grouping. Example: /.
Optional.
Also sent on object_list.
Allowed values: text.

max-keys
object_list query max-keys page size. Example: 100.
Optional.
Also sent on object_list.
Allowed values: a number.

continuation-token
object_list ListObjectsV2 continuation-token from the previous NextContinuationToken.
Optional.
Also sent on object_list.
Allowed values: text.

start-after
object_list ListObjectsV2 start-after key. Example: reports/2026-01.pdf.
Optional.
Also sent on object_list.
Allowed values: text.

encoding-type
object_list query encoding-type. Official: url.
Optional.
Also sent on object_list.
Allowed values: text.

Output port: output

You receive this object when the call succeeds. Success {status, http_status, data, file?}. Secrets redacted.

status
ok on success.
Required.
Allowed values: text.

http_status
Upstream HTTP status.
Optional.
Allowed values: a number.

data
Parsed JSON body or text.
Optional.
Allowed values: an object.

file
Downloaded or converted bytes. Never inline bytes or base64 as the stored type.
Optional on the form. Required for object_put.
Allowed values: a file reference. The file bytes stay in the file store.

Settings

Operation
Official HTTP verb for this invoke. listen/webhook_listen are ingress. use a workflow message event.
Required.
Default: bucket_create.
Allowed values: bucket_create, bucket_list, object_put, object_get, object_delete, object_list, presign.

Secret Access Key
R2 S3 secret access key (SigV4). StudioQuack secret binding. Never log.
Required.
Allowed values: a secret value. It is never logged.

Access Key Id
R2 S3 access key id (SigV4). StudioQuack secret binding. Never log.
Required.
Allowed values: a secret value. It is never logged.

Account Id
Cloudflare account id. S3 host: https://{account_id}.{jurisdiction}
Optional.
Allowed values: text.

Region
SigV4 signing region. Official R2 value is auto (us-east-1 aliases to auto).
Required.
Default: auto.
Allowed values: text.

Jurisdiction
S3 host suffix after account_id. Default r2.cloudflarestorage.com. EU: eu.r2.cloudflarestorage.com.
Optional.
Default: r2.cloudflarestorage.com.
Allowed values: text.

File
Default upload/convert/sign source. Never inline bytes or base64 as the stored type.
Optional.
Allowed values: a file reference. The file bytes stay in the file store.

Expires In
Presign URL expiry in seconds. Example: 3600. Used by: presign.
Optional.
Default: 3600.
Allowed values: a number.

Timeout Seconds
Connect+read timeout seconds. Default 60.
Optional.
Default: 60.
Allowed values: a number.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later.
