GITLAB

What this node is for

This node is for GitLab. GitLab REST API v4.
Docs: https://docs.gitlab.com/api/rest/.
Operations: project_get, project_list, file_get, file_create, file_update, file_delete, issue_create, issue_get, issue_update, issue_note, mr_create, mr_get, mr_update, mr_accept, pipeline_create, pipeline_get, job_cancel, job_retry, release_create, branch_create, tag_create, listen.
Auth secret access_token is instance config only (never on INPUT, never logged).

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting access_token is sent on the PRIVATE-TOKEN header.
The base address is https://gitlab.com/api/v4.
Choosing listen waits for an incoming webhook and does not use the input port. The incoming request must carry the secret in the x-gitlab-token header.

Operations

project_get
GET https://gitlab.com/api/v4/projects/{id}
Required fields: id.

project_list
GET https://gitlab.com/api/v4/projects
Required fields: none.
Query fields: membership, search, page, per_page.

file_get
GET https://gitlab.com/api/v4/projects/{id}/repository/files/{file_path}
Required fields: id, file_path.
Query fields: ref.

file_create
POST https://gitlab.com/api/v4/projects/{id}/repository/files/{file_path}
Required fields: id, file_path, branch, content, commit_message.
Body fields: branch, content, commit_message, encoding, author_email, author_name.

file_update
PUT https://gitlab.com/api/v4/projects/{id}/repository/files/{file_path}
Required fields: id, file_path, branch, content, commit_message.
Body fields: branch, content, commit_message, encoding, author_email, author_name.

file_delete
DELETE https://gitlab.com/api/v4/projects/{id}/repository/files/{file_path}
Required fields: id, file_path, branch, commit_message.
Query fields: branch, commit_message.

issue_create
POST https://gitlab.com/api/v4/projects/{id}/issues
Required fields: id, title.
Body fields: title, description, labels, assignee_id, milestone_id, confidential.

issue_get
GET https://gitlab.com/api/v4/projects/{id}/issues/{iid}
Required fields: id, iid.

issue_update
PUT https://gitlab.com/api/v4/projects/{id}/issues/{iid}
Required fields: id, iid.
Body fields: title, description, state_event, labels.

issue_note
POST https://gitlab.com/api/v4/projects/{id}/issues/{iid}/notes
Required fields: id, iid, body.
Body fields: body, internal, created_at.

mr_create
POST https://gitlab.com/api/v4/projects/{id}/merge_requests
Required fields: id, source_branch, target_branch, title.
Body fields: source_branch, target_branch, title, description.

mr_get
GET https://gitlab.com/api/v4/projects/{id}/merge_requests/{iid}
Required fields: id, iid.

mr_update
PUT https://gitlab.com/api/v4/projects/{id}/merge_requests/{iid}
Required fields: id, iid.
Body fields: title, description, state_event.

mr_accept
PUT https://gitlab.com/api/v4/projects/{id}/merge_requests/{iid}/merge
Required fields: id, iid.

pipeline_create
POST https://gitlab.com/api/v4/projects/{id}/pipeline
Required fields: id, ref.
Query fields: ref.

pipeline_get
GET https://gitlab.com/api/v4/projects/{id}/pipelines/{pipeline_id}
Required fields: id, pipeline_id.

job_cancel
POST https://gitlab.com/api/v4/projects/{id}/jobs/{job_id}/cancel
Required fields: id, job_id.

job_retry
POST https://gitlab.com/api/v4/projects/{id}/jobs/{job_id}/retry
Required fields: id, job_id.

release_create
POST https://gitlab.com/api/v4/projects/{id}/releases
Required fields: id, tag_name.
Body fields: tag_name, name, description.

branch_create
POST https://gitlab.com/api/v4/projects/{id}/repository/branches
Required fields: id, branch, ref.
Query fields: branch, ref.

tag_create
POST https://gitlab.com/api/v4/projects/{id}/repository/tags
Required fields: id, tag_name, ref.
Query fields: tag_name, ref, message.

listen
This operation waits for an incoming webhook. It does not call the vendor when the workflow reaches the node.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.

operation
Optional. Text. Which official API call to run. Prefer the instance config operation select. Example: 'project_get'.
Allowed values:
project_get (Project Get)
project_list (Project List)
file_get (File Get)
file_create (File Create)
file_update (File Update)
file_delete (File Delete)
issue_create (Issue Create)
issue_get (Issue Get)
issue_update (Issue Update)
issue_note (Issue Note)
mr_create (MR Create)
mr_get (MR Get)
mr_update (MR Update)
mr_accept (MR Accept)
pipeline_create (Pipeline Create)
pipeline_get (Pipeline Get)
job_cancel (Job Cancel)
job_retry (Job Retry)
release_create (Release Create)
branch_create (Branch Create)
tag_create (Tag Create)
listen (Listen (Incoming))

id
Optional. Text. Project id or URL-encoded namespace/path. Required for project-scoped operations.
Allowed values: text. Leave it empty to omit it.
Required when the operation is project_get, file_get, file_create, file_update, file_delete, issue_create, issue_get, issue_update, issue_note, mr_create, mr_get, mr_update, mr_accept, pipeline_create, pipeline_get, job_cancel, job_retry, release_create, branch_create, or tag_create.

iid
Optional. Text. Project-level issue or MR iid (not global id).
Allowed values: text. Leave it empty to omit it.
Required when the operation is issue_get, issue_update, issue_note, mr_get, mr_update, or mr_accept.

file_path
Optional. Text. Repository file path. Encoded including slashes.
Allowed values: text. Leave it empty to omit it.
Required when the operation is file_get, file_create, file_update, or file_delete.

ref
Optional. Text. Branch, tag, or SHA.
Allowed values: text. Leave it empty to omit it.
Required when the operation is pipeline_create, branch_create, or tag_create.
Also sent on file_get as query.

content
Optional. Text. Repository file payload for file_create / file_update (encoding=text or base64). For issue_create/issue_update use description; for issue_note use body (this field is copied when those are omitted). For branch_create / tag_create agents may place the new branch or tag name here.
Allowed values: text. Leave it empty to omit it.
Required when the operation is file_create or file_update.

membership
Optional. Yes or no. Query-string parameter membership for operation: project_list.
Allowed values: yes or no.
Stored default: no.
Also sent on project_list as query.

search
Optional. Text. Query-string parameter search for operation: project_list.
Allowed values: text. Leave it empty to omit it.
Also sent on project_list as query.

page
Optional. A number. Query-string parameter page for operation: project_list.
Allowed values: a number. Leave it empty when you are not setting it.
Also sent on project_list as query.

per_page
Optional. A number. Query-string parameter per_page for operation: project_list.
Allowed values: a number. Leave it empty when you are not setting it.
Also sent on project_list as query.

branch
Optional. Text. Query-string/request-body parameter branch for operations: file_create, file_update, file_delete, branch_create.
Allowed values: text. Leave it empty to omit it.
Required when the operation is file_create, file_update, file_delete, or branch_create.

commit_message
Optional. Text. Query-string/request-body parameter commit_message for operations: file_create, file_update, file_delete.
Allowed values: text. Leave it empty to omit it.
Required when the operation is file_create, file_update, or file_delete.

title
Optional. Text. Request-body parameter title for operations: issue_create, issue_update, mr_create, mr_update.
Allowed values: text. Leave it empty to omit it.
Required when the operation is issue_create or mr_create.
Also sent on issue_update as body, mr_update as body.

description
Optional. Text. Request-body parameter description for operations: issue_create, issue_update, mr_create, mr_update, release_create.
Allowed values: text. Leave it empty to omit it.
Also sent on issue_create as body, issue_update as body, mr_create as body, mr_update as body, release_create as body.

labels
Optional. Text. Request-body parameter labels for operations: issue_create, issue_update.
Allowed values: text. Leave it empty to omit it.
Also sent on issue_create as body, issue_update as body.

state_event
Optional. Text. Request-body parameter state_event for operations: issue_update, mr_update.
Allowed values: text. Leave it empty to omit it.
Also sent on issue_update as body, mr_update as body.

body
Optional. Text. Issue note markdown for issue_note. Official GitLab body (the note text, not a generic blob). Max 1,000,000 characters.
Allowed values: text. Leave it empty to omit it.
Required when the operation is issue_note.

source_branch
Optional. Text. Request-body parameter source_branch for operation: mr_create.
Allowed values: text. Leave it empty to omit it.
Required when the operation is mr_create.

target_branch
Optional. Text. Request-body parameter target_branch for operation: mr_create.
Allowed values: text. Leave it empty to omit it.
Required when the operation is mr_create.

pipeline_id
Optional. Text. URL path parameter pipeline_id for operation: pipeline_get. Required by: pipeline_get.
Allowed values: text. Leave it empty to omit it.
Required when the operation is pipeline_get.

job_id
Optional. Text. URL path parameter job_id for operations: job_cancel, job_retry. Required by: job_cancel, job_retry.
Allowed values: text. Leave it empty to omit it.
Required when the operation is job_cancel or job_retry.

tag_name
Optional. Text. Query-string/request-body parameter tag_name for operations: release_create, tag_create.
Allowed values: text. Leave it empty to omit it.
Required when the operation is release_create or tag_create.

name
Optional. Text. Request-body parameter name for operation: release_create.
Allowed values: text. Leave it empty to omit it.
Also sent on release_create as body.

message
Optional. Text. Query-string parameter message for operation: tag_create.
Allowed values: text. Leave it empty to omit it.
Also sent on tag_create as query.

internal
Optional. Yes or no. When true, issue_note is an internal (confidential) note. Official internal. Overrides deprecated confidential.
Allowed values: yes or no.
Stored default: no.
Also sent on issue_note as body.

created_at
Optional. Text. ISO-8601 created time for issue_note (owner/admin only). Example: 2016-03-11T03:45:40Z.
Allowed values: text. Leave it empty to omit it.
Also sent on issue_note as body.

encoding
Optional. Text. file_create / file_update content encoding. Default text.
Allowed values: text or base64.
Also sent on file_create as body, file_update as body.

author_email
Optional. Text. Optional commit author email for file_create / file_update.
Allowed values: text. Leave it empty to omit it.
Also sent on file_create as body, file_update as body.

author_name
Optional. Text. Optional commit author name for file_create / file_update.
Allowed values: text. Leave it empty to omit it.
Also sent on file_create as body, file_update as body.

assignee_id
Optional. A number. User id to assign on issue_create. Official assignee_id.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on issue_create as body.

milestone_id
Optional. A number. Milestone id on issue_create. Official milestone_id.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on issue_create as body.

confidential
Optional. Yes or no. When true, issue_create makes a confidential issue.
Allowed values: yes or no.
Stored default: no.
Also sent on issue_create as body.

Output port: output

This port is required. You receive one object when the call succeeds.
Success {status:ok, http_status, data}.
Inbound webhook events (:listen) emit normalized event data on output.

status
Returned when the call succeeds. Text. The node passes this value through.
Allowed values: text.

http_status
Returned when the call succeeds. A number. Provider HTTP status code.
Allowed values: a number.

data
Returned when the call succeeds. An object. Parsed JSON body from the official API, or raw text.
Allowed values: an object.

Settings

Operation
Required. A choice. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values:
project_get (Project Get)
project_list (Project List)
file_get (File Get)
file_create (File Create)
file_update (File Update)
file_delete (File Delete)
issue_create (Issue Create)
issue_get (Issue Get)
issue_update (Issue Update)
issue_note (Issue Note)
mr_create (MR Create)
mr_get (MR Get)
mr_update (MR Update)
mr_accept (MR Accept)
pipeline_create (Pipeline Create)
pipeline_get (Pipeline Get)
job_cancel (Job Cancel)
job_retry (Job Retry)
release_create (Release Create)
branch_create (Branch Create)
tag_create (Tag Create)
listen (Listen (Incoming))
Default: project_get.
Choosing listen waits for an incoming webhook and does not use the input port.

Access Token
Required. Secret text. GitLab personal, project, or group access token. Sent as PRIVATE-TOKEN. Never logged.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

id
Optional. Text. Default GitLab project id or URL-encoded path when INPUT id is empty. Example: group%2Fproject.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Timeout (seconds)
Optional. A number. Stored name: timeout_seconds. Connect + read timeout. Default 25. Keep at or below the daemon stateful budget (~300s).
Allowed values: a number.
Default: 25.

Webhook Key
Optional. A webhook key. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values: a webhook key from this environment.
Default: empty.

GitLab Secret Token
Optional. Secret text. Stored name: webhook_token. Provider webhook secret verified in constant time against inbound header X-Gitlab-Token. Never logged.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
