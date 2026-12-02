BITBUCKET

What this node is for

Bitbucket Cloud REST 2.0. Docs: https://developer.atlassian.com/cloud/bitbucket/rest/ pr_create takes title, source {branch:{name}}, destination {branch:{name}}, description.

How it works

Calls go to https://api.bitbucket.org/2.0. The node sends HTTP Basic authentication using the credentials in the settings. The password or API key is a secret and is never logged. Pick an operation, then send the fields that operation needs. listen does not call the service. It waits for a workflow message on a message start, catch, or boundary event. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

repo_get
GET /repositories/{workspace}/{repo_slug}. Requires workspace and repo_slug.

repo_list
GET /repositories/{workspace}. Requires workspace. Query fields: pagelen, page, q, and role.

file_get
GET /repositories/{workspace}/{repo_slug}/src/{commit}/{path}. Requires workspace, repo_slug, commit, and path.

pr_create
POST /repositories/{workspace}/{repo_slug}/pullrequests. Requires workspace, repo_slug, title, and source. Also sends destination, description, and close_source_branch. Close_source_branch is sent as close_source_branch.

pr_get
GET /repositories/{workspace}/{repo_slug}/pullrequests/{id}. Requires workspace, repo_slug, and id.

pr_merge
POST /repositories/{workspace}/{repo_slug}/pullrequests/{id}/merge. Requires workspace, repo_slug, and id. Also sends type, message, close_source_branch, and merge_strategy.

pipeline_run
POST /repositories/{workspace}/{repo_slug}/pipelines. Requires workspace and repo_slug. Also sends target and variables.

pipeline_get
GET /repositories/{workspace}/{repo_slug}/pipelines/{pipeline_uuid}. Requires workspace, repo_slug, and pipeline_uuid.

commit_list
GET /repositories/{workspace}/{repo_slug}/commits. Requires workspace and repo_slug. Query fields: include, exclude, pagelen, and page.

listen
This does not call the service. It waits for a workflow message. Use a message start event, a message catch event, or a message boundary event.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here.

operation
Official Bitbucket Cloud 2.0 verb. EXACT: repo_get, repo_list, file_get, pr_create, pr_get, pr_merge, pipeline_run, pipeline_get, commit_list, listen. Example: pr_create.
Optional.
Allowed values: text.

workspace
Workspace slug (path). Example: acme.
Optional on the form. Required for repo_get, repo_list, file_get, pr_create, pr_get, pr_merge, and 3 more.
Allowed values: text.

repo_slug
Repository slug (path). Example: api.
Optional on the form. Required for repo_get, file_get, pr_create, pr_get, pr_merge, pipeline_run, pipeline_get, and commit_list.
Allowed values: text.

path
file_get file path. Example: README.md.
Optional on the form. Required for file_get.
Allowed values: text.

commit
file_get commit/revision. Example: main.
Optional on the form. Required for file_get.
Allowed values: text.

pagelen
Page size for repo_list / commit_list. Example: 25.
Optional.
Also sent on repo_list and commit_list.
Allowed values: a number.

page
Page number for repo_list / commit_list. Example: 1.
Optional.
Also sent on repo_list and commit_list.
Allowed values: a number.

q
repo_list query filter. Example: name="api".
Optional.
Also sent on repo_list.
Allowed values: text.

title
pr_create body title. Example: Fix login timeout.
Optional on the form. Required for pr_create.
Allowed values: text.

source
pr_create official source {branch:{name}}. Example: {"branch":{"name":"feature/login"}}.
Optional on the form. Required for pr_create.
Allowed values: an object.

destination
pr_create official destination {branch:{name}}. Example: {"branch":{"name":"main"}}.
Optional.
Also sent on pr_create.
Allowed values: an object.

description
pr_create body description (markdown).
Optional.
Also sent on pr_create.
Allowed values: text.

id
Pull request id for pr_get / pr_merge. Example: 42.
Optional on the form. Required for pr_get and pr_merge.
Allowed values: text.

target
pipeline_run official target {type, ref_type, ref_name} or {type: pipeline_commit_target, commit:{hash, type}}. Example: {"type":"pipeline_ref_target","ref_type":"branch","ref_name":"main"}.
Optional.
Also sent on pipeline_run.
Allowed values: an object.

pipeline_uuid
pipeline_get path UUID (with braces). Example: {1a2b-…}.
Optional on the form. Required for pipeline_get.
Allowed values: text.

include
commit_list query include (ref to include, e.g. a branch). Example: master.
Optional.
Also sent on commit_list.
Allowed values: text.

exclude
commit_list query exclude (ref to exclude). Example: develop.
Optional.
Also sent on commit_list.
Allowed values: text.

close_source_branch
pr_create / pr_merge close_source_branch. Example: true.
Optional.
Also sent on pr_create and pr_merge.
Allowed values: true or false.

type
pr_merge body type (must be pullrequest). Example: pullrequest.
Optional.
Also sent on pr_merge.
Allowed values: text.

message
pr_merge commit message.
Optional.
Also sent on pr_merge.
Allowed values: text.

merge_strategy
pr_merge merge_strategy. EXACT: merge_commit, squash, fast_forward. Example: squash.
Optional.
Also sent on pr_merge.
Allowed values: text.

variables
pipeline_run body variables: [{key, value, secured}].
Optional.
Also sent on pipeline_run.
Allowed values: a list.

role
repo_list query role. EXACT: owner, admin, contributor, member.
Optional.
Also sent on repo_list.
Allowed values: text.

pull_request_id
Pull request id for pr_get / pr_merge (alias of path id). Example: 42.
Optional.
Allowed values: text.

Output port: output

You receive this object when the call succeeds. Success {status:ok, http_status, data}. Inbound webhook events (:listen) emit normalized event data on output.

status
Exact ok on HTTP 2xx. Absent on failure.
Optional.
Allowed values: text.

http_status
Provider HTTP status code.
Optional.
Allowed values: a number.

data
Parsed JSON body from the official API, or raw text.
Optional.
Allowed values: an object.

Settings

Operation
Official API operation. EXACT: repo_get, repo_list, file_get, pr_create, pr_get, pr_merge, pipeline_run, pipeline_get, commit_list, listen.
Required.
Default: repo_get.
Allowed values: repo_get:Repo Get, repo_list:Repo List, file_get:File Get, pr_create:PR Create, pr_get:PR Get, pr_merge:PR Merge, pipeline_run:Pipeline Run, pipeline_get:Pipeline Get, commit_list:Commit List, listen:Listen (Incoming):listen.

Access Token
Atlassian API token (app passwords retired 2026-07-28). Basic auth with Atlassian account email. OAuth Bearer is an alternative the engine cannot switch at runtime.
Required.
Allowed values: a secret value. It is never logged.

Email
Atlassian account email (Basic username). Not the Bitbucket username.
Required.
Allowed values: text.

Timeout (seconds)
Connect + read timeout. Default 25. Keep at or below the daemon stateful budget (~300s).
Optional.
Default: 25.
Allowed values: a number.

Pull Request Id
Pull request id for pr_get / pr_merge (alias of path id). Example: 42.
Optional.
Allowed values: text.

Webhook Key
A setting for this node.
Optional.
Allowed values: text.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later. The message operation does not use HTTP, so an HTTP status does not apply to it.
