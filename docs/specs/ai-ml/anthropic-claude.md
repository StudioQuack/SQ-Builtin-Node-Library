ANTHROPIC CLAUDE

What this node is for
Official Anthropic Claude API (Messages + Files) on the v2 agent model contract (INPUT
llm_input → OUTPUT llm_output). operation selects chat (POST /v1/messages) or Files
CRUD.

How it works
Thinking-capable Claude models (claude-3-7, claude-any-4+) auto-enable extended thinking
(budget derived from max_tokens, sampling knobs dropped per API rules) so reasoning
streams on the thinking channel; an explicit thinking config always wins. Auth is
StudioQuack secret api_key sent as x-api-key. File/image/PDF payloads use type file
(platform ref-id). Docs: https://platform.claude.com/docs/en/api/overview. Terms:
https://www.anthropic.com/legal/terms. Never log api_key. Errors raise a BPMN error for
the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_status,
REQUEST_FAILED); secrets are redacted. The usual host is https://api.anthropic.com. The
api_key setting is sent in the x-api-key header. If timeout_seconds is empty, the call
waits 300 seconds. Each operation does one call. The public Claude API also documents
batches, token counting, a models list, skills, and managed agents, and it accepts the
key as Authorization Bearer or as the x-api-key header. This node sends the key as
x-api-key and only runs the operations listed here.

chat
Sends POST https://api.anthropic.com/v1/messages. This call needs messages.

files_list
Sends GET https://api.anthropic.com/v1/files. This call has no required input fields of
its own.

files_get
Sends GET https://api.anthropic.com/v1/files/{file_id}. This call needs file_id.

files_delete
Sends DELETE https://api.anthropic.com/v1/files/{file_id}. This call needs file_id.

files_upload
Sends POST https://api.anthropic.com/v1/files. This call needs file.

Input port: llm_input
This port is required. v2 LLM request so this node can sit on the AI Agent model
FUNCTION port. Shape: {messages, tools?, stream?, model?, max_tokens?, file?, file_id?,
limit?, page?}. Image/PDF use type file (platform ref-id), never inline bytes. Do not
put api_key here.

messages
Conversation for operation=chat. List of {role, content}. content is string or typed
blocks (text / image / document). Image and PDF sources use type file (platform ref-id).
Example: [{"role":"user","content":"Hello"}].
This field is optional. The default is an empty object.
Allowed values: an object.

tools
Optional tool definitions {name, description, request} mapped to Anthropic input_schema.
Omit or [] sends no tools.
This field is optional. The default is an empty list.
Allowed values: a list.

file
Platform file ref-id for files_upload. Never inline bytes. Max 500 MB per Anthropic
Files docs.
This field is optional.
Allowed values: a file.

file_id
Anthropic file id (file_…) for files_get and files_delete.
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

system
Request-body parameter system for operation: chat.
This field is optional.
Allowed values: a list.

top_p
Request-body parameter top_p for operation: chat.
This field is optional. The default is 0.
Allowed values: a number.

top_k
Request-body parameter top_k for operation: chat.
This field is optional. The default is 0.
Allowed values: a number.

stop_sequences
Request-body parameter stop_sequences for operation: chat.
This field is optional. The default is an empty list.
Allowed values: a list.

tool_choice
Request-body parameter tool_choice for operation: chat.
This field is optional. The default is an empty object.
Allowed values: an object.

thinking
Request-body parameter thinking for operation: chat.
This field is optional.
Allowed values: an object.

limit
Query-string parameter limit for operation: files_list.
This field is optional.
Allowed values: a number.

page
Query-string parameter page for operation: files_list.
This field is optional.
Allowed values: a number.

filename
Request-body parameter filename for operation: files_upload.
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
Parsed Anthropic JSON (message, file metadata, or list).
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
Official Anthropic verb. EXACT values: chat, files_upload, files_get, files_list,
files_delete. Default chat = POST /v1/messages.
This setting is required. The default is chat.
Allowed values: chat, files_upload, files_get, files_list, or files_delete.

API Key
Stored name: api_key. Anthropic Console API key. Sent as header x-api-key. StudioQuack
secret binding only. Never logged. Empty → error 'api_key is required'.
This setting is required.
Allowed values: a secret value.

Model
Messages model id. Default claude-sonnet-5 (current Sonnet). Current production lineup:
claude-fable-5, claude-opus-5, claude-sonnet-5, claude-haiku-4-5 (alias) /
claude-haiku-4-5-20251001. Still available previous: claude-opus-4-8, claude-opus-4-7,
claude-opus-4-6, claude-sonnet-4-6, claude-sonnet-4-5 / claude-sonnet-4-5-20250929,
claude-opus-4-5. claude-sonnet-4-5 remains valid (alias of the 20250929 snapshot) until
not sooner than 2026-09-29. Verify live list via GET /v1/models. Docs:
https://platform.claude.com/docs/en/about-claude/models/overview .
This setting is optional. The default is claude-sonnet-5.
Allowed values: claude-fable-5, claude-opus-5, claude-sonnet-5, claude-haiku-4-5,
claude-haiku-4-5-20251001, claude-opus-4-8, claude-opus-4-7, claude-opus-4-6,
claude-sonnet-4-6, claude-sonnet-4-5, claude-sonnet-4-5-20250929, claude-opus-4-5, or
claude-opus-4-5-20251101.

Max tokens
Stored name: max_tokens. Messages max_tokens (API required). Default 1024. Positive
integer.
This setting is optional. The default is 1024.
Allowed values: a number.

Temperature
Messages temperature 0 to 1. Empty → omitted.
This setting is optional. The default is 0.
Allowed values: a number.

Timeout (seconds)
Stored name: timeout_seconds. HTTP timeout. Default 300. Floor 1.
This setting is optional. The default is 300.
Allowed values: a number.

Stream
Purpose: controls whether Anthropic Claude requests a streamed completion and fans live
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
