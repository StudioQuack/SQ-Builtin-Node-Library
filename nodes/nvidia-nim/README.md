NVIDIA NIM

What this node is for
This node calls NVIDIA's API catalog for a chat completion or an embeddings vector. The catalog address is https://integrate.api.nvidia.com. It speaks the same chat shape as an OpenAI-compatible model, so an AI Agent can use it as its model.

How it works
The API key is sent as a bearer token and stays on the node. It is a catalog key, usually starting with nvapi-. An NGC key used to pull container images is a different secret. Do not substitute it. An empty key fails before the call.

chat sends POST /v1/chat/completions. messages is required. The model in the body is the Model setting. NVIDIA's own container also offers completions, responses, and other paths. This node does not call those. It only calls chat completions and embeddings on the catalog host.

When Stream is true, the node asks for a streamed reply, reads the event stream, and emits partial text as it arrives. Reasoning text is emitted as thinking. Answer text is emitted as answer. The finished result includes the assistant text, any tool calls, the finish reason, and token usage.

embeddings sends POST /v1/embeddings. input is required. Use an embedding model, such as nvidia/nv-embedqa-e5-v5. A chat model will reject that call.

The catalog lists many more model ids than this node offers. The Model setting accepts the ids listed below.

Input port: llm_input
This port is required. Send one object. Do not put the API key here. Image and file payloads use a file reference, not raw bytes.

operation
Which call to run. Optional.
Default: chat.
Allowed values: chat, embeddings.
When this is blank, the Operation setting is used.

messages
The conversation for chat. Object, sent as a list of turns. Required for chat. Each turn has a role and content. Role is a text value such as system, user, or assistant. Content is the text, or a list of parts when the model accepts an image. Example: one user turn whose content is Hello.

tools
Tools the chat model may call. List. Optional. An empty list sends no tools. Each tool follows the OpenAI tool shape the catalog accepts.

input
The text to embed, or a list of strings. Text. Required for embeddings. Not used for chat.

file
A file reference for a chat model that accepts images. File. Optional. The node does not paste the bytes into the field.

inputFiles
Files and voice clips for the model. File. Optional. Each item has the fields below.

kind
What the file is. Optional.
Allowed values: image, document, audio, video.

mime_type
The media type. Text. Optional. Example: image/png or application/pdf.

source
How the bytes are carried. Optional.
Default: base64.
Allowed values: base64, url.

data
The base64 text when source is base64, or an absolute URL when source is url. Text. Optional.

name
The original file name. Text. Optional.

tool_choice
How the chat model should use tools. Text. Optional. Sent only for chat. Leave it empty to let the model decide.

temperature
How varied the chat wording is. Text on this port. Optional. Sent only for chat. Leave it empty to let the model use its default. NVIDIA treats this as a number. This node carries it as text.

top_p
Nucleus sampling for chat. Text on this port. Optional. Leave it empty to omit it.

max_tokens
The maximum number of tokens to generate for chat. Text on this port. Optional. Leave it empty to omit it.

stop
Where chat generation should stop. The type on this node is a number. Optional. NVIDIA's chat API usually takes stop as text or a list of strings. This node types the field as a number, so that is what the product accepts.

seed
A seed for chat sampling. Text. Optional.

frequency_penalty
How strongly chat avoids repeating tokens. Text on this port. Optional.

presence_penalty
How strongly chat avoids repeating topics. Text on this port. Optional.

input_type
A hint for the embeddings model, such as a query versus a document. Text. Optional. Sent only for embeddings.

encoding_format
How the embedding vector is encoded. Text. Optional. Sent only for embeddings.

dimensions
The embedding size the model should return. List. Optional. Sent only for embeddings. This node types it as a list.

truncate
How the embeddings model should cut input that is too long. Number. Optional. Sent only for embeddings.

user
An end-user id to send with the embeddings call. Text. Optional.

Output port: llm_output
You receive this object when NVIDIA returns a successful HTTP status. On failure the node raises an error instead. The key is not included.

status
Text. The word ok when the HTTP status is in the 200 range. Absent when the call fails.

data
Object. The parsed JSON. For chat this is the completion. For embeddings this includes the vectors.

result
Object. The assistant payload: role, content, and tool calls when the model asked for them. When streaming, thoughts are also here. Absent when the call does not produce an assistant message.

outputFiles
Files the model produced, such as an image or audio clip. File. Optional. Each item has the same kind, mime_type, source, data, and name fields as inputFiles.

kind
What the file is. Optional.
Allowed values: image, document, audio, video.

mime_type
The media type. Text. Optional.

source
How the payload is carried. Optional.
Allowed values: base64, url.

data
The base64 text or the absolute URL. Text. Optional.

name
The file name. Text. Optional.

Settings

Operation
Required. The call used when the input does not set operation.
Default: chat.
Allowed values: chat, embeddings.

API Key
Required. Stored as api_key. A key from the NVIDIA API catalog, sent as Authorization Bearer. Store it as a secret. An empty key fails with a message that api_key is required.

Model
Optional. Stored as model. The catalog model id sent in the body.
Default: nvidia/nemotron-3-nano-30b-a3b.
Allowed values: nvidia/nemotron-3-nano-30b-a3b, nvidia/nemotron-3.5-lightning-30b-a3b, nvidia/nemotron-3-ultra-550b-a55b, nvidia/nvidia-nemotron-nano-9b-v2, nvidia/llama-3.1-nemotron-nano-8b-v1, nvidia/llama-3.3-nemotron-super-49b-v1.5, nvidia/nv-embedqa-e5-v5.
The catalog page lists more models than this setting. llama-3.3-nemotron-super-49b-v1.5 is marked to leave the API on 25 August 2026. Use nv-embedqa-e5-v5 for embeddings. You can check which models the account can call, but this node does not have a list-models operation.

Timeout (seconds)
Optional. Stored as timeout_seconds. How long to wait for the connection and the response.
Default: 300 seconds.
Allowed values: a number of seconds. The floor is 1. A long chat needs a high limit. Keep it inside the engine request budget.

Stream
Optional. Stored as stream. Whether chat is streamed and partial text is emitted while it arrives.
Default: true.
Allowed values: true, false.
A blank or invalid value uses true. Embeddings are not streamed by this setting.

When the call fails
Check the error on the error boundary event. INVALID_INPUT means messages is missing for chat, or input is missing for embeddings. AUTH_FAILED means the catalog key was rejected. RATE_LIMITED means NVIDIA throttled the call. An error named HTTP_ and a status code means NVIDIA returned that status. REQUEST_FAILED means the call did not finish, including a timeout. A chat model id on embeddings, or an embedding model id on chat, is rejected. A model id that is not one of the allowed values is not what this setting offers, even if the catalog page lists it. A vision file on a model that does not accept images fails. If status is ok, still read result and data for a finish reason or an empty completion.
