TOTP

What this node is for

Generates an RFC 6238 TOTP. The shared secret is a credential. Never log codes or the
secret.

How it works

Set the operation on the node, or send operation on the input. TOTP runs that operation
and returns the output fields below. The payload is in data. The code changes every
period. The default period is 30 seconds, the default length is 6 digits, and the
default algorithm is sha1. The secret stays in settings.

Operations

Each name below is a value of the operation setting.

generate

Builds the current one-time code from the shared secret, the algorithm, the digit
length, and the period. timestamp replaces the clock when you set it.

Input port: input

This port is required. Send one object. Do not put secrets on this port. One TOTP
operation. Set operation (or rely on config). Secrets stay in settings. Example
operation: 'generate'.

timestamp

Unix seconds override for tests. Default daemon now. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

Output port: output

The node returns one object on this port. Result as JSON (status/data). Secrets
redacted. File-producing ops also set file (type file). Errors raise a workflow error
for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status
code, REQUEST_FAILED); secrets are redacted.

status

Present on success. Accepted values: 'ok'. Optional.
Allowed values: ok.

data

Operation payload (parsed JSON or engine result). Absent when unused. Optional.
Allowed values: an object.

http_status

HTTP status when the op is an official HTTP call. Absent for in-process ops. Optional.
Allowed values: a number.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Which capability to run. Accepted values: generate. Required. Example: 'generate'.
Allowed values: generate.
Default: generate.

Secret

Base32 shared secret. Required. Secret. Store this as a credential. Do not send it on
the input.
Allowed values: a secret.

Algorithm

sha1 or sha256. Default sha1 (RFC 6238 HMAC-SHA-1 for authenticator interop). Prefer
sha256 for new issuers. Optional.
Allowed values: sha1 and sha256.
Default: sha1.

Digits

Code length 6 or 8. Default 6. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 6.

Period

Time step seconds. Default 30. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 30.

Timeout Seconds

Connect+read / run budget in seconds. Positive integer. Blank/0/negative → 25. Keep at
or below the sandbox request budget. Example: 25. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Result as JSON
(status/data). Secrets redacted. File-producing ops also set file (type file). Errors
raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED,
RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets are redacted.
