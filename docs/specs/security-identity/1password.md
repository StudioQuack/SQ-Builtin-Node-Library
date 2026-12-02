1PASSWORD

What this node is for
This node reads and writes vaults, items, and files on a 1Password Connect server that you run. It does not call 1Password's cloud from a token you paste into a browser. The Connect token is limited to the vaults you granted it. Item values are secrets. Do not write them to a log.

How it works
Set the Connect host with no scheme, such as connect.internal:8443. Calls use HTTPS to that host under /v1. The token is sent as a bearer token.

List vaults is GET /v1/vaults. Get vault is GET /v1/vaults/ and the vault id. List items is GET that vault /items. Get item adds the item id. Create is POST the items path. Replace is PUT. Patch is PATCH with a JSON Patch body. Delete is DELETE. List files and get file sit under the item /files. File content is GET that file /content and can come back as a file reference. Activity is GET /v1/activity.

Keep inline_content false so a file listing does not put the bytes in the JSON. The file content call uses the content path instead.

Listen does not call Connect. It is an inbound event. There is no webhook key on this node.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required for the HTTP calls. Send one object. Do not put the token or a password on this port unless it is a secret binding the engine already holds.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: list-vaults, get-vault, list-items, get-item, create-item, replace-item, patch-item, delete-item, list-files, get-file, get-file-content, list-activity, listen.

vaultUuid
The vault. Optional on the port. Required for every vault, item, and file call except list-vaults and list-activity.
Allowed values: the Connect vault UUID.

itemUuid
The item. Optional on the port. Required for get, replace, patch, and delete item, and for file calls.
Allowed values: the item UUID.

fileUuid
The file. Optional on the port. Required for get-file and get-file-content.
Allowed values: the file UUID.

fields
The item fields for create or replace. Optional.
Allowed values: a list. Each field has an id and a type. The secret value must come from a secret binding, not from text you type into a log.

filter
A list filter. Optional. Sent on list-vaults and list-items.
Allowed values: a Connect filter, such as title eq and then the title in quotes.

title
The item title. Optional. Sent on create and replace.
Allowed values: text, such as GitHub.

category
The item category. Optional. Sent on create and replace.
Allowed values: LOGIN, PASSWORD, SECURE_NOTE, CREDIT_CARD, or IDENTITY. Those are the common values named on the node.

tags
Tags on the item. Optional. Sent on create and replace.
Allowed values: a list of text.

urls
Addresses stored on the item. Optional. Sent on create and replace.
Allowed values: a list of objects with href, and an optional label.

sections
Sections on the item. Optional. Sent on create and replace.
Allowed values: a list of objects with id and label.

files
Files to attach on create or replace. Optional.
Allowed values: file references the workflow already holds. Do not paste the bytes into the field.

vault
A vault object when you are not using the path vault id. Optional. Sent on create and replace.
Allowed values: an object with id.

limit
How many activity rows to return. Optional. Sent on list-activity.
Allowed values: a number.

offset
How many activity rows to skip. Optional. Sent on list-activity.
Allowed values: a number.

patch
The JSON Patch document. Optional on the port. Required in practice for patch-item. Sent as the whole body. There is also a Patch setting.
Allowed values: a list of operations. Each one has op, path, and value. An example replaces /title.

Output port: output
You receive this object when the call succeeds. The token is never included. Data may contain secret values. Do not log data.

status
Whether the call succeeded.
Allowed values: the exact word ok when Connect returns a status from 200 to 299. It is absent when the call fails.

http_status
The status code from Connect.
Allowed values: a number.

data
The parsed body. It can contain passwords and other secrets.
Allowed values: an object. Bind secrets into the secret store. Do not print them.

file
The downloaded file bytes for get-file-content. Optional.
Allowed values: a file reference. The bytes are not stored inline.

Settings

Operation
Required. The call used when input operation is blank. Default list-vaults.
Allowed values: list-vaults, get-vault, list-items, get-item, create-item, replace-item, patch-item, delete-item, list-files, get-file, get-file-content, list-activity, listen.

Connect token
Required. Sent as a bearer token. Never log it. It can only see the vaults you granted on the Connect server.
Allowed values: the Connect access token.

Connect host
Required. The host only, with no scheme. Calls use TLS.
Allowed values: a host such as connect.internal:8443.

inline_content
Optional. Whether file JSON includes the bytes. Default false. Keep false. File bytes belong on get-file-content.
Allowed values: true or false. The stored default is the text false.

Patch
Optional. A stored JSON Patch list used when the input patch is empty.
Allowed values: a list of op, path, and value, or an empty list.

Timeout (seconds)
Optional. How long to wait for connect and read. Default 25.
Allowed values: a number of seconds.

When the call fails
Success sets status to ok. A file download can also fill file. A failure raises an error the workflow can catch, and the token is removed from the message. If data was returned, it can still hold secrets. Do not log it.

INVALID_INPUT means a vault, item, or file id is missing, or a patch is not a JSON Patch list.

AUTH_FAILED means the Connect token was rejected or it cannot see that vault.

RATE_LIMITED means Connect asked you to slow down.

A name that starts with HTTP_ and a status number means Connect returned an error status. Read http_status. Check the host and that the call used HTTPS.

REQUEST_FAILED means the call did not finish, such as a timeout or a host that cannot be reached.
