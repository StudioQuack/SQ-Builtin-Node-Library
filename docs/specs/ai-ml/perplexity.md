PERPLEXITY

What this node is for
Official Perplexity Agent + Search APIs on the v2 agent model contract (INPUT llm_input
→ OUTPUT llm_output). operation selects chat (POST /v1/agent, grounded answer with
citations; successor to POST /v1/sonar which retires 2026-09-27) or search (POST
/search, ranked results[]).

How it works
Chat body field is Agent input (string or [{role,content}] items), not Sonar messages.
Auth is StudioQuack secret api_key sent as Bearer. Docs:
https://docs.perplexity.ai/docs/agent-api/quickstart. Terms:
https://www.perplexity.ai/hub/legal/perplexity-api-terms-of-service. Never log api_key.
The usual host is https://api.perplexity.ai. The api_key setting is sent in the
Authorization header as a bearer token. If timeout_seconds is empty, the call waits 300
seconds. Each operation does one call. The public Perplexity Agent API quickstart is the
chat operation. This node sends that call to POST /v1/agent and also has a search
operation. The key is a bearer token.

chat
Sends POST https://api.perplexity.ai/v1/agent. This call has no required input fields of
its own.

search
Sends POST https://api.perplexity.ai/search. This call needs query.

Input port: llm_input
This port is required. v2 LLM request so this node can sit on the AI Agent model
FUNCTION port. Shape: {input, messages?, tools?, stream?, model?, query?}. Chat requires
Agent input. Do not put api_key here.

messages
v2 AI Agent transcript. Agent API chat does not send this field, copy the same
{role,content} items (or a string prompt) onto input. Kept for port-schema stability.
This field is optional. The default is an empty object.
Allowed values: an object.

input
Required for operation=chat (POST /v1/agent). String prompt or list of {role, content}
items (type:message optional). Example: [{"role":"user","content":"What is quantum
computing?"}]. Copy v2 messages here. Do not put api_key here.
This field is optional.
Allowed values: an object.

query
Search string (or string[]) for operation=search. Required for search. Example: official
Perplexity API rate limits.
This field is optional.
Allowed values: any text.

file
Platform file ref-id if a later Agent path accepts documents. Never inline bytes.
This field is optional.
Allowed values: a file.

inputFiles
user-uploaded files and voice clips for the model
This field is optional.
Allowed values: a file.

kind
Part of inputFiles. File kind: image, document, audio, or video.
This field is optional.
Allowed values: image, document, audio, or video.

mime_type
Part of inputFiles. RFC 1521 media type, e.g. application/pdf, image/png
This field is optional.
Allowed values: any text.

source
Part of inputFiles. How the payload is carried: base64 or url.
This field is optional. The default is base64.
Allowed values: base64 or url.

data
Part of inputFiles. base64-encoded payload (when source=base64) or absolute URL (when
source=url)
This field is optional.
Allowed values: any text.

name
Part of inputFiles. Original filename, surfaced as the upload name
This field is optional.
Allowed values: any text.

instructions
Request-body parameter instructions for operation: chat.
This field is optional.
Allowed values: any text.

models
Request-body parameter models for operation: chat.
This field is optional.
Allowed values: any text.

max_output_tokens
Request-body parameter max_output_tokens for operation: chat.
This field is optional.
Allowed values: any text.

max_tokens
Request-body parameter max_tokens for operations: chat, search.
This field is optional.
Allowed values: any text.

max_steps
Request-body parameter max_steps for operation: chat.
This field is optional.
Allowed values: any text.

temperature
Request-body parameter temperature for operation: chat.
This field is optional.
Allowed values: any text.

top_p
Request-body parameter top_p for operation: chat.
This field is optional.
Allowed values: any text.

tools
Request-body parameter tools for operation: chat.
This field is optional.
Allowed values: a list.

skills
Request-body parameter skills for operation: chat.
This field is optional.
Allowed values: any text.

response_format
Request-body parameter response_format for operation: chat.
This field is optional.
Allowed values: any text.

reasoning
Request-body parameter reasoning for operation: chat.
This field is optional.
Allowed values: any text.

language_preference
Request-body parameter language_preference for operation: chat.
This field is optional.
Allowed values: any text.

previous_response_id
Request-body parameter previous_response_id for operation: chat.
This field is optional.
Allowed values: any text.

background
Request-body parameter background for operation: chat.
This field is optional.
Allowed values: any text.

max_results
Request-body parameter max_results for operation: search.
This field is optional.
Allowed values: a number.

search_context_size
Request-body parameter search_context_size for operation: search.
This field is optional.
Allowed values: a number.

max_tokens_per_page
Request-body parameter max_tokens_per_page for operation: search.
This field is optional.
Allowed values: a number.

country
Request-body parameter country for operation: search.
This field is optional.
Allowed values: any text.

search_language_filter
Request-body parameter search_language_filter for operation: search.
This field is optional.
Allowed values: any text.

search_domain_filter
Request-body parameter search_domain_filter for operation: search.
This field is optional.
Allowed values: any text.

search_recency_filter
Request-body parameter search_recency_filter for operation: search.
This field is optional.
Allowed values: any text.

search_after_date_filter
Request-body parameter search_after_date_filter for operation: search.
This field is optional.
Allowed values: any text.

search_before_date_filter
Request-body parameter search_before_date_filter for operation: search.
This field is optional.
Allowed values: any text.

Output port: llm_output
This port is required. v2 LLM response envelope. Chat is Agent API JSON (output_text /
output[] / citations). Search includes results[]. Errors raise a BPMN error for the
error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_status,
REQUEST_FAILED); secrets are redacted.

status
ok on HTTP 2xx. Absent on failure.
This field is optional.
Allowed values: any text.

data
Parsed Perplexity JSON (Agent response with output_text / citations, or Search
results[]).
This field is optional. The default is an empty object.
Allowed values: an object.

result
canonical assistant payload {role,content,tool_calls?,output_files?,…}
This field is optional. The default is an empty object.
Allowed values: an object.

outputFiles
files produced by the model, e.g. generated images/audio
This field is optional.
Allowed values: a file.

kind
Part of outputFiles. File kind: image, document, audio, or video.
This field is optional.
Allowed values: image, document, audio, or video.

mime_type
Part of outputFiles. RFC 1521 media type, e.g. application/pdf, image/png
This field is optional.
Allowed values: any text.

source
Part of outputFiles. How the payload is carried: base64 or url.
This field is optional. The default is base64.
Allowed values: base64 or url.

data
Part of outputFiles. base64-encoded payload (when source=base64) or absolute URL (when
source=url)
This field is optional.
Allowed values: any text.

name
Part of outputFiles. Original filename, surfaced as the upload name
This field is optional.
Allowed values: any text.

Settings

Operation
Official Perplexity verb. EXACT values: chat, search. Default chat = POST /v1/agent
(Sonar POST /v1/sonar retires 2026-09-27). search = POST /search (separate Search API,
not invented).
This setting is required. The default is chat.
Allowed values: chat or search.

API Key
Stored name: api_key. Perplexity API key. Sent as Authorization: Bearer. StudioQuack
secret binding only. Never logged. Empty → error 'api_key is required'.
This setting is required.
Allowed values: a secret value.

Model
Agent API model id in provider/model format when not using preset. Official example:
perplexity/sonar. Put on llm_input so this node sends it. Ignored for operation=search.
Docs: https://docs.perplexity.ai/docs/agent-api/models .
This setting is optional. The default is perplexity/sonar.
Allowed values: perplexity/sonar.

Timeout (seconds)
Stored name: timeout_seconds. HTTP timeout. Default 300. Floor 1. Deep research needs
the full budget.
This setting is optional. The default is 300.
Allowed values: a number.

Stream
Agent API SSE (stream:true). Engine collector format is responses-sse (OpenAI Responses
events: response.output_text.delta → answer; reasoning deltas → thinking). Default true
so llm_input is merged and live emitPartial fans Agent deltas. Set false for a
single-shot POST (then send fields on an input port, this node is llm_input-only).
EXACT: true, false.
This setting is optional. The default is true.
Allowed values: true or false.

When the call fails
When the call fails, read the output and the run error. A success includes status. The
vendor body is in data when the call succeeds. Check every required setting, every
required input field, the host, and the credential. A rate limit or an HTTP error from
the vendor stops the call. The error text should not contain the secret.
