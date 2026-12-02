OpenRouter

What this node is for

Official OpenRouter Chat Completions + model catalog on the v2 agent model contract (INPUT llm_input to OUTPUT llm_output). operation selects chat (POST /api/v1/chat/completions) or list_models (GET /api/v1/models). Auth is StudioQuack secret api_key sent as Bearer.

How it works

The node calls https://openrouter.ai/api/v1. The credential is sent as a bearer token and stays on the node. Do not put it on the input. The default wait is 300 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. chat sends POST /chat/completions. Required fields: messages. Body fields: model, messages, prompt, models, provider, tools, tool_choice, temperature, top_p, top_k, max_tokens, stop, stream, seed, frequency_penalty, presence_penalty, repetition_penalty, response_format, plugins, modalities, user, route. list_models sends GET /models. Query fields: offset, limit, q, sort, output_modalities, input_modalities, supported_parameters, model_authors, region.

Every request also sends HTTP-Referer, X-OpenRouter-Title.

Input port: llm_input

This port is required. v2 LLM request so this node can sit on the AI Agent model FUNCTION port. Shape: {messages, tools?, stream?, model?, q?, limit?}. Image parts use type file (platform ref-id), never inline bytes. Do not put api_key here.

operation

Which official call to run. EXACT: chat, list_models. Example: chat.
Text. Optional. Default: chat.

messages

Conversation for operation=chat. List of {role, content}. User content may include image_url parts. Image sources use type file (platform ref-id). Example: [{"role":"user","content":"Hello"}].
Object. Optional. Required for chat.

tools

Optional OpenAI function tools. OpenRouter maps them to upstreams that lack native tools. Omit or [] sends no tools.
List. Optional. Used by chat.

file

Platform file ref-id for vision image_url. Never inline bytes. Never send platform ref-ids upstream, resolve to URL/data URI on the wire.
File. Optional.

q

Optional search substring for operation=list_models.
Text. Optional. Used by list_models.

inputFiles

user-uploaded files and voice clips for the model
File. Optional.

kind

File kind: image, document, audio, or video.
Choice. Optional. Allowed values: image, document, audio, video.

mime_type

RFC 1521 media type, e.g. application/pdf, image/png
Text. Optional.

source

How the payload is carried: base64 or url.
Choice. Optional. Default: base64. Allowed values: base64, url.

data

base64-encoded payload (when source=base64) or absolute URL (when source=url)
Text. Optional.

name

Original filename, surfaced as the upload name
Text. Optional.

prompt

Request-body parameter prompt for operation: chat.
Text. Optional. Used by chat.

models

Request-body parameter models for operation: chat.
Text. Optional. Used by chat.

provider

Request-body parameter provider for operation: chat.
Text. Optional. Used by chat.

tool_choice

Request-body parameter tool_choice for operation: chat.
Text. Optional. Used by chat.

temperature

Request-body parameter temperature for operation: chat.
Text. Optional. Used by chat.

top_p

Request-body parameter top_p for operation: chat.
Text. Optional. Used by chat.

top_k

Request-body parameter top_k for operation: chat.
Text. Optional. Used by chat.

max_tokens

Request-body parameter max_tokens for operation: chat.
Text. Optional. Used by chat.

stop

Request-body parameter stop for operation: chat.
Number. Optional. Used by chat.

seed

Request-body parameter seed for operation: chat.
Text. Optional. Used by chat.

frequency_penalty

Request-body parameter frequency_penalty for operation: chat.
Text. Optional. Used by chat.

presence_penalty

Request-body parameter presence_penalty for operation: chat.
Text. Optional. Used by chat.

repetition_penalty

Request-body parameter repetition_penalty for operation: chat.
Text. Optional. Used by chat.

response_format

Request-body parameter response_format for operation: chat.
Text. Optional. Used by chat.

plugins

Request-body parameter plugins for operation: chat.
Text. Optional. Used by chat.

modalities

Request-body parameter modalities for operation: chat.
Text. Optional. Used by chat.

user

Request-body parameter user for operation: chat.
Text. Optional. Used by chat.

route

Request-body parameter route for operation: chat.
Text. Optional. Used by chat.

offset

Query-string parameter offset for operation: list_models.
Number. Optional. Used by list_models.

limit

Query-string parameter limit for operation: list_models.
Number. Optional. Used by list_models.

sort

Query-string parameter sort for operation: list_models.
Text. Optional. Used by list_models.

output_modalities

Query-string parameter output_modalities for operation: list_models.
Text. Optional. Used by list_models.

input_modalities

Query-string parameter input_modalities for operation: list_models.
Text. Optional. Used by list_models.

supported_parameters

Query-string parameter supported_parameters for operation: list_models.
Text. Optional. Used by list_models.

model_authors

Query-string parameter model_authors for operation: list_models.
Text. Optional. Used by list_models.

region

Query-string parameter region for operation: list_models.
Text. Optional. Used by list_models.

Output port: llm_output

This port is required. v2 LLM response envelope. Success includes status/data from this node. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted.

status

ok on HTTP 2xx. Absent on failure.
Text. Optional.

data

Parsed OpenRouter JSON (chat completion or models list).
Object. Optional.

result

canonical assistant payload {role,content,tool_calls?,output_files?,…}
Object. Optional.

outputFiles

files produced by the model, e.g. generated images/audio
File. Optional.

kind

File kind: image, document, audio, or video.
Choice. Optional. Allowed values: image, document, audio, video.

mime_type

RFC 1521 media type, e.g. application/pdf, image/png
Text. Optional.

source

How the payload is carried: base64 or url.
Choice. Optional. Default: base64. Allowed values: base64, url.

data

base64-encoded payload (when source=base64) or absolute URL (when source=url)
Text. Optional.

name

Original filename, surfaced as the upload name
Text. Optional.

Settings

Operation

Official OpenRouter verb. EXACT values: chat, list_models. Default chat = POST /api/v1/chat/completions.
Stored as operation. Required. Choice. Default: chat. Allowed values: chat, list_models.

API Key

OpenRouter API key. Sent as Authorization: Bearer. StudioQuack secret binding only. Never logged. Empty to error 'api_key is required'.
Stored as api_key. Required. Secret.

Model

OpenRouter id with org prefix. Curated options cover current frontier aliases only, the full catalog is hundreds of ids (GET /models). Examples: openai/gpt-5.6-sol, anthropic/claude-sonnet-5, google/gemini-3.7-flash, x-ai/grok-4.6. Omit only if the OpenRouter account has a default model. Docs: https://openrouter.ai/docs .
Stored as model. Optional. Text. Allowed values: openai/gpt-5.6-sol, openai/gpt-5.6-terra, anthropic/claude-sonnet-5, anthropic/claude-opus-5, google/gemini-3.7-flash, x-ai/grok-4.6, deepseek/deepseek-v4-pro, moonshotai/kimi-k3.

HTTP-Referer

App URL for OpenRouter attribution (header HTTP-Referer). Sent when set; omitted when blank. Not a tracking cookie. Do not put secrets here.
Stored as http_referer. Optional. Text.

App title

Display name for OpenRouter rankings (header X-OpenRouter-Title). Sent when set; omitted when blank.
Stored as title. Optional. Text.

Timeout (seconds)

HTTP timeout. Default 300. Floor 1.
Stored as timeout_seconds. Optional. Number. Default: 300.

Stream

Purpose: controls whether OpenRouter requests a streamed completion and fans live deltas through helper emitPartial. Canonical flag. When true the node POSTs stream:true, parses SSE data: lines, emitPartial("thinking", delta) for reasoning/thinking and emitPartial("answer", delta) for content; thoughts also appear on llm_output.result.thoughts / thinking; finish_reason, usage and tool_calls are assembled at the end. Accepted: select true, false. Default: true. Invalid/blank to true. Example: true.
Stored as stream. Optional. Choice. Default: true. Allowed values: true, false.

When the call fails

v2 LLM response envelope. Success includes status/data from this node. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
