Pika

What this node is for

Official Pika customer API at https://api.dev.pika.art. generate_video submits POST /v1/media/{vendor}/{model}/{function} and returns a job id. Poll get_job then get_content.

How it works

The node calls https://api.dev.pika.art. The secret is sent in the X-API-Key header and stays on the node. The header value has no extra prefix. Do not put it on the input. The default wait is 60 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. generate_video sends POST /v1/media/{vendor}/{model}/{function}. Required fields: vendor, model, function. Body fields: prompt, negative_prompt, aspect_ratio, resolution, duration, seed, image, video. get_job sends GET /v1/media/jobs/{request_id}. Required fields: request_id. get_content sends GET /v1/media/jobs/{request_id}/content. Required fields: request_id.

Input port: input

This port is required. generate_video: vendor, model, function (path) plus JSON body from the catalog input_schema (prompt, image URL, etc.). get_job / get_content: request_id. Do not put api_key here. Example: {"vendor":"pika","model":"pika-2.5","function":"text-to-video","prompt":"a golden retriever running"}.

prompt

Text prompt when the selected catalog operation requires it. Confirm required fields via GET /catalog/apis/{api_id}?expand=inputs.
Text. Optional. Used by generate_video.

image

Platform file ref-id for image-to-video ops. Prefer upload via POST /v1/media/uploads then pass the hosted url string. Never inline bytes over the size cap (20MB image).
File. Optional. Used by generate_video.

video

Platform file ref-id for video-to-video ops. Max 50MB via Pika uploads. Type file.
File. Optional. Used by generate_video.

request_id

Job id from generate_video for get_job / get_content. Poll until status completed or failed. Do not call get_content before completed.
Text. Optional. Required for get_job, get_content.

negative_prompt

Request-body parameter negative_prompt for operation: generate_video.
Text. Optional. Used by generate_video.

aspect_ratio

Request-body parameter aspect_ratio for operation: generate_video.
Text. Optional. Used by generate_video.

resolution

Request-body parameter resolution for operation: generate_video.
Text. Optional. Used by generate_video.

duration

Request-body parameter duration for operation: generate_video.
Text. Optional. Used by generate_video.

seed

Request-body parameter seed for operation: generate_video.
Text. Optional. Used by generate_video.

Output port: output

This port is required. Success: status=ok, http_status, data (job id/status or {url}). Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted.

status

Exact 'ok' on HTTP 2xx (job may still be queued).
Text. Optional.

http_status

Upstream status code.
Number. Optional. Default: 0.

data

Provider JSON (id, status, or content url).
Object. Optional.

Settings

Operation

EXACT: generate_video, get_job, get_content. Default generate_video = POST /v1/media/{vendor}/{model}/{function}.
Stored as operation. Required. Choice. Default: generate_video. Allowed values: generate_video, get_job, get_content.

API Key

Pika API key (PIKA_API_KEY). Sent as X-API-Key. StudioQuack secret. Never logged. Dashboard: https://dev.pika.art
Stored as api_key. Required. Secret.

Vendor

Path {vendor}. Default pika for first-party models. Live ids from GET /catalog/apis (also hosts other vendors on this same API).
Stored as vendor. Optional. Text. Default: pika.

Model

Path {model}. Default pika-2.5. Confirm the triple vendor/model/function is active in the catalog before paying.
Stored as model. Optional. Text. Default: pika-2.5.

Function

Path {function}. Default text-to-video. Other first-party examples: image-to-video, video-to-video.
Stored as function. Optional. Text. Default: text-to-video.

Timeout (seconds)

Per-HTTP-call timeout. Default 60. Floor 1. Poll get_job separately; do not wait for the video in generate_video.
Stored as timeout_seconds. Optional. Number. Default: 60.

When the call fails

Success: status=ok, http_status, data (job id/status or {url}). Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
