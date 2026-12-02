IDEOGRAM

What this node is for

This node generates, remixes, or upscales an image with Ideogram, and it can start an async job and poll it. The key is sent in the Api-Key header. Official Ideogram Image API (v4 generate, async poll, remix, upscale) at https://api.ideogram.ai.

How it works

The node calls https://api.ideogram.ai. The credential in settings is sent in the Api-Key header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port.

generate
Sends POST https://api.ideogram.ai/v1/ideogram-v4/generate. No input field is required beyond the settings.

generate_async
Sends POST https://api.ideogram.ai/v1/ideogram-v4/async/generate. No input field is required beyond the settings.

get_task
Sends GET https://api.ideogram.ai/v1/generations/{generation_id}. You must send generation_id.

remix
Sends POST https://api.ideogram.ai/v1/ideogram-v4/remix. You must send image and prompt.

upscale
Sends POST https://api.ideogram.ai/upscale. You must send image and image_request.

Input port: input

This port is required. Send one object. generate: prompt or json_prompt (mutually exclusive). generate_async returns generation_id, poll get_task. remix requires image (type file) + prompt. upscale requires image (type file) + image_request. Do not put api_key here. Example: {"prompt":"a bold poster"}.

operation
EXACT: generate or generate_async or get_task or remix or upscale. Blank: infer from generation_id / image+prompt, else config.
Optional. Text.
Allowed values: generate, generate_async, get_task, remix, or upscale.

prompt
Natural-language prompt for generate / generate_async / remix (Ideogram v2 field). Mutually exclusive with json_prompt on generate. Example: a bold poster.
Optional. Text. Required when you run remix.
Allowed values: Text this field accepts. Leave it empty to omit it.

image
a stored file reference for remix or upscale (JPEG/WebP/PNG, max 25MB). Never inline bytes.
Optional. File reference. Required when you run remix or upscale.
Allowed values: A file reference the product already stores, not the raw file bytes. Leave it empty to omit it.

generation_id
URL-safe id from generate_async for get_task. Status: pending or completed or failed.
Optional. Text. Required when you run get_task.
Allowed values: Text this field accepts. Leave it empty to omit it.

json_prompt
The node sends it in the JSON body for generate or generate_async. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

resolution
The node sends it in the JSON body for generate, generate_async, or remix. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

rendering_speed
The node sends it in the JSON body for generate, generate_async, or remix. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

enable_copyright_detection
The node sends it in the JSON body for generate, generate_async, or remix. Leave it blank to omit it.
Optional. Yes or no.
Allowed values: Yes or no.

webhook_url
The node sends it in the query string for generate_async. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

image_weight
The node sends it in the JSON body for remix. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

image_request
upscale: JSON string for multipart field image_request (e.g. {"resemblance":50,"detail":90}). Required with image.
Optional. Text. Required when you run upscale.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (urls in data[] or generation_id). is_image_safe=false means empty url. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

http_status
Upstream status code.
Present when the result includes it. Number.
Allowed values: A number.

data
Provider JSON (created, data[].url, generation_id, poll status).
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Stored as operation. EXACT: generate or generate_async or get_task or remix or upscale. Default generate = synchronous POST /v1/ideogram-v4/generate. Poll with get_task after generate_async.
Required. Choice. Default is generate.
Allowed values: generate, generate_async, get_task, remix, or upscale.

API Key
Stored as api_key. Ideogram developer API key. Sent as header Api-Key. StudioQuack secret. Never logged. Setup: https://developer.ideogram.ai/ideogram-api/api-setup
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Timeout (seconds)
Stored as timeout_seconds. HTTP timeout. Default 120. Floor 1. Use generate_async + get_task instead of raising this for long jobs.
Optional. Number. Default is 120.
Allowed values: A number. Leave it empty to omit it.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
