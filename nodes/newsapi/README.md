NewsAPI Search

What this node is for
This node searches news articles on NewsAPI.org. Use everything for a full-text search across a large set of sources. Use top-headlines for breaking headlines by country, category, or source.

How it works
The node sends a GET to the base address, by default https://newsapi.org/v2, then /everything or /top-headlines. The API key is sent only as the header X-Api-Key. NewsAPI also allows the key as a query parameter. This node never does that, and it never puts the key on the output. The User-Agent is StudioQuack/1.0.

Send one search on the input. At runtime the call is accepted when at least one of query, a field named q, a field named q_in_title, sources, or domains is present. query itself is optional. q and q_in_title are names the handler reads. They are not separate fields on this port. q is used only when query is blank. q_in_title applies only to everything.

Any endpoint value other than the exact word top-headlines is treated as everything.

On everything, the node can send from, to, domains, and sort_by. On top-headlines it can send category and country. sources can be sent on both. NewsAPI rejects sources together with country or category on top-headlines.

NewsAPI also has searchIn and excludeDomains. This node does not send them. NewsAPI's default sort for everything is publishedAt, its default page size is 100, and its default language is every language. This node uses relevancy, a page size of 20, and language en unless you change them. NewsAPI lists a language code ud. This node does not.

A free Developer key is for development and testing, not production. That plan is about 100 requests a day, articles delayed by about 24 hours, about one month of archive, and content cut to about 200 characters. NewsAPI asks you to attribute the source. The keyword q is limited to 500 characters.

On success the output is status, total_results, articles_returned, and articles. Each article has title, description, url, source, author, published_at, and content. source is the publisher name. published_at is the publish time. content is the article text NewsAPI returned, often truncated.

Input port: input
This port is required. Send one object. Do not put the API key here. A list with one object is unwrapped.

query
Keywords sent to NewsAPI as q. Text. Optional by itself. Supports AND, OR, NOT, quoted phrases, a plus before a word that must appear, and a minus before a word that must not appear. Example: a quoted phrase combined with OR. If this is blank, the handler reads a field named q instead. If query, q, q_in_title, sources, and domains are all blank, the call fails. An empty string is not sent.

endpoint
Which NewsAPI path to call. Text. Optional.
Allowed values: everything, top-headlines. The match is case sensitive.
Default when blank: everything.
Any other text is treated as everything. from, to, domains, and sort_by are used only for everything. category and country are used only for top-headlines.

from
Oldest article to include. Text. Optional. Used only for everything. An ISO date or date and time, such as YYYY-MM-DD or YYYY-MM-DDTHH:MM:SS. A free plan usually allows about one month of history.

to
Newest article to include. Text. Optional. Used only for everything. Same date formats as from. If to is before from, NewsAPI rejects the call.

sources
Comma-separated source ids. Text. Optional. Example: techcrunch,the-verge,wired. Sent on both endpoints when it is not blank. At most 20 sources. Use NewsAPI source ids, not publisher display names. On top-headlines, do not combine this with country or category.

domains
Comma-separated publisher hosts. Text. Optional. Used only for everything. Example: techcrunch.com,wired.com. Host only, with no http:// prefix. A domains-only search is valid.

language
Article language, as a two-letter code. Text. Optional. When this is blank, Default Language is used, which itself defaults to en. On everything the language is always sent. On top-headlines it is sent only when it is not blank after that default.
Allowed values: ar, de, en, es, fr, he, it, nl, no, pt, ru, sv, zh.
This is the language of the article. Use country for the headline edition.

sort_by
Sort order for everything, sent as sortBy. Text. Optional. Ignored for top-headlines. When blank, Default Sort By is used.
Allowed values: relevancy, publishedAt, popularity.
relevancy puts the best match first. publishedAt puts the newest first. popularity puts the most shared first.
Default from the setting: relevancy. NewsAPI's own default is publishedAt. This node uses relevancy.

page_size
How many articles to return, sent as pageSize. Number. Optional. When it is omitted or not a positive number, Default Page Size is used.
Default from the setting: 20.
NewsAPI allows at most 100. A larger number is still sent and NewsAPI usually answers with HTTP 400. Applies to both endpoints.

page
The page to read, starting at 1. Number. Optional.
Default when omitted or not positive: 1.
Applies to both endpoints. There is no cursor. A page past the end of the results is rejected by NewsAPI.

category
Headline category. Text. Optional. Used only for top-headlines.
Allowed values: business, entertainment, general, health, science, sports, technology.
Do not combine this with sources.

country
Headline edition, as a two-letter country code in lowercase. Text. Optional. Used only for top-headlines. Examples: us, gb, de. Do not combine this with sources. This is not the article language.

Output port: output
You receive this object when the search succeeds. On failure the node raises an error instead. status is not set to the word error.

status
Text. Required on success. Always the word ok. Absent when the call fails.

total_results
Number. How many matches NewsAPI estimates, not how many are on this page. Present on success. Example: 1280. It may be larger than articles_returned.

articles_returned
Number. How many articles are in this page's list. Present on success.

articles
List. One object per article on this page. Present on success. Each object has title, description, url, source, author, published_at, and content, all text. A missing value becomes an empty string. The list is empty when there are no hits. On a free plan, content is often cut short.

status_code
Number. Present only when NewsAPI returns 401 or 429. Absent on success and on other errors. Do not treat a missing status_code as success. A failure raises an error.

Settings

API Key
Required. Stored as api_key. Your NewsAPI.org key, sent only as the header X-Api-Key. Store it as a secret. A blank key fails before any call is made. A free Developer key is for development and testing: about 100 requests a day, a delay of about 24 hours, and about one month of archive.

Base URL
Optional. Stored as base_url. The NewsAPI origin, including /v2. A trailing slash is removed before /everything or /top-headlines is added.
Default: https://newsapi.org/v2.
Change this only for a proxy or an enterprise address that speaks the same API. Do not put the key in the address. A blank value uses the default.

Default Language
Optional. Stored as default_language. The language used when the input leaves language blank.
Default: en.
Allowed values: ar, de, en, es, fr, he, it, nl, no, pt, ru, sv, zh.
A blank setting also uses en.

Default Page Size
Optional. Stored as default_page_size. The page size used when the input leaves page_size blank or not positive.
Default: 20.
Allowed values: a number from 1 to 100. NewsAPI's maximum is 100. A larger number is forwarded and typically comes back as HTTP 400.

Default Sort By
Optional. Stored as default_sort_by. The everything sort used when the input leaves sort_by blank. Ignored for top-headlines.
Default: relevancy.
Allowed values: relevancy, publishedAt, popularity.

Timeout (seconds)
Optional. Stored as timeout_seconds. How long to wait for the connection and the response.
Default: 25 seconds. Zero or a negative number also uses 25.
Allowed values: a positive number of seconds. Keep it inside the engine request budget.

When the call fails
Check the error on the error boundary event. INVALID_INPUT means the key is missing, or query, q, q_in_title, sources, and domains are all blank. AUTH_FAILED means NewsAPI returned 401. status_code is 401 in that case. RATE_LIMITED means NewsAPI returned 429, which on a free key is usually the daily limit. status_code is 429 in that case. An error named HTTP_ and a status code means NewsAPI returned that status. That includes a bad language, a bad sort, a page size above 100, a page past the results, to before from, or sources combined with country or category. REQUEST_FAILED means the call did not finish, including a timeout. The error text names the timeout. A free key will not return fresh production articles. Content longer than about 200 characters is cut on that plan.
