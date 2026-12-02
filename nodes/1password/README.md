1Password

What this node is for

1Password Connect Server API 1.8.1 via the engine. Docs: https://developer.1password.com/docs/connect/api-reference.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting connect_token is sent as Authorization Bearer. Operations: list-vaults, get-vault, list-items, get-item, create-item, replace-item, patch-item, delete-item, list-files, get-file, get-file-content, list-activity, listen. GET/access operations still call the official GET (or access) HTTP method. Retrieved secret material must not be logged and should stay in StudioQuack secret bindings (bind OUTPUT data into a secret; do not print it, persist it in engine variables, or leave it on a logged edge). listen is kind:ingress, use a workflow message start/catch/boundary event. JDK HTTP, official API only.

The calls you can run

list-vaults
List vaults. Method GET. Path {connectHost}/v1/vaults. The call requires connectHost. Query fields: filter.

get-vault
Get vault. Method GET. Path {connectHost}/v1/vaults/{vaultUuid}. The call requires connectHost and vaultUuid.

list-items
List items. Method GET. Path {connectHost}/v1/vaults/{vaultUuid}/items. The call requires connectHost and vaultUuid. Query fields: filter.

get-item
Get item. Method GET. Path {connectHost}/v1/vaults/{vaultUuid}/items/{itemUuid}. The call requires connectHost, vaultUuid, and itemUuid.

create-item
Create item. Method POST. Path {connectHost}/v1/vaults/{vaultUuid}/items. The call requires connectHost and vaultUuid. Body fields: title, category, tags, urls, sections, fields, files, and vault.

replace-item
Replace item. Method PUT. Path {connectHost}/v1/vaults/{vaultUuid}/items/{itemUuid}. The call requires connectHost, vaultUuid, and itemUuid. Body fields: title, category, tags, urls, sections, fields, files, and vault.

patch-item
Patch item. Method PATCH. Path {connectHost}/v1/vaults/{vaultUuid}/items/{itemUuid}. The call requires connectHost, vaultUuid, and itemUuid. Body fields: patch. The body is sent as application/json-patch+json.

delete-item
Delete item. Method DELETE. Path {connectHost}/v1/vaults/{vaultUuid}/items/{itemUuid}. The call requires connectHost, vaultUuid, and itemUuid.

list-files
List files. Method GET. Path {connectHost}/v1/vaults/{vaultUuid}/items/{itemUuid}/files. The call requires connectHost, vaultUuid, and itemUuid. Query fields: inline_content.

get-file
Get file. Method GET. Path {connectHost}/v1/vaults/{vaultUuid}/items/{itemUuid}/files/{fileUuid}. The call requires connectHost, vaultUuid, itemUuid, and fileUuid. Query fields: inline_content.

get-file-content
Get file content. Method GET. Path {connectHost}/v1/vaults/{vaultUuid}/items/{itemUuid}/files/{fileUuid}/content. The call requires connectHost, vaultUuid, itemUuid, and fileUuid.

list-activity
List activity. Method GET. Path {connectHost}/v1/activity. The call requires connectHost. Query fields: limit and offset.

listen
Listen. This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put connect_token here. Path params match the operation list placeholders. Example: {"operation":"list-vaults"}.

operation
Which official API call to run. Accepted values: list-vaults, get-vault, list-items, get-item, create-item, replace-item, patch-item, delete-item, list-files, get-file, get-file-content, list-activity, listen. Prefer the instance config operation select. listen is ingress: no HTTP, use a workflow message event. Example: 'list-vaults'.
Optional.
Allowed values: list-vaults, get-vault, list-items, get-item, create-item, replace-item, patch-item, delete-item, list-files, get-file, get-file-content, list-activity, or listen. Default is list-vaults.

vaultUuid
Connect vault UUID path for vault/item/file ops.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

itemUuid
Item UUID path for get/replace/delete-item and file ops.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

fileUuid
File UUID path for get-file / get-file-content.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

fields
FullItem fields array for create-item / replace-item. values must come from StudioQuack secret bindings. Example: [{"id":"password","type":"CONCEALED","value":"…","purpose":"PASSWORD"}].
Optional.
Allowed values: an object. Default is an empty object.

filter
Connect filter query for list-vaults / list-items, e.g. title eq "GitHub".
Optional.
Allowed values: any text. Leave it empty when you do not need it.

title
Item title for create-item / replace-item. Example: GitHub.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

category
Item category for create-item / replace-item.  Example: LOGIN.
Optional.
Allowed values: LOGIN, PASSWORD, SECURE_NOTE, CREDIT_CARD, or IDENTITY. Leave it empty when you do not need it.

tags
Item tags for create-item / replace-item. JSON array of strings. Example: ["work"].
Optional.
Allowed values: a list. Default is an empty list.

urls
Item URLs for create-item / replace-item. JSON array of {href, label?}. Example: [{"href":"https://github.com"}].
Optional.
Allowed values: a list. Default is an empty list.

sections
Item sections for create-item / replace-item. JSON array of {id, label}.
Optional.
Allowed values: a list. Default is an empty list.

files
File parts for create-item / replace-item. Platform file ref-id. Never inline bytes.
Optional.
Allowed values: a platform file, not the raw file bytes. Leave it empty when you do not need it.

vault
Vault object {id} for create-item / replace-item when not using path vaultUuid. Example: {"id":"…"}.
Optional.
Allowed values: an object. Default is an empty object.

limit
Query-string parameter limit for operation: list-activity.
Optional.
Allowed values: a number. Leave it empty when you do not need it.

offset
Query-string parameter offset for operation: list-activity.
Optional.
Allowed values: a number. Leave it empty when you do not need it.

patch
JSON Patch array for patch-item (op/path/value), sent as the whole body. Example: [{"op":"replace","path":"/title","value":"New"}].
Optional.
Allowed values: a list. Default is an empty list.

Output port: output

This port is required. You receive one object. Success {status:ok, http_status, data}. Secret bytes in data must not be logged; bind them into StudioQuack secrets. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact ok on HTTP 2xx. Absent on failure.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Provider HTTP status code.
Optional.
Allowed values: a number. Default is 0.

data
Parsed JSON from the official API. May contain secret material, never log; bind into StudioQuack secrets.
Optional.
Allowed values: an object. Default is an empty object.

file
Get-file-content: platform file ref-id for downloaded bytes. Never inline bytes on a logged edge.
Optional.
Allowed values: a platform file, not the raw file bytes. Leave it empty when you do not need it.

Settings

operation
Official API operation. Accepted values: list-vaults, get-vault, list-items, get-item, create-item, replace-item, patch-item, delete-item, list-files, get-file, get-file-content, list-activity, listen. listen is workflow ingress, not a separate listener.
Required.
Allowed values: list-vaults, get-vault, list-items, get-item, create-item, replace-item, patch-item, delete-item, list-files, get-file, get-file-content, list-activity, or listen. Default is list-vaults.

Connect token
Connect access token. Sent as Authorization: Bearer. StudioQuack secret. Never logged. Vault-scoped; customer-deployed Connect only.
Required.
Allowed values: the secret value.

Connect host
Connect host without scheme, e.g. connect.internal:8443. TLS only.
Required.
Allowed values: any text.

inline_content
Connect file JSON inline_content. Keep false so file bytes are not returned in JSON. get-file-content uses the /content endpoint instead.
Optional.
Allowed values: any text. Default is false.

patch
JSON Patch array for patch-item (op/path/value), sent as the whole body. Example: [{"op":"replace","path":"/title","value":"New"}].
Optional.
Allowed values: a list. Default is an empty list.

Timeout (seconds)
Connect + read timeout. Default 25. Keep at or below the daemon invoke budget (~300s).
Optional.
Allowed values: a number. Default is 25.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
