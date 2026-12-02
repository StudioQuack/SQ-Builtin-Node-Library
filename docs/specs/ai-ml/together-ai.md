TOGETHER AI

What this node is for
Official Together Inference API (chat, completions, embeddings, image_gen, list models)
on the v2 agent model contract (INPUT llm_input → OUTPUT llm_output). Auth is
StudioQuack secret api_key sent as Authorization Bearer.

How it works
Vision/image inputs use type file (platform ref-id). Docs:
https://docs.together.ai/docs/inference/openai-compatibility. Terms:
https://www.together.ai/terms-of-service. Never log api_key. The usual host is
https://api.together.ai. The api_key setting is sent in the Authorization header as a
bearer token. If timeout_seconds is empty, the call waits 300 seconds. Each operation
does one call. The public Together docs say serverless embeddings are not offered and
that an embeddings call needs a dedicated endpoint. This node still exposes an
embeddings operation. Use a model id this node lists, or one your account can actually
serve.

chat
Sends POST https://api.together.ai/v1/chat/completions. This call needs messages.

completions
Sends POST https://api.together.ai/v1/completions. This call has no required input
fields of its own.

embeddings
Sends POST https://api.together.ai/v1/embeddings. This call has no required input fields
of its own.

image_gen
Sends POST https://api.together.ai/v1/images/generations. This call has no required
input fields of its own.

list_models
Sends GET https://api.together.ai/v1/models. This call has no required input fields of
its own.

Input port: llm_input
This port is required. v2 LLM request so this node can sit on the AI Agent model
FUNCTION port. Shape: {messages, tools?, prompt?, input?, file?}. Vision/image use type
file (platform ref-id). Do not put api_key here.

operation
Which Together call to run. EXACT: chat, completions, embeddings, image_gen,
list_models. Overrides config operation. Example: chat.
https://docs.together.ai/reference/chat-completions
This field is optional. The default is chat.
Allowed values: any text.

messages
Chat Completions messages. Vision: image_url HTTPS or data URI from type file. Example:
[{"role":"user","content":"Hello"}]. Together ids are namespaced (org/name).
This field is optional. The default is an empty object.
Allowed values: an object.

tools
Optional chat tools. Omit or [] sends no tools.
This field is optional. The default is an empty list.
Allowed values: a list.

prompt
completions prompt or image_gen prompt when messages is omitted.
This field is optional.
Allowed values: any text.

input
embeddings input (string or string[]).
This field is optional.
Allowed values: any text.

file
Platform file ref-id for vision chat or image_gen reference. Never inline bytes in graph
JSON.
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

max_tokens
Request-body parameter max_tokens for operations: chat, completions.
This field is optional.
Allowed values: any text.

stop
Request-body parameter stop for operations: chat, completions.
This field is optional.
Allowed values: a number.

top_p
Request-body parameter top_p for operations: chat, completions.
This field is optional.
Allowed values: any text.

top_k
Request-body parameter top_k for operations: chat, completions.
This field is optional.
Allowed values: any text.

repetition_penalty
Request-body parameter repetition_penalty for operations: chat, completions.
This field is optional.
Allowed values: any text.

n
Request-body parameter n for operations: chat, completions, image_gen.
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

min_p
Request-body parameter min_p for operations: chat, completions.
This field is optional.
Allowed values: any text.

seed
Request-body parameter seed for operations: chat, completions, image_gen.
This field is optional.
Allowed values: any text.

response_format
Request-body parameter response_format for operations: chat, image_gen.
This field is optional.
Allowed values: any text.

tool_choice
Request-body parameter tool_choice for operation: chat.
This field is optional.
Allowed values: any text.

reasoning_effort
Request-body parameter reasoning_effort for operation: chat.
This field is optional.
Allowed values: any text.

safety_model
Request-body parameter safety_model for operations: chat, completions.
This field is optional.
Allowed values: any text.

echo
Request-body parameter echo for operation: completions.
This field is optional.
Allowed values: any text.

steps
Request-body parameter steps for operation: image_gen.
This field is optional.
Allowed values: any text.

height
Request-body parameter height for operation: image_gen.
This field is optional.
Allowed values: a number.

width
Request-body parameter width for operation: image_gen.
This field is optional.
Allowed values: a number.

negative_prompt
Request-body parameter negative_prompt for operation: image_gen.
This field is optional.
Allowed values: any text.

guidance_scale
Request-body parameter guidance_scale for operation: image_gen.
This field is optional.
Allowed values: any text.

output_format
Request-body parameter output_format for operation: image_gen.
This field is optional.
Allowed values: any text.

image_url
Request-body parameter image_url for operation: image_gen.
This field is optional.
Allowed values: any text.

disable_safety_checker
Request-body parameter disable_safety_checker for operation: image_gen.
This field is optional.
Allowed values: yes or no.

limit
Query-string parameter limit for operation: list_models.
This field is optional.
Allowed values: a number.

after
Query-string parameter after for operation: list_models.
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
Parsed Together JSON (chat, completions, embeddings, images, or models list).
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
Official Together verb. EXACT values: chat, completions, embeddings, image_gen,
list_models. Default chat = POST /v1/chat/completions.
This setting is required. The default is chat.
Allowed values: chat, completions, embeddings, image_gen, or list_models.

API Key
Stored name: api_key. Together project API key. Sent as Authorization Bearer.
StudioQuack secret binding only. Never logged. Empty → error 'api_key is required'.
This setting is required.
Allowed values: a secret value.

Model
Together namespaced model id (org/name). Default meta-llama/Llama-3.3-70B-Instruct-Turbo
(still in the serverless catalog). Current also: Qwen/Qwen3.8-2.4T-A95B,
Qwen/Qwen3.7-Max, Qwen/Qwen3.6-Plus, MiniMaxAI/MiniMax-M3, moonshotai/Kimi-K3. Flat
OpenAI ids 404. Verify via list_models. Docs:
https://docs.together.ai/docs/serverless/models .
This setting is optional. The default is meta-llama/Llama-3.3-70B-Instruct-Turbo.
Allowed values: meta-llama/Llama-3.3-70B-Instruct-Turbo, Qwen/Qwen3.8-2.4T-A95B,
Qwen/Qwen3.7-Max, Qwen/Qwen3.6-Plus, Qwen/Qwen3.5-9B, MiniMaxAI/MiniMax-M3,
moonshotai/Kimi-K3, moonshotai/Kimi-K2.7-Code, or deepseek-ai/DeepSeek-V4-Pro.

Temperature
Chat/completions temperature when present on INPUT. Empty → omitted.
This setting is optional. The default is 0.
Allowed values: a number.

Timeout (seconds)
Stored name: timeout_seconds. HTTP timeout. Default 300. Floor 1.
This setting is optional. The default is 300.
Allowed values: a number.

Stream
Purpose: controls whether Together AI requests a streamed completion and fans live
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
