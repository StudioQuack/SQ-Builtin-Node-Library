GOOGLE GEMINI

What this node is for

This node calls the Gemini API for a chat reply, embeddings, an image, or a video job. Connect it where a workflow needs that model. operation selects generateContent, Veo predictLongRunning, LRO poll, or embedContent.

How it works

The node calls https://generativelanguage.googleapis.com. The credential in settings is sent in the x-goog-api-key header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port.

chat
Sends POST https://generativelanguage.googleapis.com/v1beta/models/{model}:generateContent. You must send messages.

generate_image
Sends POST https://generativelanguage.googleapis.com/v1beta/models/{model}:generateContent. You must send messages.

generate_video
Sends POST https://generativelanguage.googleapis.com/v1beta/models/{model}:predictLongRunning. No input field is required beyond the settings.

download_video
Sends GET https://generativelanguage.googleapis.com/v1beta/{operation_name}. You must send operation_name.

embeddings
Sends POST https://generativelanguage.googleapis.com/v1beta/models/{model}:embedContent. No input field is required beyond the settings.

Input port: llm_input

This port is required. Send one object. v2 LLM request so this node can sit on the AI Agent model FUNCTION port. Shape: {messages, tools?, contents?, generationConfig?, instances?, operation_name?, file?}. Image/audio/video/PDF use type file (platform ref-id), never inline bytes. Do not put api_key here.

messages
Conversation for chat / generate_image. Gemini REST field is contents (role user or model). the connector does not remap messages then contents; send contents as well when the engine does not. Example: [{"role":"user","content":"Hello"}].
Optional. Object. Required when you run chat or generate_image.
Allowed values: One object. Leave it empty to omit it.

contents
GenerateContentRequest.contents. Prefer this for a faithful REST body.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

tools
Optional functionDeclarations / Google tools. Omit or [] sends no tools. Do not enable googleSearch unless the operator opts in (separate terms).
Optional. List.
Allowed values: A list. Leave it empty to omit it.

file
a stored file reference for multimodal parts (image/audio/video/PDF). Never inline bytes.
Optional. File reference.
Allowed values: A file reference the product already stores, not the raw file bytes. Leave it empty to omit it.

operation_name
LRO name from generate_video for download_video (GET /v1beta/{operation_name}).
Optional. Text. Required when you run download_video.
Allowed values: Text this field accepts. Leave it empty to omit it.

inputFiles
user-uploaded files and voice clips for the model Send a stored file reference, not the raw bytes.
Optional. File reference.
Allowed values: A file reference the product already stores, not the raw file bytes. Leave it empty to omit it.

kind
On each item in inputFiles, file kind: image, document, audio, or video.
Optional. Choice.
Allowed values: image, document, audio, or video.

mime_type
On each item in inputFiles, rFC 1521 media type, e.g. application/pdf, image/png
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

source
On each item in inputFiles, how the payload is carried: base64 or url.
Optional. Choice.
Allowed values: base64 or url.

data
On each item in inputFiles, base64-encoded payload (when source=base64) or absolute URL (when source=url)
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

name
On each item in inputFiles, original filename, surfaced as the upload name
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

systemInstruction
The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

generationConfig
The node sends it in the JSON body for chat or generate_image. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

safetySettings
The node sends it in the JSON body for chat or generate_image. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

toolConfig
The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

cachedContent
The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

instances
The node sends it in the JSON body for generate_video. Leave it blank to omit it.
Optional. List.
Allowed values: A list. Leave it empty to omit it.

parameters
The node sends it in the JSON body for generate_video. Leave it blank to omit it.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

prompt
The node sends it in the JSON body for generate_video. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

content
The node sends it in the JSON body for embeddings. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

embedContentConfig
Embedding options object for operation embeddings, sent as body field embedContentConfig (replaces the deprecated top-level taskType / title / outputDimensionality). Keys: taskType (RETRIEVAL_QUERY or RETRIEVAL_DOCUMENT or SEMANTIC_SIMILARITY or CLASSIFICATION or CLUSTERING or QUESTION_ANSWERING or FACT_VERIFICATION or CODE_RETRIEVAL_QUERY), title (only with RETRIEVAL_DOCUMENT), outputDimensionality (integer), autoTruncate (boolean). Example: {"taskType":"RETRIEVAL_DOCUMENT","title":"Handbook","outputDimensionality":768}.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

Output port: llm_output

This port is required. You receive one object. v2 LLM response envelope. Success includes status/data from the connector. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
ok on HTTP 2xx. Absent on failure.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

data
Parsed Gemini JSON (GenerateContentResponse, Operation, or EmbedContentResponse).
Present when the result includes it. Object.
Allowed values: One object.

result
canonical assistant payload {role,content,tool_calls?,output_files?,…}
Present when the result includes it. Object.
Allowed values: One object.

outputFiles
files produced by the model, e.g. generated images/audio This is a stored file reference, not the raw bytes.
Present when the result includes it. File reference.
Allowed values: A file reference the product already stores, not the raw file bytes.

kind
On each item in outputFiles, file kind: image, document, audio, or video.
Present when the result includes it. Choice.
Allowed values: image, document, audio, or video.

mime_type
On each item in outputFiles, rFC 1521 media type, e.g. application/pdf, image/png
Present when the result includes it. Text.
Allowed values: Text this field accepts.

source
On each item in outputFiles, how the payload is carried: base64 or url.
Present when the result includes it. Choice.
Allowed values: base64 or url.

outputFiles.data
On each item in outputFiles, base64-encoded payload (when source=base64) or absolute URL (when source=url)
Present when the result includes it. Text.
Allowed values: Text this field accepts.

name
On each item in outputFiles, original filename, surfaced as the upload name
Present when the result includes it. Text.
Allowed values: Text this field accepts.

Settings

Operation
Stored as operation. Official Gemini verb. EXACT values: chat or generate_image or generate_video or download_video or embeddings. Default chat = POST /v1beta/models/{model}:generateContent.
Required. Choice. Default is chat.
Allowed values: chat, generate_image, generate_video, download_video, or embeddings.

API Key
Google AI Studio API key. Sent as header x-goog-api-key. StudioQuack secret binding only. Never logged. Empty then error 'api_key is required'.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Model
Model id in the URL path (models/{model}). Default gemini-3.7-flash (latest stable Flash). Chat: gemini-3.7-flash, gemini-3.6-flash, gemini-3.5-flash, gemini-3.5-flash-lite, gemini-3.1-flash-lite, gemini-3.1-pro-preview, gemini-3-flash-preview; previous gemini-2.5-flash / gemini-2.5-pro / gemini-2.5-flash-lite (shutdown 2026-10-16). Image: gemini-3.1-flash-image (Nano Banana 2), gemini-3.1-flash-lite-image, gemini-3-pro-image, gemini-2.5-flash-image. Video: veo-3.1-generate-preview / veo-3.1-lite-generate-preview. Embeddings: gemini-embedding-2-preview / gemini-embedding-001. Verify live list in AI Studio. Docs: https://ai.google.dev/gemini-api/docs/models .
Optional. Text. Default is gemini-3.7-flash.
Allowed values: gemini-3.7-flash, gemini-3.6-flash, gemini-3.5-flash, gemini-3.5-flash-lite, gemini-3.1-flash-lite, gemini-3.1-pro-preview, gemini-3-flash-preview, gemini-2.5-flash, gemini-2.5-pro, gemini-2.5-flash-lite, gemini-3.1-flash-image, gemini-3.1-flash-lite-image, gemini-3-pro-image, gemini-2.5-flash-image, veo-3.1-generate-preview, veo-3.1-lite-generate-preview, gemini-embedding-2-preview, or gemini-embedding-001.

Generationconfig
Stored as generationConfig. The node sends it in the JSON body for chat or generate_image. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Messages
Conversation for chat / generate_image. Gemini REST field is contents (role user or model). the connector does not remap messages then contents; send contents as well when the engine does not. Example: [{"role":"user","content":"Hello"}].
Optional. Object. Required when you run chat or generate_image.
Allowed values: One object. Leave it empty to omit it.

Cachedcontent
Stored as cachedContent. The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Contents
GenerateContentRequest.contents. Prefer this for a faithful REST body.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

Systeminstruction
Stored as systemInstruction. The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Tools
Optional functionDeclarations / Google tools. Omit or [] sends no tools. Do not enable googleSearch unless the operator opts in (separate terms).
Optional. List.
Allowed values: A list. Leave it empty to omit it.

Safetysettings
Stored as safetySettings. The node sends it in the JSON body for chat or generate_image. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Toolconfig
Stored as toolConfig. The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Parameters
Stored as parameters. The node sends it in the JSON body for generate_video. Leave it blank to omit it.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

Instances
Stored as instances. The node sends it in the JSON body for generate_video. Leave it blank to omit it.
Optional. List.
Allowed values: A list. Leave it empty to omit it.

Prompt
Stored as prompt. The node sends it in the JSON body for generate_video. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Operation Name
LRO name from generate_video for download_video (GET /v1beta/{operation_name}).
Optional. Text. Required when you run download_video.
Allowed values: Text this field accepts. Leave it empty to omit it.

Content
Stored as content. The node sends it in the JSON body for embeddings. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Embedcontentconfig
Embedding options object for operation embeddings, sent as body field embedContentConfig (replaces the deprecated top-level taskType / title / outputDimensionality). Keys: taskType (RETRIEVAL_QUERY or RETRIEVAL_DOCUMENT or SEMANTIC_SIMILARITY or CLASSIFICATION or CLUSTERING or QUESTION_ANSWERING or FACT_VERIFICATION or CODE_RETRIEVAL_QUERY), title (only with RETRIEVAL_DOCUMENT), outputDimensionality (integer), autoTruncate (boolean). Example: {"taskType":"RETRIEVAL_DOCUMENT","title":"Handbook","outputDimensionality":768}.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

Timeout (seconds)
Stored as timeout_seconds. HTTP timeout. Default 300. Floor 1. Video LRO may need 600.
Optional. Number. Default is 300.
Allowed values: A number. Leave it empty to omit it.

Stream
Purpose: controls whether Google Gemini requests a streamed completion and fans live deltas through helper emitPartial. Canonical flag. When true the node POSTs stream:true, parses SSE data: lines, emitPartial("thinking", delta) for reasoning/thinking and emitPartial("answer", delta) for content; thoughts also appear on llm_output.result.thoughts / thinking; finish_reason, usage and tool_calls are assembled at the end. Accepted: select true or false. Default: true. Invalid/blank then true. Example: true.
Optional. Choice. Default is true.
Allowed values: true or false.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
