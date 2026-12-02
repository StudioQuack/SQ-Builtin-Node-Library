MICROSOFT SHAREPOINT

What this node is for

Use Microsoft SharePoint for Microsoft Graph SharePoint. Base https://graph.microsoft.com/v1.0.

How it works

Prefer Sites.Selected. The node sends access_token on the Authorization header, using the prefix
Bearer. Calls go to https://graph.microsoft.com/v1.0. Choose the operation in settings, or send
operation on the input to override it for one run. Fill the fields that operation needs. Secrets
stay in settings. Do not put them on the input.

Operations

file_download
The call is GET /sites/{site_id}/drive/items/{item_id}/content. Required on this operation:
site_id, item_id.

file_upload
The call is PUT /sites/{site_id}/drive/root:/{filename}:/content. Required on this operation:
site_id, filename, file.

file_update
The call is PATCH /sites/{site_id}/drive/items/{item_id}. Required on this operation: site_id,
item_id. Body fields: name.

item_create
The call is POST /sites/{site_id}/lists/{list_id}/items. Required on this operation: site_id,
list_id. Body fields: fields.

item_get
The call is GET /sites/{site_id}/lists/{list_id}/items/{item_id}. Required on this operation:
site_id, list_id, item_id. Query fields: $expand, $select.

item_list
The call is GET /sites/{site_id}/lists/{list_id}/items. Required on this operation: site_id,
list_id. Query fields: $top, $skiptoken, $expand, $select, $filter.

item_update
The call is PATCH /sites/{site_id}/lists/{list_id}/items/{item_id}. Required on this operation:
site_id, list_id, item_id. Body fields: fields.

item_delete
The call is DELETE /sites/{site_id}/lists/{list_id}/items/{item_id}. Required on this operation:
site_id, list_id, item_id.

list_get
The call is GET /sites/{site_id}/lists/{list_id}. Required on this operation: site_id, list_id.

list_list
The call is GET /sites/{site_id}/lists. Required on this operation: site_id.

Input port: input

This port is required. Send one object. One Microsoft SharePoint official API call. Delivered as
inputVariables.input. Set operation plus the path/query/body fields that operation lists in the
catalog. Do not put secrets on this port. Example: {"operation":"file_download"}.

operation
Which official Graph call to run. Accepted values: file_download or file_upload or file_update
or item_create or item_get or item_list or item_update or item_delete or list_get or list_list.
Example: item_create.
Required. Text. The stored default is file_download.
Allowed values: file_download or file_upload or file_update or item_create or item_get or
item_list or item_update or item_delete or list_get or list_list.

site_id
SharePoint site id (hostname,siteId,webId) for every path. Example:
contoso.sharepoint.com,guid,guid. Config site_id is used when input is empty.
Optional. Text.
Allowed values: text, as described above.

item_id
Drive item id (file_) or list item id (item_get/update/delete). Example:
01BYE5RZ6QN3ZWBTUFOFD3GSPGOHDJD36K.
Optional. Text.
Allowed values: text, as described above.

filename
Server-relative file name for file_upload PUT /root:/{filename}:/content. Example:
Reports/q1.xlsx.
Optional. Text.
Allowed values: text, as described above.

file
File bytes for file_upload. Platform file list [{mime_type, source, data, name}]. Sent as the
raw PUT body (application/octet-stream).
Optional. A file.
Allowed values: a file, as described above.

name
New drive-item name for file_update (PATCH item). Example: Q1-final.xlsx.
Optional. Text.
Allowed values: text, as described above.

list_id
SharePoint list id (GUID) for item_ and list_get. Example: 22e03effrom 3 to 6effrom 4 to
424d-a1dfrom 3 to 92a337807c30.
Optional. Text.
Allowed values: text, as described above.

fields
Column values object for item_create and item_update (Graph fieldValueSet). Keys are internal
column names including Title. Example: {"Title":"Widget","Color":"Purple"}.
Optional. An object.
Allowed values: an object, as described above.

$top
Page size for item_list. Positive integer. Graph default 200. Example: 50.
Optional. A number.
Allowed values: a number, as described above.

$skiptoken
odata.nextLink skip token from a previous item_list. Example: 200.
Optional. Text.
Allowed values: text, as described above.

$expand
OData $expand for item_get and item_list. EXACT common: fields or fields($select=Title,Color).
Example: fields.
Optional. Text.
Allowed values: text, as described above.

$select
OData $select for item_get and item_list. Comma-separated list item properties. Example:
id,createdDateTime,fields.
Optional. Text.
Allowed values: text, as described above.

$filter
OData $filter for item_list. Example: fields/Title eq 'Widget'.
Optional. Text.
Allowed values: text, as described above.

Output port: output

You receive one object on this port. Handler result object. Success: status='ok', http_status,
data (parsed JSON). Example: {"status":"ok","http_status":200,"data":{}}. A failed call raises
an error the workflow can catch on an error boundary.

status
Present on HTTP 2xx. The only accepted value is 'ok'. Example: 'ok'.
Optional. Text.
Allowed values: ok.

http_status
Provider HTTP status code. Example: 200.
Optional. A number.
Allowed values: a number, as described above.

data
Parsed JSON body from the official API, or the raw string when not JSON. Example: {}.
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. Default official API call for this instance when input.operation
is blank. Accepted values: file_download, file_upload, file_update, item_create, item_get,
item_list, item_update, item_delete, list_get, list_list. Default: file_download. Example:
file_download.
Required. A choice. The stored default is file_download.
Allowed values: file_download, file_upload, file_update, item_create, item_get, item_list,
item_update, item_delete, list_get, list_list.

Access Token
The stored name is access_token. Provider credential for auth.type=bearer (configKey
access_token). REQUIRED secret, a secret stored on the node binding only; never put this on
input. Never logged. Example: 'redacted-token'.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Site Id
The stored name is site_id. Default site id (hostname,siteId,webId). Example:
'contoso.sharepoint.com,guid,guid'.
Optional. Text.
Allowed values: text, as described above.

Timeout (seconds)
The stored name is timeout_seconds. Connect+read timeout for the official HTTPS call. Positive
integer. Blank/0/negative becomes 25. Example: 25.
Optional. A number. The stored default is 25.
Allowed values: a number, as described above.

When the call fails

On success, status is ok. data is the payload when the operation returns one. http_status is
present when the call used HTTP, and it is absent for work that stays inside the workflow. A
failed call raises an error the workflow can catch on an error boundary. Look for INVALID_INPUT
when a required field is missing or a value is not allowed, AUTH_FAILED when the credential was
rejected, RATE_LIMITED when the service is throttling, HTTP_ followed by the status when the
service returned an error status, REQUEST_FAILED when the call could not be completed. The error
does not include secrets. Check the operation, the required fields for that operation, the
credential, and the identifiers the call needs, such as an id or a host. If the service returns
a message inside data, read that message before you retry. If the status is unauthorized or
forbidden, replace the credential in settings. Do not paste it into the input.
