Amazon S3

What this node is for

Amazon S3 REST API (2006-03-01). Official API https://docs.aws.amazon.com/AmazonS3/latest/API/Welcome.html.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. Requests are signed with AWS Signature Version 4 using access_key_id and secret_access_key. The service address starts at https://s3.{region}.amazonaws.com. Path-style URLs https://s3.{region}.amazonaws.com/{bucket}/{key} signed with AWS SigV4 (service s3). One node; pick operation. Upload/download use type file (platform file ref-id). the engine + the operation list. Folders are prefix+delimiter conventions. listen maps to PutBucketNotificationConfiguration plus workflow message events, S3 cannot long-poll.

The calls you can run

bucket_create
Bucket create. Method PUT. Path /{bucket}. The call requires bucket. The body is sent as application/xml.

bucket_delete
Bucket delete. Method DELETE. Path /{bucket}. The call requires bucket. The body is sent as application/xml.

bucket_list
Bucket list. Method GET. Path /. The body is sent as application/xml.

bucket_search
Bucket search. Method GET. Path /{bucket}. The call requires bucket. Query fields: list-type, prefix, start-after, and max-keys. The body is sent as application/xml.

file_copy
File copy. Method PUT. Path /{bucket}/{key}. The call requires bucket, key, and from_path. The body is sent as application/xml.

file_delete
File delete. Method DELETE. Path /{bucket}/{key}. The call requires bucket and key. Query fields: versionId. The body is sent as application/xml.

file_download
File download. Method GET. Path /{bucket}/{key}. The call requires bucket and key. The body is sent as application/octet-stream.

file_list
File list. Method GET. Path /{bucket}. The call requires bucket. Query fields: list-type, prefix, delimiter, max-keys, and continuation-token. The body is sent as application/xml.

file_upload
File upload. Method PUT. Path /{bucket}/{key}. The call requires bucket, key, and file. The body is sent as application/octet-stream.

folder_create
Folder create. Method PUT. Path /{bucket}/{key}. The call requires bucket and key. The body is sent as application/octet-stream.

folder_delete
Folder delete. Method DELETE. Path /{bucket}/{key}. The call requires bucket and key. The body is sent as application/xml.

folder_list
Folder list. Method GET. Path /{bucket}. The call requires bucket. Query fields: list-type, prefix, and delimiter. The body is sent as application/xml.

listen
Listen. This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets on this port. File bytes are type file.

operation
Overrides config operation. Accepted: bucket_create, bucket_delete, bucket_list, bucket_search, file_copy, file_delete, file_download, file_list, file_upload, folder_create, folder_delete, folder_list, listen.
Optional.
Allowed values: bucket_create, bucket_delete, bucket_list, bucket_search, file_copy, file_delete, file_download, file_list, file_upload, folder_create, folder_delete, folder_list, or listen. Default is bucket_create.

from_path
X-amz-copy-source for file_copy: /sourceBucket/sourceKey (URL-encoded). Required for file_copy. Example: /invoices-prod/old.pdf.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

bucket
S3 bucket name (path /{bucket}). Used by every object/bucket op except bucket_list. Example: invoices-prod.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

key
Object key (path /{bucket}/{key}) for file_upload/download/delete/copy and folder_. Example: reports/2026.pdf.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

file
Object bytes for file_upload (PUT /{bucket}/{key}). a platform file Never inline bytes. Required for file_upload.
Optional.
Allowed values: a platform file, not the raw file bytes. Leave it empty when you do not need it.

list-type
ListObjectsV2 query list-type. Send 2. Used by bucket_search, file_list, folder_list. Example: 2.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

prefix
Key prefix filter for bucket_search, file_list, folder_list. Example: reports/.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

start-after
ListObjectsV2 start-after key for bucket_search. Example: reports/2025.pdf.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

max-keys
Max keys to return (1 to 1000) for bucket_search and file_list. Example: 100.
Optional.
Allowed values: a number. Default is 0.

versionId
Object versionId query for file_delete. Example: 3/L4kqtJl40Nr8X8gdRQBpUMLUo.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

delimiter
Delimiter for file_list / folder_list (usually /). Example: /.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

continuation-token
ListObjectsV2 continuation-token from a previous file_list response.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

acl
X-amz-acl on file_upload.  Example: private.
Optional.
Allowed values: private, public-read, public-read-write, authenticated-read, aws-exec-read, bucket-owner-read, or bucket-owner-full-control. Leave it empty when you do not need it.

storage_class
X-amz-storage-class on file_upload.  Example: STANDARD.
Optional.
Allowed values: STANDARD, REDUCED_REDUNDANCY, STANDARD_IA, ONEZONE_IA, INTELLIGENT_TIERING, GLACIER, DEEP_ARCHIVE, or GLACIER_IR. Leave it empty when you do not need it.

server_side_encryption
X-amz-server-side-encryption on file_upload.  Example: AES256.
Optional.
Allowed values: AES256, aws:kms, or aws:kms:dsse. Leave it empty when you do not need it.

tagging
X-amz-tagging on file_upload: URL-encoded key=value pairs. Example: project=alpha&env=prod.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

cache_control
Cache-Control header on file_upload. Example: max-age=3600.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

content_disposition
Content-Disposition header on file_upload. Example: attachment; filename="report.pdf".
Optional.
Allowed values: any text. Leave it empty when you do not need it.

content_encoding
Content-Encoding header on file_upload. Example: gzip.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. Success {status, http_status, data, file?}. Secrets redacted. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Ok on success.
Required.
Allowed values: any text.

http_status
Upstream HTTP status.
Optional.
Allowed values: a number. Default is 0.

data
Parsed JSON body or text.
Optional.
Allowed values: an object. Default is an empty object.

file
Downloaded or converted bytes. a platform file Never inline bytes or base64 as the stored type.
Optional.
Allowed values: a platform file, not the raw file bytes. Leave it empty when you do not need it.

Settings

operation
Official HTTP verb for this invoke. listen/webhook_listen are ingress, use a workflow message event.
Required.
Allowed values: bucket_create, bucket_delete, bucket_list, bucket_search, file_copy, file_delete, file_download, file_list, file_upload, folder_create, folder_delete, folder_list, or listen. Default is bucket_create.

Secret Access Key
AWS secret access key used to sign SigV4. StudioQuack secret binding. Never log.
Required.
Allowed values: the secret value.

Session Token
Optional STS session token (x-amz-security-token). Empty for long-lived keys. StudioQuack secret binding. Never log.
Optional.
Allowed values: the secret value. Leave it empty when you do not need it.

Access Key Id
AWS access key ID used as the SigV4 credential. StudioQuack secret. Never logged.
Required.
Allowed values: the secret value.

region
Signing and path-style endpoint region (us-east-1, …). Host is s3.{region}.amazonaws.com.
Required.
Allowed values: any text. Default is us-east-1.

file
Default upload/convert/sign source. a platform file Never inline bytes or base64 as the stored type.
Optional.
Allowed values: a platform file, not the raw file bytes. Leave it empty when you do not need it.

Timeout Seconds
Connect+read timeout seconds. Default 60.
Optional.
Allowed values: a number. Default is 60.

bucket
Default S3 bucket when INPUT bucket is empty. Example: invoices-prod.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
