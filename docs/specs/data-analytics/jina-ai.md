JINA AI

What this node is for

This node is for Jina AI. Jina Reader / Search / DeepSearch / Embeddings.
Official Jina Search Foundation HTTP: Reader POST https://r.jina.ai/ {url}, Search POST https://s.jina.ai/ {q}, DeepSearch POST https://deepsearch.jina.ai/v1/chat/completions (OpenAI-compat, model jina-deepsearch-v1), Embeddings POST https://api.jina.ai/v1/embeddings.
OfficialApiSpec has one baseUrl; embed overrides per-op.
Bearer api_key.
Reader fetches caller-supplied URLs only, honor robots.txt; not a paywall or robots bypass.
Docs: https://jina.ai/reader/.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting api_key is sent on the Authorization header as Bearer, then the token.
The host comes from the settings. The spec does not fix a full host.

Operations

read
POST https:r.jina.ai/
Required fields: url.
Body fields: url.

search
POST https:s.jina.ai/
Required fields: q.
Body fields: q, gl, hl, num, site, location, page.

deep_research
POST https:deepsearch.jina.ai/v1/chat/completions
Required fields: messages.
Body fields: model, messages, stream, reasoning_effort, budget_tokens.
If you omit model, the body uses jina-deepsearch-v1.

embed
POST https://api.jina.ai/v1/embeddings
Required fields: input.
Body fields: model, input, task, dimensions, embedding_type, normalized, late_chunking, truncate.
This operation uses its own base address, shown above.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.
read requires url (http/https).

operation
Optional. Text. Overrides config operation.
Allowed values: read, search, deep_research, or embed.

url
Optional. Text. URL to read for read (r.jina.ai). Example: https://example.com.
Allowed values: text. Leave it empty to omit it.
Required when the operation is read.

q
Optional. Text. Search query for search (s.jina.ai). Example: studioquack workflow.
Allowed values: text. Leave it empty to omit it.
Required when the operation is search.

site
Optional. Text. Restrict search to a site. Official site.
Allowed values: text. Leave it empty to omit it.
Also sent on search as body.

gl
Optional. Text. Search country code. Official gl. Example: us.
Allowed values: text. Leave it empty to omit it.
Also sent on search as body.

hl
Optional. Text. Search language. Official hl. Example: en.
Allowed values: text. Leave it empty to omit it.
Also sent on search as body.

num
Optional. A number. Search result count. Official num.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on search as body.

messages
Optional. A list. Chat messages [{role, content}] for deep_research. Official messages.
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Required when the operation is deep_research.

model
Optional. Text. Model id for deep_research / embed. Example: jina-embeddings-v3.
Allowed values: text. Leave it empty to omit it.
Also sent on deep_research as body, embed as body.

embed_input
Optional. Text. Text or list of texts for embed (maps to API input). Tools: embed_input or text.
Allowed values: text. Leave it empty to omit it.

text
Optional. Text. Alias for embed_input on operation embed.
Allowed values: text. Leave it empty to omit it.

task
Optional. Text. embed task. Typical: retrieval.query or retrieval.passage or text-matching or classification.
Allowed values: text. Leave it empty to omit it.
Also sent on embed as body.

dimensions
Optional. A number. embed dimensions.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on embed as body.

embedding_type
Optional. Text. embed embedding_type. Typical: float or base64 or binary.
Allowed values: text. Leave it empty to omit it.
Also sent on embed as body.

normalized
Optional. Yes or no. embed normalized.
Allowed values: yes or no.
Stored default: no.
Also sent on embed as body.

late_chunking
Optional. Yes or no. embed late_chunking.
Allowed values: yes or no.
Stored default: no.
Also sent on embed as body.

truncate
Optional. Yes or no. embed truncate.
Allowed values: yes or no.
Stored default: no.
Also sent on embed as body.

reasoning_effort
Optional. Text. deep_research reasoning_effort. Typical: low or medium or high.
Allowed values: text. Leave it empty to omit it.
Also sent on deep_research as body.

location
Optional. Text. Search location bias. Official location.
Allowed values: text. Leave it empty to omit it.
Also sent on search as body.

page
Optional. A number. Search page. Official page.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on search as body.

budget_tokens
Optional. A number. deep_research budget_tokens.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on deep_research as body.

Output port: output

This port is required. You receive one object when the call succeeds.

status
Returned when the call succeeds. Text. The node passes this value through.
Allowed values: ok' on HTTP 2xx.

http_status
Returned when the call succeeds. A number. Upstream status code.
Allowed values: a number.

data
Returned when the call succeeds. An object. Provider JSON (title/url/content, search results, chat completion, or embeddings data[]).
Allowed values: an object.

Settings

Operation
Required. A choice. Default verb.
Allowed values: read, search, deep_research, or embed.
Default: read.

API key
Required. Secret text. Jina API key (https://jina.ai/?sui=apikey). Authorization: Bearer. Required for search, DeepSearch, and embeddings; strongly recommended for Reader (anonymous Reader is a tight RPM pool). Never on INPUT.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Timeout (seconds)
Optional. A number. Stored name: timeout_seconds. HTTP timeout. Default 60 (Reader/DeepSearch are slow). Floor 1. DeepSearch can exceed 60s on hard questions, raise if needed.
Allowed values: a number.
Default: 60.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
