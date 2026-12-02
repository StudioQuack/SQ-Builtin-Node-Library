AssemblyAI

What this node is for

Official AssemblyAI v2 transcripts (POST/GET) plus upload on INPUT input to OUTPUT output. realtime is ingress (Streaming WebSocket is not opened). Audio uses type file on upload.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting api_key is sent in the authorization header. The service address starts at https://api.assemblyai.com. Docs: https://www.assemblyai.com/docs/api-reference/transcripts/submit. Terms: https://www.assemblyai.com/legal/terms-of-service. LeMUR dropped (LLM Gateway is a different host). A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

The calls you can run

transcribe
Transcribe. Method POST. Path /v2/transcript. The call requires audio_url.

get_transcript
Get transcript. Method GET. Path /v2/transcript/{transcript_id}. The call requires transcript_id.

upload
Upload. Method POST. Path /v2/upload. The call requires file. The body is sent as application/octet-stream.

realtime
Realtime. This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. Per-operation fields. transcribe requires audio_url. Prefer speech_models (array). When redact_pii is true, also set redact_pii_policies. get_transcript requires transcript_id. upload uses file (type file). realtime is ingress, use a workflow message event. Do not put api_key here. Example: {"audio_url":"https://assembly.ai/wildfires.mp3","speech_models":["universal-3-5-pro"]}.

operation
Which official call to run. Accepted values: transcribe, get_transcript, upload, realtime. Overrides instance Operation when set. transcribe = POST /v2/transcript; get_transcript = GET by transcript_id; upload = POST /v2/upload; realtime is ingress only (workflow message event). Example: get_transcript.
Optional.
Allowed values: transcribe, get_transcript, upload, or realtime. Leave it empty when you do not need it.

audio_url
HTTPS URL of media for transcribe, or upload_url from operation=upload.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

file
Platform file ref-id for upload (POST /v2/upload raw bytes). Never inline bytes.
Optional.
Allowed values: a platform file, not the raw file bytes. Leave it empty when you do not need it.

transcript_id
Path id for get_transcript.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

speech_models
Official async model selector (POST /v2/transcript). Priority-ordered list. Current docs: universal-3-5-pro (recommended, 18 languages) and universal-2 (99 languages). Default if omitted: ["universal-3-5-pro", "universal-2"]. https://www.assemblyai.com/docs/pre-recorded-audio/select-the-speech-model
Optional.
Allowed values: a list. Default is an empty list.

language_code
Optional language_code. Omit with language_detection for auto.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

speaker_labels
Optional diarization flag on transcribe.
Optional.
Allowed values: yes or no. Default is no.

webhook_url
Optional completion webhook. Prefer this over tight polling.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

language_detection
Request-body parameter language_detection for operation: transcribe.
Optional.
Allowed values: yes or no. Default is no.

speakers_expected
Request-body parameter speakers_expected for operation: transcribe.
Optional.
Allowed values: a number. Default is 0.

punctuate
Request-body parameter punctuate for operation: transcribe.
Optional.
Allowed values: yes or no. Default is no.

format_text
Request-body parameter format_text for operation: transcribe.
Optional.
Allowed values: yes or no. Default is no.

webhook_auth_header_name
Request-body parameter webhook_auth_header_name for operation: transcribe.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

webhook_auth_header_value
Request-body parameter webhook_auth_header_value for operation: transcribe.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

filter_profanity
Request-body parameter filter_profanity for operation: transcribe.
Optional.
Allowed values: yes or no. Default is no.

redact_pii
Request-body parameter redact_pii for operation transcribe. When true, AssemblyAI requires redact_pii_policies on the same request.
Optional.
Allowed values: yes or no. Default is no.

redact_pii_policies
Policy names for POST /v2/transcript. Required when redact_pii is true; omit when it is false. Example: ["person_name", "phone_number", "email_address"]. https://www.assemblyai.com/docs/pre-recorded-audio/pii-redaction
Optional.
Allowed values: a list. Default is an empty list.

auto_highlights
Request-body parameter auto_highlights for operation: transcribe.
Optional.
Allowed values: yes or no. Default is no.

summarization
Request-body parameter summarization for operation: transcribe.
Optional.
Allowed values: yes or no. Default is no.

sentiment_analysis
Request-body parameter sentiment_analysis for operation: transcribe.
Optional.
Allowed values: yes or no. Default is no.

entity_detection
Request-body parameter entity_detection for operation: transcribe.
Optional.
Allowed values: yes or no. Default is no.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (Transcript JSON or upload_url). A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Ok on HTTP 2xx. Absent on failure.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Upstream status code.
Optional.
Allowed values: a number. Default is 0.

data
Parsed AssemblyAI JSON (id, status, text, words, upload_url).
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Official AssemblyAI verb. Accepted values: transcribe, get_transcript, upload, realtime. Default transcribe = POST /v2/transcript. realtime = ingress (no socket).
Required.
Allowed values: transcribe, get_transcript, upload, or realtime. Default is transcribe.

API Key
AssemblyAI API key. Sent as header authorization (raw key, no Bearer). StudioQuack secret only. Never logged.
Required.
Allowed values: the secret value.

Timeout (seconds)
HTTP timeout. Default 60. Floor 1.
Optional.
Allowed values: a number. Default is 60.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
