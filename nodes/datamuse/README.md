DATAMUSE

What this node is for
This node uses the official Datamuse API v1.1. words and suggest. Datamuse Lexical API.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://api.datamuse.com. The call does not use an authorization header. A successful call
returns status ok, the HTTP status, and the provider body in data. The Datamuse page caps max at
1000. When max is omitted, the vendor uses 100 for words and 10 for suggest. Metadata letters
are d, p, s, r, and f. In a spelling pattern, a star means any number of letters and a question
mark means one letter. Vocabulary es selects Spanish. The vendor page says an API key is
required starting February 1, 2027. This node follows its definition, which dates that
requirement at 2027-01-01. The vendor documents more relation codes than this node sends. This
node only sends rel_syn, rel_ant, and rel_trg.

Operations

words
The node sends GET /words. No extra field is required.

suggest
The node sends GET /sug. Required: s.

Input port: input
This port is required. Send one object.

operation
Overrides config operation. Accepted values: words, suggest. Example: 'words'.
Optional. Text.
Allowed values: words, suggest.

ml
Means-like. Example: ringing in the ears. Used by words.
Optional. Text.

sl
Sounds-like. Example: jirraf. Used by words.
Optional. Text.

sp
Spelled-like / wildcard. Example: t??k. Used by words.
Optional. Text.

rel_syn
Synonyms of. Example: ocean. Used by words.
Optional. Text.

rel_ant
Antonyms of. Example: late. Used by words.
Optional. Text.

rel_trg
Triggers of. Example: cow. Used by words.
Optional. Text.

topics
Topic hint. Example: temperature. Used by words.
Optional. Text.

lc
Left context word. Example: drink. Used by words.
Optional. Text.

rc
Right-context word (pair of lc). Example: milk. Used by words. If you set this, it overrides the
setting with the same name.
Optional. Text.

max
from 1 to 1000. Example: 10. Used by words, suggest.
Optional. A number.

md
Metadata flags d/p/s/r/f. Example: dp. Used by words.
Optional. Text.

s
suggest REQUIRED prefix. Example: rawand. Required for suggest.
Optional. Text.

v
Vocabulary. es for Spanish. Example: es. Used by suggest.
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

Operation
Default operation when input.operation is blank. Accepted values: words, suggest. Example:
'words'.
Required. A choice.
Allowed values: words, suggest.

API Key
Optional Datamuse API key sent as query param api_key (https://www.datamuse.com/api/). Required
from 2027-01-01. Until then omit for keyless use (100k req/day). Bind a StudioQuack secret. Do
not log it, and do not put it on the input. Store this as a secret. Do not send it on the input.
Optional. A secret.

Rc
Default right-context word (rc) for words queries when INPUT rc is blank. Pair of lc. The input
value overrides this when both are set.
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
