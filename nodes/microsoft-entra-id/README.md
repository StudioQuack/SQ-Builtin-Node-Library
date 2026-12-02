MICROSOFT ENTRA ID

What this node is for

Use Microsoft Entra ID for Microsoft Graph v1.0, Entra users and groups. Bearer access_token
(delegated or app-only, already minted).

How it works

Directory objects are personal data, minimize. Never log access_token or
passwordProfile.password. The node sends access_token on the Authorization header, using the
prefix Bearer. Calls go to https://graph.microsoft.com/v1.0. Choose the operation in settings,
or send operation on the input to override it for one run. Fill the fields that operation needs.
Secrets stay in settings. Do not put them on the input.

Operations

create-user
The call is POST /users. Required on this operation: accountEnabled, displayName, mailNickname,
userPrincipalName, passwordProfile. Body fields: accountEnabled, displayName, mailNickname,
userPrincipalName, passwordProfile, givenName, surname, jobTitle, department, usageLocation,
mail.

get-user
The call is GET /users/{userId}. Required on this operation: userId. Query fields: $select.

list-users
The call is GET /users. This operation does not mark an extra required field beyond the
credential and the operation name. Query fields: $top, $skip, $filter, $select, $orderby,
$count.

update-user
The call is PATCH /users/{userId}. Required on this operation: userId. Body fields: displayName,
givenName, surname, jobTitle, department, usageLocation, accountEnabled, mailNickname,
userPrincipalName, passwordProfile.

delete-user
The call is DELETE /users/{userId}. Required on this operation: userId.

add-user-to-group
The call is POST /groups/{groupId}/members/$ref. Required on this operation: groupId, @odata.id.
Body fields: @odata.id.

remove-user-from-group
The call is DELETE /groups/{groupId}/members/{userId}/$ref. Required on this operation: groupId,
userId.

create-group
The call is POST /groups. Required on this operation: displayName, mailEnabled, mailNickname,
securityEnabled. Body fields: displayName, mailEnabled, mailNickname, securityEnabled,
description, groupTypes, visibility.

get-group
The call is GET /groups/{groupId}. Required on this operation: groupId. Query fields: $select.

list-groups
The call is GET /groups. This operation does not mark an extra required field beyond the
credential and the operation name. Query fields: $top, $skip, $filter, $select, $orderby,
$count.

update-group
The call is PATCH /groups/{groupId}. Required on this operation: groupId. Body fields:
displayName, description, mailNickname, visibility.

delete-group
The call is DELETE /groups/{groupId}. Required on this operation: groupId.

Input port: input

This port is required. Send one object. Per-operation Graph fields. Do not put access_token
here.

operation
Overrides settings when non-blank. Accepted values: create-user or get-user or list-users or
update-user or delete-user or add-user-to-group or remove-user-from-group or create-group or
get-group or list-groups or update-group or delete-group.
Optional. Text. The stored default is create-user.
Allowed values: create-user or get-user or list-users or update-user or delete-user or
add-user-to-group or remove-user-from-group or create-group or get-group or list-groups or
update-group or delete-group.

userId
Entra user object id or userPrincipalName for get/update/delete-user and group membership.
Example: 87d349ed-44dfrom 7 to 43efrom 1 to 9afrom 83 to 5f2406dee5bd.
Optional. Text.
Allowed values: text, as described above.

groupId
Entra group object id. Example: 02bd9fdfrom 6 to 8ffrom 93 to 4758-87cfrom 3 to 1fb73740a315.
Optional. Text.
Allowed values: text, as described above.

@odata.id
Directory-object URL for add-user-to-group. Official:
https://graph.microsoft.com/v1.0/directoryObjects/{userId}.
Optional. Text.
Allowed values: text, as described above.

displayName
User or group display name for create/update-user and create/update-group. Example: Ada
Lovelace.
Optional. Text.
Allowed values: text, as described above.

userPrincipalName
UPN for create-user / update-user. Example: ada@contoso.com.
Optional. Text.
Allowed values: text, as described above.

mailNickname
Mail nickname (alias) for create-user / create-group. Example: ada.
Optional. Text.
Allowed values: text, as described above.

accountEnabled
create-user / update-user. Whether the account can sign in. Example: true.
Optional. Yes or no. The stored default is false.
Allowed values: yes or no, as described above.

passwordProfile
create-user / update-user. Official: {"password":"…","forceChangePasswordNextSignIn":true}.
Never log.
Optional. An object.
Allowed values: an object, as described above.

mailEnabled
create-group. Whether the group is mail-enabled. Security groups: false.
Optional. Yes or no. The stored default is false.
Allowed values: yes or no, as described above.

securityEnabled
create-group. Whether the group is a security group. Example: true.
Optional. Yes or no. The stored default is false.
Allowed values: yes or no, as described above.

givenName
Request-body parameter givenName for operations: create-user, update-user.
Optional. Text.
Allowed values: text, as described above.

surname
Request-body parameter surname for operations: create-user, update-user.
Optional. Text.
Allowed values: text, as described above.

jobTitle
Request-body parameter jobTitle for operations: create-user, update-user.
Optional. Text.
Allowed values: text, as described above.

department
Request-body parameter department for operations: create-user, update-user.
Optional. Text.
Allowed values: text, as described above.

usageLocation
Request-body parameter usageLocation for operations: create-user, update-user.
Optional. Text.
Allowed values: text, as described above.

mail
Request-body parameter mail for operation: create-user.
Optional. Text.
Allowed values: text, as described above.

description
Request-body parameter description for operations: create-group, update-group.
Optional. Text.
Allowed values: text, as described above.

groupTypes
create-group. ["Unified"] for Microsoft 365 groups; omit for security groups.
Optional. A list.
Allowed values: a list, as described above.

visibility
create/update-group. Accepted values: Private or Public or HiddenMembership.
Optional. Text.
Allowed values: Private or Public or HiddenMembership.

$select
Query-string parameter $select for operations: get-user, list-users, get-group, list-groups.
Optional. Text.
Allowed values: text, as described above.

$top
Query-string parameter $top for operations: list-users, list-groups.
Optional. Text.
Allowed values: text, as described above.

$skip
Query-string parameter $skip for operations: list-users, list-groups.
Optional. Text.
Allowed values: text, as described above.

$filter
Query-string parameter $filter for operations: list-users, list-groups.
Optional. Text.
Allowed values: text, as described above.

$orderby
Query-string parameter $orderby for operations: list-users, list-groups.
Optional. Text.
Allowed values: text, as described above.

$count
Query-string parameter $count for operations: list-users, list-groups.
Optional. Text.
Allowed values: text, as described above.

Output port: output

You receive one object on this port. 2xx: status=ok, http_status, data. A failed call raises an
error the workflow can catch on an error boundary.

status
Exact 'ok' on HTTP 2xx.
Optional. Text.
Allowed values: text, as described above.

http_status
Upstream status code.
Optional. A number.
Allowed values: a number, as described above.

data
Parsed Graph JSON. Do not log directory PII or passwords.
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. Default Graph verb when input.operation is blank.
Required. A choice. The stored default is get-user.
Allowed values: create-user, get-user, list-users, update-user, delete-user, add-user-to-group,
remove-user-from-group, create-group, get-group, list-groups, update-group, delete-group.

Graph access token
The stored name is access_token. Already-minted Microsoft Graph token (Authorization: Bearer). a
secret stored on the node. Typical permissions: User.ReadWrite.All, Group.ReadWrite.All,
GroupMember.ReadWrite.All (admin consent). Never on input or in logs.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Timeout (seconds)
The stored name is timeout_seconds. Per-request HTTP timeout. Positive number; <=0 becomes 25.
Optional. A number. The stored default is 25.
Allowed values: a number, as described above.

When the call fails

On success, status is ok. data is the payload when the operation returns one. http_status is
present when the call used HTTP, and it is absent for work that stays inside the workflow. A
failed call raises an error the workflow can catch on an error boundary. Look for INVALID_INPUT
when a required field is missing or a value is not allowed, AUTH_FAILED when the credential was
rejected, RATE_LIMITED when the service is throttling, HTTP_ followed by the status when the
service returned an error status, REQUEST_FAILED when the call could not be completed. The error
does not include secrets. Check the operation, the required fields for that operation, the
credential, and the identifiers the call needs, such as an id or a host. If the service returns
a message inside data, read that message before you retry. If the status is unauthorized or
forbidden, replace the credential in settings. Do not paste it into the input.
