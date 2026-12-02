COHERE

What this node is for

Official Cohere API (Chat v2 + Embed v2 + Rerank v2 + Tokenize v1) on the v2 agent model contract (INPUT llm_input to OUTPUT llm_output). Classify was removed: Cohere retired POST /v1/classify on 2025-09-25.

How it works

Calls go to https://api.cohere.com. The node sends an Authorization Bearer header using the api_key setting. Store that value as a secret. It is never logged. Pick an operation, then send the fields that operation needs. Cohere's chat reference is the vendor page for the chat call. Classify is not on this node. The node description records that Cohere retired POST /v1/classify on 2025-09-25. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

chat
POST /v2/chat. Requires messages. Also sends model, tools, strict_tools, documents, citation_options, response_format, and 10 more.

embed
POST /v2/embed. Requires input_type. Also sends model, texts, images, inputs, embedding_types, truncate, and output_dimension.

rerank
POST /v2/rerank. Requires query and documents. Also sends model, top_n, and max_tokens_per_doc.

tokenize
POST /v1/tokenize. Requires text. Also sends model.

Input port: llm_input

This port is required. Send one object. v2 LLM request so this node can sit on the AI Agent model FUNCTION port. Shape: {operation?, messages?, tools?, texts?, query?, documents?, inputs?, text?, file?}.

operation
Override config operation. EXACT: chat, embed, rerank, tokenize. When set on llm_input, routing uses this verb (not only instance config).
Optional.
Allowed values: text.

messages
Chat v2 messages [{role, content}]. Roles: system, user, assistant, tool. Example: [{"role":"user","content":"Hello"}].
Optional on the form. Required for chat.
Allowed values: an object.

tools
Optional Chat v2 tool definitions (array of objects with name/description/parameter_definitions). Omit or [] sends no tools. Do not send bare strings.
Optional.
Also sent on chat.
Allowed values: a list.

texts
embed texts (max 96 per call).
Optional.
Also sent on embed.
Allowed values: a list.

query
rerank query string.
Optional on the form. Required for rerank.
Allowed values: text.

documents
rerank documents (list of strings). Recommend ≤1000.
Optional on the form. Required for rerank.
Also sent on chat and rerank.
Allowed values: a list.

file
Platform file ref-id for embed images (data URI on the wire only). Never inline bytes in graph JSON.
Optional.
Allowed values: a file reference. The file bytes stay in the file store.

inputFiles
user-uploaded files and voice clips for the model
Optional.
Allowed values: a file reference. The file bytes stay in the file store.

kind
Part of inputFiles. File kind: image, document, audio, or video.
Optional.
Allowed values: image, document, audio, video.

mime_type
Part of inputFiles. RFC 1521 media type, e.g. application/pdf, image/png
Optional.
Allowed values: text.

source
Part of inputFiles. How the payload is carried: base64 or url.
Optional.
Default: base64.
Allowed values: base64, url.

data
Part of inputFiles. base64-encoded payload (when source=base64) or absolute URL (when source=url)
Optional.
Allowed values: text.

name
Part of inputFiles. Original filename, surfaced as the upload name
Optional.
Allowed values: text.

strict_tools
strict_tools goes in the request body for chat.
Optional.
Also sent on chat.
Allowed values: text.

citation_options
citation_options goes in the request body for chat.
Optional.
Also sent on chat.
Allowed values: text.

response_format
response_format goes in the request body for chat.
Optional.
Also sent on chat.
Allowed values: text.

safety_mode
safety_mode goes in the request body for chat.
Optional.
Also sent on chat.
Allowed values: text.

max_tokens
max_tokens goes in the request body for chat.
Optional.
Also sent on chat.
Allowed values: text.

k
k goes in the request body for chat.
Optional.
Also sent on chat.
Allowed values: text.

p
p goes in the request body for chat.
Optional.
Also sent on chat.
Allowed values: text.

seed
seed goes in the request body for chat.
Optional.
Also sent on chat.
Allowed values: text.

stop_sequences
stop_sequences goes in the request body for chat.
Optional.
Also sent on chat.
Allowed values: text.

frequency_penalty
frequency_penalty goes in the request body for chat.
Optional.
Also sent on chat.
Allowed values: text.

presence_penalty
presence_penalty goes in the request body for chat.
Optional.
Also sent on chat.
Allowed values: text.

input_type
Embed v2 input type. Required for embed (defaults to search_document when texts/images/inputs are set). EXACT: search_document, search_query, classification, clustering, image.
Optional on the form. Required for embed.
Allowed values: search_document, search_query, classification, clustering, image.

images
images goes in the request body for embed.
Optional.
Also sent on embed.
Allowed values: text.

inputs
Embed inputs array. Used by embed together with input_type.
Optional.
Also sent on embed.
Allowed values: a list.

temperature
Chat sampling on the wire when set on llm_input; overrides instance config. Omitted when blank.
Optional.
Also sent on chat.
Allowed values: a number.

embedding_types
embedding_types goes in the request body for embed.
Optional.
Also sent on embed.
Allowed values: text.

truncate
truncate goes in the request body for embed.
Optional.
Also sent on embed.
Allowed values: a number.

output_dimension
output_dimension goes in the request body for embed.
Optional.
Also sent on embed.
Allowed values: text.

top_n
top_n goes in the request body for rerank.
Optional.
Also sent on rerank.
Allowed values: text.

max_tokens_per_doc
max_tokens_per_doc goes in the request body for rerank.
Optional.
Also sent on rerank.
Allowed values: text.

text
text goes in the request body for tokenize. Required by: tokenize.
Optional on the form. Required for tokenize.
Allowed values: text.

Output port: llm_output

You receive this object when the call succeeds. v2 LLM response envelope. Success includes status/data from this node.

status
ok on HTTP 2xx. Absent on failure.
Optional.
Allowed values: text.

data
Parsed Cohere JSON (chat, embed, rerank, or tokenize).
Optional.
Allowed values: an object.

result
canonical assistant payload {role,content,tool_calls?,output_files?,…}
Optional.
Allowed values: an object.

outputFiles
files produced by the model, e.g. generated images/audio
Optional.
Allowed values: a file reference. The file bytes stay in the file store.

kind
Part of outputFiles. File kind: image, document, audio, or video.
Optional.
Allowed values: image, document, audio, video.

mime_type
Part of outputFiles. RFC 1521 media type, e.g. application/pdf, image/png
Optional.
Allowed values: text.

source
Part of outputFiles. How the payload is carried: base64 or url.
Optional.
Default: base64.
Allowed values: base64, url.

data
Part of outputFiles. base64-encoded payload (when source=base64) or absolute URL (when source=url)
Optional.
Allowed values: text.

name
Part of outputFiles. Original filename, surfaced as the upload name
Optional.
Allowed values: text.

Settings

Operation
Official Cohere verb. EXACT values: chat, embed, rerank, tokenize. Default chat = POST /v2/chat.
Required.
Default: chat.
Allowed values: chat, embed, rerank, tokenize.

API Key
Cohere dashboard API key. Sent as Authorization Bearer. StudioQuack secret binding only.
Required.
Allowed values: a secret value. It is never logged.

Model
Model id. Default command-a-plus-05-2026 for chat (current Command A+). Other live chat: command-a-03-2025, command-a-reasoning-08-2025, command-a-vision-07-2025, command-a-translate-08-2025, command-r7b-12-2024, command-r-plus-08-2024, command-r-08-2024.
Optional.
Default: command-a-plus-05-2026.
Allowed values: command-a-plus-05-2026, command-a-03-2025, command-a-reasoning-08-2025, command-a-vision-07-2025, command-a-translate-08-2025, command-r7b-12-2024, command-r-plus-08-2024, command-r-08-2024, embed-v4.0, rerank-v4.0-pro.

Temperature
Chat temperature when present on INPUT. Empty to omitted (not sent to Cohere).
Optional.
Allowed values: a number.

Timeout (seconds)
HTTP timeout. Default 300. Floor 1.
Optional.
Default: 300.
Allowed values: a number.

Stream
Purpose: controls whether Cohere requests a streamed completion and fans live deltas through helper emitPartial. Canonical flag. When true the node POSTs stream:true, parses SSE data: lines, emitPartial("thinking", delta) for reasoning/thinking and emitPartial("answer", delta) for content; thoughts also appear on llm_output.result.thoughts / thinking; finish_reason, usage and tool_calls are assembled at the end.
Optional.
Default: true.
Allowed values: true, false.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later.
