RECRAFT

What this node is for
Official Recraft image/vector REST at https://external.api.recraft.ai. generate is
synchronous (POST /v1/images/generations).

How it works
vectorize converts raster to SVG. style creates a reusable style id. this node. Auth is
StudioQuack secret api_key as Authorization Bearer. Image payloads use type file. Docs:
https://www.recraft.ai/docs/api-reference/endpoints. Terms:
https://www.recraft.ai/terms. Never log api_key. No official get-task poll path as of
2026-08-20. The usual host is https://external.api.recraft.ai. The api_key setting is
sent in the Authorization header as a bearer token. If timeout_seconds is empty, the
call waits 120 seconds. Each operation does one call. The public Recraft endpoint list
covers image generation. This node calls generate, vectorize, and style at
https://external.api.recraft.ai with a bearer token.

generate
Sends POST https://external.api.recraft.ai/v1/images/generations. This call needs
prompt.

vectorize
Sends POST https://external.api.recraft.ai/v1/images/vectorize. This call has no
required input fields of its own.

style
Sends POST https://external.api.recraft.ai/v1/styles. This call has no required input
fields of its own.

Input port: input
This port is required. generate requires prompt. vectorize: file (type file) or
image_url. style: image_urls and/or file1 (type file) plus style. Do not put api_key
here. Example: {"prompt":"two race cars on a track","model":"recraftv4_1"}.

prompt
Required for generate. Max length depends on model (see Recraft appendix).
This field is optional.
Allowed values: any text.

file
Platform file ref-id for vectorize (PNG/JPG/WEBP, max 10MB, max 16MP). Never inline
bytes. JSON path also accepts image_url.
This field is optional.
Allowed values: a file.

image_url
HTTPS or data URL for vectorize when not sending file. Recraft fetches this URL.
This field is optional.
Allowed values: any text.

style_id
UUID from operation=style to reuse as visual reference on generate.
This field is optional.
Allowed values: any text.

n
Request-body parameter n for operation: generate.
This field is optional.
Allowed values: any text.

style
Request-body parameter style for operations: generate, style.
This field is optional.
Allowed values: any text.

size
Request-body parameter size for operation: generate.
This field is optional.
Allowed values: any text.

negative_prompt
Request-body parameter negative_prompt for operation: generate.
This field is optional.
Allowed values: any text.

random_seed
Request-body parameter random_seed for operation: generate.
This field is optional.
Allowed values: any text.

response_format
Request-body parameter response_format for operations: generate, vectorize.
This field is optional.
Allowed values: any text.

text_layout
Request-body parameter text_layout for operation: generate.
This field is optional.
Allowed values: any text.

controls
Request-body parameter controls for operation: generate.
This field is optional.
Allowed values: any text.

image_urls
Request-body parameter image_urls for operation: style.
This field is optional.
Allowed values: any text.

file1
Request-body parameter file1 for operation: style.
This field is optional.
Allowed values: any text.

Output port: output
This port is required. Success: status=ok, http_status, data (data[].url or image.url or
style id). Errors raise a BPMN error for the error boundary event (INVALID_INPUT,
AUTH_FAILED, RATE_LIMITED, HTTP_status, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
This field is optional.
Allowed values: any text.

http_status
Upstream status code.
This field is optional. The default is 0.
Allowed values: a number.

data
Provider JSON. generate: data[].url (or b64_json). vectorize: image.url. style: id.
This field is optional. The default is an empty object.
Allowed values: an object.

Settings

Operation
EXACT: generate, vectorize, style. Default generate = POST /v1/images/generations (sync;
no poll endpoint in official docs).
This setting is required. The default is generate.
Allowed values: generate, vectorize, or style.

API Key
Stored name: api_key. Recraft API token from https://app.recraft.ai/profile/api. Sent as
Authorization: Bearer. StudioQuack secret. Never logged.
This setting is required.
Allowed values: a secret value.

Model
Default generate model id. Official default recraftv4_1
(https://www.recraft.ai/docs/api-reference/endpoints). Current ids: recraftv4_1,
recraftv4_1_vector, recraftv4_1_pro, recraftv4_1_pro_vector, recraftv4_1_utility,
recraftv4_1_utility_vector, recraftv4_1_utility_pro, recraftv4_1_utility_pro_vector,
recraftv4, recraftv4_vector, recraftv4_pro, recraftv4_pro_vector, recraftv3,
recraftv3_vector, recraftv2, recraftv2_vector. Put model on INPUT to send it (handler
reads body from input).
This setting is optional. The default is recraftv4_1.
Allowed values: any text.

Timeout (seconds)
Stored name: timeout_seconds. HTTP timeout. Default 120. Floor 1.
This setting is optional. The default is 120.
Allowed values: a number.

When the call fails
When the call fails, read the output and the run error. A success includes status. The
vendor body is in data when the call succeeds. Check every required setting, every
required input field, the host, and the credential. A rate limit or an HTTP error from
the vendor stops the call. The error text should not contain the secret.
