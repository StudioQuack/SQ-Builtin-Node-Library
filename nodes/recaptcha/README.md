reCAPTCHA

What this node is for

Official reCAPTCHA Classic (v2/v3) siteverify via this node. POST Tokens expire in two minutes and are single-use. Secret stays on the daemon (password config secret) and is posted as form field secret. Server-side only. Token never in logs. Not reCAPTCHA Enterprise CreateAssessment (.

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://www.google.com. The node does not use an Authorization scheme. The secret setting is applied in the path, the body, or the form, depending on the operation.

Google documents siteverify as a POST with the secret and the response token. The token works once and expires after two minutes. This node does not call reCAPTCHA Enterprise.

Operations

verify

Sends POST to /recaptcha/api/siteverify. Required input: secret, response. Body fields: secret, response, remoteip. Body format: application/x-www-form-urlencoded.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here. Path/query/body keys match the operation list.

response
Token from g-recaptcha-response / grecaptcha.execute. Required. Single-use, ~2 minutes.
Optional.
Allowed values: text.

remoteip
Optional visitor IP (form field remoteip). Do not invent.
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

Secret
reCAPTCHA secret. Posted as form field secret on siteverify. StudioQuack secret. Never on INPUT or in the frontend.
Required.
Allowed values: a secret. Do not put this value on the input port.

Timeout (seconds)
Per-request HTTP timeout. Tokens expire in 2 minutes. Default 15.
Optional.
Default: 15.
Allowed values: a number.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
