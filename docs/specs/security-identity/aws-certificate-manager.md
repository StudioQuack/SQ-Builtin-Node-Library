AWS CERTIFICATE MANAGER

What this node is for
This node gets a certificate, lists certificates, reads certificate metadata, renews a certificate, and deletes a certificate in AWS Certificate Manager. Certificates are regional. The private key material is a secret. Do not log the response.

How it works
Calls are signed with AWS Signature Version 4 for the service acm. The host is https://acm. and the region .amazonaws.com. Each call is POST / with content type application/x-amz-json-1.1 and an X-Amz-Target for that action. Get certificate, get metadata, renew, and delete send CertificateArn. List sends the list filters.

A session token, when set, is sent as x-amz-security-token. Leave it empty for a long-lived key.

Listen does not call ACM. It is an inbound event. There is no webhook key on this node.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required for the HTTP calls. Send one object. Do not put the keys on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: get-certificate, list-certificates, get-metadata, renew-certificate, delete-certificate, listen.

CertificateArn
The certificate. Optional on the port. Required for get, metadata, renew, and delete.
Allowed values: the certificate ARN in that region.

NextToken
The next page of a list. Optional. Sent on list-certificates.
Allowed values: the token from the previous list. Leave it empty for the first page.

MaxItems
How many certificates to return. Optional. Sent on list-certificates.
Allowed values: a number from 1 to 1000.

CertificateStatuses
Which statuses to list. Optional. Sent on list-certificates.
Allowed values: the status list ACM accepts.

CertificateKeyPairOrigins
Which key origins to list. Optional. Sent on list-certificates.
Allowed values: the origin list ACM accepts.

Includes
Extra details to include in the list. Optional. Sent on list-certificates.
Allowed values: the includes object ACM accepts.

SortBy
How to sort the list. Optional. Sent on list-certificates.
Allowed values: text ACM accepts for SortBy.

SortOrder
The sort direction. Optional. Sent on list-certificates.
Allowed values: text ACM accepts for SortOrder.

Output port: output
You receive this object when the call succeeds. The keys are never included. Data can contain certificate material. Do not log it.

status
Whether the call succeeded.
Allowed values: the exact word ok when ACM returns a status from 200 to 299. It is absent when the call fails.

http_status
The status code from ACM.
Allowed values: a number.

data
The parsed body. Get certificate can include the certificate and chain. Do not log it.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default get-certificate.
Allowed values: get-certificate, list-certificates, get-metadata, renew-certificate, delete-certificate, listen.

AWS access key ID
Required. The IAM access key id used to sign the call. Never log it.
Allowed values: the access key id.

Region
Required. The region of the certificates. The host is acm. then the region .amazonaws.com.
Allowed values: an AWS region name.

AWS secret access key
Required. Used to sign the call. Never log it.
Allowed values: the secret access key.

AWS session token
Optional. The STS session token for temporary keys. Leave it empty for a long-lived key. Never log it.
Allowed values: the session token, or empty.

Timeout (seconds)
Optional. How long to wait for connect and read. Default 25.
Allowed values: a number of seconds.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the keys are removed from the message. Do not log data.

INVALID_INPUT means CertificateArn is missing on a call that needs it, or MaxItems is outside 1 to 1000.

AUTH_FAILED means the signature was rejected or the IAM policy cannot call ACM in that region.

RATE_LIMITED means ACM asked you to slow down.

A name that starts with HTTP_ and a status number means ACM returned an error status. A certificate in another region looks missing. Renew only works for eligible certificates.

REQUEST_FAILED means the call did not finish, such as a timeout.
