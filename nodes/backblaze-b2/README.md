BACKBLAZE B2

What this node is for

Backblaze B2 Native API v4 (current as of April 2025; /b2api/v4). Official API https://www.backblaze.com/apidocs/introduction-to-the-b2-native-api.

How it works

Calls go to https://api.backblazeb2.com/b2api/v4. The node sends the header Authorization set to the application_key setting, with no scheme added in front. Store it as a secret. It is never logged. Pick an operation, then send the fields that operation needs. Backblaze's current Native API is version 4. Application keys authenticate the account. Most calls use the API address returned when the account is authorized. That address looks like https://apiNNN.backblazeb2.com, where NNN is the cluster number. A 401 with bad_auth_token or expired_auth_token means you should authorize the account again. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

bucket_list
POST /b2_list_buckets. Also sends accountId.

bucket_create
POST /b2_create_bucket. Requires bucketName. Also sends accountId and bucketType.

file_upload
POST /b2_get_upload_url. Requires bucketId.

file_download
GET /b2_download_file_by_id. Requires fileId. Query fields: fileId.

file_delete
POST /b2_delete_file_version. Requires fileId and fileName.

file_list
POST /b2_list_file_names. Requires bucketId. Also sends prefix and maxFileCount.

hide_file
POST /b2_hide_file. Requires bucketId and fileName.

get_download_auth
POST /b2_get_download_authorization. Requires bucketId. Also sends fileNamePrefix and validDurationInSeconds.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets on this port.

operation
Overrides config operation. Accepted: bucket_list, bucket_create, file_upload, file_download, file_delete, file_list, hide_file, get_download_auth.
Optional.
Allowed values: text.

accountId
B2 account id for bucket_list / bucket_create. Usually from b2_authorize_account.
Optional.
Also sent on bucket_list and bucket_create.
Allowed values: text.

bucketName
Bucket name for bucket_create. Example: invoices-prod.
Optional on the form. Required for bucket_create.
Allowed values: text.

bucketType
bucket_create type. EXACT: allPrivate, allPublic.
Optional.
Also sent on bucket_create.
Allowed values: text.

bucketId
Bucket id for file_upload / file_list / hide_file / get_download_auth.
Optional on the form. Required for file_upload, file_list, hide_file, and get_download_auth.
Allowed values: text.

fileId
File id for file_download / file_delete.
Optional on the form. Required for file_download and file_delete.
Allowed values: text.

fileName
File name for file_delete / hide_file.
Optional on the form. Required for file_delete and hide_file.
Allowed values: text.

prefix
prefix goes in the request body for file_list.
Optional.
Also sent on file_list.
Allowed values: text.

maxFileCount
maxFileCount goes in the request body for file_list.
Optional.
Also sent on file_list.
Allowed values: a number.

fileNamePrefix
fileNamePrefix goes in the request body for get_download_auth.
Optional.
Also sent on get_download_auth.
Allowed values: text.

validDurationInSeconds
validDurationInSeconds goes in the request body for get_download_auth.
Optional.
Also sent on get_download_auth.
Allowed values: a number.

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
Optional.
Allowed values: a file reference. The file bytes stay in the file store.

Settings

Operation
Official HTTP verb for this invoke. listen/webhook_listen are ingress. use a workflow message event.
Required.
Default: bucket_list.
Allowed values: bucket_list, bucket_create, file_upload, file_download, file_delete, file_list, hide_file, get_download_auth.

Application Key
B2 authorizationToken from b2_authorize_account (minted outside StudioQuack). Sent as Authorization. Native API only.
Required.
Allowed values: a secret value. It is never logged.

Timeout Seconds
Connect+read timeout seconds. Default 60.
Optional.
Default: 60.
Allowed values: a number.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later.
