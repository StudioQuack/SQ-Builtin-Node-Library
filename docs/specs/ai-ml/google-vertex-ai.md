GOOGLE VERTEX AI

What this node is for
Official Vertex AI / Agent Platform REST v1 on aiplatform.googleapis.com (INPUT
llm_input → OUTPUT llm_output). operation selects generateContent, embedContent, or
Predict.

How it works
Auth is operator-supplied OAuth access_token (Bearer). this node cannot sign
service-account JSON. Image/video/PDF use type file (platform ref-id). Docs:
https://cloud.google.com/vertex-ai/docs/reference/rest/v1/projects.locations.publishers.models/generateContent.
Terms: https://cloud.google.com/terms. Never log access_token. The usual host is
https://aiplatform.googleapis.com. The access_token setting is sent in the Authorization
header as a bearer token. If timeout_seconds is empty, the call waits 300 seconds. Each
operation does one call. The public Vertex AI inference page describes generateContent
for Gemini. This node calls generateContent, embedContent, and predict with the model
ids in its settings.

chat
Sends POST
https://aiplatform.googleapis.com/v1/projects/{project}/locations/{location}/publishers/{publisher}/models/{model}:generateContent.
This call needs messages.

embeddings
Sends POST
https://aiplatform.googleapis.com/v1/projects/{project}/locations/{location}/publishers/{publisher}/models/{model}:embedContent.
This call has no required input fields of its own.

predict
Sends POST
https://aiplatform.googleapis.com/v1/projects/{project}/locations/{location}/publishers/{publisher}/models/{model}:predict.
This call needs instances.

Input port: llm_input
This port is required. v2 LLM request so this node can sit on the AI Agent model
FUNCTION port. Shape: {messages, contents?, tools?, instances?, parameters?, file?}.
Multimodal parts use type file (platform ref-id) or gs:// URIs. Do not put access_token
here.

messages
Conversation for operation=chat. Vertex REST field is contents (role user, model). this
node does not remap. Example: [{"role":"user","content":"Hello"}].
This field is optional. The default is an empty object.
Allowed values: an object.

contents
GenerateContentRequest.contents for a faithful REST body.
This field is optional. The default is an empty object.
Allowed values: an object.

tools
Optional function declarations. Omit or [] sends no tools.
This field is optional. The default is an empty list.
Allowed values: a list.

instances
PredictRequest.instances for operation=predict. No raw file bytes, text or gs:// URIs.
This field is optional. The default is an empty list.
Allowed values: a list.

file
Platform file ref-id for multimodal generateContent parts. Never inline bytes.
This field is optional.
Allowed values: a file.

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
Request-body parameter generationConfig for operation: chat.
This field is optional.
Allowed values: any text.

safetySettings
Request-body parameter safetySettings for operation: chat.
This field is optional.
Allowed values: any text.

toolConfig
Request-body parameter toolConfig for operation: chat.
This field is optional.
Allowed values: any text.

labels
Request-body parameter labels for operation: chat.
This field is optional.
Allowed values: any text.

cachedContent
Request-body parameter cachedContent for operation: chat.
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

parameters
Request-body parameter parameters for operation: predict.
This field is optional.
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
Parsed Vertex JSON (GenerateContentResponse, EmbedContentResponse, or PredictResponse).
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
Official Vertex verb. EXACT values: chat, embeddings, predict. Default chat = POST
…/models/{model}:generateContent.
This setting is required. The default is chat.
Allowed values: chat, embeddings, or predict.

Access token
Stored name: access_token. GCP OAuth 2.0 access token (cloud-platform). Sent as
Authorization Bearer. Mint with gcloud or your SA outside this node, this node cannot
sign service-account JSON. Never logged. Empty → error 'access_token is required'. Keep
it as a secret. Do not put it on the input.
This setting is required.
Allowed values: a secret value.

Project
GCP project id (path). Required for every operation.
This setting is required.
Allowed values: any text.

Location
Region in the resource path (e.g. us-central1). Must match model availability.
This setting is required. The default is us-central1.
Allowed values: any text.

Publisher
Path publishers/{publisher}. Default google.
This setting is optional. The default is google.
Allowed values: any text.

Model
Model id without publishers/ prefix. Default gemini-3.7-flash (current Vertex / Agent
Platform Flash). Same Gemini 3.x ids as the Gemini API: gemini-3.7-flash,
gemini-3.6-flash, gemini-3.5-flash, gemini-3.5-flash-lite, gemini-3.1-pro-preview.
gemini-2.5-flash / gemini-2.5-pro retire 2026-10-20. Verify live Model Garden list.
Docs: https://docs.cloud.google.com/gemini-enterprise-agent-platform/resources/locations
.
This setting is optional. The default is gemini-3.7-flash.
Allowed values: gemini-3.7-flash, gemini-3.6-flash, gemini-3.5-flash,
gemini-3.5-flash-lite, gemini-3.1-flash-lite, gemini-3.1-pro-preview,
gemini-3-flash-preview, gemini-2.5-flash, gemini-2.5-pro, gemini-2.5-flash-lite,
gemini-3.1-flash-image, or gemini-3-pro-image.

Generationconfig
Request-body parameter generationConfig for operation: chat.
This setting is optional.
Allowed values: any text.

Messages
Conversation for operation=chat. Vertex REST field is contents (role user, model). this
node does not remap. Example: [{"role":"user","content":"Hello"}].
This setting is optional.
Allowed values: an object.

Cachedcontent
Request-body parameter cachedContent for operation: chat.
This setting is optional.
Allowed values: any text.

Contents
GenerateContentRequest.contents for a faithful REST body.
This setting is optional.
Allowed values: an object.

Systeminstruction
Request-body parameter systemInstruction for operation: chat.
This setting is optional.
Allowed values: any text.

Tools
Optional function declarations. Omit or [] sends no tools.
This setting is optional.
Allowed values: a list.

Safetysettings
Request-body parameter safetySettings for operation: chat.
This setting is optional.
Allowed values: any text.

Toolconfig
Request-body parameter toolConfig for operation: chat.
This setting is optional.
Allowed values: any text.

Labels
Request-body parameter labels for operation: chat.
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

Content
Request-body parameter content for operation: embeddings.
This setting is optional.
Allowed values: any text.

Instances
PredictRequest.instances for operation=predict. No raw file bytes, text or gs:// URIs.
This setting is optional.
Allowed values: a list.

Parameters
Request-body parameter parameters for operation: predict.
This setting is optional.
Allowed values: an object.

Timeout (seconds)
Stored name: timeout_seconds. HTTP timeout. Default 300. Floor 1.
This setting is optional. The default is 300.
Allowed values: a number.

Stream
Purpose: controls whether Google Vertex AI requests a streamed completion and fans live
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
