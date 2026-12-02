DICTIONARY API

What this node is for
This node uses the official Merriam-Webster Collegiate Dictionary JSON API v3. define only (no
random endpoint exists).

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://www.dictionaryapi.com. The node sends Key as a query parameter. A successful call
returns status ok, the HTTP status, and the provider body in data. The collegiate product page
shows a JSON request under /api/v3/references/collegiate/json/ and the word, with the key in the
query string. This node uses that shape. It also accepts the other reference sets listed in its
definition.

Operations

define
The node sends GET /api/v3/references/ref/json/word. Required: word.

Input port: input
This port is required. Send one object.

word
Headword to look up. Path {word}. Example: ubiquitous. Required for define. If you set this, it
overrides the setting with the same name.
Optional. Text.

ref
Merriam-Webster reference set. Accepted values: collegiate, intermediate, learners, spanish,
medical, collegiate-thesaurus, schdil. Default collegiate. Used by define. If you set this, it
overrides the setting with the same name.
Optional. Text.

Output port: output
This port is required. You receive one object.

status
Present on HTTP 2xx. Accepted values: 'ok'. Absent on failure. Example: 'ok'.
Optional. Text.

http_status
HTTP status from the provider. Example: 200.
Optional. A number.

data
Parsed JSON body (or raw text if not JSON). Example: provider object.
Optional. An object.

Settings

Key
Merriam-Webster API key (query key=). https://www.dictionaryapi.com/ Store this as a secret. Do
not send it on the input.
Required. A secret.

ref
Default dictionary when INPUT ref is empty. The input value overrides this when both are set.
Optional. Text.

Word
Headword to look up. Path {word}. Example: ubiquitous. The input value overrides this when both
are set.
Optional. Text.

Timeout Seconds
Connect+read timeout seconds. Default 25. 0 or less falls back to 25. Example: 25.
Optional. A number.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
