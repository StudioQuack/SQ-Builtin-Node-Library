PERPLEXITY SONAR

What this node is for

This node is for Perplexity Sonar. Perplexity Sonar.
Operations: search (POST /search), agent (POST /v1/agent).
Docs: https://docs.perplexity.ai/docs/agent-api/quickstart.
Perplexity API terms.
Search is current.
Agent API is the successor to Sonar Chat Completions (POST /v1/sonar retires 2026-09-27).

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting api_key is sent on the Authorization header as Bearer, then the token.
The base address is https://api.perplexity.ai.

Operations

search
POST https://api.perplexity.ai/search
Required fields: query.
Body fields: query, max_results, search_recency_filter, search_domain_filter, search_language_filter, search_after_date_filter, search_before_date_filter, country, max_tokens, max_tokens_per_page.

agent
POST https://api.perplexity.ai/v1/agent
Required fields: input.
Body fields: input, instructions, preset, model, models, tools, skills, max_output_tokens, max_steps, temperature, top_p, stream, response_format, reasoning, language_preference, previous_response_id, background.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
One Perplexity Sonar request.
Set operation plus the fields that operation requires.

operation
Optional. Text. Which official HTTP operation to run. Default: first listed or instance operation. Example: 'search'.
Allowed values: search or agent.
Leave this blank to use the Operation setting.

input
Optional. Text. Agent API input (https://docs.perplexity.ai/api-reference/agent-post). String prompt or list of {role, content} items. Required for operation=agent.
Allowed values: text. Leave it empty to omit it.
Required when the operation is agent.

instructions
Optional. Text. Agent API instructions (system guidance). Omit when unused. Do not put secrets here.
Allowed values: text. Leave it empty to omit it.
Also sent on agent as body.

max_results
Optional. Text. Sent as path, query, or JSON body field max_results for the selected operation. Omit when unused. Do not put secrets here.
Allowed values: text. Leave it empty to omit it.
Also sent on search as body.

model
Optional. Text. Agent API model id in provider/model format (https://docs.perplexity.ai/docs/agent-api/models). Example: perplexity/sonar. Prefer preset for new work.
Allowed values: text. Leave it empty to omit it.
Also sent on agent as body.

preset
Optional. Text. Agent API preset (https://docs.perplexity.ai/docs/agent-api/presets). Preferred over a Sonar model id for operation=agent. Omit when unused.
Allowed values: fast, low, medium, high, or xhigh.
Also sent on agent as body.

query
Optional. Text. Sent as path, query, or JSON body field query for the selected operation. Omit when unused. Do not put secrets here.
Allowed values: text. Leave it empty to omit it.
Required when the operation is search.

search_recency_filter
Optional. Text. Search API recency filter (https://docs.perplexity.ai/api-reference/search-post). Omit when unused. Do not put secrets here.
Allowed values: hour, day, week, month, or year.
Also sent on search as body.

tools
Optional. Text. Sent as path, query, or JSON body field tools for the selected operation. Omit when unused. Do not put secrets here.
Allowed values: text. Leave it empty to omit it.
Also sent on agent as body.

search_domain_filter
Optional. Text. Request-body parameter search_domain_filter for operation: search.
Allowed values: text. Leave it empty to omit it.
Also sent on search as body.

search_language_filter
Optional. Text. Request-body parameter search_language_filter for operation: search.
Allowed values: text. Leave it empty to omit it.
Also sent on search as body.

search_after_date_filter
Optional. Text. Request-body parameter search_after_date_filter for operation: search.
Allowed values: text. Leave it empty to omit it.
Also sent on search as body.

search_before_date_filter
Optional. Text. Request-body parameter search_before_date_filter for operation: search.
Allowed values: text. Leave it empty to omit it.
Also sent on search as body.

country
Optional. Text. Request-body parameter country for operation: search.
Allowed values: text. Leave it empty to omit it.
Also sent on search as body.

max_tokens
Optional. Text. Request-body parameter max_tokens for operation: search.
Allowed values: text. Leave it empty to omit it.
Also sent on search as body.

max_tokens_per_page
Optional. A number. Request-body parameter max_tokens_per_page for operation: search.
Allowed values: a number. Leave it empty when you are not setting it.
Also sent on search as body.

models
Optional. Text. Request-body parameter models for operation: agent.
Allowed values: text. Leave it empty to omit it.
Also sent on agent as body.

skills
Optional. Text. Request-body parameter skills for operation: agent.
Allowed values: text. Leave it empty to omit it.
Also sent on agent as body.

max_output_tokens
Optional. Text. Request-body parameter max_output_tokens for operation: agent.
Allowed values: text. Leave it empty to omit it.
Also sent on agent as body.

max_steps
Optional. Text. Request-body parameter max_steps for operation: agent.
Allowed values: text. Leave it empty to omit it.
Also sent on agent as body.

temperature
Optional. Text. Request-body parameter temperature for operation: agent.
Allowed values: text. Leave it empty to omit it.
Also sent on agent as body.

top_p
Optional. Text. Request-body parameter top_p for operation: agent.
Allowed values: text. Leave it empty to omit it.
Also sent on agent as body.

response_format
Optional. Text. Request-body parameter response_format for operation: agent.
Allowed values: text. Leave it empty to omit it.
Also sent on agent as body.

reasoning
Optional. Text. Request-body parameter reasoning for operation: agent.
Allowed values: text. Leave it empty to omit it.
Also sent on agent as body.

language_preference
Optional. Text. Request-body parameter language_preference for operation: agent.
Allowed values: text. Leave it empty to omit it.
Also sent on agent as body.

previous_response_id
Optional. Text. Request-body parameter previous_response_id for operation: agent.
Allowed values: text. Leave it empty to omit it.
Also sent on agent as body.

background
Optional. Text. Request-body parameter background for operation: agent.
Allowed values: text. Leave it empty to omit it.
Also sent on agent as body.

Output port: output

This port is required. You receive one object when the call succeeds.
Success: {status:'ok', http_status, data}.
Secrets never echoed.

status
Returned when the call succeeds. Text. The node passes this value through.
Allowed values: ok on HTTP 2xx.

http_status
Returned when the call succeeds. A number. Provider HTTP status code.
Allowed values: a number.

data
Returned when the call succeeds. An object. Parsed JSON body (or raw text if not JSON). Never includes the API secret.
Allowed values: an object.

Settings

Operation
Required. A choice. Default operation when input.operation is omitted.
Allowed values: search or agent.
Default: search.

Model
Optional. A choice. Agent API model id for body field model (https://docs.perplexity.ai/docs/agent-api/models). Example: perplexity/sonar. Prefer preset. Sonar Chat Completions POST /v1/sonar retires 2026-09-27 and is not called by this node.
Allowed values: perplexity/sonar.
Default: perplexity/sonar.

Preset
Optional. A choice. Agent API preset (https://docs.perplexity.ai/docs/agent-api/presets). Empty → omitted. Sonar mapping: sonar→fast, sonar-pro→low, sonar-reasoning-pro→medium, sonar-deep-research→high.
Allowed values: fast, low, medium, high, or xhigh.
Default: low.

Api Key
Required. Secret text. Provider secret. Bind a StudioQuack secret. Never log, never put on INPUT.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Timeout Seconds
Optional. A number. Connect+read timeout seconds. Default 60. Keep under the daemon sandbox request budget.
Allowed values: a number.
Default: 60.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
