AWS Cognito

What this node is for

Amazon Cognito user pools Identity Provider API. Amazon Cognito Identity Provider API 2016-04-18 via the engine, signed with AWS SigV4 (service cognito-idp). Docs: https://docs.aws.amazon.com/cognito-user-identity-pools/latest/APIReference/Welcome.html.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. Requests are signed with AWS Signature Version 4 using access_key_id and secret_access_key. The service address starts at https://cognito-idp.{region}.amazonaws.com. Operations: create-user (AdminCreateUser), get-user (AdminGetUser), list-users, update-user (AdminUpdateUserAttributes), delete-user (AdminDeleteUser), add-user-to-group, remove-user-from-group, create-group, get-group, list-groups, update-group, delete-group, get-user-pool (DescribeUserPool), listen. JDK HTTP, official API only. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

The calls you can run

create-user
Create user. Method POST. Path /. The call requires UserPoolId and Username. Body fields: UserPoolId, Username, UserAttributes, TemporaryPassword, ForceAliasCreation, MessageAction, DesiredDeliveryMediums, ClientMetadata, and ValidationData. The body is sent as application/x-amz-json-1.1.

get-user
Get user. Method POST. Path /. The call requires UserPoolId and Username. Body fields: UserPoolId and Username. The body is sent as application/x-amz-json-1.1.

list-users
List users. Method POST. Path /. The call requires UserPoolId. Body fields: UserPoolId, Filter, Limit, PaginationToken, and AttributesToGet. The body is sent as application/x-amz-json-1.1.

update-user
Update user. Method POST. Path /. The call requires UserPoolId and Username. Body fields: UserPoolId, Username, UserAttributes, and ClientMetadata. The body is sent as application/x-amz-json-1.1.

delete-user
Delete user. Method POST. Path /. The call requires UserPoolId and Username. Body fields: UserPoolId and Username. The body is sent as application/x-amz-json-1.1.

add-user-to-group
Add user to group. Method POST. Path /. The call requires UserPoolId, Username, and GroupName. Body fields: UserPoolId, Username, and GroupName. The body is sent as application/x-amz-json-1.1.

remove-user-from-group
Remove user from group. Method POST. Path /. The call requires UserPoolId, Username, and GroupName. Body fields: UserPoolId, Username, and GroupName. The body is sent as application/x-amz-json-1.1.

create-group
Create group. Method POST. Path /. The call requires UserPoolId and GroupName. Body fields: UserPoolId, GroupName, Description, Precedence, and RoleArn. The body is sent as application/x-amz-json-1.1.

get-group
Get group. Method POST. Path /. The call requires UserPoolId and GroupName. Body fields: UserPoolId and GroupName. The body is sent as application/x-amz-json-1.1.

list-groups
List groups. Method POST. Path /. The call requires UserPoolId. Body fields: UserPoolId, Limit, and NextToken. The body is sent as application/x-amz-json-1.1.

update-group
Update group. Method POST. Path /. The call requires UserPoolId and GroupName. Body fields: UserPoolId, GroupName, Description, Precedence, and RoleArn. The body is sent as application/x-amz-json-1.1.

delete-group
Delete group. Method POST. Path /. The call requires UserPoolId and GroupName. Body fields: UserPoolId and GroupName. The body is sent as application/x-amz-json-1.1.

get-user-pool
Get user pool. Method POST. Path /. The call requires UserPoolId. Body fields: UserPoolId. The body is sent as application/x-amz-json-1.1.

listen
Listen. This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put access_key_id, secret_access_key, or session_token here. Path params match the operation list placeholders. Example: {"operation":"create-user"}.

operation
Which official API call to run. Accepted values: create-user, get-user, list-users, update-user, delete-user, add-user-to-group, remove-user-from-group, create-group, get-group, list-groups, update-group, delete-group, get-user-pool, listen. Prefer the instance config operation select. listen is ingress: no HTTP, use a workflow message event. Example: 'create-user'.
Optional.
Allowed values: create-user, get-user, list-users, update-user, delete-user, add-user-to-group, remove-user-from-group, create-group, get-group, list-groups, update-group, delete-group, get-user-pool, or listen. Default is create-user.

UserPoolId
Pool id. Put on INPUT (body is not filled from config).
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Username
Username or alias for user ops.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

GroupName
Group name for group ops.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

UserAttributes
Array of {Name, Value} for create-user / update-user.
Optional.
Allowed values: an object. Default is an empty object.

TemporaryPassword
AdminCreateUser temporary password from a StudioQuack secret binding. Never logged.
Optional.
Allowed values: the secret value. Leave it empty when you do not need it.

ForceAliasCreation
Request-body parameter ForceAliasCreation for operation: create-user.
Optional.
Allowed values: yes or no. Leave it empty when you do not need it.

MessageAction
Request-body parameter MessageAction for operation: create-user.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

DesiredDeliveryMediums
Request-body parameter DesiredDeliveryMediums for operation: create-user.
Optional.
Allowed values: a list. Default is an empty list.

ClientMetadata
Request-body parameter ClientMetadata for operations: create-user, update-user.
Optional.
Allowed values: an object. Default is an empty object.

ValidationData
Request-body parameter ValidationData for operation: create-user.
Optional.
Allowed values: a list. Default is an empty list.

Filter
Request-body parameter Filter for operation: list-users.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Limit
Request-body parameter Limit for operations: list-users, list-groups.
Optional.
Allowed values: a number. Leave it empty when you do not need it.

PaginationToken
Request-body parameter PaginationToken for operation: list-users.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

AttributesToGet
Request-body parameter AttributesToGet for operation: list-users.
Optional.
Allowed values: a list. Default is an empty list.

Description
Request-body parameter Description for operations: create-group, update-group.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Precedence
Request-body parameter Precedence for operations: create-group, update-group.
Optional.
Allowed values: a number. Default is 0.

RoleArn
Request-body parameter RoleArn for operations: create-group, update-group.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

NextToken
Request-body parameter NextToken for operation: list-groups.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. Success {status:ok, http_status, data}. Secret bytes in data must not be logged; bind them into StudioQuack secrets. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact ok on HTTP 2xx. Absent on failure.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Provider HTTP status code.
Optional.
Allowed values: a number. Default is 0.

data
Parsed JSON from the official API. May contain secret material, never log; bind into StudioQuack secrets.
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Official API operation. Accepted values: create-user, get-user, list-users, update-user, delete-user, add-user-to-group, remove-user-from-group, create-group, get-group, list-groups, update-group, delete-group, get-user-pool, listen. listen is workflow ingress, not a separate listener.
Required.
Allowed values: create-user, get-user, list-users, update-user, delete-user, add-user-to-group, remove-user-from-group, create-group, get-group, list-groups, update-group, delete-group, get-user-pool, or listen. Default is create-user.

AWS access key ID
IAM access key ID used as the SigV4 credential. StudioQuack secret. Never logged.
Required.
Allowed values: the secret value.

region
User-pool Region for cognito-idp.{region}.amazonaws.com.
Required.
Allowed values: any text.

User pool ID
Default UserPoolId for Admin JSON body (official Cognito IdP API is POST / with UserPoolId in the body, not a path). Blank INPUT UserPoolId falls back to this config.
Required.
Allowed values: any text.

AWS secret access key
IAM secret access key used to sign SigV4. StudioQuack secret. Never logged.
Required.
Allowed values: the secret value.

AWS session token
Optional STS session token. When set, the engine adds x-amz-security-token. Empty for long-lived keys. StudioQuack secret. Never logged.
Optional.
Allowed values: the secret value. Leave it empty when you do not need it.

Timeout (seconds)
Connect + read timeout. Default 25. Keep at or below the daemon invoke budget (~300s).
Optional.
Allowed values: a number. Default is 25.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
