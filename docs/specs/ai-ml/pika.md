PIKA

What this node is for
Official Pika customer API at https://api.dev.pika.art. generate_video submits POST
/v1/media/{vendor}/{model}/{function} and returns a job id.

How it works
Poll get_job then get_content. this node. Auth is StudioQuack secret api_key as header
X-API-Key. Image/video inputs use type file (or HTTPS URL after /v1/media/uploads).
Docs: https://pika.art/api · catalog GET https://api.dev.pika.art/catalog/apis. Terms:
https://dev.pika.art/terms-of-service. Never log api_key. Verify api_id in the live
catalog before submit. The usual host is https://api.dev.pika.art. The api_key setting
is sent in the X-API-Key header. If timeout_seconds is empty, the call waits 60 seconds.
Each operation does one call. The public Pika API accepts the key as X-API-Key or as
Authorization Bearer. This node sends X-API-Key and only the generate, get job, and get
content operations.

generate_video
Sends POST https://api.dev.pika.art/v1/media/{vendor}/{model}/{function}. This call
needs vendor, model, function.

get_job
Sends GET https://api.dev.pika.art/v1/media/jobs/{request_id}. This call needs
request_id.

get_content
Sends GET https://api.dev.pika.art/v1/media/jobs/{request_id}/content. This call needs
request_id.

Input port: input
This port is required. generate_video: vendor, model, function (path) plus JSON body
from the catalog input_schema (prompt, image URL, etc.). get_job / get_content:
request_id. Do not put api_key here. Example:
{"vendor":"pika","model":"pika-2.5","function":"text-to-video","prompt":"a golden
retriever running"}.

prompt
Text prompt when the selected catalog operation requires it. Confirm required fields via
GET /catalog/apis/{api_id}?expand=inputs.
This field is optional.
Allowed values: any text.

image
Platform file ref-id for image-to-video ops. Prefer upload via POST /v1/media/uploads
then pass the hosted url string. Never inline bytes over the size cap (20MB image).
This field is optional.
Allowed values: a file.

video
Platform file ref-id for video-to-video ops. Max 50MB via Pika uploads. Type file.
This field is optional.
Allowed values: a file.

request_id
Job id from generate_video for get_job / get_content. Poll until status completed or
failed. Do not call get_content before completed.
This field is optional.
Allowed values: any text.

negative_prompt
Request-body parameter negative_prompt for operation: generate_video.
This field is optional.
Allowed values: any text.

aspect_ratio
Request-body parameter aspect_ratio for operation: generate_video.
This field is optional.
Allowed values: any text.

resolution
Request-body parameter resolution for operation: generate_video.
This field is optional.
Allowed values: any text.

duration
Request-body parameter duration for operation: generate_video.
This field is optional.
Allowed values: any text.

seed
Request-body parameter seed for operation: generate_video.
This field is optional.
Allowed values: any text.

Output port: output
This port is required. Success: status=ok, http_status, data (job id/status or {url}).
Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED,
RATE_LIMITED, HTTP_status, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx (job may still be queued).
This field is optional.
Allowed values: any text.

http_status
Upstream status code.
This field is optional. The default is 0.
Allowed values: a number.

data
Provider JSON (id, status, or content url).
This field is optional. The default is an empty object.
Allowed values: an object.

Settings

Operation
EXACT: generate_video, get_job, get_content. Default generate_video = POST
/v1/media/{vendor}/{model}/{function}.
This setting is required. The default is generate_video.
Allowed values: generate_video, get_job, or get_content.

API Key
Stored name: api_key. Pika API key (PIKA_API_KEY). Sent as X-API-Key. StudioQuack
secret. Never logged. Dashboard: https://dev.pika.art
This setting is required.
Allowed values: a secret value.

Vendor
Path {vendor}. Default pika for first-party models. Live ids from GET /catalog/apis
(also hosts other vendors on this same API).
This setting is optional. The default is pika.
Allowed values: any text.

Model
Path {model}. Default pika-2.5. Confirm the triple vendor/model/function is active in
the catalog before paying.
This setting is optional. The default is pika-2.5.
Allowed values: any text.

Function
Path {function}. Default text-to-video. Other first-party examples: image-to-video,
video-to-video.
This setting is optional. The default is text-to-video.
Allowed values: any text.

Timeout (seconds)
Stored name: timeout_seconds. Per-HTTP-call timeout. Default 60. Floor 1. Poll get_job
separately; do not wait for the video in generate_video.
This setting is optional. The default is 60.
Allowed values: a number.

When the call fails
When the call fails, read the output and the run error. A success includes status. The
vendor body is in data when the call succeeds. Check every required setting, every
required input field, the host, and the credential. A rate limit or an HTTP error from
the vendor stops the call. The error text should not contain the secret.
