JIRA

What this node is for

This node is for Jira. Jira Cloud REST v3.
Create/update take summary, project_key, issuetype, description (ADF), assignee_account_id and keep fields as an escape hatch.
Docs: https://developer.atlassian.com/cloud/jira/platform/rest/v3/intro/.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
HTTP Basic uses the setting email as the username and api_token as the password.
The base address is https://api.atlassian.com/ex/jira.
Choosing listen waits for an incoming webhook and does not use the input port. The node checks a signature on the x-hub-signature header.

Operations

issue_create
POST https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/issue
Required fields: cloud_id.
Body fields: fields, summary, project_key, project_id, issuetype, issuetype_id, description, assignee_account_id, reporter_account_id, priority, labels, parent_key, duedate, components.
summary is sent as fields.summary.
project_key is sent as fields.project.key.
project_id is sent as fields.project.id.
issuetype is sent as fields.issuetype.name.
issuetype_id is sent as fields.issuetype.id.
description is sent as fields.description.
assignee_account_id is sent as fields.assignee.accountId.
reporter_account_id is sent as fields.reporter.accountId.
priority is sent as fields.priority.name.
labels is sent as fields.labels.
parent_key is sent as fields.parent.key.
duedate is sent as fields.duedate.
components is sent as fields.components.

issue_get
GET https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/issue/{issueIdOrKey}
Required fields: cloud_id, issueIdOrKey.
Query fields: fieldsQuery, expand.
fieldsQuery is sent as the query parameter fields.

issue_list
GET https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/search/jql
Required fields: cloud_id.
Query fields: jql, maxResults, nextPageToken, fieldsQuery.
fieldsQuery is sent as the query parameter fields.

issue_update
PUT https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/issue/{issueIdOrKey}
Required fields: cloud_id, issueIdOrKey.
Body fields: fields, update, summary, project_key, project_id, issuetype, issuetype_id, description, assignee_account_id, reporter_account_id, priority, labels, parent_key, duedate, components.
summary is sent as fields.summary.
project_key is sent as fields.project.key.
project_id is sent as fields.project.id.
issuetype is sent as fields.issuetype.name.
issuetype_id is sent as fields.issuetype.id.
description is sent as fields.description.
assignee_account_id is sent as fields.assignee.accountId.
reporter_account_id is sent as fields.reporter.accountId.
priority is sent as fields.priority.name.
labels is sent as fields.labels.
parent_key is sent as fields.parent.key.
duedate is sent as fields.duedate.
components is sent as fields.components.

issue_delete
DELETE https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/issue/{issueIdOrKey}
Required fields: cloud_id, issueIdOrKey.

issue_changelog
GET https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/issue/{issueIdOrKey}/changelog
Required fields: cloud_id, issueIdOrKey.

issue_notify
POST https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/issue/{issueIdOrKey}/notify
Required fields: cloud_id, issueIdOrKey.
Body fields: subject, textBody, htmlBody.

issue_transitions
GET https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/issue/{issueIdOrKey}/transitions
Required fields: cloud_id, issueIdOrKey.

comment_add
POST https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/issue/{issueIdOrKey}/comment
Required fields: cloud_id, issueIdOrKey.
Body fields: body, visibility_type, visibility_value.
visibility_type is sent as visibility.type.
visibility_value is sent as visibility.value.

comment_get
GET https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/issue/{issueIdOrKey}/comment/{id}
Required fields: cloud_id, issueIdOrKey, id.

comment_list
GET https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/issue/{issueIdOrKey}/comment
Required fields: cloud_id, issueIdOrKey.

comment_update
PUT https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/issue/{issueIdOrKey}/comment/{id}
Required fields: cloud_id, issueIdOrKey, id.
Body fields: body, visibility_type, visibility_value.
visibility_type is sent as visibility.type.
visibility_value is sent as visibility.value.

comment_delete
DELETE https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/issue/{issueIdOrKey}/comment/{id}
Required fields: cloud_id, issueIdOrKey, id.

attachment_add
POST https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/issue/{issueIdOrKey}/attachments
Required fields: cloud_id, issueIdOrKey, file.
Body fields: file.
The body is multipart form data.

attachment_get
GET https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/attachment/{id}
Required fields: cloud_id, id.

attachment_list
GET https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/issue/{issueIdOrKey}
Required fields: cloud_id, issueIdOrKey.
Query fields: fieldsQuery.
fieldsQuery is sent as the query parameter fields.

attachment_delete
DELETE https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/attachment/{id}
Required fields: cloud_id, id.

user_get
GET https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/user
Required fields: cloud_id.
Query fields: accountId.

listen
This operation waits for an incoming webhook. It does not call the vendor when the workflow reaches the node.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
One Jira official API call.
Delivered as inputVariables.input.

operation
Optional. Text. Which official HTTP verb to run. Overrides instance operation when non-blank. EXACT accepted values: 'issue_create', 'issue_get', 'issue_list', 'issue_update', 'issue_delete', 'issue_changelog', 'issue_notify', 'issue_transitions', 'comment_add', 'comment_get', 'comment_list', 'comment_update', 'comment_delete', 'attachment_add', 'attachment_get', 'attachment_list', 'attachment_delete', 'user_get', 'listen'.
Allowed values:
issue_create (Issue Create)
issue_get (Issue Get)
issue_list (Issue List)
issue_update (Issue Update)
issue_delete (Issue Delete)
issue_changelog (Issue Changelog)
issue_notify (Issue Notify)
issue_transitions (Issue Transitions)
comment_add (Comment Add)
comment_get (Comment Get)
comment_list (Comment List)
comment_update (Comment Update)
comment_delete (Comment Delete)
attachment_add (Attachment Add)
attachment_get (Attachment Get)
attachment_list (Attachment List)
attachment_delete (Attachment Delete)
user_get (User Get)
listen (Listen (Incoming))

cloud_id
Optional. Text. Jira Cloud site UUID for /{cloud_id}/rest/api/3/ and similar values. Required on INPUT or in config for every HTTP operation (api_token/email stay in config only). Example: 11223344-a1b2-c3d4-e5f6-778899aabbcc.
Allowed values: text. Leave it empty to omit it.
Required when the operation is issue_create, issue_get, issue_list, issue_update, issue_delete, issue_changelog, issue_notify, issue_transitions, comment_add, comment_get, comment_list, comment_update, comment_delete, attachment_add, attachment_get, attachment_list, attachment_delete, or user_get.

fields
Optional. An object. Jira fields envelope escape hatch for issue_create/update. Purpose fields (summary, project_key, issuetype, and similar values) merge into fields via bodyMap and win on conflict. Custom fields stay here.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on issue_create as body, issue_update as body.

fieldsQuery
Optional. Text. Comma-separated field names sent as the official query fields on issue_get, issue_list, and attachment_list (queryMap). Example: summary,status,assignee.
Allowed values: text. Leave it empty to omit it.
Also sent on issue_get as query, issue_list as query, attachment_list as query.

issueIdOrKey
Optional. Text. Issue id or key for get/update/delete/comment/attachment/transition/notify. Example: ENG-42.
Allowed values: text. Leave it empty to omit it.
Required when the operation is issue_get, issue_update, issue_delete, issue_changelog, issue_notify, issue_transitions, comment_add, comment_get, comment_list, comment_update, comment_delete, attachment_add, or attachment_list.

expand
Optional. Text. Comma-separated expand names for issue_get. Example: renderedFields,names,schema.
Allowed values: text. Leave it empty to omit it.
Also sent on issue_get as query.

jql
Optional. Text. JQL for issue_list (GET /search/jql). Example: project = ENG AND status = Open.
Allowed values: text. Leave it empty to omit it.
Also sent on issue_list as query.

maxResults
Optional. A number. Page size for issue_list. Positive integer, Jira caps around 100. Example: 50.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on issue_list as query.

nextPageToken
Optional. Text. nextPageToken from a previous issue_list response.
Allowed values: text. Leave it empty to omit it.
Also sent on issue_list as query.

update
Optional. An object. Jira update operations map for issue_update (set/add/remove). Example: {"labels":[{"add":"urgent"}]}.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on issue_update as body.

subject
Optional. Text. Email subject for issue_notify. Example: Ticket updated.
Allowed values: text. Leave it empty to omit it.
Also sent on issue_notify as body.

textBody
Optional. Text. Plain-text body for issue_notify.
Allowed values: text. Leave it empty to omit it.
Also sent on issue_notify as body.

htmlBody
Optional. Text. HTML body for issue_notify.
Allowed values: text. Leave it empty to omit it.
Also sent on issue_notify as body.

body
Optional. An object. Comment ADF document for comment_add / comment_update. Official body. Example: {"type":"doc","version":1,"content":[{"type":"paragraph","content":[{"type":"text","text":"Looks good"}]}]}.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on comment_add as body, comment_update as body.

id
Optional. Text. Comment id or attachment id for get/update/delete. Example: 10001.
Allowed values: text. Leave it empty to omit it.
Required when the operation is comment_get, comment_update, comment_delete, attachment_get, or attachment_delete.

file
Optional. A file. Files for attachment_add. Platform file list [{mime_type, source, data, name}]. Multipart part name file; header X-Atlassian-Token: no-check.
Allowed values: a file.
Required when the operation is attachment_add.

accountId
Optional. Text. Atlassian accountId query for user_get. Example: 5b10a0e36f05b20025ab4ad0.
Allowed values: text. Leave it empty to omit it.
Also sent on user_get as query.

summary
Optional. Text. Issue summary (title). Wired to fields.summary on issue_create and issue_update. Example: Cannot reset password.
Allowed values: text. Leave it empty to omit it.
Also sent on issue_create as body, issue_update as body.

project_key
Optional. Text. Project key. Wired to fields.project.key on issue_create / issue_update. Example: ENG.
Allowed values: text. Leave it empty to omit it.
Also sent on issue_create as body, issue_update as body.

project_id
Optional. Text. Project id. Wired to fields.project.id on issue_create / issue_update. Example: 10001.
Allowed values: text. Leave it empty to omit it.
Also sent on issue_create as body, issue_update as body.

issuetype
Optional. Text. Issue type name. Wired to fields.issuetype.name on issue_create / issue_update. Example: Task.
Allowed values: Task, Bug, Story, Epic, or Sub-task.
Also sent on issue_create as body, issue_update as body.

issuetype_id
Optional. Text. Issue type id. Wired to fields.issuetype.id on issue_create / issue_update. Example: 10004.
Allowed values: text. Leave it empty to omit it.
Also sent on issue_create as body, issue_update as body.

description
Optional. An object. Issue description as Atlassian Document Format (API v3). Wired to fields.description on issue_create / issue_update. Example: {"type":"doc","version":1,"content":[{"type":"paragraph","content":[{"type":"text","text":"Steps"}]}]}.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on issue_create as body, issue_update as body.

assignee_account_id
Optional. Text. Assignee Atlassian accountId. Wired to fields.assignee.accountId on issue_create / issue_update. Example: 5b10a0e36f05b20025ab4ad0.
Allowed values: text. Leave it empty to omit it.
Also sent on issue_create as body, issue_update as body.

reporter_account_id
Optional. Text. Reporter Atlassian accountId. Wired to fields.reporter.accountId on issue_create / issue_update.
Allowed values: text. Leave it empty to omit it.
Also sent on issue_create as body, issue_update as body.

priority
Optional. Text. Priority name. Wired to fields.priority.name on issue_create / issue_update. Typical: Highest or High or Medium then a vertical bar then Low or Lowest.
Allowed values: text. Leave it empty to omit it.
Also sent on issue_create as body, issue_update as body.

labels
Optional. A list. Label strings. Wired to fields.labels on issue_create / issue_update. Example: ["checkout","p1"].
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Also sent on issue_create as body, issue_update as body.

parent_key
Optional. Text. Parent issue key for sub-tasks. Wired to fields.parent.key on issue_create / issue_update. Example: ENG-12.
Allowed values: text. Leave it empty to omit it.
Also sent on issue_create as body, issue_update as body.

duedate
Optional. Text. Due date YYYY-MM-DD. Wired to fields.duedate on issue_create / issue_update. Example: 2026-11-15.
Allowed values: text. Leave it empty to omit it.
Also sent on issue_create as body, issue_update as body.

components
Optional. A list. Component objects [{id}] or [{name}]. Wired to fields.components on issue_create / issue_update.
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Also sent on issue_create as body, issue_update as body.

visibility_type
Optional. Text. Comment visibility type for comment_add / comment_update. Wired to visibility.type. Example: role.
Allowed values: role or group.
Also sent on comment_add as body, comment_update as body.

visibility_value
Optional. Text. Comment visibility value (role or group name) for comment_add / comment_update. Wired to visibility.value. Example: Administrators.
Allowed values: text. Leave it empty to omit it.
Also sent on comment_add as body, comment_update as body.

Output port: output

This port is required. You receive one object when the call succeeds.
Handler result object.
Success: status='ok', http_status, data (parsed JSON).

status
Returned when the call succeeds. Text. Present on HTTP 2xx. Example: 'ok'.
Allowed values: ok.

http_status
Returned when the call succeeds. A number. Provider HTTP status code. Example: 200.
Allowed values: a number.

data
Returned when the call succeeds. An object. Parsed JSON body from the official API, or the raw string when not JSON. Example: {}.
Allowed values: an object.

Settings

Operation
Required. A choice. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values:
issue_create (Issue Create)
issue_get (Issue Get)
issue_list (Issue List)
issue_update (Issue Update)
issue_delete (Issue Delete)
issue_changelog (Issue Changelog)
issue_notify (Issue Notify)
issue_transitions (Issue Transitions)
comment_add (Comment Add)
comment_get (Comment Get)
comment_list (Comment List)
comment_update (Comment Update)
comment_delete (Comment Delete)
attachment_add (Attachment Add)
attachment_get (Attachment Get)
attachment_list (Attachment List)
attachment_delete (Attachment Delete)
user_get (User Get)
listen (Listen (Incoming))
Default: issue_create.
Choosing listen waits for an incoming webhook and does not use the input port.

Api Token
Required. Secret text. Provider credential for auth.type=basic (configKey api_token). REQUIRED secret, StudioQuack secret binding only; never put this on INPUT. Never logged. Example: 'redacted-token'.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Email
Required. Text. Basic-auth username field (email). Atlassian account email for API-token basic auth. Example: 'operations@example.com'.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Cloud Id
Optional. Text. Jira Cloud site UUID for api.atlassian.com/ex/jira/{cloud_id}/ and similar values. Required for HTTP calls unless INPUT cloud_id overrides per invoke. Example: 11111111-2222-from 3333 to 4444-555555555555.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Timeout (seconds)
Optional. A number. Stored name: timeout_seconds. Connect+read timeout for the official HTTPS call. Positive integer. Blank/0/negative → 25. Example: 25.
Allowed values: a number.
Default: 25.

Webhook Key
Optional. A webhook key. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values: a webhook key from this environment.
Default: empty.

Webhook Secret
Optional. Secret text. Jira Cloud webhook secret for constant-time X-Hub-Signature (sha256= and similar values) HMAC-SHA256 verification. Never logged.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
