AZURE DEVOPS

What this node is for

This node is for Azure DevOps. Azure DevOps REST API.
Docs: https://learn.microsoft.com/en-us/rest/api/azure/devops/?view=azure-devops-rest-7.2.
Operations: workitem_create, workitem_get, workitem_update, workitem_query, workitem_comment, workitem_link, pr_create, pr_get, build_queue, build_get, release_get, git_push_listen, listen.
release_get uses per-op baseUrl https://vsrm.dev.azure.com (GET /{organization}/{project}/_apis/release/releases/{releaseId}).
Auth secret personal_access_token is instance config only (never on INPUT, never logged).

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting personal_access_token is sent as HTTP Basic, with the key as the username and an empty password.
The base address is https://dev.azure.com.
Choosing git_push_listen or listen waits for an incoming webhook and does not use the input port. The incoming request must carry the secret in the x-azure-devops-token header.

Operations

workitem_create
POST https://dev.azure.com/{organization}/{project}/_apis/wit/workitems/${type}
Required fields: organization, project, type, fields.
Query fields: api-version, validateOnly, bypassRules, suppressNotifications, $expand.
Body fields: fields.
fields is sent as $.
Content type: application/json-patch+json.

workitem_get
GET https://dev.azure.com/{organization}/{project}/_apis/wit/workitems/{id}
Required fields: organization, project, id.
Query fields: api-version, $expand.

workitem_update
PATCH https://dev.azure.com/{organization}/{project}/_apis/wit/workitems/{id}
Required fields: organization, project, id, operations.
Query fields: api-version, validateOnly, bypassRules, suppressNotifications.
Body fields: operations.
operations is sent as $.
Content type: application/json-patch+json.

workitem_query
POST https://dev.azure.com/{organization}/{project}/_apis/wit/wiql
Required fields: organization, project.
Query fields: api-version.
Body fields: query.

workitem_comment
POST https://dev.azure.com/{organization}/{project}/_apis/wit/workItems/{id}/comments
Required fields: organization, project, id.
Query fields: api-version.
Body fields: text.

workitem_link
PATCH https://dev.azure.com/{organization}/{project}/_apis/wit/workitems/{id}
Required fields: organization, project, id, operations.
Query fields: api-version.
Body fields: operations.
operations is sent as $.
Content type: application/json-patch+json.

pr_create
POST https://dev.azure.com/{organization}/{project}/_apis/git/repositories/{repositoryId}/pullrequests
Required fields: organization, project, repositoryId.
Query fields: api-version.
Body fields: sourceRefName, targetRefName, title, description, reviewers, isDraft.

pr_get
GET https://dev.azure.com/{organization}/{project}/_apis/git/repositories/{repositoryId}/pullrequests/{pullRequestId}
Required fields: organization, project, repositoryId, pullRequestId.
Query fields: api-version.

build_queue
POST https://dev.azure.com/{organization}/{project}/_apis/build/builds
Required fields: organization, project.
Query fields: api-version.
Body fields: definition, sourceBranch.

build_get
GET https://dev.azure.com/{organization}/{project}/_apis/build/builds/{buildId}
Required fields: organization, project, buildId.
Query fields: api-version.

release_get
GET https://vsrm.dev.azure.com/{organization}/{project}/_apis/release/releases/{releaseId}
Required fields: organization, project, releaseId.
Query fields: api-version.
This operation uses its own base address, shown above.

git_push_listen
This operation waits for an incoming webhook. It does not call the vendor when the workflow reaches the node.

listen
This operation waits for an incoming webhook. It does not call the vendor when the workflow reaches the node.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.

operation
Optional. Text. Which official API call to run. Prefer the instance config operation select. Example: 'workitem_create'.
Allowed values:
workitem_create (Workitem Create)
workitem_get (Workitem Get)
workitem_update (Workitem Update)
workitem_query (Workitem Query)
workitem_comment (Workitem Comment)
workitem_link (Workitem Link)
pr_create (PR Create)
pr_get (PR Get)
build_queue (Build Queue)
build_get (Build Get)
release_get (Release Get)
git_push_listen (Git Push (Incoming))
listen (Listen (Incoming))

id
Optional. Text. Work item id path for workitem_get/update/comment/link. Example: 131489.
Allowed values: text. Leave it empty to omit it.
Required when the operation is workitem_get, workitem_update, workitem_comment, or workitem_link.

type
Optional. Text. Work item type path ${type} for workitem_create. Example: Bug or Task or User Story or Feature or Epic.
Allowed values: text. Leave it empty to omit it.
Required when the operation is workitem_create.

query
Optional. Text. WIQL string body for workitem_query. Example: SELECT [System.Id] FROM WorkItems WHERE [System.WorkItemType] = 'Bug'.
Allowed values: text. Leave it empty to omit it.
Also sent on workitem_query as body.

api-version
Optional. Text. REST api-version query on every call. Set 7.2 or 7.2-preview.3. Example: 7.2.
Allowed values: text. Leave it empty to omit it.
Also sent on:
workitem_create as query
workitem_get as query
workitem_update as query
workitem_query as query
workitem_comment as query
workitem_link as query
pr_create as query
pr_get as query
build_queue as query
build_get as query
release_get as query

fields
Optional. A list. JSON Patch array sent as the whole workitem_create body (Content-Type application/json-patch+json). Each item is {op, path, value}. System.Title is required: [{"op":"add","path":"/fields/System.Title","value":"Bug"}].
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Required when the operation is workitem_create.

operations
Optional. A list. JSON Patch array sent as the whole workitem_update / workitem_link body. Example replace title: [{"op":"replace","path":"/fields/System.Title","value":"Fixed"}]. Link example: [{"op":"add","path":"/relations/-","value":{"rel":"System.LinkTypes.Hierarchy-Forward","url":"https://dev.azure.com/{org}/{project}/_apis/wit/workItems/42"}}].
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Required when the operation is workitem_update or workitem_link.

text
Optional. Text. Comment HTML/text for workitem_comment (body text). Example: Please review.
Allowed values: text. Leave it empty to omit it.
Also sent on workitem_comment as body.

repositoryId
Optional. Text. Git repository id for pr_create / pr_get.
Allowed values: text. Leave it empty to omit it.
Required when the operation is pr_create or pr_get.

sourceRefName
Optional. Text. Source branch ref for pr_create. Example: refs/heads/feature/login.
Allowed values: text. Leave it empty to omit it.
Also sent on pr_create as body.

targetRefName
Optional. Text. Target branch ref for pr_create. Example: refs/heads/main.
Allowed values: text. Leave it empty to omit it.
Also sent on pr_create as body.

title
Optional. Text. Pull request title for pr_create. Example: Add login.
Allowed values: text. Leave it empty to omit it.
Also sent on pr_create as body.

description
Optional. Text. Pull request description for pr_create.
Allowed values: text. Leave it empty to omit it.
Also sent on pr_create as body.

pullRequestId
Optional. Text. Pull request id for pr_get.
Allowed values: text. Leave it empty to omit it.
Required when the operation is pr_get.

definition
Optional. An object. Build definition for build_queue. Official shape {id: the definition id}. Example: {"id":12}.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on build_queue as body.

sourceBranch
Optional. Text. Branch to build for build_queue. Example: refs/heads/main.
Allowed values: text. Leave it empty to omit it.
Also sent on build_queue as body.

buildId
Optional. Text. Build id for build_get.
Allowed values: text. Leave it empty to omit it.
Required when the operation is build_get.

releaseId
Optional. Text. Release id for release_get (vsrm.dev.azure.com).
Allowed values: text. Leave it empty to omit it.
Required when the operation is release_get.

$expand
Optional. Text. Work item expand for workitem_get (and optional create).
Allowed values: None, Relations, Fields, Links, or All.
Also sent on workitem_create as query, workitem_get as query.

validateOnly
Optional. Yes or no. Query validateOnly for workitem_create/update: validate without saving. Example: false.
Allowed values: yes or no.
Stored default: no.
Also sent on workitem_create as query, workitem_update as query.

bypassRules
Optional. Yes or no. Query bypassRules for workitem_create/update: skip work-item type rules. Example: false.
Allowed values: yes or no.
Stored default: no.
Also sent on workitem_create as query, workitem_update as query.

suppressNotifications
Optional. Yes or no. Query suppressNotifications for workitem_create/update. Example: false.
Allowed values: yes or no.
Stored default: no.
Also sent on workitem_create as query, workitem_update as query.

reviewers
Optional. A list. Optional reviewers for pr_create: [{id or descriptor}]. Example: [{"id":"d291b0c4- and similar values"}].
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Also sent on pr_create as body.

isDraft
Optional. Yes or no. Create the PR as draft (pr_create). Example: false.
Allowed values: yes or no.
Stored default: no.
Also sent on pr_create as body.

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
workitem_create (Workitem Create)
workitem_get (Workitem Get)
workitem_update (Workitem Update)
workitem_query (Workitem Query)
workitem_comment (Workitem Comment)
workitem_link (Workitem Link)
pr_create (PR Create)
pr_get (PR Get)
build_queue (Build Queue)
build_get (Build Get)
release_get (Release Get)
git_push_listen (Git Push (Incoming))
listen (Listen (Incoming))
Default: workitem_create.
Choosing git_push_listen or listen waits for an incoming webhook and does not use the input port.

Personal Access Token
Required. Secret text. Azure DevOps PAT. Sent as HTTP Basic with an empty username and the PAT as the password (:PAT). Never logged.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Organization
Required. Text. Azure DevOps organization.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Project
Required. Text. Project name or id.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

$expand
Optional. Text. Work item expand for workitem_get (and optional create).
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Suppressnotifications
Optional. Yes or no. Query suppressNotifications for workitem_create/update. Example: false.
Allowed values: yes or no.
Default: empty.

Validateonly
Optional. Yes or no. Query validateOnly for workitem_create/update: validate without saving. Example: false.
Allowed values: yes or no.
Default: empty.

Bypassrules
Optional. Yes or no. Query bypassRules for workitem_create/update: skip work-item type rules. Example: false.
Allowed values: yes or no.
Default: empty.

Fields
Optional. A list. JSON Patch array sent as the whole workitem_create body (Content-Type application/json-patch+json). Each item is {op, path, value}. System.Title is required: [{"op":"add","path":"/fields/System.Title","value":"Bug"}]. Common paths: /fields/System.Title, /fields/System.Description, /fields/System.AssignedTo, /fields/System.AreaPath, /fields/System.IterationPath, /fields/System.Tags, /fields/Microsoft.VSTS.Common.Priority.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Type
Optional. Text. Work item type path ${type} for workitem_create. Example: Bug or Task or User Story or Feature or Epic.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

ID
Optional. Text. Work item id path for workitem_get/update/comment/link. Example: 131489.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Operations
Optional. A list. JSON Patch array sent as the whole workitem_update / workitem_link body. Example replace title: [{"op":"replace","path":"/fields/System.Title","value":"Fixed"}]. Link example: [{"op":"add","path":"/relations/-","value":{"rel":"System.LinkTypes.Hierarchy-Forward","url":"https://dev.azure.com/{org}/{project}/_apis/wit/workItems/42"}}].
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Query
Optional. Text. WIQL string body for workitem_query. Example: SELECT [System.Id] FROM WorkItems WHERE [System.WorkItemType] = 'Bug'.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Text
Optional. Text. Comment HTML/text for workitem_comment (body text). Example: Please review.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Reviewers
Optional. A list. Optional reviewers for pr_create: [{id or descriptor}]. Example: [{"id":"d291b0c4- and similar values"}].
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Targetrefname
Optional. Text. Target branch ref for pr_create. Example: refs/heads/main.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Title
Optional. Text. Pull request title for pr_create. Example: Add login.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Sourcerefname
Optional. Text. Source branch ref for pr_create. Example: refs/heads/feature/login.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Description
Optional. Text. Pull request description for pr_create.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Repositoryid
Optional. Text. Git repository id for pr_create / pr_get.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Isdraft
Optional. Yes or no. Create the PR as draft (pr_create). Example: false.
Allowed values: yes or no.
Default: empty.

Pullrequestid
Optional. Text. Pull request id for pr_get.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Sourcebranch
Optional. Text. Branch to build for build_queue. Example: refs/heads/main.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Definition
Optional. An object. Build definition for build_queue. Official shape {id: the definition id}. Example: {"id":12}.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Buildid
Optional. Text. Build id for build_get.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Releaseid
Optional. Text. Release id for release_get (vsrm.dev.azure.com).
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Timeout (seconds)
Optional. A number. Stored name: timeout_seconds. Connect + read timeout. Default 25. Keep at or below the daemon stateful budget (~300s).
Allowed values: a number.
Default: 25.

api-version
Optional. Text. Default REST api-version when INPUT api-version is empty. Example: 7.2.
Allowed values: text, unless the description above names a tighter set.
Default: 7.2.

Webhook Key
Optional. A webhook key. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values: a webhook key from this environment.
Default: empty.

Service Hook Header Secret
Optional. Secret text. Stored name: webhook_secret. Provider webhook secret verified in constant time against inbound header X-Azure-DevOps-Token. Never logged.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Webhook Auth Header Name
Optional. Text. Stored name: webhook_header_name. HTTP header name carrying the provider webhook secret (default: X-Azure-DevOps-Token).
Allowed values: text, unless the description above names a tighter set.
Default: X-Azure-DevOps-Token.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
