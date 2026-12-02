TALLY

What this node is for

This node is for Tally. Tally REST, forms, submissions, webhooks.
Official Tally REST at https://api.tally.so.
Auth: Bearer api_key.
webhook.create registers FORM_RESPONSE (and other eventTypes) to the StudioQuack ingress URL.
Submissions are respondent PII.
Customer owns the workspace.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting api_key is sent on the Authorization header as Bearer, then the token.
The base address is https://api.tally.so.
Choosing trigger.listen waits for an incoming webhook and does not use the input port.

Operations

form.list
GET https://api.tally.so/forms
Required fields: none.
Query fields: page, limit.

form.get
GET https://api.tally.so/forms/{form_id}
Required fields: form_id.

submission.list
GET https://api.tally.so/forms/{form_id}/submissions
Required fields: form_id.
Query fields: page, limit, filter, startDate, endDate, afterId.

submission.get
GET https://api.tally.so/forms/{form_id}/submissions/{submission_id}
Required fields: form_id, submission_id.

webhook.create
POST https://api.tally.so/webhooks
Required fields: form_id, url, eventTypes.
Body fields: form_id, url, signingSecret, httpHeaders, eventTypes, externalSubscriber.
form_id is sent as formId.

trigger.listen
This operation waits for an incoming webhook. It does not call the vendor when the workflow reaches the node.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.

operation
Optional. Text. Overrides config operation when non-blank.
Allowed values: form.list (Form List), form.get (Form Get), submission.list (Submission List), submission.get (Submission Get), webhook.create (Webhook Create), or trigger.listen (Listen (Incoming)).

form_id
Optional. Text. Form id for form.get, submission operations, and as path {form_id}. webhook.create uses formId.
Allowed values: text. Leave it empty to omit it.
Required when the operation is form.get, submission.list, submission.get, or webhook.create.

submission_id
Optional. Text. Submission id. Required for submission.get.
Allowed values: text. Leave it empty to omit it.
Required when the operation is submission.get.

page
Optional. A number. List page (default 1).
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on form.list as query, submission.list as query.

limit
Optional. A number. Page size (submissions default 50, max 500).
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on form.list as query, submission.list as query.

filter
Optional. Text. submission.list status: all or completed or partial.
Allowed values: text. Leave it empty to omit it.
Also sent on submission.list as query.

startDate
Optional. Text. submission.list ISO 8601 on-or-after.
Allowed values: text. Leave it empty to omit it.
Also sent on submission.list as query.

endDate
Optional. Text. submission.list ISO 8601 on-or-before.
Allowed values: text. Leave it empty to omit it.
Also sent on submission.list as query.

afterId
Optional. Text. submission.list cursor after a submission id.
Allowed values: text. Leave it empty to omit it.
Also sent on submission.list as query.

url
Optional. Text. webhook.create destination, StudioQuack message-event ingress URL.
Allowed values: text. Leave it empty to omit it.
Required when the operation is webhook.create.

eventTypes
Optional. A list. webhook.create event types. Example: ["FORM_RESPONSE"].
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Required when the operation is webhook.create.

signingSecret
Optional. Text. Optional webhook signing secret. Prefer config/secrets; do not log.
Allowed values: text. Leave it empty to omit it.
Also sent on webhook.create as body.

httpHeaders
Optional. A list. Optional webhook HTTP headers [{name, value}].
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Also sent on webhook.create as body.

externalSubscriber
Optional. Text. Optional webhook external subscriber identifier.
Allowed values: text. Leave it empty to omit it.
Also sent on webhook.create as body.

Output port: output

This port is required. You receive one object when the call succeeds.
Success: status=ok, http_status, data (provider JSON).
Inbound webhook events (:listen) emit normalized event data on output.

status
Returned when the call succeeds. Text. The node passes this value through.
Allowed values: ok' on HTTP 2xx.

http_status
Returned when the call succeeds. A number. Upstream status code.
Allowed values: a number.

data
Returned when the call succeeds. An object. Provider JSON. PII may be present, do not log bodies.
Allowed values: an object.

Settings

Operation
Required. A choice. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values: form.list (Form List), form.get (Form Get), submission.list (Submission List), submission.get (Submission Get), webhook.create (Webhook Create), or trigger.listen (Listen (Incoming)).
Default: form.list.
Choosing trigger.listen waits for an incoming webhook and does not use the input port.

API key
Required. Secret text. Tally API key (StudioQuack secret). Sent as Authorization: Bearer. Never log or place on INPUT. Keys: https://tally.so/settings/api-keys.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Timeout (seconds)
Optional. A number. Stored name: timeout_seconds. Per-request HTTP timeout. Keep below the daemon invoke budget.
Allowed values: a number.
Default: 25.

Webhook Key
Optional. A webhook key. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values: a webhook key from this environment.
Default: empty.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
