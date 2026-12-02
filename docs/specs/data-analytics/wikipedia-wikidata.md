WIKIPEDIA / WIKIDATA

What this node is for

This node is for Wikipedia / Wikidata. Wikipedia / Wikidata.
Operations: wiki_search, wiki_page, wiki_summary, wikidata_entity.
Docs: https://www.mediawiki.org/wiki/API:Main_page.
WMF User-Agent policy (identifying UA required).
Wikipedia text CC BY-SA; Wikidata CC0.
Do not scrape HTML.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
This call does not send an API key.
The base address is https://{language}.wikipedia.org.
Every request also sends User-Agent taken from the settings.

Operations

wiki_search
GET https://{language}.wikipedia.org/w/api.php?action=query&list=search&format=json&formatversion=2
Required fields: srsearch, language.
Query fields: srsearch, srlimit, sroffset.

wiki_page
GET https://{language}.wikipedia.org/w/api.php?action=query&prop=extracts&explaintext=1&format=json&formatversion=2
Required fields: titles, language.
Query fields: titles, exintro.

wiki_summary
GET https://{language}.wikipedia.org/api/rest_v1/page/summary/{title}
Required fields: title, language.

wikidata_entity
GET https://{language}.wikipedia.org/w/api.php?action=query&prop=pageprops&ppprop=wikibase_item&format=json&formatversion=2
Required fields: titles, language.
Query fields: titles.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
One Wikipedia / Wikidata request.
Set operation plus the fields that operation requires.

operation
Optional. Text. Which official HTTP operation to run. Default: first listed or instance operation. Example: 'wiki_search'.
Allowed values: wiki_search, wiki_page, wiki_summary, or wikidata_entity.
Leave this blank to use the Operation setting.

exintro
Optional. Text. wiki_page: 1 to return only the lead section (exintro=1). Example: 1.
Allowed values: text. Leave it empty to omit it.
Also sent on wiki_page as query.

srlimit
Optional. Text. wiki_search result count (srlimit). Example: 10.
Allowed values: text. Leave it empty to omit it.
Also sent on wiki_search as query.

sroffset
Optional. Text. wiki_search offset (sroffset). Example: 0.
Allowed values: text. Leave it empty to omit it.
Also sent on wiki_search as query.

srsearch
Optional. Text. MediaWiki list=search query (srsearch). Required on wiki_search. Example: Ada Lovelace.
Allowed values: text. Leave it empty to omit it.
Required when the operation is wiki_search.

title
Optional. Text. URL-encoded title for wiki_summary REST /page/summary/{title}. Example: Ada_Lovelace.
Allowed values: text. Leave it empty to omit it.
Required when the operation is wiki_summary.

titles
Optional. Text. Page title(s) for wiki_page and wikidata_entity. Pipe-separated. Example: Ada_Lovelace.
Allowed values: text. Leave it empty to omit it.
Required when the operation is wiki_page or wikidata_entity.

language
Optional. Text. Wikipedia language subdomain used in the host {language}.wikipedia.org. Overrides config language. Example: en or de or fr.
Allowed values: text. Leave it empty to omit it.
Required when the operation is wiki_search, wiki_page, wiki_summary, or wikidata_entity.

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
Allowed values: wiki_search, wiki_page, wiki_summary, or wikidata_entity.
Default: wiki_search.

User Agent
Required. Text. Sent as User-Agent on every request. Must identify the app with contact per WMF UA policy.
Allowed values: text, unless the description above names a tighter set.
Default: StudioQuack-Wikipedia/1.0 (https://studioquack.com; legal@studioquack.com).

Language
Optional. Text. Wiki language subdomain (en, de, and similar values) interpolated into https://{language}.wikipedia.org.
Allowed values: text, unless the description above names a tighter set.
Default: en.

Timeout Seconds
Optional. A number. Connect+read timeout seconds. Default 20. Keep under the daemon sandbox request budget.
Allowed values: a number.
Default: 20.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
