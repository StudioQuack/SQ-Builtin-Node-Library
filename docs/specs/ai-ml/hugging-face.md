HUGGING FACE

What this node is for
Official Hugging Face Inference Providers (router) + Hub search on the v2 agent model
contract (INPUT llm_input → OUTPUT llm_output). operation selects chat (POST router
/v1/chat/completions), embeddings, inference, models_search, or datasets_search.

How it works
Auth is StudioQuack secret api_token (hf_…) sent as Bearer. Respect gated model cards.
Docs: https://huggingface.co/docs/inference-providers/en/index. Terms:
https://huggingface.co/terms-of-service. Never log api_token. The usual host is
https://router.huggingface.co. The api_token setting is sent in the Authorization header
as a bearer token. If timeout_seconds is empty, the call waits 300 seconds. Each
operation does one call.

chat
Sends POST https://router.huggingface.co/v1/chat/completions. This call needs messages.

embeddings
Sends POST https://router.huggingface.co/{provider}/models/{model}. This call needs
model.

inference
Sends POST https://router.huggingface.co/{provider}/models/{model}. This call needs
model.

models_search
Sends GET https://router.huggingface.co/api/models. This call has no required input
fields of its own.

datasets_search
Sends GET https://router.huggingface.co/api/datasets. This call has no required input
fields of its own.

Input port: llm_input
This port is required. v2 LLM request so this node can sit on the AI Agent model
FUNCTION port. Shape: {messages, tools?, stream?, model?, inputs?, search?, file?}.
Media use type file (platform ref-id). Do not put api_token here.

messages
Conversation for operation=chat. List of {role, content}. VLMs may include image_url
parts. Image sources use type file. Example: [{"role":"user","content":"Hello"}].
This field is optional. The default is an empty object.
Allowed values: an object.

inputs
Feature-extraction / generic inference payload (string, string[], or task JSON). Used by
embeddings and inference.
This field is optional. The default is an empty object.
Allowed values: an object.

search
Hub substring for models_search / datasets_search.
This field is optional.
Allowed values: any text.

file
Platform file ref-id for VL chat or inference image tasks. Never inline bytes.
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

tools
Request-body parameter tools for operation: chat.
This field is optional.
Allowed values: a list.

tool_choice
Request-body parameter tool_choice for operation: chat.
This field is optional.
Allowed values: any text.

temperature
Request-body parameter temperature for operation: chat.
This field is optional.
Allowed values: any text.

top_p
Request-body parameter top_p for operation: chat.
This field is optional.
Allowed values: any text.

max_tokens
Request-body parameter max_tokens for operation: chat.
This field is optional.
Allowed values: any text.

frequency_penalty
Request-body parameter frequency_penalty for operation: chat.
This field is optional.
Allowed values: any text.

presence_penalty
Request-body parameter presence_penalty for operation: chat.
This field is optional.
Allowed values: any text.

stop
Request-body parameter stop for operation: chat.
This field is optional.
Allowed values: a number.

seed
Request-body parameter seed for operation: chat.
This field is optional.
Allowed values: any text.

response_format
Request-body parameter response_format for operation: chat.
This field is optional.
Allowed values: any text.

logprobs
Request-body parameter logprobs for operation: chat.
This field is optional.
Allowed values: any text.

top_logprobs
Request-body parameter top_logprobs for operation: chat.
This field is optional.
Allowed values: any text.

input
Request-body parameter input for operation: embeddings.
This field is optional.
Allowed values: any text.

normalize
Request-body parameter normalize for operation: embeddings.
This field is optional.
Allowed values: any text.

prompt_name
Request-body parameter prompt_name for operation: embeddings.
This field is optional.
Allowed values: any text.

truncate
Request-body parameter truncate for operation: embeddings.
This field is optional.
Allowed values: a number.

truncation_direction
Request-body parameter truncation_direction for operation: embeddings.
This field is optional.
Allowed values: any text.

parameters
Request-body parameter parameters for operation: inference.
This field is optional.
Allowed values: an object.

author
Query-string parameter author for operations: models_search, datasets_search.
This field is optional.
Allowed values: any text.

filter
Query-string parameter filter for operations: models_search, datasets_search.
This field is optional.
Allowed values: any text.

sort
Query-string parameter sort for operations: models_search, datasets_search.
This field is optional.
Allowed values: any text.

direction
Query-string parameter direction for operations: models_search, datasets_search.
This field is optional.
Allowed values: any text.

limit
Query-string parameter limit for operations: models_search, datasets_search.
This field is optional.
Allowed values: a number.

full
Query-string parameter full for operations: models_search, datasets_search.
This field is optional.
Allowed values: any text.

Output port: llm_output
This port is required. v2 LLM response envelope. Success includes status/data from this
node. HTTP 403 gated → accept the license on huggingface.co/ID. Errors raise a BPMN
error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED,
HTTP_status, REQUEST_FAILED); secrets are redacted.

status
ok on HTTP 2xx. Absent on failure.
This field is optional.
Allowed values: any text.

data
Parsed Hugging Face JSON (chat, embeddings, inference, or Hub list).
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
Official Hugging Face verb. EXACT values: chat, embeddings, inference, models_search,
datasets_search. Default chat = POST router /v1/chat/completions.
This setting is required. The default is chat.
Allowed values: chat, embeddings, inference, models_search, or datasets_search.

API token
Stored name: api_token. Hugging Face user access token (hf_…) with Inference Providers
permission. Sent as Authorization: Bearer. StudioQuack secret binding only. Never
logged. Empty → error 'api_token is required'.
This setting is required.
Allowed values: a secret value.

Model
Hub id org/name. Chat may append :fastest / :cheapest / :providerName (official routing
suffix). Options are curated examples only, the Hub catalog is unbounded. Verify at
https://huggingface.co/docs/inference-providers . Docs:
https://huggingface.co/docs/api-inference .
This setting is optional.
Allowed values: Qwen/Qwen3.5-9B, deepseek-ai/DeepSeek-V4-Pro, moonshotai/Kimi-K3,
meta-llama/Llama-3.3-70B-Instruct, or openai/gpt-oss-120b.

Provider
Inference Providers id for embeddings/inference path /{provider}/models/{model}. Default
hf-inference. Chat: prefer model suffix over this field. Verify live providers page
before relying on a name.
This setting is optional. The default is hf-inference.
Allowed values: any text.

Temperature
Request-body parameter temperature for operation: chat.
This setting is optional.
Allowed values: any text.

Response Format
Stored name: response_format. Request-body parameter response_format for operation:
chat.
This setting is optional.
Allowed values: any text.

Messages
Conversation for operation=chat. List of {role, content}. VLMs may include image_url
parts. Image sources use type file. Example: [{"role":"user","content":"Hello"}].
This setting is optional.
Allowed values: an object.

Seed
Request-body parameter seed for operation: chat.
This setting is optional.
Allowed values: any text.

Stop
Request-body parameter stop for operation: chat.
This setting is optional.
Allowed values: a number.

Logprobs
Request-body parameter logprobs for operation: chat.
This setting is optional.
Allowed values: any text.

Max Tokens
Stored name: max_tokens. Request-body parameter max_tokens for operation: chat.
This setting is optional.
Allowed values: any text.

Tool Choice
Stored name: tool_choice. Request-body parameter tool_choice for operation: chat.
This setting is optional.
Allowed values: any text.

Frequency Penalty
Stored name: frequency_penalty. Request-body parameter frequency_penalty for operation:
chat.
This setting is optional.
Allowed values: any text.

Tools
Request-body parameter tools for operation: chat.
This setting is optional.
Allowed values: a list.

Presence Penalty
Stored name: presence_penalty. Request-body parameter presence_penalty for operation:
chat.
This setting is optional.
Allowed values: any text.

Top P
Stored name: top_p. Request-body parameter top_p for operation: chat.
This setting is optional.
Allowed values: any text.

Top Logprobs
Stored name: top_logprobs. Request-body parameter top_logprobs for operation: chat.
This setting is optional.
Allowed values: any text.

Input
Request-body parameter input for operation: embeddings.
This setting is optional.
Allowed values: any text.

Prompt Name
Stored name: prompt_name. Request-body parameter prompt_name for operation: embeddings.
This setting is optional.
Allowed values: any text.

Truncate
Request-body parameter truncate for operation: embeddings.
This setting is optional.
Allowed values: a number.

Normalize
Request-body parameter normalize for operation: embeddings.
This setting is optional.
Allowed values: any text.

Inputs
Feature-extraction / generic inference payload (string, string[], or task JSON). Used by
embeddings and inference.
This setting is optional.
Allowed values: an object.

Truncation Direction
Stored name: truncation_direction. Request-body parameter truncation_direction for
operation: embeddings.
This setting is optional.
Allowed values: any text.

Parameters
Request-body parameter parameters for operation: inference.
This setting is optional.
Allowed values: an object.

Direction
Query-string parameter direction for operations: models_search, datasets_search.
This setting is optional.
Allowed values: any text.

Full
Query-string parameter full for operations: models_search, datasets_search.
This setting is optional.
Allowed values: any text.

Filter
Query-string parameter filter for operations: models_search, datasets_search.
This setting is optional.
Allowed values: any text.

Sort
Query-string parameter sort for operations: models_search, datasets_search.
This setting is optional.
Allowed values: any text.

Limit
Query-string parameter limit for operations: models_search, datasets_search.
This setting is optional.
Allowed values: a number.

Author
Query-string parameter author for operations: models_search, datasets_search.
This setting is optional.
Allowed values: any text.

Search
Hub substring for models_search / datasets_search.
This setting is optional.
Allowed values: any text.

Timeout (seconds)
Stored name: timeout_seconds. HTTP timeout. Default 300. Floor 1. Cold hf-inference
models can 503/504 while loading.
This setting is optional. The default is 300.
Allowed values: a number.

Stream
Purpose: controls whether Hugging Face requests a streamed completion and fans live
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
