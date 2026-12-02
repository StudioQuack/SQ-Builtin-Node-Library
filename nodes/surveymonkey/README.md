SurveyMonkey

What this node is for

Official SurveyMonkey REST API v3 at this node. Customer supplies OAuth access_token as Bearer. Responses are respondent PII. Customer owns the account. Access_token is never logged or returned. Inbound webhooks: selecting the :listen operation (trigger.listen) via webhook_key (the webhook key) blocks the canvas INPUT port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://api.surveymonkey.com/v3. The node sends the access_token setting as a bearer token in the Authorization header.

SurveyMonkey documents a bearer access token on /v3. Responses contain respondent data, so keep the result limited to what you need.

Operations

survey.list

Sends GET to /surveys. Query fields: page, per_page, include.

survey.get

Sends GET to /surveys/{survey_id}. Required input: survey_id. Query fields: include.

response.get

Sends GET to /surveys/{survey_id}/responses/{response_id}. Required input: survey_id, response_id.

response.list

Sends GET to /surveys/{survey_id}/responses/bulk. Required input: survey_id. Query fields: page, per_page, start_created_at, end_created_at, status.

collector.list

Sends GET to /surveys/{survey_id}/collectors. Required input: survey_id. Query fields: page, per_page.

trigger.listen

This operation does not send an HTTP request. An inbound message starts the workflow, and the input port is not used for that call.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets (access_token) here. Example: {"operation":"survey.list"}.

operation
Overrides config operation when non-blank. trigger.listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port).
Optional.
Allowed values: survey.list, survey.get, response.get, response.list, collector.list, or trigger.listen.

survey_id
Survey id (positive integer, ^[from 1 to 9][from 0 to 9]$, no leading zeros). Required for survey.get, response., collector.list.
Optional.
Allowed values: text.

response_id
Response id. Required for response.get.
Optional.
Allowed values: text.

page
List page number.
Optional.
Allowed values: a number.

per_page
List page size.
Optional.
Allowed values: a number.

include
survey.list/get include query (comma-separated resources).
Optional.
Allowed values: text.

start_created_at
response.list created-after filter (ISO-8601).
Optional.
Allowed values: text.

end_created_at
response.list created-before filter (ISO-8601).
Optional.
Allowed values: text.

status
response.list status filter.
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
Default: survey.list.
Allowed values: survey.list:Survey List, survey.get:Survey Get, response.get:Response Get, response.list:Response List, collector.list:Collector List, or trigger.listen:Listen (Incoming):listen.

Access token
OAuth access token (StudioQuack secret). Sent as Authorization: Bearer. Scopes surveys_read, collectors_read, responses_read / responses_read_detail, webhooks_write as needed. Never log or place on INPUT.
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
