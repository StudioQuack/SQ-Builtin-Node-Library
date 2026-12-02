Stability AI

What this node is for

Official Stability REST v2beta Stable Image (generate / upscale / edit / control) at this node. Auth is StudioQuack secret api_key as Authorization Bearer. Image payloads use type file (platform ref-id). Terms: Never log api_key. Prompt and images leave the host.

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://api.stability.ai. The node sends the api_key setting as a bearer token in the Authorization header.

Stability documents bearer authentication and a multipart body for Stable Image. HTTP 401 means the key was rejected. HTTP 429 means you passed the rate limit.

Operations

generate

Sends POST to /v2beta/stable-image/generate/{engine}. Required input: prompt. Body fields: prompt, aspect_ratio, negative_prompt, seed, style_preset, output_format, image. Body format: multipart.

upscale

Sends POST to /v2beta/stable-image/upscale/{upscale_mode}. Required input: image, prompt. Body fields: image, prompt, negative_prompt, seed, output_format, creativity. Body format: multipart.

edit

Sends POST to /v2beta/stable-image/edit/{edit_mode}. Required input: image. Body fields: image, mask, prompt, search_prompt, select_prompt, negative_prompt, seed, output_format, left, right, up, down. Body format: multipart.

control

Sends POST to /v2beta/stable-image/control/{control_mode}. Required input: image, prompt. Body fields: image, prompt, negative_prompt, seed, output_format, control_strength, style_strength, style_image. Body format: multipart.

get_result

Sends GET to /v2beta/results/{id}. Required input: id.

Input port: input

This port is required. Send one object. Per-operation fields. generate requires prompt. upscale/control require image (type file) + prompt. edit requires image (type file). get_result requires id from an async job. Do not put api_key here. Example: {"prompt":"lighthouse on a cliff","aspect_ratio":"1:1"}.

operation
Which official call to run. get_result needs id only (no prompt). Blank uses config operation or infers get_result when only id is set.
Optional.
Allowed values: generate, upscale, edit, control, or get_result.

prompt
Text prompt. generate/upscale/control: required (1, 10000 chars). edit: required for inpaint/search-and-replace; omit for remove-background.
Optional.
Allowed values: text.

image
Platform file ref-id for upscale/edit/control (and optional image-to-image generate). jpeg/png/webp. Never inline bytes.
Optional.
Allowed values: a file.

mask
Platform file ref-id mask for inpaint/erase. White = edit region. Never inline bytes.
Optional.
Allowed values: a file.

id
Generation id for get_result (GET /v2beta/results/{id}). HTTP 202 = still running.
Optional.
Allowed values: text.

aspect_ratio
Request-body parameter aspect_ratio for operation: generate.
Optional.
Allowed values: text.

negative_prompt
Request-body parameter negative_prompt for operations: generate, upscale, edit, control.
Optional.
Allowed values: text.

seed
Seed integer for generate / upscale / edit / control. 0 = random.
Optional.
Allowed values: a number.

style_preset
Request-body parameter style_preset for operation: generate.
Optional.
Allowed values: text.

output_format
Request-body parameter output_format for operations: generate, upscale, edit, control.
Optional.
Allowed values: text.

creativity
upscale creativity 0.1, 0.5 (conservative, creative).
Optional.
Allowed values: a number.

search_prompt
Request-body parameter search_prompt for operation: edit.
Optional.
Allowed values: text.

select_prompt
What to recolor for edit_mode search-and-recolor. Example: the red car.
Optional.
Allowed values: text.

left
edit outpaint pixels left.
Optional.
Allowed values: a number.

right
edit outpaint pixels right.
Optional.
Allowed values: a number.

up
edit outpaint pixels up.
Optional.
Allowed values: a number.

down
edit outpaint pixels down.
Optional.
Allowed values: a number.

control_strength
control control_strength 0, 1.
Optional.
Allowed values: a number.

style_strength
control style_strength 0, 1 for style-transfer mode.
Optional.
Allowed values: a number.

style_image
Reference style image (type file) for control_mode style-transfer.
Optional.
Allowed values: a file.

Output port: output

You receive one object on this port when the node finishes. Success: status=ok, http_status, data (provider JSON or binary metadata). HTTP 202 on get_result means in progress. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
This is the Status value.
Optional.
Allowed values: ok' on HTTP 2xx.

http_status
Upstream status code.
Optional.
Allowed values: a number.

data
Provider JSON when Accept is application/json; otherwise opaque body. Prefer JSON so this node can parse.
Optional.
Allowed values: an object.

Settings

Operation
Official Stable Image verb. Default generate = POST /v2beta/stable-image/generate/{engine}.
Required.
Default: generate.
Allowed values: generate, upscale, edit, control, or get_result.

API Key
Stability platform API key. Sent as Authorization: Bearer. StudioQuack secret binding only. Never logged. Empty becomes error 'api_key is required'.
Required.
Allowed values: a secret. Do not put this value on the input port.

Generate engine
Path {engine} for operation=generate. Default core (Stable Image Core). Verify live list on platform.stability.ai.
Optional.
Default: core.
Allowed values: core, ultra, or sd3.

Upscale mode
Path {upscale_mode} for operation=upscale. creative is async. poll get_result with the returned id.
Optional.
Default: conservative.
Allowed values: conservative, creative, or fast.

Edit mode
Path {edit_mode} for operation=edit.
Optional.
Default: inpaint.
Allowed values: inpaint, outpaint, erase, search-and-replace, search-and-recolor, remove-background, or replace-background-and-relight.

Select Prompt
What to recolor for edit search-and-recolor. Example: the red car.
Optional.
Allowed values: text.

Control mode
Path {control_mode} for operation=control.
Optional.
Default: structure.
Allowed values: sketch, structure, style, or style-transfer.

Style Image
Reference style image for control style-transfer (platform file ref-id).
Optional.
Allowed values: a file.

Timeout (seconds)
HTTP timeout. Default 120. Floor 1. Creative upscale/edit can exceed 60s. use get_result instead of raising this unbounded.
Optional.
Default: 120.
Allowed values: a number.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
