AWS SECRETS MANAGER

What this node is for
This node reads, creates, updates, deletes, lists, describes, and rotates secrets in AWS Secrets Manager. The secret value is secret material. Do not log the response. Bind the value into the secret store.

How it works
Calls are signed with AWS Signature Version 4 for the service secretsmanager. The host is https://secretsmanager. and the region .amazonaws.com. Each call is POST / with content type application/x-amz-json-1.1. Get is GetSecretValue. Create is CreateSecret. Update, delete, list, rotate, and describe are the matching actions.

Get can ask for a version id or a stage such as AWSCURRENT. Create and update can send SecretString or SecretBinary, not both as the value you mean to store. Delete can wait a recovery window or force a delete with no recovery. A session token, when set, is sent as x-amz-security-token.

Listen does not call Secrets Manager. It is an inbound event. There is no webhook key on this node.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required for the HTTP calls. Send one object. Do not put the AWS keys or the secret value in a log.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: get-secret, put-secret, update-secret, delete-secret, list-secrets, rotate-secret, describe-secret, listen.

SecretId
The secret. Optional on the port. Required for get, create, update, delete, rotate, and describe.
Allowed values: the secret name or the secret ARN.

SecretString
The secret text. Optional. Sent on put-secret and update-secret.
Allowed values: a secret binding. Never log it.

VersionId
Which version to read. Optional. Sent on get-secret.
Allowed values: a version UUID, or empty for the stage you name.

VersionStage
Which stage to read. Optional. Sent on get-secret.
Allowed values: a stage label, such as AWSCURRENT.

SecretBinary
The secret bytes. Optional. Sent on put-secret and update-secret.
Allowed values: the binary value the action accepts. Prefer SecretString unless the secret is binary. Never log it.

Description
A description. Optional. Sent on put-secret and update-secret.
Allowed values: text.

KmsKeyId
The key that encrypts the secret. Optional. Sent on put-secret and update-secret.
Allowed values: a KMS key id or ARN, or empty to use the default.

ClientRequestToken
A unique token so a retry does not create a second secret or a second version. Optional. Sent on put, update, and rotate.
Allowed values: a unique string.

Tags
Tags on a new secret. Optional. Sent on put-secret.
Allowed values: the tag list the action accepts.

RecoveryWindowInDays
How long a deleted secret can be restored. Optional. Sent on delete-secret.
Allowed values: a number of days the action accepts. Do not set this together with a force delete.

ForceDeleteWithoutRecovery
Whether to delete with no recovery window. Optional. Sent on delete-secret.
Allowed values: true or false. True cannot be undone.

MaxResults
How many secrets to list. Optional. Sent on list-secrets.
Allowed values: a number.

NextToken
The next page. Optional. Sent on list-secrets.
Allowed values: the token from the previous list.

Filters
List filters. Optional. Sent on list-secrets.
Allowed values: the filter list the action accepts.

IncludePlannedDeletion
Whether the list includes secrets that are scheduled for deletion. Optional. Sent on list-secrets.
Allowed values: true or false.

SortBy
How to sort the list. Optional. Sent on list-secrets.
Allowed values: text the action accepts.

SortOrder
The sort direction. Optional. Sent on list-secrets.
Allowed values: text the action accepts.

RotationLambdaARN
The function that rotates the secret. Optional. Sent on rotate-secret.
Allowed values: a Lambda ARN, or empty.

RotationRules
How often to rotate. Optional. Sent on rotate-secret.
Allowed values: the rotation rules object the action accepts.

RotateImmediately
Whether to rotate now. Optional. Sent on rotate-secret.
Allowed values: true or false.

Output port: output
You receive this object when the call succeeds. The AWS keys are never included. Data can contain the secret value. Do not log it.

status
Whether the call succeeded.
Allowed values: the exact word ok when Secrets Manager returns a status from 200 to 299. It is absent when the call fails.

http_status
The status code from Secrets Manager.
Allowed values: a number.

data
The parsed body. Get secret puts the value here. Bind it. Do not print it.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default get-secret.
Allowed values: get-secret, put-secret, update-secret, delete-secret, list-secrets, rotate-secret, describe-secret, listen.

AWS access key ID
Required. Used to sign the call. Never log it.
Allowed values: the access key id.

Region
Required. The secret's region. The host is secretsmanager. then the region .amazonaws.com.
Allowed values: an AWS region name, such as us-east-1.

AWS secret access key
Required. Used to sign the call. Never log it. This is the IAM key, not the secret you are reading.
Allowed values: the secret access key.

AWS session token
Optional. The STS session token. Leave it empty for a long-lived key. Never log it.
Allowed values: the session token, or empty.

Timeout (seconds)
Optional. How long to wait for connect and read. Default 25.
Allowed values: a number of seconds.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the keys are removed from the message. If a get succeeded, data holds the secret. Do not log it.

INVALID_INPUT means SecretId is missing, or delete sets both a recovery window and force delete.

AUTH_FAILED means the signature was rejected or IAM cannot call that action on that secret.

RATE_LIMITED means Secrets Manager asked you to slow down.

A name that starts with HTTP_ and a status number means Secrets Manager returned an error status. A secret in another region looks missing. A deleted secret can still be in the recovery window.

REQUEST_FAILED means the call did not finish, such as a timeout.
