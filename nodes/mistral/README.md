MISTRAL

What this node is for

This node calls Mistral for chat, embeddings, fill-in-the-middle, OCR, and files.

How it works

PDF/image uploads use type file (platform ref-id). Terms:
https://legal.mistral.ai/terms/commercial-terms-of-service. The node sends api_key on the
Authorization header, using the prefix Bearer. Calls go to https://api.mistral.ai. Choose the
operation in settings, or send operation on the input to override it for one run. Fill the
fields that operation needs. Secrets stay in settings. Do not put them on the input.

Operations

chat
The call is POST /v1/chat/completions. Required on this operation: messages. The body is built
from the input fields for this operation.

embeddings
The call is POST /v1/embeddings. This operation does not mark an extra required field beyond the
credential and the operation name. Body fields: model, input, output_dimension, output_dtype.

fim
The call is POST /v1/fim/completions. Required on this operation: prompt. Body fields: model,
prompt, suffix, temperature, top_p, max_tokens, stream, stop, random_seed.

ocr
The call is POST /v1/ocr. Required on this operation: document. Body fields: model, document,
pages, include_image_base64, image_limit, image_min_size.

files
The call is POST /v1/files. Required on this operation: file. Body fields: file, purpose. The
content type is multipart/form-data.

Input port: llm_input

This port is required. Send one object. v2 LLM request so this node can sit on the AI Agent
model FUNCTION port. Shape: {messages, tools?, prompt?, suffix?, input?, document?, file?}.
PDF/image use type file. Do not put api_key here.

operation
Which official call to run. Accepted values: chat or embeddings or fim or ocr or files. Example:
chat.
Optional. Text. The stored default is chat.
Allowed values: chat or embeddings or fim or ocr or files.

messages
Chat Completions messages. Example: [{"role":"user","content":"Hello"}].
Optional. An object.
Allowed values: an object, as described above.

tools
Optional chat tools. Omit or [] sends no tools.
Optional. A list.
Allowed values: a list, as described above.

prompt
FIM prompt (code/text to complete).
Optional. Text.
Allowed values: text, as described above.

document
OCR document: {type:document_url or image_url, document_url or image_url} or a files file_id
after files upload.
Optional. An object.
Allowed values: an object, as described above.

file
Platform file ref-id for files upload (purpose ocr or fine-tune or batch). Max 512 MB. Never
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

top_p
Request-body parameter top_p for operations: chat, fim.
Optional. Text.
Allowed values: text, as described above.

max_tokens
Request-body parameter max_tokens for operations: chat, fim.
Optional. Text.
Allowed values: text, as described above.

stop
Request-body parameter stop for operations: chat, fim.
Optional. A number.
Allowed values: a number, as described above.

random_seed
Request-body parameter random_seed for operations: chat, fim.
Optional. Text.
Allowed values: text, as described above.

response_format
Request-body parameter response_format for operation: chat.
Optional. Text.
Allowed values: text, as described above.

tool_choice
Request-body parameter tool_choice for operation: chat.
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

n
Request-body parameter n for operation: chat.
Optional. Text.
Allowed values: text, as described above.

reasoning_effort
Request-body parameter reasoning_effort for operation: chat.
Optional. Text.
Allowed values: text, as described above.

input
Request-body parameter input for operation: embeddings.
Optional. Text.
Allowed values: text, as described above.

output_dimension
Request-body parameter output_dimension for operation: embeddings.
Optional. Text.
Allowed values: text, as described above.

output_dtype
Request-body parameter output_dtype for operation: embeddings.
Optional. Text.
Allowed values: text, as described above.

suffix
Request-body parameter suffix for operation: fim.
Optional. Text.
Allowed values: text, as described above.

pages
Request-body parameter pages for operation: ocr.
Optional. Text.
Allowed values: text, as described above.

include_image_base64
Request-body parameter include_image_base64 for operation: ocr.
Optional. Yes or no.
Allowed values: yes or no, as described above.

image_limit
Request-body parameter image_limit for operation: ocr.
Optional. A number.
Allowed values: a number, as described above.

image_min_size
Request-body parameter image_min_size for operation: ocr.
Optional. A number.
Allowed values: a number, as described above.

purpose
Request-body parameter purpose for operation: files.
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
Parsed Mistral JSON (chat, embeddings, FIM, OCR, or file metadata).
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
The stored name is operation. Official Mistral verb. Accepted values: chat or embeddings or fim
or ocr or files. Default chat = POST /v1/chat/completions.
Required. A choice. The stored default is chat.
Allowed values: chat, embeddings, fim, ocr, files.

API Key
The stored name is api_key. La Plateforme API key. Sent as Authorization Bearer. a secret stored
on the node binding only. Never logged. Empty to error 'api_key is required'.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Model
The stored name is model. Model id. Default mistral-large-latest (still the documented Large
alias on Chat Completions). Chat aliases: mistral-large-latest, mistral-medium-latest (Medium
3.5), mistral-small-latest (Small 4), ministral-14b-latest / ministral-8b-latest /
ministral-3b-latest (Ministral 3). FIM: codestral-latest. OCR: mistral-ocr-latest (OCR 4.1).
Embeddings: mistral-embed / codestral-embed. Verify GET /v1/models.
https://docs.mistral.ai/getting-started/models/models_overview.
Optional. Text. The stored default is mistral-large-latest.
Allowed values: mistral-large-latest, mistral-medium-latest, mistral-small-latest,
ministral-14b-latest, ministral-8b-latest, ministral-3b-latest, codestral-latest,
mistral-ocr-latest, mistral-embed, codestral-embed.

Temperature
The stored name is temperature. Chat/FIM temperature when present on input. Empty to omitted.
Optional. A number.
Allowed values: a number, as described above.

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
