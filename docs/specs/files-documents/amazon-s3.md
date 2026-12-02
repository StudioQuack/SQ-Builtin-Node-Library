AMAZON S3

What this node is for
This node creates and deletes buckets, lists buckets, lists objects, and uploads, downloads, copies, and deletes objects in Amazon S3. A folder here is a key prefix, not a separate S3 resource. You own the bucket and the IAM policy.

How it works
Calls use path-style addresses on https://s3. and the region .amazonaws.com. The default region is us-east-1. Each call is signed with AWS Signature Version 4 for the service s3. Set the access key id and the secret access key. If the keys are temporary, also set the session token. That token is sent as x-amz-security-token when it is not empty.

Bucket create is PUT / and the bucket name. Bucket delete is DELETE on that path. Bucket list is GET / with no bucket. Object and folder calls use / and the bucket / and the key. Search and list are GET on the bucket with ListObjectsV2 query fields. The list page I opened uses list-type 2, prefix, start-after, max-keys, delimiter, and continuation-token. Send list-type 2 for those lists.

Upload is PUT of the file bytes. Download is GET and can return a file reference on the output. Copy is PUT with the header x-amz-copy-source set to the source path. Delete is DELETE. A folder create is PUT of the key. A folder delete is DELETE of the key. A folder list is the same list call with a delimiter.

Listen does not call S3 and it cannot long-poll a bucket. It is an inbound event. This node has no webhook key setting. Configure the bucket notification in AWS if you want events.

If the input leaves operation blank, the operation setting is used. If the input leaves bucket blank, the bucket setting is used.

Input port: input
This port is required. Send one object. Do not put the keys on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: bucket_create, bucket_delete, bucket_list, bucket_search, file_copy, file_delete, file_download, file_list, file_upload, folder_create, folder_delete, folder_list, listen.

from_path
The copy source. Optional on the port. Required for file_copy. Sent as x-amz-copy-source.
Allowed values: a path such as /invoices-prod/old.pdf. URL-encode the key when it needs encoding.

bucket
The bucket name. Optional on the port. Required for every call except bucket_list and listen. A blank input uses the bucket setting.
Allowed values: an S3 bucket name, such as invoices-prod.

key
The object key. Optional on the port. Required for file upload, download, delete, and copy, and for folder create and delete.
Allowed values: the key, such as reports/2026.pdf. For a folder, use the prefix you want, usually ending in a slash.

file
The object bytes for an upload. Optional on the port. Required for file_upload. A blank input can use the file setting.
Allowed values: a file the workflow already holds. Do not paste the bytes into the field.

list-type
Which list API to use. Optional. Sent on bucket_search, file_list, and folder_list.
Allowed values: text. Send 2. That is ListObjectsV2, which is the list operation on the S3 page.

prefix
Only keys that begin with this text. Optional. Sent on bucket_search, file_list, and folder_list.
Allowed values: text, such as reports/.

start-after
Start listing after this key. Optional. Sent on bucket_search. S3 starts after this key. The list page says this is not supported on directory buckets.
Allowed values: a key, such as reports/2025.pdf.

max-keys
How many keys to return. Optional. Sent on bucket_search and file_list. The stored default is 0.
Allowed values: a number from 1 to 1000. S3 says the default list returns up to 1000 names and will not return more than max-keys.

versionId
Which object version to delete. Optional. Sent on file_delete.
Allowed values: the version id. Leave it empty to delete the current version.

delimiter
How to group keys into folders. Optional. Sent on file_list and folder_list.
Allowed values: text. A slash is the usual delimiter.

continuation-token
The next page of a list. Optional. Sent on file_list. S3 returns this as NextContinuationToken.
Allowed values: the token from the previous list. Leave it empty for the first page.

acl
The canned ACL on an upload. Optional. Sent as x-amz-acl on file_upload.
Allowed values: private, public-read, public-read-write, authenticated-read, aws-exec-read, bucket-owner-read, or bucket-owner-full-control.

storage_class
The storage class on an upload. Optional. Sent as x-amz-storage-class on file_upload.
Allowed values: STANDARD, REDUCED_REDUNDANCY, STANDARD_IA, ONEZONE_IA, INTELLIGENT_TIERING, GLACIER, DEEP_ARCHIVE, or GLACIER_IR.

server_side_encryption
Server-side encryption on an upload. Optional. Sent as x-amz-server-side-encryption on file_upload.
Allowed values: AES256, aws:kms, or aws:kms:dsse.

tagging
Object tags on an upload. Optional. Sent as x-amz-tagging on file_upload.
Allowed values: URL-encoded key and value pairs, such as project=alpha&env=prod.

cache_control
The Cache-Control header on an upload. Optional. Sent on file_upload.
Allowed values: text, such as max-age=3600.

content_disposition
The Content-Disposition header on an upload. Optional. Sent on file_upload.
Allowed values: text, such as attachment; filename="report.pdf".

content_encoding
The Content-Encoding header on an upload. Optional. Sent on file_upload.
Allowed values: text, such as gzip.

Output port: output
You receive this object when the call succeeds. Secrets are never included.

status
Whether the call succeeded. This field is required on the port.
Allowed values: the exact word ok.

http_status
The status code from S3.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body, or the text of the response when it is not JSON. List results are XML from S3, parsed into this object.
Allowed values: an object.

file
The downloaded bytes, when the call returns a file. Optional.
Allowed values: a file reference. The bytes are not stored inline in this field.

Settings

Operation
Required. The call used when input operation is blank. Default bucket_create.
Allowed values: bucket_create, bucket_delete, bucket_list, bucket_search, file_copy, file_delete, file_download, file_list, file_upload, folder_create, folder_delete, folder_list, listen.

Secret Access Key
Required. The AWS secret access key used to sign the call. Never log it.
Allowed values: the secret for the access key id.

Session Token
Optional. The STS session token for temporary keys. Leave it empty for a long-lived key. Never log it.
Allowed values: the session token, or empty.

Access Key Id
Required. The AWS access key id used as the signing credential. Never log it.
Allowed values: the access key id.

Region
Required. The region for signing and for the host. Default us-east-1. The host is s3. then the region .amazonaws.com.
Allowed values: an AWS region name, such as us-east-1.

File
Optional. A stored file used as the upload source when the input file is empty.
Allowed values: a file reference, or empty.

Timeout Seconds
Optional. How long to wait for connect and read. Default 60.
Allowed values: a number of seconds.

bucket
Optional. The bucket used when the input bucket is empty.
Allowed values: a bucket name, or empty.

When the call fails
Success sets status to ok. A download also fills file. A failure raises an error the workflow can catch, and the keys are removed from the message.

INVALID_INPUT means a bucket, key, file, or copy source is missing, list-type is not 2, or max-keys is outside 1 to 1000.

AUTH_FAILED means the signature was rejected. Check the access key, the secret, the region, and the session token. S3 also returns 403 when the IAM policy or the bucket policy does not allow the call.

RATE_LIMITED means S3 asked you to slow down.

A name that starts with HTTP_ and a status number means S3 returned an error status. 404 often means the bucket or key does not exist. A bucket delete fails while the bucket still has objects.

REQUEST_FAILED means the call did not finish, such as a timeout on a large upload. Raise Timeout Seconds for a big file.
