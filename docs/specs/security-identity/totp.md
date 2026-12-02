TOTP

What this node is for

RFC 6238 one-time password. Generates an RFC 6238 TOTP. The shared secret is a credential.

How it works

Set the operation, then send the input object. This node does the work inside the engine. It does not call an outside service. Read the result on the output.

The calls you can run

generate
Generate.

Input port: input

This port is required. Send one object. One TOTP operation. Set operation (or rely on config). Secrets stay in settings. Example operation: 'generate'.

timestamp
Unix seconds override for tests. Default daemon now.
Optional.
Allowed values: a number. Default is 0.

Output port: output

This port is required. You receive one object. Result as JSON (status/data). Secrets redacted. File-producing ops also set file (type file). A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Present on success.
Optional.
Allowed values: ok. Leave it empty when you do not need it.

data
Operation payload (parsed JSON or engine result). Absent when unused.
Optional.
Allowed values: an object. Default is an empty object.

http_status
HTTP status when the op is an official HTTP call. Absent for in-process ops.
Optional.
Allowed values: a number. Default is 0.

Settings

operation
Which capability to run. Accepted values: generate. Required. Example: 'generate'.
Required.
Allowed values: generate. Default is generate.

secret
Base32 shared secret. Required. Secret.
Required.
Allowed values: the secret value.

algorithm
Sha1, sha256. Default sha1 (RFC 6238 HMAC-SHA-1 for authenticator interop). Prefer sha256 for new issuers.
Optional.
Allowed values: sha1 or sha256. Default is sha1.

digits
Code length 6 or 8. Default 6.
Optional.
Allowed values: a number. Default is 6.

period
Time step seconds. Default 30.
Optional.
Allowed values: a number. Default is 30.

Timeout Seconds
Connect+read / run budget in seconds. Positive integer. Blank/0/negative to 25. Keep at or below the sandbox request budget. Example: 25.
Optional.
Allowed values: a number. Default is 25.

When the call fails

If status is not ok, the input was rejected or the work did not finish. Check the error text on the failure. http_status is absent because this node does not make an HTTP call. Secrets are left out of the error.
