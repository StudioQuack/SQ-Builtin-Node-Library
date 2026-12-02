Qwen Cloud

What this node is for

Official Alibaba Cloud Model Studio (DashScope) Qwen APIs on the v2 agent model contract (INPUT llm_input becomes OUTPUT llm_output). Operation selects chat / analyze_image (OpenAI-compat POST /compatible-mode/v1/chat/completions), generate_image (Wan text2image), or generate_video (Wan video-synthesis). Auth is StudioQuack secret api_key sent as Bearer. Base_url is the DashScope origin (Singapore intl, Beijing, US Virginia, or a workspace host). Keys are not interchangeable. Terms: Never log api_key.

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is {base_url}. The node sends the api_key setting as a bearer token in the Authorization header.

Model Studio rejects a key that was created in a different region from the base address. That failure is HTTP 401. Chat and image analysis use the compatible chat completions path. Image and video generation use the native paths.

Operations

chat

Sends POST to /compatible-mode/v1/chat/completions. Required input: messages. Body fields: model, messages, tools, tool_choice, temperature, top_p, max_tokens, stream, stop, presence_penalty, frequency_penalty, response_format.

analyze_image

Sends POST to /compatible-mode/v1/chat/completions. Required input: messages. Body fields: model, messages, temperature, top_p, max_tokens, stream.

generate_image

Sends POST to /api/v1/services/aigc/text2image/image-synthesis. Required input: model. Body fields: model, input, parameters.

generate_video

Sends POST to /api/v1/services/aigc/video-generation/video-synthesis. Required input: model. Body fields: model, input, parameters.

Input port: llm_input

This port is required. Send one object. v2 LLM request so this node can sit on the AI Agent model FUNCTION port. Shape: {messages, tools?, stream?, model?, input?, parameters?, file?}. Image/video use type file (platform ref-id). Do not put api_key here.

messages
Conversation for chat / analyze_image. VL models use image_url / video_url content parts. Image sources use type file. Example: [{"role":"user","content":"Hello"}].
Optional.
Allowed values: an object.

input
DashScope native body for generate_image / generate_video, e.g. {prompt, negative_prompt?} or {prompt, media?}.
Optional.
Allowed values: an object.

parameters
DashScope native parameters (size, n, resolution, duration, ratio, prompt_extend).
Optional.
Allowed values: an object.

task_id
Async image/video task id for polling GET /api/v1/tasks/{task_id}. Example: abc123.
Optional.
Allowed values: text.

file
Platform file ref-id for VL chat or Wan image/video inputs. Never inline bytes.
Optional.
Allowed values: a file.

inputFiles
user-uploaded files and voice clips for the model.
Optional.
Allowed values: a file.

kind
This is inside inputFiles. File kind: image, document, audio, or video.
Optional.
Allowed values: image, document, audio, or video.

mime_type
This is inside inputFiles. RFC 1521 media type, e.g. application/pdf, image/png.
Optional.
Allowed values: text.

source
This is inside inputFiles. How the payload is carried: base64 or url.
Optional.
Allowed values: base64 or url.

data
This is inside inputFiles. base64-encoded payload (when source=base64) or absolute URL (when source=url).
Optional.
Allowed values: text.

name
This is inside inputFiles. Original filename, surfaced as the upload name.
Optional.
Allowed values: text.

tools
Request-body parameter tools for operation: chat.
Optional.
Allowed values: a list.

tool_choice
Request-body parameter tool_choice for operation: chat.
Optional.
Allowed values: text.

temperature
Request-body parameter temperature for operations: chat, analyze_image.
Optional.
Allowed values: text.

top_p
Request-body parameter top_p for operations: chat, analyze_image.
Optional.
Allowed values: text.

max_tokens
Request-body parameter max_tokens for operations: chat, analyze_image.
Optional.
Allowed values: text.

stop
Request-body parameter stop for operation: chat.
Optional.
Allowed values: a number.

presence_penalty
Request-body parameter presence_penalty for operation: chat.
Optional.
Allowed values: text.

frequency_penalty
Request-body parameter frequency_penalty for operation: chat.
Optional.
Allowed values: text.

response_format
Request-body parameter response_format for operation: chat.
Optional.
Allowed values: text.

Output port: llm_output

You receive one object on this port when the node finishes. v2 LLM response envelope. Image/video async tasks return a task id. poll GET /api/v1/tasks/{task_id} is not a catalog verb. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
ok on HTTP 2xx. Absent on failure.
Optional.
Allowed values: text.

data
Parsed DashScope JSON (chat completion or async task).
Optional.
Allowed values: an object.

result
canonical assistant payload {role,content,tool_calls?,output_files?,…}.
Optional.
Allowed values: an object.

outputFiles
files produced by the model, e.g. generated images/audio.
Optional.
Allowed values: a file.

kind
This is inside outputFiles. File kind: image, document, audio, or video.
Optional.
Allowed values: image, document, audio, or video.

mime_type
This is inside outputFiles. RFC 1521 media type, e.g. application/pdf, image/png.
Optional.
Allowed values: text.

source
This is inside outputFiles. How the payload is carried: base64 or url.
Optional.
Allowed values: base64 or url.

data
This is inside outputFiles. base64-encoded payload (when source=base64) or absolute URL (when source=url).
Optional.
Allowed values: text.

name
This is inside outputFiles. Original filename, surfaced as the upload name.
Optional.
Allowed values: text.

Settings

Operation
Official DashScope verb. chat and analyze_image share POST /compatible-mode/v1/chat/completions (VL content for analyze_image).
Required.
Default: chat.
Allowed values: chat, analyze_image, generate_image, or generate_video.

API Key
DashScope / Model Studio API key for the origin in base_url. Sent as Authorization: Bearer. Keys are region-specific (intl vs PRC vs US). StudioQuack secret binding only. Never logged.
Required.
Allowed values: a secret. Do not put this value on the input port.

Base URL
DashScope origin only (HTTPS), no path. Interpolated as api_spec baseUrl. intl default PRC: US: Workspace-specific hosts {WorkspaceId}.ap-southeast-1.maas.aliyuncs.com / {WorkspaceId}.cn-beijing.maas.aliyuncs.com are also documented. Pair with an api_key from the same region.
Optional.
Allowed values: text.

Model
Chat/VL. Default qwen-plus (still listed). Current Model Studio ids: qwen3.8-max, qwen3.7-plus, qwen3.6-plus, qwen3.5-plus, qwen-plus, qwen3.6-flash, qwen-flash, qwen-turbo, qwen3-coder-plus, qwen3-vl-plus / qwen-vl-plus. Image: wan2.5-t2i-preview. Video: wan2.7-i2v / wan2.5-t2v. Match the region's catalog.
Optional.
Default: qwen-plus.
Allowed values: qwen3.8-max, qwen3.7-plus, qwen3.7-max, qwen3.6-plus, qwen3.5-plus, qwen-plus, qwen3.6-flash, qwen-flash, qwen-turbo, qwen3-coder-plus, qwen3-vl-plus, qwen-vl-plus, or wan2.5-t2i-preview.

Task Id
Async image/video task id for polling GET /api/v1/tasks/{task_id}. Example: abc123.
Optional.
Allowed values: text.

Timeout (seconds)
HTTP timeout. Default 300. Floor 1.
Optional.
Default: 300.
Allowed values: a number.

Stream
Purpose: controls whether Qwen Cloud requests a streamed completion and fans live deltas through helper emitPartial. Canonical flag. When true the node POSTs stream:true, parses SSE data: lines, emitPartial("thinking", delta) for reasoning/thinking and emitPartial("answer", delta) for content; thoughts also appear on llm_output.result.thoughts / thinking; finish_reason, usage and tool_calls are assembled at the end. Accepted: select true or false. Default: true. Invalid/blank becomes true. Example: true.
Optional.
Default: true.
Allowed values: true or false.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
