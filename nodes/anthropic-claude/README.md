Anthropic Claude

What this node is for

Official Anthropic Claude API (Messages + Files) on the v2 agent model contract (INPUT llm_input to OUTPUT llm_output). operation selects chat (POST /v1/messages) or Files CRUD. Thinking-capable Claude models (claude-3-7, Claude 4 and later) auto-enable extended thinking (budget derived from max_tokens, sampling knobs dropped per API rules) so reasoning streams on the thinking channel; an explicit thinking config always wins.

How it works

Connect this node where an agent expects a model, or send the conversation on the input yourself. The provider address and the key stay in the settings. The node returns one reply. The setting api_key is sent in the x-api-key header. The service address starts at https://api.anthropic.com. File/image/PDF payloads use type file (platform ref-id). Docs: https://platform.claude.com/docs/en/api/overview. Terms: https://www.anthropic.com/legal/terms. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

The calls you can run

chat
Chat. Method POST. Path /v1/messages. The call requires messages. Body fields: model, max_tokens, messages, system, temperature, top_p, top_k, stop_sequences, tools, tool_choice, stream, and thinking.

files_upload
Files upload. Method POST. Path /v1/files. The call requires file. Body fields: file and filename. The body is sent as multipart/form-data.

files_get
Files get. Method GET. Path /v1/files/{file_id}. The call requires file_id.

files_list
Files list. Method GET. Path /v1/files. Query fields: limit and page.

files_delete
Files delete. Method DELETE. Path /v1/files/{file_id}. The call requires file_id.

Input port: llm_input

This port is required. Send one object. You can connect this port to an agent model port. v2 LLM request so this node can sit on the AI Agent model port. Shape: {messages, tools?, stream?, model?, max_tokens?, file?, file_id?, limit?, page?}. Image/PDF use type file (platform ref-id), never inline bytes. Do not put api_key here.

messages
Conversation for operation=chat. List of {role, content}. content is string or typed blocks (text / image / document). Image and PDF sources use type file (platform ref-id). Example: [{"role":"user","content":"Hello"}].
Optional.
Allowed values: an object. Default is an empty object.

tools
Optional tool definitions {name, description, request} mapped to Anthropic input_schema. Omit or [] sends no tools.
Optional.
Allowed values: a list. Default is an empty list.

file
Platform file ref-id for files_upload. Never inline bytes. Max 500 MB per Anthropic Files docs.
Optional.
Allowed values: a platform file, not the raw file bytes. Leave it empty when you do not need it.

file_id
Anthropic file id (file_…) for files_get and files_delete.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

inputFiles
User-uploaded files and voice clips for the model
Optional.
Allowed values: a platform file, not the raw file bytes. Leave it empty when you do not need it.

inputFiles kind
Part of inputFiles. File kind: image, document, audio, or video.
Optional.
Allowed values: image, document, audio, or video. Leave it empty when you do not need it.

inputFiles mime_type
Part of inputFiles. RFC 1521 media type, e.g. application/pdf, image/png
Optional.
Allowed values: any text. Leave it empty when you do not need it.

inputFiles source
Part of inputFiles. How the payload is carried: base64 or url.
Optional.
Allowed values: base64 or url. Default is base64.

inputFiles data
Part of inputFiles. base64-encoded payload (when source=base64) or absolute URL (when source=url)
Optional.
Allowed values: any text. Leave it empty when you do not need it.

inputFiles name
Part of inputFiles. Original filename, surfaced as the upload name
Optional.
Allowed values: any text. Leave it empty when you do not need it.

system
Request-body parameter system for operation: chat.
Optional.
Allowed values: a list. Leave it empty when you do not need it.

top_p
Request-body parameter top_p for operation: chat.
Optional.
Allowed values: a number. Default is 0.

top_k
Request-body parameter top_k for operation: chat.
Optional.
Allowed values: a number. Default is 0.

stop_sequences
Request-body parameter stop_sequences for operation: chat.
Optional.
Allowed values: a list. Default is an empty list.

tool_choice
Request-body parameter tool_choice for operation: chat.
Optional.
Allowed values: an object. Default is an empty object.

thinking
Request-body parameter thinking for operation: chat.
Optional.
Allowed values: an object. Leave it empty when you do not need it.

limit
Query-string parameter limit for operation: files_list.
Optional.
Allowed values: a number. Leave it empty when you do not need it.

page
Query-string parameter page for operation: files_list.
Optional.
Allowed values: a number. Leave it empty when you do not need it.

filename
Request-body parameter filename for operation: files_upload.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Output port: llm_output

This port is required. You receive one object. v2 LLM response envelope. Success includes status/data from the engine. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Ok on HTTP 2xx. Absent on failure.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

data
Parsed Anthropic JSON (message, file metadata, or list).
Optional.
Allowed values: an object. Default is an empty object.

result
Canonical assistant payload {role,content,tool_calls?,output_files?,…}
Optional.
Allowed values: an object. Default is an empty object.

outputFiles
Files produced by the model, e.g. generated images/audio
Optional.
Allowed values: a platform file, not the raw file bytes. Leave it empty when you do not need it.

outputFiles kind
Part of outputFiles. File kind: image, document, audio, or video.
Optional.
Allowed values: image, document, audio, or video. Leave it empty when you do not need it.

outputFiles mime_type
Part of outputFiles. RFC 1521 media type, e.g. application/pdf, image/png
Optional.
Allowed values: any text. Leave it empty when you do not need it.

outputFiles source
Part of outputFiles. How the payload is carried: base64 or url.
Optional.
Allowed values: base64 or url. Default is base64.

outputFiles data
Part of outputFiles. base64-encoded payload (when source=base64) or absolute URL (when source=url)
Optional.
Allowed values: any text. Leave it empty when you do not need it.

outputFiles name
Part of outputFiles. Original filename, surfaced as the upload name
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Settings

operation
Official Anthropic verb. Accepted values: chat, files_upload, files_get, files_list, files_delete. Default chat = POST /v1/messages.
Required.
Allowed values: chat, files_upload, files_get, files_list, or files_delete. Default is chat.

API Key
Anthropic Console API key. Sent as header x-api-key. StudioQuack secret binding only. Never logged. Empty to error 'api_key is required'.
Required.
Allowed values: the secret value.

model
Messages model id. Default claude-sonnet-5 (current Sonnet). Current production lineup: claude-fable-5, claude-opus-5, claude-sonnet-5, claude-haiku-4-5 (alias) / claude-haiku-4-5-20251001. Still available previous: claude-opus-4-8, claude-opus-4-7, claude-opus-4-6, claude-sonnet-4-6, claude-sonnet-4-5 / claude-sonnet-4-5-20250929, claude-opus-4-5. claude-sonnet-4-5 remains valid (alias of the 20250929 snapshot) until not sooner than 2026-09-29. Verify live list via GET /v1/models. Docs: https://platform.claude.com/docs/en/about-claude/models/overview.
Optional.
Allowed values: claude-fable-5, claude-opus-5, claude-sonnet-5, claude-haiku-4-5, claude-haiku-4-5-20251001, claude-opus-4-8, claude-opus-4-7, claude-opus-4-6, claude-sonnet-4-6, claude-sonnet-4-5, claude-sonnet-4-5-20250929, claude-opus-4-5, or claude-opus-4-5-20251101. Default is claude-sonnet-5.

Max tokens
Messages max_tokens (API required). Default 1024. Positive integer.
Optional.
Allowed values: a number. Default is 1024.

temperature
Messages temperature 0 to 1. Empty to omitted.
Optional.
Allowed values: a number. Default is 0.

Timeout (seconds)
HTTP timeout. Default 300. Floor 1.
Optional.
Allowed values: a number. Default is 300.

stream
Purpose: controls whether Anthropic Claude requests a streamed completion and fans live deltas through helper partial results. Canonical flag. When true the node POSTs stream:true, parses SSE data: lines, partial results("thinking", delta) for reasoning/thinking and partial results("answer", delta) for content; thoughts also appear on llm_output.result.thoughts / thinking; finish_reason, usage and tool_calls are assembled at the end. Accepted: select true, false. Default: true. Invalid/blank to true. Example: true.
Optional.
Allowed values: true or false. Default is yes.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error. On a model call, check result. A failed result has an error and does not include an assistant reply.
