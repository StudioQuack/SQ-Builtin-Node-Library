IDEOGRAM

What this node is for
Official Ideogram Image API (v4 generate, async poll, remix, upscale) at
https://api.ideogram.ai. this node.

How it works
Auth is StudioQuack secret api_key as header Api-Key. Image payloads use type file.
Docs: https://developer.ideogram.ai/api-reference/api-reference. Ephemeral result URLs
expire, download if you need to keep them. Never log api_key. The usual host is
https://api.ideogram.ai. The api_key setting is sent in the Api-Key header. If
timeout_seconds is empty, the call waits 120 seconds. Each operation does one call. The
public Ideogram docs mark POST /v1/ideogram-v4/generate as a legacy path and prefer a v2
generate path. This node still calls the v1 path, because that is what the product
accepts.

generate
Sends POST https://api.ideogram.ai/v1/ideogram-v4/generate. This call has no required
input fields of its own.

generate_async
Sends POST https://api.ideogram.ai/v1/ideogram-v4/async/generate. This call has no
required input fields of its own.

get_task
Sends GET https://api.ideogram.ai/v1/generations/{generation_id}. This call needs
generation_id.

remix
Sends POST https://api.ideogram.ai/v1/ideogram-v4/remix. This call needs image, prompt.

upscale
Sends POST https://api.ideogram.ai/upscale. This call needs image, image_request.

Input port: input
This port is required. generate: prompt or json_prompt (mutually exclusive).
generate_async returns generation_id, poll get_task. remix requires image (type file) +
prompt. upscale requires image (type file) + image_request. Do not put api_key here.
Example: {"prompt":"a bold poster"}.

operation
EXACT: generate, generate_async, get_task, remix, upscale. Blank: infer from
generation_id / image+prompt, else config.
This field is optional. The default is generate.
Allowed values: any text.

prompt
Natural-language prompt for generate / generate_async / remix (Ideogram v2 field).
Mutually exclusive with json_prompt on generate. Example: a bold poster.
This field is optional.
Allowed values: any text.

image
Platform file ref-id for remix or upscale (JPEG/WebP/PNG, max 25MB). Never inline bytes.
This field is optional.
Allowed values: a file.

generation_id
URL-safe id from generate_async for get_task. Status: pending, completed, failed.
This field is optional.
Allowed values: any text.

json_prompt
Request-body parameter json_prompt for operations: generate, generate_async.
This field is optional.
Allowed values: any text.

resolution
Request-body parameter resolution for operations: generate, generate_async, remix.
This field is optional.
Allowed values: any text.

rendering_speed
Request-body parameter rendering_speed for operations: generate, generate_async, remix.
This field is optional.
Allowed values: any text.

enable_copyright_detection
Request-body parameter enable_copyright_detection for operations: generate,
generate_async, remix.
This field is optional.
Allowed values: yes or no.

webhook_url
Query-string parameter webhook_url for operation: generate_async.
This field is optional.
Allowed values: any text.

image_weight
Request-body parameter image_weight for operation: remix.
This field is optional.
Allowed values: any text.

image_request
upscale: JSON string for multipart field image_request (e.g.
{"resemblance":50,"detail":90}). Required with image.
This field is optional.
Allowed values: any text.

Output port: output
This port is required. Success: status=ok, http_status, data (urls in data[] or
generation_id). is_image_safe=false means empty url. Errors raise a BPMN error for the
error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_status,
REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
This field is optional.
Allowed values: any text.

http_status
Upstream status code.
This field is optional. The default is 0.
Allowed values: a number.

data
Provider JSON (created, data[].url, generation_id, poll status).
This field is optional. The default is an empty object.
Allowed values: an object.

Settings

Operation
EXACT: generate, generate_async, get_task, remix, upscale. Default generate =
synchronous POST /v1/ideogram-v4/generate. Poll with get_task after generate_async.
This setting is required. The default is generate.
Allowed values: generate, generate_async, get_task, remix, or upscale.

API Key
Stored name: api_key. Ideogram developer API key. Sent as header Api-Key. StudioQuack
secret. Never logged. Setup: https://developer.ideogram.ai/ideogram-api/api-setup
This setting is required.
Allowed values: a secret value.

Timeout (seconds)
Stored name: timeout_seconds. HTTP timeout. Default 120. Floor 1. Use generate_async +
get_task instead of raising this for long jobs.
This setting is optional. The default is 120.
Allowed values: a number.

When the call fails
When the call fails, read the output and the run error. A success includes status. The
vendor body is in data when the call succeeds. Check every required setting, every
required input field, the host, and the credential. A rate limit or an HTTP error from
the vendor stops the call. The error text should not contain the secret.
