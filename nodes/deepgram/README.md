DEEPGRAM

What this node is for
This node uses the official Deepgram API on INPUT input becomes OUTPUT output. transcribe = POST
/v1/listen (pre-recorded HTTP).

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://api.deepgram.com. The node sends API Key in the Authorization header, after Token. A
successful call returns status ok, the HTTP status, and the provider body in data. Listen or
trigger operations wait for an incoming event instead of calling out. Transcribe is POST
/v1/listen. A JSON body must include url. Speak is POST /v1/speak and must include text. The key
is sent as Authorization Token. If speak omits the model, the vendor default voice is
aura-asteria-en. For transcribe, the vendor documents encodings linear16, flac, mulaw, amr-nb,
amr-wb, opus, speex, and g729. Speak uses a different audio setup and defaults the encoding to
mp3.

Operations

transcribe
The node sends POST /v1/listen. Required: url.

speak
The node sends POST /v1/speak. Required: text.

listen
This waits for an incoming event and does not call out.

Input port: input
This port is required. Send one object.

operation
Which official call to run. Accepted values: transcribe, speak, listen. Overrides instance
Operation when set. transcribe = POST /v1/listen; speak = POST /v1/speak; listen is ingress only
(an incoming message). Example: speak.
Optional. Text.
Allowed values: transcribe, speak, listen.

url
Hosted audio/video HTTPS URL for transcribe (POST /v1/listen JSON body url). Required for
transcribe.
Optional. Text.

text
speak body text to synthesize. Required for speak.
Optional. Text.

model
Query model override. STT: nova-3 (or nova-3-general), nova-3-medical, nova-2. Streaming listen
also documents Flux. TTS: aura-2-thalia-en (example); official speak default if omitted is
aura-asteria-en. https://developers.deepgram.com/docs/models-languages-overview Used by
transcribe, speak. If you set this, it overrides the setting with the same name.
Optional. Text.

language
Listen query language (BCP-47 / Deepgram language param). Used by transcribe.
Optional. Text.

diarize
Listen query flag. Prefer diarize_model when documented. Used by transcribe.
Optional. Yes or no.

smart_format
Listen query smart_format. Used by transcribe.
Optional. Yes or no.

summarize
Listen intelligence query (e.g. v2) . not a separate analyze path. Used by transcribe.
Optional. Text.

punctuate
Sent with the call as punctuate. Used by transcribe.
Optional. Text.

diarize_model
Sent with the call as diarize model. Used by transcribe.
Optional. Text.

utterances
Sent with the call as utterances. Used by transcribe.
Optional. Text.

paragraphs
Sent with the call as paragraphs. Used by transcribe.
Optional. Text.

sentiment
Sent with the call as sentiment. Used by transcribe.
Optional. Text.

topics
Sent with the call as topics. Used by transcribe.
Optional. Text.

intents
Sent with the call as intents. Used by transcribe.
Optional. Text.

detect_language
Sent with the call as detect language. Used by transcribe.
Optional. Text.

multichannel
Sent with the call as multichannel. Used by transcribe.
Optional. Text.

channels
Sent with the call as channels. Used by transcribe.
Optional. Text.

encoding
Sent with the call as encoding. Used by transcribe, speak.
Optional. Text.

sample_rate
Sent with the call as sample rate. Used by transcribe, speak.
Optional. Text.

callback
Sent with the call as callback. Used by transcribe, speak.
Optional. Text.

callback_method
Sent with the call as callback method. Used by transcribe, speak.
Optional. Text.

tag
Sent with the call as tag. Used by transcribe.
Optional. Text.

keyterm
Sent with the call as keyterm. Used by transcribe.
Optional. Text.

container
Sent with the call as container. Used by speak.
Optional. Text.

bit_rate
Sent with the call as bit rate. Used by speak.
Optional. Text.

speed
Sent with the call as speed. Used by speak.
Optional. Text.

Output port: output
This port is required. You receive one object.

status
ok on HTTP 2xx. Absent on failure.
Optional. Text.

http_status
Upstream status code.
Optional. A number.

data
Parsed Deepgram JSON (results.channels) or non-JSON speak body.
Optional. An object.

audio
Platform file ref-id for speak when stored.
Optional. A file.

Settings

Operation
Official Deepgram verb. Accepted values: transcribe, speak, listen. transcribe = POST /v1/listen
(pre-recorded). speak = POST /v1/speak.
Required. A choice.
Allowed values: transcribe, speak, listen.
Default: transcribe.

API Key
Deepgram API key. Sent as Authorization: Token {api_key}. StudioQuack secret only. Never logged.
Store this as a secret. Do not send it on the input.
Required. A secret.

Model
Default query model. Listen (pre-recorded): nova-3 (also nova-3-general, nova-3-medical,
nova-2). Streaming also documents Flux. Speak: aura-2-thalia-en; official speak default if
omitted is aura-asteria-en. https://developers.deepgram.com/docs/models-languages-overview ·
https://developers.deepgram.com/docs/tts-models The input value overrides this when both are
set.
Optional. Text.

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
