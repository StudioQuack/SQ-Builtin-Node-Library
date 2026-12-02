Recraft

What this node is for

Official Recraft image/vector REST at generate is synchronous (POST /v1/images/generations). Vectorize converts raster to SVG. Style creates a reusable style id. Auth is StudioQuack secret api_key as Authorization Bearer. Image payloads use type file. Terms: Never log api_key. No official get-task poll path as of 2026-08-20.

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://external.api.recraft.ai. The node sends the api_key setting as a bearer token in the Authorization header.

Recraft documents a bearer token. Generate image is POST /v1/images/generations. Vectorize converts a raster image to SVG.

Operations

generate

Sends POST to /v1/images/generations. Required input: prompt. Body fields: prompt, n, model, style, style_id, size, negative_prompt, random_seed, response_format, text_layout, controls.

vectorize

Sends POST to /v1/images/vectorize. Body fields: file, image_url, response_format. Body format: application/json.

style

Sends POST to /v1/styles. Body fields: style, image_urls, file1.

Input port: input

This port is required. Send one object. generate requires prompt. vectorize: file (type file) or image_url. style: image_urls and/or file1 (type file) plus style. Do not put api_key here. Example: {"prompt":"two race cars on a track","model":"recraftv4_1"}.

prompt
Required for generate. Max length depends on model (see Recraft appendix).
Optional.
Allowed values: text.

file
Platform file ref-id for vectorize (PNG/JPG/WEBP, max 10MB, max 16MP). Never inline bytes. JSON path also accepts image_url.
Optional.
Allowed values: a file.

image_url
HTTPS or data URL for vectorize when not sending file. Recraft fetches this URL.
Optional.
Allowed values: text.

style_id
UUID from operation=style to reuse as visual reference on generate.
Optional.
Allowed values: text.

n
Request-body parameter n for operation: generate.
Optional.
Allowed values: text.

style
Request-body parameter style for operations: generate, style.
Optional.
Allowed values: text.

size
Request-body parameter size for operation: generate.
Optional.
Allowed values: text.

negative_prompt
Request-body parameter negative_prompt for operation: generate.
Optional.
Allowed values: text.

random_seed
Request-body parameter random_seed for operation: generate.
Optional.
Allowed values: text.

response_format
Request-body parameter response_format for operations: generate, vectorize.
Optional.
Allowed values: text.

text_layout
Request-body parameter text_layout for operation: generate.
Optional.
Allowed values: text.

controls
Request-body parameter controls for operation: generate.
Optional.
Allowed values: text.

image_urls
Request-body parameter image_urls for operation: style.
Optional.
Allowed values: text.

file1
Request-body parameter file1 for operation: style.
Optional.
Allowed values: text.

Output port: output

You receive one object on this port when the node finishes. Success: status=ok, http_status, data (data[].url or image.url or style id). Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
This is the Status value.
Optional.
Allowed values: ok' on HTTP 2xx.

http_status
Upstream status code.
Optional.
Allowed values: a number.

data
Provider JSON. generate: data[].url (or b64_json). vectorize: image.url. style: id.
Optional.
Allowed values: an object.

Settings

Operation
Default generate = POST /v1/images/generations (sync; no poll endpoint in official docs).
Required.
Default: generate.
Allowed values: generate, vectorize, or style.

API Key
Recraft API token from Sent as Authorization: Bearer. StudioQuack secret. Never logged.
Required.
Allowed values: a secret. Do not put this value on the input port.

Model
Default generate model id. Official default recraftv4_1 ( Current ids: recraftv4_1, recraftv4_1_vector, recraftv4_1_pro, recraftv4_1_pro_vector, recraftv4_1_utility, recraftv4_1_utility_vector, recraftv4_1_utility_pro, recraftv4_1_utility_pro_vector, recraftv4, recraftv4_vector, recraftv4_pro, recraftv4_pro_vector, recraftv3, recraftv3_vector, recraftv2, recraftv2_vector. Put model on INPUT to send it (reads body from input).
Optional.
Default: recraftv4_1.
Allowed values: text.

Timeout (seconds)
HTTP timeout. Default 120. Floor 1.
Optional.
Default: 120.
Allowed values: a number.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
