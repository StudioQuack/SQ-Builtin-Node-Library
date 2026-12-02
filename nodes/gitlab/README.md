GITLAB

What this node is for
Docs: https://docs.gitlab.com/api/rest/. Operations: project_get, project_list, file_get,
file_create, file_update, file_delete, issue_create, issue_get, issue_update, issue_note,
mr_create, mr_get, mr_update, mr_accept, pipeline_create, pipeline_get, job_cancel, job_retry,
release_create, branch_create, tag_create, listen. GitLab REST API v4.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://gitlab.com/api/v4. The node sends Access Token in the PRIVATE-TOKEN header. A successful
call returns status ok, the HTTP status, and the provider body in data. Listen or trigger
operations wait for an incoming event instead of calling out. Incoming events must include the
shared secret in the x-gitlab-token header. The vendor authenticates with the PRIVATE-TOKEN
header, which matches this node. List calls default to 20 items per page and accept at most 100.
A project path that contains a slash must be encoded in the path.

Operations

project_get
The node sends GET /projects/id. Required: id.

project_list
The node sends GET /projects. No extra field is required.

file_get
The node sends GET /projects/id/repository/files/file_path. Required: id, file_path.

file_create
The node sends POST /projects/id/repository/files/file_path. Required: id, file_path, branch,
content, commit_message.

file_update
The node sends PUT /projects/id/repository/files/file_path. Required: id, file_path, branch,
content, commit_message.

file_delete
The node sends DELETE /projects/id/repository/files/file_path. Required: id, file_path, branch,
commit_message.

issue_create
The node sends POST /projects/id/issues. Required: id, title.

issue_get
The node sends GET /projects/id/issues/iid. Required: id, iid.

issue_update
The node sends PUT /projects/id/issues/iid. Required: id, iid.

issue_note
The node sends POST /projects/id/issues/iid/notes. Required: id, iid, body.

mr_create
The node sends POST /projects/id/merge_requests. Required: id, source_branch, target_branch,
title.

mr_get
The node sends GET /projects/id/merge_requests/iid. Required: id, iid.

mr_update
The node sends PUT /projects/id/merge_requests/iid. Required: id, iid.

mr_accept
The node sends PUT /projects/id/merge_requests/iid/merge. Required: id, iid.

pipeline_create
The node sends POST /projects/id/pipeline. Required: id, ref.

pipeline_get
The node sends GET /projects/id/pipelines/pipeline_id. Required: id, pipeline_id.

job_cancel
The node sends POST /projects/id/jobs/job_id/cancel. Required: id, job_id.

job_retry
The node sends POST /projects/id/jobs/job_id/retry. Required: id, job_id.

release_create
The node sends POST /projects/id/releases. Required: id, tag_name.

branch_create
The node sends POST /projects/id/repository/branches. Required: id, branch, ref.

tag_create
The node sends POST /projects/id/repository/tags. Required: id, tag_name, ref.

listen
Listen (Incoming). This waits for an incoming event and does not call out.

Input port: input
This port is required. Send one object.

operation
Which official API call to run. Accepted values: project_get, project_list, file_get,
file_create, file_update, file_delete, issue_create, issue_get, issue_update, issue_note,
mr_create, mr_get, mr_update, mr_accept, pipeline_create, pipeline_get, job_cancel, job_retry,
release_create, branch_create, tag_create, listen. Prefer the instance config operation select.
Example: 'project_get'.
Optional. Text.
Allowed values: project_get (Project Get), project_list (Project List), file_get (File Get),
file_create (File Create), file_update (File Update), file_delete (File Delete), issue_create
(Issue Create), issue_get (Issue Get), issue_update (Issue Update), issue_note (Issue Note),
mr_create (MR Create), mr_get (MR Get), mr_update (MR Update), mr_accept (MR Accept),
pipeline_create (Pipeline Create), pipeline_get (Pipeline Get), job_cancel (Job Cancel),
job_retry (Job Retry), release_create (Release Create), branch_create (Branch Create),
tag_create (Tag Create), listen (Listen (Incoming)).

id
Project id or URL-encoded namespace/path. Required for project-scoped ops. Required for
project_get, file_get, file_create, file_update, file_delete, issue_create, issue_get,
issue_update, issue_note, mr_create, mr_get, mr_update, mr_accept, pipeline_create,
pipeline_get, job_cancel, job_retry, release_create, branch_create, tag_create. If you set this,
it overrides the setting with the same name.
Optional. Text.

iid
Project-level issue or MR iid (not global id). Required for issue_get, issue_update, issue_note,
mr_get, mr_update, mr_accept.
Optional. Text.

file_path
Repository file path. Encoded including slashes. Required for file_get, file_create,
file_update, file_delete.
Optional. Text.

ref
Branch, tag, or SHA. Required for pipeline_create, branch_create, tag_create.
Optional. Text.

content
Repository file payload for file_create / file_update (encoding=text, base64). For
issue_create/issue_update use description; for issue_note use body (this field is copied when
those are omitted). For branch_create / tag_create agents may place the new branch or tag name
here. Required for file_create, file_update.
Optional. Text.

membership
Sent with the call as membership. Used by project_list.
Optional. Yes or no.

search
Sent with the call as search. Used by project_list.
Optional. Text.

page
Sent with the call as page. Used by project_list.
Optional. A number.

per_page
Sent with the call as per page. Used by project_list.
Optional. A number.

branch
Sent with the call as branch. Required for file_create, file_update, file_delete, branch_create.
Optional. Text.

commit_message
Sent with the call as commit message. Required for file_create, file_update, file_delete.
Optional. Text.

title
Sent with the call as title. Required for issue_create, mr_create.
Optional. Text.

description
Sent with the call as description. Used by issue_create, issue_update, mr_create, mr_update,
release_create.
Optional. Text.

labels
Sent with the call as labels. Used by issue_create, issue_update.
Optional. Text.

state_event
Sent with the call as state event. Used by issue_update, mr_update.
Optional. Text.

body
Issue note markdown for issue_note. Official GitLab body (the note text, not a generic blob).
Max 1,000,000 characters. Example: Ship it after QA. Required for issue_note.
Optional. Text.

source_branch
Sent with the call as source branch. Required for mr_create.
Optional. Text.

target_branch
Sent with the call as target branch. Required for mr_create.
Optional. Text.

pipeline_id
URL path parameter pipeline_id for operation: pipeline_get. Required by: pipeline_get. Required
for pipeline_get.
Optional. Text.

job_id
URL path parameter job_id for operations: job_cancel, job_retry. Required by: job_cancel,
job_retry. Required for job_cancel, job_retry.
Optional. Text.

tag_name
Sent with the call as tag name. Required for release_create, tag_create.
Optional. Text.

name
Sent with the call as name. Used by release_create.
Optional. Text.

message
Sent with the call as message. Used by tag_create.
Optional. Text.

internal
When true, issue_note is an internal (confidential) note. Official internal. Overrides
deprecated confidential. Used by issue_note.
Optional. Yes or no.

created_at
ISO-8601 created time for issue_note (owner/admin only). Example: 2016-03-11T03:45:40Z. Used by
issue_note.
Optional. Text.

encoding
file_create / file_update content encoding. Accepted values: text, base64. Default text. Used by
file_create, file_update.
Optional. Text.

author_email
Optional commit author email for file_create / file_update. Used by file_create, file_update.
Optional. Text.

author_name
Optional commit author name for file_create / file_update. Used by file_create, file_update.
Optional. Text.

assignee_id
User id to assign on issue_create. Official assignee_id. Used by issue_create.
Optional. A number.

milestone_id
Milestone id on issue_create. Official milestone_id. Used by issue_create.
Optional. A number.

confidential
When true, issue_create makes a confidential issue. Used by issue_create.
Optional. Yes or no.

Output port: output
This port is required. You receive one object.

status
Exact ok on HTTP 2xx. Absent on failure.
Optional. Text.

http_status
Provider HTTP status code.
Optional. A number.

data
Parsed JSON body from the official API, or raw text.
Optional. An object.

Settings

Operation
Official API operation. Accepted values: project_get, project_list, file_get, file_create,
file_update, file_delete, issue_create, issue_get, issue_update, issue_note, mr_create, mr_get,
mr_update, mr_accept, pipeline_create, pipeline_get, job_cancel, job_retry, release_create,
branch_create, tag_create, listen.
Required. A choice.
Allowed values: project_get (Project Get), project_list (Project List), file_get (File Get),
file_create (File Create), file_update (File Update), file_delete (File Delete), issue_create
(Issue Create), issue_get (Issue Get), issue_update (Issue Update), issue_note (Issue Note),
mr_create (MR Create), mr_get (MR Get), mr_update (MR Update), mr_accept (MR Accept),
pipeline_create (Pipeline Create), pipeline_get (Pipeline Get), job_cancel (Job Cancel),
job_retry (Job Retry), release_create (Release Create), branch_create (Branch Create),
tag_create (Tag Create), listen (Listen (Incoming)).
Default: project_get.

Access Token
GitLab personal, project, or group access token. Sent as PRIVATE-TOKEN. Never logged. Store this
as a secret. Do not send it on the input.
Required. A secret.

id
Default GitLab project id or URL-encoded path when INPUT id is empty. Example: group%2Fproject.
The input value overrides this when both are set.
Optional. Text.

Timeout (seconds)
Connect + read timeout. Default 25. Keep at or below the engine stateful budget (~300s).
Optional. A number.

Webhook Key
Identifies the incoming address for this node so an outside service can deliver events here. Use
it with a listen or trigger operation. Do not send this value on the input.
Optional. A webhook binding.
Shown when the operation is listen.

GitLab Secret Token
Provider webhook secret verified in constant time against inbound header X-Gitlab-Token. Never
logged. Store this as a secret. Do not send it on the input.
Optional. A secret.
Shown when the operation is listen.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
