MINIMAX

What this node is for

This node calls MiniMax for chat, images, speech, and video.

How it works

File/image/video payloads use type file (platform ref-id). Terms:
https://www.minimax.io/terms-of-service-v2.html. The node sends api_key on the Authorization
header, using the prefix Bearer. Calls go to https://api.minimax.io. Choose the operation in
settings, or send operation on the input to override it for one run. Fill the fields that
operation needs. Secrets stay in settings. Do not put them on the input.

Operations

chat
The call is POST /v1/chat/completions. Required on this operation: messages. Body fields: model,
messages, tools, tool_choice, temperature, top_p, max_completion_tokens, max_tokens, stream,
thinking, reasoning_split.

generate_image
The call is POST /v1/image_generation. Required on this operation: prompt. Body fields: model,
prompt, aspect_ratio, width, height, n, response_format, seed, prompt_optimizer,
subject_reference.

tts
The call is POST /v1/t2a_v2. Required on this operation: text. Body fields: model, text, stream,
voice_setting, audio_setting, pronunciation_dict, language_boost, output_format, voice_modify.

generate_video
The call is POST /v2/video_generation. Required on this operation: model. Body fields: model,
content, prompt, resolution, duration, ratio.

Input port: llm_input

This port is required. Send one object. v2 LLM request so this node can sit on the AI Agent
model FUNCTION port. Shape: {messages, tools?, stream?, model?, prompt?, text?, content?,
file?}. Image/video/audio use type file (platform ref-id). Do not put api_key here.

operation
Overrides instance settings operation when set on llm_input or agent tool input. Accepted
values: chat or generate_image or tts or generate_video. Prompt/text/content fields infer the
verb when omitted.
Optional. A choice. The stored default is chat.
Allowed values: chat, generate_image, tts, generate_video.

messages
Conversation for operation=chat. MiniMax-M3 supports image_url and video_url parts. Media use
type file. Example: [{"role":"user","content":"Hello"}].
Optional. An object.
Allowed values: an object, as described above.

prompt
Text prompt for generate_image (max 1500 characters on image-01).
Optional. Text.
Allowed values: text, as described above.

text
Speech text for operation=tts (HTTP T2A, up to 10,000 characters).
Optional. Text.
Allowed values: text, as described above.

file
Platform file ref-id for VL chat, subject_reference image, or H3 video content parts. Never
inline bytes.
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

tools
Request-body parameter tools for operation: chat.
Optional. A list.
Allowed values: a list, as described above.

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

max_completion_tokens
Request-body parameter max_completion_tokens for operation: chat.
Optional. Text.
Allowed values: text, as described above.

max_tokens
Request-body parameter max_tokens for operation: chat.
Optional. Text.
Allowed values: text, as described above.

thinking
Request-body parameter thinking for operation: chat.
Optional. An object.
Allowed values: an object, as described above.

reasoning_split
Request-body parameter reasoning_split for operation: chat.
Optional. Text.
Allowed values: text, as described above.

aspect_ratio
Request-body parameter aspect_ratio for operation: generate_image.
Optional. Text.
Allowed values: text, as described above.

width
Request-body parameter width for operation: generate_image.
Optional. A number.
Allowed values: a number, as described above.

height
Request-body parameter height for operation: generate_image.
Optional. A number.
Allowed values: a number, as described above.

n
Request-body parameter n for operation: generate_image.
Optional. Text.
Allowed values: text, as described above.

response_format
Request-body parameter response_format for operation: generate_image.
Optional. Text.
Allowed values: text, as described above.

seed
Request-body parameter seed for operation: generate_image.
Optional. Text.
Allowed values: text, as described above.

prompt_optimizer
Request-body parameter prompt_optimizer for operation: generate_image.
Optional. Text.
Allowed values: text, as described above.

subject_reference
Request-body parameter subject_reference for operation: generate_image.
Optional. Text.
Allowed values: text, as described above.

voice_setting
Request-body parameter voice_setting for operation: tts.
Optional. Text.
Allowed values: text, as described above.

audio_setting
Request-body parameter audio_setting for operation: tts.
Optional. Text.
Allowed values: text, as described above.

pronunciation_dict
Request-body parameter pronunciation_dict for operation: tts.
Optional. Text.
Allowed values: text, as described above.

language_boost
Request-body parameter language_boost for operation: tts.
Optional. Text.
Allowed values: text, as described above.

output_format
Request-body parameter output_format for operation: tts.
Optional. Text.
Allowed values: text, as described above.

voice_modify
Request-body parameter voice_modify for operation: tts.
Optional. Text.
Allowed values: text, as described above.

content
Request-body parameter content for operation: generate_video.
Optional. Text.
Allowed values: text, as described above.

resolution
Request-body parameter resolution for operation: generate_video.
Optional. Text.
Allowed values: text, as described above.

duration
Request-body parameter duration for operation: generate_video.
Optional. Text.
Allowed values: text, as described above.

ratio
Request-body parameter ratio for operation: generate_video.
Optional. Text.
Allowed values: text, as described above.

task_id
Async video task id from generate_video. Used to poll GET /v1/query/video_generation. Example:
1234567890abcdef.
Optional. Text.
Allowed values: text, as described above.

Output port: llm_output

You receive one object on this port. v2 LLM response envelope. Video is async (task_id). Image
URL output expires (docs: 24 hours). A failed call raises an error the workflow can catch on an
error boundary.

status
ok on HTTP 2xx. Absent on failure.
Optional. Text.
Allowed values: text, as described above.

data
Parsed MiniMax JSON (chat, image, T2A audio, or video task).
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
The stored name is operation. Official MiniMax verb. Accepted values: chat or generate_image or
tts or generate_video. Default chat = POST /v1/chat/completions.
Required. A choice. The stored default is chat.
Allowed values: chat, generate_image, tts, generate_video.

API Key
The stored name is api_key. MiniMax pay-as-you-go API key (not the Token Plan subscription key).
Sent as Authorization: Bearer. a secret stored on the node binding only. Never logged.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Model
The stored name is model. Chat default MiniMax-M3 (current M-series). Also MiniMax-M2.7 /
MiniMax-M2.7-highspeed, MiniMax-M2.5, MiniMax-M2.1, MiniMax-M2. Image: image-01. TTS: e.g.
speech-2.8-hd. Video: MiniMax-H3 (v2). Verify live platform list.
https://platform.minimax.io/docs/api-reference/api-overview.
Optional. Text. The stored default is MiniMax-M3.
Allowed values: MiniMax-M3, MiniMax-M2.7, MiniMax-M2.7-highspeed, MiniMax-M2.5,
MiniMax-M2.5-highspeed, MiniMax-M2.1, MiniMax-M2, image-01, speech-2.8-hd, MiniMax-H3.

Task Id
The stored name is task_id. Async video task id from generate_video for polling GET
/v1/query/video_generation. Example: 1234567890abcdef.
Optional. Text.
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
