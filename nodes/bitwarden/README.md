BITWARDEN

What this node is for

Bitwarden Public API (/public) + Secrets Manager REST via this node. Docs: https://bitwarden.com/help/public-api/.

How it works

Use it for Bitwarden Public API + Secrets Manager. The service host is not a fixed address. The path supplies the host, usually from a host field on the input or in the settings. The node sends an Authorization Bearer header using the access_token setting. Store that value as a secret. It is never logged. Pick an operation. This node has 22 calls. The names are listed on the Operation setting. Each field below says which calls use it. listen does not call the service. It waits for a workflow message on a message start, catch, or boundary event. Bitwarden's public API manages organization members, collections, groups, event logs, and policies. It does not manage personal vault items. Cloud hosts are https://api.bitwarden.com and https://api.bitwarden.eu. Organization keys use a client id that starts with organization. A bearer token from the identity service lasts 3600 seconds. A list that returns more than 50 rows includes a continuation token. This node uses the host and credentials in its settings. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put access_token here.

operation
Which official API call to run. EXACT values: list-collections, get-collection, update-collection, delete-collection, list-events, create-group, get-group, list-groups, update-group, delete-group, get-group-members, update-group-members, create-member, get-member, list-members, update-member, delete-member, get-member-groups, update-member-groups, get-secret, list-secrets, listen. Prefer the instance config operation select.
Optional.
Allowed values: text.

id
Collection, group, member, or SM secret UUID depending on operation.
Optional on the form. Required for get-collection, update-collection, delete-collection, get-group, update-group, delete-group, and 8 more.
Allowed values: text.

organizationId
Org UUID for list-secrets when not set in config.
Optional on the form. Required for list-secrets.
Allowed values: text.

email
Invite email for create-member (personal data).
Optional.
Also sent on create-member.
Allowed values: text.

name
Group name for create-group / update-group.
Optional.
Also sent on create-group and update-group.
Allowed values: text.

continuationToken
Public API pagination token (lists of 50+).
Optional.
Also sent on list-collections, list-events, list-groups, and list-members.
Allowed values: text.

externalId
externalId goes in the request body for update-collection, create-group, update-group, create-member, update-member.
Optional.
Also sent on update-collection, create-group, update-group, create-member, and update-member.
Allowed values: text.

groups
groups goes in the request body for update-collection, create-member.
Optional.
Also sent on update-collection and create-member.
Allowed values: a list.

start
start goes on the query string for list-events.
Optional.
Also sent on list-events.
Allowed values: text.

end
end goes on the query string for list-events.
Optional.
Also sent on list-events.
Allowed values: text.

collections
collections goes in the request body for create-group, update-group, create-member, update-member.
Optional.
Also sent on create-group, update-group, create-member, and update-member.
Allowed values: text.

memberIds
memberIds goes in the request body for update-group-members.
Optional.
Also sent on update-group-members.
Allowed values: a list.

type
type goes in the request body for create-member, update-member.
Optional.
Also sent on create-member and update-member.
Allowed values: text.

accessAll
accessAll goes in the request body for create-member, update-member.
Optional.
Also sent on create-member and update-member.
Allowed values: text.

groupIds
groupIds goes in the request body for update-member-groups.
Optional.
Also sent on update-member-groups.
Allowed values: a list.

Output port: output

You receive this object when the call succeeds. Success {status:ok, http_status, data}. Secret bytes in data must not be logged; bind them into StudioQuack secrets.

status
Exact ok on HTTP 2xx. Absent on failure.
Optional.
Allowed values: text.

http_status
Provider HTTP status code.
Optional.
Allowed values: a number.

data
Parsed JSON from the official API. May contain secret material. never log; bind into StudioQuack secrets.
Optional.
Allowed values: an object.

Settings

Operation
Official API operation. EXACT: list-collections, get-collection, update-collection, delete-collection, list-events, create-group, get-group, list-groups, update-group, delete-group, get-group-members, update-group-members, create-member, get-member, list-members, update-member, delete-member, get-member-groups, update-member-groups, get-secret, list-secrets, listen.
Required.
Default: list-collections.
Allowed values: list-collections, get-collection, update-collection, delete-collection, list-events, create-group, get-group, list-groups, update-group, delete-group, get-group-members, update-group-members, create-member, get-member, list-members, update-member, delete-member, get-member-groups, update-member-groups, get-secret, list-secrets, listen.

Access token
Bearer for Public API (org token after client_credentials) or SM machine-account token. StudioQuack secret. Never logged.
Required.
Allowed values: a secret value. It is never logged.

API host
API host without scheme. Cloud US default api.bitwarden.com. EU: api.bitwarden.eu.
Required.
Default: api.bitwarden.com.
Allowed values: text.

Organization ID
Org UUID for list-secrets (SM).
Optional.
Allowed values: text.

Timeout (seconds)
Connect + read timeout. Default 25. Keep at or below the daemon invoke budget (~300s).
Optional.
Default: 25.
Allowed values: a number.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later. The message operation does not use HTTP, so an HTTP status does not apply to it.
