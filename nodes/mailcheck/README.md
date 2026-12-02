MAILCHECK

What this node is for

Use Mailcheck for UserCheck (Mailcheck.ai), disposable email / domain signals. GET
/email/{email} and GET /domain/{domain} at https://api.usercheck.com.

How it works

MX/disposable signals only, not a mailbox inbox. Customer owns the UserCheck account. The node
sends api_key on the Authorization header, using the prefix Bearer. Calls go to
https://api.usercheck.com. Choose the operation in settings, or send operation on the input to
override it for one run. Fill the fields that operation needs. Secrets stay in settings. Do not
put them on the input.

Operations

email.check
The call is GET /email/{email}. Required on this operation: email.

domain.check
The call is GET /domain/{domain}. Required on this operation: domain.

Input port: input

This port is required. Send one object. Per-operation fields. email.check requires email.
domain.check requires domain. Do not put api_key here. Example:
{"operation":"email.check","email":"ada@example.com"}.

operation
Overrides settings operation when non-blank. Accepted values: 'email.check' or 'domain.check'.
Optional. Text. The stored default is email.check.
Allowed values: email.

email
Email to verify for email.check. Path /email/{email}. Example: ada@example.com.
Optional. Text.
Allowed values: text, as described above.

domain
Domain to verify for domain.check. Path /domain/{domain}. Example: example.com.
Optional. Text.
Allowed values: text, as described above.

Output port: output

You receive one object on this port. Success: status=ok, http_status, data (provider JSON). A
failed call raises an error the workflow can catch on an error boundary.

status
Exact 'ok' on HTTP 2xx.
Optional. Text.
Allowed values: text, as described above.

http_status
Upstream status code.
Optional. A number.
Allowed values: a number, as described above.

data
Provider JSON (disposable, mx, etc.).
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. Default operation when input.operation is blank. Accepted values:
email.check or domain.check.
Required. A choice. The stored default is email.check.
Allowed values: email.check, domain.check.

API key
The stored name is api_key. UserCheck API key (a secret stored on the node). Sent as
Authorization: Bearer. Never log or place on input. Dashboard: https://app.usercheck.com/
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Timeout (seconds)
The stored name is timeout_seconds. Per-request HTTP timeout. Positive number; <=0 becomes 25.
Keep below the daemon invoke budget.
Optional. A number. The stored default is 25.
Allowed values: a number, as described above.

When the call fails

On success, status is ok. data is the payload when the operation returns one. http_status is
present when the call used HTTP, and it is absent for work that stays inside the workflow. A
failed call raises an error the workflow can catch on an error boundary. Look for INVALID_INPUT
when a required field is missing or a value is not allowed, AUTH_FAILED when the credential was
rejected, RATE_LIMITED when the service is throttling, HTTP_ followed by the status when the
service returned an error status, REQUEST_FAILED when the call could not be completed. The error
does not include secrets. Check the operation, the required fields for that operation, the
credential, and the identifiers the call needs, such as an id or a host. If the service returns
a message inside data, read that message before you retry. If the status is unauthorized or
forbidden, replace the credential in settings. Do not paste it into the input.
