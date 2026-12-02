Ollama

What this node is for

Official Ollama native HTTP API on the customer host (INPUT llm_input to OUTPUT llm_output). Default base http://127.0.0.1:11434. operation selects chat (POST /api/chat), generate (POST /api/generate), embed (POST /api/embed), list_models (GET /api/tags), or pull (POST /api/pull).

How it works

The node calls the Base URL setting. The default origin is http://127.0.0.1:11434. An API key is optional. When it is set, it is sent as a bearer token. When it is blank, that header is omitted. A server on 127.0.0.1 does not need a key. Do not point this node at https://ollama.com. Ollama's own cloud API lives there, and this node is for a server you run. The default wait is 300 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. chat sends POST /api/chat. Required fields: messages. Body fields: model, messages, tools, format, options, stream, think, keep_alive. generate sends POST /api/generate. Required fields: prompt. Body fields: model, prompt, suffix, images, format, options, system, stream, raw, keep_alive. embed sends POST /api/embed. Required fields: input. Body fields: model, input, truncate, options, keep_alive. list_models sends GET /api/tags. pull sends POST /api/pull. Required fields: model. Body fields: model, insecure, stream.

Input port: llm_input

This port is required. v2 LLM request / native Ollama fields. Shape: {messages, prompt?, input?, model?, tools?, stream?, file?}. Image sources use type file (platform ref-id). Do not put api_key here. Send stream=false so this node can parse a single JSON object.

operation

Which official call to run. EXACT: chat, generate, embed, list_models, pull. Example: chat.
Text. Optional. Default: chat.

messages

Chat messages for operation=chat. List of {role, content}. Example: [{"role":"user","content":"Hello"}].
Object. Optional. Required for chat.

prompt

Prompt for operation=generate (POST /api/generate). Required for generate.
Text. Optional. Required for generate.

input

String or string[] for operation=embed (POST /api/embed). Required for embed.
Text. Optional. Required for embed.

model

Local model name (e.g. llama3.1). Required for pull; required at runtime for chat/generate/embed. Overrides config when set.
Text. Optional. Required for pull.

file

Platform file ref-id for multimodal generate/chat images. Never inline bytes.
File. Optional.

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

tools

Request-body parameter tools for operation: chat.
List. Optional. Used by chat.

format

Request-body parameter format for operations: chat, generate.
Text. Optional. Used by chat, generate.

options

Request-body parameter options for operations: chat, generate, embed.
Object. Optional. Used by chat, generate, embed.

think

Request-body parameter think for operation: chat.
Text. Optional. Used by chat.

keep_alive

Request-body parameter keep_alive for operations: chat, generate, embed.
Text. Optional. Used by chat, generate, embed.

suffix

Request-body parameter suffix for operation: generate.
Text. Optional. Used by generate.

images

Request-body parameter images for operation: generate.
Text. Optional. Used by generate.

system

Request-body parameter system for operation: generate.
List. Optional. Used by generate.

raw

Request-body parameter raw for operation: generate.
Text. Optional. Used by generate.

truncate

Request-body parameter truncate for operation: embed.
Number. Optional. Used by embed.

insecure

Request-body parameter insecure for operation: pull.
Text. Optional. Used by pull.

Output port: llm_output

This port is required. v2 LLM response envelope. Success includes status/data from this node. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted.

status

ok on HTTP 2xx. Absent on failure.
Text. Optional.

data

Parsed Ollama JSON (chat message, generate response, embeddings, tags list, or pull status).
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

Official Ollama native verb. EXACT values: chat, generate, embed, list_models, pull. Default chat = POST /api/chat.
Stored as operation. Required. Choice. Default: chat. Allowed values: chat, generate, embed, list_models, pull.

Base URL

Customer-host Ollama origin, no path suffix. Default http://127.0.0.1:11434. Interpolated as api_spec baseUrl. Do not use https://ollama.com (cloud is out of scope).
Stored as base_url. Optional. Text. Default: http://127.0.0.1:11434.

API Key

Optional Bearer token if the operator enabled Ollama API auth. Local 127.0.0.1:11434 needs none. Sent as Authorization: Bearer when set; omitted when blank. StudioQuack secret. Never logged. Never on INPUT.
Stored as api_key. Optional. Secret.

Model

Local model name already pulled (or to pull). Example llama3.1. Also send on llm_input so this node includes it in the JSON body.
Stored as model. Optional. Text.

Messages

Chat messages for operation=chat. List of {role, content}. Example: [{"role":"user","content":"Hello"}].
Stored as messages. Optional. Object.

Format

Request-body parameter format for operations: chat, generate.
Stored as format. Optional. Text.

Think

Request-body parameter think for operation: chat.
Stored as think. Optional. Text.

Options

Request-body parameter options for operations: chat, generate, embed.
Stored as options. Optional. Object.

Tools

Request-body parameter tools for operation: chat.
Stored as tools. Optional. List.

Keep Alive

Request-body parameter keep_alive for operations: chat, generate, embed.
Stored as keep_alive. Optional. Text.

Raw

Request-body parameter raw for operation: generate.
Stored as raw. Optional. Text.

Suffix

Request-body parameter suffix for operation: generate.
Stored as suffix. Optional. Text.

System

Request-body parameter system for operation: generate.
Stored as system. Optional. List.

Images

Request-body parameter images for operation: generate.
Stored as images. Optional. Text.

Prompt

Prompt for operation=generate (POST /api/generate). Required for generate.
Stored as prompt. Optional. Text.

Input

String or string[] for operation=embed (POST /api/embed). Required for embed.
Stored as input. Optional. Text.

Truncate

Request-body parameter truncate for operation: embed.
Stored as truncate. Optional. Number.

Insecure

Request-body parameter insecure for operation: pull.
Stored as insecure. Optional. Text.

Timeout (seconds)

HTTP timeout. Default 300. Raise for pull of large weights. Floor 1.
Stored as timeout_seconds. Optional. Number. Default: 300.

Stream

Purpose: controls whether Ollama requests a streamed completion and fans live deltas through helper emitPartial. Canonical flag. When true the node POSTs stream:true, parses SSE data: lines, emitPartial("thinking", delta) for reasoning/thinking and emitPartial("answer", delta) for content; thoughts also appear on llm_output.result.thoughts / thinking; finish_reason, usage and tool_calls are assembled at the end. Accepted: select true, false. Default: true. Invalid/blank to true. Example: true.
Stored as stream. Optional. Choice. Default: true. Allowed values: true, false.

When the call fails

v2 LLM response envelope. Success includes status/data from this node. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
