LOCAL LLM

What this node is for

This node asks a language model that runs on your own engine to continue a conversation. Use it
when an AI Agent needs a model and the model stays on that engine.

How it works

You connect this node to an agent model port. The agent sends the conversation in. This node
does not store a provider address or an API key. The engine forwards the call to the model you
chose in Engine Settings, then returns one reply. Streaming is on unless you turn it off. A
streamed reply is still one object when the call finishes. Sampling settings that are left empty
are left for the engine to decide. Leave sampling fields empty when you want the engine default.
A stored model value can look like an environment id, two colons, then the model id. Only the
model id is sent. A bare model id uses this engine.

Input port: llm_input

This port is required. Send one object. The request the agent sends. A bare UTF-8 string is
wrapped as {messages:[{role:'user', content:string}]}. A JSON string is read as JSON. REQUIRED:
empty/missing input fails with result {error, type:'ValueError'} and message 'No input received
on llm_input'. Either messages or prompt should be present (both omitted to the engine error).
Streaming is governed by this node's own stream/streaming configuration (default ON), never per
call. Example: {"messages":[{"role":"user","content":"Summarize this log."}],"tools":[]}.

messages
Accepted value: JSON array of objects {role, content, tool_calls?, thinking?, thoughts?,
tool_call_id?, name?}. role is one of system or user or assistant or tool (case-sensitive,
OpenAI-compatible). content is a string or a list of typed blocks: {type:'text', text} or
{type:'image' or 'audio' or 'video' or 'document', mime_type, source:'base64' or 'url' or
'file_id', data, name?} or {type:'tool_use', id, name, input} or {type:'tool_result',
tool_use_id, content}. Omit or [] when using prompt instead. Invalid non-array/non-object is
forwarded as-is and typically 400s at the engine. Example: [{"role":"system","content":"You are
a log analyst."},{"role":"user","content":"What failed in build 442?"}].
Optional. An object.
Allowed values: an object, as described above.

tools
Function-calling tool definitions merged into the completion call as tools=… unless already
supplied via configuration. advertise callable tools to the local engine. Accepted value: list
of {name:string, description:string, request:<JSON Schema object>}. name must be a non-empty
identifier the model can emit. Omit, null, or [] to no tools field on the daemon call. Invalid
non-list is still assigned and may 400 at the engine. Example:
[{"name":"lookup_order","description":"Fetch an order by
id.","request":{"type":"object","properties":{"order_id":{"type":"string"}},"required":["order_id"]}}].
Optional. A list.
Allowed values: a list, as described above.

inputFiles
User-uploaded files and voice clips for the model. Folded onto the last user message (or a new
user message) then converted under the BASIC OpenAI-compatible profile (text / image_url only).
Optional. A file.
Allowed values: a file, as described above.

kind
This is part of inputFiles. File kind. Accepted values: image or document or audio or video.
Optional. Text.
Allowed values: image or document or audio or video.

mime_type
This is part of inputFiles. RFC 1521 media type, e.g. application/pdf, image/png.
Optional. Text.
Allowed values: text, as described above.

source
This is part of inputFiles. How the payload is carried. Accepted values: base64 or url. Default:
base64.
Optional. Text. The stored default is base64.
Allowed values: base64 or url.

data
This is part of inputFiles. Base64-encoded payload (when source=base64) or absolute URL (when
source=url).
Optional. Text.
Allowed values: text, as described above.

name
This is part of inputFiles. Original filename, surfaced as the upload name.
Optional. Text.
Allowed values: text, as described above.

Output port: llm_output

You receive one object on this port. Success: result is the assistant payload extracted from the
provider's first choice (choices[0].message, or {role:'assistant', content: choices[0].text} for
legacy text completions), plus thoughts/thinking (reasoning deltas accumulated during stream),
output_files when the engine returns media, finish_reason, usage, and tool_calls assembled after
the stream ends. Non-empty result.output_files / outputFiles are also copied to top-level
outputFiles on this envelope. The port is still present on HTTP 200; do not treat HTTP status as
success. Example success envelope:
{"result":{"role":"assistant","content":"4","finish_reason":"stop"}}. A failed call raises an
error the workflow can catch on an error boundary.

result
Success assistant payload (fields depend on the local engine, all optional except role/content
on a normal chat turn): {role:'assistant', content: string or [{type:'text', text}],
tool_calls?:[{id, name, args, type:'tool_call'}], thoughts?:[{type:'thinking' or
'reasoning_summary', text, signature?}], thinking?: <legacy mirror of thoughts,
[{type:'thinking', thinking:string}]>, output_files?:[{type, mime_type, source, data, name?}],
finish_reason?: 'stop' or 'length' or 'tool_calls' or 'content_filter' or 'error' or
engine-specific, usage?:{prompt_tokens, completion_tokens, total_tokens, reasoning_tokens?}}.
ValueError, TimeoutError, HelperException). Never contains daemon credentials or the envId
prefix. Example success: {"role":"assistant","content":"The build failed at test
CollectOrder.","thoughts":[{"type":"thinking","text":"Checking the stack
trace…"}],"thinking":[{"type":"thinking","thinking":"Checking the stack
trace…"}],"finish_reason":"stop","usage":{"prompt_tokens":128,"completion_tokens":42,"total_tokens":170}}.
Example error: {"error":"Connection refused to local engine","type":"ConnectionError"}.
Required. An object.
Allowed values: an object, as described above.

role
This is part of result. Always 'assistant' on a completed turn.
Optional. Text. The stored default is assistant.
Allowed values: text, as described above.

content
This is part of result. Typed content blocks: {type:'text', text} plus media/tool blocks. The
final answer text is the concatenation of text blocks.
Optional. A list.
Allowed values: a list, as described above.

tool_calls
This is part of result. Tool calls the model requested: {id, name, arguments}. Present only when
the model calls tools.
Optional. A list.
Allowed values: a list, as described above.

thoughts
This is part of result. Reasoning trace entries {text} when the model exposes chain-of-thought.
Optional. A list.
Allowed values: a list, as described above.

thinking
This is part of result. Thinking blocks {type:'thinking', thinking} mirroring thoughts for UI
rendering.
Optional. A list.
Allowed values: a list, as described above.

output_files
This is part of result. Generated files {kind, mime_type, source, data, name} (e.g. audio out).
Optional. A file.
Allowed values: a file, as described above.

kind
This is part of output_files. File kind. Accepted values: image or document or audio or video.
Optional. Text.
Allowed values: image or document or audio or video.

mime_type
This is part of output_files. RFC 1521 media type, e.g. application/pdf, image/png.
Optional. Text.
Allowed values: text, as described above.

source
This is part of output_files. How the payload is carried. Accepted values: base64 or url.
Default: base64.
Optional. Text. The stored default is base64.
Allowed values: base64 or url.

data
This is part of output_files. Base64-encoded payload (when source=base64) or absolute URL (when
source=url).
Optional. Text.
Allowed values: text, as described above.

name
This is part of output_files. Original filename, surfaced as the upload name.
Optional. Text.
Allowed values: text, as described above.

finish_reason
This is part of result. Provider finish reason (stop, tool_calls, length,...).
Optional. Text.
Allowed values: text, as described above.

usage
This is part of result. Token usage {prompt_tokens, completion_tokens, total_tokens,
reasoning_tokens?} when the provider reports it.
Optional. An object.
Allowed values: an object, as described above.

outputFiles
Files produced by the model, e.g. generated images/audio. Copied from result.output_files /
result.outputFiles when non-empty; omitted when empty.
Optional. A file.
Allowed values: a file, as described above.

kind
This is part of outputFiles. File kind. Accepted values: image or document or audio or video.
Optional. Text.
Allowed values: image or document or audio or video.

mime_type
This is part of outputFiles. RFC 1521 media type, e.g. application/pdf, image/png.
Optional. Text.
Allowed values: text, as described above.

source
This is part of outputFiles. How the payload is carried. Accepted values: base64 or url.
Default: base64.
Optional. Text. The stored default is base64.
Allowed values: base64 or url.

data
This is part of outputFiles. Base64-encoded payload (when source=base64) or absolute URL (when
source=url).
Optional. Text.
Allowed values: text, as described above.

name
This is part of outputFiles. Original filename, surfaced as the upload name.
Optional. Text.
Allowed values: text, as described above.

streaming
Live stream channel, present when the request sets stream/streaming true. While result
assembles, the node emits deltas as {channel, delta} frames: channel 'thinking' carries
reasoning/thinking deltas, channel 'answer' carries content deltas. A function-port caller (e.g.
AI Agent model port) listens to this channel to render the stream live; the final assembled
payload always arrives in result.
Optional. An object.
Allowed values: an object, as described above.

channel
This is part of streaming. Delta channel. Accepted values: thinking or answer.
Optional. Text.
Allowed values: thinking or answer.

delta
This is part of streaming. Incremental text piece for the channel. Append in arrival order.
Optional. Text.
Allowed values: text, as described above.

Settings

AI Model
The stored name is model. Model identifier on the daemon's configured OpenAI-compatible
provider. The designer populates options via GET /be/v1/llm/models/picker (labels like 'llama3.1
(Mac Mini LLM)'; stored value 'envId::modelId'). The handler splits on the first '::': left side
is target_env (daemon overlay routing; the running engine must hold an llm allow-list rule on
that engine); right side is the bare model id sent to the provider. No '::' to loopback on this
engine (target_env=null). Required (required:true). Empty/missing to completion is called
without a model and the the engine returns an error that is packed as {error, type}. Do not put
credentials here. Example stored value: '3f2a9cfrom 10 to 1111-from 2222 to from 3333 to
444455556666::llama3.1'. Example loopback: 'llama3.1'.
Required. A choice.
Allowed values: a choice, as described above.

Temperature
The stored name is temperature. Sampling temperature forwarded as a float to the local provider.
controls randomness of token sampling. Accepted values: number or numeric string in 0.0 to 2.0
(OpenAI-compatible). If the value is not a number, it is omitted. non-numeric is omitted so the
engine default applies. Empty string / unset to omitted from the request. Example: 0.2 for
extraction; 0.8 for drafting.
Optional. A number.
Allowed values: a number, as described above.

Top P
The stored name is top_p. Nucleus sampling top_p forwarded as a float. restrict sampling to the
smallest set of tokens whose cumulative probability ≥ top_p. Accepted values: number or numeric
string in 0.0 to 1.0. Non-numeric or empty to omitted. Example: 0.9. Do not combine aggressive
temperature and top_p unless the engine documents that pairing.
Optional. A number.
Allowed values: a number, as described above.

Max Completion Tokens
The stored name is max_completion_tokens. Hard cap on completion tokens (max_completion_tokens).
bound cost and latency of one call. Preferred over deprecated max_tokens. Accepted values:
positive integers (a whole number is accepted). Empty/unset to omitted. Invalid non-numeric to
omitted. When both this and max_tokens are set, this wins. Example: 1024.
Optional. A number.
Allowed values: a number, as described above.

Max Tokens (deprecated)
The stored name is max_tokens. Deprecated OpenAI alias for output length. forwarded as
max_tokens only when set AND max_completion_tokens is unset. Accepted values: positive integers.
Empty to omitted. Prefer max_completion_tokens. Example: 512.
Optional. A number.
Allowed values: a number, as described above.

Frequency Penalty
The stored name is frequency_penalty. OpenAI-compatible frequency penalty forwarded as float.
penalize tokens already present in the text proportionally to count. Accepted values: -2.0 to
2.0. Empty/non-numeric to omitted. Support depends on the local engine (Ollama may ignore it).
Example: 0.2.
Optional. A number.
Allowed values: a number, as described above.

Presence Penalty
The stored name is presence_penalty. OpenAI-compatible presence penalty forwarded as float.
penalize tokens once they have appeared, encouraging new topics. Accepted values: -2.0 to 2.0.
Empty/non-numeric to omitted. Example: 0.1.
Optional. A number.
Allowed values: a number, as described above.

Stop Sequences
The stored name is stop. Stop sequences forwarded to the provider. halt generation when a
sequence is emitted. Accepted values: a JSON array of strings, or a raw string (parsed as JSON
when possible, otherwise kept as a single stop string). OpenAI-compatible engines typically
allow at most 4 sequences. Empty to omitted. Example JSON: ["END","\n\nUser:"]. Example raw:
'END'.
Optional. Text.
Allowed values: text, as described above.

Completions Count
The stored name is n. Number of completions to generate (n). request multiple samples. Accepted
values: positive integers. Empty to omitted (provider default, usually 1). The handler still
returns only choices[0] on llm_output. Example: 1.
Optional. A number.
Allowed values: a number, as described above.

Logprobs
The stored name is logprobs. Whether to return token log-probabilities. forwarded as a real
boolean (not the string 'true') because strict OpenAI-compatible servers 400 on stringly-typed
scalars. Accepted values: boolean, or strings true or 1 or yes or on / false or 0 or no or off
(case-insensitive). Unparseable to omitted. Default stored value 'false'. Support depends on the
local engine. Example: false.
Optional. Yes or no.
Allowed values: yes or no, as described above.

Top Logprobs
The stored name is top_logprobs. Number of most likely tokens to return at each position when
logprobs=true. forwarded as integer top_logprobs. Accepted values: non-negative integers
(typical OpenAI range 0 to 20). Empty to omitted. Ignored by engines that do not support
logprobs. Example: 5.
Optional. A number.
Allowed values: a number, as described above.

Reasoning Effort
The stored name is reasoning_effort. Reasoning-model hint forwarded when the local engine
supports it (o-series / some gpt-5 compatible endpoints). trade latency vs. hidden reasoning
tokens. Accepted values: 'low' or 'medium' or 'high'. Empty / unset to omitted. Unknown strings
are still forwarded and may 400 at the engine. Example: 'medium'.
Optional. A choice.
Allowed values: low, medium, high.

Verbosity
The stored name is verbosity. Reasoning verbosity hint for compatible models. how much of the
reasoning the engine should surface. Accepted values: 'low' or 'medium' or 'high'. Empty to
omitted. Example: 'low'.
Optional. Text.
Allowed values: text, as described above.

Response Format
The stored name is response_format. Structured-output hint parsed as JSON when possible. ask the
engine for JSON or a schema-constrained object. Accepted values: JSON object string such as
{"type":"json_object"}; literals 'json' or 'text' (engine-dependent); or a JSON-schema object
string. Empty to omitted. Invalid JSON that is not json/text is omitted (not forwarded raw)
unless the parser keeps a dict/list. Example: {"type":"json_object"}.
Optional. Text.
Allowed values: text, as described above.

Output Modalities
The stored name is modalities. Requested output modalities for multimodal chat models. forwarded
as modalities to engines that can return audio as well as text. Accepted values: JSON array or
comma-separated list. Typical tokens: 'text', 'audio'. Empty to omitted. Example: ["text"] or
["text","audio"].
Optional. Text.
Allowed values: text, as described above.

Audio Output Config
The stored name is audio. JSON object for audio output settings when modalities includes audio.
voice and container format for local engines that speak. Accepted value: JSON object, e.g.
{"voice":"alloy","format":"wav"}. Empty / invalid JSON to omitted. Example:
{"voice":"alloy","format":"wav"}.
Optional. Text.
Allowed values: text, as described above.

Parallel Tool Calls
The stored name is parallel_tool_calls. Allow multiple tool calls in one assistant turn
(parallel_tool_calls). forwarded as a real boolean. Accepted values: boolean or true or 1 or yes
or on / false or 0 or no or off. Unparseable to omitted. Default stored value 'false'. Example:
true when the graph's tools are independent.
Optional. Yes or no.
Allowed values: yes or no, as described above.

Prompt Cache Key
The stored name is prompt_cache_key. Stable string key for prompt-prefix caching on providers
that support it. bucket cache entries across calls that share a long system prompt. Accepted
values: non-empty string. Empty to omitted. Not a secret; do not put PHI uniquely identifying a
patient if your policy forbids it. Example: 'order-agent-sys-v3'.
Optional. Text.
Allowed values: text, as described above.

Seed
The stored name is seed. Best-effort determinism seed forwarded as integer. reproduce a sample
when the engine honors seed. Accepted values: integers. Empty/non-numeric to omitted. Not a
guarantee on all local engines. Example: 42.
Optional. A number.
Allowed values: a number, as described above.

Stream
The stored name is stream. Canonical flag. Accepted: select true or false. Input-port
stream/streaming overrides this settings. Default: true. Invalid/blank to true. Example: true.
Optional. A choice. The stored default is true.
Allowed values: true, false.

When the call fails

You always receive an object. On success, result is the reply. On failure, result has error and
type, and it has no assistant role. Check result.error. Generated files are returned on
outputFiles when the service sends any. A failed call raises an error the workflow can catch on
an error boundary. Look for INVALID_INPUT when a required field is missing or a value is not
allowed, AUTH_FAILED when the credential was rejected, RATE_LIMITED when the service is
throttling, HTTP_ followed by the status when the service returned an error status,
REQUEST_FAILED when the call could not be completed. The error does not include secrets. Check
the operation, the required fields for that operation, the credential, and the identifiers the
call needs, such as an id or a host. If the service returns a message inside data, read that
message before you retry.
