AWS

What this node is for
This node calls several AWS APIs with one set of credentials. Use it for S3 buckets and objects, Lambda, SQS, SNS, DynamoDB, SES email, IAM user and role lookup, Secrets Manager reads, CloudWatch metrics, ECS tasks, STS role assumption, and EventBridge events. Pick one operation per instance and set Service to the matching service code.

How it works
The node signs every HTTP call with Signature Version 4. The host depends on the operation. S3 uses https://s3.REGION.amazonaws.com. Lambda, SQS, SNS, DynamoDB, SES, Secrets Manager, CloudWatch, ECS, STS, and EventBridge each use their own regional host. IAM uses https://iam.amazonaws.com.

Set Service to the service code for the operation family. The default is s3. A Lambda call signed as s3 is rejected.

Keep the access key, secret key, and session token in the settings. They are never logged. sts_assume returns temporary credentials in data. Keep those out of logs too.

listen does not call AWS. It waits for a workflow message on a message start, catch, or boundary event.

A successful call returns status, http_status, and data. A failed call raises a workflow error.

Input port: input
This port is required. Send one object. Only the fields for the chosen operation are used.

operation
Which call to run. Optional here. When you set it, it overrides the Operation setting.
Allowed values: bucket_create, bucket_delete, bucket_list, object_get, object_put, object_delete, object_copy, object_list, lambda_invoke, sqs_send, sqs_receive, sqs_delete, sns_publish, dynamodb_get, dynamodb_put, dynamodb_query, ses_send, iam_get, iam_get_role, secretsmanager_get, cloudwatch_put, ecs_run, sts_assume, eventbridge_put, listen.

Bucket
The S3 bucket name. Required for every bucket and object operation.
Allowed values: an S3 bucket name. Example: invoices-prod.

Key
The S3 object key. Required for object_get, object_put, object_delete, and object_copy. For DynamoDB, use ItemKey instead of this field.
Allowed values: an object key. Example: reports/2026/q1.pdf.

FunctionName
The Lambda function name or ARN. Required for lambda_invoke.
Allowed values: a function name or ARN. Example: invoice-handler.

Payload
The event sent to Lambda. The node sends this object as the entire request body.
Allowed values: any JSON object the function expects. Example: an object with orderId and action. Leave it empty only if the function accepts an empty event.

Body
The bytes for object_put. Optional. An empty value stores a zero-byte object.
Allowed values: text, or a platform file reference. The bytes are the object contents.

CopySource
The source object for object_copy. Required for that operation. The node sends it as the header x-amz-copy-source.
Allowed values: a slash, the source bucket, a slash, and the source key. Example: /invoices-prod/old.pdf.

list-type
Selects the S3 list API for object_list. Send 2 so the call is ListObjectsV2.
Allowed values: the digit 2.

prefix
Limits object_list to keys that start with this text. Optional.
Allowed values: a key prefix. Example: reports/. Leave it empty to list from the start of the bucket.

QueueUrl
The SQS queue URL. Required for sqs_send, sqs_receive, and sqs_delete.
Allowed values: a queue URL. Example: https://sqs.us-east-1.amazonaws.com/123456789012/orders.

MessageBody
The SQS message text for sqs_send. Required for that operation.
Allowed values: a string. Example: a short JSON order.

ReceiptHandle
The receipt handle from a previous sqs_receive response. Required for sqs_delete.
Allowed values: the ReceiptHandle string from data. It is not the message id.

TopicArn
The SNS topic ARN for sns_publish. Send exactly one of TopicArn, TargetArn, or PhoneNumber. The topic must be in the same region as the call.
Allowed values: an SNS topic ARN. Leave it empty when you send TargetArn or PhoneNumber.

Message
The SNS message text. Required for sns_publish. For a topic, the default maximum is 256 KiB of UTF-8. An SMS publish is much smaller. Amazon accepts up to 1600 characters for one SMS publish and may split it into several texts.
Allowed values: the message string.

TargetArn
A mobile platform endpoint ARN for sns_publish. Use it instead of TopicArn and PhoneNumber when you push to one device.
Allowed values: an SNS endpoint ARN. Leave it empty when you publish to a topic or a phone number.

PhoneNumber
The SMS destination for sns_publish. Use it instead of TopicArn and TargetArn.
Allowed values: a phone number in E.164 form. Example: +14155550100.

TableName
The DynamoDB table name. Required for dynamodb_get, dynamodb_put, and dynamodb_query.
Allowed values: a table name. Example: customers.

ItemKey
The primary key for dynamodb_get. Required for that operation. The node sends it as Key.
Allowed values: an object in DynamoDB attribute-value form. Include the partition key and, when the table has one, the sort key. Example: an id attribute whose S value is the key string.

Item
The full item for dynamodb_put. Required for that operation.
Allowed values: an object in DynamoDB attribute-value form. Example: id and name attributes, each with an S value.

KeyConditionExpression
The key condition for dynamodb_query. Required for that operation.
Allowed values: a DynamoDB key condition. Example: id = :id.

ExpressionAttributeValues
The values for the colon names in KeyConditionExpression. Optional on the port, and required by the query when the expression uses those names.
Allowed values: an object in DynamoDB attribute-value form. Example: a :id attribute with an S value.

Source
The From address for ses_send. Required. The running operation is SES SendEmail, API 2010-12-01, on https://email.REGION.amazonaws.com.
Allowed values: a verified sender address. Example: ada@example.com.

ToAddress
One recipient for ses_send. Required. The node sends it as Destination.ToAddresses.member.1.
Allowed values: one email address.

Subject
The email subject for ses_send. Required. The node sends it as Message.Subject.Data.
Allowed values: the subject text.

TextBody
The plain-text email body for ses_send. Optional. The node sends it as Message.Body.Text.Data. Send TextBody, HtmlBody, or both.
Allowed values: plain text. Leave it empty when the message is HTML only.

HtmlBody
The HTML email body for ses_send. Optional. The node sends it as Message.Body.Html.Data.
Allowed values: HTML text. Leave it empty when the message is plain text only.

UserName
The IAM user for iam_get. Optional. Leave it empty and IAM returns the user that owns the access key. The call goes to https://iam.amazonaws.com.
Allowed values: an IAM user name. Example: deploy-bot.

RoleName
The IAM role name for iam_get_role. Required for that operation. This is the role name, not the role ARN.
Allowed values: a role name. Example: DeployRole.

SecretId
The secret name or ARN for secretsmanager_get. Required. The call is GetSecretValue. Do not log the secret that comes back in data.
Allowed values: a secret name or ARN. Example: prod/db.

Namespace
The CloudWatch namespace for cloudwatch_put. Required. The service code for this call is monitoring, and the host is https://monitoring.REGION.amazonaws.com.
Allowed values: a namespace. Example: StudioQuack/App.

MetricName
The metric name for the single datapoint cloudwatch_put sends. Required. The node maps it to MetricData.member.1.MetricName.
Allowed values: a metric name. Example: Latency.

MetricValue
The numeric value of that datapoint. Required. The node maps it to MetricData.member.1.Value.
Allowed values: a number. Example: 12.

MetricUnit
The unit for that datapoint. Optional. The node maps it to MetricData.member.1.Unit.
Allowed values: Seconds, Milliseconds, Bytes, Count, Percent, None. These are the units this node lists. Leave it empty to omit the unit.

cluster
The ECS cluster name or ARN for ecs_run. Optional. The call is RunTask.
Allowed values: a cluster name or ARN. Example: prod. Leave it empty to use the default cluster.

taskDefinition
The ECS task definition for ecs_run. Required.
Allowed values: family and revision, such as web:3, or a task definition ARN.

RoleArn
The role to assume for sts_assume. Required. The call is AssumeRole, API 2011-06-15.
Allowed values: an IAM role ARN.

RoleSessionName
The session name for sts_assume. Required.
Allowed values: a session name. Example: studioquack.

Entries
The events for eventbridge_put. Required. The call is PutEvents.
Allowed values: a list of entry objects. Each entry can include Source, DetailType, Detail, and EventBusName. Detail is a string of JSON. Example EventBusName: default.

acl
The canned ACL header x-amz-acl on object_put. Optional. If you omit it, the object is private. When the bucket has ACLs disabled, omit this field or send bucket-owner-full-control. Other values then fail.
Allowed values: private, public-read, public-read-write, authenticated-read, aws-exec-read, bucket-owner-read, bucket-owner-full-control.

storage_class
The header x-amz-storage-class on object_put. Optional. If you omit it, Amazon uses STANDARD.
Allowed values: STANDARD, STANDARD_IA, ONEZONE_IA, INTELLIGENT_TIERING, GLACIER, DEEP_ARCHIVE, GLACIER_IR. Amazon documents more classes, including REDUCED_REDUNDANCY and EXPRESS_ONEZONE. This node accepts the seven values listed here.

server_side_encryption
The header x-amz-server-side-encryption on object_put. Optional.
Allowed values: AES256, aws:kms, aws:kms:dsse. Amazon also documents aws:fsx and aws:backup. This node accepts the three values listed here. This node has no KMS key id field. If you choose aws:kms or aws:kms:dsse and send no key id, Amazon uses the aws/s3 managed key on a general purpose bucket.

tagging
The header x-amz-tagging on object_put. Optional.
Allowed values: a URL-encoded list of key=value pairs. Example: project=alpha. Leave it empty to add no tags.

Content
An SESv2 Content object. Optional. It is on this node for the SESv2 shape. The ses_send operation that runs is classic SendEmail and sends Source, ToAddress, Subject, TextBody, and HtmlBody.
Allowed values: an object such as Simple with Subject and Body. Leave it empty when you use the classic fields.

Destination
An SESv2 Destination object. Optional. The running ses_send operation uses ToAddress for the single recipient.
Allowed values: an object with ToAddresses, CcAddresses, or BccAddresses. Leave it empty when you use ToAddress.

FromEmailAddress
An SESv2 sender address. Optional. The running ses_send operation uses Source as the sender.
Allowed values: an email address. Leave it empty when you use Source.

MetricData
A CloudWatch MetricData list. Optional. The running cloudwatch_put operation sends one datapoint from Namespace, MetricName, MetricValue, and MetricUnit.
Allowed values: a list of metric objects. Leave it empty and use the four metric fields.

Output port: output
You receive this object when the call succeeds.

status
The success flag.
Allowed values: the exact word ok. Absent when the call fails.

http_status
The HTTP status code from AWS.
Allowed values: a number. Success is a code in the 200 range.

data
The parsed response, or raw text when the body is not JSON. object_get returns the object body. secretsmanager_get and sts_assume return secret material. Do not log those payloads.
Allowed values: an object or text.

Settings

Operation
Which AWS call this instance runs. Required. An operation on the input overrides this value.
Default: bucket_create.
Allowed values: bucket_create, bucket_delete, bucket_list, object_get, object_put, object_delete, object_copy, object_list, lambda_invoke, sqs_send, sqs_receive, sqs_delete, sns_publish, dynamodb_get, dynamodb_put, dynamodb_query, ses_send, iam_get, iam_get_role, secretsmanager_get, cloudwatch_put, ecs_run, sts_assume, eventbridge_put, listen.

Secret Access Key
The secret key that signs the request. Required. Store it as a secret. It is never logged.
Allowed values: the secret that belongs to the access key.

Access Key Id
The access key that signs the request. Required. Store it as a secret. It is never logged.
Allowed values: an AWS access key id.

Region
The AWS region for the host and the signature. Required. There is no stored default. IAM still uses https://iam.amazonaws.com. S3 bucket creation uses https://s3.REGION.amazonaws.com. This node does not send a CreateBucket location-constraint body. A bucket created without a location constraint lands in us-east-1 when the request uses the global S3 endpoint.
Allowed values: a region code. Example: us-east-1.

Session Token
A temporary token from AWS STS. Optional. When you set it, the node adds the header x-amz-security-token. Leave it empty for a long-lived key.
Allowed values: a session token, or empty.

Service
The Signature Version 4 service code. Required. It must match the operation family. The default in the spec is not a fixed service. This setting is what gets signed.
Default: s3.
Allowed values: s3, lambda, sqs, sns, dynamodb, ses, iam, secretsmanager, monitoring, ecs, sts, events. Use s3 for bucket and object calls, monitoring for cloudwatch_put, ses for ses_send, and events for eventbridge_put.

Timeout (seconds)
How long to wait for the connection and the response. Optional.
Default: 25.
Allowed values: a number of seconds. Keep it at or below 300 so it stays inside the engine time limit.

Content
The same SESv2 Content object as on the input. Optional.
Allowed values: an object. The running ses_send call uses the classic email fields.

Destination
The same SESv2 Destination object as on the input. Optional.
Allowed values: an object. The running ses_send call uses ToAddress.

FromEmailAddress
The same SESv2 sender as on the input. Optional.
Allowed values: an email address. The running ses_send call uses Source.

MetricData
The same CloudWatch metric list as on the input. Optional.
Allowed values: a list of metric objects. The running cloudwatch_put call uses Namespace, MetricName, MetricValue, and MetricUnit.

When the call fails
The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED.

Check Region, Service, and the access key. Service must match the operation. Check the required fields named above for that operation. object_list needs list-type 2. sns_publish needs Message and exactly one destination. A FIFO topic also needs a message group id, and this node has no field for it, so publish to a standard topic, a phone number, or a mobile endpoint. ses_send needs a verified Source. DynamoDB keys must use attribute-value form. If object_put returns an ACL error, the bucket has ACLs disabled. If S3 redirects a bucket create, set Region to the region you are creating in and retry. An access denied error means the key is not allowed to call that action.
