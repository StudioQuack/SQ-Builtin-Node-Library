GOOGLE DRIVE

What this node is for
This node copies, creates, uploads, downloads, updates, deletes, moves, shares, and searches files in Google Drive, and it creates and manages shared drives. Copy and export of a Google Doc belong here, not on the Docs node. A broad Drive scope is restricted by Google. You supply an OAuth access token that is already minted.

How it works
Calls go to https://www.googleapis.com/drive/v3. The token is sent as a bearer token. A blank field is dropped and not sent.

Copy is POST /files/ and the file id /copy. Create from text is POST /files with the text in content. Upload is POST /files with uploadType and the file. Download is GET /files/ and the file id. Send alt media when you want the bytes. Update and move are PATCH /files/ and the file id. Delete is DELETE on that path. Share is POST /files/ and the file id /permissions. Search is GET /files. A folder is also a file: create folder is POST /files, and delete folder is DELETE /files/ and the file id. Share folder uses the same permissions path.

Create shared drive is POST /drives and needs a requestId. Get, update, and delete a shared drive use /drives/ and the drive id. List shared drives is GET /drives.

The Drive docs also describe a separate upload host for binary uploads. This node posts upload to /files on the Drive v3 host and sends uploadType as a query.

If you choose listen, the node does not call Drive. It waits for a push notification. Set Webhook Key and Channel Token. Google sends the channel token in X-Goog-Channel-Token. The input port is not used in that mode.

If the input leaves operation blank, the operation setting is used. The same names exist as settings. A blank input uses the setting when the setting is not blank.

Input port: input
This port is required for the HTTP calls. Send one object. Do not put the token on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: copy, create_from_text, upload, download, update, delete, move, share, search, create_folder, delete_folder, share_folder, create_shared_drive, get_shared_drive, list_shared_drives, update_shared_drive, delete_shared_drive, listen.

fileId
The file or folder id. Optional on the port. Required for copy, download, update, delete, move, share, delete_folder, and share_folder.
Allowed values: the Drive file id.

supportsAllDrives
Whether the call may touch shared drives. Optional. Sent on most file calls. The type is text.
Allowed values: text. Send true when the file lives in a shared drive.

name
The file, folder, or shared drive name. Optional. Sent on copy, create, upload, update, create folder, copy-style creates, and shared drive create and update.
Allowed values: text.

content
The text of a new file. Optional. Sent on create_from_text.
Allowed values: text, such as Hello world.

mimeType
The file type. Optional. Sent on create, upload, update, copy, and create folder.
Allowed values: a MIME type. A Google Doc, Sheet, or folder each has its own type. Set the folder type when you create a folder.

parents
The parent folder ids. Optional. The type is text. Sent on create, upload, copy, and create folder.
Allowed values: text that carries the parent id or ids.

uploadType
How the upload is sent. Optional. Sent on upload.
Allowed values: text. The Drive upload types are media, multipart, and resumable. This node sends whatever text you put here, along with the file.

file
The bytes to upload. Optional. Sent on upload.
Allowed values: a file the workflow already holds. Do not paste the bytes into the field.

alt
What a download returns. Optional. Sent on download.
Allowed values: text. Send media to download the bytes. Leave it empty for file metadata.

description
A description stored on the file. Optional. Sent on copy and update.
Allowed values: text.

addParents
Parent folders to add. Optional. Sent on update and move.
Allowed values: a folder id, or several ids in the form Drive accepts.

removeParents
Parent folders to remove. Optional. Sent on update and move. A move is addParents plus removeParents.
Allowed values: a folder id, or several ids.

role
The permission role. Optional. Sent on share and share_folder.
Allowed values: text, such as reader, writer, or owner, in the form Drive accepts.

type
Who the permission is for. Optional. Sent on share and share_folder.
Allowed values: text. user, group, domain, and anyone are the usual Drive values. When type is domain, also set domain.

emailAddress
The person or group to share with. Optional. Sent on share and share_folder. This is personal data. Do not log it.
Allowed values: an email address.

domain
The domain to share with when type is domain. Optional. Sent on share and share_folder.
Allowed values: a domain, such as example.com.

q
The search query. Optional. Sent on search.
Allowed values: a Drive query string.

pageSize
How many rows to return. Optional. The type is text. Sent on search and list shared drives.
Allowed values: a number written as text.

pageToken
The next page. Optional. Sent on search and list shared drives.
Allowed values: the token from the previous page. Leave it empty for the first page.

includeItemsFromAllDrives
Whether search includes shared drive items. Optional. The type is text. Sent on search.
Allowed values: text. Send true to include them.

requestId
A unique id for creating a shared drive, so a retry does not create two. Optional. Sent on create_shared_drive.
Allowed values: a unique string.

driveId
The shared drive id. Optional on the port. Required for get, update, and delete of a shared drive. Also sent on search when corpora is drive.
Allowed values: the shared drive id.

orderBy
The search order. Optional. Sent on search.
Allowed values: text. The node names createdTime, folder, modifiedTime, and name, and leaves the list open. An example is modifiedTime desc.

fields
Which fields search returns. Optional. Sent on search.
Allowed values: a field mask, such as files(id,name,mimeType).

corpora
Which collection search uses. Optional. Sent on search.
Allowed values: user, domain, drive, or allDrives.

sendNotificationEmail
Whether share sends an email. Optional. Sent on share and share_folder. Default false.
Allowed values: true or false.

emailMessage
The text of that share email. Optional. Sent on share and share_folder.
Allowed values: text.

Output port: output
You receive this object when the call succeeds. A notification uses the same object. The token is never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when Drive returns a status from 200 to 299.

http_status
The status code from Drive.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body, or the raw bytes when a download is not JSON. A media download may be raw content in this field.
Allowed values: an object, or the raw response when it is not JSON.

Settings

Operation
Required. The call used when input operation is blank. Default copy.
Allowed values: the same list as the input operation, including listen.

Access Token
Required. An OAuth access token minted outside this node. Sent as a bearer token. Never log it.
Allowed values: a token with the Drive scope you need.

Fileid
Optional. The file id used when the input fileId is empty.
Allowed values: a file id, or empty.

Description
Optional. A stored description.
Allowed values: text, or empty.

Supportsalldrives
Optional. A stored supportsAllDrives value. The type is text.
Allowed values: text, or empty.

Name
Optional. A stored name.
Allowed values: text, or empty.

Parents
Optional. A stored parents value. The type is text.
Allowed values: text, or empty.

Mimetype
Optional. A stored mime type.
Allowed values: a MIME type, or empty.

Uploadtype
Optional. A stored upload type.
Allowed values: text, or empty.

File
Optional. A stored file used when the input file is empty.
Allowed values: a file reference, or empty.

Alt
Optional. A stored alt value.
Allowed values: text. media downloads the bytes.

Addparents
Optional. A stored addParents value.
Allowed values: folder ids, or empty.

Removeparents
Optional. A stored removeParents value.
Allowed values: folder ids, or empty.

Share message
Optional. The email message for a share.
Allowed values: text, or empty.

Role
Optional. A stored permission role.
Allowed values: text, or empty.

Type
Optional. A stored permission type.
Allowed values: text, or empty.

Emailaddress
Optional. A stored email for a share.
Allowed values: an email address, or empty.

Notify
Optional. Whether to email the person you share with.
Allowed values: true or false, or empty.

Q
Optional. A stored search query.
Allowed values: a Drive query, or empty.

Corpora
Optional. A stored corpora value.
Allowed values: user, domain, drive, or allDrives, or empty.

Pagesize
Optional. A stored page size. The type is text.
Allowed values: a number written as text, or empty.

Order by
Optional. A stored search order.
Allowed values: text, such as modifiedTime desc, or empty.

Includeitemsfromalldrives
Optional. A stored flag for search. The type is text.
Allowed values: text, or empty.

Driveid
Optional. A stored shared drive id.
Allowed values: a drive id, or empty.

Fields mask
Optional. A stored field mask for search.
Allowed values: a field mask, or empty.

Pagetoken
Optional. A stored page token.
Allowed values: a token, or empty.

Requestid
Optional. A stored request id for creating a shared drive.
Allowed values: a unique string, or empty.

Content
Optional. The text used for create_from_text when the input content is empty.
Allowed values: text, or empty.

Domain
Optional. The domain used when the input domain is empty and the permission type is domain.
Allowed values: a domain, or empty.

Timeout (seconds)
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses 25 seconds.
Allowed values: a positive number of seconds.

Webhook Key
Optional. Required when operation is listen. Routes the Drive push notification to this node.
Allowed values: a webhook key from the engine.

Channel Token
Optional. Required when operation is listen if the channel has a token. Checked against X-Goog-Channel-Token. Never log it.
Allowed values: the channel token you set when you created the Drive channel.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the token is removed from the message.

INVALID_INPUT means a file call is missing fileId, a shared drive read is missing driveId, or a create shared drive is missing requestId.

AUTH_FAILED means the token was rejected or it cannot see that file. Shared drives need supportsAllDrives.

RATE_LIMITED means Drive asked you to slow down.

A name that starts with HTTP_ and a status number means Drive returned an error status. Read http_status. A download without alt media returns metadata, not the bytes.

REQUEST_FAILED means the call did not finish, such as a timeout on a large upload.
