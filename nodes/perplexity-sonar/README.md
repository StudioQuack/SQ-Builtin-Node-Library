Perplexity Sonar

What this node is for

Operations: search (POST /search), agent (POST /v1/agent). Docs: https://docs.perplexity.ai/docs/agent-api/quickstart. Perplexity API terms.

How it works

The node calls https://api.perplexity.ai. The credential is sent as a bearer token and stays on the node. Do not put it on the input. The default wait is 60 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. search sends POST /search. Required fields: query. Body fields: query, max_results, search_recency_filter, search_domain_filter, search_language_filter, search_after_date_filter, search_before_date_filter, country, max_tokens, max_tokens_per_page. agent sends POST /v1/agent. Required fields: input. Body fields: input, instructions, preset, model, models, tools, skills, max_output_tokens, max_steps, temperature, top_p, stream, response_format, reasoning, language_preference, previous_response_id, background.

Input port: input

This port is required. One Perplexity Sonar request. Set operation plus the fields that operation requires. Delivered as the input. Do not put secrets on this port. Example: {"operation":"search"}.

operation

Which official HTTP operation to run. EXACT values: search, agent. Default: first listed or instance operation. Example: 'search'.
Text. Optional.

input

Agent API input (https://docs.perplexity.ai/api-reference/agent-post). String prompt or list of {role, content} items. Required for operation=agent. Omit when unused. Do not put secrets here.
Text. Optional. Required for agent.

instructions

Agent API instructions (system guidance). Omit when unused. Do not put secrets here.
Text. Optional. Used by agent.

max_results

Sent as path, query, or JSON body field max_results for the selected operation. Omit when unused. Do not put secrets here.
Text. Optional. Used by search.

model

Agent API model id in provider/model format (https://docs.perplexity.ai/docs/agent-api/models). Example: perplexity/sonar. Prefer preset for new work. Sonar-era ids (sonar, sonar-pro, sonar-reasoning-pro, sonar-deep-research) are not Agent model ids, map them to presets fast/low/medium/high. Omit when unused. Do not put secrets here.
Text. Optional. Used by agent.

preset

Agent API preset (https://docs.perplexity.ai/docs/agent-api/presets). EXACT: fast, low, medium, high, xhigh. Preferred over a Sonar model id for operation=agent. Omit when unused. Do not put secrets here.
Text. Optional. Used by agent.

query

Sent as path, query, or JSON body field query for the selected operation. Omit when unused. Do not put secrets here.
Text. Optional. Required for search.

search_recency_filter

Search API recency filter (https://docs.perplexity.ai/api-reference/search-post). EXACT: hour, day, week, month, year. Omit when unused. Do not put secrets here.
Text. Optional. Used by search.

tools

Sent as path, query, or JSON body field tools for the selected operation. Omit when unused. Do not put secrets here.
Text. Optional. Used by agent.

search_domain_filter

Request-body parameter search_domain_filter for operation: search.
Text. Optional. Used by search.

search_language_filter

Request-body parameter search_language_filter for operation: search.
Text. Optional. Used by search.

search_after_date_filter

Request-body parameter search_after_date_filter for operation: search.
Text. Optional. Used by search.

search_before_date_filter

Request-body parameter search_before_date_filter for operation: search.
Text. Optional. Used by search.

country

Request-body parameter country for operation: search.
Text. Optional. Used by search.

max_tokens

Request-body parameter max_tokens for operation: search.
Text. Optional. Used by search.

max_tokens_per_page

Request-body parameter max_tokens_per_page for operation: search.
Number. Optional. Used by search.

models

Request-body parameter models for operation: agent.
Text. Optional. Used by agent.

skills

Request-body parameter skills for operation: agent.
Text. Optional. Used by agent.

max_output_tokens

Request-body parameter max_output_tokens for operation: agent.
Text. Optional. Used by agent.

max_steps

Request-body parameter max_steps for operation: agent.
Text. Optional. Used by agent.

temperature

Request-body parameter temperature for operation: agent.
Text. Optional. Used by agent.

top_p

Request-body parameter top_p for operation: agent.
Text. Optional. Used by agent.

response_format

Request-body parameter response_format for operation: agent.
Text. Optional. Used by agent.

reasoning

Request-body parameter reasoning for operation: agent.
Text. Optional. Used by agent.

language_preference

Request-body parameter language_preference for operation: agent.
Text. Optional. Used by agent.

previous_response_id

Request-body parameter previous_response_id for operation: agent.
Text. Optional. Used by agent.

background

Request-body parameter background for operation: agent.
Text. Optional. Used by agent.

Output port: output

This port is required. Success: {status:'ok', http_status, data}. Secrets never echoed. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted.

status

Exact ok on HTTP 2xx.
Text. Optional.

http_status

Provider HTTP status code.
Number. Optional. Default: 0.

data

Parsed JSON body (or raw text if not JSON). Never includes the API secret.
Object. Optional.

Settings

Operation

Default operation when input.operation is omitted. EXACT: search, agent.
Stored as operation. Required. Choice. Default: search. Allowed values: search, agent.

Model

Agent API model id for body field model (https://docs.perplexity.ai/docs/agent-api/models). Example: perplexity/sonar. this node sends this only when present on INPUT. Prefer preset. Sonar Chat Completions POST /v1/sonar retires 2026-09-27 and is not called by this node.
Stored as model. Optional. Choice. Default: perplexity/sonar. Allowed values: perplexity/sonar.

Preset

Agent API preset (https://docs.perplexity.ai/docs/agent-api/presets). EXACT: fast, low, medium, high, xhigh. this node sends this only when present on INPUT. Empty to omitted. Sonar mapping: sonar to fast, sonar-pro to low, sonar-reasoning-pro to medium, sonar-deep-research to high.
Stored as preset. Optional. Choice. Default: low. Allowed values: fast, low, medium, high, xhigh.

Api Key

Provider secret. this node auth type bearer. Bind a StudioQuack secret. Never log, never put on INPUT.
Stored as api_key. Required. Secret.

Timeout Seconds

Connect+read timeout seconds. Default 60. Keep under the daemon sandbox request budget.
Stored as timeout_seconds. Optional. Number. Default: 60.

When the call fails

Success: {status:'ok', http_status, data}. Secrets never echoed. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
