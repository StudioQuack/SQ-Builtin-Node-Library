ELEVENLABS

What this node is for
Official ElevenLabs API (TTS, STT, voices, Instant Voice Clone, dubbing) on INPUT input
→ OUTPUT output. operation selects the HTTP verb.

How it works
Auth is StudioQuack secret api_key sent as xi-api-key. Audio in/out uses type file
(platform ref-id). Docs: https://elevenlabs.io/docs/api-reference. Terms:
https://elevenlabs.io/terms-of-use. Never log api_key. Voice clone requires speaker
consent. The usual host is https://api.elevenlabs.io. The api_key setting is sent in the
xi-api-key header. If timeout_seconds is empty, the call waits 120 seconds. Each
operation does one call. The public ElevenLabs docs also list regional hosts for the
United States, Europe, India, and Singapore. This node calls https://api.elevenlabs.io.

tts
Sends POST https://api.elevenlabs.io/v1/text-to-speech/{voice_id}. This call needs text,
voice_id.

stt
Sends POST https://api.elevenlabs.io/v1/speech-to-text. This call has no required input
fields of its own.

get_transcript
Sends GET https://api.elevenlabs.io/v1/speech-to-text/transcripts/{transcription_id}.
This call needs transcription_id.

voices_list
Sends GET https://api.elevenlabs.io/v2/voices. This call has no required input fields of
its own.

clone_voice
Sends POST https://api.elevenlabs.io/v1/voices/add. This call needs name.

dub
Sends POST https://api.elevenlabs.io/v1/dubbing. This call needs target_lang.

get_dub
Sends GET https://api.elevenlabs.io/v1/dubbing/{dubbing_id}. This call needs dubbing_id.

download_dub
Sends GET https://api.elevenlabs.io/v1/dubbing/{dubbing_id}/audio/{language_code}. This
call needs dubbing_id, language_code.

Input port: input
This port is required. Per-operation fields. tts needs text + voice_id. stt needs file
(type file) or source_url. clone_voice needs name + files (type file). dub needs
target_lang + file or source_url. Do not put api_key here. Example:
{"text":"Hello","voice_id":"JBFqnCBsd6RMkjVDRZzb"}.

text
TTS body text. Empty → error, no HTTP. Model character caps apply (e.g. multilingual_v2
10 000).
This field is optional.
Allowed values: any text.

voice_id
Path {voice_id} for tts. Overrides config when non-blank. From voices_list.
This field is optional.
Allowed values: any text.

file
Platform file ref-id sent as multipart field file for stt (audio/video to transcribe,
min ~100 ms) and dub (source audio/video). Never inline bytes. Example: a ref-id of an
uploaded interview.mp3.
This field is optional.
Allowed values: a file.

source_url
HTTPS URL of audio/video for stt or dub when file is omitted.
This field is optional.
Allowed values: any text.

transcription_id
Path id for get_transcript.
This field is optional.
Allowed values: any text.

dubbing_id
Path id for get_dub and download_dub.
This field is optional.
Allowed values: any text.

target_lang
Dub target language. ISO 639-1 or 639-3. Required for dub. Also used as language_code on
download_dub.
This field is optional.
Allowed values: any text.

language_code
ISO code for tts/stt or download_dub path {language_code}.
This field is optional.
Allowed values: any text.

name
Display name for clone_voice or dub project.
This field is optional.
Allowed values: any text.

output_format
Query-string parameter output_format for operation: tts.
This field is optional.
Allowed values: any text.

enable_logging
Query-string parameter enable_logging for operation: tts.
This field is optional.
Allowed values: yes or no.

voice_settings
Request-body parameter voice_settings for operation: tts.
This field is optional. The default is an empty object.
Allowed values: an object.

seed
Request-body parameter seed for operation: tts.
This field is optional. The default is 0.
Allowed values: a number.

previous_text
Request-body parameter previous_text for operation: tts.
This field is optional.
Allowed values: any text.

next_text
Request-body parameter next_text for operation: tts.
This field is optional.
Allowed values: any text.

diarize
Request-body parameter diarize for operation: stt.
This field is optional.
Allowed values: yes or no.

num_speakers
Request-body parameter num_speakers for operations: stt, dub.
This field is optional. The default is 0.
Allowed values: a number.

timestamps_granularity
Request-body parameter timestamps_granularity for operation: stt.
This field is optional.
Allowed values: any text.

tag_audio_events
Request-body parameter tag_audio_events for operation: stt.
This field is optional. The default is false.
Allowed values: yes or no.

webhook
Request-body parameter webhook for operation: stt.
This field is optional.
Allowed values: any text.

keyterms
Request-body parameter keyterms for operation: stt.
This field is optional.
Allowed values: any text.

search
Query-string parameter search for operation: voices_list.
This field is optional.
Allowed values: any text.

page_size
Query-string parameter page_size for operation: voices_list.
This field is optional.
Allowed values: a number.

next_page_token
Query-string parameter next_page_token for operation: voices_list.
This field is optional.
Allowed values: any text.

voice_type
Query-string parameter voice_type for operation: voices_list.
This field is optional.
Allowed values: any text.

category
Query-string parameter category for operation: voices_list.
This field is optional.
Allowed values: any text.

files
Voice sample recording(s) for clone_voice, sent as multipart field files (one part per
file). Platform file ref-id(s); prefer under 2 minutes of clean speech. Example: [ref-id
of sample1.mp3, ref-id of sample2.mp3].
This field is optional.
Allowed values: a file.

description
Request-body parameter description for operation: clone_voice.
This field is optional.
Allowed values: any text.

remove_background_noise
Request-body parameter remove_background_noise for operation: clone_voice.
This field is optional. The default is false.
Allowed values: yes or no.

labels
Request-body parameter labels for operation: clone_voice.
This field is optional. The default is an empty object.
Allowed values: an object.

source_lang
Request-body parameter source_lang for operation: dub.
This field is optional.
Allowed values: any text.

watermark
Request-body parameter watermark for operation: dub.
This field is optional. The default is false.
Allowed values: yes or no.

drop_background_audio
Request-body parameter drop_background_audio for operation: dub.
This field is optional. The default is false.
Allowed values: yes or no.

disable_voice_cloning
Request-body parameter disable_voice_cloning for operation: dub.
This field is optional.
Allowed values: yes or no.

operation
Which call. EXACT: tts, stt, get_transcript, voices_list, clone_voice, dub, get_dub,
download_dub. Blank uses config.
This field is optional.
Allowed values: any text.

Output port: output
This port is required. Success: status=ok, http_status, data (provider JSON or audio
body). TTS/download_dub audio is type file when the handler stores bytes. Errors raise a
BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED,
HTTP_status, REQUEST_FAILED); secrets are redacted.

status
ok on HTTP 2xx. Absent on failure.
This field is optional.
Allowed values: any text.

http_status
Upstream status code.
This field is optional. The default is 0.
Allowed values: a number.

data
Parsed ElevenLabs JSON (transcript, voices, dubbing_id) or non-JSON body.
This field is optional. The default is an empty object.
Allowed values: an object.

audio
Platform file ref-id for tts / download_dub when stored. this node may instead leave
bytes in data.
This field is optional.
Allowed values: a file.

Settings

Operation
Official ElevenLabs verb. EXACT: tts, stt, get_transcript, voices_list, clone_voice,
dub, get_dub, download_dub. Default tts = POST /v1/text-to-speech/{voice_id}.
This setting is required. The default is tts.
Allowed values: tts, stt, get_transcript, voices_list, clone_voice, dub, get_dub, or
download_dub.

API Key
Stored name: api_key. ElevenLabs xi-api-key. StudioQuack secret binding only. Never
logged. Empty → error 'api_key is required'.
This setting is required.
Allowed values: a secret value.

Voice ID
Stored name: voice_id. Default TTS voice id when input.voice_id is blank. Example
library id JBFqnCBsd6RMkjVDRZzb.
This setting is optional.
Allowed values: any text.

Model ID
Stored name: model_id. Default model_id. Official TTS convert default is
eleven_multilingual_v2. Current TTS ids also include eleven_v3 (expressive, 70+
languages) and eleven_flash_v2_5 (low latency). STT: scribe_v2 (batch) /
scribe_v2_realtime (streaming, not this HTTP op). Verify live list via GET /v1/models.
Docs: https://elevenlabs.io/docs/overview/models ·
https://elevenlabs.io/docs/api-reference/text-to-speech/convert
This setting is optional. The default is eleven_multilingual_v2.
Allowed values: any text.

Voice Settings
Stored name: voice_settings. Request-body parameter voice_settings for operation: tts.
This setting is optional.
Allowed values: an object.

Previous Text
Stored name: previous_text. Request-body parameter previous_text for operation: tts.
This setting is optional.
Allowed values: any text.

Next Text
Stored name: next_text. Request-body parameter next_text for operation: tts.
This setting is optional.
Allowed values: any text.

Text
TTS body text. Empty → error, no HTTP. Model character caps apply (e.g. multilingual_v2
10 000).
This setting is optional.
Allowed values: any text.

Seed
Request-body parameter seed for operation: tts.
This setting is optional.
Allowed values: a number.

Language Code
Stored name: language_code. ISO code for tts/stt or download_dub path {language_code}.
This setting is optional.
Allowed values: any text.

Enable Logging
Stored name: enable_logging. Query-string parameter enable_logging for operation: tts.
This setting is optional.
Allowed values: yes or no.

Output Format
Stored name: output_format. Query-string parameter output_format for operation: tts.
This setting is optional.
Allowed values: any text.

Timestamps Granularity
Stored name: timestamps_granularity. Request-body parameter timestamps_granularity for
operation: stt.
This setting is optional.
Allowed values: any text.

Source URL
Stored name: source_url. HTTPS URL of audio/video for stt or dub when file is omitted.
This setting is optional.
Allowed values: any text.

Tag Audio Events
Stored name: tag_audio_events. Request-body parameter tag_audio_events for operation:
stt.
This setting is optional.
Allowed values: yes or no.

Diarize
Request-body parameter diarize for operation: stt.
This setting is optional.
Allowed values: yes or no.

File
Platform file ref-id sent as multipart field file for stt (audio/video to transcribe,
min ~100 ms) and dub (source audio/video). Never inline bytes. Example: a ref-id of an
uploaded interview.mp3.
This setting is optional.
Allowed values: a file.

Webhook
Request-body parameter webhook for operation: stt.
This setting is optional.
Allowed values: any text.

Keyterms
Request-body parameter keyterms for operation: stt.
This setting is optional.
Allowed values: any text.

Num Speakers
Stored name: num_speakers. Request-body parameter num_speakers for operations: stt, dub.
This setting is optional.
Allowed values: a number.

Transcription ID
Stored name: transcription_id. Path id for get_transcript.
This setting is optional.
Allowed values: any text.

Category
Query-string parameter category for operation: voices_list.
This setting is optional.
Allowed values: any text.

Page Size
Stored name: page_size. Query-string parameter page_size for operation: voices_list.
This setting is optional.
Allowed values: a number.

Next Page Token
Stored name: next_page_token. Query-string parameter next_page_token for operation:
voices_list.
This setting is optional.
Allowed values: any text.

Voice Type
Stored name: voice_type. Query-string parameter voice_type for operation: voices_list.
This setting is optional.
Allowed values: any text.

Search
Query-string parameter search for operation: voices_list.
This setting is optional.
Allowed values: any text.

Remove Background Noise
Stored name: remove_background_noise. Request-body parameter remove_background_noise for
operation: clone_voice.
This setting is optional.
Allowed values: yes or no.

Description
Request-body parameter description for operation: clone_voice.
This setting is optional.
Allowed values: any text.

Name
Display name for clone_voice or dub project.
This setting is optional.
Allowed values: any text.

Files
Voice sample recording(s) for clone_voice, sent as multipart field files (one part per
file). Platform file ref-id(s); prefer under 2 minutes of clean speech. Example: [ref-id
of sample1.mp3, ref-id of sample2.mp3].
This setting is optional.
Allowed values: a file.

Labels
Request-body parameter labels for operation: clone_voice.
This setting is optional.
Allowed values: an object.

Watermark
Request-body parameter watermark for operation: dub.
This setting is optional.
Allowed values: yes or no.

Target Lang
Stored name: target_lang. Dub target language. ISO 639-1 or 639-3. Required for dub.
Also used as language_code on download_dub.
This setting is optional.
Allowed values: any text.

Drop Background Audio
Stored name: drop_background_audio. Request-body parameter drop_background_audio for
operation: dub.
This setting is optional.
Allowed values: yes or no.

Source Lang
Stored name: source_lang. Request-body parameter source_lang for operation: dub.
This setting is optional.
Allowed values: any text.

Disable Voice Cloning
Stored name: disable_voice_cloning. Request-body parameter disable_voice_cloning for
operation: dub.
This setting is optional.
Allowed values: yes or no.

Dubbing ID
Stored name: dubbing_id. Path id for get_dub and download_dub.
This setting is optional.
Allowed values: any text.

Timeout (seconds)
Stored name: timeout_seconds. HTTP timeout. Default 120. Floor 1.
This setting is optional. The default is 120.
Allowed values: a number.

When the call fails
When the call fails, read the output and the run error. A success includes status. The
vendor body is in data when the call succeeds. Check every required setting, every
required input field, the host, and the credential. A rate limit or an HTTP error from
the vendor stops the call. The error text should not contain the secret.
