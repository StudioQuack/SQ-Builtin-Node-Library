DEEPSEEK

What this node is for
This node uses the official DeepSeek Chat Completions on the v2 agent model contract (INPUT
llm_input becomes OUTPUT llm_output). operation selects chat (POST /chat/completions) or
list_models (GET /models).

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address comes from the Base URL
setting. The node sends API Key in the Authorization header, after Bearer. A successful call
returns status ok, the HTTP status, and the provider body in data. The vendor page names
deepseek-flash as the current flash model, along with deepseek-v4-pro. It says deepseek-v4-flash
and deepseek-v4-flash-vision-exp are retired names that are still accepted and answered by the
current flash model. This node lists deepseek-v4-pro, deepseek-v4-flash, and
deepseek-v4-flash-vision-exp, and it defaults to deepseek-v4-pro. The vendor sample sets stream
to false. This node defaults stream to true. The vendor also documents an Anthropic-style base
address. This node defaults to https://api.deepseek.com.

Operations

chat
The node sends POST /chat/completions. Required: messages.

list_models
The node sends GET /models. No extra field is required.

Input port: llm_input
This port is required. Send one object.

messages
chat messages [{role, content}]. Required for chat. Official messages. Required for chat. If you
set this, it overrides the setting with the same name.
Optional. A list.

tools
Optional function tools (max 128). Omit or [] sends no tools. Used by chat. If you set this, it
overrides the setting with the same name.
Optional. A list.

thinking
Thinking mode object {type: enabled, disabled}. Platform default is enabled. Not a separate HTTP
operation. Used by chat. If you set this, it overrides the setting with the same name.
Optional. An object.

inputFiles
user-uploaded files and voice clips for the model
Optional. A file.

kind
This sits inside inputFiles. File kind: image, document, audio, or video.
Optional. A choice.
Allowed values: image, document, audio, video.

mime_type
This sits inside inputFiles. RFC 1521 media type, e.g. application/pdf, image/png
Optional. Text.

source
This sits inside inputFiles. How the payload is carried: base64 or url.
Optional. A choice.
Allowed values: base64, url.
Default: base64.

data
This sits inside inputFiles. base64-encoded payload (when source=base64) or absolute URL (when
source=url)
Optional. Text.

name
This sits inside inputFiles. Original filename, surfaced as the upload name
Optional. Text.

tool_choice
Sent with the call as tool choice. Used by chat. If you set this, it overrides the setting with
the same name.
Optional. Text.

reasoning_effort
Sent with the call as reasoning effort. Used by chat. If you set this, it overrides the setting
with the same name.
Optional. Text.

temperature
chat sampling temperature from 0 to 2. Official temperature. Example: 0.7. Used by chat. If you
set this, it overrides the setting with the same name.
Optional. A number.

top_p
chat nucleus sampling from 0 to 1. Official top_p. Used by chat. If you set this, it overrides
the setting with the same name.
Optional. A number.

max_tokens
chat max_tokens (completion budget). Used by chat. If you set this, it overrides the setting
with the same name.
Optional. A number.

response_format
Sent with the call as response format. Used by chat. If you set this, it overrides the setting
with the same name.
Optional. Text.

user_id
Sent with the call as user id. Used by chat. If you set this, it overrides the setting with the
same name.
Optional. Text.

logprobs
Sent with the call as logprobs. Used by chat. If you set this, it overrides the setting with the
same name.
Optional. Yes or no.

top_logprobs
Sent with the call as top logprobs. Used by chat. If you set this, it overrides the setting with
the same name.
Optional. A number.

stop
chat stop sequences, strings. Official stop. Used by chat. If you set this, it overrides the
setting with the same name.
Optional. A list.

operation
Which call to run. Accepted values: chat, list_models. Blank uses config.
Optional. Text.
Allowed values: chat, list_models.

Output port: llm_output
This port is required. You receive one object.

status
ok on HTTP 2xx. Absent on failure.
Optional. Text.

data
Parsed DeepSeek JSON (chat message with optional reasoning_content, or models list).
Optional. An object.

result
canonical assistant payload {role,content,tool_calls?,output_files?,…}
Optional. An object.

outputFiles
files produced by the model, e.g. generated images/audio
Optional. A file.

kind
This sits inside outputFiles. File kind: image, document, audio, or video.
Optional. A choice.
Allowed values: image, document, audio, video.

mime_type
This sits inside outputFiles. RFC 1521 media type, e.g. application/pdf, image/png
Optional. Text.

source
This sits inside outputFiles. How the payload is carried: base64 or url.
Optional. A choice.
Allowed values: base64, url.
Default: base64.

data
This sits inside outputFiles. base64-encoded payload (when source=base64) or absolute URL (when
source=url)
Optional. Text.

name
This sits inside outputFiles. Original filename, surfaced as the upload name
Optional. Text.

Settings

Operation
Official DeepSeek verb. Accepted values: chat, list_models. Default chat = POST
/chat/completions. There is no reason operation.
Required. A choice.
Allowed values: chat, list_models.

API Key
DeepSeek Open Platform API key. Sent as Authorization: Bearer. StudioQuack secret binding only.
Never logged. Empty becomes error 'api_key is required'. Store this as a secret. Do not send it
on the input.
Required. A secret.

Model
Official ids: deepseek-v4-pro (DeepSeek-V4-Pro-0813, default), deepseek-v4-flash
(DeepSeek-V4-Flash-0731), deepseek-v4-flash-vision-exp (experimental vision, 2026-08-21). Do not
default discontinued deepseek-reasoner / deepseek-chat (cutoff 2026-07-24). Docs:
https://api-docs.deepseek.com/quick_start/pricing .
Optional. Text.
Allowed values: deepseek-v4-pro, deepseek-v4-flash, deepseek-v4-flash-vision-exp.
Shown when the operation is chat.

Base URL
Default https://api.deepseek.com (official curl has no /v1 prefix). Do not default the Anthropic
twin https://api.deepseek.com/anthropic.
Optional. Text.

Temperature
chat sampling temperature from 0 to 2. Official temperature. Example: 0.7. The input value
overrides this when both are set.
Optional. A number.
Shown when the operation is chat.

Response Format
Request-body parameter response_format for operation: chat. The input value overrides this when
both are set.
Optional. Text.
Shown when the operation is chat.

User ID
Request-body parameter user_id for operation: chat. The input value overrides this when both are
set.
Optional. Text.
Shown when the operation is chat.

Messages
chat messages [{role, content}]. Required for chat. Official messages. The input value overrides
this when both are set.
Optional. A list.
Shown when the operation is chat.

Reasoning Effort
Request-body parameter reasoning_effort for operation: chat. The input value overrides this when
both are set.
Optional. Text.
Shown when the operation is chat.

Stop
chat stop sequences, strings. Official stop. The input value overrides this when both are set.
Optional. A list.
Shown when the operation is chat.

Logprobs
Request-body parameter logprobs for operation: chat. The input value overrides this when both
are set.
Optional. Yes or no.
Shown when the operation is chat.

Thinking
Thinking mode object {type: enabled, disabled}. Platform default is enabled. Not a separate HTTP
operation. The input value overrides this when both are set.
Optional. An object.
Shown when the operation is chat.

Max Tokens
chat max_tokens (completion budget). The input value overrides this when both are set.
Optional. A number.
Shown when the operation is chat.

Tool Choice
Request-body parameter tool_choice for operation: chat. The input value overrides this when both
are set.
Optional. Text.
Shown when the operation is chat.

Top Logprobs
Request-body parameter top_logprobs for operation: chat. The input value overrides this when
both are set.
Optional. A number.
Shown when the operation is chat.

Tools
Optional function tools (max 128). Omit or [] sends no tools. The input value overrides this
when both are set.
Optional. A list.
Shown when the operation is chat.

Top P
chat nucleus sampling from 0 to 1. Official top_p. The input value overrides this when both are
set.
Optional. A number.
Shown when the operation is chat.

Timeout (seconds)
HTTP timeout. Default 300. Floor 1.
Optional. A number.

Stream
Canonical flag. Accepted: select true, false. Default: true. Invalid/blank becomes true.
Example: true.
Optional. A choice.
Allowed values: true, false.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
