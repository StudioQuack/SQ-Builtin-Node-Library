BRAVE SEARCH

What this node is for

Operations: web_search, news_search, image_search, video_search, suggest, spellcheck, llm_context. Docs: https://api-dashboard.search.brave.com/documentation/quickstart.

How it works

Use it for Brave Search. Calls go to https://api.search.brave.com. The node sends the header X-Subscription-Token set to the api_key setting, with no scheme added in front. Store it as a secret. It is never logged. Pick an operation, then send the fields that operation needs. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

web_search
GET /res/v1/web/search. Requires q. Query fields: q, count, country, search_lang, freshness, and safesearch.

news_search
GET /res/v1/news/search. Requires q. Query fields: q, count, country, freshness, and safesearch.

image_search
GET /res/v1/images/search. Requires q. Query fields: q, count, and safesearch.

video_search
GET /res/v1/videos/search. Requires q. Query fields: q, count, and safesearch.

suggest
GET /res/v1/suggest/search. Requires q. Query fields: q, count, and country.

spellcheck
GET /res/v1/spellcheck/search. Requires q. Query fields: q and country.

llm_context
GET /res/v1/llm/context. Requires q. Query fields: q, count, country, search_lang, and freshness.

Input port: input

This port is required. Send one object. One Brave Search request. Set operation plus the fields that operation requires.

operation
Which official HTTP operation to run. EXACT values: web_search, news_search, image_search, video_search, suggest, spellcheck, llm_context. Default: first listed or instance operation.
Optional.
Default: first.
Allowed values: text.

count
Sent as path, query, or JSON body field count for the selected operation. Omit when unused. Do not put secrets here.
Optional.
Also sent on web_search, news_search, image_search, video_search, suggest, and llm_context.
Allowed values: text.

country
Sent as path, query, or JSON body field country for the selected operation. Omit when unused. Do not put secrets here.
Optional.
Also sent on web_search, news_search, suggest, spellcheck, and llm_context.
Allowed values: text.

freshness
Sent as path, query, or JSON body field freshness for the selected operation. Omit when unused. Do not put secrets here.
Optional.
Also sent on web_search, news_search, and llm_context.
Allowed values: text.

q
Sent as path, query, or JSON body field q for the selected operation. Omit when unused. Do not put secrets here.
Optional on the form. Required for web_search, news_search, image_search, video_search, suggest, spellcheck, and llm_context.
Allowed values: text.

safesearch
Sent as path, query, or JSON body field safesearch for the selected operation. Omit when unused. Do not put secrets here.
Optional.
Also sent on web_search, news_search, image_search, and video_search.
Allowed values: text.

search_lang
Sent as path, query, or JSON body field search_lang for the selected operation. Omit when unused. Do not put secrets here.
Optional.
Also sent on web_search and llm_context.
Allowed values: text.

Output port: output

You receive this object when the call succeeds. Success: {status:'ok', http_status, data}. Secrets never echoed.

status
Exact ok on HTTP 2xx.
Optional.
Allowed values: text.

http_status
Provider HTTP status code.
Optional.
Allowed values: a number.

data
Parsed JSON body (or raw text if not JSON). Never includes the API secret.
Optional.
Allowed values: an object.

Settings

Operation
Default operation when input.operation is omitted. EXACT: web_search, news_search, image_search, video_search, suggest, spellcheck, llm_context.
Required.
Default: web_search.
Allowed values: web_search, news_search, image_search, video_search, suggest, spellcheck, llm_context.

Api Key
Provider secret. this node auth type header. Bind a StudioQuack secret.
Required.
Allowed values: a secret value. It is never logged.

Timeout Seconds
Connect+read timeout seconds. Default 25. Keep under the daemon sandbox request budget.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later.
