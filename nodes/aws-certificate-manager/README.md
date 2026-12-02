AWS Certificate Manager

What this node is for

AWS Certificate Manager JSON API. AWS Certificate Manager API 2015-12-08 via the engine, signed with AWS SigV4 (service acm). Docs: https://docs.aws.amazon.com/acm/latest/APIReference/Welcome.html.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. Requests are signed with AWS Signature Version 4 using access_key_id and secret_access_key. The service address starts at https://acm.{region}.amazonaws.com. Operations: get-certificate, list-certificates, get-metadata (DescribeCertificate), renew-certificate, delete-certificate, listen. Retrieved certificate PEM must not be logged. listen is kind:ingress, use a workflow message start/catch/boundary event. JDK HTTP, official API only. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

The calls you can run

get-certificate
Get certificate. Method POST. Path /. The call requires CertificateArn. Body fields: CertificateArn. The body is sent as application/x-amz-json-1.1.

list-certificates
List certificates. Method POST. Path /. Body fields: CertificateStatuses, CertificateKeyPairOrigins, Includes, MaxItems, NextToken, SortBy, and SortOrder. The body is sent as application/x-amz-json-1.1.

get-metadata
Get metadata. Method POST. Path /. The call requires CertificateArn. Body fields: CertificateArn. The body is sent as application/x-amz-json-1.1.

renew-certificate
Renew certificate. Method POST. Path /. The call requires CertificateArn. Body fields: CertificateArn. The body is sent as application/x-amz-json-1.1.

delete-certificate
Delete certificate. Method POST. Path /. The call requires CertificateArn. Body fields: CertificateArn. The body is sent as application/x-amz-json-1.1.

listen
Listen. This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put access_key_id, secret_access_key, or session_token here. Path params match the operation list placeholders. Example: {"operation":"get-certificate"}.

operation
Which official API call to run. Accepted values: get-certificate, list-certificates, get-metadata, renew-certificate, delete-certificate, listen. Prefer the instance config operation select. listen is ingress: no HTTP, use a workflow message event. Example: 'get-certificate'.
Optional.
Allowed values: get-certificate, list-certificates, get-metadata, renew-certificate, delete-certificate, or listen. Default is get-certificate.

CertificateArn
ACM certificate ARN. Required except list-certificates.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

NextToken
Pagination token for list-certificates.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

MaxItems
Page size 1 to 1000 for list-certificates.
Optional.
Allowed values: a number. Default is 0.

CertificateStatuses
Request-body parameter CertificateStatuses for operation: list-certificates.
Optional.
Allowed values: a list. Default is an empty list.

CertificateKeyPairOrigins
Request-body parameter CertificateKeyPairOrigins for operation: list-certificates.
Optional.
Allowed values: a list. Default is an empty list.

Includes
Request-body parameter Includes for operation: list-certificates.
Optional.
Allowed values: an object. Default is an empty object.

SortBy
Request-body parameter SortBy for operation: list-certificates.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

SortOrder
Request-body parameter SortOrder for operation: list-certificates.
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
Official API operation. Accepted values: get-certificate, list-certificates, get-metadata, renew-certificate, delete-certificate, listen. listen is workflow ingress, not a separate listener.
Required.
Allowed values: get-certificate, list-certificates, get-metadata, renew-certificate, delete-certificate, or listen. Default is get-certificate.

AWS access key ID
IAM access key ID used as the SigV4 credential. StudioQuack secret. Never logged.
Required.
Allowed values: the secret value.

region
ACM Region for acm.{region}.amazonaws.com. Certificates are regional.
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
