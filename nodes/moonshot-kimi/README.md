MOONSHOT KIMI

What this node is for

This node calls Kimi for chat, image analysis, and the model list. The international host and
the China host use different keys.

How it works

Intl host api.moonshot.ai vs China api.moonshot.cn, keys are not interchangeable.
File/image/video use type file. The node sends api_key on the Authorization header, using the
prefix Bearer. You set the service address on the node. The catalog leaves the host blank or
fills it from settings. Choose the operation in settings, or send operation on the input to
override it for one run. Fill the fields that operation needs. Secrets stay in settings. Do not
put them on the input.

Operations

chat
The call is POST /chat/completions. Required on this operation: messages. The body is built from
the input fields for this operation.

analyze_image
The call is POST /chat/completions. Required on this operation: messages. Body fields: model,
messages, max_completion_tokens, stream, thinking, reasoning_effort.

list_models
The call is GET /models. This operation does not mark an extra required field beyond the
credential and the operation name.

Input port: llm_input

This port is required. Send one object. v2 LLM request so this node can sit on the AI Agent
model FUNCTION port. Shape: {messages, tools?, stream?, model?, file?}. Moonshot does not fetch
public HTTPS image URLs, use data URI or ms://file_id after Files upload. Image/video use type
file (platform ref-id). Do not put api_key here.

operation
Which official call to run. Accepted values: chat or analyze_image or list_models. Example:
chat.
Optional. Text. The stored default is chat.
Allowed values: chat or analyze_image or list_models.

messages
Conversation for chat / analyze_image. content may be string or {type:text or image_url or
video_url}. Keep reasoning_content on historical assistant turns when thinking is on. Example:
[{"role":"user","content":"Hello"}].
Optional. An object.
Allowed values: an object, as described above.

tools
Optional function tools for chat. Omit or [] sends no tools.
Optional. A list.
Allowed values: a list, as described above.

file
Platform file ref-id for analyze_image (jpeg/png/gif/webp/bmp/heic/heif; video
mp4/mpeg/mov/avi/webm). Never inline bytes. Public HTTPS image URLs are not supported by
Moonshot.
Optional. A file.
Allowed values: a file, as described above.

inputFiles
user-uploaded files and voice clips for the model
Optional. A file.
Allowed values: a file, as described above.

kind
This is part of inputFiles. File kind: image, document, audio, or video.
Optional. A choice.
Allowed values: image, document, audio, video.

mime_type
This is part of inputFiles. RFC 1521 media type, e.g. application/pdf, image/png
Optional. Text.
Allowed values: text, as described above.

source
This is part of inputFiles. How the payload is carried: base64 or url.
Optional. A choice. The stored default is base64.
Allowed values: base64, url.

data
This is part of inputFiles. base64-encoded payload (when source=base64) or absolute URL (when
source=url)
Optional. Text.
Allowed values: text, as described above.

name
This is part of inputFiles. Original filename, surfaced as the upload name
Optional. Text.
Allowed values: text, as described above.

tool_choice
Request-body parameter tool_choice for operation: chat.
Optional. Text.
Allowed values: text, as described above.

temperature
Request-body parameter temperature for operation: chat.
Optional. Text.
Allowed values: text, as described above.

top_p
Request-body parameter top_p for operation: chat.
Optional. Text.
Allowed values: text, as described above.

n
Request-body parameter n for operation: chat.
Optional. Text.
Allowed values: text, as described above.

max_completion_tokens
Request-body parameter max_completion_tokens for operations: chat, analyze_image.
Optional. Text.
Allowed values: text, as described above.

presence_penalty
Request-body parameter presence_penalty for operation: chat.
Optional. Text.
Allowed values: text, as described above.

frequency_penalty
Request-body parameter frequency_penalty for operation: chat.
Optional. Text.
Allowed values: text, as described above.

stop
Request-body parameter stop for operation: chat.
Optional. A number.
Allowed values: a number, as described above.

response_format
Request-body parameter response_format for operation: chat.
Optional. Text.
Allowed values: text, as described above.

thinking
Request-body parameter thinking for operations: chat, analyze_image.
Optional. An object.
Allowed values: an object, as described above.

reasoning_effort
Request-body parameter reasoning_effort for operations: chat, analyze_image.
Optional. Text.
Allowed values: text, as described above.

Output port: llm_output

You receive one object on this port. v2 LLM response envelope. Success includes status/data from
this node. A failed call raises an error the workflow can catch on an error boundary.

status
ok on HTTP 2xx. Absent on failure.
Optional. Text.
Allowed values: text, as described above.

data
Parsed Kimi JSON (chat message with optional reasoning_content, or models list).
Optional. An object.
Allowed values: an object, as described above.

result
canonical assistant payload {role,content,tool_calls?,output_files?,…}
Optional. An object.
Allowed values: an object, as described above.

outputFiles
files produced by the model, e.g. generated images/audio
Optional. A file.
Allowed values: a file, as described above.

kind
This is part of outputFiles. File kind: image, document, audio, or video.
Optional. A choice.
Allowed values: image, document, audio, video.

mime_type
This is part of outputFiles. RFC 1521 media type, e.g. application/pdf, image/png
Optional. Text.
Allowed values: text, as described above.

source
This is part of outputFiles. How the payload is carried: base64 or url.
Optional. A choice. The stored default is base64.
Allowed values: base64, url.

data
This is part of outputFiles. base64-encoded payload (when source=base64) or absolute URL (when
source=url)
Optional. Text.
Allowed values: text, as described above.

name
This is part of outputFiles. Original filename, surfaced as the upload name
Optional. Text.
Allowed values: text, as described above.

Settings

Operation
The stored name is operation. Official Kimi verb. Accepted values: chat or analyze_image or
list_models. chat and analyze_image share POST /v1/chat/completions.
Required. A choice. The stored default is chat.
Allowed values: chat, analyze_image, list_models.

API Key
The stored name is api_key. Kimi Open Platform API key. Sent as Authorization: Bearer. Intl
(platform.kimi.ai) and China (platform.kimi.com) keys are not interchangeable. a secret stored
on the node binding only. Never logged.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Model
The stored name is model. Default kimi-k3 (current flagship). Other current ids: kimi-k2.7-code,
kimi-k2.7-code-highspeed, kimi-k2.6, kimi-k2.5. moonshot-v1- sunsets 2026-08-31 for new users.
kimi-k2 series discontinued 2026-05-25. https://platform.moonshot.ai/docs/models.
Optional. Text. The stored default is kimi-k3.
Allowed values: kimi-k3, kimi-k2.7-code, kimi-k2.7-code-highspeed, kimi-k2.6, kimi-k2.5.

Base URL
The stored name is base_url. HTTPS. Intl default https://api.moonshot.ai/v1. China:
https://api.moonshot.cn/v1. Match the console that issued the key. This value is the service
address.
Optional. Text. The stored default is https://api.moonshot.ai/v1.
Allowed values: text, as described above.

Timeout (seconds)
The stored name is timeout_seconds. HTTP timeout. Default 300. Floor 1.
Optional. A number. The stored default is 300.
Allowed values: a number, as described above.

Stream
The stored name is stream. Canonical flag. Accepted: select true or false. Default: true.
Invalid/blank to true. Example: true.
Optional. A choice. The stored default is true.
Allowed values: true, false.

When the call fails

On success, status is ok. data is the payload when the operation returns one. http_status is
present when the call used HTTP, and it is absent for work that stays inside the workflow.
Generated files are returned on outputFiles when the service sends any. A failed call raises an
error the workflow can catch on an error boundary. Look for INVALID_INPUT when a required field
is missing or a value is not allowed, AUTH_FAILED when the credential was rejected, RATE_LIMITED
when the service is throttling, HTTP_ followed by the status when the service returned an error
status, REQUEST_FAILED when the call could not be completed. The error does not include secrets.
Check the operation, the required fields for that operation, the credential, and the identifiers
the call needs, such as an id or a host. If the service returns a message inside data, read that
message before you retry. If the status is unauthorized or forbidden, replace the credential in
settings. Do not paste it into the input.
