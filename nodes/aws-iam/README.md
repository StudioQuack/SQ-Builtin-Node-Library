AWS IAM

What this node is for
This node manages IAM users and groups in your AWS account through the IAM Query API, version 2010-05-08. Use it to create, read, update, or delete a user or a group, and to add or remove a user from a group.

How it works
Pick an operation in the node settings. Send that operation's fields on the input port. The node signs the call with Signature Version 4 and posts a form to https://iam.amazonaws.com. The host is always that address. Commercial IAM is a global service, so the signing region stays us-east-1.

Keep the access key, secret key, and session token in the settings. They are never logged.

listen does not call AWS. It waits for a workflow message. Use a message start event, a message catch event, or a message boundary event.

A successful call returns an object with status, http_status, and data. A failed call raises a workflow error on the error boundary event. The message has secrets removed.

Input port: input
This port is required. Send one object. The node sends only the fields that belong to the operation you chose.

operation
Which call to run. Optional here. When you set it, it overrides the Operation setting. Leave it empty and use the setting.
Allowed values: create-user, get-user, list-users, update-user, delete-user, add-user-to-group, remove-user-from-group, create-group, get-group, list-groups, update-group, delete-group, listen.

UserName
The IAM user name. Optional on the port. Required for create-user, update-user, delete-user, add-user-to-group, and remove-user-from-group. For get-user you can leave it empty. Amazon then uses the user that owns the access key signing the call.
Allowed values: letters, digits, and the characters plus, equals, comma, period, at, underscore, and hyphen. No spaces. Create user accepts from 1 to 64 characters. Get user accepts from 1 to 128 characters. Names are not case sensitive, so MyResource and myresource are the same name.

GroupName
The IAM group name. Optional on the port. Required for create-group, get-group, update-group, delete-group, add-user-to-group, and remove-user-from-group.
Allowed values: a group name that is unique in the account. Example: developers.

Path
The path for a new user or a new group. Optional. Used by create-user and create-group. If you omit it, Amazon uses a single slash.
Allowed values: a single slash, or a string from 1 to 512 characters that starts and ends with a slash.

PermissionsBoundary
The ARN of the managed policy that sets the permissions boundary on create-user. Optional. A boundary caps what identity policies can grant. It does not itself grant permissions.
Allowed values: a policy ARN from 20 to 2048 characters. Leave it empty to set no boundary.

PathPrefix
Limits list-users and list-groups to identities whose path starts with this prefix. Optional. If you omit it, Amazon uses a slash and lists the users or groups in the account.
Allowed values: a slash, or a prefix from 1 to 512 characters that starts with a slash. Example: /division_abc/subdivision_xyz/.

MaxItems
How many items to return in one page. Optional. Used by list-users, get-group, and list-groups. If you omit it, Amazon uses 100. Amazon can return fewer items and still set IsTruncated.
Allowed values: a whole number from 1 to 1000.

Marker
Where the next page starts. Optional. Used by list-users, get-group, and list-groups. When data says IsTruncated is true, copy Marker from that response into the next call.
Allowed values: a string of at least 1 character. Leave it empty on the first page.

NewUserName
The new name for update-user. Optional. Leave it empty to keep the current name.
Allowed values: a user name.

NewPath
The new path for update-user and update-group. Optional. Leave it empty to keep the current path.
Allowed values: a path in the same form as Path.

NewGroupName
The new name for update-group. Optional. Leave it empty to keep the current name.
Allowed values: a group name.

Output port: output
You receive this object when the call succeeds.

status
The success flag. Present after a successful HTTP response.
Allowed values: the exact word ok. Absent when the call fails.

http_status
The HTTP status code Amazon returned.
Allowed values: a number. Success is a code in the 200 range.

data
The parsed IAM response. Create and get calls include the user or group. List calls include the page. When the page is incomplete, data includes IsTruncated and Marker.
Allowed values: an object.

Settings

Operation
Which IAM call this instance runs. Required. An operation on the input overrides this value.
Default: create-user.
Allowed values: create-user, get-user, list-users, update-user, delete-user, add-user-to-group, remove-user-from-group, create-group, get-group, list-groups, update-group, delete-group, listen.

AWS access key ID
The access key that signs the request. Required. Store it as a secret. It is never logged.
Allowed values: an IAM access key id.

Region
The Signature Version 4 signing region. Required. Commercial IAM signs in us-east-1. The host stays https://iam.amazonaws.com.
Default: us-east-1.
Allowed values: an AWS region code. Use us-east-1 for commercial IAM.

AWS secret access key
The secret key that signs the request. Required. Store it as a secret. It is never logged.
Allowed values: the secret that belongs to the access key.

AWS session token
A temporary token from AWS STS. Optional. When you set it, the node adds the header x-amz-security-token. Leave it empty for a long-lived key.
Allowed values: a session token, or empty.

Timeout (seconds)
How long to wait for the connection and the response. Optional.
Default: 25.
Allowed values: a number of seconds. Keep it at or below 300 so it stays inside the engine time limit.

When the call fails
The output is empty and the workflow raises an error. Catch it with an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED.

Check the access key, the secret key, and that the key may call IAM. Check the required fields for the operation you chose. Create user fails with a conflict when that name already exists or the account is over its user quota. Get user fails when that user does not exist. A list that sets IsTruncated is a success: call again with Marker. If delete-user is rejected, detach the user's policies, remove the user from groups, and delete the user's access keys, then try again.
