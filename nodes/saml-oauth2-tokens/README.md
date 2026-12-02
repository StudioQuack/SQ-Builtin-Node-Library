SAML/OAuth2 Tokens

What this node is for

OAuth 2.0 authorization-code URL GET, token, introspection, and revocation over HTTPS via this node. RFCs 6749, 6750, 7662, 7009. Auth HTTP Basic client_id + client_secret (password). Hosts without scheme; paths concatenated after host. A path may contain /; each segment is encoded and the slashes stay. Saml-decode-assertion and saml-validate-assertion are local crypto. Not executable on this node (HTTP only). HTTPS only. Never log tokens or client_secret.

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The node uses HTTP basic authentication. The user name is the client_id setting and the password is the client_secret setting.

RFC 6749 requires TLS on the token endpoint and the POST method. The authorization code grant asks for response_type code, then exchanges the code at the token endpoint. This node runs only the OAuth calls in the operation list.

Operations

oauth-authorize-url

Sends GET to {authHost}{authPath}?response_type=code. Required input: authHost, authPath. Query fields: client_id, redirect_uri, scope, state.

oauth-exchange-code

Sends POST to {tokenHost}{tokenPath}. Required input: tokenHost, tokenPath, code. Body fields: grant_type, code, redirect_uri, client_id, code_verifier. Body format: application/x-www-form-urlencoded.

oauth-client-credentials

Sends POST to {tokenHost}{tokenPath}. Required input: tokenHost, tokenPath. Body fields: grant_type, scope, client_id. Body format: application/x-www-form-urlencoded.

oauth-refresh

Sends POST to {tokenHost}{tokenPath}. Required input: tokenHost, tokenPath, refresh_token. Body fields: grant_type, refresh_token, scope, client_id. Body format: application/x-www-form-urlencoded.

oauth-introspect

Sends POST to {introspectionHost}{introspectionPath}. Required input: introspectionHost, introspectionPath, token. Body fields: token, token_type_hint, client_id. Body format: application/x-www-form-urlencoded.

oauth-revoke

Sends POST to {revokeHost}{revokePath}. Required input: revokeHost, revokePath, token. Body fields: token, token_type_hint, client_id. Body format: application/x-www-form-urlencoded.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here. Path/query/body keys match the operation list.

operation
Overrides config operation when non-blank.
Optional.
Allowed values: oauth-authorize-url, oauth-exchange-code, oauth-client-credentials, oauth-refresh, oauth-introspect, or oauth-revoke.

authHost
Authorization server host without scheme (RFC 6749 §3.1).
Optional.
Allowed values: text.

authPath
Authorization path, concatenated after authHost. Include the leading slash. Slashes stay; each segment is encoded. Example: '/oauth/authorize'.
Optional.
Allowed values: text.

tokenHost
Token endpoint host without scheme (RFC 6749 §3.2).
Optional.
Allowed values: text.

tokenPath
Token path, concatenated after tokenHost. Include the leading slash. Slashes stay; each segment is encoded. Example: '/oauth/token'.
Optional.
Allowed values: text.

redirect_uri
RFC 6749 redirect_uri.
Optional.
Allowed values: text.

scope
Space-delimited scope.
Optional.
Allowed values: text.

state
CSRF binding (RFC 6749 §10.12).
Optional.
Allowed values: text.

code
Authorization code for oauth-exchange-code. Never log.
Optional.
Allowed values: text.

refresh_token
RFC 6749 §6 refresh_token. Never log. Never on config.
Optional.
Allowed values: text.

token
Token for introspect (RFC 7662) or revoke (RFC 7009). Never log.
Optional.
Allowed values: text.

introspectionHost
Introspection host without scheme.
Optional.
Allowed values: text.

introspectionPath
Introspection path.
Optional.
Allowed values: text.

revokeHost
Revocation host without scheme.
Optional.
Allowed values: text.

revokePath
Revocation path.
Optional.
Allowed values: text.

code_verifier
Request-body parameter code_verifier for operation: oauth-exchange-code.
Optional.
Allowed values: text.

token_type_hint
Request-body parameter token_type_hint for operations: oauth-introspect, oauth-revoke.
Optional.
Allowed values: text.

Output port: output

You receive one object on this port when the node finishes. Success {status:ok, http_status, data}. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
Absent on failure.
Optional.
Allowed values: ok on HTTP 2xx.

http_status
Provider HTTP status code.
Optional.
Allowed values: a number.

data
Parsed JSON body from the official API, or raw text.
Optional.
Allowed values: an object.

Settings

Operation
OAuth HTTP verbs only. SAML decode/validate are not in this select.
Required.
Default: oauth-authorize-url.
Allowed values: oauth-authorize-url, oauth-exchange-code, oauth-client-credentials, oauth-refresh, oauth-introspect, or oauth-revoke.

Client ID
RFC 6749 client_id. HTTP Basic username (userKey). Also copied to query/body when listed.
Required.
Allowed values: text.

Client secret
Confidential-client secret (RFC 6749 §2.3.1). HTTP Basic password. StudioQuack secret. Never on INPUT or in logs.
Required.
Allowed values: a secret. Do not put this value on the input port.

Authorization host
Host without scheme for oauth-authorize-url.
Optional.
Allowed values: text.

Authorization path
Path concatenated after authHost. Include the leading slash. Slashes stay; each segment is encoded. Example: '/oauth/authorize'.
Optional.
Allowed values: text.

Token host
Host without scheme for token POST ops.
Optional.
Allowed values: text.

Token path
Path concatenated after tokenHost.
Optional.
Allowed values: text.

Introspection host
Host without scheme for RFC 7662.
Optional.
Allowed values: text.

Introspection path
Path concatenated after introspectionHost.
Optional.
Allowed values: text.

Revocation host
Host without scheme for RFC 7009.
Optional.
Allowed values: text.

Revocation path
Path concatenated after revokeHost.
Optional.
Allowed values: text.

Timeout (seconds)
Per-request HTTP timeout. Default 20. Cap 60.
Optional.
Default: 20.
Allowed values: a number.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
