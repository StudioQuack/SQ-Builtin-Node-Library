DROPBOX

What this node is for
This node copies, deletes, downloads, moves, and uploads files, and copies, creates, deletes, lists, and moves folders, and searches a Dropbox account. Paths are Dropbox paths. A path starts with a slash, such as /Invoices/2026.pdf.

How it works
Metadata calls go to https://api.dropboxapi.com/2 and send JSON. The token is sent as a bearer token. Mint it outside this node. Download and upload go to https://content.dropboxapi.com/2. The path for those two calls is sent in the header Dropbox-API-Arg as JSON with a path field. The upload body is the file bytes. The download body is empty. Autorename is sent on the JSON calls that list it. It is not sent on upload. The upload header carries the path only.

Copy file, move file, copy folder, and move folder use /files/copy_v2 or /files/move_v2. Delete file and delete folder both use /files/delete_v2. Create folder uses /files/create_folder_v2. List uses /files/list_folder. Search uses /files/search_v2.

List folder on this node can include a cursor in the same body. Keep the cursor from a previous list if you need the next page.

If you choose listen, the node does not call Dropbox. It waits for an inbound webhook. Set Webhook Key. The input port is not used in that mode.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required for the HTTP calls. Send one object. Do not put the token on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: copy_file, delete_file, download, move_file, upload, copy_folder, create_folder, delete_folder, list_folder, move_folder, search, listen.

path
The Dropbox path. Optional on the port. Required for delete_file, download, upload, create_folder, delete_folder, and list_folder.
Allowed values: a path starting with a slash. Use an empty path only if you mean the root, and only on a call that accepts it. List and create need the folder path you intend.

from_path
The source path. Optional on the port. Required for copy_file, move_file, copy_folder, and move_folder.
Allowed values: a Dropbox path.

to_path
The destination path. Optional on the port. Required for copy_file, move_file, copy_folder, and move_folder.
Allowed values: a Dropbox path.

query
The search text. Optional on the port. Required for search.
Allowed values: text.

autorename
Whether Dropbox should rename the destination when the name exists. Optional. Default false. Sent on copy_file, move_file, and create_folder. Not sent on upload, copy_folder, or move_folder.
Allowed values: true or false.

recursive
Whether a folder list includes nested folders. Optional. Sent on list_folder.
Allowed values: true or false.

limit
How many entries to return from a folder list. Optional. Sent on list_folder.
Allowed values: a number. Leave it empty to take the Dropbox default.

file
The bytes to upload. Optional on the port. Required for upload.
Allowed values: a file the workflow already holds. Do not paste the bytes into the field. A very large file may need an upload session. This node sends one raw body, not a session.

options
Extra search options. Optional. Sent on search.
Allowed values: an object. It can include max_results, file_extensions, file_categories, and path.

include_media_info
Whether a folder list includes media details. Optional. Sent on list_folder. Default false.
Allowed values: true or false.

include_deleted
Whether a folder list includes deleted entries. Optional. Sent on list_folder. Default false.
Allowed values: true or false.

include_non_downloadable_files
Whether a folder list includes files that cannot be downloaded. Optional. Sent on list_folder. Default false.
Allowed values: true or false.

cursor
A page cursor for a folder list. Optional. Sent on list_folder. There is also a cursor setting.
Allowed values: the cursor from an earlier list_folder response. Leave it empty for the first page.

Output port: output
You receive this object when the call succeeds. A webhook event uses the same object. Secrets are never included.

status
Whether the call succeeded. This field is required on the port.
Allowed values: the exact word ok.

http_status
The status code from Dropbox.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body, or the webhook event. A list includes a cursor you can send on the next call.
Allowed values: an object.

file
The downloaded bytes, when the call returns a file. Optional.
Allowed values: a file reference. The bytes are not stored inline in this field.

Settings

Operation
Required. The call used when input operation is blank. Default copy_file.
Allowed values: copy_file, delete_file, download, move_file, upload, copy_folder, create_folder, delete_folder, list_folder, move_folder, search, listen.

Access Token
Required. A Dropbox OAuth access token minted outside this node. Sent as a bearer token. Never log it. The app must be approved for production use, and the token must include the file scopes the call needs.
Allowed values: the access token.

Cursor
Optional. A stored cursor for list_folder.
Allowed values: a cursor string, or empty.

Timeout Seconds
Optional. How long to wait for connect and read. Default 60.
Allowed values: a number of seconds.

Webhook Key
Optional. Required when operation is listen. Routes the inbound webhook to this node.
Allowed values: a webhook key from the engine.

When the call fails
Success sets status to ok. A download can also fill file. A failure raises an error the workflow can catch, and the token is removed from the message.

INVALID_INPUT means a required path, from_path, to_path, query, or file is missing.

AUTH_FAILED means the token was rejected, it expired, or it does not include the scope for that path.

RATE_LIMITED means Dropbox asked you to slow down.

A name that starts with HTTP_ and a status number means Dropbox returned an error status. Read http_status and the error in data.

REQUEST_FAILED means the call did not finish, such as a timeout on a large upload. Raise Timeout Seconds, or split a very large file outside this single upload call.
