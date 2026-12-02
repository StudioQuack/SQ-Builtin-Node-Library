FIREWORKS

What this node is for
This node uses the official Fireworks AI Inference REST (OpenAI-compatible) on the v2 agent
model contract (INPUT llm_input becomes OUTPUT llm_output). operation selects chat (POST
/inference/v1/chat/completions), completions, embeddings, or image_gen (FLUX workflow
text_to_image).

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address comes from the Base URL
setting. The node sends API Key in the Authorization header, after Bearer. A successful call
returns status ok, the HTTP status, and the provider body in data.

Operations

chat
The node sends POST /chat/completions. Required: messages.

completions
The node sends POST /completions. Required: prompt.

embeddings
The node sends POST /embeddings. Required: input.

image_gen
The node sends POST /workflows/accounts/fireworks/models/model/text_to_image. Required: prompt.

Input port: llm_input
This port is required. Send one object.

messages
Conversation for operation=chat. List of {role, content}. content is string or typed blocks
(text / image_url). Image sources use type file (platform ref-id). Example:
[{"role":"user","content":"Hello"}]. Required for chat.
Optional. A list.

tools
Optional OpenAI-shaped tool definitions for chat. Omit or [] sends no tools. Used by chat.
Optional. A list.

prompt
Raw prompt for operation=completions or image_gen. Completions: caller owns the chat template.
Image: FLUX text prompt. Required for completions, image_gen.
Optional. Text.

input
Embeddings input: string or string[] (max 2048 items). Empty string is invalid. Required for
embeddings.
Optional. An object.

file
Platform file ref-id for VL chat or FLUX Kontext input_image. Never inline bytes.
Optional. A file.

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
Sent with the call as tool choice. Used by chat.
Optional. Text.

top_p
Sent with the call as top p. Used by chat, completions.
Optional. A number.

top_k
Sent with the call as top k. Used by chat, completions.
Optional. A number.

max_tokens
Sent with the call as max tokens. Used by chat, completions.
Optional. A number.

frequency_penalty
Sent with the call as frequency penalty. Used by chat.
Optional. A number.

presence_penalty
Sent with the call as presence penalty. Used by chat.
Optional. A number.

stop
Sent with the call as stop. Used by chat, completions.
Optional. A list.

response_format
Sent with the call as response format. Used by chat.
Optional. Text.

user
Sent with the call as user. Used by chat.
Optional. Text.

dimensions
Sent with the call as dimensions. Used by embeddings.
Optional. A number.

normalize
Sent with the call as normalize. Used by embeddings.
Optional. Yes or no.

prompt_template
Sent with the call as prompt template. Used by embeddings.
Optional. Text.

seed
Sent with the call as seed. Used by image_gen.
Optional. A number.

aspect_ratio
Sent with the call as aspect ratio. Used by image_gen.
Optional. Text.

output_format
Sent with the call as output format. Used by image_gen.
Optional. Text.

input_image
Sent with the call as input image. Used by image_gen.
Optional. Text.

prompt_upsampling
Sent with the call as prompt upsampling. Used by image_gen.
Optional. Yes or no.

safety_tolerance
Sent with the call as safety tolerance. Used by image_gen.
Optional. Text.

operation
Which call. Accepted values: chat, completions, embeddings, image_gen. Blank uses config.
Optional. Text.
Allowed values: chat, completions, embeddings, image_gen.

Output port: llm_output
This port is required. You receive one object.

status
ok on HTTP 2xx. Absent on failure.
Optional. Text.

data
Parsed Fireworks JSON (chat/completion, embeddings, or image workflow body).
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
Official Fireworks verb. Accepted values: chat, completions, embeddings, image_gen. Default chat
= POST /inference/v1/chat/completions.
Required. A choice.
Allowed values: chat, completions, embeddings, image_gen.

API Key
Fireworks API key. Sent as Authorization: Bearer. StudioQuack secret binding only. Never logged.
Empty becomes error 'api_key is required'. Store this as a secret. Do not send it on the input.
Required. A secret.

Model
Chat/completions: accounts/fireworks/models/ (default accounts/fireworks/models/deepseek-v3p1,
still the official querying-text-models example). Embeddings: e.g.
nomic-ai/nomic-embed-text-v1.5. Image workflow slug: flux-1-schnell-fp8 (path {model}). Catalog
is large . pick from https://fireworks.ai/models . Docs:
https://docs.fireworks.ai/guides/querying-text-models .
Optional. Text.
Allowed values: accounts/fireworks/models/deepseek-v3p1, nomic-ai/nomic-embed-text-v1.5,
flux-1-schnell-fp8.

Base URL
Inference origin (HTTPS). Substituted as api_spec baseUrl. Default
https://api.fireworks.ai/inference/v1.
Optional. Text.

Temperature
Chat/completions temperature from 0 to 2. Empty becomes omitted.
Optional. A number.

Timeout (seconds)
HTTP timeout. Default 300. Floor 1. Include FLUX/Kontext budget.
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
