Tally

What this node is for

Official Tally REST at this node. Auth: Bearer api_key. Webhook.create registers FORM_RESPONSE (and other eventTypes) to the StudioQuack an inbound event URL. Submissions are respondent PII. Customer owns the workspace. Rate limit 100/min. Api_key is never logged or returned. Inbound webhooks: selecting the :listen operation (trigger.listen) via webhook_key (the webhook key) blocks the canvas INPUT port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://api.tally.so. The node sends the api_key setting as a bearer token in the Authorization header.

Tally documents a bearer API key on api.tally.so. Submission lists are paged. The vendor documents a limit of 100 requests a minute.

Operations

form.list

Sends GET to /forms. Query fields: page, limit.

form.get

Sends GET to /forms/{form_id}. Required input: form_id.

submission.list

Sends GET to /forms/{form_id}/submissions. Required input: form_id. Query fields: page, limit, filter, startDate, endDate, afterId.

submission.get

Sends GET to /forms/{form_id}/submissions/{submission_id}. Required input: form_id, submission_id.

webhook.create

Sends POST to /webhooks. Required input: form_id, url, eventTypes. Body fields: form_id, url, signingSecret, httpHeaders, eventTypes, externalSubscriber.

trigger.listen

This operation does not send an HTTP request. An inbound message starts the workflow, and the input port is not used for that call.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets (api_key) here. Example: {"operation":"form.list"}.

operation
Overrides config operation when non-blank. trigger.listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port).
Optional.
Allowed values: form.list, form.get, submission.list, submission.get, webhook.create, or trigger.listen.

form_id
Form id for form.get, submission., and as path {form_id}. webhook.create uses formId.
Optional.
Allowed values: text.

submission_id
Submission id. Required for submission.get.
Optional.
Allowed values: text.

page
List page (default 1).
Optional.
Default: 0.
Allowed values: a number.

limit
Page size (submissions default 50, max 500).
Optional.
Default: 0.
Allowed values: a number.

filter
submission.list status: all or completed or partial.
Optional.
Allowed values: text.

startDate
submission.list ISO 8601 on-or-after.
Optional.
Allowed values: text.

endDate
submission.list ISO 8601 on-or-before.
Optional.
Allowed values: text.

afterId
submission.list cursor after a submission id.
Optional.
Allowed values: text.

url
webhook.create destination. StudioQuack message-event an inbound event URL.
Optional.
Allowed values: text.

eventTypes
webhook.create event types. Example: ["FORM_RESPONSE"].
Optional.
Allowed values: a list.

signingSecret
Optional webhook signing secret. Prefer config/secrets; do not log.
Optional.
Allowed values: text.

httpHeaders
Optional webhook HTTP headers [{name, value}].
Optional.
Allowed values: a list.

externalSubscriber
Optional webhook external subscriber identifier.
Optional.
Allowed values: text.

Output port: output

You receive one object on this port when the node finishes. Success: status=ok, http_status, data (provider JSON). Inbound webhook events (:listen) emit normalized event data on output. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
This is the status value.
Optional.
Allowed values: ok' on HTTP 2xx.

http_status
Upstream status code.
Optional.
Allowed values: a number.

data
Provider JSON. PII may be present. do not log bodies.
Optional.
Allowed values: an object.

Settings

Operation
Default operation when input.operation is blank. Selecting trigger.listen (:listen role) reveals webhook_key (the webhook key), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required.
Default: form.list.
Allowed values: form.list:Form List, form.get:Form Get, submission.list:Submission List, submission.get:Submission Get, webhook.create:Webhook Create, or trigger.listen:Listen (Incoming):listen.

API key
Tally API key (StudioQuack secret). Sent as Authorization: Bearer. Version is pinned on the key (optional tally-version header is not set by this node). Never log or place on INPUT. Keys:.
Required.
Allowed values: a secret. Do not put this value on the input port.

Timeout (seconds)
Per-request HTTP timeout. Positive number; =0 uses api_spec default. Keep below the daemon invoke budget.
Optional.
Default: 25.
Allowed values: a number.

Webhook Key
Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional.
Allowed values: a webhook key for this environment.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
