AZURE OPENAI

What this node is for
Official Azure OpenAI / Foundry data-plane inference on the v2 agent model contract
(INPUT llm_input → OUTPUT llm_output). operation selects chat, embeddings, image_gen,
stt, or tts against the customer resource endpoint + deployment.

How it works
Auth is StudioQuack secret api_key sent as header api-key. Audio/image use type file
(platform ref-id). Docs:
https://learn.microsoft.com/en-us/rest/api/microsoft-foundry/azureopenai/chat. Terms:
https://www.microsoft.com/licensing/terms/. Never log api_key. Errors raise a BPMN error
for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_status,
REQUEST_FAILED); secrets are redacted. The host comes from the settings, because the
definition does not fix a single address. The api_key setting is sent in the api-key
header. If timeout_seconds is empty, the call waits 300 seconds. Each operation does one
call. The public Azure OpenAI chat reference accepts an api-key header or a Microsoft
Entra token. This node sends the api-key header.

chat
Sends POST
{endpoint}/openai/deployments/{deployment}/chat/completions?api-version={api_version}.
This call needs messages.

embeddings
Sends POST
{endpoint}/openai/deployments/{deployment}/embeddings?api-version={api_version}. This
call has no required input fields of its own.

image_gen
Sends POST
{endpoint}/openai/deployments/{deployment}/images/generations?api-version={api_version}.
This call has no required input fields of its own.

stt
Sends POST
{endpoint}/openai/deployments/{deployment}/audio/transcriptions?api-version={api_version}.
This call needs file.

tts
Sends POST
{endpoint}/openai/deployments/{deployment}/audio/speech?api-version={api_version}. This
call has no required input fields of its own.

Input port: llm_input
This port is required. v2 LLM request so this node can sit on the AI Agent model
FUNCTION port. Shape: {messages, tools?, input?, prompt?, file?, voice?}. Image/audio
use type file (platform ref-id), never inline bytes. Do not put api_key here.

messages
Chat Completions messages for operation=chat. Vision image_url from type file. Example:
[{"role":"user","content":"Hello"}]. Do not send model on deployment-scoped paths.
This field is optional. The default is an empty object.
Allowed values: an object.

tools
Optional tools {name, description, request} mapped to Chat Completions functions. Omit
or [] sends no tools.
This field is optional. The default is an empty list.
Allowed values: a list.

file
Platform file ref-id for stt (multipart field file). Never inline bytes.
This field is optional.
Allowed values: a file.

prompt
image_gen prompt (or last user text). GA max 4000 characters.
This field is optional.
Allowed values: any text.

input
embeddings input or tts input text when messages is omitted.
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

tool_choice
Request-body parameter tool_choice for operation: chat.
This field is optional.
Allowed values: any text.

top_p
Request-body parameter top_p for operation: chat.
This field is optional. The default is 0.
Allowed values: a number.

n
Request-body parameter n for operations: chat, image_gen.
This field is optional. The default is 0.
Allowed values: a number.

stop
Request-body parameter stop for operation: chat.
This field is optional. The default is an empty list.
Allowed values: a list.

max_completion_tokens
Request-body parameter max_completion_tokens for operation: chat.
This field is optional. The default is 0.
Allowed values: a number.

max_tokens
Request-body parameter max_tokens for operation: chat.
This field is optional. The default is 0.
Allowed values: a number.

presence_penalty
Request-body parameter presence_penalty for operation: chat.
This field is optional. The default is 0.
Allowed values: a number.

frequency_penalty
Request-body parameter frequency_penalty for operation: chat.
This field is optional. The default is 0.
Allowed values: a number.

logit_bias
Request-body parameter logit_bias for operation: chat.
This field is optional. The default is an empty object.
Allowed values: an object.

user
Request-body parameter user for operations: chat, embeddings, image_gen.
This field is optional.
Allowed values: any text.

seed
Request-body parameter seed for operation: chat.
This field is optional. The default is 0.
Allowed values: a number.

response_format
Request-body parameter response_format for operations: chat, image_gen, stt, tts.
This field is optional. The default is an empty object.
Allowed values: an object.

data_sources
Request-body parameter data_sources for operation: chat.
This field is optional. The default is an empty list.
Allowed values: a list.

parallel_tool_calls
Request-body parameter parallel_tool_calls for operation: chat.
This field is optional. The default is false.
Allowed values: yes or no.

encoding_format
Request-body parameter encoding_format for operation: embeddings.
This field is optional.
Allowed values: any text.

dimensions
Request-body parameter dimensions for operation: embeddings.
This field is optional. The default is 0.
Allowed values: a number.

size
Request-body parameter size for operation: image_gen.
This field is optional.
Allowed values: any text.

quality
Request-body parameter quality for operation: image_gen.
This field is optional.
Allowed values: any text.

style
Request-body parameter style for operation: image_gen.
This field is optional.
Allowed values: any text.

language
Request-body parameter language for operation: stt.
This field is optional.
Allowed values: any text.

voice
Request-body parameter voice for operation: tts.
This field is optional.
Allowed values: any text.

speed
Request-body parameter speed for operation: tts.
This field is optional. The default is 0.
Allowed values: a number.

Output port: llm_output
This port is required. v2 LLM response envelope. Success includes status/data from this
node. Errors raise a BPMN error for the error boundary event (INVALID_INPUT,
AUTH_FAILED, RATE_LIMITED, HTTP_status, REQUEST_FAILED); secrets are redacted.

status
ok on HTTP 2xx. Absent on failure.
This field is optional.
Allowed values: any text.

data
Parsed Azure JSON (chat, embeddings, images) or STT/TTS payload.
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
Official Azure OpenAI verb. EXACT values: chat, embeddings, image_gen, stt, tts. Default
chat = POST …/chat/completions.
This setting is required. The default is chat.
Allowed values: chat, embeddings, image_gen, stt, or tts.

API Key
Stored name: api_key. Azure OpenAI resource key. Sent as header api-key. StudioQuack
secret binding only. Never logged. Empty → error 'api_key is required'.
This setting is required.
Allowed values: a secret value.

Endpoint host
Stored name: endpoint. Hostname only, no scheme (e.g. myres.openai.azure.com).
Interpolated into https://{endpoint}/…. Do not include https://.
This setting is required.
Allowed values: any text.

Deployment
Deployment id in the path. Required for every operation (chat, embeddings, image_gen,
stt, tts). This is the Azure deployment name, not the underlying OpenAI model slug
(https://learn.microsoft.com/en-us/azure/ai-foundry/openai/how-to/switching-endpoints).
Example: gpt-4o-mini-prod, or tts-hd for a speech deployment.
This setting is required.
Allowed values: any text.

API version
Stored name: api_version. Query api-version for the deployment-scoped paths every
operation uses. Default 2024-10-21 remains the documented GA date for those deployment
routes (https://learn.microsoft.com/en-us/azure/foundry/openai/reference). Foundry also
offers a versionless v1 surface at {endpoint}/openai/v1/chat/completions (api-version
v1, preview, model = deployment name), not the path this node uses. tts (POST
…/deployments/{deployment}/audio/speech) is only documented on preview versions, e.g.
2025-04-01-preview
(https://learn.microsoft.com/en-us/azure/ai-foundry/openai/reference-preview). Docs:
https://learn.microsoft.com/en-us/azure/foundry/openai/api-version-lifecycle .
This setting is required. The default is 2024-10-21.
Allowed values: any text.

Temperature
Chat sampling 0 to 2. Empty → omitted unless also on INPUT.
This setting is optional. The default is 0.
Allowed values: a number.

Data Sources
Stored name: data_sources. Request-body parameter data_sources for operation: chat.
This setting is optional.
Allowed values: a list.

Seed
Request-body parameter seed for operation: chat.
This setting is optional.
Allowed values: a number.

Max Completion Tokens
Stored name: max_completion_tokens. Request-body parameter max_completion_tokens for
operation: chat.
This setting is optional.
Allowed values: a number.

Logit Bias
Stored name: logit_bias. Request-body parameter logit_bias for operation: chat.
This setting is optional.
Allowed values: an object.

Top P
Stored name: top_p. Request-body parameter top_p for operation: chat.
This setting is optional.
Allowed values: a number.

Max Tokens
Stored name: max_tokens. Request-body parameter max_tokens for operation: chat.
This setting is optional.
Allowed values: a number.

Response Format
Stored name: response_format. Request-body parameter response_format for operations:
chat, image_gen, stt, tts.
This setting is optional.
Allowed values: an object.

Parallel Tool Calls
Stored name: parallel_tool_calls. Request-body parameter parallel_tool_calls for
operation: chat.
This setting is optional.
Allowed values: yes or no.

Stop
Request-body parameter stop for operation: chat.
This setting is optional.
Allowed values: a list.

Tool Choice
Stored name: tool_choice. Request-body parameter tool_choice for operation: chat.
This setting is optional.
Allowed values: any text.

Messages
Chat Completions messages for operation=chat. Vision image_url from type file. Example:
[{"role":"user","content":"Hello"}]. Do not send model on deployment-scoped paths.
This setting is optional.
Allowed values: an object.

Presence Penalty
Stored name: presence_penalty. Request-body parameter presence_penalty for operation:
chat.
This setting is optional.
Allowed values: a number.

N
Request-body parameter n for operations: chat, image_gen.
This setting is optional.
Allowed values: a number.

User
Request-body parameter user for operations: chat, embeddings, image_gen.
This setting is optional.
Allowed values: any text.

Frequency Penalty
Stored name: frequency_penalty. Request-body parameter frequency_penalty for operation:
chat.
This setting is optional.
Allowed values: a number.

Tools
Optional tools {name, description, request} mapped to Chat Completions functions. Omit
or [] sends no tools.
This setting is optional.
Allowed values: a list.

Input
embeddings input or tts input text when messages is omitted.
This setting is optional.
Allowed values: any text.

Encoding Format
Stored name: encoding_format. Request-body parameter encoding_format for operation:
embeddings.
This setting is optional.
Allowed values: any text.

Dimensions
Request-body parameter dimensions for operation: embeddings.
This setting is optional.
Allowed values: a number.

Style
Request-body parameter style for operation: image_gen.
This setting is optional.
Allowed values: any text.

Size
Request-body parameter size for operation: image_gen.
This setting is optional.
Allowed values: any text.

Quality
Request-body parameter quality for operation: image_gen.
This setting is optional.
Allowed values: any text.

Prompt
image_gen prompt (or last user text). GA max 4000 characters.
This setting is optional.
Allowed values: any text.

Language
Request-body parameter language for operation: stt.
This setting is optional.
Allowed values: any text.

File
Platform file ref-id for stt (multipart field file). Never inline bytes.
This setting is optional.
Allowed values: a file.

Speed
Request-body parameter speed for operation: tts.
This setting is optional.
Allowed values: a number.

Voice
Request-body parameter voice for operation: tts.
This setting is optional.
Allowed values: any text.

Timeout (seconds)
Stored name: timeout_seconds. HTTP timeout. Default 300. Floor 1.
This setting is optional. The default is 300.
Allowed values: a number.

Stream
Purpose: controls whether Azure OpenAI requests a streamed completion and fans live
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
