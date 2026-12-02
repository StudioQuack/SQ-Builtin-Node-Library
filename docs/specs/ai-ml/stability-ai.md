STABILITY AI

What this node is for
Official Stability REST v2beta Stable Image (generate / upscale / edit / control) at
https://api.stability.ai. this node.

How it works
Auth is StudioQuack secret api_key as Authorization Bearer. Image payloads use type file
(platform ref-id). Docs: https://platform.stability.ai/docs/api-reference/. Terms:
https://stability.ai/terms-of-service. Never log api_key. Prompt and images leave the
host. The usual host is https://api.stability.ai. The api_key setting is sent in the
Authorization header as a bearer token. If timeout_seconds is empty, the call waits 120
seconds. Each operation does one call. The public Stability reference also covers audio
and 3D, and some of those calls return an id you poll. This node calls the stable-image
operations listed here.

generate
Sends POST https://api.stability.ai/v2beta/stable-image/generate/{engine}. This call
needs prompt.

upscale
Sends POST https://api.stability.ai/v2beta/stable-image/upscale/{upscale_mode}. This
call needs image, prompt.

edit
Sends POST https://api.stability.ai/v2beta/stable-image/edit/{edit_mode}. This call
needs image.

control
Sends POST https://api.stability.ai/v2beta/stable-image/control/{control_mode}. This
call needs image, prompt.

get_result
Sends GET https://api.stability.ai/v2beta/results/{id}. This call needs id.

Input port: input
This port is required. Per-operation fields. generate requires prompt. upscale/control
require image (type file) + prompt. edit requires image (type file). get_result requires
id from an async job. Do not put api_key here. Example: {"prompt":"lighthouse on a
cliff","aspect_ratio":"1:1"}.

operation
Which official call to run. EXACT: generate, upscale, edit, control, get_result.
get_result needs id only (no prompt). Blank uses config operation or infers get_result
when only id is set.
This field is optional. The default is generate.
Allowed values: generate, upscale, edit, control, or get_result.

prompt
Text prompt. generate/upscale/control: required (1 to 10000 chars). edit: required for
inpaint/search-and-replace; omit for remove-background.
This field is optional.
Allowed values: any text.

image
Platform file ref-id for upscale/edit/control (and optional image-to-image generate).
jpeg/png/webp. Never inline bytes.
This field is optional.
Allowed values: a file.

mask
Platform file ref-id mask for inpaint/erase. White = edit region. Never inline bytes.
This field is optional.
Allowed values: a file.

id
Generation id for get_result (GET /v2beta/results/{id}). HTTP 202 = still running.
This field is optional.
Allowed values: any text.

aspect_ratio
Request-body parameter aspect_ratio for operation: generate.
This field is optional.
Allowed values: any text.

negative_prompt
Request-body parameter negative_prompt for operations: generate, upscale, edit, control.
This field is optional.
Allowed values: any text.

seed
Seed integer for generate / upscale / edit / control. 0 = random.
This field is optional. The default is 0.
Allowed values: a number.

style_preset
Request-body parameter style_preset for operation: generate.
This field is optional.
Allowed values: any text.

output_format
Request-body parameter output_format for operations: generate, upscale, edit, control.
This field is optional.
Allowed values: any text.

creativity
upscale creativity 0.1 to 0.5 (conservative to creative).
This field is optional. The default is 0.
Allowed values: a number.

search_prompt
Request-body parameter search_prompt for operation: edit.
This field is optional.
Allowed values: any text.

select_prompt
What to recolor for edit_mode search-and-recolor. Example: the red car.
This field is optional.
Allowed values: any text.

left
edit outpaint pixels left.
This field is optional. The default is 0.
Allowed values: a number.

right
edit outpaint pixels right.
This field is optional. The default is 0.
Allowed values: a number.

up
edit outpaint pixels up.
This field is optional. The default is 0.
Allowed values: a number.

down
edit outpaint pixels down.
This field is optional. The default is 0.
Allowed values: a number.

control_strength
control control_strength 0 to 1.
This field is optional. The default is 0.
Allowed values: a number.

style_strength
control style_strength 0 to 1 for style-transfer mode.
This field is optional. The default is 0.
Allowed values: a number.

style_image
Reference style image (type file) for control_mode style-transfer.
This field is optional.
Allowed values: a file.

Output port: output
This port is required. Success: status=ok, http_status, data (provider JSON or binary
metadata). HTTP 202 on get_result means in progress. Errors raise a BPMN error for the
error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_status,
REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx (including 202 in-progress for get_result).
This field is optional.
Allowed values: any text.

http_status
Upstream status code.
This field is optional. The default is 0.
Allowed values: a number.

data
Provider JSON when Accept is application/json; otherwise opaque body. Prefer JSON so
this node can parse.
This field is optional. The default is an empty object.
Allowed values: an object.

Settings

Operation
Official Stable Image verb. EXACT: generate, upscale, edit, control, get_result. Default
generate = POST /v2beta/stable-image/generate/{engine}.
This setting is required. The default is generate.
Allowed values: generate, upscale, edit, control, or get_result.

API Key
Stored name: api_key. Stability platform API key. Sent as Authorization: Bearer.
StudioQuack secret binding only. Never logged. Empty → error 'api_key is required'.
This setting is required.
Allowed values: a secret value.

Generate engine
Stored name: engine. Path {engine} for operation=generate. EXACT: core, ultra, sd3.
Default core (Stable Image Core). Verify live list on platform.stability.ai.
This setting is optional. The default is core.
Allowed values: core, ultra, or sd3.

Upscale mode
Stored name: upscale_mode. Path {upscale_mode} for operation=upscale. EXACT:
conservative, creative, fast. creative is async, poll get_result with the returned id.
This setting is optional. The default is conservative.
Allowed values: conservative, creative, or fast.

Edit mode
Stored name: edit_mode. Path {edit_mode} for operation=edit. EXACT: inpaint, outpaint,
erase, search-and-replace, search-and-recolor, remove-background,
replace-background-and-relight.
This setting is optional. The default is inpaint.
Allowed values: inpaint, outpaint, erase, search-and-replace, search-and-recolor,
remove-background, or replace-background-and-relight.

Select Prompt
Stored name: select_prompt. What to recolor for edit search-and-recolor. Example: the
red car.
This setting is optional.
Allowed values: any text.

Control mode
Stored name: control_mode. Path {control_mode} for operation=control. EXACT: sketch,
structure, style, style-transfer.
This setting is optional. The default is structure.
Allowed values: sketch, structure, style, or style-transfer.

Style Image
Stored name: style_image. Reference style image for control style-transfer (platform
file ref-id).
This setting is optional.
Allowed values: a file.

Timeout (seconds)
Stored name: timeout_seconds. HTTP timeout. Default 120. Floor 1. Creative upscale/edit
can exceed 60s, use get_result instead of raising this unbounded.
This setting is optional. The default is 120.
Allowed values: a number.

When the call fails
When the call fails, read the output and the run error. A success includes status. The
vendor body is in data when the call succeeds. Check every required setting, every
required input field, the host, and the credential. A rate limit or an HTTP error from
the vendor stops the call. The error text should not contain the secret.
