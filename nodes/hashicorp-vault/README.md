HASHICORP VAULT

What this node is for

This node reads and writes KV secrets, encrypts and decrypts with the transit engine, and looks up or renews tokens on a Vault server you run. The token is sent in the X-Vault-Token header. Vault HTTP API v1 (KV v2 + Transit + token + leases) via the connector. Operations: kv-get, kv-put, kv-delete, kv-list, transit-encrypt, transit-decrypt, token-lookup, renew-lease, listen.

How it works

The credential in settings is sent in the X-Vault-Token header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port. Listen operations do not call the provider. An incoming webhook starts the workflow, and the event is on the output port.

kv-get
Sends GET https://{vaultHost}/v1/{kvMount}/data/{secretPath}. You must send vaultHost, kvMount, and secretPath.

kv-put
Sends POST https://{vaultHost}/v1/{kvMount}/data/{secretPath}. You must send vaultHost, kvMount, and secretPath.

kv-delete
Sends DELETE https://{vaultHost}/v1/{kvMount}/data/{secretPath}. You must send vaultHost, kvMount, and secretPath.

kv-list
Sends GET https://{vaultHost}/v1/{kvMount}/metadata/{secretPath}?list=true. You must send vaultHost, kvMount, and secretPath.

transit-encrypt
Sends POST https://{vaultHost}/v1/{transitMount}/encrypt/{keyName}. You must send vaultHost, transitMount, and keyName.

transit-decrypt
Sends POST https://{vaultHost}/v1/{transitMount}/decrypt/{keyName}. You must send vaultHost, transitMount, and keyName.

token-lookup
Sends GET https://{vaultHost}/v1/auth/token/lookup-self. You must send vaultHost.

renew-lease
Sends POST https://{vaultHost}/v1/sys/leases/renew. You must send vaultHost.

listen
Incoming webhook. The node does not call the provider. Set the webhook key and the provider secret in settings. The event arrives on the output port.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put vault_token here. Path params match the operation list placeholders. Example: {"operation":"kv-get"}.

operation
Which official API call to run. EXACT values: kv-get or kv-put or kv-delete or kv-list or transit-encrypt or transit-decrypt or token-lookup or renew-lease or listen. Prefer the instance config operation select. listen is ingress: no HTTP, use a workflow message event. Example: 'kv-get'.
Optional. Text.
Allowed values: kv-get, kv-put, kv-delete, kv-list, transit-encrypt, transit-decrypt, token-lookup, renew-lease, or listen.

secretPath
KV path relative to the mount (no data/ prefix). Required for kv-. Nested paths are URL-encoded.
Optional. Text. Required when you run kv-get, kv-put, kv-delete, or kv-list.
Allowed values: Text this field accepts. Leave it empty to omit it.

keyName
Transit key name for transit-encrypt / transit-decrypt.
Optional. Text. Required when you run transit-encrypt or transit-decrypt.
Allowed values: Text this field accepts. Leave it empty to omit it.

version
Optional KV v2 version query for kv-get.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

lease_id
Vault secret lease_id for renew-lease (not a token).
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

plaintext
Transit encrypt payload from a StudioQuack secret binding. Never a logged field.
Optional. Secret text.
Allowed values: Secret text. Keep it in settings.

data
The node sends it in the JSON body for kv-put. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

options
The node sends it in the JSON body for kv-put. Leave it blank to omit it.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

exclude_deleted
The node sends it in the query string for kv-list. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

context
The node sends it in the JSON body for transit-encrypt or transit-decrypt. Leave it blank to omit it.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

key_version
The node sends it in the JSON body for transit-encrypt. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

nonce
The node sends it in the JSON body for transit-encrypt or transit-decrypt. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

associated_data
The node sends it in the JSON body for transit-encrypt or transit-decrypt. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

ciphertext
The node sends it in the JSON body for transit-decrypt. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

increment
The node sends it in the JSON body for renew-lease. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Success {status:ok, http_status, data}. Secret bytes in data must not be logged; bind them into StudioQuack secrets. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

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
Official API operation. EXACT: kv-get, kv-put, kv-delete, kv-list, transit-encrypt, transit-decrypt, token-lookup, renew-lease, listen. listen is workflow ingress, not a socket.
Required. Choice. Default is kv-get.
Allowed values: kv-get, kv-put, kv-delete, kv-list, transit-encrypt, transit-decrypt, token-lookup, renew-lease, or listen.

Vault token
Stored as vault_token. Vault client token. Sent as X-Vault-Token (no prefix). StudioQuack secret binding. Never logged. Never on input.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Vault host
Stored as vaultHost. Vault host without scheme, e.g. vault.example.com:8200. TLS only (https://).
Required. Text.
Allowed values: Text this field accepts.

Namespace
Optional Vault Enterprise / HCP namespace. Sent as X-Vault-Namespace when non-blank. HCP Dedicated often admin. Blank omits the header (OSS / root).
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

KV mount
Stored as kvMount. KV secrets-engine mount (no slashes). Default secret.
Optional. Text. Default is secret. Required when you run kv-get, kv-put, kv-delete, or kv-list.
Allowed values: Text this field accepts. Leave it empty to omit it.

Transit mount
Stored as transitMount. Transit engine mount. Default transit.
Optional. Text. Default is transit. Required when you run transit-encrypt or transit-decrypt.
Allowed values: Text this field accepts. Leave it empty to omit it.

Timeout (seconds)
Stored as timeout_seconds. Connect + read timeout. Default 25. Keep at or below the daemon invoke budget (~300s).
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

When the call fails

Secret bytes in data must not be logged; bind them into StudioQuack secrets. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
