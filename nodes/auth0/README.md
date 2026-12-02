Auth0

What this node is for

Auth0 Management API v2, users, roles, clients, logs. Official Auth0 Management API v2. Bearer access_token is a Management API token the operator already minted (this node does not exchange client credentials). domain is host only.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting access_token is sent as Authorization Bearer. Tenant user/log data is personal data, minimize. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

The calls you can run

create-user
Create User. Method POST. Path {domain}/api/v2/users. The call requires connection.

get-user
Get User. Method GET. Path {domain}/api/v2/users/{id}. The call requires id.

list-users
List Users. Method GET. Path {domain}/api/v2/users. Query fields: q, search_engine, page, per_page, include_totals, sort, connection, and fields.

update-user
Update User. Method PATCH. Path {domain}/api/v2/users/{id}. The call requires id.

delete-user
Delete User. Method DELETE. Path {domain}/api/v2/users/{id}. The call requires id.

create-role
Create Role. Method POST. Path {domain}/api/v2/roles. The call requires name. Body fields: name and description.

list-roles
List Roles. Method GET. Path {domain}/api/v2/roles. Query fields: name_filter, page, per_page, and include_totals.

assign-role
Assign Role. Method POST. Path {domain}/api/v2/users/{id}/roles. The call requires id and roles. Body fields: roles.

list-clients
List Clients. Method GET. Path {domain}/api/v2/clients. Query fields: fields, include_fields, page, per_page, and include_totals.

get-log
Get Log. Method GET. Path {domain}/api/v2/logs/{id}. The call requires id.

list-logs
List Logs. Method GET. Path {domain}/api/v2/logs. Query fields: q, page, per_page, sort, fields, include_fields, from, and take.

listen
Listen (Incoming). This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. Per-operation fields. Path {id} is user id, role is not used as path except assign-role uses user id. Do not put access_token here.

operation
When this is not empty, it overrides the setting. Accepted values: create-user, get-user, list-users, update-user, delete-user, create-role, list-roles, assign-role, list-clients, get-log, list-logs, listen. listen (incoming webhook) is configured on the node via webhook_key (the webhook key) for inbound webhooks (does not use the input port).
Optional.
Allowed values: create-user (Create User), get-user (Get User), list-users (List Users), update-user (Update User), delete-user (Delete User), create-role (Create Role), list-roles (List Roles), assign-role (Assign Role), list-clients (List Clients), get-log (Get Log), list-logs (List Logs), or listen (Listen (Incoming)). Default is create-user.

id
Path id: user_id (auth0, …), or log_id for get-log. Path-encoded.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

connection
Create-user required. Database or passwordless connection name. Example: Username-Password-Authentication.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

email
User email (RFC 5322). Required for most database create-user calls.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

name
Display name (users) or role name (create-role; required for create-role).
Optional.
Allowed values: any text. Leave it empty when you do not need it.

description
Role description for create-role.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

roles
Assign-role: array of existing role ids. Example: ["rol_…"]. New roles cannot be created here.
Optional.
Allowed values: a list. Default is an empty list.

q
Search query for list-users (v3 syntax) or list-logs (log query syntax).
Optional.
Allowed values: any text. Leave it empty when you do not need it.

page
0-based page index for list-users, list-roles, list-clients, list-logs.
Optional.
Allowed values: a number. Default is 0.

per_page
Page size. Typical max 100. list-logs search is capped at 1000 total results.
Optional.
Allowed values: a number. Default is 0.

from
List-logs checkpoint cursor (log id to search from).
Optional.
Allowed values: any text. Leave it empty when you do not need it.

take
List-logs checkpoint page size when using from.
Optional.
Allowed values: a number. Default is 0.

password
Database connection password for create-user / update-user. Never log. Prefer a StudioQuack secret binding when storing a new user secret.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

given_name
Request-body parameter given_name for operations: create-user, update-user.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

family_name
Request-body parameter family_name for operations: create-user, update-user.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

nickname
Request-body parameter nickname for operations: create-user, update-user.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

username
Request-body parameter username for operation: create-user.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

picture
Request-body parameter picture for operations: create-user, update-user.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

user_metadata
User_metadata object for create-user / update-user. Example: {"plan":"pro"}.
Optional.
Allowed values: an object. Default is an empty object.

app_metadata
App_metadata object for create-user / update-user (elevated). Example: {"roles":["admin"]}.
Optional.
Allowed values: an object. Default is an empty object.

email_verified
Create-user / update-user email_verified flag.
Optional.
Allowed values: yes or no. Default is no.

verify_email
Create-user: send a verification email when true.
Optional.
Allowed values: yes or no. Default is no.

phone_number
Request-body parameter phone_number for operations: create-user, update-user.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

blocked
Create-user / update-user blocked flag.
Optional.
Allowed values: yes or no. Default is no.

search_engine
Query-string parameter search_engine for operation: list-users.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

include_totals
Query-string parameter include_totals for operations: list-users, list-roles, list-clients.
Optional.
Allowed values: yes or no. Leave it empty when you do not need it.

sort
Query-string parameter sort for operations: list-users, list-logs.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

fields
Query-string parameter fields for operations: list-users, list-clients, list-logs.
Optional.
Allowed values: an object. Leave it empty when you do not need it.

name_filter
Query-string parameter name_filter for operation: list-roles.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

include_fields
Query-string parameter include_fields for operations: list-clients, list-logs.
Optional.
Allowed values: yes or no. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. 2xx: status=ok, http_status, data. Inbound webhook events () emit normalized event data on output. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Upstream status code.
Optional.
Allowed values: a number. Default is 0.

data
Parsed Management API JSON. Do not log user PII or tokens.
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Default verb when input.operation is blank. Selecting listen (incoming webhook) reveals webhook_key (the webhook key) and provider verification fields (webhook_secret, webhook_header_name), does not use the input port, and The incoming webhook is delivered to this node.
Required.
Allowed values: create-user (Create User), get-user (Get User), list-users (List Users), update-user (Update User), delete-user (Delete User), create-role (Create Role), list-roles (List Roles), assign-role (Assign Role), list-clients (List Clients), get-log (Get Log), list-logs (List Logs), or listen (Listen (Incoming)). Default is get-user.

Management API token
Already-minted Management API access token (Authorization: Bearer). StudioQuack secret. Scope to the verbs you call (create:users, read:users, update:users, delete:users, create:roles, read:roles, read:clients, read:logs). Never on INPUT or in logs.
Required.
Allowed values: the secret value.

Tenant host
Host only, no scheme, no path. Canonical tenant host or custom domain host. Example: tenant.us.auth0.com.
Required.
Allowed values: any text.

Timeout (seconds)
Per-request HTTP timeout. Positive number; <=0 to 25.
Optional.
Allowed values: a number. Default is 25.

Webhook Key
Engine Node-scoped API Key binding (the webhook key) routing inbound HTTP webhooks to this node via full URL key (.../runtime/message-events/ ) or X-SQ-WEBHOOK-KEY header (verified alongside the provider's secret header).
Optional. The form shows this when the operation is listen.
Allowed values: a webhook key for this node. Leave it empty when you do not need it.

Log Stream Auth Header
Provider webhook secret verified in constant time against inbound header Authorization. Never logged.
Optional. The form shows this when the operation is listen.
Allowed values: the secret value. Leave it empty when you do not need it.

Webhook Auth Header Name
HTTP header name carrying the provider webhook secret (default: Authorization).
Optional. The form shows this when the operation is listen.
Allowed values: any text. Default is Authorization.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
