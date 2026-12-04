JWT

What this node is for

This node signs, verifies, or decodes a JSON Web Token on the engine. Keys stay in settings. The none algorithm is not offered. Decode without verification is unsafe.

How it works

Choose sign, verify, or decode. If you omit the operation, claims alone mean sign, and a token alone means verify or decode. HMAC algorithms use the secret in settings. RS256, ML-DSA-65, ML-DSA-87, SLH-DSA-SHA2-192s, and ES256 use the PEM keys in settings. RS256 still works and adds deprecationWarning. ES256 is not implemented. The none algorithm is refused. Verify checks the audience when you set one, and it allows the clock skew in settings. The default skew is 60 seconds. The default algorithm is HS256.

Input port: input

This port is required. Send one object. One JWT operation. input operation or infer: claims alone then sign; token alone then verify/decode. Bind secret in config for HMAC sign and verify. Example operation: 'sign'.

operation
sign or verify or decode, overrides instance config when set. Omit to infer from claims vs token.
Optional. Choice.
Allowed values: sign, verify, or decode.

claims
JWT claims for sign. Example: {"sub":"user-1"}.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

token
Compact JWS for verify/decode.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

audience
Expected aud claim for verify; reject when mismatched (RFC 7519 s4.1.3). Example: 'api.example.com'.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Result as JSON (status/data). Secrets redacted. File-producing ops also set file (type file). Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Present on success. EXACT value: 'ok'.
Present when the result includes it. Text.
Allowed values: 'ok'.

data
Operation payload (parsed JSON or engine result). Absent when unused.
Present when the result includes it. Object.
Allowed values: One object.

http_status
HTTP status when the op is an official HTTP call. Absent for in-process ops.
Present when the result includes it. Number.
Allowed values: A number.

Settings

Operation
Stored as operation. Which capability to run. EXACT accepted values: sign or verify or decode. Required. Example: 'sign'.
Required. Choice. Default is sign.
Allowed values: sign, verify, or decode.

Alg
Stored as alg. HS256 or HS384 or HS512 or RS256 or ES256 (RFC 7518). Default HS256. none is not offered (RFC 8725).
Optional. Choice. Default is HS256.
Allowed values: HS256, HS384, HS512, RS256, or ES256.

Secret
HMAC secret. Secret.
Optional. Secret text.
Allowed values: Secret text. Keep it in settings.

Private Key
Stored as private_key. PEM private key for RS/ES sign. Secret.
Optional. Secret text.
Allowed values: Secret text. Keep it in settings.

Public Key
Stored as public_key. PEM public key for RS/ES verify. Secret.
Optional. Secret text.
Allowed values: Secret text. Keep it in settings.

Clock Skew Seconds
Stored as clock_skew_seconds. Allowed skew for exp/nbf. Default 60.
Optional. Number. Default is 60.
Allowed values: A number. Leave it empty to omit it.

Audience
Stored as audience. Expected aud claim for verify; reject when mismatched (RFC 7519 s4.1.3). Example: 'api.example.com'.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Timeout Seconds
Stored as timeout_seconds. Connect+read / run budget in seconds. Positive integer. Blank/0/negative then 25. Keep at or below the sandbox request budget. Example: 25.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

When the call fails

Check the operation, the algorithm, and the key. A bad signature, an audience that does not match, or an expired token fails verify. Decode does not prove the token is authentic. The error leaves the key out.
