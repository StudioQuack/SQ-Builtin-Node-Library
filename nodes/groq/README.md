GROQ

What this node is for

This node calls Groq for chat, speech to text, text to speech, or the list of models. Auth is StudioQuack secret api_key sent as Authorization Bearer.

How it works

The node calls https://api.groq.com. The access token in settings is sent as a Bearer authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port.

chat
Sends POST https://api.groq.com/openai/v1/chat/completions. You must send messages.

stt
Sends POST https://api.groq.com/openai/v1/audio/transcriptions. No input field is required beyond the settings.

tts
Sends POST https://api.groq.com/openai/v1/audio/speech. You must send input and voice.

list_models
Sends GET https://api.groq.com/openai/v1/models. No input field is required beyond the settings.

Input port: llm_input

This port is required. Send one object. v2 LLM request so this node can sit on the AI Agent model FUNCTION port. Shape: {messages, tools?, file?, url?, input?, voice?}. Audio uses type file. Do not put api_key here.

operation
Override config operation. EXACT: chat or stt or tts or list_models. When set on llm_input, routing uses this verb (not only instance config).
Optional. Text.
Allowed values: chat, stt, tts, or list_models.

messages
Chat Completions messages. Example: [{"role":"user","content":"Hello"}].
Optional. Object. Required when you run chat.
Allowed values: One object. Leave it empty to omit it.

tools
Optional chat tools. Omit or [] sends no tools.
Optional. List.
Allowed values: A list. Leave it empty to omit it.

file
a stored file reference for stt (flac/mp3/mp4/mpeg/mpga/m4a/ogg/wav/webm). Never inline bytes. Either file or url.
Optional. File reference.
Allowed values: A file reference the product already stores, not the raw file bytes. Leave it empty to omit it.

input
tts text (Orpheus English max 200 characters per current docs).
Optional. Text. Required when you run tts.
Allowed values: Text this field accepts. Leave it empty to omit it.

voice
tts voice id (e.g. austin). Required for tts.
Optional. Text. Required when you run tts.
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

top_p
The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

max_tokens
The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

max_completion_tokens
The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

stop
The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

n
The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

presence_penalty
The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

frequency_penalty
The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

logit_bias
The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

user
The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

seed
The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

tool_choice
The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

response_format
The node sends it in the JSON body for chat, stt, or tts. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

parallel_tool_calls
The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

reasoning_effort
The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

reasoning_format
The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

include_reasoning
The node sends it in the JSON body for chat. Leave it blank to omit it.
Optional. Yes or no.
Allowed values: Yes or no.

url
A web address. The node sends it in the JSON body for stt. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

language
The node sends it in the JSON body for stt. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

prompt
The node sends it in the JSON body for stt. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

sample_rate
The node sends it in the JSON body for tts. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

speed
The node sends it in the JSON body for tts. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: llm_output

This port is required. You receive one object. v2 LLM response envelope. Success includes status/data from the connector. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
ok on HTTP 2xx. Absent on failure.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

data
Parsed Groq JSON (chat, transcription, models list) or TTS audio bytes metadata.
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
Stored as operation. Official Groq verb. EXACT values: chat or stt or tts or list_models. Default chat = POST /openai/v1/chat/completions.
Required. Choice. Default is chat.
Allowed values: chat, stt, tts, or list_models.

API Key
GroqCloud API key. Sent as Authorization Bearer. StudioQuack secret binding only. Never logged. Empty then error 'api_key is required'.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Model
Model id. Default openai/gpt-oss-120b (current production chat). Production chat: openai/gpt-oss-120b, openai/gpt-oss-20b; systems groq/compound, groq/compound-mini. STT: whisper-large-v3 / whisper-large-v3-turbo. TTS (preview): canopylabs/orpheus-v1-english. Preview chat: qwen/qwen3.6-27b, openai/gpt-oss-safeguard-20b, minimaxai/minimax-m2.7. llama-3.3-70b-versatile and llama-3.1-8b-instant shut down 2026-08-16 for free/developer tiers (kept in options for existing graphs). Verify via list_models. Docs: https://console.groq.com/docs/models .
Optional. Text. Default is openai/gpt-oss-120b.
Allowed values: openai/gpt-oss-120b, openai/gpt-oss-20b, groq/compound, groq/compound-mini, qwen/qwen3.6-27b, openai/gpt-oss-safeguard-20b, minimaxai/minimax-m2.7, whisper-large-v3, whisper-large-v3-turbo, canopylabs/orpheus-v1-english, canopylabs/orpheus-arabic-saudi, llama-3.3-70b-versatile, or llama-3.1-8b-instant.

Temperature
Chat/STT temperature when present on input. Empty then omitted.
Optional. Number. Default is 0.
Allowed values: A number. Leave it empty to omit it.

Timeout (seconds)
Stored as timeout_seconds. HTTP timeout. Default 300. Floor 1.
Optional. Number. Default is 300.
Allowed values: A number. Leave it empty to omit it.

Stream
Purpose: controls whether Groq requests a streamed completion and fans live deltas through helper emitPartial. Canonical flag. When true the node POSTs stream:true, parses SSE data: lines, emitPartial("thinking", delta) for reasoning/thinking and emitPartial("answer", delta) for content; thoughts also appear on llm_output.result.thoughts / thinking; finish_reason, usage and tool_calls are assembled at the end. Accepted: select true or false. Default: true. Invalid/blank then true. Example: true.
Optional. Choice. Default is true.
Allowed values: true or false.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
