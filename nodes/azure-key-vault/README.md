AZURE KEY VAULT

What this node is for

Azure Key Vault data-plane REST (api-version 7.6 default; 7.4 still accepted) via this node. Docs: https://learn.microsoft.com/en-us/rest/api/keyvault/secrets/get-secret/get-secret?view=rest-keyvault-secrets-7.6.

How it works

The service host is not a fixed address. The path supplies the host, usually from a host field on the input or in the settings. The node sends an Authorization Bearer header using the access_token setting. Store that value as a secret. It is never logged. Pick an operation, then send the fields that operation needs. listen does not call the service. It waits for a workflow message on a message start, catch, or boundary event. The Key Vault Get Secret page that was opened shows a newer api-version on one view of the reference. This node sends api-version 7.6 by default and still accepts 7.4. The call uses the version on this node. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

get-secret
GET {vaultHost}/secrets/{secretName}. Requires vaultHost and secretName. Query fields: api-version.

set-secret
PUT {vaultHost}/secrets/{secretName}. Requires vaultHost and secretName. Also sends value, contentType, tags, and attributes. Query fields: api-version.

delete-secret
DELETE {vaultHost}/secrets/{secretName}. Requires vaultHost and secretName. Query fields: api-version.

list-secrets
GET {vaultHost}/secrets. Requires vaultHost. Query fields: api-version and maxresults.

get-key
GET {vaultHost}/keys/{keyName}. Requires vaultHost and keyName. Query fields: api-version.

encrypt
POST {vaultHost}/keys/{keyName}/{keyVersion}/encrypt. Requires vaultHost, keyName, and keyVersion. Also sends alg, value, iv, and aad. Query fields: api-version.

decrypt
POST {vaultHost}/keys/{keyName}/{keyVersion}/decrypt. Requires vaultHost, keyName, and keyVersion. Also sends alg, value, iv, aad, and tag. Query fields: api-version.

get-certificate
GET {vaultHost}/certificates/{certificateName}. Requires vaultHost and certificateName. Query fields: api-version.

listen
This does not call the service. It waits for a workflow message. Use a message start event, a message catch event, or a message boundary event.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put access_token here.

operation
Which official API call to run. EXACT values: get-secret, set-secret, delete-secret, list-secrets, get-key, encrypt, decrypt, get-certificate, listen. Prefer the instance config operation select.
Optional.
Allowed values: text.

secretName
Secret name for get/set/delete-secret.
Optional on the form. Required for get-secret, set-secret, and delete-secret.
Allowed values: text.

keyName
Key name for get-key / encrypt / decrypt.
Optional on the form. Required for get-key, encrypt, and decrypt.
Allowed values: text.

certificateName
Certificate name for get-certificate.
Optional on the form. Required for get-certificate.
Allowed values: text.

value
set-secret / encrypt plaintext from a StudioQuack secret binding. Decrypt uses ciphertext string.
Optional.
Also sent on set-secret, encrypt, and decrypt.
Allowed values: a secret value. It is never logged.

alg
JsonWebKeyEncryptionAlgorithm, prefer RSA-OAEP-256.
Optional.
Also sent on encrypt and decrypt.
Allowed values: text.

contentType
contentType goes in the request body for set-secret.
Optional.
Also sent on set-secret.
Allowed values: text.

tags
tags goes in the request body for set-secret.
Optional.
Also sent on set-secret.
Allowed values: an object.

attributes
attributes goes in the request body for set-secret.
Optional.
Also sent on set-secret.
Allowed values: an object.

maxresults
maxresults goes on the query string for list-secrets.
Optional.
Also sent on list-secrets.
Allowed values: a number.

iv
iv goes in the request body for encrypt, decrypt.
Optional.
Also sent on encrypt and decrypt.
Allowed values: text.

aad
aad goes in the request body for encrypt, decrypt.
Optional.
Also sent on encrypt and decrypt.
Allowed values: text.

tag
tag goes in the request body for decrypt.
Optional.
Also sent on decrypt.
Allowed values: text.

keyVersion
Key version path segment for encrypt/decrypt (required by Key Vault). Example: 'a1b2c3d4' or omit for latest if API allows.
Optional on the form. Required for encrypt and decrypt.
Allowed values: text.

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
Official API operation. EXACT: get-secret, set-secret, delete-secret, list-secrets, get-key, encrypt, decrypt, get-certificate, listen.
Required.
Default: get-secret.
Allowed values: get-secret, set-secret, delete-secret, list-secrets, get-key, encrypt, decrypt, get-certificate, listen.

Access token
Entra access token for https://vault.azure.net/.default. Sent as Authorization: Bearer. StudioQuack secret.
Required.
Allowed values: a secret value. It is never logged.

Vault host
Vault host without scheme, e.g. myvault.vault.azure.net.
Required.
Allowed values: text.

API version
Key Vault REST api-version query. Default 7.6 (latest stable dotted version). 7.4 still works.
Optional.
Default: 7.6.
Allowed values: text.

Secretname
Secret name for get/set/delete-secret.
Optional.
Allowed values: text.

Tags
tags goes in the request body for set-secret.
Optional.
Allowed values: an object.

Contenttype
contentType goes in the request body for set-secret.
Optional.
Allowed values: text.

Attributes
attributes goes in the request body for set-secret.
Optional.
Allowed values: an object.

Value
set-secret / encrypt plaintext from a StudioQuack secret binding. Decrypt uses ciphertext string.
Optional.
Allowed values: a secret value. It is never logged.

Maxresults
maxresults goes on the query string for list-secrets.
Optional.
Allowed values: a number.

Keyname
Key name for get-key / encrypt / decrypt.
Optional.
Allowed values: text.

Alg
JsonWebKeyEncryptionAlgorithm, prefer RSA-OAEP-256.
Optional.
Allowed values: text.

Aad
aad goes in the request body for encrypt, decrypt.
Optional.
Allowed values: text.

Iv
iv goes in the request body for encrypt, decrypt.
Optional.
Allowed values: text.

Tag
tag goes in the request body for decrypt.
Optional.
Allowed values: text.

Certificatename
Certificate name for get-certificate.
Optional.
Allowed values: text.

Key Version
Key version path segment for encrypt/decrypt (required by Key Vault). Example: 'a1b2c3d4' or omit for latest if API allows.
Optional.
Allowed values: text.

Timeout (seconds)
Connect + read timeout. Default 25. Keep at or below the daemon invoke budget (~300s).
Optional.
Default: 25.
Allowed values: a number.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later. The message operation does not use HTTP, so an HTTP status does not apply to it.
