HAVE I BEEN PWNED

What this node is for

This node checks whether an account appears in known breaches or pastes, and it can check a password with the range API. The key is sent in the hibp-api-key header. Do not send a raw password to the account endpoints. Paid APIs require a 32-character hexadecimal hibp-api-key (Core / Pro / High RPM). pwned-password: send only the first 5 hex chars of SHA-1 (prefix).

How it works

The credential in settings is sent in the hibp-api-key header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port.

breached-account
Sends GET https://haveibeenpwned.com/api/v3/breachedAccount/{account}. You must send account.

breached-domain
Sends GET https://haveibeenpwned.com/api/v3/breachedDomain/{domain}. You must send domain.

paste-account
Sends GET https://haveibeenpwned.com/api/v3/pasteAccount/{account}. You must send account.

pwned-password
Sends GET https://api.pwnedpasswords.com/range/{prefix}. You must send prefix.

subscription-status
Sends GET https://haveibeenpwned.com/api/v3/subscription/status. No input field is required beyond the settings.

breached-account-range
Sends GET https://haveibeenpwned.com/api/v3/breachedaccount/range/{prefix}. You must send prefix.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here. Path/query/body keys match the operation list.

operation
Overrides config operation when non-blank. EXACT: breached-account or breached-domain or paste-account or pwned-password or subscription-status or breached-account-range.
Optional. Text.
Allowed values: breached-account, breached-domain, paste-account, pwned-password, subscription-status, or breached-account-range.

account
Email (or username) for breached-account / paste-account. Personal data.
Optional. Text. Required when you run breached-account or paste-account.
Allowed values: Text this field accepts. Leave it empty to omit it.

domain
Verified domain for breached-domain, or filter for breached-account.
Optional. Text. Required when you run breached-domain.
Allowed values: Text this field accepts. Leave it empty to omit it.

truncateResponse
breached-account query truncateResponse.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

includeUnverified
breached-account query includeUnverified.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

prefix
pwned-password: first 5 hex chars of SHA-1 (or NTLM if mode=ntlm). breached-account-range: first 6 hex chars of SHA-1 of the email (k-anonymity). NEVER the password, email, or full hash.
Optional. Text. Required when you run pwned-password or breached-account-range.
Allowed values: Text this field accepts. Leave it empty to omit it.

mode
pwned-password: omit for SHA-1 suffixes; ntlm for NTLM prefix.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Success {status:ok, http_status, data}. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Exact ok on HTTP 2xx. Absent on failure.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

http_status
Provider HTTP status code.
Present when the result includes it. Number.
Allowed values: A number.

data
Parsed JSON body from the official API, or raw text.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Default verb when input.operation is blank.
Required. Choice. Default is breached-account.
Allowed values: breached-account, breached-domain, paste-account, pwned-password, subscription-status, or breached-account-range.

HIBP API key
Stored as hibp_api_key. Header hibp-api-key. Must be a 32-character hexadecimal subscription key (Core/Pro/High RPM) for account/domain/paste/subscription-status. Test keys (any 32-char hex) only work against hibp-integration-tests.com. Never on input. pwned-password does not need a key; the connector still sends this header on every op. Store this as a secret. Keep it off the input.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive; <=0 then 25.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
