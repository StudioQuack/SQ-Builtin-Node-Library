Tenor

What this node is for

Official Tenor API v2 (tenor.googleapis.com). Search, featured, register_share, gif_get (posts). Query key + client_key. Call register_share when a user sends a GIF. No scrape.

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://tenor.googleapis.com/v2. The node sends the key setting as the query parameter key.

Tenor documents version 2 on tenor.googleapis.com. Search needs the key and q. The vendor documents a search limit that defaults to 20 and a maximum of 50. This node sends the fields you set.

Operations

search

Sends GET to /search. Required input: q. Query fields: q, client_key, limit, pos, locale, country, contentfilter, media_filter.

featured

Sends GET to /featured. Query fields: client_key, limit, pos, locale, contentfilter.

register_share

Sends GET to /registershare. Required input: id. Query fields: id, client_key, q.

gif_get

Sends GET to /posts. Required input: ids. Query fields: ids, client_key.

Input port: input

This port is required. Send one object. Per-invoke fields for Tenor. Do not put secrets here. Example: {"operation":"search"}.

q
Search query. Example: excited.
Optional.
Allowed values: text.

client_key
Integration name (also config). Example: studioquack.
Optional.
Allowed values: text.

limit
Max 50. Example: 20.
Optional.
Allowed values: a number.

pos
Pagination cursor from next. Example: (provider next).
Optional.
Allowed values: text.

locale
xx_YY. Example: en_US.
Optional.
Allowed values: text.

country
ISO 3166-1. Example: US.
Optional.
Allowed values: text.

contentfilter
off or low or medium or high. Example: medium.
Optional.
Allowed values: text.

id
register_share REQUIRED gif id. Example: 16989471141791455574.
Optional.
Allowed values: text.

ids
gif_get REQUIRED comma ids. Example: 11586094175715197775.
Optional.
Allowed values: text.

media_filter
Query-string parameter media_filter for operation: search.
Optional.
Allowed values: text.

Output port: output

You receive one object on this port when the node finishes. this node result: {status,http_status,data} on 2xx. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
Present on HTTP 2xx. Absent on failure. Example: 'ok'.
Optional.
Allowed values: ok.

http_status
HTTP status from the provider. Example: 200.
Optional.
Allowed values: a number.

data
Parsed JSON body (or raw text if not JSON). this node places the provider payload here. Example: provider object.
Optional.
Allowed values: an object.

Settings

Key
Google Cloud API key for Tenor (query key=).
Required.
Allowed values: a secret. Do not put this value on the input port.

Client Key
Required client_key identifying this integration. Example: studioquack.
Required.
Default: studioquack.
Allowed values: text.

Timeout Seconds
Connect+read timeout seconds. Default 25. =0 falls back to 25. Example: 25.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
