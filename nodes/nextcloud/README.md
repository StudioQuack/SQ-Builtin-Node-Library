Nextcloud

What this node is for
This node works with files and users on a Nextcloud server you run. It copies, moves, deletes, downloads, uploads, and shares files and folders, and it can invite, list, read, update, and delete users.

How it works
Set Base Url to the server origin, such as https://cloud.example.com. Set Username and an app password. Use an app password, not the account password. The node signs in with HTTP basic authentication. The app password stays on the node.

File and folder calls use WebDAV under /remote.php/dav/files/{username}/{path}. path is the path inside that user's files. Example: Documents/notes.md.

copy and move send the Destination header. destination must be an absolute URL, such as https://cloud.example.com/remote.php/dav/files/ada/Archive/notes.md.

Leave operation blank on the input to use the Operation setting.

copy_file sends COPY. path, username, and destination are required.
delete_file sends DELETE. path and username are required.
download sends GET. path and username are required. The bytes come back on the output file field.
move_file sends MOVE. path, username, and destination are required.
upload sends PUT. path, username, and file are required. file is the raw bytes.
copy_folder sends COPY, the same shape as copy_file.
create_folder sends MKCOL. path and username are required.
delete_folder sends DELETE.
list_folder sends PROPFIND.
move_folder sends MOVE.
share_file and share_folder send POST /ocs/v2.php/apps/files_sharing/api/v1/shares. format can be json or xml.
user_invite sends POST /ocs/v1.php/cloud/users.
user_get sends GET /ocs/v1.php/cloud/users/{user_id}. user_id is required.
user_list sends GET /ocs/v1.php/cloud/users. search is optional.
user_update sends PUT /ocs/v1.php/cloud/users/{user_id} with key and value. user_id is required.
user_delete sends DELETE /ocs/v1.php/cloud/users/{user_id}. user_id is required.

Nextcloud's provisioning guide asks for a header OCS-APIRequest set to true, and for form-encoded POST bodies. This node sends the content type from its own specification, which is JSON, and it does not add that header. If a user or share call is rejected for the body format, that difference is why. WebDAV file calls follow the WebDAV methods above.

The input password is the password for a user you are inviting. It is not the app password.

Input port: input
This port is required. Send one object. Do not put the app password here. File bytes use the file field.

operation
Which call to run. Optional. When this is blank, the Operation setting is used.
Allowed values: copy_file, delete_file, download, move_file, share_file, upload, copy_folder, create_folder, delete_folder, list_folder, move_folder, share_folder, user_invite, user_get, user_list, user_update, user_delete.

path
The path under that user's files. Text. Optional on the port, and required for file and folder calls and for the share path. Example: Documents/notes.md.

file
The bytes to upload. File. Required for upload. Sent as the raw PUT body.

destination
The WebDAV Destination header. Text. Required for copy_file, move_file, copy_folder, and move_folder. It must be an absolute URL.

key
The user property to change on user_update. Text. Optional. Sent with value.

format
The OCS response format. Text. Optional.
Allowed values: json, xml.
Example: json. Used by share and user calls.

shareType
Who the share is for. Number. Optional. Used by share_file and share_folder.
Default on the input: 0.
Allowed values: 0 for a user, 1 for a group, 3 for a public link, 4 for an email, 7 for a circle, 10 for Talk.

share_type
Another name for shareType. Number. Optional. The node sends it as shareType. Same allowed values.

shareWith
Who receives the share. Text. Optional. A user id, group id, or email for share types 0, 1, and 4. Omit it for a public link (3).

share_with
Another name for shareWith. Text. Optional. The node sends it as shareWith. Required when you share with a user or a group.

permissions
A permissions bitmask for share_file. Number. Optional.
Default on the input: 1.
1 is read, 2 is update, 4 is create, 8 is delete, and 16 is share. Add the numbers you want. Example: 1. share_folder does not send this field.

userid
The user id in the invite body. Text. Optional. Used by user_invite. Also accepted on the user calls that need an id. user_get, user_update, and user_delete require an id. Prefer user_id for the path.

user_id
The user id in the path /cloud/users/{user_id}. Text. Required for user_get, user_update, and user_delete. On user_invite the node also maps this to userid.

password
The new user's password for user_invite. Text. Optional. This is not the app password. If you leave it empty, send email instead.

displayName
The display name for user_invite. Text. Optional.

search
A search string for user_list. Text. Optional.

value
The new property value for user_update. Text. Optional. Sent with key.

email
An email address for user_invite when password is empty. Text. Optional. Example: user@example.com.

Output port: output
You receive this object when Nextcloud returns a successful HTTP status. On failure the node raises an error instead.

status
Text. Required on success. The word ok.

http_status
Number. The HTTP status from Nextcloud.

data
Object. The parsed JSON body, or text. Secrets are not included.

file
File. Present when a download returns bytes. This is a file reference, not the raw bytes pasted into the field.

Settings

Operation
Required. The call used when the input does not set operation.
Default: copy_file.
Allowed values: copy_file, delete_file, download, move_file, share_file, upload, copy_folder, create_folder, delete_folder, list_folder, move_folder, share_folder, user_invite, user_get, user_list, user_update, user_delete.

App Password
Required. Stored as app_password. A Nextcloud app password, not the account password. Sent as HTTP basic authentication with the username. Store it as a secret.

Base Url
Required. Stored as base_url. The Nextcloud origin, with no path. Example: https://cloud.example.com.

Username
Optional on the form, and required for every WebDAV path. Stored as username. The Nextcloud username used in the file URL and in basic authentication.

Email
Optional. Stored as email. The email used for user_invite when the input does not send one and password is empty.

Share Type
Optional. Stored as share_type. The default OCS share type when the input does not send shareType or share_type.
Allowed values: the same numbers as shareType. 0 user, 1 group, 3 public link, 4 email, 7 circle, 10 Talk.

Share With
Optional. Stored as share_with. The default share target when the input does not send shareWith or share_with.

User Id
Optional. Stored as user_id. The default user id for user_get, user_update, user_delete, and user_invite when the input does not send one.

Timeout Seconds
Optional. Stored as timeout_seconds. How long to wait for the connection and the response.
Default: 60 seconds.
Allowed values: a number of seconds.

When the call fails
Check the error on the error boundary event. INVALID_INPUT means a required path, username, destination, file, or user id is missing. AUTH_FAILED means the username or app password was rejected. RATE_LIMITED means the server throttled the call. An error named HTTP_ and a status code means Nextcloud returned that status. REQUEST_FAILED means the call did not finish, including a timeout. A destination that is not an absolute URL fails a copy or move. Delete cannot be undone. A user or share call that complains about the body or a missing OCS header is the format difference described above. Sharing with a user or group without shareWith fails. A public link does not need shareWith.
