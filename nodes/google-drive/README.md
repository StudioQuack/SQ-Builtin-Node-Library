GOOGLE DRIVE

What this node is for

This node uploads, downloads, searches, shares, moves, and deletes files and folders in Google Drive. Broad Drive access needs a restricted OAuth scope that the token must already have. Inbound webhooks: selecting the :listen operation (listen) via webhook_key (the webhook key) + provider signing/verification secret (channel_token) hides the input port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

The node calls https://www.googleapis.com/drive/v3. The access token in settings is sent as a Bearer authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port. Listen operations do not call the provider. An incoming webhook starts the workflow, and the event is on the output port.

copy
Sends POST https://www.googleapis.com/drive/v3/files/{fileId}/copy. You must send fileId.

create_from_text
Sends POST https://www.googleapis.com/drive/v3/files. No input field is required beyond the settings.

upload
Sends POST https://www.googleapis.com/drive/v3/files. No input field is required beyond the settings.

download
Sends GET https://www.googleapis.com/drive/v3/files/{fileId}. You must send fileId.

update
Sends PATCH https://www.googleapis.com/drive/v3/files/{fileId}. You must send fileId.

delete
Sends DELETE https://www.googleapis.com/drive/v3/files/{fileId}. You must send fileId.

move
Sends PATCH https://www.googleapis.com/drive/v3/files/{fileId}. You must send fileId.

share
Sends POST https://www.googleapis.com/drive/v3/files/{fileId}/permissions. You must send fileId.

search
Sends GET https://www.googleapis.com/drive/v3/files. No input field is required beyond the settings.

create_folder
Sends POST https://www.googleapis.com/drive/v3/files. No input field is required beyond the settings.

delete_folder
Sends DELETE https://www.googleapis.com/drive/v3/files/{fileId}. You must send fileId.

share_folder
Sends POST https://www.googleapis.com/drive/v3/files/{fileId}/permissions. You must send fileId.

create_shared_drive
Sends POST https://www.googleapis.com/drive/v3/drives. No input field is required beyond the settings.

get_shared_drive
Sends GET https://www.googleapis.com/drive/v3/drives/{driveId}. You must send driveId.

list_shared_drives
Sends GET https://www.googleapis.com/drive/v3/drives. No input field is required beyond the settings.

update_shared_drive
Sends PATCH https://www.googleapis.com/drive/v3/drives/{driveId}. You must send driveId.

delete_shared_drive
Sends DELETE https://www.googleapis.com/drive/v3/drives/{driveId}. You must send driveId.

listen
Incoming webhook. The node does not call the provider. Set the webhook key and the provider secret in settings. The event arrives on the output port.

Input port: input

This port is required. Send one object. One Google Drive official API call. Delivered as the input. Set operation plus the path/query/body fields that operation lists in the operation list. Do not put secrets on this port. Example: {"operation":"copy"}.

operation
Which official HTTP verb to run. Overrides instance operation when non-blank. EXACT accepted values: 'copy', 'create_from_text', 'upload', 'download', 'update', 'delete', 'move', 'share', 'search', 'create_folder', 'delete_folder', 'share_folder', 'create_shared_drive', 'get_shared_drive', 'list_shared_drives', 'update_shared_drive', 'delete_shared_drive', 'listen'. listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (hides the input port). Example: 'copy'.
Optional. Text.
Allowed values: copy, create_from_text (Create From Text), upload, download, update, delete, move, share, search, create_folder (Create Folder), delete_folder (Delete Folder), share_folder (Share Folder), create_shared_drive (Create Shared Drive), get_shared_drive (Get Shared Drive), list_shared_drives (List Shared Drives), update_shared_drive (Update Shared Drive), delete_shared_drive (Delete Shared Drive), or listen (Listen (Incoming)).

fileId
The node sends it in the URL path for copy, download, update, delete, move, or share and 2 more. Leave it blank to omit it.
Optional. Text. Required when you run copy, download, update, delete, move, or share and 2 more.
Allowed values: Text this field accepts. Leave it empty to omit it.

supportsAllDrives
The node sends it in the query string for copy, create_from_text, upload, download, update, or delete and 6 more. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

name
The name of this record. The node sends it in the JSON body for copy, create_from_text, upload, update, create_folder, or create_shared_drive and 1 more. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

content
Text body for create_from_text (multipart/media upload content). Example: Hello world.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

mimeType
The node sends it in the JSON body for copy, create_from_text, upload, update, or create_folder. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

parents
The node sends it in the JSON body for copy, create_from_text, upload, or create_folder. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

uploadType
The node sends it in the query string for upload. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

file
The node sends it in the JSON body for upload. Leave it blank to omit it. Send a stored file reference, not the raw bytes.
Optional. File reference.
Allowed values: A file reference the product already stores, not the raw file bytes. Leave it empty to omit it.

alt
The node sends it in the query string for download. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

description
The description. The node sends it in the JSON body for copy or update. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

addParents
The node sends it in the query string for update or move. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

removeParents
The node sends it in the query string for update or move. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

role
The node sends it in the JSON body for share or share_folder. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

type
The node sends it in the JSON body for share or share_folder. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

emailAddress
The node sends it in the JSON body for share or share_folder. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

domain
permissions.create domain when type=domain. Example: example.com.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

q
Free text to search for. The node sends it in the query string for search. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

pageSize
The node sends it in the query string for search or list_shared_drives. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

pageToken
The token from the previous page. The node sends it in the query string for search or list_shared_drives. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

includeItemsFromAllDrives
The node sends it in the query string for search. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

requestId
The node sends it in the query string for create_shared_drive. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

driveId
The node sends it in the query string for search, and in the URL path for get_shared_drive, update_shared_drive, or delete_shared_drive. Leave it blank to omit it.
Optional. Text. Required when you run get_shared_drive, update_shared_drive, or delete_shared_drive.
Allowed values: Text this field accepts. Leave it empty to omit it.

orderBy
files.list orderBy (createdTime, folder, modifiedTime, name, …). search. Example: modifiedTime desc.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

fields
files.list fields partial response. search. Example: files(id,name,mimeType).
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

corpora
files.list corpora. EXACT: user or domain or drive or allDrives. search.
Optional. Text.
Allowed values: user or domain or drive or allDrives.

sendNotificationEmail
permissions.create sendNotificationEmail. share / share_folder.
Optional. Yes or no.
Allowed values: Yes or no.

emailMessage
permissions.create emailMessage. share / share_folder.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Handler result object. Success: status='ok', http_status, data (parsed JSON). Example: {"status":"ok","http_status":200,"data":{}}. Inbound webhook events (:listen) emit normalized event data on output. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Present on HTTP 2xx. EXACT value: 'ok'. Example: 'ok'.
Present when the result includes it. Text.
Allowed values: 'ok'.

http_status
Provider HTTP status code. Example: 200.
Present when the result includes it. Number.
Allowed values: A number.

data
Parsed JSON body from the official API, or the raw string when not JSON. Example: {}.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Default official API call for this instance when input.operation is blank. EXACT accepted values: copy, create_from_text, upload, download, update, delete, move, share, search, create_folder, delete_folder, share_folder, create_shared_drive, get_shared_drive, list_shared_drives, update_shared_drive, delete_shared_drive, listen. Default: copy. Selecting listen (:listen role) reveals webhook_key (the webhook key) and provider verification fields (channel_token), hides the input port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event. Example: copy.
Required. Choice. Default is copy.
Allowed values: copy, create_from_text (Create From Text), upload, download, update, delete, move, share, search, create_folder (Create Folder), delete_folder (Delete Folder), share_folder (Share Folder), create_shared_drive (Create Shared Drive), get_shared_drive (Get Shared Drive), list_shared_drives (List Shared Drives), update_shared_drive (Update Shared Drive), delete_shared_drive (Delete Shared Drive), or listen (Listen (Incoming)).

Access Token
Provider credential for auth.type=bearer (configKey access_token). REQUIRED secret, StudioQuack secret binding only; never put this on input. Never logged. Example: 'redacted-token'.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Fileid
Stored as fileId. The node sends it in the URL path for copy, download, update, delete, move, or share and 2 more. Leave it blank to omit it.
Optional. Text. Required when you run copy, download, update, delete, move, or share and 2 more.
Allowed values: Text this field accepts. Leave it empty to omit it.

Description
The description. The node sends it in the JSON body for copy or update. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Supportsalldrives
Stored as supportsAllDrives. The node sends it in the query string for copy, create_from_text, upload, download, update, or delete and 6 more. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Name
The name of this record. The node sends it in the JSON body for copy, create_from_text, upload, update, create_folder, or create_shared_drive and 1 more. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Parents
Stored as parents. The node sends it in the JSON body for copy, create_from_text, upload, or create_folder. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Mimetype
Stored as mimeType. The node sends it in the JSON body for copy, create_from_text, upload, update, or create_folder. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Uploadtype
Stored as uploadType. The node sends it in the query string for upload. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

File
Stored as file. The node sends it in the JSON body for upload. Leave it blank to omit it.
Optional. File reference.
Allowed values: A file reference the product already stores, not the raw file bytes. Leave it empty to omit it.

Alt
Stored as alt. The node sends it in the query string for download. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Addparents
Stored as addParents. The node sends it in the query string for update or move. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Removeparents
Stored as removeParents. The node sends it in the query string for update or move. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Share message
permissions.create emailMessage. share / share_folder.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Role
Stored as role. The node sends it in the JSON body for share or share_folder. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Type
Stored as type. The node sends it in the JSON body for share or share_folder. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Emailaddress
Stored as emailAddress. The node sends it in the JSON body for share or share_folder. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Notify
permissions.create sendNotificationEmail. share / share_folder.
Optional. Yes or no.
Allowed values: Yes or no.

Q
Free text to search for. The node sends it in the query string for search. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Corpora
files.list corpora. EXACT: user or domain or drive or allDrives. search.
Optional. Text.
Allowed values: user or domain or drive or allDrives.

Pagesize
Stored as pageSize. The node sends it in the query string for search or list_shared_drives. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Order by
files.list orderBy (createdTime, folder, modifiedTime, name, …). search. Example: modifiedTime desc.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Includeitemsfromalldrives
Stored as includeItemsFromAllDrives. The node sends it in the query string for search. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Driveid
Stored as driveId. The node sends it in the query string for search, and in the URL path for get_shared_drive, update_shared_drive, or delete_shared_drive. Leave it blank to omit it.
Optional. Text. Required when you run get_shared_drive, update_shared_drive, or delete_shared_drive.
Allowed values: Text this field accepts. Leave it empty to omit it.

Fields mask
files.list fields partial response. search. Example: files(id,name,mimeType).
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Pagetoken
Stored as pageToken. The token from the previous page. The node sends it in the query string for search or list_shared_drives. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Requestid
Stored as requestId. The node sends it in the query string for create_shared_drive. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Content
Default text content for create_from_text when input blank.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Domain
Default domain for share/share_folder when type=domain.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Timeout (seconds)
Stored as timeout_seconds. Connect+read timeout for the official HTTPS call. Positive integer. Blank/0/negative then 25. Example: 25.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

Webhook Key
Stored as webhook_key. Engine Node-scoped API Key binding (the webhook key) routing inbound HTTP webhooks to this node via full URL key (.../the webhook address for this node webhook key) or X-SQ-WEBHOOK-KEY header (verified alongside the provider's secret header).
Optional. Webhook key.
Allowed values: The webhook key issued for this node.

Channel Token
Stored as channel_token. Provider webhook secret verified in constant time against inbound header X-Goog-Channel-Token. Never logged.
Optional. Secret text.
Allowed values: Secret text. Keep it in settings.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
