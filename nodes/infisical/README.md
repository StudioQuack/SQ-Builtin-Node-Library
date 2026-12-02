INFISICAL

What this node is for

This node reads, creates, updates, and deletes secrets in Infisical, and it lists folders. Auth secret access_token is instance config only (never on input, never logged). Retrieved secret material must not be logged and should stay in StudioQuack secret bindings (bind OUTPUT data into a secret; do not print it, persist it in engine variables, or leave it on a logged edge).

How it works

The access token in settings is sent as a Bearer authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port. Listen operations do not call the provider. An incoming webhook starts the workflow, and the event is on the output port.

get-secret
Sends GET https://{siteHost}/api/v4/secrets/{secretName}. You must send siteHost and secretName.

list-secrets
Sends GET https://{siteHost}/api/v4/secrets. You must send siteHost.

create-secret
Sends POST https://{siteHost}/api/v4/secrets/{secretName}. You must send siteHost and secretName.

update-secret
Sends PATCH https://{siteHost}/api/v4/secrets/{secretName}. You must send siteHost and secretName.

delete-secret
Sends DELETE https://{siteHost}/api/v4/secrets/{secretName}. You must send siteHost and secretName.

list-folders
Sends GET https://{siteHost}/api/v2/folders. You must send siteHost.

listen
Incoming webhook. The node does not call the provider. Set the webhook key and the provider secret in settings. The event arrives on the output port.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put access_token here. Path params match the operation list placeholders. Example: {"operation":"get-secret"}.

operation
Which official API call to run. EXACT values: get-secret or list-secrets or create-secret or update-secret or delete-secret or list-folders or listen. Prefer the instance config operation select. listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (hides the input port). Example: 'get-secret'.
Optional. Text.
Allowed values: get-secret (Get Secret), list-secrets (List Secrets), create-secret (Create Secret), update-secret (Update Secret), delete-secret (Delete Secret), list-folders (List Folders), or listen (Listen (Incoming)).

secretName
Secret name path segment for get/create/update/delete.
Optional. Text. Required when you run get-secret, create-secret, update-secret, or delete-secret.
Allowed values: Text this field accepts. Leave it empty to omit it.

secretValue
create/update value from a StudioQuack secret binding. Never a logged field.
Optional. Secret text.
Allowed values: Secret text. Keep it in settings.

path
Folder path for list-folders (query path). secretPath is used for secret ops.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

type
The node sends it in the JSON body for create-secret, update-secret, or delete-secret, and in the query string for get-secret. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

version
The node sends it in the query string for get-secret. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

viewSecretValue
The node sends it in the query string for get-secret or list-secrets. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

recursive
The node sends it in the query string for list-secrets or list-folders. Leave it blank to omit it.
Optional. Yes or no.
Allowed values: Yes or no.

secretComment
The node sends it in the JSON body for create-secret or update-secret. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

skipMultilineEncoding
create-secret / update-secret skipMultilineEncoding.
Optional. Yes or no.
Allowed values: Yes or no.

Output port: output

This port is required. You receive one object. Success {status:ok, http_status, data}. Secret bytes in data must not be logged; bind them into StudioQuack secrets. Inbound webhook events (:listen) emit normalized event data on output. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Exact ok on HTTP 2xx. Absent on failure.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

http_status
Provider HTTP status code.
Present when the result includes it. Number.
Allowed values: A number.

data
Parsed JSON from the official API. May contain secret material, never log; bind into StudioQuack secrets.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Official API operation. EXACT: get-secret, list-secrets, create-secret, update-secret, delete-secret, list-folders, listen. Selecting listen (:listen role) reveals webhook_key (the webhook key), hides the input port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required. Choice. Default is get-secret.
Allowed values: get-secret (Get Secret), list-secrets (List Secrets), create-secret (Create Secret), update-secret (Update Secret), delete-secret (Delete Secret), list-folders (List Folders), or listen (Listen (Incoming)).

Access token
Stored as access_token. Universal Auth access token (or equivalent identity token). Sent as Authorization: Bearer. StudioQuack secret. Never logged. the connector does not exchange client id/secret.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Site host
Stored as siteHost. API host without scheme. Cloud default app.infisical.com. Self-host: your Infisical host.
Required. Text. Default is app.infisical.com.
Allowed values: Text this field accepts.

Project ID
Stored as projectId. Project id (query/body).
Required. Text.
Allowed values: Text this field accepts.

Environment
Stored as environment. Environment slug, e.g. dev.
Required. Text.
Allowed values: Text this field accepts.

Secret path
Stored as secretPath. Folder path. Default /.
Optional. Text. Default is /.
Allowed values: Text this field accepts. Leave it empty to omit it.

Folder path
list-folders query path. Default /. Distinct from secretPath used on secret ops.
Optional. Text. Default is /.
Allowed values: Text this field accepts. Leave it empty to omit it.

Timeout (seconds)
Stored as timeout_seconds. Connect + read timeout. Default 25. Keep at or below the daemon invoke budget (~300s).
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

Webhook Key
Stored as webhook_key. Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional. Webhook key.
Allowed values: The webhook key issued for this node.

When the call fails

Secret bytes in data must not be logged; bind them into StudioQuack secrets. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
