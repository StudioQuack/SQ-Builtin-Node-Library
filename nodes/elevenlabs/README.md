ELEVENLABS

What this node is for
This node uses the official ElevenLabs API (TTS, STT, voices, Instant Voice Clone, dubbing) on
INPUT input becomes OUTPUT output. operation selects the HTTP verb.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://api.elevenlabs.io. The node sends API Key in the xi-api-key header. A successful call
returns status ok, the HTTP status, and the provider body in data.

Operations

tts
The node sends POST /v1/text-to-speech/voice_id. Required: text, voice_id.

stt
The node sends POST /v1/speech-to-text. No extra field is required. Content type
multipart/form-data.

get_transcript
The node sends GET /v1/speech-to-text/transcripts/transcription_id. Required: transcription_id.

voices_list
The node sends GET /v2/voices. No extra field is required.

clone_voice
The node sends POST /v1/voices/add. Required: name. Content type multipart/form-data.

dub
The node sends POST /v1/dubbing. Required: target_lang. Content type multipart/form-data.

get_dub
The node sends GET /v1/dubbing/dubbing_id. Required: dubbing_id.

download_dub
The node sends GET /v1/dubbing/dubbing_id/audio/language_code. Required: dubbing_id,
language_code.

Input port: input
This port is required. Send one object.

text
TTS body text. Empty becomes error, no HTTP. Model character caps apply (e.g. multilingual_v2 10
000). Required for tts. If you set this, it overrides the setting with the same name.
Optional. Text.

voice_id
Path {voice_id} for tts. Overrides config when non-blank. From voices_list. Required for tts. If
you set this, it overrides the setting with the same name.
Optional. Text.

file
Platform file ref-id sent as multipart field file for stt (audio/video to transcribe, min ~100
ms) and dub (source audio/video). Never inline bytes. Example: a ref-id of an uploaded
interview.mp3. Used by stt, dub. If you set this, it overrides the setting with the same name.
Optional. A file.

source_url
HTTPS URL of audio/video for stt or dub when file is omitted. Used by stt, dub. If you set this,
it overrides the setting with the same name.
Optional. Text.

transcription_id
Path id for get_transcript. Required for get_transcript. If you set this, it overrides the
setting with the same name.
Optional. Text.

dubbing_id
Path id for get_dub and download_dub. Required for get_dub, download_dub. If you set this, it
overrides the setting with the same name.
Optional. Text.

target_lang
Dub target language. ISO from 639 to 1 or from 639 to 3. Required for dub. Also used as
language_code on download_dub. Required for dub. If you set this, it overrides the setting with
the same name.
Optional. Text.

language_code
ISO code for tts/stt or download_dub path {language_code}. Required for download_dub. If you set
this, it overrides the setting with the same name.
Optional. Text.

name
Display name for clone_voice or dub project. Required for clone_voice. If you set this, it
overrides the setting with the same name.
Optional. Text.

output_format
Sent with the call as output format. Used by tts. If you set this, it overrides the setting with
the same name.
Optional. Text.

enable_logging
Sent with the call as enable logging. Used by tts. If you set this, it overrides the setting
with the same name.
Optional. Yes or no.

voice_settings
Sent with the call as voice settings. Used by tts. If you set this, it overrides the setting
with the same name.
Optional. An object.

seed
Sent with the call as seed. Used by tts. If you set this, it overrides the setting with the same
name.
Optional. A number.

previous_text
Sent with the call as previous text. Used by tts. If you set this, it overrides the setting with
the same name.
Optional. Text.

next_text
Sent with the call as next text. Used by tts. If you set this, it overrides the setting with the
same name.
Optional. Text.

diarize
Sent with the call as diarize. Used by stt. If you set this, it overrides the setting with the
same name.
Optional. Yes or no.

num_speakers
Sent with the call as num speakers. Used by stt, dub. If you set this, it overrides the setting
with the same name.
Optional. A number.

timestamps_granularity
Sent with the call as timestamps granularity. Used by stt. If you set this, it overrides the
setting with the same name.
Optional. Text.

tag_audio_events
Sent with the call as tag audio events. Used by stt. If you set this, it overrides the setting
with the same name.
Optional. Yes or no.

webhook
Sent with the call as webhook. Used by stt. If you set this, it overrides the setting with the
same name.
Optional. Text.

keyterms
Sent with the call as keyterms. Used by stt. If you set this, it overrides the setting with the
same name.
Optional. Text.

search
Sent with the call as search. Used by voices_list. If you set this, it overrides the setting
with the same name.
Optional. Text.

page_size
Sent with the call as page size. Used by voices_list. If you set this, it overrides the setting
with the same name.
Optional. A number.

next_page_token
Sent with the call as next page token. Used by voices_list. If you set this, it overrides the
setting with the same name.
Optional. Text.

voice_type
Sent with the call as voice type. Used by voices_list. If you set this, it overrides the setting
with the same name.
Optional. Text.

category
Sent with the call as category. Used by voices_list. If you set this, it overrides the setting
with the same name.
Optional. Text.

files
Voice sample recording(s) for clone_voice, sent as multipart field files (one part per file).
Platform file ref-id(s); prefer under 2 minutes of clean speech. Example: [ref-id of
sample1.mp3, ref-id of sample2.mp3]. Used by clone_voice. If you set this, it overrides the
setting with the same name.
Optional. A file.

description
Sent with the call as description. Used by clone_voice. If you set this, it overrides the
setting with the same name.
Optional. Text.

remove_background_noise
Sent with the call as remove background noise. Used by clone_voice. If you set this, it
overrides the setting with the same name.
Optional. Yes or no.

labels
Sent with the call as labels. Used by clone_voice. If you set this, it overrides the setting
with the same name.
Optional. An object.

source_lang
Sent with the call as source lang. Used by dub. If you set this, it overrides the setting with
the same name.
Optional. Text.

watermark
Sent with the call as watermark. Used by dub. If you set this, it overrides the setting with the
same name.
Optional. Yes or no.

drop_background_audio
Sent with the call as drop background audio. Used by dub. If you set this, it overrides the
setting with the same name.
Optional. Yes or no.

disable_voice_cloning
Sent with the call as disable voice cloning. Used by dub. If you set this, it overrides the
setting with the same name.
Optional. Yes or no.

operation
Which call. Accepted values: tts, stt, get_transcript, voices_list, clone_voice, dub, get_dub,
download_dub. Blank uses config.
Optional. Text.
Allowed values: tts, stt, get_transcript, voices_list, clone_voice, dub, get_dub, download_dub.

Output port: output
This port is required. You receive one object.

status
ok on HTTP 2xx. Absent on failure.
Optional. Text.

http_status
Upstream status code.
Optional. A number.

data
Parsed ElevenLabs JSON (transcript, voices, dubbing_id) or non-JSON body.
Optional. An object.

audio
Platform file ref-id for tts / download_dub when stored.
Optional. A file.

Settings

Operation
Official ElevenLabs verb. Accepted values: tts, stt, get_transcript, voices_list, clone_voice,
dub, get_dub, download_dub. Default tts = POST /v1/text-to-speech/{voice_id}.
Required. A choice.
Allowed values: tts, stt, get_transcript, voices_list, clone_voice, dub, get_dub, download_dub.

API Key
ElevenLabs xi-api-key. StudioQuack secret binding only. Never logged. Empty becomes error
'api_key is required'. Store this as a secret. Do not send it on the input.
Required. A secret.

Voice ID
Default TTS voice id when input.voice_id is blank. Example library id JBFqnCBsd6RMkjVDRZzb. The
input value overrides this when both are set.
Optional. Text.
Shown when the operation is tts.

Model ID
Default model_id. Official TTS convert default is eleven_multilingual_v2. Current TTS ids also
include eleven_v3 (expressive, 70+ languages) and eleven_flash_v2_5 (low latency). STT:
scribe_v2 (batch) / scribe_v2_realtime (streaming, not this HTTP op). Verify live list via GET
/v1/models. Docs: https://elevenlabs.io/docs/overview/models ·
https://elevenlabs.io/docs/api-reference/text-to-speech/convert
Optional. Text.
Shown when the operation is one of: tts, stt.

Voice Settings
Request-body parameter voice_settings for operation: tts. The input value overrides this when
both are set.
Optional. An object.
Shown when the operation is tts.

Previous Text
Request-body parameter previous_text for operation: tts. The input value overrides this when
both are set.
Optional. Text.
Shown when the operation is tts.

Next Text
Request-body parameter next_text for operation: tts. The input value overrides this when both
are set.
Optional. Text.
Shown when the operation is tts.

Text
TTS body text. Empty becomes error, no HTTP. Model character caps apply (e.g. multilingual_v2 10
000). The input value overrides this when both are set.
Optional. Text.
Shown when the operation is tts.

Seed
Request-body parameter seed for operation: tts. The input value overrides this when both are
set.
Optional. A number.
Shown when the operation is tts.

Language Code
ISO code for tts/stt or download_dub path {language_code}. The input value overrides this when
both are set.
Optional. Text.
Shown when the operation is one of: tts, stt, download_dub.

Enable Logging
Query-string parameter enable_logging for operation: tts. The input value overrides this when
both are set.
Optional. Yes or no.
Shown when the operation is tts.

Output Format
Query-string parameter output_format for operation: tts. The input value overrides this when
both are set.
Optional. Text.
Shown when the operation is tts.

Timestamps Granularity
Request-body parameter timestamps_granularity for operation: stt. The input value overrides this
when both are set.
Optional. Text.
Shown when the operation is stt.

Source URL
HTTPS URL of audio/video for stt or dub when file is omitted. The input value overrides this
when both are set.
Optional. Text.
Shown when the operation is one of: stt, dub.

Tag Audio Events
Request-body parameter tag_audio_events for operation: stt. The input value overrides this when
both are set.
Optional. Yes or no.
Shown when the operation is stt.

Diarize
Request-body parameter diarize for operation: stt. The input value overrides this when both are
set.
Optional. Yes or no.
Shown when the operation is stt.

File
Platform file ref-id sent as multipart field file for stt (audio/video to transcribe, min ~100
ms) and dub (source audio/video). Never inline bytes. Example: a ref-id of an uploaded
interview.mp3. The input value overrides this when both are set.
Optional. A file.
Shown when the operation is one of: stt, dub.

Webhook
Request-body parameter webhook for operation: stt. The input value overrides this when both are
set.
Optional. Text.
Shown when the operation is stt.

Keyterms
Request-body parameter keyterms for operation: stt. The input value overrides this when both are
set.
Optional. Text.
Shown when the operation is stt.

Num Speakers
Request-body parameter num_speakers for operations: stt, dub. The input value overrides this
when both are set.
Optional. A number.
Shown when the operation is one of: stt, dub.

Transcription ID
Path id for get_transcript. The input value overrides this when both are set.
Optional. Text.
Shown when the operation is get_transcript.

Category
Query-string parameter category for operation: voices_list. The input value overrides this when
both are set.
Optional. Text.
Shown when the operation is voices_list.

Page Size
Query-string parameter page_size for operation: voices_list. The input value overrides this when
both are set.
Optional. A number.
Shown when the operation is voices_list.

Next Page Token
Query-string parameter next_page_token for operation: voices_list. The input value overrides
this when both are set.
Optional. Text.
Shown when the operation is voices_list.

Voice Type
Query-string parameter voice_type for operation: voices_list. The input value overrides this
when both are set.
Optional. Text.
Shown when the operation is voices_list.

Search
Query-string parameter search for operation: voices_list. The input value overrides this when
both are set.
Optional. Text.
Shown when the operation is voices_list.

Remove Background Noise
Request-body parameter remove_background_noise for operation: clone_voice. The input value
overrides this when both are set.
Optional. Yes or no.
Shown when the operation is clone_voice.

Description
Request-body parameter description for operation: clone_voice. The input value overrides this
when both are set.
Optional. Text.
Shown when the operation is clone_voice.

Name
Display name for clone_voice or dub project. The input value overrides this when both are set.
Optional. Text.
Shown when the operation is one of: clone_voice, dub.

Files
Voice sample recording(s) for clone_voice, sent as multipart field files (one part per file).
Platform file ref-id(s); prefer under 2 minutes of clean speech. Example: [ref-id of
sample1.mp3, ref-id of sample2.mp3]. The input value overrides this when both are set.
Optional. A file.
Shown when the operation is clone_voice.

Labels
Request-body parameter labels for operation: clone_voice. The input value overrides this when
both are set.
Optional. An object.
Shown when the operation is clone_voice.

Watermark
Request-body parameter watermark for operation: dub. The input value overrides this when both
are set.
Optional. Yes or no.
Shown when the operation is dub.

Target Lang
Dub target language. ISO from 639 to 1 or from 639 to 3. Required for dub. Also used as
language_code on download_dub. The input value overrides this when both are set.
Optional. Text.
Shown when the operation is dub.

Drop Background Audio
Request-body parameter drop_background_audio for operation: dub. The input value overrides this
when both are set.
Optional. Yes or no.
Shown when the operation is dub.

Source Lang
Request-body parameter source_lang for operation: dub. The input value overrides this when both
are set.
Optional. Text.
Shown when the operation is dub.

Disable Voice Cloning
Request-body parameter disable_voice_cloning for operation: dub. The input value overrides this
when both are set.
Optional. Yes or no.
Shown when the operation is dub.

Dubbing ID
Path id for get_dub and download_dub. The input value overrides this when both are set.
Optional. Text.
Shown when the operation is one of: get_dub, download_dub.

Timeout (seconds)
HTTP timeout. Default 120. Floor 1.
Optional. A number.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
