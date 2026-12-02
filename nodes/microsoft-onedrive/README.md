MICROSOFT ONEDRIVE

What this node is for

Use Microsoft OneDrive for Microsoft Graph Files (OneDrive). Canonical OneDrive node (also
listed under Files & Documents, one node).

How it works

Chunked upload >4 MiB uses createUploadSession (upload session URL is returned in data). Secrets
never appear on output. The node sends access_token on the Authorization header, using the
prefix Bearer. Calls go to https://graph.microsoft.com/v1.0. Choose the operation in settings,
or send operation on the input to override it for one run. Fill the fields that operation needs.
Secrets stay in settings. Do not put them on the input. The listen operation is different. The
node waits for the vendor to call in, and that callback starts the workflow. Set the webhook key
for that mode.

Operations

copy
The call is POST /me/drive/items/{item_id}/copy. Required on this operation: item_id. Body
fields: parentReference, name.

delete
The call is DELETE /me/drive/items/{item_id}. Required on this operation: item_id.

download
The call is GET /me/drive/items/{item_id}/content. Required on this operation: item_id.

get
The call is GET /me/drive/items/{item_id}. Required on this operation: item_id.

rename
The call is PATCH /me/drive/items/{item_id}. Required on this operation: item_id. Body fields:
name.

search
The call is GET /me/drive/root/search(q='{q}'). Required on this operation: q.

share
The call is POST /me/drive/items/{item_id}/createLink. Required on this operation: item_id. Body
fields: type, scope.

upload
The call is PUT /me/drive/root:/{filename}:/content. Required on this operation: filename, file.

create_folder
The call is POST /me/drive/items/{parent_id}/children. Required on this operation: parent_id.
Body fields: name, folder, @microsoft.graph.conflictBehavior.

list_children
The call is GET /me/drive/items/{item_id}/children. Required on this operation: item_id.

listen
This operation waits for an inbound webhook. It does not send an outbound request. Put the
webhook key in settings so the callback is routed to this node. The input port is not what
starts the run.

Input port: input

This port is required. Send one object. One Microsoft OneDrive official API call. Delivered as
inputVariables.input. Set operation plus the path/query/body fields that operation lists in the
catalog. Do not put secrets on this port. Example: {"operation":"copy"}.

operation
Which official HTTP verb to run. Overrides instance operation when non-blank. Accepted values:
'copy', 'delete', 'download', 'get', 'rename', 'search', 'share', 'upload', 'create_folder',
'list_children', 'listen'. listen (:listen role) is configured on the node via webhook_key (the
webhook key) for inbound webhooks (blocks the canvas input port). Example: 'copy'.
Optional. Text. The stored default is copy.
Allowed values: copy', 'delete', 'download', 'get', 'rename', 'search', 'share', 'upload',
'create_folder', 'list_children', 'listen.

item_id
Drive item id for get/delete/download/rename/share/copy/list_children. Example:
01BYE5RZ6QN3ZWBTUFOFD3GSPGOHDJD36K.
Optional. Text.
Allowed values: text, as described above.

parentReference
copy destination. Official: {"driveId":"...","id":"<folder item id>"}.
Optional. An object.
Allowed values: an object, as described above.

name
New name for rename / copy, or folder name for create_folder. Example: Q1.xlsx.
Optional. Text.
Allowed values: text, as described above.

q
Search query for search GET /me/drive/root/search(q='{q}'). Example: invoice.
Optional. Text.
Allowed values: text, as described above.

type
createLink type for share. Accepted values: view or edit or embed. Example: view.
Optional. Text.
Allowed values: view or edit or embed.

scope
createLink scope for share. Accepted values: anonymous or organization. Example: organization.
Optional. Text.
Allowed values: anonymous or organization.

filename
Server-relative path for upload. Example: Documents/notes.txt.
Optional. Text.
Allowed values: text, as described above.

file
File bytes for upload. Platform file list. Sent as the raw PUT body to
/me/drive/root:/{filename}:/content.
Optional. A file.
Allowed values: a file, as described above.

parent_id
Parent folder item id for create_folder. Use root item id for the drive root.
Optional. Text.
Allowed values: text, as described above.

folder
create_folder: empty object {} marks a folder (official Graph). Example: {}.
Optional. An object.
Allowed values: an object, as described above.

@microsoft.graph.conflictBehavior
create_folder conflict behavior. Accepted values: fail or replace or rename. Example: rename.
Optional. Text.
Allowed values: fail or replace or rename.

Output port: output

You receive one object on this port. Handler result object. Success: status='ok', http_status,
data (parsed JSON). Example: {"status":"ok","http_status":200,"data":{}}. Inbound webhook events
(:listen) emit normalized event data on output. A failed call raises an error the workflow can
catch on an error boundary.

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
is blank. Accepted values: copy, delete, download, get, rename, search, share, upload,
create_folder, list_children, listen. Default: copy. Selecting listen (:listen role) reveals
webhook_key (the webhook key) and provider verification fields (client_state), blocks the canvas
input port, and starts the workflow when a webhook arrives or Activity MESSAGE Boundary Event.
Example: copy.
Required. A choice. The stored default is copy.
Allowed values: copy, delete, download, get, rename, search, share, upload, create_folder,
list_children, listen (Listen (Incoming)).

Access Token
The stored name is access_token. Provider credential for auth.type=bearer (configKey
access_token). REQUIRED secret, a secret stored on the node binding only; never put this on
input. Never logged. Example: 'redacted-token'.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Timeout (seconds)
The stored name is timeout_seconds. Connect+read timeout for the official HTTPS call. Positive
integer. Blank/0/negative becomes 25. Example: 25.
Optional. A number. The stored default is 25.
Allowed values: a number, as described above.

Webhook Key
The stored name is webhook_key. Engine Webhook API Key binding (the webhook key) routing inbound
HTTP webhooks to this node.
Optional. A webhook key.
Allowed values: a webhook key, as described above.
The form shows this when the operation is listen. Use this when the operation is a listen
operation. It routes the inbound call to this node.

Graph Client State
The stored name is client_state. Microsoft Graph subscription clientState verified against
inbound value[].clientState. Never logged.
Optional. A secret.
Allowed values: a secret, as described above.
The form shows this when the operation is listen. This is a secret. Keep it in settings. Do not
send it on the input, and do not expect it in the output.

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
