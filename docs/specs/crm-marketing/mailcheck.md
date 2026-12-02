MAILCHECK

What this node is for

Official UserCheck REST (Mailcheck.ai rebrand). GET /email/{email} and GET
/domain/{domain} at https://api.usercheck.com. MX/disposable signals only, not a mailbox
inbox.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the API key on the Authorization header, with the prefix Bearer.

Calls go to https://api.usercheck.com.

Timeout (seconds) limits how long the node waits. A blank or non-positive value uses 25
seconds.

Send one object on the input with the fields that operation needs. Leave out fields you
are not using. Do not put secrets on the input.

A successful call returns status, http_status, and data. status is ok. http_status is
the vendor status code. data is the vendor body. JSON is parsed into an object. Any
other body is returned as text.

Operations

email.check
MX + disposable (and related signals). Query include_mx=true (default). The node calls
GET https://api.usercheck.com/email/{email}. Text in braces is filled from the setting
or the input field with that name. Required: email.

domain.check
The node calls GET https://api.usercheck.com/domain/{domain}. Text in braces is filled
from the setting or the input field with that name. Required: domain.

Input port: input

This port is required. Send one object.
Per-operation fields. email.check requires email. domain.check requires domain. Do not
put api_key here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: email.check and domain.check. Default is email.check.

email
Email to verify for email.check. Path /email/{email}. Example: ada@example.com. Required
for email.check.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

domain
Domain to verify for domain.check. Path /domain/{domain}. Example: example.com. Required
for domain.check.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (provider JSON).

status
Value for this call.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code. 400 invalid email, 429 rate limit.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON (disposable, mx, etc.).
Returned with the result. The value is an object.
Allowed values: an object.

Settings

Settings stay on the node. A secret is not returned on the output and should not be sent
on the input.

Operation
Default operation when input.operation is blank.
Required. The value is one of the listed choices.
Allowed values: email.check and domain.check. Default is email.check.

API key
Stored as api_key. UserCheck API key. Sent as Authorization: Bearer. Do not put it on
the input. Dashboard: https://app.usercheck.com/. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 25.
Optional. The value is a number.
Allowed values: a number. Default is 25.

When the call fails

The output does not include secret settings. A failure is a workflow error you can catch
with an error boundary event.

Invalid input means a required value is missing or a value is not one this node accepts.
The node does not call the vendor.

Authentication failed means the vendor rejected the credential. Check the secret
settings, the account permissions, and the host.

Rate limited means the vendor is throttling the account. Wait, then try again.

An HTTP error means the vendor returned an error status. The error name includes that
status, such as HTTP_400, HTTP_401, or HTTP_422. Read the vendor message to see which
field it rejected.

Request failed means the call did not finish. Check the timeout setting, the address,
and that the vendor can be reached.
