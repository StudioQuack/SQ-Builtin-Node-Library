AZURE DEVOPS

What this node is for

Azure DevOps REST (api-version 7.2) via this node. Docs: https://learn.microsoft.com/en-us/rest/api/azure/devops/?view=azure-devops-rest-7.2.

How it works

Use it for Azure DevOps REST API. Calls go to https://dev.azure.com. The node sends HTTP Basic authentication using the credentials in the settings. The password or API key is a secret and is never logged. Pick an operation, then send the fields that operation needs. git_push_listen and listen does not call the service. It waits for a workflow message on a message start, catch, or boundary event. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

workitem_create
POST /{organization}/{project}/_apis/wit/workitems/${type}. Requires organization, project, type, and fields. Query fields: api-version, validateOnly, bypassRules, suppressNotifications, and $expand. Fields is the entire request body.

workitem_get
GET /{organization}/{project}/_apis/wit/workitems/{id}. Requires organization, project, and id. Query fields: api-version and $expand.

workitem_update
PATCH /{organization}/{project}/_apis/wit/workitems/{id}. Requires organization, project, id, and operations. Query fields: api-version, validateOnly, bypassRules, and suppressNotifications. Operations is the entire request body.

workitem_query
POST /{organization}/{project}/_apis/wit/wiql. Requires organization and project. Also sends query. Query fields: api-version.

workitem_comment
POST /{organization}/{project}/_apis/wit/workItems/{id}/comments. Requires organization, project, and id. Also sends text. Query fields: api-version.

workitem_link
PATCH /{organization}/{project}/_apis/wit/workitems/{id}. Requires organization, project, id, and operations. Query fields: api-version. Operations is the entire request body.

pr_create
POST /{organization}/{project}/_apis/git/repositories/{repositoryId}/pullrequests. Requires organization, project, and repositoryId. Also sends sourceRefName, targetRefName, title, description, reviewers, and isDraft. Query fields: api-version.

pr_get
GET /{organization}/{project}/_apis/git/repositories/{repositoryId}/pullrequests/{pullRequestId}. Requires organization, project, repositoryId, and pullRequestId. Query fields: api-version.

build_queue
POST /{organization}/{project}/_apis/build/builds. Requires organization and project. Also sends definition and sourceBranch. Query fields: api-version.

build_get
GET /{organization}/{project}/_apis/build/builds/{buildId}. Requires organization, project, and buildId. Query fields: api-version.

release_get
GET /{organization}/{project}/_apis/release/releases/{releaseId}. Requires organization, project, and releaseId. Query fields: api-version.

git_push_listen
This does not call the service. It waits for a workflow message. Use a message start event, a message catch event, or a message boundary event.

listen
This does not call the service. It waits for a workflow message. Use a message start event, a message catch event, or a message boundary event.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here.

operation
Which official API call to run. EXACT values: workitem_create, workitem_get, workitem_update, workitem_query, workitem_comment, workitem_link, pr_create, pr_get, build_queue, build_get, release_get, git_push_listen, listen. Prefer the instance config operation select.
Optional.
Allowed values: text.

id
Work item id path for workitem_get/update/comment/link. Example: 131489.
Optional on the form. Required for workitem_get, workitem_update, workitem_comment, and workitem_link.
Allowed values: text.

type
Work item type path ${type} for workitem_create. Example: Bug, Task, User Story, Feature, Epic.
Optional on the form. Required for workitem_create.
Allowed values: text.

query
WIQL string body for workitem_query. Example: SELECT [System.Id] FROM WorkItems WHERE [System.WorkItemType] = 'Bug'.
Optional.
Also sent on workitem_query.
Allowed values: text.

api-version
REST api-version query on every call. Set 7.2 or 7.2-preview.3. Example: 7.2.
Optional.
Also sent on workitem_create, workitem_get, workitem_update, workitem_query, workitem_comment, workitem_link, and 5 more.
Allowed values: text.

fields
JSON Patch array sent as the whole workitem_create body (Content-Type application/json-patch+json). Each item is {op, path, value}. System.Title is required: [{"op":"add","path":"/fields/System.Title","value":"Bug"}].
Optional on the form. Required for workitem_create.
The node sends this value as the entire request body.
Allowed values: a list.

operations
JSON Patch array sent as the whole workitem_update / workitem_link body. Example replace title: [{"op":"replace","path":"/fields/System.Title","value":"Fixed"}]. Link example: [{"op":"add","path":"/relations/-","value":{"rel":"System.LinkTypes.Hierarchy-Forward","url":"https://dev.azure.com/{org}/{project}/_apis/wit/workItems/42"}}].
Optional on the form. Required for workitem_update and workitem_link.
The node sends this value as the entire request body.
Allowed values: a list.

text
Comment HTML/text for workitem_comment (body text). Example: Please review.
Optional.
Also sent on workitem_comment.
Allowed values: text.

repositoryId
Git repository id for pr_create / pr_get.
Optional on the form. Required for pr_create and pr_get.
Allowed values: text.

sourceRefName
Source branch ref for pr_create. Example: refs/heads/feature/login.
Optional.
Also sent on pr_create.
Allowed values: text.

targetRefName
Target branch ref for pr_create. Example: refs/heads/main.
Optional.
Also sent on pr_create.
Allowed values: text.

title
Pull request title for pr_create. Example: Add login.
Optional.
Also sent on pr_create.
Allowed values: text.

description
Pull request description for pr_create.
Optional.
Also sent on pr_create.
Allowed values: text.

pullRequestId
Pull request id for pr_get.
Optional on the form. Required for pr_get.
Allowed values: text.

definition
Build definition for build_queue. Official shape {id: definitionId }. Example: {"id":12}.
Optional.
Also sent on build_queue.
Allowed values: an object.

sourceBranch
Branch to build for build_queue. Example: refs/heads/main.
Optional.
Also sent on build_queue.
Allowed values: text.

buildId
Build id for build_get.
Optional on the form. Required for build_get.
Allowed values: text.

releaseId
Release id for release_get (vsrm.dev.azure.com).
Optional on the form. Required for release_get.
Allowed values: text.

$expand
Work item expand for workitem_get (and optional create). EXACT: None, Relations, Fields, Links, All.
Optional.
Also sent on workitem_create and workitem_get.
Allowed values: text.

validateOnly
Query validateOnly for workitem_create/update: validate without saving. Example: false.
Optional.
Also sent on workitem_create and workitem_update.
Allowed values: true or false.

bypassRules
Query bypassRules for workitem_create/update: skip work-item type rules. Example: false.
Optional.
Also sent on workitem_create and workitem_update.
Allowed values: true or false.

suppressNotifications
Query suppressNotifications for workitem_create/update. Example: false.
Optional.
Also sent on workitem_create and workitem_update.
Allowed values: true or false.

reviewers
Optional reviewers for pr_create: [{id or descriptor}]. Example: [{"id":"d291b0c4-…"}].
Optional.
Also sent on pr_create.
Allowed values: a list.

isDraft
Create the PR as draft (pr_create). Example: false.
Optional.
Also sent on pr_create.
Allowed values: true or false.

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
Official API operation. EXACT: workitem_create, workitem_get, workitem_update, workitem_query, workitem_comment, workitem_link, pr_create, pr_get, build_queue, build_get, release_get, git_push_listen, listen.
Required.
Default: workitem_create.
Allowed values: workitem_create:Workitem Create, workitem_get:Workitem Get, workitem_update:Workitem Update, workitem_query:Workitem Query, workitem_comment:Workitem Comment, workitem_link:Workitem Link, pr_create:PR Create, pr_get:PR Get, build_queue:Build Queue, build_get:Build Get, release_get:Release Get, git_push_listen:Git Push (Incoming):listen, listen:Listen (Incoming):listen.

Personal Access Token
Azure DevOps PAT. Sent as HTTP Basic with an empty username and the PAT as the password (:PAT). Never logged.
Required.
Allowed values: a secret value. It is never logged.

Organization
Azure DevOps organization.
Required.
Allowed values: text.

Project
Project name or id.
Required.
Allowed values: text.

$expand
Work item expand for workitem_get (and optional create). EXACT: None, Relations, Fields, Links, All.
Optional.
Allowed values: text.

Suppressnotifications
Query suppressNotifications for workitem_create/update. Example: false.
Optional.
Allowed values: true or false.

Validateonly
Query validateOnly for workitem_create/update: validate without saving. Example: false.
Optional.
Allowed values: true or false.

Bypassrules
Query bypassRules for workitem_create/update: skip work-item type rules. Example: false.
Optional.
Allowed values: true or false.

Fields
JSON Patch array sent as the whole workitem_create body (Content-Type application/json-patch+json). Each item is {op, path, value}. System.Title is required: [{"op":"add","path":"/fields/System.Title","value":"Bug"}].
Optional.
Allowed values: a list.

Type
Work item type path ${type} for workitem_create. Example: Bug, Task, User Story, Feature, Epic.
Optional.
Allowed values: text.

ID
Work item id path for workitem_get/update/comment/link. Example: 131489.
Optional.
Allowed values: text.

Operations
JSON Patch array sent as the whole workitem_update / workitem_link body. Example replace title: [{"op":"replace","path":"/fields/System.Title","value":"Fixed"}]. Link example: [{"op":"add","path":"/relations/-","value":{"rel":"System.LinkTypes.Hierarchy-Forward","url":"https://dev.azure.com/{org}/{project}/_apis/wit/workItems/42"}}].
Optional.
Allowed values: a list.

Query
WIQL string body for workitem_query. Example: SELECT [System.Id] FROM WorkItems WHERE [System.WorkItemType] = 'Bug'.
Optional.
Allowed values: text.

Text
Comment HTML/text for workitem_comment (body text). Example: Please review.
Optional.
Allowed values: text.

Reviewers
Optional reviewers for pr_create: [{id or descriptor}]. Example: [{"id":"d291b0c4-…"}].
Optional.
Allowed values: a list.

Targetrefname
Target branch ref for pr_create. Example: refs/heads/main.
Optional.
Allowed values: text.

Title
Pull request title for pr_create. Example: Add login.
Optional.
Allowed values: text.

Sourcerefname
Source branch ref for pr_create. Example: refs/heads/feature/login.
Optional.
Allowed values: text.

Description
Pull request description for pr_create.
Optional.
Allowed values: text.

Repositoryid
Git repository id for pr_create / pr_get.
Optional.
Allowed values: text.

Isdraft
Create the PR as draft (pr_create). Example: false.
Optional.
Allowed values: true or false.

Pullrequestid
Pull request id for pr_get.
Optional.
Allowed values: text.

Sourcebranch
Branch to build for build_queue. Example: refs/heads/main.
Optional.
Allowed values: text.

Definition
Build definition for build_queue. Official shape {id: definitionId }. Example: {"id":12}.
Optional.
Allowed values: an object.

Buildid
Build id for build_get.
Optional.
Allowed values: text.

Releaseid
Release id for release_get (vsrm.dev.azure.com).
Optional.
Allowed values: text.

Timeout (seconds)
Connect + read timeout. Default 25. Keep at or below the daemon stateful budget (~300s).
Optional.
Default: 25.
Allowed values: a number.

api-version
Default REST api-version when INPUT api-version is empty. Example: 7.2.
Optional.
Default: 7.2.
Allowed values: text.

Webhook Key
A setting for this node.
Optional.
Allowed values: text.

Service Hook Header Secret
Provider webhook secret verified in constant time against inbound header X-Azure-DevOps-Token. Never logged.
Optional.
Allowed values: a secret value. It is never logged.

Webhook Auth Header Name
HTTP header name carrying the provider webhook secret (default: X-Azure-DevOps-Token).
Optional.
Default: X-Azure-DevOps-Token.
Allowed values: text.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later. The message operation does not use HTTP, so an HTTP status does not apply to it.
