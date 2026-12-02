DUCKDUCKGO

What this node is for

This node is for DuckDuckGo. DuckDuckGo.
Operations: instant_answer.
Docs: https://duckduckgo.com/api.
Instant Answer API only, not a full SERP.
Attribution when displayed.
Do not scrape duckduckgo.com HTML.
DuckDuckGo's instant answer page says this is not a full search results API. Show attribution to DuckDuckGo and to the source when you display an answer. The node always asks for JSON and sends t=studioquack. It does not send a callback or a pretty flag.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
This call does not send an API key.
The base address is https://api.duckduckgo.com.

Operations

instant_answer
GET https://api.duckduckgo.com/?format=json&t=studioquack
Required fields: q.
Query fields: q, no_html, no_redirect, skip_disambig.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
One DuckDuckGo request.
Set operation plus the fields that operation requires.

operation
Optional. Text. Which official HTTP operation to run. Default: first listed or instance operation. Example: 'instant_answer'.
Allowed values: instant_answer.
Leave this blank to use the Operation setting.

no_html
Optional. Text. Set to 1 to strip HTML such as bold and italics from the text. Leave empty to keep the HTML.
Allowed values: 1, or empty.
Also sent on instant_answer as query.

no_redirect
Optional. Text. Set to 1 to skip HTTP redirects for bang commands.
Allowed values: 1, or empty.
Also sent on instant_answer as query.

q
Optional. Text. The query for an instant answer. Required. This is not a full search results feed.
Allowed values: Any query text.
Required when the operation is instant_answer.

skip_disambig
Optional. Text. Set to 1 to skip a disambiguation answer.
Allowed values: 1, or empty.
Also sent on instant_answer as query.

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
Allowed values: instant_answer.
Default: instant_answer.

Timeout Seconds
Optional. A number. Connect+read timeout seconds. Default 20. Keep under the daemon sandbox request budget.
Allowed values: a number.
Default: 20.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
