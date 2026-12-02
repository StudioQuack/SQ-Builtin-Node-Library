AWS SECRETS MANAGER

What this node is for
This node reads and writes secrets in AWS Secrets Manager, API version 2017-10-17. Use it to create a secret, read its value, update it, describe it, list secrets, rotate it, or schedule it for deletion.

How it works
Pick an operation, then send the fields for that call. The node signs the request with Signature Version 4 and posts JSON to https://secretsmanager.REGION.amazonaws.com. The target header is the matching Secrets Manager action: GetSecretValue, CreateSecret, UpdateSecret, DeleteSecret, ListSecrets, RotateSecret, or DescribeSecret.

For put-secret, the name you send as SecretId is submitted to Amazon as Name. That operation creates a secret.

Keep the access key, secret key, and session token in the settings. Keep SecretString in a secret binding. The value that comes back in data, including SecretString and SecretBinary, must not be written to a log. Bind it into a StudioQuack secret.

listen does not call AWS. It waits for a workflow message on a message start, catch, or boundary event.

A successful call returns status, http_status, and data. A failed call raises a workflow error with secrets removed from the message.

Input port: input
This port is required. Send one object.

operation
Which call to run. Optional here. When you set it, it overrides the Operation setting.
Allowed values: get-secret, put-secret, update-secret, delete-secret, list-secrets, rotate-secret, describe-secret, listen.

SecretId
The secret name or the full ARN. Required for get-secret, put-secret, update-secret, delete-secret, rotate-secret, and describe-secret. On put-secret the node sends this value as Name.
Allowed values: a name or ARN from 1 to 2048 characters. Prefer a full ARN when you pass an ARN.

SecretString
The text value of the secret for put-secret and update-secret. Optional. Store it as a secret. It is never a field you should log.
Allowed values: the secret text. Leave it empty when you are not writing a text value. Send SecretString or SecretBinary, not both, when Amazon requires a single value.

SecretBinary
The binary value for put-secret and update-secret. Optional.
Allowed values: the binary secret Amazon accepts on CreateSecret and UpdateSecret. Leave it empty when you are writing SecretString instead.

VersionId
Which version to read for get-secret. Optional. Leave it empty to use the staging label, or the current version when both version fields are empty.
Allowed values: a version UUID.

VersionStage
Which staging label to read for get-secret. Optional.
Allowed values: a staging label. AWSCURRENT is the usual current value. Leave it empty to read the current version.

Description
A description stored on the secret for put-secret and update-secret. Optional.
Allowed values: text. Leave it empty to omit a description. Amazon records this request in CloudTrail, so keep the description free of the secret value.

KmsKeyId
The AWS KMS key that encrypts the secret for put-secret and update-secret. Optional.
Allowed values: a KMS key id or ARN. Leave it empty to use the AWS managed key for Secrets Manager.

ClientRequestToken
An idempotency token for put-secret, update-secret, and rotate-secret. Optional. Reuse the same token when you retry the same write so Amazon treats it as one request.
Allowed values: a token string. Leave it empty to let the call proceed without one.

Tags
Tags to attach when creating a secret. Optional. Used by put-secret.
Allowed values: a list of tag objects. Leave it empty to add no tags.

RecoveryWindowInDays
How many days Secrets Manager waits before it permanently deletes the secret. Optional. Used by delete-secret. If you set neither this nor ForceDeleteWithoutRecovery, Amazon waits 30 days. You cannot send both.
Allowed values: a whole number from 7 to 30.

ForceDeleteWithoutRecovery
Deletes the secret with no recovery window. Optional. Used by delete-secret. You cannot restore the secret after this. You cannot send this together with RecoveryWindowInDays.
Allowed values: true or false. Leave it empty to keep the recovery window.

MaxResults
How many secrets to return for list-secrets. Optional. When more remain, data includes NextToken.
Allowed values: a whole number from 1 to 100. Leave it empty to use Amazon's page size.

NextToken
The continuation token from a previous list-secrets response. Optional.
Allowed values: the NextToken string from data, from 1 to 4096 characters. Leave it empty on the first page.

Filters
Filters for list-secrets. Optional. This node types the field as an object. Amazon documents Filters as a list of up to 10 filter objects, each with Key and Values. Send the shape this node accepts.
Allowed values: an object.

IncludePlannedDeletion
Whether list-secrets includes secrets that are scheduled for deletion. Optional. If you omit it, those secrets are left out.
Allowed values: true or false. The stored default is false.

SortBy
How list-secrets orders the page. Optional. If you omit it, Amazon sorts by created date.
Allowed values: created-date, last-accessed-date, last-changed-date, name.

SortOrder
The direction of the list-secrets sort. Optional.
Allowed values: asc or desc.

RotationLambdaARN
The Lambda function ARN that rotates the secret. Optional. Used by rotate-secret.
Allowed values: a Lambda function ARN. Leave it empty when the secret already has a rotation function.

RotationRules
The rotation schedule for rotate-secret. Optional.
Allowed values: an object. Amazon accepts AutomaticallyAfterDays, Duration, and ScheduleExpression on the rotation rules. Leave it empty to leave the schedule unchanged.

RotateImmediately
Whether rotate-secret rotates once as part of this call. Optional.
Allowed values: true or false. The stored default is false.

Output port: output
You receive this object when the call succeeds.

status
The success flag.
Allowed values: the exact word ok. Absent when the call fails.

http_status
The HTTP status code from Secrets Manager.
Allowed values: a number. Success is a code in the 200 range.

data
The parsed response. get-secret can include SecretString or SecretBinary. delete-secret includes ARN, Name, and DeletionDate. list-secrets includes SecretList and, when the page is incomplete, NextToken. Bind secret values into StudioQuack secrets and keep them out of logs.
Allowed values: an object.

Settings

Operation
Which Secrets Manager call this instance runs. Required. An operation on the input overrides this value.
Default: get-secret.
Allowed values: get-secret, put-secret, update-secret, delete-secret, list-secrets, rotate-secret, describe-secret, listen.

AWS access key ID
The access key that signs the request. Required. Store it as a secret. It is never logged.
Allowed values: an IAM access key id.

Region
The region in the host name secretsmanager.REGION.amazonaws.com. Required. There is no stored default, so set the region where the secret lives.
Allowed values: an AWS region code. Example: us-east-1.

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
The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secret values are removed from the message.

Check the region, the access key, and that the key may call the Secrets Manager action you chose. SecretId is required for every operation except list-secrets and listen. get-secret fails when the secret is scheduled for deletion. Restore it in AWS before you read it. delete-secret fails if you send both a recovery window and ForceDeleteWithoutRecovery. You cannot delete a primary secret that still has replicas. list-secrets can be a few minutes behind a recent change. Read one secret with describe-secret when you need a fresher record. A bad NextToken returns an invalid token error. Start the list again with NextToken empty.
