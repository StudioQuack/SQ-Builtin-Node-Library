LM STUDIO

What this node is for

This node talks to a local LM Studio server using the OpenAI-compatible chat API. Use it when
the model is running in LM Studio on a machine you control.

How it works

Default base http://127.0.0.1:1234/v1. Optional api_key when Developer to Server Settings
requires a token. The catalog does not attach an authentication header of its own. You set the
service address on the node. The catalog leaves the host blank or fills it from settings. Choose
the operation in settings, or send operation on the input to override it for one run. Fill the
fields that operation needs. Secrets stay in settings. Do not put them on the input.

Operations

chat
The call is POST /chat/completions. Required on this operation: messages. Body fields: model,
messages, temperature, top_p, top_k, max_tokens, stream, stop, presence_penalty,
frequency_penalty, logit_bias, repeat_penalty, seed.

list_models
The call is GET /models. This operation does not mark an extra required field beyond the
credential and the operation name.

Input port: llm_input

This port is required. Send one object. v2 LLM request so this node can sit on the AI Agent
model FUNCTION port. Shape: {operation?, messages, tools?, stream?, model?, file?}. operation
Accepted values: chat or list_models; it overrides the instance select. Image sources use type
file (platform ref-id). Do not put api_key here.

operation
Which official call to run. Accepted values: chat or list_models. Overrides instance Operation
when set. chat = POST /chat/completions; list_models = GET /models. Example: list_models.
Optional. Text.
Allowed values: chat or list_models.

messages
Chat messages [{role, content}] for chat. Official messages. role Accepted values: system or
user or assistant.
Optional. A list.
Allowed values: system or user or assistant.

model
Model id for chat. Also settings default. Example: llama-from 3.1 to 8b.
Optional. Text.
Allowed values: text, as described above.

file
Optional image/file for multimodal chat (inputFiles).
Optional. A file.
Allowed values: a file, as described above.

inputFiles
Extra files for chat.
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

temperature
Sampling temperature 0 to 2. Official temperature.
Optional. A number.
Allowed values: a number, as described above.

top_p
Nucleus sampling. Official top_p.
Optional. A number.
Allowed values: a number, as described above.

top_k
Official top_k.
Optional. A number.
Allowed values: a number, as described above.

max_tokens
Max completion tokens. Official max_tokens.
Optional. A number.
Allowed values: a number, as described above.

stop
Stop sequences. Official stop.
Optional. A list.
Allowed values: a list, as described above.

presence_penalty
Official presence_penalty.
Optional. A number.
Allowed values: a number, as described above.

frequency_penalty
Official frequency_penalty.
Optional. A number.
Allowed values: a number, as described above.

logit_bias
Official logit_bias map.
Optional. An object.
Allowed values: an object, as described above.

repeat_penalty
Official repeat_penalty (llama.cpp).
Optional. A number.
Allowed values: a number, as described above.

seed
Official seed.
Optional. A number.
Allowed values: a number, as described above.

Output port: llm_output

You receive one object on this port. v2 LLM response envelope. Success includes status/data from
this node. A failed call raises an error the workflow can catch on an error boundary.

status
ok on HTTP 2xx. Absent on failure.
Optional. Text.
Allowed values: text, as described above.

data
Parsed LM Studio JSON (chat completion or models list).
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

http_status
Upstream HTTP status. Example: 200.
Optional. A number.
Allowed values: a number, as described above.

Settings

Operation
The stored name is operation. Official LM Studio OpenAI-compat verb. Accepted values: chat or
list_models. Default chat = POST /v1/chat/completions.
Required. A choice. The stored default is chat.
Allowed values: chat, list_models.

Base URL
The stored name is base_url. OpenAI-compat root including /v1. Default http://127.0.0.1:1234/v1.
This value is the service address. Align with lms server start --port.
Optional. Text. The stored default is http://127.0.0.1:1234/v1.
Allowed values: text, as described above.

API Key
The stored name is api_key. Optional LM Studio API token (Developer to Server Settings to Manage
Tokens). Sent as Authorization Bearer. Default server requires none. a secret stored on the node
binding only. Never logged.
Optional. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Model
The stored name is model. Loaded / JIT model id from list_models. Also send on llm_input so this
node includes it in the JSON body.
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
message before you retry.
