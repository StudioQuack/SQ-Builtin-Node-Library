HASHICORP VAULT

What this node is for
This node reads, writes, deletes, and lists KV version 2 secrets, encrypts and decrypts with Transit, looks up the current token, and renews a lease on a Vault you run. Secret values must not be logged. Bind them into the secret store.

How it works
Set the Vault host with no scheme, such as vault.example.com:8200. Calls use HTTPS. The token is sent as the header X-Vault-Token with no prefix. A namespace, when set, is sent as X-Vault-Namespace. Leave the namespace empty for open-source Vault or the root namespace.

KV get is GET /v1/ and the mount /data/ and the path. KV put is POST that path. KV delete is DELETE that path. KV list is GET /v1/ and the mount /metadata/ and the path, with list=true. The path is relative to the mount. Do not include data/ in the path. Nested paths are encoded.

Transit encrypt is POST /v1/ and the transit mount /encrypt/ and the key name. Decrypt is the matching decrypt path. Token lookup is GET /v1/auth/token/lookup-self. Renew lease is POST /v1/sys/leases/renew.

Listen does not call Vault. It is an inbound event. There is no webhook key on this node.

If the input leaves operation blank, the operation setting is used. The KV mount default is secret. The Transit mount default is transit.

Input port: input
This port is required for the HTTP calls. Send one object. Do not put the token or a secret value in a log.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: kv-get, kv-put, kv-delete, kv-list, transit-encrypt, transit-decrypt, token-lookup, renew-lease, listen.

secretPath
The path inside the KV mount. Optional on the port. Required for every KV call.
Allowed values: a path with no data/ prefix.

keyName
The Transit key. Optional on the port. Required for encrypt and decrypt.
Allowed values: the key name.

version
Which KV version to read. Optional. Sent on kv-get.
Allowed values: a version number, or empty for the current version.

lease_id
The lease to renew. Optional. Sent on renew-lease. This is a secret lease, not a token.
Allowed values: the lease id.

plaintext
The bytes to encrypt. Optional. The field type is a password. Sent on transit-encrypt.
Allowed values: a secret binding. Never log it.

data
The KV object to write. Optional. The type is text. Sent on kv-put. Vault KV v2 expects this under a data object.
Allowed values: text that carries the secret map.

options
Write options for kv-put. Optional.
Allowed values: an object, such as a cas value.

exclude_deleted
Whether a list hides deleted keys. Optional. The type is text. Sent on kv-list.
Allowed values: text the list accepts.

context
Key derivation context. Optional. Sent on encrypt and decrypt.
Allowed values: an object.

key_version
Which key version encrypts. Optional. Sent on transit-encrypt.
Allowed values: a version number, or empty.

nonce
A nonce for convergent encryption. Optional. Sent on encrypt and decrypt.
Allowed values: text.

associated_data
Extra authenticated data. Optional. Sent on encrypt and decrypt.
Allowed values: text.

ciphertext
The Transit ciphertext to decrypt. Optional. Sent on transit-decrypt.
Allowed values: the ciphertext string. Never log the plaintext that comes back.

increment
How many seconds to add to the lease. Optional. The type is text. Sent on renew-lease.
Allowed values: a number of seconds written as text.

Output port: output
You receive this object when the call succeeds. The token is never included. Data can contain the secret. Do not log it.

status
Whether the call succeeded.
Allowed values: the exact word ok when Vault returns a status from 200 to 299. It is absent when the call fails.

http_status
The status code from Vault.
Allowed values: a number.

data
The parsed body. Bind secrets. Do not print them.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default kv-get.
Allowed values: kv-get, kv-put, kv-delete, kv-list, transit-encrypt, transit-decrypt, token-lookup, renew-lease, listen.

Vault token
Required. Sent as X-Vault-Token. Never log it.
Allowed values: a Vault client token.

Vault host
Required. The host only, with no scheme. TLS is required.
Allowed values: a host and optional port, such as vault.example.com:8200.

Namespace
Optional. Sent as X-Vault-Namespace when it is not blank. Leave it empty for open-source Vault.
Allowed values: a namespace, such as admin on HCP, or empty.

KV mount
Optional. The KV v2 mount, with no slashes. Default secret.
Allowed values: a mount name.

Transit mount
Optional. The Transit mount. Default transit.
Allowed values: a mount name.

Timeout (seconds)
Optional. How long to wait. Default 25.
Allowed values: a number of seconds.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the token is removed from the message. Do not log a secret body.

INVALID_INPUT means the host, mount, path, or key name is missing, or a KV path includes a data/ prefix.

AUTH_FAILED means the token was rejected, the namespace is wrong, or the policy cannot use that path.

RATE_LIMITED means Vault asked you to slow down.

A name that starts with HTTP_ and a status number means Vault returned an error status. A 404 is a missing path or mount. A sealed Vault refuses the call.

REQUEST_FAILED means the call did not finish, such as a timeout or a host that is not using HTTPS.
