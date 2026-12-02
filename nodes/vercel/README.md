VERCEL

What this node is for

https://vercel.com/docs/rest-api. Operations: deploy_create, deploy_get, deploy_list,
deploy_cancel, deploy_delete, project_get, project_create, env_set, domain_get, listen.
Auth secret token is instance config only (never on INPUT, never logged). Failures are
output.error.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://api.vercel.com. The Token setting is sent as an Authorization Bearer
token. On success the output has status ok, the HTTP status, and data with the parsed
body. Leave optional fields blank when you are not using them. Keep credentials in the
settings. A listen or trigger operation does not call the vendor. The input port is not
used. Set the webhook key. The event starts a message event.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

deploy_create

POST https://api.vercel.com/v13/deployments. Requires name. Body fields: name, project,
gitSource, files, target, and regions. Query fields: teamId.

deploy_get

GET https://api.vercel.com/v13/deployments/{id}. Requires id. Path fields: id. Query
fields: teamId.

deploy_list

GET https://api.vercel.com/v7/deployments. No input field is marked required. Query
fields: teamId, projectId, and limit.

deploy_cancel

PATCH https://api.vercel.com/v12/deployments/{id}/cancel. Requires id. Path fields: id.
Query fields: teamId.

deploy_delete

DELETE https://api.vercel.com/v13/deployments/{id}. Requires id. Path fields: id. Query
fields: teamId.

project_get

GET https://api.vercel.com/v9/projects/{idOrName}. Requires idOrName. Path fields:
idOrName. Query fields: teamId.

project_create

POST https://api.vercel.com/v11/projects. Requires name. Body fields: name and
framework. Query fields: teamId.

env_set

POST https://api.vercel.com/v10/projects/{idOrName}/env. Requires idOrName, key, value,
type, and target. Path fields: idOrName. Body fields: key, value, type, target, and
gitBranch. Query fields: teamId.

domain_get

GET https://api.vercel.com/v5/domains/{domain}. Requires domain. Path fields: domain.
Query fields: teamId.

listen

This choice does not call the vendor. It receives an inbound webhook and the workflow
starts from a message event. The input port is not used on that path. Set the webhook
key so the engine can route the call.

Input port: input

This port is required. Send one object. Do not put secrets on this port. Per-operation
fields. Do not put secrets here.

operation

Which official API call to run. Accepted values: deploy_create or deploy_get or
deploy_list or deploy_cancel or deploy_delete or project_get or project_create or
env_set or domain_get or listen. Prefer the instance config operation select. Example:
'deploy_create'. Optional.
Allowed values: deploy_create, deploy_get, deploy_list, deploy_cancel, deploy_delete, project_get, project_create, env_set, domain_get, and listen.

id

Deployment id. Optional here. Required for deploy_get, deploy_cancel, and deploy_delete.
Allowed values: text.

idOrName

Project id or name. Optional here. Required for project_get and env_set.
Allowed values: text.

domain

Domain name. Optional here. Required for domain_get.
Allowed values: text.

teamId

Overrides config teamId. Optional.
Allowed values: text.

name

Project name for deploy_create (required) and project_create (required). Example:
marketing-site. Optional here. Required for deploy_create and project_create.
Allowed values: text.

project

Project. Deploy_create can send it in the JSON body. Optional.
Allowed values: text.

gitSource

Git source for deploy_create as a JSON object; use this or files. Example:
{"type":"github","repoId":"123456","ref":"main"}. Optional.
Allowed values: text.

files

Inline files for deploy_create when no gitSource is set: list of {file, data} (or {file,
sha, size} for pre-uploaded files). Example: [{"file":"index.html","data":"Hi"}].
Optional.
Allowed values: a list.

projectId

ProjectId. Deploy_list can send it as a query parameter. Optional.
Allowed values: text.

limit

Limit. Deploy_list can send it as a query parameter. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

framework

Framework. Project_create can send it in the JSON body. Optional.
Allowed values: text.

key

Environment variable name for env_set (required). Example: API_URL. Optional here.
Required for env_set.
Allowed values: text.

value

Environment variable value for env_set (required). Example: https://api.example.com.
Optional here. Required for env_set.
Allowed values: text.

type

Environment variable type for env_set (required). Accepted values: plain or encrypted or
sensitive or system or secret. Example: encrypted. Optional here. Required for env_set.
Allowed values: plain, encrypted, sensitive, system, and secret.

target

deploy_create: production or staging. env_set: target environments as a JSON array
string or list, e.g. ["production","preview","development"].
https://vercel.com/docs/rest-api/reference/endpoints/deployments/create-a-new-deployment
Optional here. Required for env_set.
Allowed values: text.

regions

Optional deploy_create region codes. Example: ["iad1"]. Optional.
Allowed values: a list.

gitBranch

env_set: preview-branch name when type is sensitive/encrypted and the var is
branch-scoped. Example: feat-x. Optional.
Allowed values: text.

Output port: output

The node returns one object on this port. Success {status:ok, http_status, data}.
Inbound webhook events (:listen) emit normalized event data on output. Errors raise a
workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED,
an HTTP status code, REQUEST_FAILED); secrets are redacted.

status

Exact ok on HTTP 2xx. Absent on failure. Optional.
Allowed values: text.

http_status

Provider HTTP status code. Optional.
Allowed values: a number.

data

Parsed JSON body from the official API, or raw text. Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Official API operation. Accepted values: deploy_create, deploy_get, deploy_list,
deploy_cancel, deploy_delete, project_get, project_create, env_set, domain_get, listen.
Required.
Allowed values: deploy_create, deploy_get, deploy_list, deploy_cancel, deploy_delete, project_get, project_create, env_set, domain_get, and listen.
Default: deploy_create.

Token

Vercel access token. Authorization: Bearer. Store this as a credential. Do not send it
on the input. Required.
Allowed values: a secret.

Teamid

Team id query on team-scoped calls. Optional.
Allowed values: text.

Timeout (seconds)

Connect + read timeout. Default 25. Keep at or below the daemon stateful budget (~300s).
Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

Webhook Key

Webhook key. The engine uses this key to route an inbound webhook to this node.
Optional.
Allowed values: a webhook key.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Success {status:ok,
http_status, data}. Inbound webhook events (:listen) emit normalized event data on
output. Errors raise a workflow error for the error boundary event (INVALID_INPUT,
AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets are redacted.
