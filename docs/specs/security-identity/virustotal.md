VirusTotal

What this node is for

VirusTotal API v3, URL/file/IP/domain reputation. Official VirusTotal API v3 via the engine. Docs: https://docs.virustotal.com/reference/overview. scan-file uploads a platform file ref-id and shares the sample with VirusTotal (vendor analysis + Community).

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting api_key is sent in the x-apikey header. The service address starts at https://www.virustotal.com/api/v3. POST /files admits files up to 32MB; larger files need /files/upload_url (not in this node). Prefer get-file-report by hash. api_key is header x-apikey. VirusTotal's file upload endpoint accepts files up to 32 MB. This node does not request a special upload URL for larger files. Prefer a report lookup by hash when you already have one.

The calls you can run

scan-url
Scan url. Method POST. Path /urls. The call requires url. Body fields: url. The body is sent as application/x-www-form-urlencoded.

scan-file
Scan file. Method POST. Path /files. The call requires file. Body fields: file.

get-file-report
Get file report. Method GET. Path /files/{id}. The call requires id.

get-url-report
Get url report. Method GET. Path /urls/{id}. The call requires id.

get-ip-report
Get ip report. Method GET. Path /ip_addresses/{ip}. The call requires ip.

get-domain-report
Get domain report. Method GET. Path /domains/{domain}. The call requires domain.

search
Search. Method GET. Path /search. The call requires query. Query fields: query.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here. Path/query/body keys match the operation list.

operation
When this is not empty, it overrides the setting. Accepted values: scan-url, scan-file, get-file-report, get-url-report, get-ip-report, get-domain-report, search.
Optional.
Allowed values: scan-url, scan-file, get-file-report, get-url-report, get-ip-report, get-domain-report, or search. Default is scan-url.

url
URL to scan. Required on scan-url. Example: https://example.com. https://docs.virustotal.com/reference/scan-url
Optional.
Allowed values: any text. Leave it empty when you do not need it.

file
File to scan. Required on scan-file. Platform file block. POST /files is multipart.
Optional.
Allowed values: a platform file, not the raw file bytes. Leave it empty when you do not need it.

id
File hash (MD5/SHA-1/SHA-256) or URL id for report ops.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

ip
IPv4 or IPv6 for get-ip-report.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

domain
FQDN for get-domain-report. No scheme.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

query
Public GET /search query (hash, URL, domain, IP, or comment tag). Not Premium intelligence search.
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
Default verb when input.operation is blank.
Required.
Allowed values: scan-url, scan-file, get-file-report, get-url-report, get-ip-report, get-domain-report, or search. Default is get-file-report.

API key
VirusTotal API key. Header x-apikey (empty prefix). StudioQuack secret. Never on INPUT or in logs.
Required.
Allowed values: the secret value.

Timeout (seconds)
Per-request HTTP timeout. Positive; <=0 to 25. Use 120 for large scan-file.
Optional.
Allowed values: a number. Default is 25.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
