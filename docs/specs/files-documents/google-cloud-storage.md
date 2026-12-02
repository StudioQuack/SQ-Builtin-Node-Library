GOOGLE CLOUD STORAGE

What this node is for
This node creates, reads, lists, updates, and deletes buckets, and creates, reads, lists, updates, and deletes objects, through the Cloud Storage JSON API v1. The token is minted outside this node. The caller needs the IAM permission for that call.

How it works
Calls go to https://storage.googleapis.com/storage/v1. The token is sent as a bearer token. Bucket create is POST /b with a project query. Bucket list is GET /b with the project. Bucket get and delete use /b/ and the bucket. Bucket update is PATCH on that path.

Object list is GET /b/ and the bucket /o. Object get is GET /b/ and the bucket /o/ and the object name. Send alt media on get when you want the bytes rather than the metadata. Object delete is DELETE on that path. Object update is PATCH of contentType and metadata.

Object create is the exception to read carefully. The Cloud Storage insert page says the upload address is https://storage.googleapis.com/upload/storage/v1/b/ and the bucket /o, and that uploadType media sends only the object bytes. It also says a metadata-only request is not allowed. This node does not call that upload host. It posts to https://storage.googleapis.com/storage/v1/b/ and the bucket /o, with uploadType and name on the query, and a JSON body of name, contentType, and metadata. There is no file field. The node only accepts uploadType media. That is how the node is defined, and it does not match a data upload on the insert page.

If the input leaves operation blank, the operation setting is used. A blank project uses the project setting. A blank bucket uses the bucket setting.

There is no webhook listener.

Input port: input
This port is required. Send one object. Do not put the token on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: bucket_create, bucket_delete, bucket_get, bucket_list, bucket_update, object_create, object_delete, object_get, object_list, object_update.

name
The bucket name on bucket_create, or the object name on object_create. Optional on the port. Required for object_create. Bucket create sends it in the body.
Allowed values: a bucket name or an object name.

bucket
The bucket. Optional on the port. Required for bucket delete, get, and update, and for every object call. A blank input uses the bucket setting.
Allowed values: the bucket name.

project
The project id or number. Optional on the port. Required for bucket_create and bucket_list. A blank input uses the project setting. Also sent as a query on bucket_list together with pageToken, prefix, and maxResults when those are set.
Allowed values: the GCP project id or number.

location
Where the bucket lives. Optional. Sent on bucket_create and bucket_update.
Allowed values: a location name the API accepts, such as a region.

storageClass
The bucket storage class. Optional. Sent on bucket_create and bucket_update.
Allowed values: text the API accepts for storageClass.

pageToken
The next page. Optional. Sent on bucket_list and object_list.
Allowed values: the token from the previous list. Leave it empty for the first page.

iamConfiguration
Bucket IAM settings on an update. Optional. The port type is text. Sent on bucket_update.
Allowed values: text that carries the IAM configuration object. Uniform bucket-level access is set here when you need it.

uploadType
How object_create should upload. Optional. The node default is media, and media is the only value it accepts. Sent as a query on object_create.
Allowed values: media. The insert page also documents multipart and resumable. This node does not send those.

object
The object name in the path. Optional on the port. Required for object_delete, object_get, and object_update.
Allowed values: the object name. Encode it the way the JSON API expects when the name contains a slash.

alt
What object_get returns. Optional. Sent on object_get.
Allowed values: text. Send media to download the bytes. Leave it empty to get object metadata.

prefix
Only names that begin with this text. Optional. Sent on object_list. Also sent on bucket_list when set.
Allowed values: text.

delimiter
How to group object names. Optional. Sent on object_list.
Allowed values: text. A slash groups one level of prefixes.

maxResults
How many object names to return. Optional. The port type is text. Sent on object_list, and on bucket_list when set.
Allowed values: a number written as text.

contentType
The object content type. Optional. Sent on object_update, and on object_create in the body and as a query when set.
Allowed values: a content type, such as application/pdf.

metadata
Custom object metadata. Optional. Sent on object_update and object_create.
Allowed values: an object of keys and values.

startOffset
Where an object list starts. Optional. Sent on object_list.
Allowed values: text. Names that sort at or after this value are included.

endOffset
Where an object list stops. Optional. Sent on object_list.
Allowed values: text. Names that sort before this value are included.

matchGlob
A name pattern for the object list. Optional. Sent on object_list.
Allowed values: a glob the list API accepts. Do not rely on this node to upload the object. This field only filters the list.

Output port: output
You receive this object when the call succeeds. Secrets are never included.

status
Whether the call succeeded. This field is required on the port.
Allowed values: the exact word ok.

http_status
The status code from Cloud Storage.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body. An object get with alt media may put bytes here or on file, depending on the response.
Allowed values: an object.

file
Bytes when the call returns a file. Optional.
Allowed values: a file reference. The bytes are not stored inline in this field.

Settings

Operation
Required. The call used when input operation is blank. Default bucket_create.
Allowed values: bucket_create, bucket_delete, bucket_get, bucket_list, bucket_update, object_create, object_delete, object_get, object_list, object_update.

Access Token
Required. An OAuth access token minted outside this node. Sent as a bearer token. Never log it. The identity needs storage.objects.create to insert an object, and storage.objects.delete to overwrite one. Bucket calls need the matching bucket permissions.
Allowed values: a token that can call Cloud Storage.

GCP project
Optional. Used when the input project is empty, for bucket_create and bucket_list.
Allowed values: the project id or number, or empty.

Default bucket
Optional. Used when the input bucket is empty.
Allowed values: a bucket name, or empty.

Timeout Seconds
Optional. How long to wait for connect and read. Default 60.
Allowed values: a number of seconds.

When the call fails
Success sets status to ok. A failure raises an error the workflow can catch, and the token is removed from the message.

INVALID_INPUT means project, bucket, name, or object is missing, or uploadType is not media.

AUTH_FAILED means the token was rejected or the identity lacks the IAM permission. Object create on the insert page needs storage.objects.create.

RATE_LIMITED means Cloud Storage asked you to slow down.

A name that starts with HTTP_ and a status number means Cloud Storage returned an error status. Read http_status. A 400 on object create is likely because this node posts JSON to the JSON API host instead of posting bytes to the upload host. Use object_update when you only need to change metadata on an object that already exists.

REQUEST_FAILED means the call did not finish, such as a timeout.
