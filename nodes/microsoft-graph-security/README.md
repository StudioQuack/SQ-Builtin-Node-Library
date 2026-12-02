MICROSOFT GRAPH SECURITY

What this node is for

Use Microsoft Graph Security for Microsoft Graph v1.0, Secure Score. Bearer access_token already
minted.

How it works

Scores and control notes are tenant-sensitive, minimize. Never log access_token. The node sends
access_token on the Authorization header, using the prefix Bearer. Calls go to
https://graph.microsoft.com/v1.0. Choose the operation in settings, or send operation on the
input to override it for one run. Fill the fields that operation needs. Secrets stay in
settings. Do not put them on the input.

Operations

get-secure-score
The call is GET /security/secureScores/{id}. Required on this operation: id.

list-secure-scores
The call is GET /security/secureScores. This operation does not mark an extra required field
beyond the credential and the operation name. Query fields: $top, $skip, $filter.

get-control-profile
The call is GET /security/secureScoreControlProfiles/{id}. Required on this operation: id.

list-control-profiles
The call is GET /security/secureScoreControlProfiles. This operation does not mark an extra
required field beyond the credential and the operation name. Query fields: $top, $skip, $filter.

update-control-profile
The call is PATCH /security/secureScoreControlProfiles/{id}. Required on this operation: id,
vendorInformation. Body fields: vendorInformation.

Input port: input

This port is required. Send one object. Per-operation Secure Score fields. Do not put
access_token here.

operation
Overrides settings when non-blank. Accepted values: get-secure-score or list-secure-scores or
get-control-profile or list-control-profiles or update-control-profile.
Optional. Text. The stored default is get-secure-score.
Allowed values: get-secure-score or list-secure-scores or get-control-profile or
list-control-profiles or update-control-profile.

id
secureScore or secureScoreControlProfile id.
Optional. Text.
Allowed values: text, as described above.

vendorInformation
update-control-profile. Official {provider, vendor} of the control profile. Required by Graph.
Optional. An object.
Allowed values: an object, as described above.

$top
Page size for list-secure-scores / list-control-profiles.
Optional. A number.
Allowed values: a number, as described above.

$skip
Skip count for list ops.
Optional. A number.
Allowed values: a number, as described above.

$filter
OData $filter for list ops.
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
Upstream status code (200, 204, 206 partial, 4xx, 5xx).
Optional. A number.
Allowed values: a number, as described above.

data
Parsed Graph JSON (secureScore or control profile). Tenant-sensitive, do not log wholesale.
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. Default Secure Score verb when input.operation is blank.
Required. A choice. The stored default is list-secure-scores.
Allowed values: get-secure-score, list-secure-scores, get-control-profile,
list-control-profiles, update-control-profile.

Graph access token
The stored name is access_token. Already-minted Microsoft Graph token (Authorization: Bearer). a
secret stored on the node. Reads: SecurityEvents.Read.All. update-control-profile:
SecurityEvents.ReadWrite.All. Personal accounts are not supported. Never on input or in logs.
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
