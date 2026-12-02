AbuseIPDB

What this node is for

AbuseIPDB APIv2, IP reputation, report, blacklist. Official AbuseIPDB APIv2 via the engine. Docs: https://docs.abuseipdb.com/.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting api_key is sent in the Key header. The service address starts at https://api.abuseipdb.com/api/v2. Header Key. report submits an abuse report on the operator’s behalf, do not automate unverified reports. IPs may be personal data. api_key never on INPUT or in logs. check-block looks up a CIDR (query network). A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

The calls you can run

check
Check. Method GET. Path /check. The call requires ipAddress. Query fields: ipAddress, maxAgeInDays, and verbose.

report
Report. Method POST. Path /report. The call requires ip and categories. Body fields: ip, categories, comment, and timestamp. The body is sent as application/x-www-form-urlencoded.

blacklist
Blacklist. Method GET. Path /blacklist. Query fields: confidenceMinimum, limit, onlyCountries, exceptCountries, and ipVersion.

check-block
Check block. Method GET. Path /check-block. The call requires network. Query fields: network and maxAgeInDays.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here. Path/query/body keys match the operation list.

operation
When this is not empty, it overrides the setting. Accepted values: check, report, blacklist, check-block.
Optional.
Allowed values: check, report, blacklist, or check-block. Default is check.

ipAddress
IPv4/IPv6 for check (query ipAddress).
Optional.
Allowed values: any text. Leave it empty when you do not need it.

maxAgeInDays
Check: 1 to 365. Else API default 30.
Optional.
Allowed values: a number. Default is 0.

verbose
Check: when true, include recent reports.
Optional.
Allowed values: yes or no. Default is no.

ip
IPv4/IPv6 for report.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

categories
Report: comma-separated category IDs (https://www.abuseipdb.com/categories).
Optional.
Allowed values: any text. Leave it empty when you do not need it.

comment
Report: evidence. Minimize PII. Do not send credentials.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

timestamp
Report: ISO-8601 abuse time. Omit to server now.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

confidenceMinimum
Blacklist: 25 to 100. Default 100.
Optional.
Allowed values: a number. Default is 0.

limit
Blacklist page size. Plan-capped.
Optional.
Allowed values: a number. Default is 0.

network
Check-block: IPv4/IPv6 CIDR (query network). URL-encode the slash. Plan-capped max prefix.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

onlyCountries
ISO-3166-1 alpha-2 country codes to include on blacklist (comma-separated). Example: US,DE.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

exceptCountries
ISO-3166-1 alpha-2 country codes to exclude on blacklist. Example: RU.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

ipVersion
Blacklist IP version filter.
Optional.
Allowed values: 4 or 6. Default is 0.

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
Allowed values: check, report, blacklist, or check-block. Default is check.

API key
APIv2 key. Header Key (empty prefix). Never query-string. StudioQuack secret.
Required.
Allowed values: the secret value.

Timeout (seconds)
Per-request HTTP timeout. Positive; <=0 to 25.
Optional.
Allowed values: a number. Default is 25.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
