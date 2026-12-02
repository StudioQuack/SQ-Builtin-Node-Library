XAI GROK

What this node is for

Official xAI Grok Inference API (OpenAI-compat Chat Completions + Imagine image
generation) on the v2 agent model contract (INPUT llm_input → OUTPUT llm_output).
operation selects chat (POST /v1/chat/completions) or image_gen (POST
/v1/images/generations). Auth is StudioQuack secret api_key sent as Authorization
Bearer. Image payloads use type file (platform ref-id).
https://docs.x.ai/developers/quickstart. Terms:
https://x.ai/legal/terms-of-service-enterprise. Never log api_key.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://api.x.ai. The API Key setting is sent as an Authorization Bearer
token. On success the output has status ok, the HTTP status, and data with the parsed
body. Leave optional fields blank when you are not using them. Keep credentials in the
settings. The assistant reply is on result. data holds the provider payload.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

chat

POST https://api.x.ai/v1/chat/completions. Requires messages. Body fields: model,
messages, tools, tool_choice, temperature, top_p, max_completion_tokens, n, stop,
stream, stream_options, presence_penalty, frequency_penalty, seed, response_format,
reasoning_effort, search_parameters, parallel_tool_calls, prompt_cache_key, and user.

image_gen

POST https://api.x.ai/v1/images/generations. Requires prompt. Body fields: model,
prompt, n, aspect_ratio, resolution, response_format, quality, and user.

Input port: llm_input

This port is required. Send one object. Do not put secrets on this port. v2 LLM request
so this node can sit on the AI Agent model FUNCTION port. Shape: {messages, tools?,
stream?, model?, prompt?, file?, n?, aspect_ratio?}. Image sources use type file
(platform ref-id), never inline bytes. Do not put api_key here.

messages

Conversation for operation=chat. List of {role, content}. content is string or typed
blocks (text / image). Image sources use type file (platform ref-id). Example:
[{"role":"user","content":"Hello"}]. Optional here. Required for chat.
Allowed values: a list.

tools

Optional OpenAI-style tools for chat (max 128 functions per xAI docs). Omit or [] sends
no tools. Optional.
Allowed values: a list.

prompt

Text prompt for operation=image_gen. Required by POST /v1/images/generations. Optional
here. Required for image_gen.
Allowed values: text.

file

a file reference for chat image content (jpg/jpeg/png, max 20 MiB per xAI models page).
Never inline bytes. Optional.
Allowed values: a file reference from the platform.

inputFiles

user-uploaded files and voice clips for the model Optional.
Allowed values: a file reference from the platform.

kind

Inside inputFiles. File kind: image, document, audio, or video. Optional.
Allowed values: one of the listed values.

mime_type

Inside inputFiles. RFC 1521 media type, e.g. application/pdf, image/png Optional.
Allowed values: text.

source

Inside inputFiles. How the payload is carried: base64 or url. Optional.
Allowed values: one of the listed values.

data

Inside inputFiles. base64-encoded payload (when source=base64) or absolute URL (when
source=url) Optional.
Allowed values: text.

name

Inside inputFiles. Original filename, surfaced as the upload name Optional.
Allowed values: text.

tool_choice

Tool choice. Chat can send it in the JSON body. Optional.
Allowed values: text.

top_p

Top p. Chat can send it in the JSON body. Optional.
Allowed values: text.

max_completion_tokens

Max completion tokens. Chat can send it in the JSON body. Optional.
Allowed values: text.

n

N. Chat can send it in the JSON body. image_gen can send it in the JSON body. Optional.
Allowed values: text.

stop

Stop. Chat can send it in the JSON body. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

stream_options

Stream options. Chat can send it in the JSON body. Optional.
Allowed values: text.

presence_penalty

Presence penalty. Chat can send it in the JSON body. Optional.
Allowed values: text.

frequency_penalty

Frequency penalty. Chat can send it in the JSON body. Optional.
Allowed values: text.

seed

Seed. Chat can send it in the JSON body. Optional.
Allowed values: text.

response_format

Response format. Chat can send it in the JSON body. image_gen can send it in the JSON
body. Optional.
Allowed values: text.

reasoning_effort

Reasoning effort. Chat can send it in the JSON body. Optional.
Allowed values: text.

search_parameters

Search parameters. Chat can send it in the JSON body. Optional.
Allowed values: text.

parallel_tool_calls

Parallel tool calls. Chat can send it in the JSON body. Optional.
Allowed values: text.

prompt_cache_key

Prompt cache key. Chat can send it in the JSON body. Optional.
Allowed values: text.

user

User. Chat can send it in the JSON body. image_gen can send it in the JSON body.
Optional.
Allowed values: text.

aspect_ratio

Aspect ratio. Image_gen can send it in the JSON body. Optional.
Allowed values: text.

resolution

Resolution. Image_gen can send it in the JSON body. Optional.
Allowed values: text.

quality

Quality. Image_gen can send it in the JSON body. Optional.
Allowed values: text.

Output port: llm_output

The node returns one object on this port. v2 LLM response envelope. Errors raise a
workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED,
an HTTP status code, REQUEST_FAILED); secrets are redacted.

status

ok on HTTP 2xx. Absent on failure. Optional.
Allowed values: text.

data

Parsed xAI JSON (chat completion or image generation data[] URLs). Optional.
Allowed values: an object.

result

canonical assistant payload {role,content,tool_calls?,output_files?,…} Optional.
Allowed values: an object.

outputFiles

files produced by the model, e.g. generated images/audio Optional.
Allowed values: a file reference from the platform.

kind

Inside outputFiles. File kind: image, document, audio, or video. Optional.
Allowed values: one of the listed values.

mime_type

Inside outputFiles. RFC 1521 media type, e.g. application/pdf, image/png Optional.
Allowed values: text.

source

Inside outputFiles. How the payload is carried: base64 or url. Optional.
Allowed values: one of the listed values.

data (2)

Inside outputFiles. base64-encoded payload (when source=base64) or absolute URL (when
source=url) Optional.
Allowed values: text.

name

Inside outputFiles. Original filename, surfaced as the upload name Optional.
Allowed values: text.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Official xAI verb. Accepted values: chat or image_gen. Default chat = POST
/v1/chat/completions. image_gen = POST /v1/images/generations. Required.
Allowed values: chat and image_gen.
Default: chat.

API Key

xAI Console API key (console.x.ai). Sent as Authorization: Bearer. StudioQuack secret
binding only. Never logged. Empty → error 'api_key is required'. Store this as a
credential. Do not send it on the input.
Allowed values: a secret.

Model

Chat default grok-4.6 (current flagship). Also grok-4.5, grok-4.3, grok-build-0.1,
grok-4.20-0309-reasoning / grok-4.20-0309-non-reasoning / grok-4.20-multi-agent-0309.
Image: grok-imagine-image-2.0. Verify live list via GET /v1/models.
https://docs.x.ai/developers/models. Optional.
Allowed values: grok-4.6, grok-4.5, grok-4.3, grok-build-0.1, grok-4.20-0309-reasoning, grok-4.20-0309-non-reasoning, grok-4.20-multi-agent-0309, and grok-imagine-image-2.0.
Default: grok-4.6.

Temperature

Chat temperature 0 to 2. Empty → omitted. Also send on llm_input to include in the body.
Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 0.

Timeout (seconds)

HTTP timeout. Default 300. Floor 1. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 300.

Stream

When true, the node asks for a streamed reply and still returns the finished assistant
message on the output. When false, the node waits for the full reply. Optional.
Allowed values: true and false.
Default: true.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. v2 LLM response
envelope. Errors raise a workflow error for the error boundary event (INVALID_INPUT,
AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets are redacted.
