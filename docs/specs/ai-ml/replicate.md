REPLICATE

What this node is for
Official Replicate HTTP API v1 prediction runner (INPUT input → OUTPUT output). Not an
Agent chat model, do not attach to the AI Agent model FUNCTION port.

How it works
operation selects run (POST /v1/models/{owner}/{name}/predictions), predict (POST
/v1/predictions), get_prediction, cancel, or list_models. Auth is StudioQuack secret
api_token (r8_…) sent as Authorization Bearer. Docs:
https://replicate.com/docs/reference/http. Terms: https://replicate.com/terms. Never log
api_token. The usual host is https://api.replicate.com. The api_token setting is sent in
the Authorization header as a bearer token. If timeout_seconds is empty, the call waits
60 seconds. Each operation does one call. The public Replicate HTTP reference creates a
prediction and lets you poll it. This node runs, predicts, reads, cancels, and lists
models with a bearer token at https://api.replicate.com.

run
Sends POST https://api.replicate.com/v1/models/{owner}/{name}/predictions. This call
needs owner, name, input.

predict
Sends POST https://api.replicate.com/v1/predictions. This call needs version, input.

get_prediction
Sends GET https://api.replicate.com/v1/predictions/{prediction_id}. This call needs
prediction_id.

cancel
Sends POST https://api.replicate.com/v1/predictions/{prediction_id}/cancel. This call
needs prediction_id.

list_models
Sends GET https://api.replicate.com/v1/models. This call has no required input fields of
its own.

Input port: input
This port is required. Per-operation fields. run needs owner, name, and nested input
object. predict needs version (official owner/name or community version id) and nested
input. get_prediction/cancel need prediction_id. list_models accepts cursor. Do not put
api_token here.

owner
Model owner for operation=run (official path /v1/models/{owner}/{name}/predictions).
Example: stability-ai.
This field is optional.
Allowed values: any text.

name
Model name for operation=run. Example: sdxl.
This field is optional.
Allowed values: any text.

version
64-hex version id (or owner/name:hex) for operation=predict (POST /v1/predictions).
Required by that path.
This field is optional.
Allowed values: any text.

input
Model-specific prediction payload (the version openapi_schema). Nested object named
input, not the port name. Example: {"prompt":"a red cube"}.
This field is optional. The default is an empty object.
Allowed values: an object.

stream
predict. true requests SSE streaming when the model supports it.
This field is optional. The default is false.
Allowed values: yes or no.

prediction_id
Prediction id from create (e.g. gm3qorzd…) for get_prediction and cancel.
This field is optional.
Allowed values: any text.

cursor
Pagination cursor for list_models (from previous next URL).
This field is optional.
Allowed values: any text.

webhook
Request-body parameter webhook for operations: run, predict.
This field is optional.
Allowed values: any text.

webhook_events_filter
Request-body parameter webhook_events_filter for operations: run, predict.
This field is optional.
Allowed values: any text.

_omit
Request-body parameter _omit for operation: cancel.
This field is optional.
Allowed values: any text.

sort_by
Query-string parameter sort_by for operation: list_models.
This field is optional.
Allowed values: any text.

sort_direction
Query-string parameter sort_direction for operation: list_models.
This field is optional.
Allowed values: any text.

Output port: output
This port is required. Prediction or model-list JSON. Success:
{status,http_status,data}. Secrets redacted. this node does not poll, run returns the
create response (often starting). Errors raise a BPMN error for the error boundary event
(INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_status, REQUEST_FAILED); secrets are
redacted.

status
ok on HTTP 2xx. Absent on failure. Prediction object also has its own status: starting,
processing, succeeded, failed, canceled, aborted.
This field is optional.
Allowed values: any text.

http_status
Upstream HTTP status.
This field is optional. The default is 0.
Allowed values: a number.

data
Parsed Replicate JSON (prediction object or paginated models list).
This field is optional. The default is an empty object.
Allowed values: an object.

Settings

Operation
Official Replicate verb. EXACT values: run, predict, get_prediction, cancel,
list_models. Default run = POST /v1/models/{owner}/{name}/predictions. predict = POST
/v1/predictions (community version id).
This setting is required. The default is run.
Allowed values: run, predict, get_prediction, cancel, or list_models.

API Token
Stored name: api_token. Replicate API token (starts with r8_). Sent as Authorization:
Bearer. StudioQuack secret binding only. Never logged. Empty → error 'api_token is
required'.
This setting is required.
Allowed values: a secret value.

Version
Community version id, {owner}/{name}:{version_id}, or official {owner}/{name} (POST
/v1/predictions accepts all three since 2025-08-05). Also send on INPUT so this node
includes it in the JSON body.
https://replicate.com/docs/reference/httppredictions.create
This setting is optional.
Allowed values: any text.

Timeout (seconds)
Stored name: timeout_seconds. Single HTTP call timeout (create/get/cancel). Default 60.
Floor 1. this node does not poll after Prefer wait.
This setting is optional. The default is 60.
Allowed values: a number.

When the call fails
When the call fails, read the output and the run error. A success includes status. The
vendor body is in data when the call succeeds. Check every required setting, every
required input field, the host, and the credential. A rate limit or an HTTP error from
the vendor stops the call. The error text should not contain the secret.
