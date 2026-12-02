Replicate

What this node is for

Official Replicate HTTP API v1 prediction runner (INPUT input becomes OUTPUT output). Not an Agent chat model. Do not attach to the AI Agent model FUNCTION port. Operation selects run (POST /v1/models/{owner}/{name}/predictions), predict (POST /v1/predictions), get_prediction, cancel, or list_models. Auth is StudioQuack secret api_token (r8_…) sent as Authorization Bearer. Terms: Never log api_token.

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://api.replicate.com. The node sends the api_token setting as a bearer token in the Authorization header.

Replicate documents a bearer token and a prediction body with the model version and an input object. The first response often returns before the model finishes. Read the prediction again to get the output.

Operations

run

Sends POST to /v1/models/{owner}/{name}/predictions. Required input: owner, name, input. Body fields: input, webhook, webhook_events_filter.

predict

Sends POST to /v1/predictions. Required input: version, input. Body fields: version, input, webhook, webhook_events_filter, stream.

get_prediction

Sends GET to /v1/predictions/{prediction_id}. Required input: prediction_id.

cancel

Sends POST to /v1/predictions/{prediction_id}/cancel. Required input: prediction_id. Body fields: _omit.

list_models

Sends GET to /v1/models. Query fields: cursor, sort_by, sort_direction.

Input port: input

This port is required. Send one object. Per-operation fields. run needs owner, name, and nested input object. predict needs version (official owner/name or community version id) and nested input. get_prediction/cancel need prediction_id. list_models accepts cursor. Do not put api_token here.

owner
Model owner for operation=run (official path /v1/models/{owner}/{name}/predictions). Example: stability-ai.
Optional.
Allowed values: text.

name
Model name for operation=run. Example: sdxl.
Optional.
Allowed values: text.

version
64-hex version id (or owner/name:hex) for operation=predict (POST /v1/predictions). Required by that path.
Optional.
Allowed values: text.

input
Model-specific prediction payload (the version openapi_schema). Nested object named input, not the port name. Example: {"prompt":"a red cube"}.
Optional.
Allowed values: an object.

stream
predict. true requests SSE streaming when the model supports it.
Optional.
Allowed values: true or false.

prediction_id
Prediction id from create (e.g. gm3qorzd…) for get_prediction and cancel.
Optional.
Allowed values: text.

cursor
Pagination cursor for list_models (from previous next URL).
Optional.
Allowed values: text.

webhook
Request-body parameter webhook for operations: run, predict.
Optional.
Allowed values: text.

webhook_events_filter
Request-body parameter webhook_events_filter for operations: run, predict.
Optional.
Allowed values: text.

_omit
Request-body parameter _omit for operation: cancel.
Optional.
Allowed values: text.

sort_by
Query-string parameter sort_by for operation: list_models.
Optional.
Allowed values: text.

sort_direction
Query-string parameter sort_direction for operation: list_models.
Optional.
Allowed values: text.

Output port: output

You receive one object on this port when the node finishes. Prediction or model-list JSON. Success: {status,http_status,data}. Secrets redacted. this node does not poll. run returns the create response (often starting). Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
ok on HTTP 2xx. Absent on failure. Prediction object also has its own status: starting or processing or succeeded or failed or canceled or aborted.
Optional.
Allowed values: text.

http_status
Upstream HTTP status.
Optional.
Allowed values: a number.

data
Parsed Replicate JSON (prediction object or paginated models list).
Optional.
Allowed values: an object.

Settings

Operation
Official Replicate verb. Default run = POST /v1/models/{owner}/{name}/predictions. predict = POST /v1/predictions (community version id).
Required.
Default: run.
Allowed values: run, predict, get_prediction, cancel, or list_models.

API Token
Replicate API token (starts with r8_). Sent as Authorization: Bearer. StudioQuack secret binding only. Never logged. Empty becomes error 'api_token is required'.
Required.
Allowed values: a secret. Do not put this value on the input port.

Version
Community version id, {owner}/{name}:{version_id}, or official {owner}/{name} (POST /v1/predictions accepts all three since 2025-08-05). Also send on INPUT so this node includes it in the JSON body.
Optional.
Allowed values: text.

Timeout (seconds)
Single HTTP call timeout (create/get/cancel). Default 60. Floor 1. this node does not poll after Prefer wait.
Optional.
Default: 60.
Allowed values: a number.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
