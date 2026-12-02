CLOUDFLARE TURNSTILE

What this node is for
This node checks a Turnstile token on your server. It does not change DNS or a Cloudflare zone. The browser widget creates the token. This node asks Cloudflare whether that token is valid.

How it works
The call is POST https://challenges.cloudflare.com/turnstile/v0/siteverify. The body is JSON with the widget secret, the token, an optional visitor address, and an optional idempotency key. The secret is a setting. It is not an input field. There is no Authorization header. The secret travels in the body.

A token lasts about 300 seconds and can be used once. The default wait is 15 seconds, which is inside that window.

There is no webhook listener and no operation setting. The only call is verify.

Input port: input
This port is required. Send one object. Do not put the secret on this port, and do not put the secret in the browser.

response
The token from the widget field cf-turnstile-response. Required.
Allowed values: the token text, at most 2048 characters. It is valid for about 300 seconds and only once.

remoteip
The visitor address. Optional.
Allowed values: an IP address, or empty.

idempotency_key
A key so a retry of the same token is safe. Optional.
Allowed values: a UUID, or empty.

Output port: output
You receive this object when the call succeeds. The secret is never included.

status
Whether the HTTP call succeeded.
Allowed values: the exact word ok when Cloudflare returns a status from 200 to 299. It is absent when the call fails. A success status can still say the token failed inside data. Read the success field in data.

http_status
The status code from Cloudflare.
Allowed values: a number.

data
The parsed body. It says whether the token was accepted.
Allowed values: an object.

Settings

Secret
Required. The Turnstile widget secret. Sent as the body field secret. Never log it and never send it to the browser.
Allowed values: the secret from the Turnstile widget.

Timeout (seconds)
Optional. How long to wait. Default 15. Tokens expire in about 300 seconds, so a long wait does not make an old token valid.
Allowed values: a positive number of seconds.

When the call fails
Success sets status to ok and puts the body in data. Read data before you let the visitor through. A failure raises an error the workflow can catch, and the secret is removed from the message.

INVALID_INPUT means the token is missing or longer than 2048 characters.

AUTH_FAILED means the widget secret was rejected.

RATE_LIMITED means Cloudflare asked you to slow down.

A name that starts with HTTP_ and a status number means Cloudflare returned an error status. A used or expired token usually comes back with status ok and success false in data.

REQUEST_FAILED means the call did not finish, such as a timeout. Do not reuse a token that might already have been accepted.
