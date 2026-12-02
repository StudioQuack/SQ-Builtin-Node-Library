DROPBOX

What this node is for
Dropbox API v2 . files and folders. Dropbox API v2 . files and folders.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://api.dropboxapi.com/2. The node sends Access Token in the Authorization header, after
Bearer. A successful call returns status ok, the HTTP status, and the provider body in data.
Listen or trigger operations wait for an incoming event instead of calling out.

Operations

copy_file
The node sends POST /files/copy_v2. Required: from_path, to_path. Content type application/json.

delete_file
The node sends POST /files/delete_v2. Required: path. Content type application/json.

download
The node sends POST /files/download. Required: path. Content type application/octet-stream. The
service address is https://content.dropboxapi.com/2.

move_file
The node sends POST /files/move_v2. Required: from_path, to_path. Content type application/json.

upload
The node sends POST /files/upload. Required: path, file. Content type application/octet-stream.
The service address is https://content.dropboxapi.com/2.

copy_folder
The node sends POST /files/copy_v2. Required: from_path, to_path. Content type application/json.

create_folder
The node sends POST /files/create_folder_v2. Required: path. Content type application/json.

delete_folder
The node sends POST /files/delete_v2. Required: path. Content type application/json.

list_folder
The node sends POST /files/list_folder. Required: path. Content type application/json.

move_folder
The node sends POST /files/move_v2. Required: from_path, to_path. Content type application/json.

search
The node sends POST /files/search_v2. Required: query. Content type application/json.

listen
Listen (Incoming). This waits for an incoming event and does not call out.

Input port: input
This port is required. Send one object.

operation
Overrides config operation. Accepted: copy_file, delete_file, download, move_file, upload,
copy_folder, create_folder, delete_folder, list_folder, move_folder, search, listen.
Optional. Text.
Allowed values: copy_file (Copy File), delete_file (Delete File), download, move_file (Move
File), upload, copy_folder (Copy Folder), create_folder (Create Folder), delete_folder (Delete
Folder), list_folder (List Folder), move_folder (Move Folder), search, listen (Listen
(Incoming)).

path
Provider path (Dropbox/Nextcloud) or object key prefix. Required for delete_file, download,
upload, create_folder, delete_folder, list_folder.
Optional. Text.

from_path
Source path for copy/move. Required for copy_file, move_file, copy_folder, move_folder.
Optional. Text.

to_path
Destination path for copy/move. Required for copy_file, move_file, copy_folder, move_folder.
Optional. Text.

query
Search query or Drive q=. Required for search.
Optional. Text.

autorename
autorename for copy/move/create_folder/upload-arg. JSON body ops only (upload header is
path-only). Used by copy_file, move_file, create_folder.
Optional. Yes or no.

recursive
Sent with the call as recursive. Used by list_folder.
Optional. Yes or no.

limit
Sent with the call as limit. Used by list_folder.
Optional. A number.

file
Bytes for upload. Sent as the raw body to content.dropboxapi.com/2/files/upload. Path goes in
Dropbox-API-Arg. Required for upload.
Optional. A file.

options
search_v2 options {max_results, file_extensions, file_categories, path}. Official
SearchV2Arg.options. Used by search.
Optional. An object.

include_media_info
list_folder include_media_info. Used by list_folder.
Optional. Yes or no.

include_deleted
list_folder include_deleted. Used by list_folder.
Optional. Yes or no.

include_non_downloadable_files
list_folder include_non_downloadable_files. Used by list_folder.
Optional. Yes or no.

cursor
Pagination cursor for list_folder continue / longpoll. Example: from list_folder
response.cursor. Used by list_folder. If you set this, it overrides the setting with the same
name.
Optional. Text.

Output port: output
This port is required. You receive one object.

status
ok on success.
Required. Text.

http_status
Upstream HTTP status.
Optional. A number.

data
Parsed JSON body or text.
Optional. An object.

file
Downloaded or converted bytes. Platform file ref-id (sq-file: / sq-ref:gridfs:). Never inline
bytes or base64 as the stored type.
Optional. A file.

Settings

Operation
Official HTTP verb for this invoke.
Required. A choice.
Allowed values: copy_file (Copy File), delete_file (Delete File), download, move_file (Move
File), upload, copy_folder (Copy Folder), create_folder (Create Folder), delete_folder (Delete
Folder), list_folder (List Folder), move_folder (Move Folder), search, listen (Listen
(Incoming)).
Default: copy_file.

Access Token
Dropbox OAuth 2 access token minted outside StudioQuack (Bearer). StudioQuack secret binding.
Never log. Store this as a secret. Do not send it on the input.
Required. A secret.

Cursor
Pagination cursor for list_folder continue / longpoll. The input value overrides this when both
are set.
Optional. Text.

Timeout Seconds
Connect+read timeout seconds. Default 60.
Optional. A number.

Webhook Key
Identifies the incoming address for this node so an outside service can deliver events here. Use
it with a listen or trigger operation. Do not send this value on the input.
Optional. A webhook binding.
Shown when the operation is listen.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
