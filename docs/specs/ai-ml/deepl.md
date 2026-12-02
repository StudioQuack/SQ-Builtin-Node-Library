DEEPL

What this node is for
Official DeepL API (translate v2, glossaries + languages v3) on INPUT input → OUTPUT
output. Default host is Pro https://api.deepl.com.

How it works
Free plan uses https://api-free.deepl.com (this node has one baseUrl). Auth is
StudioQuack secret auth_key sent as Authorization DeepL-Auth-Key. Docs:
https://developers.deepl.com/docs/getting-started/auth. Terms:
https://www.deepl.com/pro-license. Never log auth_key. The usual host is
https://api.deepl.com. The auth_key setting is sent in the Authorization header with the
prefix DeepL-Auth-Key. If timeout_seconds is empty, the call waits 30 seconds. Each
operation does one call. The public DeepL docs also cover document translation,
rephrase, and voice, and they tell Free-plan callers to use api-free.deepl.com. This
node calls https://api.deepl.com and only the translate, glossary, and languages
operations listed here.

translate
Sends POST https://api.deepl.com/v2/translate. This call needs text, target_lang.

glossary_create
Sends POST https://api.deepl.com/v3/glossaries. This call needs name.

glossary_list
Sends GET https://api.deepl.com/v3/glossaries. This call has no required input fields of
its own.

languages
Sends GET https://api.deepl.com/v3/languages. This call has no required input fields of
its own.

Input port: input
This port is required. Per-operation fields. operation overrides the instance Operation
when set. translate requires text + target_lang. glossary_create requires name (+
dictionaries or entries). languages accepts resource. Do not put auth_key here. Example:
{"operation":"translate","text":"Hello","target_lang":"DE"}.

operation
Which official call to run. EXACT values: translate, glossary_create, glossary_list,
languages. Overrides instance Operation when set. translate = POST /v2/translate;
glossary_create = POST /v3/glossaries; glossary_list = GET /v3/glossaries; languages =
GET /v3/languages. Example: languages.
This field is optional.
Allowed values: any text.

text
translate body text. String or JSON array of UTF-8 strings. Empty → error, no HTTP.
Provider cap 128 KiB.
This field is optional.
Allowed values: any text.

target_lang
translate target, e.g. DE, EN-US, EN-GB, PT-BR, ZH-HANS. Also first-dictionary target on
glossary_create.
This field is optional.
Allowed values: any text.

source_lang
Optional source. Required by DeepL when glossary_id is set (no auto-detect with
glossaries).
This field is optional.
Allowed values: any text.

formality
Overrides config. EXACT: default, more, less, prefer_more, prefer_less.
This field is optional.
Allowed values: any text.

glossary_id
Apply a glossary on translate.
This field is optional.
Allowed values: any text.

name
glossary_create name (≤ 1024 UTF-8 bytes).
This field is optional.
Allowed values: any text.

entries
TSV (Hello\tGuten Tag) or CSV per entries_format when not sending dictionaries[].
This field is optional.
Allowed values: any text.

dictionaries
v3 dictionaries array {source_lang, target_lang, entries, entries_format}.
This field is optional. The default is an empty list.
Allowed values: a list.

resource
languages query. Default translate_text. Allowed: translate_text, glossary (other
resources exist but are out of catalog scope).
This field is optional.
Allowed values: any text.

preserve_formatting
Request-body parameter preserve_formatting for operation: translate.
This field is optional.
Allowed values: any text.

split_sentences
Request-body parameter split_sentences for operation: translate.
This field is optional.
Allowed values: any text.

tag_handling
Request-body parameter tag_handling for operation: translate.
This field is optional.
Allowed values: any text.

context
Request-body parameter context for operation: translate.
This field is optional.
Allowed values: an object.

show_billed_characters
Request-body parameter show_billed_characters for operation: translate.
This field is optional.
Allowed values: any text.

entries_format
Request-body parameter entries_format for operation: glossary_create.
This field is optional.
Allowed values: any text.

include
Query-string parameter include for operation: languages.
This field is optional.
Allowed values: any text.

Output port: output
This port is required. Success: status=ok, http_status, data (translations, glossaries,
or languages). HTTP 456 = quota exceeded. Errors raise a BPMN error for the error
boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_status, REQUEST_FAILED);
secrets are redacted.

status
ok on HTTP 2xx/201. Absent on failure.
This field is optional.
Allowed values: any text.

http_status
Upstream status code.
This field is optional. The default is 0.
Allowed values: a number.

data
Parsed DeepL JSON.
This field is optional. The default is an empty object.
Allowed values: an object.

Settings

Operation
Official DeepL verb. EXACT: translate, glossary_create, glossary_list, languages.
Default translate = POST /v2/translate.
This setting is required. The default is translate.
Allowed values: translate, glossary_create, glossary_list, or languages.

Auth Key
Stored name: auth_key. DeepL authentication key. Sent as Authorization: DeepL-Auth-Key
{auth_key}. StudioQuack secret only. Never logged. Free keys end with :fx, use host
https://api-free.deepl.com (this node defaults to Pro https://api.deepl.com).
This setting is required.
Allowed values: a secret value.

Formality
Default translate formality when input omits it. EXACT: default, more, less,
prefer_more, prefer_less.
This setting is optional. The default is default.
Allowed values: default, more, less, prefer_more, or prefer_less.

Timeout (seconds)
Stored name: timeout_seconds. HTTP timeout. Default 30. Floor 1.
This setting is optional. The default is 30.
Allowed values: a number.

When the call fails
When the call fails, read the output and the run error. A success includes status. The
vendor body is in data when the call succeeds. Check every required setting, every
required input field, the host, and the credential. A rate limit or an HTTP error from
the vendor stops the call. The error text should not contain the secret.
