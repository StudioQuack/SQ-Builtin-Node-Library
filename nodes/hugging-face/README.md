HUGGING FACE

What this node is for

This node calls Hugging Face inference for chat, embeddings, and a general inference request, and it can search models and datasets. Calls go to router.huggingface.co. Auth is StudioQuack secret api_token (hf_…) sent as Bearer.

How it works

The node calls https://router.huggingface.co. The access token in settings is sent as a Bearer authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port.

chat
Sends POST https://router.huggingface.co/v1/chat/completions. You must send messages.

embeddings
Sends POST https://router.huggingface.co/{provider}/models/{model}. You must send model.

inference
Sends POST https://router.huggingface.co/{provider}/models/{model}. You must send model.

models_search
Sends GET https://router.huggingface.co/api/models. No input field is required beyond the settings.

datasets_search
Sends GET https://router.huggingface.co/api/datasets. No input field is required beyond the settings.

Input port: llm_input

This port is required. Send one object. v2 LLM request so this node can sit on the AI Agent model FUNCTION port. Shape: {messages, tools?, stream?, model?, inputs?, search?, file?}. Media use type file (platform ref-id). Do not put api_token here.

messages
Conversation for operation=chat. List of {role, content}. VLMs may include image_url parts. Image sources use type file. Example: [{"role":"user","content":"Hello"}].
Optional. Object. Required when you run chat.
Allowed values: One object. Leave it empty to omit it.

inputs
Feature-extraction / generic inference payload (string, string[], or task JSON). Used by embeddings and inference.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

search
Hub substring for models_search / datasets_search.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

file
a stored file reference for VL chat or inference image tasks. Never inline bytes.
Optional. File reference.
Allowed values: A file reference the product already stores, not the raw file bytes. Leave it empty to omit it.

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

tools
The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. List.
Allowed values: A list. Leave it empty to omit it.

tool_choice
The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

temperature
The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

top_p
The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

max_tokens
The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

frequency_penalty
The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

presence_penalty
The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

stop
The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

seed
The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

response_format
The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

logprobs
The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

top_logprobs
The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

input
The node sends it in the JSON body for embeddings. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

normalize
The node sends it in the JSON body for embeddings. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

prompt_name
The node sends it in the JSON body for embeddings. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

truncate
The node sends it in the JSON body for embeddings. Leave it blank to omit it.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

truncation_direction
The node sends it in the JSON body for embeddings. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

parameters
The node sends it in the JSON body for inference. Leave it blank to omit it.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

author
The node sends it in the query string for models_search or datasets_search. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

filter
The node sends it in the query string for models_search or datasets_search. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

sort
The node sends it in the query string for models_search or datasets_search. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

direction
The node sends it in the query string for models_search or datasets_search. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

limit
How many records to return. The node sends it in the query string for models_search or datasets_search. Leave it blank to omit it.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

full
The node sends it in the query string for models_search or datasets_search. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: llm_output

This port is required. You receive one object. v2 LLM response envelope. Success includes status/data from the connector. HTTP 403 gated then accept the license on huggingface.co/id. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
ok on HTTP 2xx. Absent on failure.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

data
Parsed Hugging Face JSON (chat, embeddings, inference, or Hub list).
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
Stored as operation. Official Hugging Face verb. EXACT values: chat or embeddings or inference or models_search or datasets_search. Default chat = POST router /v1/chat/completions.
Required. Choice. Default is chat.
Allowed values: chat, embeddings, inference, models_search, or datasets_search.

API token
Hugging Face user access token (hf_…) with Inference Providers permission. Sent as Authorization: Bearer. StudioQuack secret binding only. Never logged. Empty then error 'api_token is required'.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Model
Stored as model. Hub id org/name. Chat may append :fastest / :cheapest / :providerName (official routing suffix). Options are curated examples only, the Hub catalog is unbounded. Verify at https://huggingface.co/docs/inference-providers . Docs: https://huggingface.co/docs/api-inference .
Optional. Text. Required when you run embeddings or inference.
Allowed values: Qwen/Qwen3.5-9B, deepseek-ai/DeepSeek-V4-Pro, moonshotai/Kimi-K3, meta-llama/Llama-3.3-70B-Instruct, or openai/gpt-oss-120b.

Provider
Inference Providers id for embeddings/inference path /{provider}/models/{model}. Default hf-inference. Chat: prefer model suffix over this field. Verify live providers page before relying on a name.
Optional. Text. Default is hf-inference.
Allowed values: Text this field accepts. Leave it empty to omit it.

Temperature
Stored as temperature. The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Response Format
Stored as response_format. The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Messages
Stored as messages. Conversation for operation=chat. List of {role, content}. VLMs may include image_url parts. Image sources use type file. Example: [{"role":"user","content":"Hello"}].
Optional. Object. Required when you run chat.
Allowed values: One object. Leave it empty to omit it.

Seed
Stored as seed. The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Stop
Stored as stop. The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

Logprobs
Stored as logprobs. The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Max Tokens
Stored as max_tokens. The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Tool Choice
Stored as tool_choice. The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Frequency Penalty
Stored as frequency_penalty. The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Tools
Stored as tools. The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. List.
Allowed values: A list. Leave it empty to omit it.

Presence Penalty
Stored as presence_penalty. The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Top P
Stored as top_p. The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Top Logprobs
Stored as top_logprobs. The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Input
Stored as input. The node sends it in the JSON body for embeddings. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Prompt Name
Stored as prompt_name. The node sends it in the JSON body for embeddings. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Truncate
Stored as truncate. The node sends it in the JSON body for embeddings. Leave it blank to omit it.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

Normalize
Stored as normalize. The node sends it in the JSON body for embeddings. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Inputs
Stored as inputs. Feature-extraction / generic inference payload (string, string[], or task JSON). Used by embeddings and inference.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

Truncation Direction
Stored as truncation_direction. The node sends it in the JSON body for embeddings. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Parameters
Stored as parameters. The node sends it in the JSON body for inference. Leave it blank to omit it.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

Direction
Stored as direction. The node sends it in the query string for models_search or datasets_search. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Full
Stored as full. The node sends it in the query string for models_search or datasets_search. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Filter
Stored as filter. The node sends it in the query string for models_search or datasets_search. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Sort
Stored as sort. The node sends it in the query string for models_search or datasets_search. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Limit
Stored as limit. How many records to return. The node sends it in the query string for models_search or datasets_search. Leave it blank to omit it.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

Author
Stored as author. The node sends it in the query string for models_search or datasets_search. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Search
Hub substring for models_search / datasets_search.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Timeout (seconds)
Stored as timeout_seconds. HTTP timeout. Default 300. Floor 1. Cold hf-inference models can 503/504 while loading.
Optional. Number. Default is 300.
Allowed values: A number. Leave it empty to omit it.

Stream
Purpose: controls whether Hugging Face requests a streamed completion and fans live deltas through helper emitPartial. Canonical flag. When true the node POSTs stream:true, parses SSE data: lines, emitPartial("thinking", delta) for reasoning/thinking and emitPartial("answer", delta) for content; thoughts also appear on llm_output.result.thoughts / thinking; finish_reason, usage and tool_calls are assembled at the end. Accepted: select true or false. Default: true. Invalid/blank then true. Example: true.
Optional. Choice. Default is true.
Allowed values: true or false.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
