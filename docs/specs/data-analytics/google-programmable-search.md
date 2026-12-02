GOOGLE PROGRAMMABLE SEARCH

What this node is for

This node is for Google Programmable Search. Google Programmable Search.
Operations: cse_list, cse_siterestrict.
Docs: https://developers.google.com/custom-search/v1/overview.
Google APIs Terms.
Closed to new CSE JSON customers; existing pricing until 2027-01-01.
Requires Programmable Search Engine id (cx).

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting key is added on the query string. It is not a header.
The base address is https://customsearch.googleapis.com.

Operations

cse_list
GET https://customsearch.googleapis.com/customsearch/v1
Required fields: q, cx.
Query fields: q, cx, num, start, searchType, lr, safe, gl, cr, dateRestrict, exactTerms, excludeTerms, fileType, filter, orTerms, siteSearch, sort.

cse_siterestrict
GET https://customsearch.googleapis.com/customsearch/v1/siterestrict
Required fields: q, cx.
Query fields: q, cx, num, start, searchType, lr, safe, gl, cr, dateRestrict, exactTerms, excludeTerms, fileType, filter, orTerms, siteSearch, sort.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
One Google Programmable Search request.
Set operation plus the fields that operation requires.

operation
Optional. Text. Which official HTTP operation to run. Default: first listed or instance operation. Example: 'cse_list'.
Allowed values: cse_list or cse_siterestrict.
Leave this blank to use the Operation setting.

cx
Optional. Text. The Programmable Search Engine id. Required for both operations.
Allowed values: The engine id from the Programmable Search control panel.
Required when the operation is cse_list or cse_siterestrict.

lr
Optional. Text. Restricts results to a language. Google uses values such as lang_en, lang_fr, lang_de, and lang_ja.
Allowed values: A lang_ language code.
Also sent on cse_list as query, cse_siterestrict as query.

num
Optional. Text. How many results. Google allows a whole number from 1 to 10.
Allowed values: A whole number from 1 to 10.
Also sent on cse_list as query, cse_siterestrict as query.

q
Optional. Text. The search query. Required for both operations.
Allowed values: Any query text.
Required when the operation is cse_list or cse_siterestrict.

safe
Optional. Text. Whether SafeSearch is on.
Allowed values: active or off.
Also sent on cse_list as query, cse_siterestrict as query.

searchType
Optional. Text. Set to image for image results. Leave empty for web pages.
Allowed values: image, or empty.
Also sent on cse_list as query, cse_siterestrict as query.

start
Optional. Text. The index of the first result. The first page starts at 1. start plus num has to stay inside the first 100 results.
Allowed values: A whole number. 11 starts the second page when num is 10.
Also sent on cse_list as query, cse_siterestrict as query.

gl
Optional. Text. CSE gl, 2-letter country to boost. cse_list / cse_siterestrict. Example: us.
Allowed values: text. Leave it empty to omit it.
Also sent on cse_list as query, cse_siterestrict as query.

cr
Optional. Text. CSE cr, e.g. countryUS. cse_list / cse_siterestrict.
Allowed values: text. Leave it empty to omit it.
Also sent on cse_list as query, cse_siterestrict as query.

dateRestrict
Optional. Text. CSE dateRestrict. Example: m3.
Allowed values: d[N], w[N], m[N], or y[N].
Also sent on cse_list as query, cse_siterestrict as query.

exactTerms
Optional. Text. cse_list / cse_siterestrict.
Allowed values: Terms , phrase that must appear.
Also sent on cse_list as query, cse_siterestrict as query.

excludeTerms
Optional. Text. CSE excludeTerms. cse_list / cse_siterestrict.
Allowed values: text. Leave it empty to omit it.
Also sent on cse_list as query, cse_siterestrict as query.

fileType
Optional. Text. CSE fileType. Example: pdf. cse_list / cse_siterestrict.
Allowed values: text. Leave it empty to omit it.
Also sent on cse_list as query, cse_siterestrict as query.

filter
Optional. Text. CSE filter. cse_list / cse_siterestrict.
Allowed values: 0 or 1.
Also sent on cse_list as query, cse_siterestrict as query.

orTerms
Optional. Text. CSE orTerms, additional terms OR'd with q. cse_list / cse_siterestrict.
Allowed values: text. Leave it empty to omit it.
Also sent on cse_list as query, cse_siterestrict as query.

siteSearch
Optional. Text. CSE siteSearch host. cse_list / cse_siterestrict. Example: example.com.
Allowed values: text. Leave it empty to omit it.
Also sent on cse_list as query, cse_siterestrict as query.

sort
Optional. Text. CSE sort expression (e.g. cse_list / cse_siterestrict.
Allowed values: text. Leave it empty to omit it.
Also sent on cse_list as query, cse_siterestrict as query.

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
Allowed values: cse_list or cse_siterestrict.
Default: cse_list.

Key
Required. Secret text. Provider secret. Bind a StudioQuack secret. Never log, never put on INPUT.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Cx
Required. Text. Programmable Search Engine ID (cx). Required. Example: 017576662512468239146:omuauf_lfve.
Allowed values: text, unless the description above names a tighter set.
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
