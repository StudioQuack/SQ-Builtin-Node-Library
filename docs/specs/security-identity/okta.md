Okta

What this node is for

Okta Management API, users, groups, apps, factors. Official Okta Admin Management API (/api/v1) on the operator org. Auth: Authorization SSWS {ssws_token} (still valid).

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting ssws_token is sent in the Authorization header with the prefix SSWS. Okta recommends scoped OAuth 2.0 Bearer for new integrations, this node does not send Bearer. orgUrl is the org host without scheme and without -admin (example.okta.com). Directory data is personal data, minimize. Handles Okta Event Hook verification and delivery (no Event Hook HTTP subscribe op). Okta recommends a scoped OAuth bearer token for new integrations. This node sends the API token as Authorization SSWS.

The calls you can run

create-user
Create User. Method POST. Path {orgUrl}/api/v1/users. The call requires profile. Query fields: activate, nextLogin, and provider. Body fields: profile, credentials, groupIds, and type.

get-user
Get User. Method GET. Path {orgUrl}/api/v1/users/{userId}. The call requires userId.

list-users
List Users. Method GET. Path {orgUrl}/api/v1/users. Query fields: q, search, filter, limit, and after.

update-user
Update User. Method POST. Path {orgUrl}/api/v1/users/{userId}. The call requires userId. Body fields: profile and credentials.

delete-user
Delete User. Method DELETE. Path {orgUrl}/api/v1/users/{userId}. The call requires userId. Query fields: sendEmail.

create-group
Create Group. Method POST. Path {orgUrl}/api/v1/groups. The call requires profile. Body fields: profile.

list-groups
List Groups. Method GET. Path {orgUrl}/api/v1/groups. Query fields: q, search, filter, limit, and after.

add-user-to-group
Add User To Group. Method PUT. Path {orgUrl}/api/v1/groups/{groupId}/users/{userId}. The call requires groupId and userId.

remove-user-from-group
Remove User From Group. Method DELETE. Path {orgUrl}/api/v1/groups/{groupId}/users/{userId}. The call requires groupId and userId.

list-apps
List Apps. Method GET. Path {orgUrl}/api/v1/apps. Query fields: q, filter, limit, and after.

list-factors
List Factors. Method GET. Path {orgUrl}/api/v1/users/{userId}/factors. The call requires userId.

listen
Listen (Incoming). This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. Per-operation fields. Path vars userId/groupId from here or config. Do not put ssws_token here. Example: {"operation":"get-user","userId":"00u…"}.

operation
When this is not empty, it overrides the setting. Accepted values: create-user, get-user, list-users, update-user, delete-user, create-group, list-groups, add-user-to-group, remove-user-from-group, list-apps, list-factors, listen. listen (incoming webhook) is configured on the node via webhook_key (the webhook key) for inbound webhooks (does not use the input port).
Optional.
Allowed values: create-user (Create User), get-user (Get User), list-users (List Users), update-user (Update User), delete-user (Delete User), create-group (Create Group), list-groups (List Groups), add-user-to-group (Add User To Group), remove-user-from-group (Remove User From Group), list-apps (List Apps), list-factors (List Factors), or listen (Listen (Incoming)). Default is create-user.

userId
Okta user id for get/update/delete-user, group membership, list-factors. Example: 00u1abc...
Optional. The form shows this when the operation is get-user, update-user, delete-user, add-user-to-group, remove-user-from-group, or list-factors.
Allowed values: any text. Leave it empty when you do not need it.

groupId
Okta group id for create-group membership and list. Example: 00g1abc...
Optional. The form shows this when the operation is add-user-to-group or remove-user-from-group.
Allowed values: any text. Leave it empty when you do not need it.

profile
Okta user or group profile object. User: {firstName, lastName, email, login}. Group: {name, description}.
Optional. The form shows this when the operation is create-user, update-user, or create-group.
Allowed values: an object. Default is an empty object.

q
Simple search query for list-users / list-groups / list-apps.
Optional. The form shows this when the operation is list-users, list-groups, or list-apps.
Allowed values: any text. Leave it empty when you do not need it.

search
SCIM filter search for list-users / list-groups. Example: profile.email eq "ada@example.com".
Optional. The form shows this when the operation is list-users or list-groups.
Allowed values: any text. Leave it empty when you do not need it.

filter
List filter expression for list-users / list-groups / list-apps.
Optional. The form shows this when the operation is list-users, list-groups, or list-apps.
Allowed values: any text. Leave it empty when you do not need it.

limit
Page size for list ops. Example: 50.
Optional. The form shows this when the operation is list-users, list-groups, or list-apps.
Allowed values: a number. Default is 0.

after
Pagination cursor from a previous Link header.
Optional. The form shows this when the operation is list-users, list-groups, or list-apps.
Allowed values: any text. Leave it empty when you do not need it.

activate
Create-user query. true = activate immediately. Example: true.
Optional. The form shows this when the operation is create-user.
Allowed values: yes or no. Default is yes.

nextLogin
Create-user query. Accepted values: changePassword to force password change.
Optional. The form shows this when the operation is create-user.
Allowed values: any text. Leave it empty when you do not need it.

sendEmail
Delete-user query. Whether to send a deactivation email. Example: false.
Optional. The form shows this when the operation is delete-user.
Allowed values: yes or no. Default is no.

provider
Create-user query. true when credentials.provider is set.
Optional. The form shows this when the operation is create-user.
Allowed values: yes or no. Default is no.

credentials
Create-user / update-user credentials {password:{value}, provider?}. Never log.
Optional. The form shows this when the operation is create-user or update-user.
Allowed values: an object. Default is an empty object.

groupIds
Create-user group ids to join. Example: ["00g1abc"].
Optional. The form shows this when the operation is create-user.
Allowed values: a list. Default is an empty list.

type
Create-user type object {id} for a custom user type.
Optional. The form shows this when the operation is create-user.
Allowed values: an object. Default is an empty object.

Output port: output

This port is required. You receive one object. 2xx: status=ok, http_status, data. Inbound webhook events () emit normalized event data on output. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Upstream status code (200, 201, 204, 4xx, 5xx).
Optional.
Allowed values: a number. Default is 0.

data
Parsed Okta JSON. Do not log profile or credentials.
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Default verb when input.operation is blank. Accepted values match api_spec operations. Selecting listen (incoming webhook) reveals webhook_key (the webhook key) and provider verification fields (webhook_secret, webhook_header_name), does not use the input port, and The incoming webhook is delivered to this node.
Required.
Allowed values: create-user (Create User), get-user (Get User), list-users (List Users), update-user (Update User), delete-user (Delete User), create-group (Create Group), list-groups (List Groups), add-user-to-group (Add User To Group), remove-user-from-group (Remove User From Group), list-apps (List Apps), list-factors (List Factors), or listen (Listen (Incoming)). Default is get-user.

SSWS API token
Okta API token. Sent as Authorization: SSWS {token} (https://developer.okta.com/docs/api/openapi/okta-management/guides/overview). Okta recommends OAuth 2.0 Bearer instead of unscoped SSWS for new production use, this node cannot send Bearer. StudioQuack secret only. Org-admin equivalent, rotate and least-privilege. Never on INPUT or in logs.
Required.
Allowed values: the secret value.

Org host
Org host only, no scheme, no trailing slash, never -admin.okta.com. Example: example.okta.com or example.oktapreview.com.
Required. The form shows this for 11 operations, including create-user, get-user, or list-users.
Allowed values: any text.

profile
Okta user or group profile object. User: {firstName, lastName, email, login}. Group: {name, description}.
Optional. The form shows this when the operation is create-user, update-user, or create-group.
Allowed values: an object. Leave it empty when you do not need it.

activate
Create-user query. true = activate immediately. Example: true.
Optional. The form shows this when the operation is create-user.
Allowed values: yes or no. Leave it empty when you do not need it.

credentials
Create-user / update-user credentials {password:{value}, provider?}. Never log.
Optional. The form shows this when the operation is create-user or update-user.
Allowed values: an object. Leave it empty when you do not need it.

provider
Create-user query. true when credentials.provider is set.
Optional. The form shows this when the operation is create-user.
Allowed values: yes or no. Leave it empty when you do not need it.

nextLogin
Create-user query. Accepted values: changePassword to force password change.
Optional. The form shows this when the operation is create-user.
Allowed values: any text. Leave it empty when you do not need it.

groupIds
Create-user group ids to join. Example: ["00g1abc"].
Optional. The form shows this when the operation is create-user.
Allowed values: a list. Leave it empty when you do not need it.

type
Create-user type object {id} for a custom user type.
Optional. The form shows this when the operation is create-user.
Allowed values: an object. Leave it empty when you do not need it.

userId
Okta user id for get/update/delete-user, group membership, list-factors. Example: 00u1abc...
Optional. The form shows this when the operation is get-user, update-user, delete-user, add-user-to-group, remove-user-from-group, or list-factors.
Allowed values: any text. Leave it empty when you do not need it.

filter
List filter expression for list-users / list-groups / list-apps.
Optional. The form shows this when the operation is list-users, list-groups, or list-apps.
Allowed values: any text. Leave it empty when you do not need it.

q
Simple search query for list-users / list-groups / list-apps.
Optional. The form shows this when the operation is list-users, list-groups, or list-apps.
Allowed values: any text. Leave it empty when you do not need it.

limit
Page size for list ops. Example: 50.
Optional. The form shows this when the operation is list-users, list-groups, or list-apps.
Allowed values: a number. Leave it empty when you do not need it.

after
Pagination cursor from a previous Link header.
Optional. The form shows this when the operation is list-users, list-groups, or list-apps.
Allowed values: any text. Leave it empty when you do not need it.

search
SCIM filter search for list-users / list-groups. Example: profile.email eq "ada@example.com".
Optional. The form shows this when the operation is list-users or list-groups.
Allowed values: any text. Leave it empty when you do not need it.

sendEmail
Delete-user query. Whether to send a deactivation email. Example: false.
Optional. The form shows this when the operation is delete-user.
Allowed values: yes or no. Leave it empty when you do not need it.

groupId
Okta group id for create-group membership and list. Example: 00g1abc...
Optional. The form shows this when the operation is add-user-to-group or remove-user-from-group.
Allowed values: any text. Leave it empty when you do not need it.

Timeout (seconds)
Per-request HTTP timeout. Positive number; <=0 to 25.
Optional.
Allowed values: a number. Default is 25.

Webhook Key
Engine Node-scoped API Key binding (the webhook key) routing inbound HTTP webhooks to this node via full URL key (.../runtime/message-events/ ) or X-SQ-WEBHOOK-KEY header (verified alongside the provider's secret header).
Optional. The form shows this when the operation is listen.
Allowed values: a webhook key for this node. Leave it empty when you do not need it.

Event Hook Auth Header Secret
Provider webhook secret verified in constant time against inbound header Authorization. Never logged.
Optional. The form shows this when the operation is listen.
Allowed values: the secret value. Leave it empty when you do not need it.

Webhook Auth Header Name
HTTP header name carrying the provider webhook secret (default: Authorization).
Optional. The form shows this when the operation is listen.
Allowed values: any text. Default is Authorization.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
