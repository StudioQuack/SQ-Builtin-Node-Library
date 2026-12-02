VIRUSTOTAL

What this node is for

https://docs.virustotal.com/reference/overview. scan-file uploads a platform file ref-id
and shares the sample with VirusTotal (vendor analysis + Community). POST /files admits
files up to 32MB; larger files need /files/upload_url (not in this node). Prefer
get-file-report by hash. api_key is header x-apikey. Never log the key or file bytes.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://www.virustotal.com/api/v3. The API key setting is sent in the
x-apikey header. On success the output has status ok, the HTTP status, and data with the
parsed body. Leave optional fields blank when you are not using them. Keep credentials
in the settings. VirusTotal API v3 is the current API. This node sends the key in the
x-apikey header. The file upload on this node is limited by the node definition to 32
MB. A larger file needs an upload URL this node does not call. Prefer a report by hash
when you already have one.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

scan-url

POST https://www.virustotal.com/api/v3/urls. Requires url. Body fields: url. The body is
sent as form.

scan-file

POST https://www.virustotal.com/api/v3/files. Requires file. Body fields: file. The body
is sent as multipart.

get-file-report

GET https://www.virustotal.com/api/v3/files/{id}. Requires id. Path fields: id.

get-url-report

GET https://www.virustotal.com/api/v3/urls/{id}. Requires id. Path fields: id.

get-ip-report

GET https://www.virustotal.com/api/v3/ip_addresses/{ip}. Requires ip. Path fields: ip.

get-domain-report

GET https://www.virustotal.com/api/v3/domains/{domain}. Requires domain. Path fields:
domain.

search

GET https://www.virustotal.com/api/v3/search. Requires query. Query fields: query.

Input port: input

This port is required. Send one object. Do not put secrets on this port. Per-operation
fields. Do not put secrets here.

operation

Overrides config operation when non-blank. Accepted values: scan-url or scan-file or
get-file-report or get-url-report or get-ip-report or get-domain-report or search.
Optional.
Allowed values: scan-url, scan-file, get-file-report, get-url-report, get-ip-report, get-domain-report, and search.

url

URL to scan. Required on scan-url. Example: https://example.com.
https://docs.virustotal.com/reference/scan-url Optional here. Required for scan-url.
Allowed values: text.

file

File to scan. Required on scan-file. Platform file block. POST /files is multipart.
Optional here. Required for scan-file.
Allowed values: a file reference from the platform.

id

File hash (MD5/SHA-1/SHA-256) or URL id for report ops. Optional here. Required for
get-file-report and get-url-report.
Allowed values: text.

ip

IPv4 or IPv6 for get-ip-report. Optional here. Required for get-ip-report.
Allowed values: text.

domain

FQDN for get-domain-report. No scheme. Optional here. Required for get-domain-report.
Allowed values: text.

query

Public GET /search query (hash, URL, domain, IP, or comment tag). Not Premium
intelligence search. Optional here. Required for search.
Allowed values: text.

Output port: output

The node returns one object on this port. Success {status:ok, http_status, data}. Errors
raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED,
RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets are redacted.

status

Exact ok on HTTP 2xx. Absent on failure. Optional.
Allowed values: text.

http_status

Provider HTTP status code. Optional.
Allowed values: a number.

data

Parsed JSON body from the official API, or raw text. Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Default verb when input.operation is blank. Required.
Allowed values: scan-url, scan-file, get-file-report, get-url-report, get-ip-report, get-domain-report, and search.
Default: get-file-report.

API key

VirusTotal API key. Header x-apikey (empty prefix). StudioQuack secret. Never on INPUT
or in logs. Store this as a credential. Do not send it on the input. Required.
Allowed values: a secret.

Timeout (seconds)

Per-request HTTP timeout. Positive; =0 → 25. Use 120 for large scan-file. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Success {status:ok,
http_status, data}. Errors raise a workflow error for the error boundary event
(INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets
are redacted.
