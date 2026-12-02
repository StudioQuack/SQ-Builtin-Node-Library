MICROSOFT ONEDRIVE

What this node is for
This node copies, deletes, downloads, reads, renames, searches, and shares a file in the signed-in user's OneDrive, uploads a file, creates a folder, and lists the children of a folder. It uses Microsoft Graph.

How it works
Calls go to https://graph.microsoft.com/v1.0. The token is sent as a bearer token. The paths are under /me/drive, so the token must be for a user who has that drive.

Copy is POST /me/drive/items/ and the item id /copy. Delete is DELETE on the item. Download is GET on the item /content. Get is GET on the item. Rename is PATCH of the name. Search is GET /me/drive/root/search with the query in the path. Share is POST /me/drive/items/ and the item id /createLink. List children is GET on the item /children.

Upload is PUT /me/drive/root:/ and the filename /content. The body is the file bytes. The Graph page for this call says it uploads a new file or replaces an existing one in one request, and that this method supports files up to 250 MB. Larger files use an upload session, which is a different Graph call. This node's upload operation is the single PUT. The node description says a file above 4 MiB uses an upload session and that the session address comes back in data. The operation list has no separate session call. Follow the single PUT for the file you send here.

Create folder is POST /me/drive/items/ and the parent id /children. The body includes the name, an empty folder object, and a conflict behavior.

If you choose listen, the node does not call Graph. It waits for a change notification. Set Webhook Key and Graph Client State. Graph sends the clientState you registered, and this node checks it. The input port is not used in that mode.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required for the HTTP calls. Send one object. Do not put the token on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: copy, delete, download, get, rename, search, share, upload, create_folder, list_children, listen.

item_id
The drive item id. Optional on the port. Required for copy, delete, download, get, rename, share, and list_children.
Allowed values: the Graph item id.

parentReference
Where a copy should land. Optional. Sent on copy.
Allowed values: an object with driveId and id. The id is the destination folder item id.

name
The new name. Optional. Sent on rename, copy, and create_folder. Required in practice for create_folder and rename.
Allowed values: a file or folder name, such as Q1.xlsx.

q
The search text. Optional on the port. Required for search. It is placed in the search path.
Allowed values: text, such as invoice.

type
The kind of sharing link. Optional. Sent on share.
Allowed values: view, edit, or embed.

scope
Who can use the sharing link. Optional. Sent on share.
Allowed values: anonymous or organization.

filename
The path of the file to upload, under the drive root. Optional on the port. Required for upload.
Allowed values: a path such as Documents/notes.txt.

file
The bytes to upload. Optional on the port. Required for upload.
Allowed values: a file the workflow already holds. Do not paste the bytes into the field.

parent_id
The folder that will contain the new folder. Optional on the port. Required for create_folder.
Allowed values: a folder item id. Use the root item id when the new folder belongs at the top of the drive.

folder
Marks the new item as a folder. Optional. Sent on create_folder.
Allowed values: an empty object. Graph uses that empty object to mean a folder.

@microsoft.graph.conflictBehavior
What to do if the folder name exists. Optional. Sent on create_folder.
Allowed values: fail, replace, or rename.

Output port: output
You receive this object when the call succeeds. A notification uses the same object. Secrets are never included. This port has no separate file field. A download comes back inside data.

status
Whether the call succeeded.
Allowed values: the exact word ok when Graph returns a status from 200 to 299.

http_status
The status code from Graph.
Allowed values: a number. The stored default before a call is 0. A successful upload or download is often 200 or 201.

data
The parsed body, or the raw content when the body is not JSON. A download is the file content in this field when Graph returns bytes. A copy often returns 202 and a monitor address in the body, because the copy finishes later.
Allowed values: an object, or the raw response when it is not JSON.

Settings

Operation
Required. The call used when input operation is blank. Default copy.
Allowed values: copy, delete, download, get, rename, search, share, upload, create_folder, list_children, listen.

Access Token
Required. A Graph access token minted outside this node. Sent as a bearer token. Never log it. Delegated file calls need Files.ReadWrite. An application token needs Files.ReadWrite.All. SharePoint Embedded uses a different permission, which this /me/drive path does not use.
Allowed values: a token that can read and write the user's drive.

Timeout (seconds)
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses 25 seconds.
Allowed values: a positive number of seconds.

Webhook Key
Optional. Required when operation is listen. Routes the Graph notification to this node.
Allowed values: a webhook key from the engine.

Graph Client State
Optional. Required when operation is listen if the subscription has a clientState. Compared with the clientState on the notification. Never log it.
Allowed values: the same secret string you set on the Graph subscription.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the token is removed from the message.

INVALID_INPUT means an item id, search text, filename, file, or parent id is missing, or type, scope, or conflict behavior is not one of the values above.

AUTH_FAILED means the token was rejected or it cannot access /me/drive. A personal account and a work account use the same path only when the token is delegated for that user.

RATE_LIMITED means Graph asked you to slow down.

A name that starts with HTTP_ and a status number means Graph returned an error status. Read http_status. 404 means the item id is wrong. A file larger than the simple upload limit fails on this PUT. The Graph page says 250 MB. The node description still talks about a session above 4 MiB.

REQUEST_FAILED means the call did not finish, such as a timeout. The default wait is 25 seconds, which is short for a large upload.
