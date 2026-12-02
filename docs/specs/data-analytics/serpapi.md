SERPAPI

What this node is for

This node is for SerpAPI. SerpAPI.
Operations: google, google_news, google_images, google_scholar, google_maps, google_shopping, bing.
Docs: https://serpapi.com/search-api.
SerpApi terms.
Destination search-engine terms remain the operator's.
Official HTTP peer is serpapi.com.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting api_key is added on the query string. It is not a header.
The base address is https://serpapi.com.

Operations

google
GET https://serpapi.com/search?engine=google&output=json
Required fields: q.
Query fields: q, location, gl, hl, start, num, google_domain, safe, device, tbs.

google_news
GET https://serpapi.com/search?engine=google_news&output=json
Required fields: q.
Query fields: q, gl, hl.

google_images
GET https://serpapi.com/search?engine=google_images&output=json
Required fields: q.
Query fields: q, gl, hl.

google_scholar
GET https://serpapi.com/search?engine=google_scholar&output=json
Required fields: q.
Query fields: q, hl.

google_maps
GET https://serpapi.com/search?engine=google_maps&type=search&output=json
Required fields: q.
Query fields: q, ll.

google_shopping
GET https://serpapi.com/search?engine=google_shopping&output=json
Required fields: q.
Query fields: q, gl, hl.

bing
GET https://serpapi.com/search?engine=bing&output=json
Required fields: q.
Query fields: q, cc, mkt, first, count.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
One SerpAPI request.
Set operation plus the fields that operation requires.

operation
Optional. Text. Which official HTTP operation to run. Default: first listed or instance operation. Example: 'google'.
Allowed values:
google
google_news
google_images
google_scholar
google_maps
google_shopping
bing
Leave this blank to use the Operation setting.

gl
Optional. Text. A two letter country code, such as us, uk, or fr.
Allowed values: A two letter country code.
Also sent on google as query, google_news as query, google_images as query, google_shopping as query.

hl
Optional. Text. A language code, such as en, es, or en-gb.
Allowed values: A language code.
Also sent on google as query, google_news as query, google_images as query, google_scholar as query, google_shopping as query.

ll
Optional. Text. The latitude and longitude for google maps.
Allowed values: The ll value google maps expects.
Also sent on google_maps as query.

location
Optional. Text. Where the Google search should appear to originate, preferably a city. SerpAPI says not to send this together with uule, lat, or lon. This node does not have those other fields.
Allowed values: A place name.
Also sent on google as query.

num
Optional. A number. google num, results per page (from 1 to 100).
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on google as query.

q
Optional. Text. Search query. Required on every engine op. Example: studioquack workflow.
Allowed values: text. Leave it empty to omit it.
Required when the operation is google, google_news, google_images, google_scholar, google_maps, google_shopping, or bing.

start
Optional. A number. google start offset.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on google as query.

google_domain
Optional. Text. google google_domain, e.g. google.co.uk.
Allowed values: text. Leave it empty to omit it.
Also sent on google as query.

safe
Optional. Text. google safe. active or off.
Allowed values: text. Leave it empty to omit it.
Also sent on google as query.

device
Optional. Text. google device. desktop or tablet or mobile.
Allowed values: text. Leave it empty to omit it.
Also sent on google as query.

tbs
Optional. Text. google tbs advanced filters, e.g.
Allowed values: text. Leave it empty to omit it.
Also sent on google as query.

cc
Optional. Text. bing country code, e.g.
Allowed values: text. Leave it empty to omit it.
Also sent on bing as query.

mkt
Optional. Text. bing market, e.g.
Allowed values: text. Leave it empty to omit it.
Also sent on bing as query.

first
Optional. A number. bing first (offset).
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on bing as query.

count
Optional. A number. bing count (page size).
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on bing as query.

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
Required. A choice. Default operation when input.operation is omitted. EXACT: google, google_news, google_images, google_scholar, google_maps, google_shopping, bing.
Allowed values:
google
google_news
google_images
google_scholar
google_maps
google_shopping
bing
Default: google.

Api Key
Required. Secret text. Provider secret. Bind a StudioQuack secret. Never log, never put on INPUT.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Timeout Seconds
Optional. A number. Connect+read timeout seconds. Default 30. Keep under the daemon sandbox request budget.
Allowed values: a number.
Default: 30.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
