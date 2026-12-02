AZURE BLOB

What this node is for
This node creates, reads, lists, and deletes block, page, or append blobs, and creates, reads, lists, and deletes containers, in one Azure Storage account.

How it works
Calls go to https:// and the account name .blob.core.windows.net. Create blob is PUT / and the container / and the blob. Delete blob and get blob use that same path. List blobs is GET on the container with restype=container and comp=list. Container create, delete, and get use the container path with restype=container. Container list is GET / with comp=list.

The Put Blob page requires an Authorization header and x-ms-version, and it requires x-ms-blob-type. The examples on that page use Shared Key in Authorization. A shared access signature is documented as delegated access, normally carried on the request address.

This node does not compute a Shared Key signature. It takes the SAS token, without a leading question mark, and sends that value as the Authorization header. That is how the node is defined. It also sends x-ms-blob-type and x-ms-blob-content-type on create. The node is described as service version 2026-06-06. The operation list does not show a separate x-ms-version header.

Create does not have a file field. You can set the container, the blob name, the blob type, and the content type. You cannot attach bytes on this node.

There is no webhook listener.

If the input leaves operation blank, the operation setting is used. Container, blob, prefix, marker, blob type, and content type exist on the input and as settings. Use the input when the value changes each run.

Input port: input
This port is required. Send one object. Do not put the SAS token on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: blob_create, blob_delete, blob_get, blob_list, container_create, container_delete, container_get, container_list.

container
The container name. Optional on the port. Required for every call except container_list.
Allowed values: a container name, such as invoices.

blob
The blob name. Optional on the port. Required for blob_create, blob_get, and blob_delete.
Allowed values: the blob name, such as 2026/report.pdf.

prefix
Only blobs whose names start with this text. Optional. Sent on blob_list.
Allowed values: text, such as 2026/.

marker
The next page of a blob list. Optional. Sent on blob_list.
Allowed values: the marker from the previous list. Leave it empty for the first page.

blob_type
The kind of blob to create. Optional. Sent as x-ms-blob-type on blob_create. Put Blob requires this header.
Allowed values: BlockBlob, PageBlob, or AppendBlob.

content_type
The content type stored on the blob. Optional. Sent as x-ms-blob-content-type on blob_create.
Allowed values: a content type, such as application/pdf.

Output port: output
You receive this object when the call succeeds. Secrets are never included.

status
Whether the call succeeded. This field is required on the port.
Allowed values: the exact word ok.

http_status
The status code from Azure Storage.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body, or the text of the response.
Allowed values: an object.

file
Bytes from a download, when the call returns a file. Optional.
Allowed values: a file reference. The bytes are not stored inline in this field.

Settings

Operation
Required. The call used when input operation is blank. Default blob_create.
Allowed values: blob_create, blob_delete, blob_get, blob_list, container_create, container_delete, container_get, container_list.

Sas Token
Required. The service or user-delegation SAS, without a leading question mark. This node sends it as the Authorization header. It does not sign with Shared Key. Never log it.
Allowed values: the SAS query text from Azure, without the leading question mark.

Account Name
Required. The storage account name. It becomes the host account.blob.core.windows.net.
Allowed values: the storage account name.

Content Type
Optional. A stored content type for blob_create, sent as x-ms-blob-content-type when you keep it on the node.
Allowed values: a content type, such as application/pdf, or empty.

Blob Type
Optional. A stored blob type for blob_create.
Allowed values: BlockBlob, PageBlob, or AppendBlob, or empty.

Container
Optional. A stored container name.
Allowed values: a container name, or empty.

Blob
Optional. A stored blob name for create, get, and delete.
Allowed values: a blob name, or empty.

Marker
Optional. A stored continuation marker for blob_list.
Allowed values: a marker, or empty.

Prefix
Optional. A stored name prefix for blob_list.
Allowed values: text, or empty.

Timeout Seconds
Optional. How long to wait for connect and read. Default 60.
Allowed values: a number of seconds.

When the call fails
Success sets status to ok. A failure raises an error the workflow can catch, and the SAS token is removed from the message.

INVALID_INPUT means the container or blob name is missing, or blob_type is not BlockBlob, PageBlob, or AppendBlob.

AUTH_FAILED means Azure rejected the Authorization header. The Put Blob page expects Shared Key or another scheme it documents, and it expects a SAS on the request address when you use a SAS. This node puts the SAS text in the Authorization header instead. A 403 usually means that header was not accepted, or the SAS does not allow the operation.

RATE_LIMITED means Azure asked you to slow down.

A name that starts with HTTP_ and a status number means Azure returned an error status. Read http_status. Missing x-ms-version is a common storage error. This node's operation list does not add that header itself.

REQUEST_FAILED means the call did not finish, such as a timeout.
