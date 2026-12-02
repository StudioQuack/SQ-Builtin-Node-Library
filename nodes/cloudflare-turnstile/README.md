CLOUDFLARE TURNSTILE

What this node is for

Official Turnstile Siteverify via this node. Docs: https://developers.cloudflare.com/turnstile/get-started/server-side-validation/.

How it works

Use it for Turnstile Siteverify API v0 (server-side). Calls go to https://challenges.cloudflare.com. This node does not attach a credential header of its own. Pick an operation, then send the fields that operation needs. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

verify
POST /turnstile/v0/siteverify. Requires secret and response. Also sends remoteip and idempotency_key.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here.

response
The token from the Turnstile widget field cf-turnstile-response. Cloudflare requires it for verify. It is at most 2048 characters, valid for 300 seconds, and can be used once.
Optional on the form. Required for verify.
Allowed values: text.

remoteip
Optional visitor IP (remoteip).
Optional.
Also sent on verify.
Allowed values: text.

idempotency_key
Optional UUID for safe transport retry of the same token.
Optional.
Also sent on verify.
Allowed values: text.

Output port: output

You receive this object when the call succeeds. Success {status:ok, http_status, data}. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact ok on HTTP 2xx. Absent on failure.
Optional.
Allowed values: text.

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
Turnstile widget secret. Sent as Siteverify body field secret. Never on INPUT or in the frontend.
Required.
Allowed values: a secret value. It is never logged.

Timeout (seconds)
Per-request HTTP timeout. Tokens expire in 300 s. Default 15.
Optional.
Default: 15.
Allowed values: a number.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later. Siteverify often returns HTTP 200 with success false inside data. Read the error-codes list in data. timeout-or-duplicate means the token is older than 300 seconds or was already checked. Refresh the widget and send a new token. A retry of the same check can send the same idempotency_key.
