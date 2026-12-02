BRAVE SEARCH

What this node is for

This node is for Brave Search. Brave Search.
Operations: web_search, news_search, image_search, video_search, suggest, spellcheck, llm_context.
Docs: https://api-dashboard.search.brave.com/documentation/quickstart.
Brave Search API terms in the dashboard.
Header X-Subscription-Token.
Independent index.
Brave's web search reference also accepts POST. This node sends GET, which is the method in the node definition. It does not send offset, ui language, or a spellcheck flag, even though Brave documents those.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting api_key is sent on the X-Subscription-Token header.
The base address is https://api.search.brave.com.

Operations

web_search
GET https://api.search.brave.com/res/v1/web/search
Required fields: q.
Query fields: q, count, country, search_lang, freshness, safesearch.

news_search
GET https://api.search.brave.com/res/v1/news/search
Required fields: q.
Query fields: q, count, country, freshness, safesearch.

image_search
GET https://api.search.brave.com/res/v1/images/search
Required fields: q.
Query fields: q, count, safesearch.

video_search
GET https://api.search.brave.com/res/v1/videos/search
Required fields: q.
Query fields: q, count, safesearch.

suggest
GET https://api.search.brave.com/res/v1/suggest/search
Required fields: q.
Query fields: q, count, country.

spellcheck
GET https://api.search.brave.com/res/v1/spellcheck/search
Required fields: q.
Query fields: q, country.

llm_context
GET https://api.search.brave.com/res/v1/llm/context
Required fields: q.
Query fields: q, count, country, search_lang, freshness.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
One Brave Search request.
Set operation plus the fields that operation requires.

operation
Optional. Text. Which official HTTP operation to run. Default: first listed or instance operation. Example: 'web_search'.
Allowed values:
web_search
news_search
image_search
video_search
suggest
spellcheck
llm_context
Leave this blank to use the Operation setting.

count
Optional. Text. How many results to ask for. On web search Brave allows a whole number from 1 to 20, and its own default is 20. This node also sends count on news, image, video, suggest, and llm context. It does not fill in that default for you.
Allowed values: A whole number. For web search, from 1 to 20.
Also sent on web_search as query, news_search as query, image_search as query, video_search as query, suggest as query, llm_context as query.

country
Optional. Text. The country the results should come from. Brave documents two letter codes such as US, GB, DE, FR, JP, and BR, and also ALL. Its own default is US. This node sends only the value you set.
Allowed values: A two letter country code, or ALL.
Also sent on web_search as query, news_search as query, suggest as query, spellcheck as query, llm_context as query.

freshness
Optional. Text. How new the pages should be. Brave uses pd for the past day, pw for the past week, pm for the past month, and py for the past year. A custom range is a start date and an end date joined by the word to, with no spaces, such as 2022-04-01to2022-07-30.
Allowed values: pd, pw, pm, py, or a start date and end date joined by the word to.
Also sent on web_search as query, news_search as query, llm_context as query.

q
Optional. Text. The search query. Brave rejects an empty query. On web search a query can be up to 600 characters and 75 words.
Allowed values: Any non-empty text.
Required when the operation is web_search, news_search, image_search, video_search, suggest, spellcheck, or llm_context.

safesearch
Optional. Text. How strictly adult content is filtered. Brave uses off, moderate, or strict. Its own default is moderate. This node does not apply that default unless you set it.
Allowed values: off, moderate, or strict.
Also sent on web_search as query, news_search as query, image_search as query, video_search as query.

search_lang
Optional. Text. The language of the results. Brave documents codes such as en, en-gb, fr, de, es, and ja. Its own default on web search is en. This node sends only the value you set.
Allowed values: A language code.
Also sent on web_search as query, llm_context as query.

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
Required. A choice. Default operation when input.operation is omitted. EXACT: web_search, news_search, image_search, video_search, suggest, spellcheck, llm_context.
Allowed values:
web_search
news_search
image_search
video_search
suggest
spellcheck
llm_context
Default: web_search.

Api Key
Required. Secret text. Provider secret. Bind a StudioQuack secret. Never log, never put on INPUT.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Timeout Seconds
Optional. A number. Connect+read timeout seconds. Default 25. Keep under the daemon sandbox request budget.
Allowed values: a number.
Default: 25.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
