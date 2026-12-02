TOGETHER AI

What this node is for

Official Together Inference API (chat, completions, embeddings, image_gen, list models)
on the v2 agent model contract (INPUT llm_input → OUTPUT llm_output). Auth is
StudioQuack secret api_key sent as Authorization Bearer. Vision/image inputs use type
file (platform ref-id). https://docs.together.ai/docs/inference/openai-compatibility.
Terms: https://www.together.ai/terms-of-service. Never log api_key.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://api.together.ai. The API Key setting is sent as an Authorization
Bearer token. On success the output has status ok, the HTTP status, and data with the
parsed body. Leave optional fields blank when you are not using them. Keep credentials
in the settings. The assistant reply is on result. data holds the provider payload.
Model ids are namespaced as organization and name. A flat model id is rejected. The
vendor compatibility page says serverless embeddings are not offered and that an
embedding model is deployed on a dedicated endpoint. This node still calls POST
/v1/embeddings when the operation is embeddings.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

chat

POST https://api.together.ai/v1/chat/completions. Requires messages. Body fields: model,
messages, max_tokens, stop, temperature, top_p, top_k, repetition_penalty, stream, n,
presence_penalty, frequency_penalty, min_p, seed, response_format, tools, tool_choice,
reasoning_effort, and safety_model.

completions

POST https://api.together.ai/v1/completions. No input field is marked required. Body
fields: model, prompt, max_tokens, stop, temperature, top_p, top_k, repetition_penalty,
stream, n, echo, min_p, seed, and safety_model.

embeddings

POST https://api.together.ai/v1/embeddings. No input field is marked required. Body
fields: model and input.

image_gen

POST https://api.together.ai/v1/images/generations. No input field is marked required.
Body fields: model, prompt, steps, seed, n, height, width, negative_prompt,
response_format, guidance_scale, output_format, image_url, and disable_safety_checker.

list_models

GET https://api.together.ai/v1/models. No input field is marked required. Query fields:
limit and after.

Input port: llm_input

This port is required. Send one object. Do not put secrets on this port. v2 LLM request
so this node can sit on the AI Agent model FUNCTION port. Shape: {messages, tools?,
prompt?, input?, file?}. Vision/image use type file (platform ref-id). Do not put
api_key here.

operation

Which Together call to run. Accepted values: chat or completions or embeddings or
image_gen or list_models. Overrides config operation. Example: chat.
https://docs.together.ai/reference/chat-completions Optional.
Allowed values: chat, completions, embeddings, image_gen, and list_models.

messages

Chat Completions messages. Vision: image_url HTTPS or data URI from type file. Example:
[{"role":"user","content":"Hello"}]. Together ids are namespaced (org/name). Optional
here. Required for chat.
Allowed values: an object.

tools

Optional chat tools. Omit or [] sends no tools. Optional.
Allowed values: a list.

prompt

completions prompt or image_gen prompt when messages is omitted. Optional.
Allowed values: text.

input

embeddings input (string or string[]). Optional.
Allowed values: text.

file

a file reference for vision chat or image_gen reference. Never inline bytes in graph
JSON. Optional.
Allowed values: a file reference from the platform.

inputFiles

user-uploaded files and voice clips for the model Optional.
Allowed values: a file reference from the platform.

kind

Inside inputFiles. File kind: image, document, audio, or video. Optional.
Allowed values: one of the listed values.

mime_type

Inside inputFiles. RFC 1521 media type, e.g. application/pdf, image/png Optional.
Allowed values: text.

source

Inside inputFiles. How the payload is carried: base64 or url. Optional.
Allowed values: one of the listed values.

data

Inside inputFiles. base64-encoded payload (when source=base64) or absolute URL (when
source=url) Optional.
Allowed values: text.

name

Inside inputFiles. Original filename, surfaced as the upload name Optional.
Allowed values: text.

max_tokens

Max tokens. Chat can send it in the JSON body. completions can send it in the JSON body.
Optional.
Allowed values: text.

stop

Stop. Chat can send it in the JSON body. completions can send it in the JSON body.
Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

top_p

Top p. Chat can send it in the JSON body. completions can send it in the JSON body.
Optional.
Allowed values: text.

top_k

Top k. Chat can send it in the JSON body. completions can send it in the JSON body.
Optional.
Allowed values: text.

repetition_penalty

Repetition penalty. Chat can send it in the JSON body. completions can send it in the
JSON body. Optional.
Allowed values: text.

n

N. Chat can send it in the JSON body. completions can send it in the JSON body.
image_gen can send it in the JSON body. Optional.
Allowed values: text.

presence_penalty

Presence penalty. Chat can send it in the JSON body. Optional.
Allowed values: text.

frequency_penalty

Frequency penalty. Chat can send it in the JSON body. Optional.
Allowed values: text.

min_p

Min p. Chat can send it in the JSON body. completions can send it in the JSON body.
Optional.
Allowed values: text.

seed

Seed. Chat can send it in the JSON body. completions can send it in the JSON body.
image_gen can send it in the JSON body. Optional.
Allowed values: text.

response_format

Response format. Chat can send it in the JSON body. image_gen can send it in the JSON
body. Optional.
Allowed values: text.

tool_choice

Tool choice. Chat can send it in the JSON body. Optional.
Allowed values: text.

reasoning_effort

Reasoning effort. Chat can send it in the JSON body. Optional.
Allowed values: text.

safety_model

Safety model. Chat can send it in the JSON body. completions can send it in the JSON
body. Optional.
Allowed values: text.

echo

Echo. Completions can send it in the JSON body. Optional.
Allowed values: text.

steps

Steps. Image_gen can send it in the JSON body. Optional.
Allowed values: text.

height

Height. Image_gen can send it in the JSON body. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

width

Width. Image_gen can send it in the JSON body. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

negative_prompt

Negative prompt. Image_gen can send it in the JSON body. Optional.
Allowed values: text.

guidance_scale

Guidance scale. Image_gen can send it in the JSON body. Optional.
Allowed values: text.

output_format

Output format. Image_gen can send it in the JSON body. Optional.
Allowed values: text.

image_url

Image url. Image_gen can send it in the JSON body. Optional.
Allowed values: text.

disable_safety_checker

Disable safety checker. Image_gen can send it in the JSON body. Optional.
Allowed values: true or false.

limit

Limit. List_models can send it as a query parameter. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

after

After. List_models can send it as a query parameter. Optional.
Allowed values: text.

Output port: llm_output

The node returns one object on this port. v2 LLM response envelope. Errors raise a
workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED,
an HTTP status code, REQUEST_FAILED); secrets are redacted.

status

ok on HTTP 2xx. Absent on failure. Optional.
Allowed values: text.

data

Parsed Together JSON (chat, completions, embeddings, images, or models list). Optional.
Allowed values: an object.

result

canonical assistant payload {role,content,tool_calls?,output_files?,…} Optional.
Allowed values: an object.

outputFiles

files produced by the model, e.g. generated images/audio Optional.
Allowed values: a file reference from the platform.

kind

Inside outputFiles. File kind: image, document, audio, or video. Optional.
Allowed values: one of the listed values.

mime_type

Inside outputFiles. RFC 1521 media type, e.g. application/pdf, image/png Optional.
Allowed values: text.

source

Inside outputFiles. How the payload is carried: base64 or url. Optional.
Allowed values: one of the listed values.

data (2)

Inside outputFiles. base64-encoded payload (when source=base64) or absolute URL (when
source=url) Optional.
Allowed values: text.

name

Inside outputFiles. Original filename, surfaced as the upload name Optional.
Allowed values: text.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Official Together verb. Accepted values: chat or completions or embeddings or image_gen
or list_models. Default chat = POST /v1/chat/completions. Required.
Allowed values: chat, completions, embeddings, image_gen, and list_models.
Default: chat.

API Key

Together project API key. Sent as Authorization Bearer. StudioQuack secret binding only.
Never logged. Empty → error 'api_key is required'. Store this as a credential. Do not
send it on the input.
Allowed values: a secret.

Model

Together namespaced model id (org/name). Default meta-llama/Llama-3.from 3 to
70B-Instruct-Turbo (still in the serverless catalog). Current also: Qwen/Qwen3.from 8 to
2.4T-A95B, Qwen/Qwen3.7-Max, Qwen/Qwen3.6-Plus, MiniMaxAI/MiniMax-M3,
moonshotai/Kimi-K3. Flat OpenAI ids 404. Verify via list_models.
https://docs.together.ai/docs/serverless/models. Optional.
Allowed values: meta-llama/Llama-3.from 3 to 70B-Instruct-Turbo, Qwen/Qwen3.from 8 to 2.4T-A95B, Qwen/Qwen3.7-Max, Qwen/Qwen3.6-Plus, Qwen/Qwen3.from 5 to 9B, MiniMaxAI/MiniMax-M3, moonshotai/Kimi-K3, moonshotai/Kimi-K2.7-Code, and deepseek-ai/DeepSeek-V4-Pro.
Default: meta-llama/Llama-3.from 3 to 70B-Instruct-Turbo.

Temperature

Chat/completions temperature when present on INPUT. Empty → omitted. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 0.

Timeout (seconds)

HTTP timeout. Default 300. Floor 1. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 300.

Stream

When true, the node asks for a streamed reply and still returns the finished assistant
message on the output. When false, the node waits for the full reply. Optional.
Allowed values: true and false.
Default: true.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. v2 LLM response
envelope. Errors raise a workflow error for the error boundary event (INVALID_INPUT,
AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets are redacted.
