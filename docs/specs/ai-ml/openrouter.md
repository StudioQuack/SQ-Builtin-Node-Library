OPENROUTER

What this node is for
Official OpenRouter Chat Completions + model catalog on the v2 agent model contract
(INPUT llm_input → OUTPUT llm_output). operation selects chat (POST
/api/v1/chat/completions) or list_models (GET /api/v1/models).

How it works
Auth is StudioQuack secret api_key sent as Bearer. Routes to third-party models,
customer accepts upstream ToS per model. Docs:
https://openrouter.ai/docs/api-reference/overview. Terms: https://openrouter.ai/terms.
Never log api_key. The usual host is https://openrouter.ai/api/v1. The api_key setting
is sent in the Authorization header as a bearer token. If timeout_seconds is empty, the
call waits 300 seconds. Each operation does one call. The public OpenRouter reference
also offers a Responses API at POST /api/v1/responses. This node calls chat completions
and list models only.

chat
Sends POST https://openrouter.ai/api/v1/chat/completions. This call needs messages.

list_models
Sends GET https://openrouter.ai/api/v1/models. This call has no required input fields of
its own.

Input port: llm_input
This port is required. v2 LLM request so this node can sit on the AI Agent model
FUNCTION port. Shape: {messages, tools?, stream?, model?, q?, limit?}. Image parts use
type file (platform ref-id), never inline bytes. Do not put api_key here.

operation
Which official call to run. EXACT: chat, list_models. Example: chat.
This field is optional. The default is chat.
Allowed values: any text.

messages
Conversation for operation=chat. List of {role, content}. User content may include
image_url parts. Image sources use type file (platform ref-id). Example:
[{"role":"user","content":"Hello"}].
This field is optional. The default is an empty object.
Allowed values: an object.

tools
Optional OpenAI function tools. OpenRouter maps them to upstreams that lack native
tools. Omit or [] sends no tools.
This field is optional. The default is an empty list.
Allowed values: a list.

file
Platform file ref-id for vision image_url. Never inline bytes. Never send platform
ref-ids upstream, resolve to URL/data URI on the wire.
This field is optional.
Allowed values: a file.

q
Optional search substring for operation=list_models.
This field is optional.
Allowed values: any text.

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

prompt
Request-body parameter prompt for operation: chat.
This field is optional.
Allowed values: any text.

models
Request-body parameter models for operation: chat.
This field is optional.
Allowed values: any text.

provider
Request-body parameter provider for operation: chat.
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

top_k
Request-body parameter top_k for operation: chat.
This field is optional.
Allowed values: any text.

max_tokens
Request-body parameter max_tokens for operation: chat.
This field is optional.
Allowed values: any text.

stop
Request-body parameter stop for operation: chat.
This field is optional.
Allowed values: a number.

seed
Request-body parameter seed for operation: chat.
This field is optional.
Allowed values: any text.

frequency_penalty
Request-body parameter frequency_penalty for operation: chat.
This field is optional.
Allowed values: any text.

presence_penalty
Request-body parameter presence_penalty for operation: chat.
This field is optional.
Allowed values: any text.

repetition_penalty
Request-body parameter repetition_penalty for operation: chat.
This field is optional.
Allowed values: any text.

response_format
Request-body parameter response_format for operation: chat.
This field is optional.
Allowed values: any text.

plugins
Request-body parameter plugins for operation: chat.
This field is optional.
Allowed values: any text.

modalities
Request-body parameter modalities for operation: chat.
This field is optional.
Allowed values: any text.

user
Request-body parameter user for operation: chat.
This field is optional.
Allowed values: any text.

route
Request-body parameter route for operation: chat.
This field is optional.
Allowed values: any text.

offset
Query-string parameter offset for operation: list_models.
This field is optional.
Allowed values: a number.

limit
Query-string parameter limit for operation: list_models.
This field is optional.
Allowed values: a number.

sort
Query-string parameter sort for operation: list_models.
This field is optional.
Allowed values: any text.

output_modalities
Query-string parameter output_modalities for operation: list_models.
This field is optional.
Allowed values: any text.

input_modalities
Query-string parameter input_modalities for operation: list_models.
This field is optional.
Allowed values: any text.

supported_parameters
Query-string parameter supported_parameters for operation: list_models.
This field is optional.
Allowed values: any text.

model_authors
Query-string parameter model_authors for operation: list_models.
This field is optional.
Allowed values: any text.

region
Query-string parameter region for operation: list_models.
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
Parsed OpenRouter JSON (chat completion or models list).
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
Official OpenRouter verb. EXACT values: chat, list_models. Default chat = POST
/api/v1/chat/completions.
This setting is required. The default is chat.
Allowed values: chat or list_models.

API Key
Stored name: api_key. OpenRouter API key. Sent as Authorization: Bearer. StudioQuack
secret binding only. Never logged. Empty → error 'api_key is required'.
This setting is required.
Allowed values: a secret value.

Model
OpenRouter id with org prefix. Curated options cover current frontier aliases only, the
full catalog is hundreds of ids (GET /models). Examples: openai/gpt-5.6-sol,
anthropic/claude-sonnet-5, google/gemini-3.7-flash, x-ai/grok-4.6. Omit only if the
OpenRouter account has a default model. Docs: https://openrouter.ai/docs .
This setting is optional.
Allowed values: openai/gpt-5.6-sol, openai/gpt-5.6-terra, anthropic/claude-sonnet-5,
anthropic/claude-opus-5, google/gemini-3.7-flash, x-ai/grok-4.6,
deepseek/deepseek-v4-pro, or moonshotai/kimi-k3.

HTTP-Referer
Stored name: http_referer. App URL for OpenRouter attribution (header HTTP-Referer).
Sent when set; omitted when blank. Not a tracking cookie. Do not put secrets here.
This setting is optional.
Allowed values: any text.

App title
Stored name: title. Display name for OpenRouter rankings (header X-OpenRouter-Title).
Sent when set; omitted when blank.
This setting is optional.
Allowed values: any text.

Timeout (seconds)
Stored name: timeout_seconds. HTTP timeout. Default 300. Floor 1.
This setting is optional. The default is 300.
Allowed values: a number.

Stream
Purpose: controls whether OpenRouter requests a streamed completion and fans live deltas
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
