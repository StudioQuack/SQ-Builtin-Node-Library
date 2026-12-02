Okta

What this node is for

Official Okta Admin Management API (/api/v1) on the operator org. Auth: Authorization SSWS {ssws_token} (still valid). Okta recommends scoped OAuth 2.0 Bearer for new integrations, this node does not send Bearer.

How it works

Set the org URL to your Okta domain, such as https://your-org.okta.com, with no path after the host. The token is sent as Authorization SSWS. Okta recommends a scoped OAuth bearer token for new apps. This node sends the SSWS token instead, which Okta still accepts. When you create a user, Okta allows at most 20 group ids on that call. Activate true provisions or activates the user. Activate false leaves the user staged. The secret stays on the node. Do not put it on the input. The default wait is 25 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. create-user sends POST {orgUrl}/api/v1/users. Required fields: profile. Query fields: activate, nextLogin, provider. Body fields: profile, credentials, groupIds, type. get-user sends GET {orgUrl}/api/v1/users/{userId}. Required fields: userId. list-users sends GET {orgUrl}/api/v1/users. Query fields: q, search, filter, limit, after. update-user sends POST {orgUrl}/api/v1/users/{userId}. Required fields: userId. Body fields: profile, credentials. delete-user sends DELETE {orgUrl}/api/v1/users/{userId}. Required fields: userId. Query fields: sendEmail. create-group sends POST {orgUrl}/api/v1/groups. Required fields: profile. Body fields: profile. list-groups sends GET {orgUrl}/api/v1/groups. Query fields: q, search, filter, limit, after. add-user-to-group sends PUT {orgUrl}/api/v1/groups/{groupId}/users/{userId}. Required fields: groupId, userId. Body fields: _empty. remove-user-from-group sends DELETE {orgUrl}/api/v1/groups/{groupId}/users/{userId}. Required fields: groupId, userId. list-apps sends GET {orgUrl}/api/v1/apps. Query fields: q, filter, limit, after. list-factors sends GET {orgUrl}/api/v1/users/{userId}/factors. Required fields: userId.

listen does not call the service over HTTP. It receives an inbound event. Start the workflow from a message event. The input port is not the HTTP request for that run.

Input port: input

This port is required. Per-operation fields. Path vars userId/groupId from here or config. Do not put ssws_token here. Example: {"operation":"get-user","userId":"00u…"}.

operation

Overrides config when non-blank. EXACT: create-user, get-user, list-users, update-user, delete-user, create-group, list-groups, add-user-to-group, remove-user-from-group, list-apps, list-factors, listen. listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port).
Text. Optional. Default: create-user.

userId

Okta user id for get/update/delete-user, group membership, list-factors. Example: 00u1abc...
Text. Optional. Required for get-user, update-user, delete-user, add-user-to-group, remove-user-from-group, list-factors.

groupId

Okta group id for create-group membership and list. Example: 00g1abc...
Text. Optional. Required for add-user-to-group, remove-user-from-group.

profile

Okta user or group profile object. User: {firstName, lastName, email, login}. Group: {name, description}.
Object. Optional. Required for create-user, create-group.

q

Simple search query for list-users / list-groups / list-apps.
Text. Optional. Used by list-users, list-groups, list-apps.

search

SCIM filter search for list-users / list-groups. Example: profile.email eq "ada@example.com".
Text. Optional. Used by list-users, list-groups.

filter

List filter expression for list-users / list-groups / list-apps.
Text. Optional. Used by list-users, list-groups, list-apps.

limit

Page size for list ops. Example: 50.
Number. Optional. Used by list-users, list-groups, list-apps. Default: 0.

after

Pagination cursor from a previous Link header.
Text. Optional. Used by list-users, list-groups, list-apps.

activate

create-user query. true = activate immediately. Example: true.
Boolean. Optional. Used by create-user. Default: true.

nextLogin

create-user query. EXACT: changePassword to force password change.
Text. Optional. Used by create-user.

sendEmail

delete-user query. Whether to send a deactivation email. Example: false.
Boolean. Optional. Used by delete-user. Default: false.

provider

create-user query. true when credentials.provider is set.
Boolean. Optional. Used by create-user. Default: false.

credentials

create-user / update-user credentials {password:{value}, provider?}. Never log.
Object. Optional. Used by create-user, update-user.

groupIds

create-user group ids to join. Example: ["00g1abc"].
List. Optional. Used by create-user.

type

create-user type object {id} for a custom user type.
Object. Optional. Used by create-user.

Output port: output

This port is required. 2xx: status=ok, http_status, data. Inbound webhook events (:listen) emit normalized event data on output. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted.

status

Exact 'ok' on HTTP 2xx.
Text. Optional.

http_status

Upstream status code (200, 201, 204, 4xx, 5xx).
Number. Optional. Default: 0.

data

Parsed Okta JSON. Do not log profile or credentials.
Object. Optional.

Settings

Operation

Default verb when input.operation is blank. EXACT values match api_spec operations. Selecting listen (:listen role) reveals webhook_key (the webhook key) and provider verification fields (webhook_secret, webhook_header_name), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Stored as operation. Required. Choice. Default: get-user. Allowed values: create-user, get-user, list-users, update-user, delete-user, create-group, list-groups, add-user-to-group, remove-user-from-group, list-apps, list-factors, listen.

SSWS API token

Okta API token. Sent as Authorization: SSWS {token} (https://developer.okta.com/docs/api/openapi/okta-management/guides/overview). Okta recommends OAuth 2.0 Bearer instead of unscoped SSWS for new production use, this node cannot send Bearer. StudioQuack secret only. Org-admin equivalent, rotate and least-privilege. Never on INPUT or in logs.
Stored as ssws_token. Required. Secret.

Org host

Org host only, no scheme, no trailing slash, never -admin.okta.com. Example: example.okta.com or example.oktapreview.com.
Stored as orgUrl. Required. Text.

Profile

Okta user or group profile object. User: {firstName, lastName, email, login}. Group: {name, description}.
Stored as profile. Optional. Object.

Activate

create-user query. true = activate immediately. Example: true.
Stored as activate. Optional. Boolean.

Credentials

create-user / update-user credentials {password:{value}, provider?}. Never log.
Stored as credentials. Optional. Object.

Provider

create-user query. true when credentials.provider is set.
Stored as provider. Optional. Boolean.

Nextlogin

create-user query. EXACT: changePassword to force password change.
Stored as nextLogin. Optional. Text.

Groupids

create-user group ids to join. Example: ["00g1abc"].
Stored as groupIds. Optional. List.

Type

create-user type object {id} for a custom user type.
Stored as type. Optional. Object.

Userid

Okta user id for get/update/delete-user, group membership, list-factors. Example: 00u1abc...
Stored as userId. Optional. Text.

Filter

List filter expression for list-users / list-groups / list-apps.
Stored as filter. Optional. Text.

Q

Simple search query for list-users / list-groups / list-apps.
Stored as q. Optional. Text.

Limit

Page size for list ops. Example: 50.
Stored as limit. Optional. Number.

After

Pagination cursor from a previous Link header.
Stored as after. Optional. Text.

Search

SCIM filter search for list-users / list-groups. Example: profile.email eq "ada@example.com".
Stored as search. Optional. Text.

Sendemail

delete-user query. Whether to send a deactivation email. Example: false.
Stored as sendEmail. Optional. Boolean.

Groupid

Okta group id for create-group membership and list. Example: 00g1abc...
Stored as groupId. Optional. Text.

Timeout (seconds)

Per-request HTTP timeout. Positive number; <=0 to 25.
Stored as timeout_seconds. Optional. Number. Default: 25.

Webhook Key

Engine Node-scoped API Key binding (the webhook key) routing inbound HTTP webhooks to this node via full URL key (.../runtime/message-events/) or X-SQ-WEBHOOK-KEY header (verified alongside the provider's secret header).
Stored as webhook_key. Optional. Webhook key.

Event Hook Auth Header Secret

Provider webhook secret verified in constant time against inbound header Authorization. Never logged.
Stored as webhook_secret. Optional. Secret.

Webhook Auth Header Name

HTTP header name carrying the provider webhook secret (default: Authorization).
Stored as webhook_header_name. Optional. Text. Default: Authorization.

When the call fails

2xx: status=ok, http_status, data. Inbound webhook events (:listen) emit normalized event data on output. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
