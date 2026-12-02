FIGJAM

What this node is for
This node uses the official Figma REST. Canvas writes are plugin/widget only . Figma REST API
(FigJam files).

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://api.figma.com/v1. The node sends Personal Access Token in the X-Figma-Token header. A
successful call returns status ok, the HTTP status, and the provider body in data. Listen or
trigger operations wait for an incoming event instead of calling out. The Figma REST reference,
which FigJam uses, uses https://api.figma.com. This node sends the personal access token in the
X-Figma-Token header.

Operations

file_get
The node sends GET /files/file_key. Required: file_key.

comments_list
The node sends GET /files/file_key/comments. Required: file_key.

comment_post
The node sends POST /files/file_key/comments. Required: file_key, message.

comment_delete
The node sends DELETE /files/file_key/comments/comment_id. Required: file_key, comment_id.

project_files
The node sends GET /projects/project_id/files. Required: project_id.

webhook_listen
Listen (Webhook). This waits for an incoming event and does not call out.

Input port: input
This port is required. Send one object.

operation
Which official HTTP verb to run. Overrides instance operation when non-blank. Accepted values:
'file_get', 'comments_list', 'comment_post', 'comment_delete', 'project_files',
'webhook_listen'. Example: 'file_get'.
Optional. Text.
Allowed values: file_get (File Get), comments_list (Comments List), comment_post (Comment Post),
comment_delete (Comment Delete), project_files (Project Files), webhook_listen (Listen
(Webhook)).

file_key
Request field for operations that declare file_key as a path, query, or JSON body key.
Omitted/blank is dropped. Example: 'example-value'. Required for file_get, comments_list,
comment_post, comment_delete.
Optional. Text.

ids
Request field for operations that declare ids as a path, query, or JSON body key. Omitted/blank
is dropped. Example: 'example-value'. Used by file_get.
Optional. Text.

depth
Request field for operations that declare depth as a path, query, or JSON body key.
Omitted/blank is dropped. Example: 'example-value'. Used by file_get.
Optional. A number.

message
comment_post message text. Required for comment_post. Required for comment_post.
Optional. Text.

client_meta
comment_post pin position {x, y, node_id, node_offset}. Official client_meta. Used by
comment_post.
Optional. An object.

comment_id
Request field for operations that declare comment_id as a path, query, or JSON body key.
Omitted/blank is dropped. Example: 'example-value'. Required for comment_delete.
Optional. Text.

project_id
Request field for operations that declare project_id as a path, query, or JSON body key.
Omitted/blank is dropped. Example: 'example-value'. Required for project_files.
Optional. Text.

Output port: output
This port is required. You receive one object.

status
Present on HTTP 2xx. Accepted value: 'ok'. Example: 'ok'.
Optional. Text.

http_status
Provider HTTP status code. Example: 200.
Optional. A number.

data
Parsed JSON body from the official API, or the raw string when not JSON. Example: {}.
Optional. An object.

Settings

Operation
Default official API call for this instance when input.operation is blank. Accepted values:
file_get, comments_list, comment_post, comment_delete, project_files, webhook_listen. Default:
file_get. Example: file_get.
Required. A choice.
Allowed values: file_get (File Get), comments_list (Comments List), comment_post (Comment Post),
comment_delete (Comment Delete), project_files (Project Files), webhook_listen (Listen
(Webhook)).

Personal Access Token
Provider credential for auth.type=header (configKey personal_access_token). REQUIRED secret .
StudioQuack secret binding only; never put this on INPUT. Never logged. Example:
'redacted-token'. Store this as a secret. Do not send it on the input.
Required. A secret.

Timeout (seconds)
Connect+read timeout for the official HTTPS call. Positive integer. Blank/0/negative becomes 25.
Example: 25.
Optional. A number.
Default: 25.

Webhook Key
Identifies the incoming address for this node so an outside service can deliver events here. Use
it with a listen or trigger operation. Do not send this value on the input.
Optional. A webhook binding.
Shown when the operation is webhook_listen.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
