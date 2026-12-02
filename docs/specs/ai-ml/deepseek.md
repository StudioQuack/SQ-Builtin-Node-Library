DEEPSEEK

What this node is for
Official DeepSeek Chat Completions on the v2 agent model contract (INPUT llm_input →
OUTPUT llm_output). operation selects chat (POST /chat/completions) or list_models (GET
/models).

How it works
There is no reason RPC, thinking is a chat body (thinking + reasoning_effort) on
deepseek-v4-flash / deepseek-v4-pro / deepseek-v4-flash-vision-exp. Catalog reason is
dropped. Legacy deepseek-reasoner / deepseek-chat were discontinued 2026-07-24. Auth is
StudioQuack secret api_key sent as Bearer. Docs: https://api-docs.deepseek.com/. Terms:
https://cdn.deepseek.com/policies/en-US/deepseek-open-platform-terms-of-service.html.
Never log api_key. The host comes from the settings, because the definition does not fix
a single address. The api_key setting is sent in the Authorization header as a bearer
token. If timeout_seconds is empty, the call waits 300 seconds. Each operation does one
call. The public DeepSeek docs name deepseek-flash as the current flash model. They
still accept the older ids deepseek-v4-flash and deepseek-v4-flash-vision-exp, and they
serve those requests with the current flash model. This node accepts the model ids in
its settings, including those older flash ids.

chat
Sends POST /chat/completions. This call needs messages.

list_models
Sends GET /models. This call has no required input fields of its own.

Input port: llm_input
This port is required. v2 LLM request so this node can sit on the AI Agent model
FUNCTION port. Shape: {messages, tools?, stream?, model?, thinking?, reasoning_effort?}.
Text on deepseek-v4-flash / deepseek-v4-pro; image input on deepseek-v4-flash-vision-exp
(released 2026-08-21). Do not put api_key here.

messages
chat messages [{role, content}]. Required for chat. Official messages.
This field is optional. The default is an empty list.
Allowed values: a list.

tools
Optional function tools (max 128). Omit or [] sends no tools.
This field is optional. The default is an empty list.
Allowed values: a list.

thinking
Thinking mode object {type: enabled, disabled}. Platform default is enabled. Not a
separate HTTP operation.
This field is optional. The default is an empty object.
Allowed values: an object.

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

reasoning_effort
Request-body parameter reasoning_effort for operation: chat.
This field is optional.
Allowed values: any text.

temperature
chat sampling temperature 0 to 2. Official temperature. Example: 0.7.
This field is optional. The default is 0.
Allowed values: a number.

top_p
chat nucleus sampling 0 to 1. Official top_p.
This field is optional. The default is 0.
Allowed values: a number.

max_tokens
chat max_tokens (completion budget).
This field is optional. The default is 0.
Allowed values: a number.

response_format
Request-body parameter response_format for operation: chat.
This field is optional.
Allowed values: any text.

user_id
Request-body parameter user_id for operation: chat.
This field is optional.
Allowed values: any text.

logprobs
Request-body parameter logprobs for operation: chat.
This field is optional. The default is false.
Allowed values: yes or no.

top_logprobs
Request-body parameter top_logprobs for operation: chat.
This field is optional. The default is 0.
Allowed values: a number.

stop
chat stop sequences, strings. Official stop.
This field is optional. The default is an empty list.
Allowed values: a list.

operation
Which call to run. EXACT: chat, list_models. Blank uses config.
This field is optional.
Allowed values: any text.

Output port: llm_output
This port is required. v2 LLM response envelope. Thinking mode maps
message.reasoning_content. Errors raise a BPMN error for the error boundary event
(INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_status, REQUEST_FAILED); secrets are
redacted.

status
ok on HTTP 2xx. Absent on failure.
This field is optional.
Allowed values: any text.

data
Parsed DeepSeek JSON (chat message with optional reasoning_content, or models list).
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
Official DeepSeek verb. EXACT values: chat, list_models. Default chat = POST
/chat/completions. There is no reason operation.
This setting is required. The default is chat.
Allowed values: chat or list_models.

API Key
Stored name: api_key. DeepSeek Open Platform API key. Sent as Authorization: Bearer.
StudioQuack secret binding only. Never logged. Empty → error 'api_key is required'.
This setting is required.
Allowed values: a secret value.

Model
Official ids: deepseek-v4-pro (DeepSeek-V4-Pro-0813, default), deepseek-v4-flash
(DeepSeek-V4-Flash-0731), deepseek-v4-flash-vision-exp (experimental vision,
2026-08-21). Do not default discontinued deepseek-reasoner / deepseek-chat (cutoff
2026-07-24). Docs: https://api-docs.deepseek.com/quick_start/pricing .
This setting is optional. The default is deepseek-v4-pro.
Allowed values: deepseek-v4-pro, deepseek-v4-flash, or deepseek-v4-flash-vision-exp.

Base URL
Stored name: base_url. HTTPS origin substituted as this node baseUrl. Default
https://api.deepseek.com (official curl has no /v1 prefix). Do not default the Anthropic
twin https://api.deepseek.com/anthropic.
This setting is optional. The default is https://api.deepseek.com.
Allowed values: any text.

Temperature
chat sampling temperature 0 to 2. Official temperature. Example: 0.7.
This setting is optional.
Allowed values: a number.

Response Format
Stored name: response_format. Request-body parameter response_format for operation:
chat.
This setting is optional.
Allowed values: any text.

User ID
Stored name: user_id. Request-body parameter user_id for operation: chat.
This setting is optional.
Allowed values: any text.

Messages
chat messages [{role, content}]. Required for chat. Official messages.
This setting is optional.
Allowed values: a list.

Reasoning Effort
Stored name: reasoning_effort. Request-body parameter reasoning_effort for operation:
chat.
This setting is optional.
Allowed values: any text.

Stop
chat stop sequences, strings. Official stop.
This setting is optional.
Allowed values: a list.

Logprobs
Request-body parameter logprobs for operation: chat.
This setting is optional.
Allowed values: yes or no.

Thinking
Thinking mode object {type: enabled, disabled}. Platform default is enabled. Not a
separate HTTP operation.
This setting is optional.
Allowed values: an object.

Max Tokens
Stored name: max_tokens. chat max_tokens (completion budget).
This setting is optional.
Allowed values: a number.

Tool Choice
Stored name: tool_choice. Request-body parameter tool_choice for operation: chat.
This setting is optional.
Allowed values: any text.

Top Logprobs
Stored name: top_logprobs. Request-body parameter top_logprobs for operation: chat.
This setting is optional.
Allowed values: a number.

Tools
Optional function tools (max 128). Omit or [] sends no tools.
This setting is optional.
Allowed values: a list.

Top P
Stored name: top_p. chat nucleus sampling 0 to 1. Official top_p.
This setting is optional.
Allowed values: a number.

Timeout (seconds)
Stored name: timeout_seconds. HTTP timeout. Default 300. Floor 1. Server may keep the
socket open up to 10 minutes before inference starts.
This setting is optional. The default is 300.
Allowed values: a number.

Stream
Purpose: controls whether DeepSeek requests a streamed completion and fans live deltas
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
