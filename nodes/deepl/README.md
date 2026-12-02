DEEPL

What this node is for
This node uses the official DeepL API (translate v2, glossaries + languages v3) on INPUT input
becomes OUTPUT output. Default host is Pro https://api.deepl.com.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is https://api.deepl.com.
The node sends Auth Key in the Authorization header, after DeepL-Auth-Key. A successful call
returns status ok, the HTTP status, and the provider body in data. The vendor documents a free
host at api-free.deepl.com and a Pro host at api.deepl.com. This node calls
https://api.deepl.com. Translate needs text and a target language. When a glossary is applied,
the vendor requires a source language because it will not auto-detect.

Operations

translate
The node sends POST /v2/translate. Required: text, target_lang.

glossary_create
The node sends POST /v3/glossaries. Required: name.

glossary_list
The node sends GET /v3/glossaries. No extra field is required.

languages
The node sends GET /v3/languages. No extra field is required.

Input port: input
This port is required. Send one object.

operation
Which official call to run. Accepted values: translate, glossary_create, glossary_list,
languages. Overrides instance Operation when set. translate = POST /v2/translate;
glossary_create = POST /v3/glossaries; glossary_list = GET /v3/glossaries; languages = GET
/v3/languages. Example: languages.
Optional. Text.
Allowed values: translate, glossary_create, glossary_list, languages.

text
translate body text. String or JSON array of UTF-8 strings. Empty becomes error, no HTTP.
Provider cap 128 KiB. Required for translate.
Optional. Text.

target_lang
translate target, e.g. DE, EN-US, EN-GB, PT-BR, ZH-HANS. Also first-dictionary target on
glossary_create. Required for translate.
Optional. Text.

source_lang
Optional source. Required by DeepL when glossary_id is set (no auto-detect with glossaries).
Used by translate, glossary_create.
Optional. Text.

formality
Overrides config. Accepted values: default, more, less, prefer_more, prefer_less. Used by
translate. If you set this, it overrides the setting with the same name.
Optional. Text.

glossary_id
Apply a glossary on translate. Used by translate.
Optional. Text.

name
glossary_create name (at most 1024 UTF-8 bytes). Required for glossary_create.
Optional. Text.

entries
TSV (Hello\tGuten Tag) or CSV per entries_format when not sending dictionaries[]. Used by
glossary_create.
Optional. Text.

dictionaries
v3 dictionaries array {source_lang, target_lang, entries, entries_format}. Used by
glossary_create.
Optional. A list.

resource
languages query. Default translate_text. Allowed: translate_text, glossary (other resources
exist but are out of catalog scope). Used by languages.
Optional. Text.

preserve_formatting
Sent with the call as preserve formatting. Used by translate.
Optional. Text.

split_sentences
Sent with the call as split sentences. Used by translate.
Optional. Text.

tag_handling
Sent with the call as tag handling. Used by translate.
Optional. Text.

context
Sent with the call as context. Used by translate.
Optional. An object.

show_billed_characters
Sent with the call as show billed characters. Used by translate.
Optional. Text.

entries_format
Sent with the call as entries format. Used by glossary_create.
Optional. Text.

include
Sent with the call as include. Used by languages.
Optional. Text.

Output port: output
This port is required. You receive one object.

status
ok on HTTP 2xx/201. Absent on failure.
Optional. Text.

http_status
Upstream status code.
Optional. A number.

data
Parsed DeepL JSON.
Optional. An object.

Settings

Operation
Official DeepL verb. Accepted values: translate, glossary_create, glossary_list, languages.
Default translate = POST /v2/translate.
Required. A choice.
Allowed values: translate, glossary_create, glossary_list, languages.

Auth Key
DeepL authentication key. Sent as Authorization: DeepL-Auth-Key {auth_key}. StudioQuack secret
only. Never logged. Free keys end with :fx . use host https://api-free.deepl.com (this node
defaults to Pro https://api.deepl.com). Store this as a secret. Do not send it on the input.
Required. A secret.

Formality
Default translate formality when input omits it. Accepted values: default, more, less,
prefer_more, prefer_less. The input value overrides this when both are set.
Optional. A choice.
Allowed values: default, more, less, prefer_more, prefer_less.

Timeout (seconds)
HTTP timeout. Default 30. Floor 1.
Optional. A number.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
