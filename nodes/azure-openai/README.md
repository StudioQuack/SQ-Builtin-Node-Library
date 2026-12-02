AZURE OPENAI

What this node is for

Official Azure OpenAI / Foundry data-plane inference on the v2 agent model contract (INPUT llm_input to OUTPUT llm_output). operation selects chat, embeddings, image_gen, stt, or tts against the customer resource endpoint + deployment.

How it works

The host is the Endpoint host setting, with https in front. Example: myres.openai.azure.com. The node sends the header api-key set to the api_key setting, with no scheme added in front. Store it as a secret. It is never logged. The current Foundry chat page documents an api-version of v1 or preview. This node sends the API version setting, which defaults to 2024-10-21, on the deployment-scoped paths. Pick an operation, then send the fields that operation needs. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

chat
POST {endpoint}/openai/deployments/{deployment}/chat/completions?api-version={api_version}. Requires messages. Also sends tools, tool_choice, temperature, top_p, n, stream, and 11 more.

embeddings
POST {endpoint}/openai/deployments/{deployment}/embeddings?api-version={api_version}. Also sends input, encoding_format, dimensions, and user.

image_gen
POST {endpoint}/openai/deployments/{deployment}/images/generations?api-version={api_version}. Also sends prompt, n, size, quality, style, response_format, and user.

stt
POST {endpoint}/openai/deployments/{deployment}/audio/transcriptions?api-version={api_version}. Requires file. Also sends prompt, response_format, temperature, and language.

tts
POST {endpoint}/openai/deployments/{deployment}/audio/speech?api-version={api_version}. Also sends input, voice, response_format, and speed.

Input port: llm_input

This port is required. Send one object. v2 LLM request so this node can sit on the AI Agent model FUNCTION port. Shape: {messages, tools?, input?, prompt?, file?, voice?}.

messages
Chat Completions messages for operation=chat. Vision image_url from type file. Example: [{"role":"user","content":"Hello"}].
Optional on the form. Required for chat.
Allowed values: an object.

tools
Optional tools {name, description, request} mapped to Chat Completions functions. Omit or [] sends no tools.
Optional.
Also sent on chat.
Allowed values: a list.

file
Platform file ref-id for stt (multipart field file). Never inline bytes.
Optional on the form. Required for stt.
Allowed values: a file reference. The file bytes stay in the file store.

prompt
image_gen prompt (or last user text). GA max 4000 characters.
Optional.
Also sent on image_gen and stt.
Allowed values: text.

input
embeddings input or tts input text when messages is omitted.
Optional.
Also sent on embeddings and tts.
Allowed values: text.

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

tool_choice
tool_choice goes in the request body for chat.
Optional.
Also sent on chat.
Allowed values: text.

top_p
top_p goes in the request body for chat.
Optional.
Also sent on chat.
Allowed values: a number.

n
n goes in the request body for chat, image_gen.
Optional.
Also sent on chat and image_gen.
Allowed values: a number.

stop
stop goes in the request body for chat.
Optional.
Also sent on chat.
Allowed values: a list.

max_completion_tokens
max_completion_tokens goes in the request body for chat.
Optional.
Also sent on chat.
Allowed values: a number.

max_tokens
max_tokens goes in the request body for chat.
Optional.
Also sent on chat.
Allowed values: a number.

presence_penalty
presence_penalty goes in the request body for chat.
Optional.
Also sent on chat.
Allowed values: a number.

frequency_penalty
frequency_penalty goes in the request body for chat.
Optional.
Also sent on chat.
Allowed values: a number.

logit_bias
logit_bias goes in the request body for chat.
Optional.
Also sent on chat.
Allowed values: an object.

user
user goes in the request body for chat, embeddings, image_gen.
Optional.
Also sent on chat, embeddings, and image_gen.
Allowed values: text.

seed
seed goes in the request body for chat.
Optional.
Also sent on chat.
Allowed values: a number.

response_format
response_format goes in the request body for chat, image_gen, stt, tts.
Optional.
Also sent on chat, image_gen, stt, and tts.
Allowed values: an object.

data_sources
data_sources goes in the request body for chat.
Optional.
Also sent on chat.
Allowed values: a list.

parallel_tool_calls
parallel_tool_calls goes in the request body for chat.
Optional.
Also sent on chat.
Allowed values: true or false.

encoding_format
encoding_format goes in the request body for embeddings.
Optional.
Also sent on embeddings.
Allowed values: text.

dimensions
dimensions goes in the request body for embeddings.
Optional.
Also sent on embeddings.
Allowed values: a number.

size
size goes in the request body for image_gen.
Optional.
Also sent on image_gen.
Allowed values: text.

quality
quality goes in the request body for image_gen.
Optional.
Also sent on image_gen.
Allowed values: text.

style
style goes in the request body for image_gen.
Optional.
Also sent on image_gen.
Allowed values: text.

language
language goes in the request body for stt.
Optional.
Also sent on stt.
Allowed values: text.

voice
voice goes in the request body for tts.
Optional.
Also sent on tts.
Allowed values: text.

speed
speed goes in the request body for tts.
Optional.
Also sent on tts.
Allowed values: a number.

Output port: llm_output

You receive this object when the call succeeds. v2 LLM response envelope. Success includes status/data from this node.

status
ok on HTTP 2xx. Absent on failure.
Optional.
Allowed values: text.

data
Parsed Azure JSON (chat, embeddings, images) or STT/TTS payload.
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
Official Azure OpenAI verb. EXACT values: chat, embeddings, image_gen, stt, tts. Default chat = POST …/chat/completions.
Required.
Default: chat.
Allowed values: chat, embeddings, image_gen, stt, tts.

API Key
Azure OpenAI resource key. Sent as header api-key. StudioQuack secret binding only.
Required.
Allowed values: a secret value. It is never logged.

Endpoint host
Hostname only, no scheme (e.g. myres.openai.azure.com). Interpolated into https://{endpoint}/….
Required.
Allowed values: text.

Deployment
Deployment id in the path. Required for every operation (chat, embeddings, image_gen, stt, tts). This is the Azure deployment name, not the underlying OpenAI model slug (https://learn.microsoft.com/en-us/azure/ai-foundry/openai/how-to/switching-endpoints).
Required.
Allowed values: text.

API version
Query api-version for the deployment-scoped paths every operation uses. Default 2024-10-21 remains the documented GA date for those deployment routes (https://learn.microsoft.com/en-us/azure/foundry/openai/reference). Foundry also offers a versionless v1 surface at {endpoint}/openai/v1/chat/completions (api-version v1, preview, model = deployment name).
Required.
Default: 2024-10-21.
Allowed values: text.

Temperature
Chat sampling 0 to 2. Empty to omitted unless also on INPUT.
Optional.
Allowed values: a number.

Data Sources
data_sources goes in the request body for chat.
Optional.
Allowed values: a list.

Seed
seed goes in the request body for chat.
Optional.
Allowed values: a number.

Max Completion Tokens
max_completion_tokens goes in the request body for chat.
Optional.
Allowed values: a number.

Logit Bias
logit_bias goes in the request body for chat.
Optional.
Allowed values: an object.

Top P
top_p goes in the request body for chat.
Optional.
Allowed values: a number.

Max Tokens
max_tokens goes in the request body for chat.
Optional.
Allowed values: a number.

Response Format
response_format goes in the request body for chat, image_gen, stt, tts.
Optional.
Allowed values: an object.

Parallel Tool Calls
parallel_tool_calls goes in the request body for chat.
Optional.
Allowed values: true or false.

Stop
stop goes in the request body for chat.
Optional.
Allowed values: a list.

Tool Choice
tool_choice goes in the request body for chat.
Optional.
Allowed values: text.

Messages
Chat Completions messages for operation=chat. Vision image_url from type file. Example: [{"role":"user","content":"Hello"}].
Optional.
Allowed values: an object.

Presence Penalty
presence_penalty goes in the request body for chat.
Optional.
Allowed values: a number.

N
n goes in the request body for chat, image_gen.
Optional.
Allowed values: a number.

User
user goes in the request body for chat, embeddings, image_gen.
Optional.
Allowed values: text.

Frequency Penalty
frequency_penalty goes in the request body for chat.
Optional.
Allowed values: a number.

Tools
Optional tools {name, description, request} mapped to Chat Completions functions. Omit or [] sends no tools.
Optional.
Allowed values: a list.

Input
embeddings input or tts input text when messages is omitted.
Optional.
Allowed values: text.

Encoding Format
encoding_format goes in the request body for embeddings.
Optional.
Allowed values: text.

Dimensions
dimensions goes in the request body for embeddings.
Optional.
Allowed values: a number.

Style
style goes in the request body for image_gen.
Optional.
Allowed values: text.

Size
size goes in the request body for image_gen.
Optional.
Allowed values: text.

Quality
quality goes in the request body for image_gen.
Optional.
Allowed values: text.

Prompt
image_gen prompt (or last user text). GA max 4000 characters.
Optional.
Allowed values: text.

Language
language goes in the request body for stt.
Optional.
Allowed values: text.

File
Platform file ref-id for stt (multipart field file). Never inline bytes.
Optional.
Allowed values: a file reference. The file bytes stay in the file store.

Speed
speed goes in the request body for tts.
Optional.
Allowed values: a number.

Voice
voice goes in the request body for tts.
Optional.
Allowed values: text.

Timeout (seconds)
HTTP timeout. Default 300. Floor 1.
Optional.
Default: 300.
Allowed values: a number.

Stream
Purpose: controls whether Azure OpenAI requests a streamed completion and fans live deltas through helper emitPartial. Canonical flag. When true the node POSTs stream:true, parses SSE data: lines, emitPartial("thinking", delta) for reasoning/thinking and emitPartial("answer", delta) for content; thoughts also appear on llm_output.result.thoughts / thinking; finish_reason, usage and tool_calls are assembled at the end.
Optional.
Default: true.
Allowed values: true, false.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later.
