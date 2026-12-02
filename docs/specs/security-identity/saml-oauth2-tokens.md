SAML/OAuth2 Tokens

What this node is for

OAuth 2.0 HTTP (RFC 6749 / 7662 / 7009), no local SAML crypto. OAuth 2.0 authorization-code URL GET, token, introspection, and revocation over HTTPS via the engine. RFCs 6749, 6750, 7662, 7009.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The settings client_id and client_secret are sent as HTTP Basic authentication. Auth HTTP Basic client_id + client_secret (password). Hosts without scheme; paths concatenated after host. A path may contain /; each segment is encoded and the slashes stay. saml-decode-assertion and saml-validate-assertion are local crypto, not executable on the engine (HTTP only).

The calls you can run

oauth-authorize-url
Oauth authorize url. Method GET. Path {authHost}{authPath}?response_type=code. The call requires authHost and authPath. Query fields: client_id, redirect_uri, scope, and state.

oauth-exchange-code
Oauth exchange code. Method POST. Path {tokenHost}{tokenPath}. The call requires tokenHost, tokenPath, and code. Body fields: grant_type, code, redirect_uri, client_id, and code_verifier. The body is sent as application/x-www-form-urlencoded.

oauth-client-credentials
Oauth client credentials. Method POST. Path {tokenHost}{tokenPath}. The call requires tokenHost and tokenPath. Body fields: grant_type, scope, and client_id. The body is sent as application/x-www-form-urlencoded.

oauth-refresh
Oauth refresh. Method POST. Path {tokenHost}{tokenPath}. The call requires tokenHost, tokenPath, and refresh_token. Body fields: grant_type, refresh_token, scope, and client_id. The body is sent as application/x-www-form-urlencoded.

oauth-introspect
Oauth introspect. Method POST. Path {introspectionHost}{introspectionPath}. The call requires introspectionHost, introspectionPath, and token. Body fields: token, token_type_hint, and client_id. The body is sent as application/x-www-form-urlencoded.

oauth-revoke
Oauth revoke. Method POST. Path {revokeHost}{revokePath}. The call requires revokeHost, revokePath, and token. Body fields: token, token_type_hint, and client_id. The body is sent as application/x-www-form-urlencoded.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here. Path/query/body keys match the operation list.

operation
When this is not empty, it overrides the setting. Accepted values: oauth-authorize-url, oauth-exchange-code, oauth-client-credentials, oauth-refresh, oauth-introspect, oauth-revoke.
Optional.
Allowed values: oauth-authorize-url, oauth-exchange-code, oauth-client-credentials, oauth-refresh, oauth-introspect, or oauth-revoke. Default is oauth-authorize-url.

authHost
Authorization server host without scheme (RFC 6749 §3.1).
Optional.
Allowed values: any text. Leave it empty when you do not need it.

authPath
Authorization path, concatenated after authHost. Include the leading slash. Slashes stay; each segment is encoded. Example: '/oauth/authorize'.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

tokenHost
Token endpoint host without scheme (RFC 6749 §3.2).
Optional.
Allowed values: any text. Leave it empty when you do not need it.

tokenPath
Token path, concatenated after tokenHost. Include the leading slash. Slashes stay; each segment is encoded. Example: '/oauth/token'.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

redirect_uri
RFC 6749 redirect_uri.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

scope
Space-delimited scope.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

state
CSRF binding (RFC 6749 §10.12).
Optional.
Allowed values: any text. Leave it empty when you do not need it.

code
Authorization code for oauth-exchange-code. Never log.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

refresh_token
RFC 6749 §6 refresh_token. Never log. Never on config.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

token
Token for introspect (RFC 7662) or revoke (RFC 7009). Never log.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

introspectionHost
Introspection host without scheme.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

introspectionPath
Introspection path.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

revokeHost
Revocation host without scheme.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

revokePath
Revocation path.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

code_verifier
Request-body parameter code_verifier for operation: oauth-exchange-code.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

token_type_hint
Request-body parameter token_type_hint for operations: oauth-introspect, oauth-revoke.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. Success {status:ok, http_status, data}. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact ok on HTTP 2xx. Absent on failure.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Provider HTTP status code.
Optional.
Allowed values: a number. Default is 0.

data
Parsed JSON body from the official API, or raw text.
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
OAuth HTTP verbs only. SAML decode/validate are not in this select.
Required.
Allowed values: oauth-authorize-url, oauth-exchange-code, oauth-client-credentials, oauth-refresh, oauth-introspect, or oauth-revoke. Default is oauth-authorize-url.

Client ID
RFC 6749 client_id. HTTP Basic username (userKey). Also copied to query/body when listed.
Required.
Allowed values: any text.

Client secret
Confidential-client secret (RFC 6749 §2.3.1). HTTP Basic password. StudioQuack secret. Never on INPUT or in logs.
Required.
Allowed values: the secret value.

Authorization host
Host without scheme for oauth-authorize-url.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Authorization path
Path concatenated after authHost. Include the leading slash. Slashes stay; each segment is encoded. Example: '/oauth/authorize'.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Token host
Host without scheme for token POST ops.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Token path
Path concatenated after tokenHost.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Introspection host
Host without scheme for RFC 7662.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Introspection path
Path concatenated after introspectionHost.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Revocation host
Host without scheme for RFC 7009.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Revocation path
Path concatenated after revokeHost.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Timeout (seconds)
Per-request HTTP timeout. Default 20. Cap 60.
Optional.
Allowed values: a number. Default is 20.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
