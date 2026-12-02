CURRENTS

What this node is for

Official Currents News API v1 (currentsapi.services. not currents.dev).

How it works

Calls go to https://api.currentsapi.services/v1. The node sends an Authorization Bearer header using the api_key setting. Store that value as a secret. It is never logged. Pick an operation, then send the fields that operation needs. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

search
GET /search. Query fields: keywords, language, country, category, start_date, and end_date.

latest
GET /latest-news. Query fields: language, country, and category.

available
GET /available/{catalog}. Requires catalog.

Input port: input

This port is required. Send one object. Per-invoke fields for Currents. Do not put secrets here.

operation
Overrides config operation. EXACT: search, latest, available. Example: 'search'.
Optional.
Allowed values: text.

keywords
search keywords. Example: semiconductor supply.
Optional.
Also sent on search.
Allowed values: text.

language
Language code. Example: en.
Optional.
Also sent on search and latest.
Allowed values: text.

country
Region code. Example: US.
Optional.
Also sent on search and latest.
Allowed values: text.

category
Category. Example: technology.
Optional.
Also sent on search and latest.
Allowed values: text.

start_date
YYYY-MM-DDTHH:MM:SS+00:00. Example: 2026-08-01T00:00:00+00:00.
Optional.
Also sent on search.
Allowed values: text.

end_date
Same format as start_date.
Optional.
Also sent on search.
Allowed values: text.

catalog
available only. Official path segment: languages, regions, categories (maps to GET /available/{segment}). Alias shortCode kind.
Optional on the form. Required for available.
Allowed values: text.

kind
Alias for catalog on operation available (same values: languages, regions, categories). Example: categories.
Optional.
Allowed values: text.

query
Alias for keywords on operation search.
Optional.
Allowed values: text.

Output port: output

You receive this object when the call succeeds. this node result: {status,http_status,data} on 2xx. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ and the status code, REQUEST_FAILED); secrets are redacted.

status
Present on HTTP 2xx. EXACT: 'ok'. Absent on failure.
Optional.
Allowed values: text.

http_status
HTTP status from the provider. Example: 200.
Optional.
Allowed values: a number.

data
Parsed JSON body (or raw text if not JSON). this node places the provider payload here. Example: provider object.
Optional.
Allowed values: an object.

Settings

Operation
Default operation when input.operation is blank. EXACT: search, latest, available. Example: 'search'.
Required.
Default: search.
Allowed values: search, latest, available.

Api Key
Currents API key. Authorization: Bearer. https://currentsapi.services/
Required.
Allowed values: a secret value. It is never logged.

Timeout Seconds
Connect+read timeout seconds. Default 25. 0 or less falls back to 25.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later.
