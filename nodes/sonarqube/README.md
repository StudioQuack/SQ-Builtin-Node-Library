SonarQube

What this node is for

SonarQube Web API via this node. Operations: project_get, project_create, issue_search, measures_get, qualitygate_get, qualitygate_status, listen. Auth secret token is instance config only (never on INPUT, never logged). Failures are output.error. JDK HTTP, official API only. Inbound webhooks: selecting the :listen operation (listen) via webhook_key (the webhook key) blocks the canvas INPUT port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is {base_url}/api. The node sends the token setting as a bearer token in the Authorization header.

SonarQube documents the Web API with a bearer token. Issue search needs browse permission on the project.

Operations

project_get

Sends GET to /components/show. Query fields: component.

project_create

Sends POST to /projects/create. Required input: organization, name, project. Query fields: organization, name, project, visibility, mainBranch.

issue_search

Sends GET to /issues/search. Query fields: organization, projects, projectKeys, componentKeys, assignees, issues, severities, impactSeverities, ps, p.

measures_get

Sends GET to /measures/component. Query fields: component, metricKeys.

qualitygate_get

Sends GET to /qualitygates/show. Query fields: id, name.

qualitygate_status

Sends GET to /qualitygates/project_status. Query fields: analysisId, projectId, projectKey, branch.

listen

This operation does not send an HTTP request. An inbound message starts the workflow, and the input port is not used for that call.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here. Path params such as id match the operation list placeholders.

operation
Which official API call to run. Prefer the instance config operation select. listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port). Example: 'project_get'.
Optional.
Allowed values: project_get, project_create, issue_search, measures_get, qualitygate_get, qualitygate_status, or listen.

component
Project key.
Optional.
Allowed values: text.

projectKey
Project key for QG status.
Optional.
Allowed values: text.

impactSeverities
Optional GET /issues/search query impactSeverities (INFO,LOW,MEDIUM,HIGH,BLOCKER). MQR filter; severities remains valid.
Optional.
Allowed values: text.

metricKeys
Comma-separated metric keys.
Optional.
Allowed values: text.

name
Project display name for project_create (required) or quality gate name for qualitygate_get. Example: Payments Service.
Optional.
Allowed values: text.

visibility
Project visibility for project_create. Empty uses the organization / instance default. Example: private.
Optional.
Allowed values: private or public.

mainBranch
Main branch name for project_create. Empty uses main. Example: master.
Optional.
Allowed values: text.

project
Project key for project_create (API query param project). Alias: projectKey.
Optional.
Allowed values: text.

id
Quality gate id for qualitygate_get.
Optional.
Allowed values: text.

organization
SonarCloud organization key for project_create and issue_search.
Optional.
Allowed values: text.

projects
Comma-separated project keys for issue_search.
Optional.
Allowed values: text.

projectKeys
Deprecated issue_search filter (comma-separated keys). Prefer projects or componentKeys.
Optional.
Allowed values: text.

assignees
Comma-separated assignee logins for issue_search.
Optional.
Allowed values: text.

issues
Comma-separated issue keys for issue_search.
Optional.
Allowed values: text.

projectId
Project id for qualitygate_status (alternative to projectKey).
Optional.
Allowed values: text.

analysisId
Analysis uuid for qualitygate_status.
Optional.
Allowed values: text.

branch
Optional branch for qualitygate_status.
Optional.
Allowed values: text.

componentKeys
Query-string parameter componentKeys for operation: issue_search.
Optional.
Allowed values: text.

severities
Query-string parameter severities for operation: issue_search.
Optional.
Allowed values: text.

ps
issue_search page size (ps). Max 500. Omitted when blank.
Optional.
Allowed values: a number.

p
issue_search page index (p). 1-based. Omitted when blank.
Optional.
Allowed values: a number.

Output port: output

You receive one object on this port when the node finishes. Success {status:ok, http_status, data}. Inbound webhook events (:listen) emit normalized event data on output. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
Absent on failure.
Optional.
Allowed values: ok on HTTP 2xx.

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
Official API operation. Selecting listen (:listen role) reveals webhook_key (the webhook key), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required.
Default: project_get.
Allowed values: project_get:Project Get, project_create:Project Create, issue_search:Issue Search, measures_get:Measures Get, qualitygate_get:Qualitygate Get, qualitygate_status:Qualitygate Status, or listen:Listen (Incoming):listen.

Token
SonarQube / SonarCloud user token. Authorization: Bearer. Never log or place on INPUT.
Required.
Allowed values: a secret. Do not put this value on the input port.

Server URL
SonarQube Server URL (scheme + host[:port], no trailing slash, without /api). Empty uses SonarCloud Example:.
Optional.
Allowed values: text.

Default component key
Default project/component key for project_get and measures_get when INPUT omits component. Also available on INPUT as component.
Optional.
Allowed values: text.

Default organization
Default SonarCloud organization for project_create / issue_search when INPUT omits organization.
Optional.
Allowed values: text.

Timeout (seconds)
Connect + read timeout. Default 25. Keep at or below the daemon stateful budget (~300s).
Optional.
Default: 25.
Allowed values: a number.

Webhook Key
Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional.
Allowed values: a webhook key for this environment.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
