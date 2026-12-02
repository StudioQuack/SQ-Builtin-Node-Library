AZURE BLOB

What this node is for
This node creates, reads, lists, and deletes containers and blobs in one Azure Storage account. It calls the Blob service REST API. The node is written for service version 2026-06-06.

How it works
Set the storage account name and a SAS token. The host is https://ACCOUNT.blob.core.windows.net. Choose an operation, then send the container and, for a single blob, the blob name.

Put the SAS token in the setting, with no leading question mark. This node sends that value in the Authorization header and does not add a scheme in front of it. It does not build a Shared Key signature. Azure documents Put Blob authorization as Shared Key, Microsoft Entra, or a SAS on the request URL. This node sends the token in the Authorization header.

blob_create is an HTTP PUT to /container/blob. It sends x-ms-blob-type and x-ms-blob-content-type. The input has no separate file field. blob_get can return the downloaded bytes as a file reference on the output.

A successful call returns status, http_status, data, and sometimes file. A failed call raises a workflow error. Secrets are removed from the message.

Input port: input
This port is required. Send one object.

operation
Which Blob call to run. Optional here. When you set it, it overrides the Operation setting.
Allowed values: blob_create, blob_delete, blob_get, blob_list, container_create, container_delete, container_get, container_list.

container
The container name. Required for every operation except container_list. You can also set it in the settings.
Allowed values: a container name. Example: invoices.

blob
The blob name inside the container. Required for blob_create, blob_get, and blob_delete.
Allowed values: a blob path. Example: 2026/report.pdf.

prefix
Limits blob_list to names that start with this text. Optional. Sent as a query parameter.
Allowed values: a name prefix. Example: 2026/. Leave it empty to list the whole container.

marker
The continuation marker from a previous blob_list response. Optional.
Allowed values: the marker string from the previous page. Leave it empty on the first page.

blob_type
The header x-ms-blob-type for blob_create. Azure requires this header when you create a blob. The type cannot be changed later. Create the blob again only after you delete it.
Allowed values: BlockBlob, PageBlob, AppendBlob. Use BlockBlob for a normal file upload. You can set the same value in the settings.

content_type
The header x-ms-blob-content-type for blob_create. Optional.
Allowed values: a media type. Example: application/pdf. You can set the same value in the settings.

Output port: output
You receive this object when the call succeeds.

status
The success flag. This field is required on the output.
Allowed values: the word ok.

http_status
The HTTP status code from Blob Storage.
Allowed values: a number. Success is a code in the 200 range.

data
The parsed body, or text when the body is not JSON. List calls return the container listing, including a next marker when the page is incomplete.
Allowed values: an object or text.

file
The downloaded bytes for a get, as a file reference another node can use. The bytes are not inlined in the workflow data.
Allowed values: a file reference, or empty when the operation does not return a file.

Settings

Operation
Which Blob call this instance runs. Required. An operation on the input overrides this value.
Default: blob_create.
Allowed values: blob_create, blob_delete, blob_get, blob_list, container_create, container_delete, container_get, container_list.

Sas Token
The shared access signature. Required. Store it as a secret. Paste the query string without a leading question mark. The node places this value in the Authorization header and does not log it.
Allowed values: a service SAS, account SAS, or user-delegation SAS string.

Account Name
The storage account name used in the host. Required.
Allowed values: the account name only, without a scheme or domain.

Content Type
The same content type as the input field content_type. Optional.
Allowed values: a media type. Example: application/pdf.

Blob Type
The same blob type as the input field blob_type. Optional.
Allowed values: BlockBlob, PageBlob, AppendBlob.

Container
The same container name as the input field. Optional here. The operation still requires a container name except for container_list.
Allowed values: a container name.

Blob
The same blob name as the input field. Optional here. blob_create, blob_get, and blob_delete still require a blob name.
Allowed values: a blob path.

Marker
The same continuation marker as the input field. Optional.
Allowed values: a marker string, or empty.

Prefix
The same name prefix as the input field. Optional.
Allowed values: a prefix, or empty.

Timeout Seconds
How long to wait for the connection and the response. Optional.
Default: 60.
Allowed values: a number of seconds.

When the call fails
The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED.

Check the account name, the SAS token, and that the SAS allows the operation you chose. Azure also expects the x-ms-version header on authorized calls. This node is aimed at service version 2026-06-06. blob_create needs container, blob, and a blob type. A SAS that Azure only accepts on the query string will be rejected, because this node sends it in the Authorization header. A missing container or blob name fails before the request is useful. If a list is incomplete, call blob_list again with marker.
