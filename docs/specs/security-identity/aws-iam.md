AWS IAM

What this node is for
This node creates, reads, lists, updates, and deletes IAM users and groups, and it adds or removes a user from a group. It does not create access keys. Commercial IAM is a global service. Sign in us-east-1 even though the host is not regional.

How it works
Calls go to https://iam.amazonaws.com and are signed with AWS Signature Version 4 for the service iam. The signing region default is us-east-1. Each call is POST with a form body. The action and the API version 2010-05-08 are on the path query. A session token, when set, is sent as x-amz-security-token.

Create user needs UserName. Get user can omit UserName to read the caller. List users and list groups can take a path prefix, a page size, and a marker. Update user can rename the user or change the path. Delete user and delete group need the name, and IAM still requires the user or group to be empty of keys, policies, and memberships before a delete succeeds.

Listen does not call IAM. It is an inbound event. There is no webhook key on this node.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required for the HTTP calls. Send one object. Do not put the AWS keys on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: create-user, get-user, list-users, update-user, delete-user, add-user-to-group, remove-user-from-group, create-group, get-group, list-groups, update-group, delete-group, listen.

UserName
The user. Optional on the port. Required for create, update, and delete user, and for add and remove from a group.
Allowed values: an IAM user name, such as deploy-bot.

GroupName
The group. Optional on the port. Required for create, get, update, and delete group, and for add and remove a user.
Allowed values: an IAM group name, such as developers.

PathPrefix
Only names under this path. Optional. Sent on list-users and list-groups.
Allowed values: a path prefix, or empty.

Path
The path for a new user or group. Optional. Sent on create-user and create-group.
Allowed values: a path, such as a single slash for the root.

PermissionsBoundary
A permissions boundary on a new user. Optional. Sent on create-user.
Allowed values: a policy ARN, or empty.

MaxItems
How many names to return. Optional. Sent on list-users, get-group, and list-groups.
Allowed values: a number.

Marker
The next page. Optional. Sent on list-users, get-group, and list-groups.
Allowed values: the marker from the previous page. Leave it empty for the first page.

NewUserName
The new name when you rename a user. Optional. Sent on update-user.
Allowed values: an IAM user name, or empty.

NewPath
The new path. Optional. Sent on update-user and update-group.
Allowed values: a path, or empty.

NewGroupName
The new name when you rename a group. Optional. Sent on update-group.
Allowed values: an IAM group name, or empty.

Output port: output
You receive this object when the call succeeds. The AWS keys are never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when IAM returns a status from 200 to 299. It is absent when the call fails.

http_status
The status code from IAM.
Allowed values: a number.

data
The parsed body.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default create-user.
Allowed values: create-user, get-user, list-users, update-user, delete-user, add-user-to-group, remove-user-from-group, create-group, get-group, list-groups, update-group, delete-group, listen.

AWS access key ID
Required. Used to sign the call. Never log it.
Allowed values: the access key id.

Region
Required. The signing region. Default us-east-1. The host stays iam.amazonaws.com.
Allowed values: us-east-1 for commercial IAM.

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
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the keys are removed from the message.

INVALID_INPUT means a required user or group name is missing.

AUTH_FAILED means the signature was rejected or the caller cannot perform that IAM action.

RATE_LIMITED means IAM asked you to slow down.

A name that starts with HTTP_ and a status number means IAM returned an error status. Delete fails while the user still has keys, policies, or group memberships.

REQUEST_FAILED means the call did not finish, such as a timeout.
