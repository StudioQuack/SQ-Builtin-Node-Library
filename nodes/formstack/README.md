FORMSTACK

What this node is for
This node uses the official Formstack Forms API V2025 at https://www.formstack.com/api/v2025.
PAT Bearer (fs_pat_…). Formstack Forms API V2025 . forms and submissions.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://www.formstack.com/api/v2025. The node sends Personal access token in the Authorization
header, after Bearer. A successful call returns status ok, the HTTP status, and the provider
body in data. Listen or trigger operations wait for an incoming event instead of calling out.
The vendor uses a personal access token as Authorization Bearer. The V2025 base is
https://www.formstack.com/api/v2025, which matches this node. A daily quota comes back as HTTP
429.

Operations

form.list
Form List. The node sends GET /forms. No extra field is required.

form.get
Form Get. The node sends GET /forms/formId. Required: formId.

submission.list
Submission List. The node sends GET /forms/formId/submissions. Required: formId.

submission.get
Submission Get. The node sends GET /submissions/submissionId. Required: submissionId.

trigger.listen
Listen (Incoming). This waits for an incoming event and does not call out.

Input port: input
This port is required. Send one object.

operation
Overrides config operation when non-blank. Accepted values: 'form.list', 'form.get',
'submission.list', 'submission.get', 'trigger.listen'.
Optional. Text.
Allowed values: form.list (Form List), form.get (Form Get), submission.list (Submission List),
submission.get (Submission Get), trigger.listen (Listen (Incoming)).

formId
Form id for form.get, submission.list. Falls back to config formId. Required for form.get,
submission.list. If you set this, it overrides the setting with the same name.
Optional. A number.

submissionId
Submission id for submission.get. Answers are PII. Required for submission.get.
Optional. A number.

pageNumber
Page at least 1 for form.list / submission.list. Used by form.list, submission.list.
Optional. A number.

pageSize
Page size. form.list: from 10 to 500; default 50. Used by form.list, submission.list.
Optional. A number.

search
Filter form.list by form name. Used by form.list, submission.list.
Optional. Text.

orderBy
Sort column for form.list. Used by form.list.
Optional. Text.

order
ASC or DESC for form.list. Used by form.list.
Optional. Text.

folder
Folder id for form.list. Used by form.list.
Optional. A number.

minTime
submission.list minTime unix or ISO. Used by submission.list.
Optional. Text.

maxTime
submission.list maxTime. Used by submission.list.
Optional. Text.

sort
submission.list sort. Accepted values: ASC, DESC. Used by submission.list.
Optional. Text.

Output port: output
This port is required. You receive one object.

status
Exact 'ok' on HTTP 2xx.
Optional. Text.

http_status
Upstream status code.
Optional. A number.

data
Provider JSON. Submission answers are PII . do not log.
Optional. An object.

Settings

Operation
Default operation when input.operation is blank. Accepted values: form.list, form.get,
submission.list, submission.get, trigger.listen.
Required. A choice.
Allowed values: form.list (Form List), form.get (Form Get), submission.list (Submission List),
submission.get (Submission Get), trigger.listen (Listen (Incoming)).

Personal access token
Formstack V2025 PAT (StudioQuack secret). Authorization: Bearer fs_pat_…. Never log or place on
INPUT. Store this as a secret. Do not send it on the input.
Required. A secret.

Form id
Default form id for form.get / submission.list when INPUT omits formId. The input value
overrides this when both are set.
Optional. A number.

Timeout (seconds)
Per-request HTTP timeout. Positive number; 0 or less becomes 25. Keep below the engine invoke
budget.
Optional. A number.
Default: 25.

Webhook Key
Identifies the incoming address for this node so an outside service can deliver events here. Use
it with a listen or trigger operation. Do not send this value on the input.
Optional. A webhook binding.
Shown when the operation is trigger.listen.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
