FIREWORKS

What this node is for
Official Fireworks AI Inference REST (OpenAI-compatible) on the v2 agent model contract
(INPUT llm_input → OUTPUT llm_output). operation selects chat (POST
/inference/v1/chat/completions), completions, embeddings, or image_gen (FLUX workflow
text_to_image).

How it works
Auth is StudioQuack secret api_key sent as Bearer. File/image payloads use type file
(platform ref-id). Docs: https://docs.fireworks.ai/. Terms:
https://fireworks.ai/terms-of-service. Never log api_key. The host comes from the
settings, because the definition does not fix a single address. The api_key setting is
sent in the Authorization header as a bearer token. If timeout_seconds is empty, the
call waits 300 seconds. Each operation does one call. The public Fireworks serverless
quickstart sends chat completions to https://api.fireworks.ai/inference/v1 with a bearer
key. This node uses that host unless you change the base address setting, and it also
exposes completions, embeddings, and image generation.

chat
Sends POST /chat/completions. This call needs messages.

completions
Sends POST /completions. This call needs prompt.

embeddings
Sends POST /embeddings. This call needs input.

image_gen
Sends POST /workflows/accounts/fireworks/models/{model}/text_to_image. This call needs
prompt.

Input port: llm_input
This port is required. v2 LLM request so this node can sit on the AI Agent model
FUNCTION port. Shape: {messages, tools?, stream?, model?, prompt?, input?, file?}. Image
sources use type file (platform ref-id), never inline bytes. Do not put api_key here.

messages
Conversation for operation=chat. List of {role, content}. content is string or typed
blocks (text / image_url). Image sources use type file (platform ref-id). Example:
[{"role":"user","content":"Hello"}].
This field is optional. The default is an empty list.
Allowed values: a list.

tools
Optional OpenAI-shaped tool definitions for chat. Omit or [] sends no tools.
This field is optional. The default is an empty list.
Allowed values: a list.

prompt
Raw prompt for operation=completions or image_gen. Completions: caller owns the chat
template. Image: FLUX text prompt.
This field is optional.
Allowed values: any text.

input
Embeddings input: string or string[] (max 2048 items). Empty string is invalid.
This field is optional. The default is an empty object.
Allowed values: an object.

file
Platform file ref-id for VL chat or FLUX Kontext input_image. Never inline bytes.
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

top_p
Request-body parameter top_p for operations: chat, completions.
This field is optional. The default is 0.
Allowed values: a number.

top_k
Request-body parameter top_k for operations: chat, completions.
This field is optional. The default is 0.
Allowed values: a number.

max_tokens
Request-body parameter max_tokens for operations: chat, completions.
This field is optional. The default is 0.
Allowed values: a number.

frequency_penalty
Request-body parameter frequency_penalty for operation: chat.
This field is optional. The default is 0.
Allowed values: a number.

presence_penalty
Request-body parameter presence_penalty for operation: chat.
This field is optional. The default is 0.
Allowed values: a number.

stop
Request-body parameter stop for operations: chat, completions.
This field is optional. The default is an empty list.
Allowed values: a list.

response_format
Request-body parameter response_format for operation: chat.
This field is optional.
Allowed values: any text.

user
Request-body parameter user for operation: chat.
This field is optional.
Allowed values: any text.

dimensions
Request-body parameter dimensions for operation: embeddings.
This field is optional. The default is 0.
Allowed values: a number.

normalize
Request-body parameter normalize for operation: embeddings.
This field is optional. The default is false.
Allowed values: yes or no.

prompt_template
Request-body parameter prompt_template for operation: embeddings.
This field is optional.
Allowed values: any text.

seed
Request-body parameter seed for operation: image_gen.
This field is optional. The default is 0.
Allowed values: a number.

aspect_ratio
Request-body parameter aspect_ratio for operation: image_gen.
This field is optional.
Allowed values: any text.

output_format
Request-body parameter output_format for operation: image_gen.
This field is optional.
Allowed values: any text.

input_image
Request-body parameter input_image for operation: image_gen.
This field is optional.
Allowed values: any text.

prompt_upsampling
Request-body parameter prompt_upsampling for operation: image_gen.
This field is optional. The default is false.
Allowed values: yes or no.

safety_tolerance
Request-body parameter safety_tolerance for operation: image_gen.
This field is optional.
Allowed values: any text.

operation
Which call. EXACT: chat, completions, embeddings, image_gen. Blank uses config.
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
Parsed Fireworks JSON (chat/completion, embeddings, or image workflow body).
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
Official Fireworks verb. EXACT values: chat, completions, embeddings, image_gen. Default
chat = POST /inference/v1/chat/completions.
This setting is required. The default is chat.
Allowed values: chat, completions, embeddings, or image_gen.

API Key
Stored name: api_key. Fireworks API key. Sent as Authorization: Bearer. StudioQuack
secret binding only. Never logged. Empty → error 'api_key is required'.
This setting is required.
Allowed values: a secret value.

Model
Chat/completions: accounts/fireworks/models/ID (default
accounts/fireworks/models/deepseek-v3p1, still the official querying-text-models
example). Embeddings: e.g. nomic-ai/nomic-embed-text-v1.5. Image workflow slug:
flux-1-schnell-fp8 (path {model}). Catalog is large, pick from
https://fireworks.ai/models . Docs:
https://docs.fireworks.ai/guides/querying-text-models .
This setting is optional. The default is accounts/fireworks/models/deepseek-v3p1.
Allowed values: accounts/fireworks/models/deepseek-v3p1, nomic-ai/nomic-embed-text-v1.5,
or flux-1-schnell-fp8.

Base URL
Stored name: base_url. Inference origin (HTTPS). Substituted as api_spec baseUrl.
Default https://api.fireworks.ai/inference/v1.
This setting is optional. The default is https://api.fireworks.ai/inference/v1.
Allowed values: any text.

Temperature
Chat/completions temperature 0 to 2. Empty → omitted.
This setting is optional. The default is 0.
Allowed values: a number.

Timeout (seconds)
Stored name: timeout_seconds. HTTP timeout. Default 300. Floor 1. Include FLUX/Kontext
budget.
This setting is optional. The default is 300.
Allowed values: a number.

Stream
Purpose: controls whether Fireworks requests a streamed completion and fans live deltas
through helper emitPartial. Canonical flag. When true the node POSTs stream:true, parses
SSE data: lines, emitPartial("thinking", delta) for reasoning/thinking and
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
