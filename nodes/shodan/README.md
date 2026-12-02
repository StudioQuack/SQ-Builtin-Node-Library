Shodan

What this node is for

Official Shodan REST API via this node. LOOKUP ONLY: host/search read the existing index; dns-resolve/dns-reverse; account-profile. Do not wrap on-demand scan or crawl. Auth query param key. Never log the key (including request URLs).

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://api.shodan.io. The node sends the key setting as the query parameter key.

Shodan documents the key as the query parameter key. Host lookup and search are separate calls. A filtered search can spend query credits.

Operations

host

Sends GET to /shodan/host/{ip}. Required input: ip. Query fields: history, minify.

search

Sends GET to /shodan/host/search. Required input: query. Query fields: query, q, facets, page, minify, fields.

dns-resolve

Sends GET to /dns/resolve. Required input: hostnames. Query fields: hostnames.

dns-reverse

Sends GET to /dns/reverse. Required input: ips. Query fields: ips.

account-profile

Sends GET to /account/profile.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here. Path/query/body keys match the operation list.

operation
Overrides config operation when non-blank.
Optional.
Allowed values: host, search, dns-resolve, dns-reverse, or account-profile.

ip
IPv4/IPv6 for host.
Optional.
Allowed values: text.

history
host query history=true to include historical banners.
Optional.
Allowed values: true or false.

minify
host / search minify=true to omit banners/raw.
Optional.
Allowed values: true or false.

q
Legacy alias of search query. Official param is query; q is still sent when set. Prefer query.
Optional.
Allowed values: text.

query
Shodan search query for search (required). Official query param. Example: apache country:DE.
Optional.
Allowed values: text.

facets
search facets, comma-separated. Example: country,org.
Optional.
Allowed values: text.

page
search page (1-based, 100 results each).
Optional.
Allowed values: a number.

hostnames
dns-resolve: comma-separated hostnames.
Optional.
Allowed values: text.

ips
dns-reverse: comma-separated IPs.
Optional.
Allowed values: text.

fields
search fields= comma-separated minified field list. Example: ip,port,org.
Optional.
Allowed values: text.

Output port: output

You receive one object on this port when the node finishes. Success {status:ok, http_status, data}. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
Absent on failure.
Optional.
Allowed values: ok on HTTP 2xx.

http_status
Provider HTTP status code.
Optional.
Allowed values: a number.

data
Parsed JSON body from the official API, or raw text.
Optional.
Allowed values: an object.

Settings

Operation
Default verb when input.operation is blank. Lookup-only.
Required.
Default: host.
Allowed values: host, search, dns-resolve, dns-reverse, or account-profile.

API key
Shodan API key. Query param key (this node query auth). Never on INPUT. Redact from logs including URLs.
Required.
Allowed values: a secret. Do not put this value on the input port.

Timeout (seconds)
Per-request HTTP timeout. Positive; =0 becomes 25.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
