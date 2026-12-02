LINEAR

What this node is for

Use Linear for GraphQL API. Linear GraphQL at https://api.linear.app/graphql.

How it works

POST query + variables. The node sends api_key on the Authorization header. Calls go to
https://api.linear.app/graphql. Choose the operation in settings, or send operation on the input
to override it for one run. Fill the fields that operation needs. Secrets stay in settings. Do
not put them on the input. The listen operation is different. The node waits for the vendor to
call in, and that callback starts the workflow. Set the webhook key for that mode.

Operations

issue_create
The method is POST. Required on this operation: query. Body fields: query, title, description,
teamId, assigneeId, stateId, priority, labelIds, projectId, issueId, parentId, url, body.

issue_get
The method is POST. Required on this operation: query. Body fields: query, variables.

issue_list
The method is POST. Required on this operation: query. Body fields: query, variables.

issue_update
The method is POST. Required on this operation: query. Body fields: query, title, description,
teamId, assigneeId, stateId, priority, labelIds, projectId, issueId, parentId, url, body.

issue_delete
The method is POST. Required on this operation: query. Body fields: query, variables.

issue_add_link
The method is POST. Required on this operation: query. Body fields: query, title, description,
teamId, assigneeId, stateId, priority, labelIds, projectId, issueId, parentId, url, body.

comment_add
The method is POST. Required on this operation: query. Body fields: query, title, description,
teamId, assigneeId, stateId, priority, labelIds, projectId, issueId, parentId, url, body.

listen
This operation waits for an inbound webhook. It does not send an outbound request. Put the
webhook key in settings so the callback is routed to this node. The input port is not what
starts the run.

Input port: input

This port is required. Send one object. One Linear official API call. Delivered as
inputVariables.input. Set operation plus the path/query/body fields that operation lists in the
catalog. Do not put secrets on this port. Example: {"operation":"issue_create"}.

operation
Which official HTTP verb to run. Overrides instance operation when non-blank. Accepted values:
'issue_create', 'issue_get', 'issue_list', 'issue_update', 'issue_delete', 'issue_add_link',
'comment_add', 'listen'. listen (:listen role) is configured on the node via webhook_key (the
webhook key) for inbound webhooks (blocks the canvas input port). Example: 'issue_create'.
Optional. Text. The stored default is issue_create.
Allowed values: issue_create', 'issue_get', 'issue_list', 'issue_update', 'issue_delete',
'issue_add_link', 'comment_add', 'listen.

query
GraphQL query or mutation document (required). issue_create example: mutation($input:
IssueCreateInput!){ issueCreate(input:$input){ success issue{ id identifier title url } } }.
Optional. Text.
Allowed values: text, as described above.

variables
GraphQL variables object escape hatch. Purpose fields nest into variables.input (or variables.id
for issueId).
Optional. An object.
Allowed values: an object, as described above.

title
Issue title. Wired to variables.input.title on issue_create / issue_update. Example: Checkout
500.
Optional. Text.
Allowed values: text, as described above.

description
Markdown description. Wired to variables.input.description on issue_create / issue_update.
Optional. Text.
Allowed values: text, as described above.

teamId
Linear team UUID. Wired to variables.input.teamId. Required by IssueCreateInput. Example: a
UUID.
Optional. Text.
Allowed values: text, as described above.

assigneeId
Assignee user UUID. Wired to variables.input.assigneeId.
Optional. Text.
Allowed values: text, as described above.

stateId
Workflow state UUID. Wired to variables.input.stateId.
Optional. Text.
Allowed values: text, as described above.

priority
Priority 0 to 4 (0 none … 1 urgent). Wired to variables.input.priority.
Optional. A number.
Allowed values: a number, as described above.

labelIds
Label UUIDs. Wired to variables.input.labelIds.
Optional. A list.
Allowed values: a list, as described above.

projectId
Project UUID. Wired to variables.input.projectId.
Optional. Text.
Allowed values: text, as described above.

issueId
Issue id for get/update/delete/comment/link. Wired to variables.id. Example: ENG-123 id UUID.
Optional. Text.
Allowed values: text, as described above.

parentId
Parent issue id. Wired to variables.input.parentId on issue_create / issue_update.
Optional. Text.
Allowed values: text, as described above.

url
Attachment URL for issue_add_link. Wired to variables.input.url.
Optional. Text.
Allowed values: text, as described above.

body
Comment markdown for comment_add. Wired to variables.input.body.
Optional. Text.
Allowed values: text, as described above.

Output port: output

You receive one object on this port. Handler result object. Success: status='ok', http_status,
data (parsed JSON). Example: {"status":"ok","http_status":200,"data":{}}. Inbound webhook events
(:listen) emit normalized event data on output. A failed call raises an error the workflow can
catch on an error boundary.

status
Present on HTTP 2xx. The only accepted value is 'ok'. Example: 'ok'.
Optional. Text.
Allowed values: ok.

http_status
Provider HTTP status code. Example: 200.
Optional. A number.
Allowed values: a number, as described above.

data
Parsed JSON body from the official API, or the raw string when not JSON. Example: {}.
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. Default official API call for this instance when input.operation
is blank. Accepted values: issue_create, issue_get, issue_list, issue_update, issue_delete,
issue_add_link, comment_add, listen. Default: issue_create. Selecting listen (:listen role)
reveals webhook_key (the webhook key) and provider verification fields (webhook_secret), blocks
the canvas input port, and starts the workflow when a webhook arrives or Activity MESSAGE
Boundary Event. Example: issue_create.
Required. A choice. The stored default is issue_create.
Allowed values: issue_create, issue_get, issue_list, issue_update, issue_delete, issue_add_link,
comment_add, listen (Listen (Incoming)).

Api Key
The stored name is api_key. Provider credential for auth.type=bearer (configKey api_key).
REQUIRED secret, a secret stored on the node binding only; never put this on input. Never
logged. Example: 'redacted-token'.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Timeout (seconds)
The stored name is timeout_seconds. Connect+read timeout for the official HTTPS call. Positive
integer. Blank/0/negative becomes 25. Example: 25.
Optional. A number. The stored default is 25.
Allowed values: a number, as described above.

Webhook Key
The stored name is webhook_key. Engine Webhook API Key binding (the webhook key) routing inbound
HTTP webhooks to this node.
Optional. A webhook key.
Allowed values: a webhook key, as described above.
The form shows this when the operation is listen. Use this when the operation is a listen
operation. It routes the inbound call to this node.

Webhook Signing Secret
The stored name is webhook_secret. Linear webhook signing secret for constant-time
Linear-Signature HMAC-SHA256 verification. Never logged.
Optional. A secret.
Allowed values: a secret, as described above.
The form shows this when the operation is listen. This is a secret. Keep it in settings. Do not
send it on the input, and do not expect it in the output.

When the call fails

On success, status is ok. data is the payload when the operation returns one. http_status is
present when the call used HTTP, and it is absent for work that stays inside the workflow. A
failed call raises an error the workflow can catch on an error boundary. Look for INVALID_INPUT
when a required field is missing or a value is not allowed, AUTH_FAILED when the credential was
rejected, RATE_LIMITED when the service is throttling, HTTP_ followed by the status when the
service returned an error status, REQUEST_FAILED when the call could not be completed. The error
does not include secrets. Check the operation, the required fields for that operation, the
credential, and the identifiers the call needs, such as an id or a host. If the service returns
a message inside data, read that message before you retry. If the status is unauthorized or
forbidden, replace the credential in settings. Do not paste it into the input.
