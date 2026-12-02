EXA

What this node is for

This node is for Exa. Exa.
Operations: search, find_similar, contents, answer.
Docs: https://docs.exa.ai/reference/search.
Exa API terms.
Bearer or x-api-key.
Retrieved page text is third-party content.
Exa documents search types auto, lite, deep-lite, and deep, and a result count from 1 to 100. This node only sends the fields in its definition.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting api_key is sent on the x-api-key header.
The base address is https://api.exa.ai.

Operations

search
POST https://api.exa.ai/search
Required fields: query.
Body fields: query, numResults, type, category, includeDomains, excludeDomains, startPublishedDate, endPublishedDate, contents.

find_similar
POST https://api.exa.ai/findSimilar
Required fields: url.
Body fields: url, numResults, excludeSourceDomain.

contents
POST https://api.exa.ai/contents
Required fields: ids.
Body fields: ids, text, highlights, summary.

answer
POST https://api.exa.ai/answer
Required fields: query.
Body fields: query, text.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
One Exa request.
Set operation plus the fields that operation requires.

operation
Optional. Text. Which official HTTP operation to run. Default: first listed or instance operation. Example: 'search'.
Allowed values: search, find_similar, contents, or answer.
Leave this blank to use the Operation setting.

category
Optional. Text. A category to focus on. Exa also accepts other words as hints.
Allowed values: company, publication, news, personal site, financial report, or people.
Also sent on search as body.

excludeDomains
Optional. A list. Domain names to leave out.
Allowed values: A list of domain names.
Stored default: an empty list.
Also sent on search as body.

excludeSourceDomain
Optional. Text. Whether find similar should leave out the source domain. This node sends the value as text.
Allowed values: The text Exa expects for this flag.
Also sent on find_similar as body.

ids
Optional. A list. contents document ids (required).
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Required when the operation is contents.

includeDomains
Optional. A list. Domain names to keep.
Allowed values: A list of domain names.
Stored default: an empty list.
Also sent on search as body.

numResults
Optional. A number. search / find_similar page size. Official numResults.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on search as body, find_similar as body.

query
Optional. Text. The question to search or answer. Required for search and answer.
Allowed values: Any text.
Required when the operation is search or answer.

type
Optional. Text. Which search mode to use. Exa's own default is auto. This node sends the value you set.
Allowed values: auto, lite, deep-lite, or deep.
Also sent on search as body.

url
Optional. Text. A page address. Required for find similar.
Allowed values: A page URL.
Required when the operation is find_similar.

startPublishedDate
Optional. Text. search startPublishedDate ISO-8601.
Allowed values: text. Leave it empty to omit it.
Also sent on search as body.

endPublishedDate
Optional. Text. search endPublishedDate ISO-8601.
Allowed values: text. Leave it empty to omit it.
Also sent on search as body.

contents
Optional. An object. search contents {text, highlights, summary} extras.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on search as body.

text
Optional. Yes or no. answer / contents include text.
Allowed values: yes or no.
Stored default: no.
Also sent on contents as body, answer as body.

highlights
Optional. Yes or no. contents highlights.
Allowed values: yes or no.
Stored default: no.
Also sent on contents as body.

summary
Optional. An object. contents summary {query}.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on contents as body.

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
Allowed values: search, find_similar, contents, or answer.
Default: search.

Api Key
Required. Secret text. Provider secret. Bind a StudioQuack secret. Never log, never put on INPUT.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Timeout Seconds
Optional. A number. Connect+read timeout seconds. Default 45. Keep under the daemon sandbox request budget.
Allowed values: a number.
Default: 45.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
