Smartsheet

What this node is for

Smartsheet API 2.0 via this node (nodes/smartsheet/the operation list). Official Smartsheet API 2.0. Enterprise admins may block tokens. Developer agreement applies. Official docs: OUTPUT is {status, http_status, data} or {error}. Secrets never appear on OUTPUT. Inbound webhooks: selecting the :listen operation (listen) via webhook_key (the webhook key) blocks the canvas INPUT port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://api.smartsheet.com/2.0. The node sends the access_token setting as a bearer token in the Authorization header.

Smartsheet documents a bearer token. Rows are addressed by the sheet id.

Operations

row_create

Sends POST to /sheets/{sheetId}/rows. Required input: sheetId. Body fields: toBottom, cells.

row_update

Sends PUT to /sheets/{sheetId}/rows. Required input: sheetId. Body fields: id, cells.

row_delete

Sends DELETE to /sheets/{sheetId}/rows. Required input: sheetId. Query fields: ids.

sheet_create

Sends POST to /sheets. Body fields: name, columns.

sheet_copy

Sends POST to /sheets/{sheetId}/copy. Required input: sheetId. Body fields: destinationType, destinationId, newName.

sheet_get

Sends GET to /sheets/{sheetId}. Required input: sheetId.

folder_create

Sends POST to /folders/{folderId}/folders. Required input: folderId. Body fields: name.

folder_copy

Sends POST to /folders/{folderId}/copy. Required input: folderId. Body fields: destinationType, destinationId, newName.

workspace_copy

Sends POST to /workspaces/{workspaceId}/copy. Required input: workspaceId. Body fields: newName.

comment_create

Sends POST to /sheets/{sheetId}/discussions/{discussionId}/comments. Required input: sheetId, discussionId. Body fields: text.

user_add

Sends POST to /users. Body fields: email, admin, licensedSheetCreator.

listen

This operation does not send an HTTP request. An inbound message starts the workflow, and the input port is not used for that call.

Input port: input

This port is required. Send one object. One Smartsheet official API call. Delivered as the input object. Set operation plus the path/query/body fields that operation lists in the operation list. Do not put secrets on this port. Example: {"operation":"row_create"}.

operation
Which official HTTP verb to run. Overrides instance operation when non-blank. listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port). Example: 'row_create'.
Optional.
Allowed values: text.

sheetId
Request field for operations that declare sheetId as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Allowed values: text.

toBottom
row_create toBottom. true appends at the bottom (typical).
Optional.
Allowed values: true or false.

cells
row_create / row_update cells. Official [{columnId, value}]. Example: [{"columnId":123,"value":"Done"}].
Optional.
Allowed values: a list.

id
Request field for operations that declare id as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Allowed values: text.

ids
row_delete query ids. comma-separated row ids.
Optional.
Allowed values: text.

name
Request field for operations that declare name as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Allowed values: text.

columns
sheet_create columns. Official [{title, type}]. type: TEXT_NUMBER or DATE or CHECKBOX or PICKLIST.
Optional.
Allowed values: a list.

destinationType
Request field for operations that declare destinationType as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Allowed values: text.

destinationId
Request field for operations that declare destinationId as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Allowed values: text.

newName
Request field for operations that declare newName as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Allowed values: text.

folderId
Request field for operations that declare folderId as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Allowed values: text.

workspaceId
Request field for operations that declare workspaceId as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Allowed values: text.

rowId
Request field for operations that declare rowId as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Allowed values: text.

text
Request field for operations that declare text as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Allowed values: text.

email
Request field for operations that declare email as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Allowed values: text.

admin
user_add admin flag.
Optional.
Allowed values: true or false.

licensedSheetCreator
user_add licensedSheetCreator. Required by Smartsheet on user_add.
Optional.
Allowed values: true or false.

discussionId
Discussion id for comment_create (POST /sheets/{sheetId}/discussions/{discussionId}/comments). Example: '123456'.
Optional.
Allowed values: text.

Output port: output

You receive one object on this port when the node finishes. result object. Success: status='ok', http_status, data (parsed JSON). Example: {"status":"ok","http_status":200,"data":{}}. Inbound webhook events (:listen) emit normalized event data on output. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
Present on HTTP 2xx. Example: 'ok'.
Optional.
Allowed values: ok.

http_status
Provider HTTP status code. Example: 200.
Optional.
Allowed values: a number.

data
Parsed JSON body from the official API, or the raw string when not JSON. Example: {}.
Optional.
Allowed values: an object.

Settings

Operation
Default official API call for this instance when input.operation is blank. Default: row_create. Selecting listen (:listen role) reveals webhook_key (the webhook key), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event. Example: row_create.
Required.
Default: row_create.
Allowed values: row_create:Row Create, row_update:Row Update, row_delete:Row Delete, sheet_create:Sheet Create, sheet_copy:Sheet Copy, sheet_get:Sheet Get, folder_create:Folder Create, folder_copy:Folder Copy, workspace_copy:Workspace Copy, comment_create:Comment Create, user_add:User Add, or listen:Listen (Incoming):listen.

Access Token
Provider credential for auth.type=bearer (configKey access_token). REQUIRED secret. StudioQuack secret binding only; never put this on INPUT. Never logged. Example: 'redacted-token'.
Required.
Allowed values: a secret. Do not put this value on the input port.

Discussion Id
Discussion id for comment_create (POST /sheets/{sheetId}/discussions/{discussionId}/comments). Example: '123456'.
Optional.
Allowed values: text.

Timeout (seconds)
Connect+read timeout for the official HTTPS call. Positive integer. Blank/0/negative becomes 25. Example: 25.
Optional.
Default: 25.
Allowed values: a number.

Webhook Key
Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional.
Allowed values: a webhook key for this environment.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
