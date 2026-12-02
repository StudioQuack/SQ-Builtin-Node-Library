WEB SEARCH / DATAFORSEO SERP CONTEXT

What this node is for

Run a Tavily-compatible web search (POST {baseUrl}/search) and return numbered
title/URL/snippet lines for downstream reading or a Web Browser fetch. Use this when you
have a search query and need public URLs; do not pass a known URL here. HTTP 429, 5xx,
timeout, and other failures raise a workflow error (retry hint stays in the message).
include_answer is accepted on the input schema but is unused, The node never sends it.
timeout_seconds IS read by The node (connect+request). api_key is required, is sent only
in the outbound JSON body, and is never logged or returned.

How it works

Send the input fields. Web Search / DataForSEO SERP Context returns the output fields
below. This node posts a Tavily-compatible search to the base URL you set, on the path
/search. include_answer is accepted on the input and is not sent. Use Web Browser when
you already have a URL.

Input port: input

Send one object on this port. Do not put secrets on this port. Required field: query
(non-empty string). Optional: max_results (positive integer; overrides configuration
maxResultsDefault). Optional: include_answer (boolean; accepted by the schema, ignored
by The node, not sent to the API). The daemon wraps this object; the node reads those
three shortCodes only.

query

Search query sent as Tavily JSON field query on POST {baseUrl}/search. the only required
per-call input; this is what the provider ranks. REQUIRED. Empty, missing, or
whitespace-only raises INVALID_INPUT 'Query is missing' (no HTTP call). Accepted values:
any non-empty Unicode string (keywords, a question, or an operator string the provider
understands). Not a URL fetch, use Web Browser for a known URL. Do not put the Tavily
api_key here.
Allowed values: text.

max_results

Per-call cap on how many organic hits to format into output.result. bound payload size
and override the instance default for this invoke only. Optional. Accepted values:
positive integers (1, 2, 3, …). JSON numbers and numeric strings are parsed;
empty/missing/non-numeric uses configuration maxResultsDefault (default 5). Parsed
values = 0 also fall back to maxResultsDefault (The node does this; the schema value 0
means 'use default', not 'return zero hits'). The node then slices results to this many
items. Examples: 3 (short list), 5 (default), 10 (broader recall). Keep small, each hit
is '{n}. {title} - {url}\n{snippet}'. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

include_answer

Whether a Tavily-compatible API should return a generated answer/summary in addition to
organic hits, when the provider supports include_answer. reserved schema field for a
future provider flag. Accepted values: true or false (JSON boolean or boolean-like).
Default: false. Example: false. ACCEPTED BUT UNUSED: The node does not read this field
and does not send include_answer in the POST body. On success output.result is numbered
title/url/snippet lines or the literal 'No results found.'. Leave false unless a future
revision honors it. Optional.
Allowed values: true and false.
Default: false.

Output port: output

The node returns one object on this port. Single OUTPUT port. Success is {"output":
{"result": }}, numbered title/url/snippet lines or 'No results found.'. result never
contains api_key. Errors raise a workflow error for the error boundary event
(INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets
are redacted.

result

Search outcome on success: numbered lines '{n}. {title or url} - {url}\n{snippet}'
joined by a blank line, or the literal 'No results found.' when the provider returned no
organic hits. Example success: '1. Example Domain - https://example.com\nExample
snippet'. The api_key is never present (redacted from exception/body snippets if a
provider echoed it). Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Tavily API Key

Tavily-compatible provider secret. authenticates POST {baseUrl}/search; the node puts it
only in the outbound JSON field api_key (not in headers, logs, or output.result).
REQUIRED. Accepted values: the provider secret string (Tavily tvly-… key, or a
compatible proxy key). Empty/missing/whitespace-only raises INVALID_INPUT 'Missing
Tavily API Key. Provide it in node parameters (apiKey).' and does not call the network.
Bind a StudioQuack secret; do not commit a literal. Example format:
'tvly-xxxxxxxxxxxxxxxxxxxxxxxx'. NEVER log, NEVER echo, NEVER return this value,
exception/body snippets that contain it are redacted to ''. Store this as a credential.
Do not send it on the input.
Allowed values: a secret.

Base URL

Search API origin. the node POSTs to {baseUrl}/search after stripping trailing slashes.
Optional. Accepted values: absolute http or https origin URLs (scheme MUST be 'http' or
'https'; ftp, file, data, javascript, and schemeless strings raise INVALID_INPUT
'baseUrl must be http or https'). Default when empty/missing: 'https://api.tavily.com'.
Trailing '/' characters are stripped (so 'https://api.tavily.com/' equals the default).
Must be reachable from the sandbox. Example (Tavily): 'https://api.tavily.com'. Example
(self-hosted compatible proxy): 'https://search-proxy.example.com'. Do not append
/search yourself, the node adds it. Optional.
Allowed values: http and https.
Default: https://api.tavily.com.

Default Max Results

Instance default for how many organic hits to format when input.max_results is omitted,
empty, non-numeric, or 0. Keep small, each result is title + url + snippet text and the
HTTP body is capped at ~1_000_000 bytes. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 5.

Timeout Seconds

Connect + request timeout in seconds for POST {baseUrl}/search. bound how long this node
waits on the provider (DoS/cost control). Accepted values: positive integers. Default:
25. 0, negative, empty, or non-numeric fall back to 25. The HTTP client also floors at 1
second. Example: 25. Example for a slow proxy: 40. Keep this at or below the daemon
sandbox request budget (sqs.sandbox.oci.requestTimeoutMs, default 300000 ms / 300 s) or
the daemon fails the node first. On expiry the node raises REQUEST_FAILED whose message
mentions 'timed out' and a 30s retry hint. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Single OUTPUT port.
Success is {"output": {"result": }}, numbered title/url/snippet lines or 'No results
found.'. result never contains api_key. Errors raise a workflow error for the error
boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code,
REQUEST_FAILED); secrets are redacted.
