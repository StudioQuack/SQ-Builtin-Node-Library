MOONSHOT KIMI

What this node is for
Official Kimi Open Platform Chat Completions on the v2 agent model contract (INPUT
llm_input → OUTPUT llm_output). operation selects chat, analyze_image (same POST
/v1/chat/completions with multimodal parts), or list_models (GET /v1/models).

How it works
Auth is StudioQuack secret api_key sent as Bearer. Intl host api.moonshot.ai vs China
api.moonshot.cn, keys are not interchangeable. File/image/video use type file. Docs:
https://platform.kimi.ai/docs/api/overview. Terms:
https://platform.kimi.ai/docs/agreement/modeluse. Never log api_key. The host comes from
the settings, because the definition does not fix a single address. The api_key setting
is sent in the Authorization header as a bearer token. If timeout_seconds is empty, the
call waits 300 seconds. Each operation does one call. The public Kimi overview also
lists a Responses API, an Anthropic-compatible messages API, files, batches, and search
tools. This node calls chat completions, image analysis on that same chat path, and list
models. The default host is https://api.moonshot.ai/v1.

chat
Sends POST /chat/completions. This call needs messages.

analyze_image
Sends POST /chat/completions. This call needs messages.

list_models
Sends GET /models. This call has no required input fields of its own.

Input port: llm_input
This port is required. v2 LLM request so this node can sit on the AI Agent model
FUNCTION port. Shape: {messages, tools?, stream?, model?, file?}. Moonshot does not
fetch public HTTPS image URLs, use data URI or ms://file_id after Files upload.
Image/video use type file (platform ref-id). Do not put api_key here.

operation
Which official call to run. EXACT: chat, analyze_image, list_models. Example: chat.
This field is optional. The default is chat.
Allowed values: any text.

messages
Conversation for chat / analyze_image. content may be string or {type:text, image_url,
video_url}. Keep reasoning_content on historical assistant turns when thinking is on.
Example: [{"role":"user","content":"Hello"}].
This field is optional. The default is an empty object.
Allowed values: an object.

tools
Optional function tools for chat. Omit or [] sends no tools.
This field is optional. The default is an empty list.
Allowed values: a list.

file
Platform file ref-id for analyze_image (jpeg/png/gif/webp/bmp/heic/heif; video
mp4/mpeg/mov/avi/webm). Never inline bytes. Public HTTPS image URLs are not supported by
Moonshot.
This field is optional.
Allowed values: a file.

inputFiles
user-uploaded files and voice clips for the model
This field is optional.
Allowed values: a file.

kind
Part of inputFiles. File kind: image, document, audio, or video.
This field is optional.
Allowed values: image, document, audio, or video.

mime_type
Part of inputFiles. RFC 1521 media type, e.g. application/pdf, image/png
This field is optional.
Allowed values: any text.

source
Part of inputFiles. How the payload is carried: base64 or url.
This field is optional. The default is base64.
Allowed values: base64 or url.

data
Part of inputFiles. base64-encoded payload (when source=base64) or absolute URL (when
source=url)
This field is optional.
Allowed values: any text.

name
Part of inputFiles. Original filename, surfaced as the upload name
This field is optional.
Allowed values: any text.

tool_choice
Request-body parameter tool_choice for operation: chat.
This field is optional.
Allowed values: any text.

temperature
Request-body parameter temperature for operation: chat.
This field is optional.
Allowed values: any text.

top_p
Request-body parameter top_p for operation: chat.
This field is optional.
Allowed values: any text.

n
Request-body parameter n for operation: chat.
This field is optional.
Allowed values: any text.

max_completion_tokens
Request-body parameter max_completion_tokens for operations: chat, analyze_image.
This field is optional.
Allowed values: any text.

presence_penalty
Request-body parameter presence_penalty for operation: chat.
This field is optional.
Allowed values: any text.

frequency_penalty
Request-body parameter frequency_penalty for operation: chat.
This field is optional.
Allowed values: any text.

stop
Request-body parameter stop for operation: chat.
This field is optional.
Allowed values: a number.

response_format
Request-body parameter response_format for operation: chat.
This field is optional.
Allowed values: any text.

thinking
Request-body parameter thinking for operations: chat, analyze_image.
This field is optional.
Allowed values: an object.

reasoning_effort
Request-body parameter reasoning_effort for operations: chat, analyze_image.
This field is optional.
Allowed values: any text.

Output port: llm_output
This port is required. v2 LLM response envelope. Success includes status/data from this
node. Errors raise a BPMN error for the error boundary event (INVALID_INPUT,
AUTH_FAILED, RATE_LIMITED, HTTP_status, REQUEST_FAILED); secrets are redacted.

status
ok on HTTP 2xx. Absent on failure.
This field is optional.
Allowed values: any text.

data
Parsed Kimi JSON (chat message with optional reasoning_content, or models list).
This field is optional. The default is an empty object.
Allowed values: an object.

result
canonical assistant payload {role,content,tool_calls?,output_files?,…}
This field is optional. The default is an empty object.
Allowed values: an object.

outputFiles
files produced by the model, e.g. generated images/audio
This field is optional.
Allowed values: a file.

kind
Part of outputFiles. File kind: image, document, audio, or video.
This field is optional.
Allowed values: image, document, audio, or video.

mime_type
Part of outputFiles. RFC 1521 media type, e.g. application/pdf, image/png
This field is optional.
Allowed values: any text.

source
Part of outputFiles. How the payload is carried: base64 or url.
This field is optional. The default is base64.
Allowed values: base64 or url.

data
Part of outputFiles. base64-encoded payload (when source=base64) or absolute URL (when
source=url)
This field is optional.
Allowed values: any text.

name
Part of outputFiles. Original filename, surfaced as the upload name
This field is optional.
Allowed values: any text.

Settings

Operation
Official Kimi verb. EXACT values: chat, analyze_image, list_models. chat and
analyze_image share POST /v1/chat/completions.
This setting is required. The default is chat.
Allowed values: chat, analyze_image, or list_models.

API Key
Stored name: api_key. Kimi Open Platform API key. Sent as Authorization: Bearer. Intl
(platform.kimi.ai) and China (platform.kimi.com) keys are not interchangeable.
StudioQuack secret binding only. Never logged.
This setting is required.
Allowed values: a secret value.

Model
Default kimi-k3 (current flagship). Other current ids: kimi-k2.7-code,
kimi-k2.7-code-highspeed, kimi-k2.6, kimi-k2.5. moonshot-v1-any sunsets 2026-08-31 for
new users. kimi-k2 series discontinued 2026-05-25. Docs:
https://platform.moonshot.ai/docs/models .
This setting is optional. The default is kimi-k3.
Allowed values: kimi-k3, kimi-k2.7-code, kimi-k2.7-code-highspeed, kimi-k2.6, or
kimi-k2.5.

Base URL
Stored name: base_url. HTTPS. Intl default https://api.moonshot.ai/v1. China:
https://api.moonshot.cn/v1. Match the console that issued the key. Interpolated as
api_spec baseUrl.
This setting is optional. The default is https://api.moonshot.ai/v1.
Allowed values: any text.

Timeout (seconds)
Stored name: timeout_seconds. HTTP timeout. Default 300. Floor 1.
This setting is optional. The default is 300.
Allowed values: a number.

Stream
Purpose: controls whether Moonshot Kimi requests a streamed completion and fans live
deltas through helper emitPartial. Canonical flag. When true the node POSTs stream:true,
parses SSE data: lines, emitPartial("thinking", delta) for reasoning/thinking and
emitPartial("answer", delta) for content; thoughts also appear on
llm_output.result.thoughts / thinking; finish_reason, usage and tool_calls are assembled
at the end. Accepted: select true, false. Default: true. Invalid/blank → true. Example:
true.
This setting is optional. The default is true.
Allowed values: true or false.

When the call fails
When the call fails, read the output and the run error. A success includes status. The
vendor body is in data when the call succeeds. Check every required setting, every
required input field, the host, and the credential. A rate limit or an HTTP error from
the vendor stops the call. The error text should not contain the secret.
