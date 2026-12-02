HUNTER

What this node is for

This node finds email addresses for a domain, finds one person's address, and verifies an address. The key is sent in the X-API-KEY header. api_key sent as header X-API-KEY (never as a query string). Catalog: domain.search, email.finder, email.verifier only (no Discover/Sequences).

How it works

The node calls https://api.hunter.io. The credential in settings is sent in the X-API-KEY header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port.

domain.search
Sends GET https://api.hunter.io/v2/domain-search. No input field is required beyond the settings.

email.finder
Sends GET https://api.hunter.io/v2/email-finder. No input field is required beyond the settings.

email.verifier
Sends GET https://api.hunter.io/v2/email-verifier. You must send email.

Input port: input

This port is required. Send one object. Query fields matching Hunter v2 names. domain.search needs domain or company. email.finder needs domain or company plus a name. email.verifier requires email. Do not put api_key here. Example: {"operation":"email.verifier","email":"ada@example.com"}.

operation
Overrides config. EXACT: 'domain.search' or 'email.finder' or 'email.verifier'.
Optional. Text.
Allowed values: domain.search, email.finder, or email.verifier.

domain
Company domain e.g. example.com.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

company
Company name if domain unknown.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

limit
domain.search page size 1 to 100 (Hunter max 100).
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

offset
domain.search pagination offset (0 to 10000).
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

type
The node sends it in the query string for domain.search. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

seniority
Comma-separated: junior, senior, executive.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

department
Comma-separated slugs: executive, it, finance, management, sales, legal, support, hr, marketing, communication, education, design, health, operations, product, research, consulting, administrative, procurement.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

required_field
Comma-separated: full_name, position, phone_number (each email must include listed fields).
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

first_name
email.finder given name unless full_name or linkedin_handle.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

last_name
email.finder family name unless full_name or linkedin_handle.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

full_name
Alternative to first_name+last_name.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

linkedin_handle
Public identifier. Operator must comply with that network's ToS for how they obtained it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

email
email.verifier address. Empty then local required error, no HTTP.
Optional. Text. Required when you run email.verifier.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (Hunter data+meta). Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

http_status
Upstream status code.
Present when the result includes it. Number.
Allowed values: A number.

data
Provider JSON. Secrets never included.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Default operation when input.operation is blank.
Required. Choice. Default is domain.search.
Allowed values: domain.search, email.finder, or email.verifier.

API key
Stored as api_key. Hunter API key. Sent only as header X-API-KEY. Never query-string. Test key test-api-key is allowed (dummy payloads). Never log. Dashboard: hunter.io API. Store this as a secret. Keep it off the input.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 then 25.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
