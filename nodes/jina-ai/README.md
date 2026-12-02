JINA AI

What this node is for

This node reads a URL as text, searches the web, runs a deep research call, or embeds text with Jina. Reader and search use r.jina.ai and s.jina.ai. Embeddings use the Jina API host.

How it works

The access token in settings is sent as a Bearer authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port.

read
Sends POST https://r.jina.ai/. You must send url.

search
Sends POST https://s.jina.ai/. You must send q.

deep_research
Sends POST https://deepsearch.jina.ai/v1/chat/completions. You must send messages.

embed
Sends POST the address in settings/v1/embeddings. You must send input.

Input port: input

This port is required. Send one object. Per-operation fields. read requires url (http/https). search requires q. deep_research requires messages ([{role, content}] or user strings). embed requires embed_input (wire field input; string or string list). Agent tools: use embed_input or text, not top-level input (reserved). Example: {"url":"https://example.com/docs"}.

operation
Overrides config operation. EXACT: read or search or deep_research or embed.
Optional. Text.
Allowed values: read, search, deep_research, or embed.

url
URL to read for read (r.jina.ai). Example: https://example.com.
Optional. Text. Required when you run read.
Allowed values: Text this field accepts. Leave it empty to omit it.

q
Search query for search (s.jina.ai). Example: studioquack workflow.
Optional. Text. Required when you run search.
Allowed values: Text this field accepts. Leave it empty to omit it.

site
Restrict search to a site. Official site.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

gl
Search country code. Official gl. Example: us.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

hl
Search language. Official hl. Example: en.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

num
Search result count. Official num.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

messages
Chat messages [{role, content}] for deep_research. Official messages.
Optional. List. Required when you run deep_research.
Allowed values: A list. Leave it empty to omit it.

model
Model id for deep_research / embed. Example: jina-embeddings-v3.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

embed_input
Text or list of texts for embed (maps to API input). Tools: embed_input or text.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

text
Alias for embed_input on operation embed.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

task
embed task. Typical: retrieval.query or retrieval.passage or text-matching or classification.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

dimensions
The node sends it in the JSON body for embed. Leave it blank to omit it.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

embedding_type
embed embedding_type. Typical: float or base64 or binary.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

normalized
The node sends it in the JSON body for embed. Leave it blank to omit it.
Optional. Yes or no.
Allowed values: Yes or no.

late_chunking
The node sends it in the JSON body for embed. Leave it blank to omit it.
Optional. Yes or no.
Allowed values: Yes or no.

truncate
The node sends it in the JSON body for embed. Leave it blank to omit it.
Optional. Yes or no.
Allowed values: Yes or no.

reasoning_effort
deep_research reasoning_effort. Typical: low or medium or high.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

location
Search location bias. Official location.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

page
Search page. Official page.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

budget_tokens
The node sends it in the JSON body for deep_research. Leave it blank to omit it.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (JSON or markdown wrapped by the connector). Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

http_status
Upstream status code.
Present when the result includes it. Number.
Allowed values: A number.

data
Provider JSON (title/url/content, search results, chat completion, or embeddings data[]).
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Stored as operation. Default verb. EXACT: read or search or deep_research or embed.
Required. Choice. Default is read.
Allowed values: read, search, deep_research, or embed.

API key
Stored as api_key. Jina API key (https://jina.ai/?sui=apikey). Authorization: Bearer. Required for search, DeepSearch, and embeddings; strongly recommended for Reader (anonymous Reader is a tight RPM pool). Never on input. Never logged. Store this as a secret. Keep it off the input.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Timeout (seconds)
Stored as timeout_seconds. HTTP timeout. Default 60 (Reader/DeepSearch are slow). Floor 1. DeepSearch can exceed 60s on hard questions, raise if needed.
Optional. Number. Default is 60.
Allowed values: A number. Leave it empty to omit it.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
