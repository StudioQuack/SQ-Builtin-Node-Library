JOTFORM

What this node is for

This node lists forms, reads a form, and lists or deletes submissions. The listen operation receives a submission webhook. The API key is sent in the APIKEY header. You set the Jotform host. api_key sent as header APIKEY (never apiKey on the query string). Configure the webhook URL in Jotform (no POST /form/{id}/webhooks registration op).

How it works

The node calls https://{host}. The credential in settings is sent in the APIKEY header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port. Listen operations do not call the provider. An incoming webhook starts the workflow, and the event is on the output port.

form.list
Sends GET https://{host}/user/forms. No input field is required beyond the settings.

form.get
Sends GET https://{host}/form/{form_id}. You must send form_id.

submission.list
Sends GET https://{host}/form/{form_id}/submissions. You must send form_id.

submission.get
Sends GET https://{host}/submission/{submission_id}. You must send submission_id.

submission.delete
Sends DELETE https://{host}/submission/{submission_id}. You must send submission_id.

report.list
Sends GET https://{host}/form/{form_id}/reports. You must send form_id.

trigger.listen
Incoming webhook. The node does not call the provider. Set the webhook key and the provider secret in settings. The event arrives on the output port.

Input port: input

This port is required. Send one object. form_id / submission_id and list filters (offset, limit, filter, orderby). trigger.listen does not call HTTP, register the StudioQuack ingress URL in Jotform (HTTPS). Do not put api_key here. Example: {"operation":"form.get","form_id":"…"}.

operation
Overrides config. EXACT: form.list or form.get or submission.list or submission.get or submission.delete or report.list or trigger.listen. trigger.listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (hides the input port).
Optional. Text.
Allowed values: form.list (Form List), form.get (Form Get), submission.list (Submission List), submission.get (Submission Get), submission.delete (Submission Delete), report.list (Report List), or trigger.listen (Listen (Incoming)).

form_id
Form id for form.get, submission.list, report.list. Example: 241234567890123.
Optional. Text. Required when you run form.get, submission.list, or report.list.
Allowed values: Text this field accepts. Leave it empty to omit it.

submission_id
Submission id for submission.get / submission.delete.
Optional. Text. Required when you run submission.get or submission.delete.
Allowed values: Text this field accepts. Leave it empty to omit it.

offset
List offset for form.list / submission.list.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

limit
List limit for form.list / submission.list. Example: 20.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

filter
JSON filter for form.list / submission.list. Example: {"created_at:gt":"2026-01-01"}.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

orderby
Order field for form.list / submission.list. Example: created_at.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (Jotform content envelope). Inbound webhook events (:listen) emit normalized event data on output. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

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
Default operation when input.operation is blank. Selecting trigger.listen (:listen role) reveals webhook_key (the webhook key), hides the input port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required. Choice. Default is form.list.
Allowed values: form.list (Form List), form.get (Form Get), submission.list (Submission List), submission.get (Submission Get), submission.delete (Submission Delete), report.list (Report List), or trigger.listen (Listen (Incoming)).

API key
Stored as api_key. Jotform API key. Sent only as header APIKEY. Never query-string. Never log. Jotform API settings. Store this as a secret. Keep it off the input.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Host
Official Jotform API hostname. Substituted into baseUrl as https://{host}. US api.jotform.com; EU eu-api.jotform.com; HIPAA hipaa-api.jotform.com. Keys are region-bound.
Required. Choice. Default is api.jotform.com.
Allowed values: api.jotform.com, eu-api.jotform.com, or hipaa-api.jotform.com.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 then 25.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

Webhook Key
Stored as webhook_key. Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional. Webhook key.
Allowed values: The webhook key issued for this node.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
