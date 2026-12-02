DOPPLER

What this node is for
Docs: https://docs.doppler.com/reference. Operations: get-secret, list-secrets, update-secrets,
delete-secret, list-projects, list-configs, download-config, listen. Doppler API v3.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://api.doppler.com/v3. The node sends Doppler token in the Authorization header, after
Bearer. A successful call returns status ok, the HTTP status, and the provider body in data.
Listen or trigger operations wait for an incoming event instead of calling out. The vendor
requires a bearer token over HTTPS. A limit comes back as HTTP 429.

Operations

get-secret
The node sends GET /configs/config/secret. Required: name.

list-secrets
The node sends GET /configs/config/secrets. No extra field is required.

update-secrets
The node sends POST /configs/config/secrets. No extra field is required.

delete-secret
The node sends DELETE /configs/config/secret. Required: name.

list-projects
The node sends GET /projects. No extra field is required.

list-configs
The node sends GET /configs. No extra field is required.

download-config
The node sends GET /configs/config/secrets/download. No extra field is required.

listen
Listen (Incoming). This waits for an incoming event and does not call out.

Input port: input
This port is required. Send one object.

operation
Which official API call to run. Accepted values: get-secret, list-secrets, update-secrets,
delete-secret, list-projects, list-configs, download-config, listen. Prefer the instance config
operation select. Example: 'get-secret'.
Optional. Text.
Allowed values: get-secret (Get Secret), list-secrets (List Secrets), update-secrets (Update
Secrets), delete-secret (Delete Secret), list-projects (List Projects), list-configs (List
Configs), download-config (Download Config), listen (Listen (Incoming)).

name
Secret name for get-secret / delete-secret. Required for get-secret, delete-secret.
Optional. Text.

secrets
update-secrets secrets map {NAME: value} or list-secrets names filter. Used by list-secrets,
update-secrets.
Optional. An object.

format
download-config format: json, env, yaml, docker, env-no-quotes, dotnet-json. Used by
download-config.
Optional. Text.

page
Pagination page for list-projects / list-configs. Used by list-projects, list-configs.
Optional. A number.

per_page
Page size for list-projects / list-configs. Used by list-projects, list-configs.
Optional. A number.

include_dynamic_secrets
Sent with the call as include dynamic secrets. Used by list-secrets.
Optional. Yes or no.

include_managed_secrets
Sent with the call as include managed secrets. Used by list-secrets.
Optional. Yes or no.

change_requests
update-secrets change_requests [{name, originalName, value}]. Official alternative to secrets
map. Used by update-secrets.
Optional. A list.

environment
Sent with the call as environment. Used by list-configs.
Optional. Text.

name_transformer
Sent with the call as name transformer. Used by download-config.
Optional. Text.

Output port: output
This port is required. You receive one object.

status
Exact ok on HTTP 2xx. Absent on failure.
Optional. Text.

http_status
Provider HTTP status code.
Optional. A number.

data
Parsed JSON from the official API. May contain secret material . never log; bind into
StudioQuack secrets.
Optional. An object.

Settings

Operation
Official API operation. Accepted values: get-secret, list-secrets, update-secrets,
delete-secret, list-projects, list-configs, download-config, listen.
Required. A choice.
Allowed values: get-secret (Get Secret), list-secrets (List Secrets), update-secrets (Update
Secrets), delete-secret (Delete Secret), list-projects (List Projects), list-configs (List
Configs), download-config (Download Config), listen (Listen (Incoming)).
Default: get-secret.

Doppler token
Doppler service token (prefer per-config). Sent as Authorization: Bearer. StudioQuack secret.
Never logged. Store this as a secret. Do not send it on the input.
Required. A secret.

Project
Project slug/id. Query/body for secret and config ops. Not required when the service token
implies it.
Optional. Text.

Config
Config name (e.g. dev). Query/body for secret ops. Not required when the service token implies
it.
Optional. Text.

Timeout (seconds)
Connect + read timeout. Default 25. Keep at or below the engine invoke budget (~300s).
Optional. A number.

Webhook Key
Identifies the incoming address for this node so an outside service can deliver events here. Use
it with a listen or trigger operation. Do not send this value on the input.
Optional. A webhook binding.
Shown when the operation is listen.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
