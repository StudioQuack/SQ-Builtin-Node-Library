Shodan

What this node is for

Shodan REST, lookup-only host/search/DNS/profile. Official Shodan REST API via the engine. Docs: https://developer.shodan.io/api.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting key is sent on the query string. The service address starts at https://api.shodan.io. LOOKUP ONLY: host/search read the existing index; dns-resolve/dns-reverse; account-profile. Do not wrap on-demand scan or crawl. Auth query param key. Shodan's API page covers host lookup, search, DNS, and account profile. This node only runs those read calls. It does not start an on-demand scan.

The calls you can run

host
Host. Method GET. Path /shodan/host/{ip}. The call requires ip. Query fields: history and minify.

search
Search. Method GET. Path /shodan/host/search. The call requires query. Query fields: query, q, facets, page, minify, and fields.

dns-resolve
Dns resolve. Method GET. Path /dns/resolve. The call requires hostnames. Query fields: hostnames.

dns-reverse
Dns reverse. Method GET. Path /dns/reverse. The call requires ips. Query fields: ips.

account-profile
Account profile. Method GET. Path /account/profile.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here. Path/query/body keys match the operation list.

operation
When this is not empty, it overrides the setting. Accepted values: host, search, dns-resolve, dns-reverse, account-profile.
Optional.
Allowed values: host, search, dns-resolve, dns-reverse, or account-profile. Default is host.

ip
IPv4/IPv6 for host.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

history
Host query history=true to include historical banners.
Optional.
Allowed values: yes or no. Leave it empty when you do not need it.

minify
Host / search minify=true to omit banners/raw.
Optional.
Allowed values: yes or no. Leave it empty when you do not need it.

q
Legacy alias of search query. Official param is query; q is still sent when set. Prefer query.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

query
Shodan search query for search (required). Official query param. Example: apache country:DE.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

facets
Search facets, comma-separated. Example: country,org.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

page
Search page (1-based, 100 results each).
Optional.
Allowed values: a number. Default is 0.

hostnames
Dns-resolve: comma-separated hostnames.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

ips
Dns-reverse: comma-separated IPs.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

fields
Search fields= comma-separated minified field list. Example: ip,port,org.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. Success {status:ok, http_status, data}. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact ok on HTTP 2xx. Absent on failure.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Provider HTTP status code.
Optional.
Allowed values: a number. Default is 0.

data
Parsed JSON body from the official API, or raw text.
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Default verb when input.operation is blank. Lookup-only.
Required.
Allowed values: host, search, dns-resolve, dns-reverse, or account-profile. Default is host.

API key
Shodan API key. Query param key (the engine query auth). Never on INPUT. Redact from logs including URLs.
Required.
Allowed values: the secret value.

Timeout (seconds)
Per-request HTTP timeout. Positive; <=0 to 25.
Optional.
Allowed values: a number. Default is 25.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
