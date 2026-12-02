GOOGLE GEMINI

What this node is for
Official Gemini API (Google AI Studio / Generative Language v1beta) on the v2 agent
model contract (INPUT llm_input → OUTPUT llm_output). operation selects generateContent,
Veo predictLongRunning, LRO poll, or embedContent.

How it works
Thinking models (gemini-2.5 / gemini-3+) auto-get generationConfig.thinkingConfig
{includeThoughts:true, thinkingBudget:-1} unless the caller set one, so thought
summaries stream on the thinking channel. Auth is StudioQuack secret api_key sent as
x-goog-api-key. Image/audio/video/PDF use type file (platform ref-id). Docs:
https://ai.google.dev/gemini-api/docs. Terms: https://ai.google.dev/gemini-api/terms.
Never log api_key. The usual host is https://generativelanguage.googleapis.com. The
api_key setting is sent in the x-goog-api-key header. If timeout_seconds is empty, the
call waits 300 seconds. Each operation does one call. The public Gemini text guide also
describes an Interactions API. This node calls generateContent on
generativelanguage.googleapis.com with the model ids in its settings.

chat
Sends POST
https://generativelanguage.googleapis.com/v1beta/models/{model}:generateContent. This
call needs messages.

generate_image
Sends POST
https://generativelanguage.googleapis.com/v1beta/models/{model}:generateContent. This
call needs messages.

generate_video
Sends POST
https://generativelanguage.googleapis.com/v1beta/models/{model}:predictLongRunning. This
call has no required input fields of its own.

download_video
Sends GET https://generativelanguage.googleapis.com/v1beta/{operation_name}. This call
needs operation_name.

embeddings
Sends POST https://generativelanguage.googleapis.com/v1beta/models/{model}:embedContent.
This call has no required input fields of its own.

Input port: llm_input
This port is required. v2 LLM request so this node can sit on the AI Agent model
FUNCTION port. Shape: {messages, tools?, contents?, generationConfig?, instances?,
operation_name?, file?}. Image/audio/video/PDF use type file (platform ref-id), never
inline bytes. Do not put api_key here.

messages
Conversation for chat / generate_image. Gemini REST field is contents (role user,
model). this node does not remap messages→contents; send contents as well when the
engine does not. Example: [{"role":"user","content":"Hello"}].
This field is optional. The default is an empty object.
Allowed values: an object.

contents
GenerateContentRequest.contents. Prefer this for a faithful REST body.
This field is optional. The default is an empty object.
Allowed values: an object.

tools
Optional functionDeclarations / Google tools. Omit or [] sends no tools. Do not enable
googleSearch unless the operator opts in (separate terms).
This field is optional. The default is an empty list.
Allowed values: a list.

file
Platform file ref-id for multimodal parts (image/audio/video/PDF). Never inline bytes.
This field is optional.
Allowed values: a file.

operation_name
LRO name from generate_video for download_video (GET /v1beta/{operation_name}).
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

systemInstruction
Request-body parameter systemInstruction for operation: chat.
This field is optional.
Allowed values: any text.

generationConfig
Request-body parameter generationConfig for operations: chat, generate_image.
This field is optional.
Allowed values: any text.

safetySettings
Request-body parameter safetySettings for operations: chat, generate_image.
This field is optional.
Allowed values: any text.

toolConfig
Request-body parameter toolConfig for operation: chat.
This field is optional.
Allowed values: any text.

cachedContent
Request-body parameter cachedContent for operation: chat.
This field is optional.
Allowed values: any text.

instances
Request-body parameter instances for operation: generate_video.
This field is optional.
Allowed values: a list.

parameters
Request-body parameter parameters for operation: generate_video.
This field is optional.
Allowed values: an object.

prompt
Request-body parameter prompt for operation: generate_video.
This field is optional.
Allowed values: any text.

content
Request-body parameter content for operation: embeddings.
This field is optional.
Allowed values: any text.

embedContentConfig
Embedding options object for operation embeddings, sent as body field embedContentConfig
(replaces the deprecated top-level taskType / title / outputDimensionality). Keys:
taskType (RETRIEVAL_QUERY, RETRIEVAL_DOCUMENT, SEMANTIC_SIMILARITY, CLASSIFICATION,
CLUSTERING, QUESTION_ANSWERING, FACT_VERIFICATION, CODE_RETRIEVAL_QUERY), title (only
with RETRIEVAL_DOCUMENT), outputDimensionality (integer), autoTruncate (boolean).
Example:
{"taskType":"RETRIEVAL_DOCUMENT","title":"Handbook","outputDimensionality":768}.
This field is optional. The default is an empty object.
Allowed values: an object.

Output port: llm_output
This port is required. v2 LLM response envelope. Success includes status/data from this
node. Errors raise a BPMN error for the error boundary event (INVALID_INPUT,
AUTH_FAILED, RATE_LIMITED, HTTP_status, REQUEST_FAILED); secrets are redacted.

status
ok on HTTP 2xx. Absent on failure.
This field is optional.
Allowed values: any text.

data
Parsed Gemini JSON (GenerateContentResponse, Operation, or EmbedContentResponse).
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
Official Gemini verb. EXACT values: chat, generate_image, generate_video,
download_video, embeddings. Default chat = POST /v1beta/models/{model}:generateContent.
This setting is required. The default is chat.
Allowed values: chat, generate_image, generate_video, download_video, or embeddings.

API Key
Stored name: api_key. Google AI Studio API key. Sent as header x-goog-api-key.
StudioQuack secret binding only. Never logged. Empty → error 'api_key is required'.
This setting is required.
Allowed values: a secret value.

Model
Model id in the URL path (models/{model}). Default gemini-3.7-flash (latest stable
Flash). Chat: gemini-3.7-flash, gemini-3.6-flash, gemini-3.5-flash,
gemini-3.5-flash-lite, gemini-3.1-flash-lite, gemini-3.1-pro-preview,
gemini-3-flash-preview; previous gemini-2.5-flash / gemini-2.5-pro /
gemini-2.5-flash-lite (shutdown 2026-10-16). Image: gemini-3.1-flash-image (Nano Banana
2), gemini-3.1-flash-lite-image, gemini-3-pro-image, gemini-2.5-flash-image. Video:
veo-3.1-generate-preview / veo-3.1-lite-generate-preview. Embeddings:
gemini-embedding-2-preview / gemini-embedding-001. Verify live list in AI Studio. Docs:
https://ai.google.dev/gemini-api/docs/models .
This setting is optional. The default is gemini-3.7-flash.
Allowed values: gemini-3.7-flash, gemini-3.6-flash, gemini-3.5-flash,
gemini-3.5-flash-lite, gemini-3.1-flash-lite, gemini-3.1-pro-preview,
gemini-3-flash-preview, gemini-2.5-flash, gemini-2.5-pro, gemini-2.5-flash-lite,
gemini-3.1-flash-image, gemini-3.1-flash-lite-image, gemini-3-pro-image,
gemini-2.5-flash-image, veo-3.1-generate-preview, veo-3.1-lite-generate-preview,
gemini-embedding-2-preview, or gemini-embedding-001.

Generationconfig
Request-body parameter generationConfig for operations: chat, generate_image.
This setting is optional.
Allowed values: any text.

Messages
Conversation for chat / generate_image. Gemini REST field is contents (role user,
model). this node does not remap messages→contents; send contents as well when the
engine does not. Example: [{"role":"user","content":"Hello"}].
This setting is optional.
Allowed values: an object.

Cachedcontent
Request-body parameter cachedContent for operation: chat.
This setting is optional.
Allowed values: any text.

Contents
GenerateContentRequest.contents. Prefer this for a faithful REST body.
This setting is optional.
Allowed values: an object.

Systeminstruction
Request-body parameter systemInstruction for operation: chat.
This setting is optional.
Allowed values: any text.

Tools
Optional functionDeclarations / Google tools. Omit or [] sends no tools. Do not enable
googleSearch unless the operator opts in (separate terms).
This setting is optional.
Allowed values: a list.

Safetysettings
Request-body parameter safetySettings for operations: chat, generate_image.
This setting is optional.
Allowed values: any text.

Toolconfig
Request-body parameter toolConfig for operation: chat.
This setting is optional.
Allowed values: any text.

Parameters
Request-body parameter parameters for operation: generate_video.
This setting is optional.
Allowed values: an object.

Instances
Request-body parameter instances for operation: generate_video.
This setting is optional.
Allowed values: a list.

Prompt
Request-body parameter prompt for operation: generate_video.
This setting is optional.
Allowed values: any text.

Operation Name
Stored name: operation_name. LRO name from generate_video for download_video (GET
/v1beta/{operation_name}).
This setting is optional.
Allowed values: any text.

Content
Request-body parameter content for operation: embeddings.
This setting is optional.
Allowed values: any text.

Embedcontentconfig
Embedding options object for operation embeddings, sent as body field embedContentConfig
(replaces the deprecated top-level taskType / title / outputDimensionality). Keys:
taskType (RETRIEVAL_QUERY, RETRIEVAL_DOCUMENT, SEMANTIC_SIMILARITY, CLASSIFICATION,
CLUSTERING, QUESTION_ANSWERING, FACT_VERIFICATION, CODE_RETRIEVAL_QUERY), title (only
with RETRIEVAL_DOCUMENT), outputDimensionality (integer), autoTruncate (boolean).
Example:
{"taskType":"RETRIEVAL_DOCUMENT","title":"Handbook","outputDimensionality":768}.
This setting is optional.
Allowed values: an object.

Timeout (seconds)
Stored name: timeout_seconds. HTTP timeout. Default 300. Floor 1. Video LRO may need
600.
This setting is optional. The default is 300.
Allowed values: a number.

Stream
Purpose: controls whether Google Gemini requests a streamed completion and fans live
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
