CURRENTS API

What this node is for

Operations: search, latest, available_languages, available_regions. Docs: https://currentsapi.services/en/docs/.

How it works

Use it for Currents API. Calls go to https://api.currentsapi.services/v1. The node sends the header Authorization set to the api_key setting, with no scheme added in front. Store it as a secret. It is never logged. Pick an operation, then send the fields that operation needs. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

search
GET /search. Requires keywords. Query fields: keywords, language, country, category, start_date, and end_date.

latest
GET /latest-news. Query fields: language and country.

available_languages
GET /available/languages.

available_regions
GET /available/regions.

Input port: input

This port is required. Send one object. One Currents API request. Set operation plus the fields that operation requires.

operation
Which official HTTP operation to run. EXACT values: search, latest, available_languages, available_regions. Default: first listed or instance operation.
Optional.
Default: first.
Allowed values: text.

category
Sent as path, query, or JSON body field category for the selected operation. Omit when unused. Do not put secrets here.
Optional.
Also sent on search.
Allowed values: text.

country
Sent as path, query, or JSON body field country for the selected operation. Omit when unused. Do not put secrets here.
Optional.
Also sent on search and latest.
Allowed values: text.

end_date
Sent as path, query, or JSON body field end_date for the selected operation. Omit when unused. Do not put secrets here.
Optional.
Also sent on search.
Allowed values: text.

keywords
Sent as path, query, or JSON body field keywords for the selected operation. Omit when unused. Do not put secrets here.
Optional on the form. Required for search.
Allowed values: text.

language
Sent as path, query, or JSON body field language for the selected operation. Omit when unused. Do not put secrets here.
Optional.
Also sent on search and latest.
Allowed values: text.

start_date
Sent as path, query, or JSON body field start_date for the selected operation. Omit when unused. Do not put secrets here.
Optional.
Also sent on search.
Allowed values: text.

Output port: output

You receive this object when the call succeeds. Success: {status:'ok', http_status, data}. Secrets never echoed.

status
Exact ok on HTTP 2xx.
Optional.
Allowed values: text.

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
Default operation when input.operation is omitted. EXACT: search, latest, available_languages, available_regions.
Required.
Default: search.
Allowed values: search, latest, available_languages, available_regions.

Api Key
Provider secret. this node auth type header. Bind a StudioQuack secret.
Required.
Allowed values: a secret value. It is never logged.

Timeout Seconds
Connect+read timeout seconds. Default 25. Keep under the daemon sandbox request budget.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later.
