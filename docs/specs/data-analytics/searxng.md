SEARXNG

What this node is for

This node is for SearXNG. SearXNG.
Operations: search.
Docs: https://docs.searxng.org/dev/search_api.html.
Official instance JSON API.
JSON is off by default.
You must point at an instance you are allowed to automate, public instances typically forbid bots.
SearXNG returns 403 when the instance has not enabled the json format. This node always requests format json. Many public instances leave that format off, so point instance host at a server you control.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
This call does not send an API key.
The host comes from the settings. The spec does not fix a full host.

Operations

search
GET https:{instance_host}/search?format=json
Required fields: instance_host, q.
Query fields: q, language, safesearch, categories, pageno.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
One SearXNG request.
Set operation plus the fields that operation requires.

categories
Optional. Text. Comma separated categories, such as general or news.
Allowed values: Category names separated by commas.
Also sent on search as query.

instance_host
Optional. Text. Your SearXNG server origin, with no path. Required. The node calls that host at /search and always asks for format json.
Allowed values: A server origin such as https://searx.example.org.
Required when the operation is search.

language
Optional. Text. A language code. The instance default is used when you omit it.
Allowed values: A language code.
Also sent on search as query.

pageno
Optional. Text. The results page. SearXNG starts at 1.
Allowed values: A whole number starting at 1.
Also sent on search as query.

q
Optional. Text. The search query. Required. Operators such as site: only work on engines that support them.
Allowed values: Any query text.
Required when the operation is search.

safesearch
Optional. Text. How strict safe search is. 0 is none, 1 is moderate, and 2 is strict. The instance default is used when you omit it.
Allowed values: 0, 1, or 2.
Also sent on search as query.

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

Instance Host
Required. Text. SearXNG host you operate or have permission to query (no scheme). Example: searx.example.com.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Language
Optional. Text. Default language code.
Allowed values: text, unless the description above names a tighter set.
Default: en.

Safesearch
Optional. A number. 0 none, 1 moderate, 2 strict.
Allowed values: a number.
Default: 0.

Timeout Seconds
Optional. A number. Connect+read timeout seconds. Default 30. Keep under the daemon sandbox request budget.
Allowed values: a number.
Default: 30.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
A 403 often means the SearXNG instance has not enabled json output.
