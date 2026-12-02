AWS COGNITO

What this node is for
This node administers users and groups in an Amazon Cognito user pool. It uses the admin actions, not the end-user sign-in API. User attributes and temporary passwords are secrets. Do not log them.

How it works
Calls are signed with AWS Signature Version 4 for the service cognito-idp. The host is https://cognito-idp. and the region .amazonaws.com. Each call is POST / with content type application/x-amz-json-1.1. The user pool id is in the JSON body, not in the path. A blank user pool id on the input uses the User pool ID setting.

Create user is AdminCreateUser. Get user is AdminGetUser. List users, update user, and delete user are the matching admin actions. Add and remove a user from a group, and create, get, list, update, and delete a group, are the group actions. Get user pool reads the pool.

A temporary password must come from a secret binding. A session token, when set, is sent as x-amz-security-token.

Listen does not call Cognito. It is an inbound event. There is no webhook key on this node.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required for the HTTP calls. Send one object. Do not put the AWS keys or a password on this port as plain text.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: create-user, get-user, list-users, update-user, delete-user, add-user-to-group, remove-user-from-group, create-group, get-group, list-groups, update-group, delete-group, get-user-pool, listen.

UserPoolId
The pool. Optional on the port. Required for every HTTP call. A blank input uses the setting.
Allowed values: the user pool id in that region.

Username
The user. Optional on the port. Required for create, get, update, and delete user, and for add and remove from a group. It can be the username or an alias.
Allowed values: the username Cognito stores.

GroupName
The group. Optional on the port. Required for group get, create, update, delete, and for add and remove a user.
Allowed values: the group name.

UserAttributes
Attributes to set. Optional. Sent on create-user and update-user.
Allowed values: a list of objects with Name and Value. Values can be personal data. Do not log them.

TemporaryPassword
The temporary password for a new user. Optional. Sent on create-user.
Allowed values: a secret binding. Never log it.

ForceAliasCreation
Whether to move an alias onto this user if it already exists. Optional. Sent on create-user.
Allowed values: true or false.

MessageAction
How Cognito messages the new user. Optional. Sent on create-user.
Allowed values: text the AdminCreateUser action accepts.

DesiredDeliveryMediums
Where to send the invitation. Optional. Sent on create-user.
Allowed values: a list of delivery mediums the action accepts.

ClientMetadata
Extra data passed to Lambda triggers. Optional. Sent on create-user and update-user.
Allowed values: an object of text keys and values.

ValidationData
Validation data for the new user. Optional. Sent on create-user.
Allowed values: the validation data the action accepts.

Filter
A list-users filter. Optional. Sent on list-users.
Allowed values: a filter string Cognito accepts.

Limit
How many users or groups to return. Optional. Sent on list-users and list-groups.
Allowed values: a number.

PaginationToken
The next page of users. Optional. Sent on list-users.
Allowed values: the token from the previous list.

AttributesToGet
Which attributes list-users returns. Optional. Sent on list-users.
Allowed values: a list of attribute names.

Description
The group description. Optional. Sent on create-group and update-group.
Allowed values: text.

Precedence
The group precedence. Optional. Sent on create-group and update-group.
Allowed values: a number. A lower number wins when Cognito has to choose.

RoleArn
The IAM role attached to the group. Optional. Sent on create-group and update-group.
Allowed values: a role ARN, or empty.

NextToken
The next page of groups. Optional. Sent on list-groups.
Allowed values: the token from the previous list.

Output port: output
You receive this object when the call succeeds. The AWS keys are never included. Data can contain user attributes. Do not log it.

status
Whether the call succeeded.
Allowed values: the exact word ok when Cognito returns a status from 200 to 299. It is absent when the call fails.

http_status
The status code from Cognito.
Allowed values: a number.

data
The parsed body.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default create-user.
Allowed values: create-user, get-user, list-users, update-user, delete-user, add-user-to-group, remove-user-from-group, create-group, get-group, list-groups, update-group, delete-group, get-user-pool, listen.

AWS access key ID
Required. Used to sign the call. Never log it.
Allowed values: the access key id.

Region
Required. The user pool region. The host is cognito-idp. then the region .amazonaws.com.
Allowed values: an AWS region name.

User pool ID
Required as a stored default. Used when the input UserPoolId is blank.
Allowed values: the user pool id.

AWS secret access key
Required. Used to sign the call. Never log it.
Allowed values: the secret access key.

AWS session token
Optional. The STS session token. Leave it empty for a long-lived key. Never log it.
Allowed values: the session token, or empty.

Timeout (seconds)
Optional. How long to wait for connect and read. Default 25.
Allowed values: a number of seconds.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the keys are removed from the message. Do not log data.

INVALID_INPUT means the pool id is missing, a user call is missing Username, or a group call is missing GroupName.

AUTH_FAILED means the signature was rejected or IAM cannot call that admin action.

RATE_LIMITED means Cognito asked you to slow down.

A name that starts with HTTP_ and a status number means Cognito returned an error status. A user that already exists, or a pool id from another region, fails this way.

REQUEST_FAILED means the call did not finish, such as a timeout.
