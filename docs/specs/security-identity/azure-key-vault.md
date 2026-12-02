AZURE KEY VAULT

What this node is for
This node gets, sets, deletes, and lists secrets, gets a key, encrypts and decrypts with a key, and gets a certificate, on the Azure Key Vault data plane. Secret values are secret material. Do not log them.

How it works
Set the vault host with no scheme, such as myvault.vault.azure.net. Calls use HTTPS to that host. The token is an Entra access token for the vault audience, sent as a bearer token. This node does not sign in to Entra for you. Every call adds the query api-version. The default is 7.6. 7.4 still works. A date-based version can also be sent if you set it.

Get secret is GET /secrets/ and the name. Set secret is PUT that path. Delete is DELETE. List is GET /secrets. Get key is GET /keys/ and the name. Encrypt is POST /keys/ and the name / and the key version /encrypt. Decrypt uses /decrypt. Get certificate is GET /certificates/ and the name. Encrypt and decrypt require a key version. The description says you can omit the version for the latest only if the API allows it. This node's path still requires keyVersion.

Prefer RSA-OAEP-256 for alg. The plaintext for encrypt and the secret value for set-secret must come from a secret binding. Decrypt sends the ciphertext in value.

Listen does not call Key Vault. It is an inbound event. There is no webhook key on this node.

If the input leaves operation blank, the operation setting is used. The same names exist as settings. A blank input uses the setting when the setting is set.

Input port: input
This port is required for the HTTP calls. Send one object. Do not put the token or a secret value in a log.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: get-secret, set-secret, delete-secret, list-secrets, get-key, encrypt, decrypt, get-certificate, listen.

secretName
The secret. Optional on the port. Required for get, set, and delete secret.
Allowed values: the secret name.

keyName
The key. Optional on the port. Required for get-key, encrypt, and decrypt.
Allowed values: the key name.

certificateName
The certificate. Optional on the port. Required for get-certificate.
Allowed values: the certificate name.

value
The secret text, the encrypt plaintext, or the decrypt ciphertext. Optional. Sent on set-secret, encrypt, and decrypt. There is also a Value setting, which is a password.
Allowed values: a secret binding for a new secret or plaintext. For decrypt, the ciphertext string. Never log it.

alg
The encryption algorithm. Optional. Sent on encrypt and decrypt.
Allowed values: a JSON Web Key encryption algorithm. Prefer RSA-OAEP-256.

contentType
The secret content type. Optional. Sent on set-secret.
Allowed values: text, or empty.

tags
Tags on the secret. Optional. Sent on set-secret.
Allowed values: an object.

attributes
Secret attributes. Optional. Sent on set-secret.
Allowed values: an object.

maxresults
How many secrets to list. Optional. Sent on list-secrets.
Allowed values: a number.

iv
The initialization vector. Optional. Sent on encrypt and decrypt when the algorithm needs it.
Allowed values: text.

aad
Additional authenticated data. Optional. Sent on encrypt and decrypt when the algorithm needs it.
Allowed values: text.

tag
The authentication tag. Optional. Sent on decrypt when the algorithm needs it.
Allowed values: text.

keyVersion
The key version in the encrypt and decrypt path. Optional on the port. Required for those two calls.
Allowed values: the version string. The description says you may omit it for the latest only if the API allows that. This path still includes the version segment.

Output port: output
You receive this object when the call succeeds. The token is never included. Data can contain a secret or plaintext. Do not log it.

status
Whether the call succeeded.
Allowed values: the exact word ok when Key Vault returns a status from 200 to 299. It is absent when the call fails.

http_status
The status code from Key Vault.
Allowed values: a number.

data
The parsed body. Bind secret values. Do not print them.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default get-secret.
Allowed values: get-secret, set-secret, delete-secret, list-secrets, get-key, encrypt, decrypt, get-certificate, listen.

Access token
Required. An Entra token for the vault. Sent as a bearer token. Never log it. This node does not refresh it.
Allowed values: a token whose audience is the vault.

Vault host
Required. The host only, with no scheme.
Allowed values: a host such as myvault.vault.azure.net.

API version
Optional. Sent as api-version. Default 7.6.
Allowed values: 7.6, 7.4, or another version string the vault accepts, including a date-based version if you have a reason to send one.

Secretname
Optional. The secret name used when the input secretName is empty.
Allowed values: a secret name, or empty.

Tags
Optional. Stored tags for set-secret.
Allowed values: an object, or empty.

Contenttype
Optional. A stored content type.
Allowed values: text, or empty.

Attributes
Optional. Stored secret attributes.
Allowed values: an object, or empty.

Value
Optional. A stored secret value used when the input value is empty. Never log it.
Allowed values: a secret, or empty.

Maxresults
Optional. A stored page size for list-secrets.
Allowed values: a number, or empty.

Keyname
Optional. The key name used when the input keyName is empty.
Allowed values: a key name, or empty.

Alg
Optional. A stored algorithm.
Allowed values: an algorithm name. Prefer RSA-OAEP-256.

Aad
Optional. Stored additional authenticated data.
Allowed values: text, or empty.

Iv
Optional. A stored initialization vector.
Allowed values: text, or empty.

Tag
Optional. A stored authentication tag for decrypt.
Allowed values: text, or empty.

Certificatename
Optional. The certificate name used when the input certificateName is empty.
Allowed values: a certificate name, or empty.

Key Version
Optional. The key version used when the input keyVersion is empty.
Allowed values: a version string, or empty.

Timeout (seconds)
Optional. How long to wait for connect and read. Default 25.
Allowed values: a number of seconds.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the token is removed from the message. Do not log data.

INVALID_INPUT means the vault host or the name is missing, or encrypt or decrypt is missing keyVersion or alg.

AUTH_FAILED means the Entra token was rejected, it is for the wrong audience, or the vault access policy does not allow that operation.

RATE_LIMITED means Key Vault asked you to slow down.

A name that starts with HTTP_ and a status number means Key Vault returned an error status. A 404 means the name or version does not exist. A deleted secret is not the same as a missing one until it is purged.

REQUEST_FAILED means the call did not finish, such as a timeout.
