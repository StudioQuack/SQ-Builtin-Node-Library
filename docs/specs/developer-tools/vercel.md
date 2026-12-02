VERCEL

What this node is for

This node is for Vercel. Vercel REST API.
Docs: https://vercel.com/docs/rest-api.
Operations: deploy_create, deploy_get, deploy_list, deploy_cancel, deploy_delete, project_get, project_create, env_set, domain_get, listen.
Auth secret token is instance config only (never on INPUT, never logged).
Failures are output.error.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting token is sent on the Authorization header as Bearer, then the token.
The base address is https://api.vercel.com.
Choosing listen waits for an incoming webhook and does not use the input port.

Operations

deploy_create
POST https://api.vercel.com/v13/deployments
Required fields: name.
Query fields: teamId.
Body fields: name, project, gitSource, files, target, regions.

deploy_get
GET https://api.vercel.com/v13/deployments/{id}
Required fields: id.
Query fields: teamId.

deploy_list
GET https://api.vercel.com/v7/deployments
Required fields: none.
Query fields: teamId, projectId, limit.

deploy_cancel
PATCH https://api.vercel.com/v12/deployments/{id}/cancel
Required fields: id.
Query fields: teamId.

deploy_delete
DELETE https://api.vercel.com/v13/deployments/{id}
Required fields: id.
Query fields: teamId.

project_get
GET https://api.vercel.com/v9/projects/{idOrName}
Required fields: idOrName.
Query fields: teamId.

project_create
POST https://api.vercel.com/v11/projects
Required fields: name.
Query fields: teamId.
Body fields: name, framework.

env_set
POST https://api.vercel.com/v10/projects/{idOrName}/env
Required fields: idOrName, key, value, type, target.
Query fields: teamId.
Body fields: key, value, type, target, gitBranch.

domain_get
GET https://api.vercel.com/v5/domains/{domain}
Required fields: domain.
Query fields: teamId.

listen
This operation waits for an incoming webhook. It does not call the vendor when the workflow reaches the node.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.

operation
Optional. Text. Which official API call to run. Prefer the instance config operation select. Example: 'deploy_create'.
Allowed values:
deploy_create (Deploy Create)
deploy_get (Deploy Get)
deploy_list (Deploy List)
deploy_cancel (Deploy Cancel)
deploy_delete (Deploy Delete)
project_get (Project Get)
project_create (Project Create)
env_set (Env Set)
domain_get (Domain Get)
listen (Listen (Incoming))

id
Optional. Text. Deployment id.
Allowed values: text. Leave it empty to omit it.
Required when the operation is deploy_get, deploy_cancel, or deploy_delete.

idOrName
Optional. Text. Project id or name.
Allowed values: text. Leave it empty to omit it.
Required when the operation is project_get or env_set.

domain
Optional. Text. Domain name.
Allowed values: text. Leave it empty to omit it.
Required when the operation is domain_get.

teamId
Optional. Text. Overrides config teamId.
Allowed values: text. Leave it empty to omit it.
Also sent on:
deploy_create as query
deploy_get as query
deploy_list as query
deploy_cancel as query
deploy_delete as query
project_get as query
project_create as query
env_set as query
domain_get as query

name
Optional. Text. Project name for deploy_create (required) and project_create (required). Example: marketing-site.
Allowed values: text. Leave it empty to omit it.
Required when the operation is deploy_create or project_create.

project
Optional. Text. Request-body parameter project for operation: deploy_create.
Allowed values: text. Leave it empty to omit it.
Also sent on deploy_create as body.

gitSource
Optional. Text. Git source for deploy_create as a JSON object; use this or files. Example: {"type":"github","repoId":"123456","ref":"main"}.
Allowed values: text. Leave it empty to omit it.
Also sent on deploy_create as body.

files
Optional. A list. Inline files for deploy_create when no gitSource is set: list of {file, data} (or {file, sha, size} for pre-uploaded files). Example: [{"file":"index.html","data":" HTML markup "}].
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Also sent on deploy_create as body.

projectId
Optional. Text. Query-string parameter projectId for operation: deploy_list.
Allowed values: text. Leave it empty to omit it.
Also sent on deploy_list as query.

limit
Optional. A number. Query-string parameter limit for operation: deploy_list.
Allowed values: a number. Leave it empty when you are not setting it.
Also sent on deploy_list as query.

framework
Optional. Text. Request-body parameter framework for operation: project_create.
Allowed values: text. Leave it empty to omit it.
Also sent on project_create as body.

key
Optional. Text. Environment variable name for env_set (required). Example: API_URL.
Allowed values: text. Leave it empty to omit it.
Required when the operation is env_set.

value
Optional. Text. Environment variable value for env_set (required). Example: https://api.example.com.
Allowed values: text. Leave it empty to omit it.
Required when the operation is env_set.

type
Optional. Text. Environment variable type for env_set (required). Example: encrypted.
Allowed values: plain, encrypted, sensitive, system, or secret.
Required when the operation is env_set.

target
Optional. Text. deploy_create: production then a vertical bar then staging. env_set: target environments as a JSON array string or list, e.g. ["production","preview","development"].
Allowed values: text. Leave it empty to omit it.
Required when the operation is env_set.
Also sent on deploy_create as body.

regions
Optional. A list. Optional deploy_create region codes. Example: ["iad1"].
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Also sent on deploy_create as body.

gitBranch
Optional. Text. env_set: preview-branch name when type is sensitive/encrypted and the var is branch-scoped. Example: feat-x.
Allowed values: text. Leave it empty to omit it.
Also sent on env_set as body.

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
deploy_create (Deploy Create)
deploy_get (Deploy Get)
deploy_list (Deploy List)
deploy_cancel (Deploy Cancel)
deploy_delete (Deploy Delete)
project_get (Project Get)
project_create (Project Create)
env_set (Env Set)
domain_get (Domain Get)
listen (Listen (Incoming))
Default: deploy_create.
Choosing listen waits for an incoming webhook and does not use the input port.

Token
Required. Secret text. Vercel access token. Authorization: Bearer.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Teamid
Optional. Text. Team id query on team-scoped calls.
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

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
