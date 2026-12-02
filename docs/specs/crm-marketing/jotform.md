JOTFORM

What this node is for

Official Jotform REST API v1. api_key sent as header APIKEY (never apiKey on the query
string). Config host selects the official API hostname (api.jotform.com and
eu-api.jotform.com and hipaa-api.jotform.com) and is substituted into baseUrl as
https://{host}. Keys are region-bound.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the API key on the APIKEY header.

The vendor address starts from https://{host}. Fill the braced name from the matching
setting. Use HTTPS.

Timeout (seconds) limits how long the node waits. A blank or non-positive value uses 25
seconds.

Send one object on the input with the fields that operation needs. Leave out fields you
are not using. Do not put secrets on the input.

A successful call returns status, http_status, and data. status is ok. http_status is
the vendor status code. data is the vendor body. JSON is parsed into an object. Any
other body is returned as text.

A listen operation does not call the vendor. Selecting it blocks the input port. The
inbound event is returned on the output. The workflow starts from a message start or a
message boundary event.

Operations

form.list
Paginated forms for the key owner. The node calls GET https://{host}/user/forms. Text in
braces is filled from the setting or the input field with that name. The query string
includes offset, limit, filter, and orderby.

form.get
One form definition. The node calls GET https://{host}/form/{form_id}. Text in braces is
filled from the setting or the input field with that name. Required: form_id.

submission.list
Submissions for a form. The node calls GET https://{host}/form/{form_id}/submissions.
Text in braces is filled from the setting or the input field with that name. Required:
form_id. The query string includes offset, limit, filter, and orderby.

submission.get
One submission. The node calls GET https://{host}/submission/{submission_id}. Text in
braces is filled from the setting or the input field with that name. Required:
submission_id.

submission.delete
Delete a submission. The node calls DELETE https://{host}/submission/{submission_id}.
Text in braces is filled from the setting or the input field with that name. Required:
submission_id.

report.list
Reports for a form. The node calls GET https://{host}/form/{form_id}/reports. Text in
braces is filled from the setting or the input field with that name. Required: form_id.

trigger.listen
Listen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
form_id / submission_id and list filters (offset, limit, filter, orderby).
trigger.listen does not call HTTP, register the StudioQuack ingress URL in Jotform
(HTTPS). Do not put api_key here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: form.list (Form List), form.get (Form Get), submission.list (Submission
List), submission.get (Submission Get), submission.delete (Submission Delete),
report.list (Report List), and trigger.listen (Listen (Incoming)). Default is form.list.

form_id
Form id for form.get, submission.list, report.list. Example: 241234567890123. Required
for form.get, submission.list, and report.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

submission_id
Submission id for submission.get and submission.delete. Required for submission.get and
submission.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

offset
List offset for form.list and submission.list. Start index. Used when the operation is
form.list and submission.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

limit
List limit for form.list and submission.list. Example: 20. Used when the operation is
form.list and submission.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

filter
JSON filter for form.list and submission.list. Example: {"created_at:gt":"2026-01-01"}.
Used when the operation is form.list and submission.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

orderby
Order field for form.list and submission.list. Example: created_at. Used when the
operation is form.list and submission.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (Jotform content
envelope). Inbound webhook events ( listen) emit normalized event data on output.

status
Value for this call.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON. Secrets never included.
Returned with the result. The value is an object.
Allowed values: an object.

Settings

Settings stay on the node. A secret is not returned on the output and should not be sent
on the input.

Operation
Default operation when input.operation is blank. Selecting trigger.listen reveals
webhook_key (the webhook key), blocks the input port, and compiles as a
webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required. The value is one of the listed choices.
Allowed values: form.list (Form List), form.get (Form Get), submission.list (Submission
List), submission.get (Submission Get), submission.delete (Submission Delete),
report.list (Report List), and trigger.listen (Listen (Incoming)). Default is form.list.

API key
Stored as api_key. Jotform API key. Sent only as header APIKEY. Never query-string.
Jotform API settings. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Host
Official Jotform API hostname. Substituted into baseUrl as https://{host}. US
api.jotform.com; EU eu-api.jotform.com; HIPAA hipaa-api.jotform.com. Keys are
region-bound.
Required. The value is one of the listed choices.
Allowed values: api.jotform.com, eu-api.jotform.com, and hipaa-api.jotform.com. Default
is api.jotform.com.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 25.
Optional. The value is a number.
Allowed values: a number. Default is 25.

Webhook Key
Stored as webhook_key. The webhook key that routes an inbound call to this node.
Optional. The value is a webhook key.
Allowed values: a webhook key. Leave it empty to omit it.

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

A listen operation fails closed when the shared secret or signature does not match. The
event is not delivered.
