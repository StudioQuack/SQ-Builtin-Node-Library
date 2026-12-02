VERCEL AI GATEWAY

What this node is for

Official Vercel AI Gateway OpenAI Chat Completions API (INPUT llm_input → OUTPUT
llm_output). operation=chat posts to https://ai-gateway.vercel.sh/v1/chat/completions.
Routes to third-party models, customer accepts Vercel AI Product Terms plus each
upstream provider ToS. Auth is StudioQuack secret api_key (AI Gateway key) sent as
Authorization Bearer. File/image/PDF use type file (platform ref-id).
https://vercel.com/docs/ai-gateway/sdks-and-apis/openai-chat-completions. Terms:
https://vercel.com/legal/ai-product-terms. Never log api_key.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://ai-gateway.vercel.sh/v1. The API Key setting is sent as an
Authorization Bearer token. On success the output has status ok, the HTTP status, and
data with the parsed body. Leave optional fields blank when you are not using them. Keep
credentials in the settings. The assistant reply is on result. data holds the provider
payload. The vendor gateway is https://ai-gateway.vercel.sh/v1. Chat completions are
POST /v1/chat/completions with a Bearer key. This node uses that base.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

chat

POST https://ai-gateway.vercel.sh/v1/chat/completions. Requires messages. Body fields:
model, messages, tools, tool_choice, temperature, top_p, max_tokens, stream, stop, seed,
response_format, and providerOptions.

Input port: llm_input

This port is required. Send one object. Do not put secrets on this port. v2 LLM request
so this node can sit on the AI Agent model FUNCTION port. Shape: {messages, tools?,
stream?, model?, file?}. Image/PDF use type file (platform ref-id). Do not put api_key
here.

messages

Conversation for operation=chat. List of {role, content}. Example:
[{"role":"user","content":"Hello"}]. Optional here. Required for chat.
Allowed values: an object.

tools

Optional OpenAI-style tools for chat. Omit or [] sends no tools. Optional.
Allowed values: a list.

file

a file reference for Chat Completions image/PDF attachments. Never inline bytes.
Optional.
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

temperature

Temperature. Chat can send it in the JSON body. Optional.
Allowed values: text.

top_p

Top p. Chat can send it in the JSON body. Optional.
Allowed values: text.

max_tokens

Max tokens. Chat can send it in the JSON body. Optional.
Allowed values: text.

stop

Stop. Chat can send it in the JSON body. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

seed

Seed. Chat can send it in the JSON body. Optional.
Allowed values: text.

response_format

Response format. Chat can send it in the JSON body. Optional.
Allowed values: text.

providerOptions

ProviderOptions. Chat can send it in the JSON body. Optional.
Allowed values: text.

Output port: llm_output

The node returns one object on this port. v2 LLM response envelope. Errors raise a
workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED,
an HTTP status code, REQUEST_FAILED); secrets are redacted.

status

ok on HTTP 2xx. Absent on failure. Optional.
Allowed values: text.

data

Parsed gateway JSON (OpenAI chat completion shape; model id may differ from request
after routing). Optional.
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

API Key

Vercel AI Gateway API key (dashboard AI Gateway → API Keys). Sent as Authorization:
Bearer. StudioQuack secret binding only. Never logged. Empty → error 'api_key is
required'. OIDC is for apps deployed on Vercel, not this node. Store this as a
credential. Do not send it on the input.
Allowed values: a secret.

Model

Gateway model id with provider prefix. Curated options only, the catalog is 300+ models
(GET https://ai-gateway.vercel.sh/v1/models or https://vercel.com/ai-gateway/models).
Examples: anthropic/claude-sonnet-5, openai/gpt-5.6-sol.
https://vercel.com/docs/ai-gateway/models-and-providers. Optional.
Allowed values: anthropic/claude-sonnet-5, anthropic/claude-opus-5, openai/gpt-5.6-sol, openai/gpt-5.6-terra, google/gemini-3.7-flash, and xai/grok-4.6.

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
