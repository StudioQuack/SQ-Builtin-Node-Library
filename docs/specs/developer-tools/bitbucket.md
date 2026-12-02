BITBUCKET

What this node is for

This node is for Bitbucket. Bitbucket Cloud REST 2.0.
Bitbucket Cloud REST 2.0.
Docs: https://developer.atlassian.com/cloud/bitbucket/rest/ pr_create takes title, source {branch:{name}}, destination {branch:{name}}, description.
pr_merge takes type, message, merge_strategy, close_source_branch.
pipeline_run takes target + variables.
Auth: HTTP Basic email + access_token (app password).

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
HTTP Basic uses the setting email as the username and access_token as the password.
The base address is https://api.bitbucket.org/2.0.
Choosing listen waits for an incoming webhook and does not use the input port.

Operations

repo_get
GET https://api.bitbucket.org/2.0/repositories/{workspace}/{repo_slug}
Required fields: workspace, repo_slug.

repo_list
GET https://api.bitbucket.org/2.0/repositories/{workspace}
Required fields: workspace.
Query fields: pagelen, page, q, role.

file_get
GET https://api.bitbucket.org/2.0/repositories/{workspace}/{repo_slug}/src/{commit}/{path}
Required fields: workspace, repo_slug, commit, path.

pr_create
POST https://api.bitbucket.org/2.0/repositories/{workspace}/{repo_slug}/pullrequests
Required fields: workspace, repo_slug, title, source.
Body fields: title, source, destination, description, close_source_branch.

pr_get
GET https://api.bitbucket.org/2.0/repositories/{workspace}/{repo_slug}/pullrequests/{id}
Required fields: workspace, repo_slug, id.

pr_merge
POST https://api.bitbucket.org/2.0/repositories/{workspace}/{repo_slug}/pullrequests/{id}/merge
Required fields: workspace, repo_slug, id.
Body fields: type, message, close_source_branch, merge_strategy.

pipeline_run
POST https://api.bitbucket.org/2.0/repositories/{workspace}/{repo_slug}/pipelines
Required fields: workspace, repo_slug.
Body fields: target, variables.

pipeline_get
GET https://api.bitbucket.org/2.0/repositories/{workspace}/{repo_slug}/pipelines/{pipeline_uuid}
Required fields: workspace, repo_slug, pipeline_uuid.

commit_list
GET https://api.bitbucket.org/2.0/repositories/{workspace}/{repo_slug}/commits
Required fields: workspace, repo_slug.
Query fields: include, exclude, pagelen, page.

listen
This operation waits for an incoming webhook. It does not call the vendor when the workflow reaches the node.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.

operation
Optional. Text. Official Bitbucket Cloud 2.0 verb. Example: pr_create.
Allowed values:
repo_get (Repo Get)
repo_list (Repo List)
file_get (File Get)
pr_create (PR Create)
pr_get (PR Get)
pr_merge (PR Merge)
pipeline_run (Pipeline Run)
pipeline_get (Pipeline Get)
commit_list (Commit List)
listen (Listen (Incoming))
Leave this blank to use the Operation setting.

workspace
Optional. Text. Workspace slug (path). Example: acme.
Allowed values: text. Leave it empty to omit it.
Required when the operation is repo_get, repo_list, file_get, pr_create, pr_get, pr_merge, pipeline_run, pipeline_get, or commit_list.

repo_slug
Optional. Text. Repository slug (path). Example: api.
Allowed values: text. Leave it empty to omit it.
Required when the operation is repo_get, file_get, pr_create, pr_get, pr_merge, pipeline_run, pipeline_get, or commit_list.

path
Optional. Text. file_get file path. Example: README.md.
Allowed values: text. Leave it empty to omit it.
Required when the operation is file_get.

commit
Optional. Text. file_get commit/revision. Example: main.
Allowed values: text. Leave it empty to omit it.
Required when the operation is file_get.

pagelen
Optional. A number. Page size for repo_list / commit_list. Example: 25.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on repo_list as query, commit_list as query.

page
Optional. A number. Page number for repo_list / commit_list. Example: 1.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on repo_list as query, commit_list as query.

q
Optional. Text. repo_list query filter. Example: name="api".
Allowed values: text. Leave it empty to omit it.
Also sent on repo_list as query.

title
Optional. Text. pr_create body title. Example: Fix login timeout.
Allowed values: text. Leave it empty to omit it.
Required when the operation is pr_create.

source
Optional. An object. pr_create official source {branch:{name}}. Example: {"branch":{"name":"feature/login"}}.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Required when the operation is pr_create.

destination
Optional. An object. pr_create official destination {branch:{name}}. Example: {"branch":{"name":"main"}}.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on pr_create as body.

description
Optional. Text. pr_create body description (markdown).
Allowed values: text. Leave it empty to omit it.
Also sent on pr_create as body.

id
Optional. Text. Pull request id for pr_get / pr_merge. Example: 42.
Allowed values: text. Leave it empty to omit it.
Required when the operation is pr_get or pr_merge.

target
Optional. An object. pipeline_run official target {type, ref_type, ref_name} or {type: pipeline_commit_target, commit:{hash, type}}. Example: {"type":"pipeline_ref_target","ref_type":"branch","ref_name":"main"}.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on pipeline_run as body.

pipeline_uuid
Optional. Text. pipeline_get path UUID (with braces). Example: {1a2b- and similar values}.
Allowed values: text. Leave it empty to omit it.
Required when the operation is pipeline_get.

include
Optional. Text. commit_list query include (ref to include, e.g. a branch). Example: master.
Allowed values: text. Leave it empty to omit it.
Also sent on commit_list as query.

exclude
Optional. Text. commit_list query exclude (ref to exclude). Example: develop.
Allowed values: text. Leave it empty to omit it.
Also sent on commit_list as query.

close_source_branch
Optional. Yes or no. pr_create / pr_merge close_source_branch. Example: true.
Allowed values: yes or no.
Also sent on pr_create as body, pr_merge as body.

type
Optional. Text. pr_merge body type (must be pullrequest). Example: pullrequest.
Allowed values: text. Leave it empty to omit it.
Also sent on pr_merge as body.

message
Optional. Text. pr_merge commit message.
Allowed values: text. Leave it empty to omit it.
Also sent on pr_merge as body.

merge_strategy
Optional. Text. pr_merge merge_strategy. Example: squash.
Allowed values: merge_commit, squash, or fast_forward.
Also sent on pr_merge as body.

variables
Optional. A list. pipeline_run body variables: [{key, value, secured}].
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Also sent on pipeline_run as body.

role
Optional. Text. repo_list query role.
Allowed values: owner, admin, contributor, or member.
Also sent on repo_list as query.

pull_request_id
Optional. Text. Pull request id for pr_get / pr_merge (alias of path id). Example: 42.
Allowed values: text. Leave it empty to omit it.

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
repo_get (Repo Get)
repo_list (Repo List)
file_get (File Get)
pr_create (PR Create)
pr_get (PR Get)
pr_merge (PR Merge)
pipeline_run (Pipeline Run)
pipeline_get (Pipeline Get)
commit_list (Commit List)
listen (Listen (Incoming))
Default: repo_get.
Choosing listen waits for an incoming webhook and does not use the input port.

Access Token
Required. Secret text. Atlassian API token (app passwords retired 2026-07-28). Basic auth with Atlassian account email. OAuth Bearer is an alternative the engine cannot switch at runtime, prefer API token.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Email
Required. Text. Atlassian account email (Basic username). Not the Bitbucket username.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Timeout (seconds)
Optional. A number. Stored name: timeout_seconds. Connect + read timeout. Default 25. Keep at or below the daemon stateful budget (~300s).
Allowed values: a number.
Default: 25.

Pull Request Id
Optional. Text. Pull request id for pr_get / pr_merge (alias of path id). Example: 42.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Webhook Key
Optional. A webhook key. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values: a webhook key from this environment.
Default: empty.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
