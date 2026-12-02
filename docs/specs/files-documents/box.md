BOX

What this node is for
This node copies, deletes, downloads, reads, searches, and shares files, uploads a file, and creates, reads, deletes, shares, and updates folders in Box. The direct upload is for a file up to 50 MB. Box says to use the chunked upload APIs above that size. This node does not implement chunked upload.

How it works
Most calls go to https://api.box.com/2.0. Upload goes to https://upload.box.com/api/2.0/files/content. The access token is sent as a bearer token. Mint that token outside this node. It can come from OAuth, JWT, or a client credentials grant. The JWT public key id and passphrase can be stored on the node. The call itself still sends the access token.

Upload is multipart. Box requires the attributes part before the file part. If the file part comes first, Box returns 400 with metadata_after_file_contents. Attributes need a name and a parent folder id. Folder id 0 is the root of the user.

Search is GET /search. Copy is POST /files/ and the file id /copy. Download is GET /files/ and the file id /content. Share updates the file or folder with a shared_link object.

If you choose listen, the node does not call Box. It waits for an inbound webhook. Set Webhook Key. The input port is not used in that mode.

If the input leaves operation blank, the operation setting is used. The setting default is copy_file.

Input port: input
This port is required for the HTTP calls. Send one object. Do not put the token on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: copy_file, delete_file, download, get_file, search, share_file, upload, create_folder, get_folder, delete_folder, share_folder, update_folder, listen.

query
The search text. Optional on the port. Required for search.
Allowed values: text, such as contract.pdf.

name
The file or folder name. Optional on the port. Required for create_folder. Sent on copy_file, create_folder, and update_folder. For an upload, put the name inside attributes as well.
Allowed values: text, such as Contract.pdf. The name must be unique in the parent folder.

file_id
The file id. Optional on the port. Required for get_file, copy_file, delete_file, download, and share_file.
Allowed values: the Box file id.

folder_id
The folder id. Optional on the port. Required for get_folder, delete_folder, share_folder, and update_folder.
Allowed values: the Box folder id. 0 is the root.

parent
The destination folder. Optional. Sent on copy_file, create_folder, and update_folder.
Allowed values: an object with an id, such as id 0.

fields
Which fields to return. Optional. Sent on get_file, share_file, get_folder, and share_folder.
Allowed values: a comma-separated list, such as id,name,shared_link.

limit
How many search hits to return. Optional. Sent on search. The stored default is 0.
Allowed values: a number.

offset
How many search hits to skip. Optional. Sent on search. The stored default is 0.
Allowed values: a number.

shared_link
The share settings. Optional. Sent on share_file and share_folder.
Allowed values: an object. An example is access open. Set a password only when you mean to.

recursive
Whether a folder delete also deletes what is inside. Optional. Sent on delete_folder.
Allowed values: true or false. True deletes the contents.

file
The bytes to upload. Optional on the port. Required for upload.
Allowed values: a file the workflow already holds, up to 50 MB for this endpoint. Do not paste the bytes into the field.

attributes
The upload metadata. Optional on the port. Sent on upload, and it must be the part before the file.
Allowed values: an object with name and parent. Parent has an id. An example is name a.pdf and parent id 0.

jwt_public_key_id
The Box JWT public key id. Optional. Stored for a JWT app. The request still uses the access token.
Allowed values: the key id, or empty.

jwt_passphrase
The passphrase for the Box JWT private key. Optional. Never log it.
Allowed values: the passphrase, or empty.

Output port: output
You receive this object when the call succeeds. A webhook event uses the same object. Secrets are never included.

status
Whether the call succeeded. This field is required on the port.
Allowed values: the exact word ok.

http_status
The status code from Box.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body, or the webhook event.
Allowed values: an object.

file
The downloaded bytes, when the call returns a file. Optional.
Allowed values: a file reference. The bytes are not stored inline in this field.

Settings

Operation
Required. The call used when input operation is blank. Default copy_file.
Allowed values: copy_file, delete_file, download, get_file, search, share_file, upload, create_folder, get_folder, delete_folder, share_folder, update_folder, listen.

Access Token
Required. The Box access token, minted outside this node. Sent as a bearer token. Never log it.
Allowed values: a valid Box access token.

JWT Public Key ID
Optional. The public key id for a JWT app. The call uses Access Token.
Allowed values: the key id, or empty.

JWT Passphrase
Optional. The passphrase for the JWT private key. Never log it.
Allowed values: the passphrase, or empty.

Timeout Seconds
Optional. How long to wait for connect and read. Default 60.
Allowed values: a number of seconds.

Webhook Key
Optional. Required when operation is listen. Routes the inbound webhook to this node.
Allowed values: a webhook key from the engine.

When the call fails
Success sets status to ok. A download also fills file. A failure raises an error the workflow can catch, and the token is removed from the message.

INVALID_INPUT means a required id, name, query, or file is missing, or the upload attributes are missing name and parent. An upload larger than 50 MB is not this endpoint.

AUTH_FAILED means the access token was rejected or expired. Mint a new token. The JWT fields on this node do not replace the bearer token.

RATE_LIMITED means Box asked you to slow down.

A name that starts with HTTP_ and a status number means Box returned an error status. 400 metadata_after_file_contents means the file part was sent before attributes. 404 means the id does not exist. 409 means the name already exists in that folder.

REQUEST_FAILED means the call did not finish, such as a timeout.
