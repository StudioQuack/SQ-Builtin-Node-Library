BOX

What this node is for

Box Platform API 2.0. Docs: https://developer.box.com/reference/.

How it works

Use it for Box Platform API 2.0. files and folders. Calls go to https://api.box.com/2.0. The node sends an Authorization Bearer header using the access_token setting. Store that value as a secret. It is never logged. Pick an operation, then send the fields that operation needs. listen does not call the service. It waits for a workflow message on a message start, catch, or boundary event. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

copy_file
POST /files/{file_id}/copy. Requires file_id. Also sends parent and name.

delete_file
DELETE /files/{file_id}. Requires file_id.

download
GET /files/{file_id}/content. Requires file_id.

get_file
GET /files/{file_id}. Requires file_id. Query fields: fields.

search
GET /search. Requires query. Query fields: query, limit, and offset.

share_file
PUT /files/{file_id}. Requires file_id. Also sends shared_link. Query fields: fields.

upload
POST /files/content. Requires file. Also sends attributes.

create_folder
POST /folders. Requires name. Also sends parent.

get_folder
GET /folders/{folder_id}. Requires folder_id. Query fields: fields.

delete_folder
DELETE /folders/{folder_id}. Requires folder_id. Query fields: recursive.

share_folder
PUT /folders/{folder_id}. Requires folder_id. Also sends shared_link. Query fields: fields.

update_folder
PUT /folders/{folder_id}. Requires folder_id. Also sends parent and name.

listen
This does not call the service. It waits for a workflow message. Use a message start event, a message catch event, or a message boundary event.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets on this port.

operation
Official Box Platform API 2.0 verb. EXACT: copy_file, delete_file, download, get_file, search, share_file, upload, create_folder, get_folder, delete_folder, share_folder, update_folder, listen. Example: upload.
Optional.
Allowed values: text.

query
search query query. Example: contract.pdf.
Optional on the form. Required for search.
Allowed values: text.

name
File or folder name. copy_file, create_folder, update_folder body name. For upload put it inside attributes.name.
Optional on the form. Required for create_folder.
Also sent on copy_file, create_folder, and update_folder.
Allowed values: text.

file_id
Box file id for get/copy/delete/download/share. Example: 12345.
Optional on the form. Required for copy_file, delete_file, download, get_file, and share_file.
Allowed values: text.

folder_id
Box folder id for get/delete/share/update. Example: 0.
Optional on the form. Required for get_folder, delete_folder, share_folder, and update_folder.
Allowed values: text.

parent
Official parent folder object {id}. copy_file, create_folder, update_folder. Prefer parent_id.
Optional.
Also sent on copy_file, create_folder, and update_folder.
Allowed values: an object.

fields
Comma-separated fields query for get_file, share_file, get_folder, share_folder. Example: id,name,shared_link.
Optional.
Also sent on get_file, share_file, get_folder, and share_folder.
Allowed values: text.

limit
search query limit. Example: 20.
Optional.
Also sent on search.
Allowed values: a number.

offset
search query offset. Example: 0.
Optional.
Also sent on search.
Allowed values: a number.

shared_link
share_file / share_folder body shared_link. Example: {"access":"open","password":null}.
Optional.
Also sent on share_file and share_folder.
Allowed values: an object.

recursive
delete_folder query recursive. true deletes contents. Example: true.
Optional.
Also sent on delete_folder.
Allowed values: true or false.

file
upload multipart part file (bytes). Official host upload.box.com. Max 50 MB for this endpoint; larger files need chunked upload (not implemented).
Optional on the form. Required for upload.
Allowed values: a file reference. The file bytes stay in the file store.

attributes
upload multipart part attributes (JSON). Official: {name, parent:{id}}. Must be sent before file.
Optional.
Also sent on upload.
Allowed values: an object.

jwt_public_key_id
Box JWT public key id (kid) for jwt_app auth.
Optional.
Allowed values: text.

jwt_passphrase
Passphrase for the Box JWT private key. Never log.
Optional.
Allowed values: text.

Output port: output

You receive this object when the call succeeds. Success {status, http_status, data, file?}. Inbound webhook events (:listen) emit normalized event data on output.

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
Optional on the form. Required for upload.
Allowed values: a file reference. The file bytes stay in the file store.

Settings

Operation
Official HTTP verb for this invoke.
Required.
Default: copy_file.
Allowed values: copy_file:Copy File, delete_file:Delete File, download:Download, get_file:Get File, search:Search, share_file:Share File, upload:Upload, create_folder:Create Folder, get_folder:Get Folder, delete_folder:Delete Folder, share_folder:Share Folder, update_folder:Update Folder, listen:Listen (Incoming):listen.

Access Token
Box access token minted outside StudioQuack (OAuth, JWT, or CCG). StudioQuack secret binding. Never log.
Required.
Allowed values: a secret value. It is never logged.

JWT Public Key ID
Box JWT public key id (kid) for jwt_app auth.
Optional.
Allowed values: text.

JWT Passphrase
Passphrase for the Box JWT private key. Never log.
Optional.
Allowed values: a secret value. It is never logged.

Timeout Seconds
Connect+read timeout seconds. Default 60.
Optional.
Default: 60.
Allowed values: a number.

Webhook Key
A setting for this node.
Optional.
Allowed values: text.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later. The message operation does not use HTTP, so an HTTP status does not apply to it.
