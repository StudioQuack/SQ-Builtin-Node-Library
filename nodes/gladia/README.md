GLADIA

What this node is for
This node uses the official Gladia v2 pre-recorded STT on INPUT input becomes OUTPUT output.
pre_recorded = POST /v2/pre-recorded.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is https://api.gladia.io.
The node sends API Key in the x-gladia-key header. A successful call returns status ok, the HTTP
status, and the provider body in data. Listen or trigger operations wait for an incoming event
instead of calling out.

Operations

pre_recorded
The node sends POST /v2/pre-recorded. Required: audio_url.

get_transcript
The node sends GET /v2/pre-recorded/id. Required: id.

live
This waits for an incoming event and does not call out.

Input port: input
This port is required. Send one object.

operation
Which call. Accepted values: pre_recorded, get_transcript, live. Blank: infer from audio_url
(submit) vs id-only (poll), else config default pre_recorded.
Optional. Text.
Allowed values: pre_recorded, get_transcript, live.

audio_url
Required for pre_recorded (http/https). Selecting submit when present; ignored for
get_transcript unless operation is forced. Required for pre_recorded.
Optional. Text.

id
Job UUID for GET /v2/pre-recorded/{id}. Required for get_transcript.
Optional. Text.

model
Optional model. Accepted documented values include solaria-1 (default) and solaria-3
(async-only, limited languages). Used by pre_recorded.
Optional. Text.

language_config
Optional {languages:[...], code_switching?:bool} as documented. Used by pre_recorded.
Optional. An object.

diarization
Used by pre_recorded.
Optional. Yes or no.

diarization_config
Sent with the call as diarization config. Used by pre_recorded.
Optional. An object.

translation
Sent with the call as translation. Used by pre_recorded.
Optional. Yes or no.

translation_config
Sent with the call as translation config. Used by pre_recorded.
Optional. An object.

subtitles
Sent with the call as subtitles. Used by pre_recorded.
Optional. Yes or no.

sentences
Sent with the call as sentences. Used by pre_recorded.
Optional. Yes or no.

punctuation_enhanced
Sent with the call as punctuation enhanced. Used by pre_recorded.
Optional. Yes or no.

callback
Sent with the call as callback. Used by pre_recorded.
Optional. Yes or no.

callback_config
Sent with the call as callback config. Used by pre_recorded.
Optional. An object.

custom_metadata
Sent with the call as custom metadata. Used by pre_recorded.
Optional. An object.

Output port: output
This port is required. You receive one object.

status
ok on HTTP 2xx. Absent on failure.
Optional. Text.

http_status
Upstream status code.
Optional. A number.

data
Parsed Gladia JSON.
Optional. An object.

Settings

Operation
Official Gladia verb. Accepted values: pre_recorded, get_transcript, live. Default pre_recorded
= POST /v2/pre-recorded.
Required. A choice.
Allowed values: pre_recorded, get_transcript, live.

API Key
Gladia API key. Sent as x-gladia-key. StudioQuack secret only. Never logged. Store this as a
secret. Do not send it on the input.
Required. A secret.

Timeout (seconds)
HTTP timeout. Default 60. Floor 1.
Optional. A number.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
