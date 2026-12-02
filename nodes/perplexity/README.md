Perplexity

What this node is for

Official Perplexity Agent + Search APIs on the v2 agent model contract (INPUT llm_input to OUTPUT llm_output). operation selects chat (POST /v1/agent, grounded answer with citations; successor to POST /v1/sonar which retires 2026-09-27) or search (POST /search, ranked results[]). Chat body field is Agent input (string or [{role,content}] items), not Sonar messages.

How it works

The node calls https://api.perplexity.ai. The credential is sent as a bearer token and stays on the node. Do not put it on the input. The default wait is 300 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. chat sends POST /v1/agent. Body fields: input, messages, instructions, model, models, max_output_tokens, max_tokens, max_steps, temperature, top_p, stream, tools, skills, response_format, reasoning, language_preference, previous_response_id, background. search sends POST /search. Required fields: query. Body fields: query, max_results, search_context_size, max_tokens, max_tokens_per_page, country, search_language_filter, search_domain_filter, search_recency_filter, search_after_date_filter, search_before_date_filter.

Input port: llm_input

This port is required. v2 LLM request so this node can sit on the AI Agent model FUNCTION port. Shape: {input, messages?, tools?, stream?, model?, query?}. Chat requires Agent input. Do not put api_key here.

messages

v2 AI Agent transcript. Agent API chat does not send this field, copy the same {role,content} items (or a string prompt) onto input. Kept for port-schema stability.
Object. Optional. Used by chat.

input

Required for operation=chat (POST /v1/agent). String prompt or list of {role, content} items (type:message optional). Example: [{"role":"user","content":"What is quantum computing?"}]. Copy v2 messages here. Do not put api_key here.
Object. Optional. Used by chat.

query

Search string (or string[]) for operation=search. Required for search. Example: official Perplexity API rate limits.
Text. Optional. Required for search.

file

Platform file ref-id if a later Agent path accepts documents. Never inline bytes.
File. Optional.

inputFiles

user-uploaded files and voice clips for the model
File. Optional.

kind

File kind: image, document, audio, or video.
Choice. Optional. Allowed values: image, document, audio, video.

mime_type

RFC 1521 media type, e.g. application/pdf, image/png
Text. Optional.

source

How the payload is carried: base64 or url.
Choice. Optional. Default: base64. Allowed values: base64, url.

data

base64-encoded payload (when source=base64) or absolute URL (when source=url)
Text. Optional.

name

Original filename, surfaced as the upload name
Text. Optional.

instructions

Request-body parameter instructions for operation: chat.
Text. Optional. Used by chat.

models

Request-body parameter models for operation: chat.
Text. Optional. Used by chat.

max_output_tokens

Request-body parameter max_output_tokens for operation: chat.
Text. Optional. Used by chat.

max_tokens

Request-body parameter max_tokens for operations: chat, search.
Text. Optional. Used by chat, search.

max_steps

Request-body parameter max_steps for operation: chat.
Text. Optional. Used by chat.

temperature

Request-body parameter temperature for operation: chat.
Text. Optional. Used by chat.

top_p

Request-body parameter top_p for operation: chat.
Text. Optional. Used by chat.

tools

Request-body parameter tools for operation: chat.
List. Optional. Used by chat.

skills

Request-body parameter skills for operation: chat.
Text. Optional. Used by chat.

response_format

Request-body parameter response_format for operation: chat.
Text. Optional. Used by chat.

reasoning

Request-body parameter reasoning for operation: chat.
Text. Optional. Used by chat.

language_preference

Request-body parameter language_preference for operation: chat.
Text. Optional. Used by chat.

previous_response_id

Request-body parameter previous_response_id for operation: chat.
Text. Optional. Used by chat.

background

Request-body parameter background for operation: chat.
Text. Optional. Used by chat.

max_results

Request-body parameter max_results for operation: search.
Number. Optional. Used by search.

search_context_size

Request-body parameter search_context_size for operation: search.
Number. Optional. Used by search.

max_tokens_per_page

Request-body parameter max_tokens_per_page for operation: search.
Number. Optional. Used by search.

country

Request-body parameter country for operation: search.
Text. Optional. Used by search.

search_language_filter

Request-body parameter search_language_filter for operation: search.
Text. Optional. Used by search.

search_domain_filter

Request-body parameter search_domain_filter for operation: search.
Text. Optional. Used by search.

search_recency_filter

Request-body parameter search_recency_filter for operation: search.
Text. Optional. Used by search.

search_after_date_filter

Request-body parameter search_after_date_filter for operation: search.
Text. Optional. Used by search.

search_before_date_filter

Request-body parameter search_before_date_filter for operation: search.
Text. Optional. Used by search.

Output port: llm_output

This port is required. v2 LLM response envelope. Chat is Agent API JSON (output_text / output[] / citations). Search includes results[]. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted.

status

ok on HTTP 2xx. Absent on failure.
Text. Optional.

data

Parsed Perplexity JSON (Agent response with output_text / citations, or Search results[]).
Object. Optional.

result

canonical assistant payload {role,content,tool_calls?,output_files?,…}
Object. Optional.

outputFiles

files produced by the model, e.g. generated images/audio
File. Optional.

kind

File kind: image, document, audio, or video.
Choice. Optional. Allowed values: image, document, audio, video.

mime_type

RFC 1521 media type, e.g. application/pdf, image/png
Text. Optional.

source

How the payload is carried: base64 or url.
Choice. Optional. Default: base64. Allowed values: base64, url.

data

base64-encoded payload (when source=base64) or absolute URL (when source=url)
Text. Optional.

name

Original filename, surfaced as the upload name
Text. Optional.

Settings

Operation

Official Perplexity verb. EXACT values: chat, search. Default chat = POST /v1/agent (Sonar POST /v1/sonar retires 2026-09-27). search = POST /search (separate Search API, not invented).
Stored as operation. Required. Choice. Default: chat. Allowed values: chat, search.

API Key

Perplexity API key. Sent as Authorization: Bearer. StudioQuack secret binding only. Never logged. Empty to error 'api_key is required'.
Stored as api_key. Required. Secret.

Model

Agent API model id in provider/model format when not using preset. Official example: perplexity/sonar. Put on llm_input so this node sends it. Ignored for operation=search. Docs: https://docs.perplexity.ai/docs/agent-api/models .
Stored as model. Optional. Text. Default: perplexity/sonar. Allowed values: perplexity/sonar.

Timeout (seconds)

HTTP timeout. Default 300. Floor 1. Deep research needs the full budget.
Stored as timeout_seconds. Optional. Number. Default: 300.

Stream

Agent API SSE (stream:true). Engine collector format is responses-sse (OpenAI Responses events: response.output_text.delta to answer; reasoning deltas to thinking). Default true so llm_input is merged and live emitPartial fans Agent deltas. Set false for a single-shot POST (then send fields on an input port, this node is llm_input-only). EXACT: true, false.
Stored as stream. Optional. Choice. Default: true. Allowed values: true, false.

When the call fails

v2 LLM response envelope. Chat is Agent API JSON (output_text / output[] / citations). Search includes results[]. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
