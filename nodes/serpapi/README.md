SerpAPI

What this node is for

SerpAPI official API via this node (the operation list). Operations: google, google_news, google_images, google_scholar, google_maps, google_shopping, bing. SerpApi terms. Destination search-engine terms remain the operator's. Official HTTP peer is serpapi.com. Do not request output=html. Secrets stay in settings.

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://serpapi.com. The node sends the api_key setting as the query parameter api_key.

SerpAPI documents the key as the api_key query parameter. The engine parameter chooses the search engine, and q is the query for Google.

Operations

google

Sends GET to /search?engine=google&output=json. Required input: q. Query fields: q, location, gl, hl, start, num, google_domain, safe, device, tbs.

google_news

Sends GET to /search?engine=google_news&output=json. Required input: q. Query fields: q, gl, hl.

google_images

Sends GET to /search?engine=google_images&output=json. Required input: q. Query fields: q, gl, hl.

google_scholar

Sends GET to /search?engine=google_scholar&output=json. Required input: q. Query fields: q, hl.

google_maps

Sends GET to /search?engine=google_maps&type=search&output=json. Required input: q. Query fields: q, ll.

google_shopping

Sends GET to /search?engine=google_shopping&output=json. Required input: q. Query fields: q, gl, hl.

bing

Sends GET to /search?engine=bing&output=json. Required input: q. Query fields: q, cc, mkt, first, count.

Input port: input

This port is required. Send one object. One SerpAPI request. Set operation plus the fields that operation requires. Delivered as the input object. Do not put secrets on this port. Example: {"operation":"google"}.

operation
Which official HTTP operation to run. Default: first listed or instance operation. Example: 'google'.
Optional.
Default: first.
Allowed values: google, google_news, google_images, google_scholar, google_maps, google_shopping, or bing.

gl
Sent as path, query, or JSON body field gl for the selected operation. Omit when unused. Do not put secrets here.
Optional.
Allowed values: text.

hl
Sent as path, query, or JSON body field hl for the selected operation. Omit when unused. Do not put secrets here.
Optional.
Allowed values: text.

ll
Sent as path, query, or JSON body field ll for the selected operation. Omit when unused. Do not put secrets here.
Optional.
Allowed values: text.

location
Sent as path, query, or JSON body field location for the selected operation. Omit when unused. Do not put secrets here.
Optional.
Allowed values: text.

num
google num. results per page (1, 100).
Optional.
Allowed values: a number.

q
Search query. Required on every engine op. Example: studioquack workflow.
Optional.
Allowed values: text.

start
google start offset.
Optional.
Allowed values: a number.

google_domain
google google_domain, e.g. google.co.uk.
Optional.
Allowed values: text.

safe
google safe. active or off.
Optional.
Allowed values: text.

device
google device. desktop or tablet or mobile.
Optional.
Allowed values: text.

tbs
google tbs advanced filters, e.g. qdr:d.
Optional.
Allowed values: text.

cc
bing country code, e.g. US.
Optional.
Allowed values: text.

mkt
bing market, e.g. en-US.
Optional.
Allowed values: text.

first
bing first (offset).
Optional.
Allowed values: a number.

count
bing count (page size).
Optional.
Allowed values: a number.

Output port: output

You receive one object on this port when the node finishes. Success: {status:'ok', http_status, data}. Secrets never echoed. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
This is the status value.
Optional.
Allowed values: ok on HTTP 2xx.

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
Default operation when input.operation is omitted.
Required.
Default: google.
Allowed values: google, google_news, google_images, google_scholar, google_maps, google_shopping, or bing.

Api Key
Provider secret. this node auth type query. Bind a StudioQuack secret. Never log, never put on INPUT.
Required.
Allowed values: a secret. Do not put this value on the input port.

Timeout Seconds
Connect+read timeout seconds. Default 30. Keep under the daemon sandbox request budget.
Optional.
Default: 30.
Allowed values: a number.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
