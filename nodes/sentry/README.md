Sentry

What this node is for

Sentry Web API via this node. Operations: event_get, event_list, issue_get, issue_list, issue_update, issue_delete, project_create, project_get, project_update, release_create, release_get, org_get, team_get, listen. Auth secret auth_token is instance config only (never on INPUT, never logged). Failures are output.error. JDK HTTP, official API only. Inbound webhooks: selecting the :listen operation (listen) via webhook_key (the webhook key) + provider signing/verification secret (webhook_secret) blocks the canvas INPUT port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://sentry.io/api/0. The node sends the auth_token setting as a bearer token in the Authorization header.

Sentry documents a bearer token. Listing issues defaults to unresolved issues unless the query asks for something else.

Operations

event_get

Sends GET to /projects/{org}/{project}/events/{event_id}/. Required input: org, project, event_id.

event_list

Sends GET to /projects/{org}/{project}/events/. Required input: org, project. Query fields: cursor, full.

issue_get

Sends GET to /organizations/{org}/issues/{issue_id}/. Required input: org, issue_id.

issue_list

Sends GET to /organizations/{org}/issues/. Required input: org. Query fields: query, cursor, project.

issue_update

Sends PUT to /organizations/{org}/issues/{issue_id}/. Required input: org, issue_id. Body fields: status, assignedTo.

issue_delete

Sends DELETE to /organizations/{org}/issues/{issue_id}/. Required input: org, issue_id.

project_create

Sends POST to /teams/{org}/{team_slug}/projects/. Required input: org, team_slug, name. Body fields: name, slug.

project_get

Sends GET to /projects/{org}/{project}/. Required input: org, project.

project_update

Sends PUT to /projects/{org}/{project}/. Required input: org, project. Body fields: name, slug, platform.

release_create

Sends POST to /organizations/{org}/releases/. Required input: org. Body fields: version, projects.

release_get

Sends GET to /organizations/{org}/releases/{version}/. Required input: org, version.

org_get

Sends GET to /organizations/{org}/. Required input: org.

team_get

Sends GET to /teams/{org}/{team_slug}/. Required input: org, team_slug.

listen

This operation does not send an HTTP request. An inbound message starts the workflow, and the input port is not used for that call.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here. Path params such as id match the operation list placeholders.

operation
Which official API call to run. Prefer the instance config operation select. listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port). Example: 'event_get'.
Optional.
Allowed values: event_get, event_list, issue_get, issue_list, issue_update, issue_delete, project_create, project_get, project_update, release_create, release_get, org_get, team_get, or listen.

project
Project slug.
Optional.
Allowed values: text.

issue_id
Sentry issue id.
Optional.
Allowed values: text.

event_id
Event id.
Optional.
Allowed values: text.

version
Release version string.
Optional.
Allowed values: text.

cursor
Query-string parameter cursor for operations: event_list, issue_list.
Optional.
Allowed values: text.

full
Query-string parameter full for operation: event_list.
Optional.
Allowed values: text.

query
Query-string parameter query for operation: issue_list.
Optional.
Allowed values: text.

status
Request-body parameter status for operation: issue_update.
Optional.
Allowed values: text.

assignedTo
Request-body parameter assignedTo for operation: issue_update.
Optional.
Allowed values: text.

team
URL path parameter team for operations: project_create, team_get. Required by: project_create, team_get.
Optional.
Allowed values: text.

name
Request-body parameter name for operations: project_create, project_update.
Optional.
Allowed values: text.

slug
Request-body parameter slug for operations: project_create, project_update.
Optional.
Allowed values: text.

platform
Request-body parameter platform for operation: project_update.
Optional.
Allowed values: text.

projects
Request-body parameter projects for operation: release_create.
Optional.
Allowed values: text.

team_slug
Team slug path param for project_create and team_get. Example: my-team.
Optional.
Allowed values: text.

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
Official API operation. Selecting listen (:listen role) reveals webhook_key (the webhook key) and provider verification fields (webhook_secret), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required.
Default: event_get.
Allowed values: event_get:Event Get, event_list:Event List, issue_get:Issue Get, issue_list:Issue List, issue_update:Issue Update, issue_delete:Issue Delete, project_create:Project Create, project_get:Project Get, project_update:Project Update, release_create:Release Create, release_get:Release Get, org_get:Org Get, team_get:Team Get, or listen:Listen (Incoming):listen.

Auth Token
Sentry auth token (org token or user token). Authorization: Bearer. Never logged.
Required.
Allowed values: a secret. Do not put this value on the input port.

Org
Organization slug.
Required.
Allowed values: text.

Team
Team slug for project_create and team_get path {team}. Optional here when set on INPUT per call; required on the wire when those operations run.
Optional.
Allowed values: text.

Team Slug
Team slug path param for project_create and team_get. Example: my-team.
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

Client Secret
Sentry integration client secret for constant-time Sentry-Hook-Signature HMAC-SHA256 verification. Never logged.
Optional.
Allowed values: a secret. Do not put this value on the input port.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
