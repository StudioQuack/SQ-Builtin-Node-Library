reCAPTCHA

What this node is for

Google reCAPTCHA siteverify (server-side). Official reCAPTCHA Classic (v2/v3) siteverify via the engine. Docs: https://developers.google.com/recaptcha/docs/verify.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The service address starts at https://www.google.com. POST https://www.google.com/recaptcha/api/siteverify. Tokens expire in two minutes and are single-use. Secret stays on the daemon (password config secret) and is posted as form field secret. Token never in logs. Google's siteverify page is the classic reCAPTCHA v2 and v3 check. This node posts the token there. It does not create a reCAPTCHA Enterprise assessment. A token expires in about two minutes and works once.

The calls you can run

verify
Verify. Method POST. Path /recaptcha/api/siteverify. The call requires secret and response. Body fields: secret, response, and remoteip. The body is sent as application/x-www-form-urlencoded.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here. Path/query/body keys match the operation list.

response
Token from g-recaptcha-response / grecaptcha.execute. Required. Single-use, ~2 minutes.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

remoteip
Optional visitor IP (form field remoteip). Do not invent.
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

secret
ReCAPTCHA secret. Posted as form field secret on siteverify. StudioQuack secret. Never on INPUT or in the frontend.
Required.
Allowed values: the secret value.

Timeout (seconds)
Per-request HTTP timeout. Tokens expire in 2 minutes. Default 15.
Optional.
Allowed values: a number. Default is 15.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
