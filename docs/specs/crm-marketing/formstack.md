FORMSTACK

What this node is for

Official Formstack Forms API V2025 at https://www.formstack.com/api/v2025. PAT Bearer
(fs_pat_.). Submissions are respondent PII (may be PHI on HIPAA accounts).

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the Personal access token on the Authorization header, with the prefix
Bearer.

Calls go to https://www.formstack.com/api/v2025.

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
Paginated forms (pageNumber, pageSize, search, folder). The node calls GET
https://www.formstack.com/api/v2025/forms. The query string includes pageNumber,
pageSize, search, orderBy, order, and folder.

form.get
Form metadata + field layout. The node calls GET
https://www.formstack.com/api/v2025/forms/{formId}. Text in braces is filled from the
setting or the input field with that name. Required: formId.

submission.list
Paginated submissions for one form. The node calls GET
https://www.formstack.com/api/v2025/forms/{formId}/submissions. Text in braces is filled
from the setting or the input field with that name. Required: formId. The query string
includes pageNumber, pageSize, minTime, maxTime, search, and sort.

submission.get
One submission's answers. The node calls GET
https://www.formstack.com/api/v2025/submissions/{submissionId}. Text in braces is filled
from the setting or the input field with that name. Required: submissionId.

trigger.listen
Listen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
Per-operation fields. Do not put personalAccessToken here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: form.list (Form List), form.get (Form Get), submission.list (Submission
List), submission.get (Submission Get), and trigger.listen (Listen (Incoming)). Default
is form.list.

formId
Form id for form.get, submission.list. Falls back to config formId. Required for
form.get and submission.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

submissionId
Submission id for submission.get. Answers are PII. Required for submission.get.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

pageNumber
Page at least 1 for form.list and submission.list. Used when the operation is form.list
and submission.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

pageSize
Page size. form.list: 10, 500; default 50. 10, 500; default 50. Provider page size. Used
when the operation is form.list and submission.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

search
Filter form.list by form name. Filter by form name. Used when the operation is form.list
and submission.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

orderBy
Sort column for form.list. Used when the operation is form.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

order
ASC or DESC for form.list. Used when the operation is form.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

folder
Folder id for form.list. Used when the operation is form.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

minTime
submission.list minTime unix or ISO. Used when the operation is submission.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

maxTime
submission.list maxTime. Used when the operation is submission.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

sort
submission.list sort. Used when the operation is submission.list.
Optional. The value is text.
Allowed values: ASC, DESC. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data. Inbound webhook events (
listen) emit normalized event data on output.

status
HTTP status. HTTP 201.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON. Submission answers are PII, do not log.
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
List), submission.get (Submission Get), and trigger.listen (Listen (Incoming)). Default
is form.list.

Personal access token
Stored as personalAccessToken. Formstack V2025 PAT. Authorization: Bearer fs_pat_. Do
not put it on the input. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Form id
Stored as formId. Default form id for form.get and submission.list when INPUT omits
formId.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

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
