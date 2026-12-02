Microsoft Graph Security

What this node is for

Microsoft Graph v1.0, Secure Score. Official Microsoft Graph REST v1.0 Secure Score APIs (commercial https://graph.microsoft.com/v1.0). Bearer access_token already minted.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting access_token is sent as Authorization Bearer. The service address starts at https://graph.microsoft.com/v1.0. Scores and control notes are tenant-sensitive, minimize. Not available in China 21Vianet. update-control-profile requires vendorInformation.provider and vendor.

The calls you can run

get-secure-score
Get secure score. Method GET. Path /security/secureScores/{id}. The call requires id.

list-secure-scores
List secure scores. Method GET. Path /security/secureScores. Query fields: $top, $skip, and $filter.

get-control-profile
Get control profile. Method GET. Path /security/secureScoreControlProfiles/{id}. The call requires id.

list-control-profiles
List control profiles. Method GET. Path /security/secureScoreControlProfiles. Query fields: $top, $skip, and $filter.

update-control-profile
Update control profile. Method PATCH. Path /security/secureScoreControlProfiles/{id}. The call requires id and vendorInformation. Body fields: vendorInformation.

Input port: input

This port is required. Send one object. Per-operation Secure Score fields. Do not put access_token here.

operation
When this is not empty, it overrides the setting. Accepted values: get-secure-score, list-secure-scores, get-control-profile, list-control-profiles, update-control-profile.
Optional.
Allowed values: get-secure-score, list-secure-scores, get-control-profile, list-control-profiles, or update-control-profile. Default is get-secure-score.

id
SecureScore or secureScoreControlProfile id.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

vendorInformation
Update-control-profile. Official {provider, vendor} of the control profile. Required by Graph.
Optional.
Allowed values: an object. Default is an empty object.

$top
Page size for list-secure-scores / list-control-profiles.
Optional.
Allowed values: a number. Default is 0.

$skip
Skip count for list ops.
Optional.
Allowed values: a number. Default is 0.

$filter
OData $filter for list ops.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. 2xx: status=ok, http_status, data. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Upstream status code (200, 204, 206 partial, 4xx, 5xx).
Optional.
Allowed values: a number. Default is 0.

data
Parsed Graph JSON (secureScore or control profile). Tenant-sensitive, do not log wholesale.
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Default Secure Score verb when input.operation is blank.
Required.
Allowed values: get-secure-score, list-secure-scores, get-control-profile, list-control-profiles, or update-control-profile. Default is list-secure-scores.

Graph access token
Already-minted Microsoft Graph token (Authorization: Bearer). StudioQuack secret. Reads: SecurityEvents.Read.All. update-control-profile: SecurityEvents.ReadWrite.All. Personal accounts are not supported. Never on INPUT or in logs.
Required.
Allowed values: the secret value.

Timeout (seconds)
Per-request HTTP timeout. Positive number; <=0 to 25.
Optional.
Allowed values: a number. Default is 25.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
