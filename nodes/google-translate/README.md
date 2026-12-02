GOOGLE TRANSLATE

What this node is for

This node translates text, detects a language, and lists supported languages with Cloud Translation v3. v3 wants a bearer access token. An API key is not accepted on these calls. Auth is StudioQuack secret access_token sent as Authorization Bearer (v3 does not accept API keys).

How it works

The node calls https://translate.googleapis.com. The access token in settings is sent as a Bearer authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port.

translate
Sends POST https://translate.googleapis.com/v3/projects/{project}:translateText. You must send project, contents, and targetLanguageCode.

detect
Sends POST https://translate.googleapis.com/v3/projects/{project}:detectLanguage. You must send project.

languages
Sends GET https://translate.googleapis.com/v3/projects/{project}/supportedLanguages. You must send project.

Input port: input

This port is required. Send one object. Per-operation fields. translate requires contents + targetLanguageCode. detect uses content. project overrides config. Regional parent: set project to '{id}/locations/{location}'. Do not put access_token here. Example: {"contents":["Hello"],"targetLanguageCode":"es"}.

project
GCP project id or number for path {project}. Overrides config. For a region use '{project}/locations/{location}'.
Optional. Text. Required when you run translate, detect, or languages.
Allowed values: Text this field accepts. Leave it empty to omit it.

contents
translate body contents[] of UTF-8 strings. Required for translate. Keep under 30 000 codepoints per request.
Optional. List. Required when you run translate.
Allowed values: A list. Leave it empty to omit it.

content
detect body content (source text).
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

targetLanguageCode
translate target ISO-639 code, e.g. es, zh-CN, sr-Latn.
Optional. Text. Required when you run translate.
Allowed values: Text this field accepts. Leave it empty to omit it.

sourceLanguageCode
Optional source ISO-639. Omit to auto-detect.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

mimeType
text/plain or text/html. Default per API is text/html if omitted.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

model
Optional model resource name, e.g. projects/{id}/locations/global/models/general/nmt.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

displayLanguageCode
languages query: ISO code for language names in the response.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

glossaryConfig
The node sends it in the JSON body for translate. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

labels
The node sends it in the JSON body for translate. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

transliterationConfig
TranslateTextRequest.transliterationConfig {enableTransliteration}. translate.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (TranslateTextResponse / DetectLanguageResponse / languages). Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
ok on HTTP 2xx. Absent on failure.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

http_status
Upstream status code.
Present when the result includes it. Number.
Allowed values: A number.

data
Parsed Cloud Translation JSON.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Stored as operation. Official v3 verb. EXACT: translate or detect or languages. Default translate = POST /v3/projects/{project}:translateText.
Required. Choice. Default is translate.
Allowed values: translate, detect, or languages.

Access Token
Stored as access_token. OAuth 2.0 access token (scope cloud-translation or cloud-platform). Sent as Authorization: Bearer. v3 does not accept API keys. StudioQuack secret only. Never logged.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

GCP Project
Default path {project} (project id or number). Override per invoke on input.
Required. Text.
Allowed values: Text this field accepts.

Timeout (seconds)
Stored as timeout_seconds. HTTP timeout. Default 30. Floor 1.
Optional. Number. Default is 30.
Allowed values: A number. Leave it empty to omit it.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
