WIKIPEDIA / WIKIDATA

What this node is for

Operations: wiki_search, wiki_page, wiki_summary, wikidata_entity.
https://www.mediawiki.org/wiki/API:Main_page. WMF User-Agent policy (identifying UA
required). Wikipedia text CC BY-SA; Wikidata CC0. Do not scrape HTML. SPARQL is the
Wikidata SPARQL node. Secrets stay in settings.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://{language}.wikipedia.org. This call does not send an API key. On
success the output has status ok, the HTTP status, and data with the parsed body. Leave
optional fields blank when you are not using them. Keep credentials in the settings.
Every call also sends User-Agent set from {user_agent}.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

wiki_search

GET
https://{language}.wikipedia.org/w/api.php?action=query&list=search&format=json&formatversion=2.
Requires srsearch and language. Query fields: srsearch, srlimit, and sroffset.

wiki_page

GET
https://{language}.wikipedia.org/w/api.php?action=query&prop=extracts&explaintext=1&format=json&formatversion=2.
Requires titles and language. Query fields: titles and exintro.

wiki_summary

GET https://{language}.wikipedia.org/api/rest_v1/page/summary/{title}. Requires title
and language. Path fields: title.

wikidata_entity

GET
https://{language}.wikipedia.org/w/api.php?action=query&prop=pageprops&ppprop=wikibase_item&format=json&formatversion=2.
Requires titles and language. Query fields: titles.

Input port: input

This port is required. Send one object. Do not put secrets on this port. One Wikipedia /
Wikidata request. Set operation plus the fields that operation requires. Do not put
secrets on this port. Example: {"operation":"wiki_search"}.

operation

Which official HTTP operation to run. Accepted values: wiki_search or wiki_page or
wiki_summary or wikidata_entity. Default: first listed or instance operation. Example:
'wiki_search'. Optional.
Allowed values: wiki_search, wiki_page, wiki_summary, and wikidata_entity.
Default: first listed or instance operation.

exintro

wiki_page: 1 to return only the lead section (exintro=1). Example: 1. Optional.
Allowed values: text.

srlimit

wiki_search result count (srlimit). 1-500. Example: 10. Optional.
Allowed values: text.

sroffset

wiki_search offset (sroffset). Example: 0. Optional.
Allowed values: text.

srsearch

MediaWiki list=search query (srsearch). Required on wiki_search. Example: Ada Lovelace.
Optional here. Required for wiki_search.
Allowed values: text.

title

URL-encoded title for wiki_summary REST /page/summary/{title}. Example: Ada_Lovelace.
Optional here. Required for wiki_summary.
Allowed values: text.

titles

Page title(s) for wiki_page and wikidata_entity. Pipe-separated. Example: Ada_Lovelace.
Optional here. Required for wiki_page and wikidata_entity.
Allowed values: text.

language

Wikipedia language subdomain used in the host {language}.wikipedia.org. Overrides config
language. Example: en or de or fr. Required by all ops when config is empty. Optional.
Allowed values: en, de, and fr.

Output port: output

The node returns one object on this port. Success: {status:'ok', http_status, data}.
Secrets never echoed. Errors raise a workflow error for the error boundary event
(INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets
are redacted.

status

Exact ok on HTTP 2xx. Optional.
Allowed values: text.

http_status

Provider HTTP status code. Optional.
Allowed values: a number.

data

Parsed JSON body (or raw text if not JSON). Never includes the API secret. Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Default operation when input.operation is omitted. Accepted values: wiki_search,
wiki_page, wiki_summary, wikidata_entity. Required.
Allowed values: wiki_search, wiki_page, wiki_summary, and wikidata_entity.
Default: wiki_search.

User Agent

Sent as User-Agent on every request. Must identify the app with contact per WMF UA
policy. Required.
Allowed values: text.
Default: StudioQuack-Wikipedia/1.0 (https://studioquack.com legal@studioquack.com).

Language

Wiki language subdomain (en, de, …) interpolated into https://{language}.wikipedia.org.
Optional.
Allowed values: text.
Default: en.

Timeout Seconds

Connect+read timeout seconds. Default 20. Keep under the daemon sandbox request budget.
Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 20.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Success: {status:'ok',
http_status, data}. Secrets never echoed. Errors raise a workflow error for the error
boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code,
REQUEST_FAILED); secrets are redacted.
