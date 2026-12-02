MEDIASTACK

What this node is for

This node reads Mediastack news: live headlines, historical articles, and sources.

How it works

Mediastack official API. Operations: live, historical, sources. The node sends access_key as a
query parameter. Calls go to https://api.mediastack.com/v1. Choose the operation in settings, or
send operation on the input to override it for one run. Fill the fields that operation needs.
Secrets stay in settings. Do not put them on the input.

Operations

live
The call is GET /news. This operation does not mark an extra required field beyond the
credential and the operation name. Query fields: keywords, sources, categories, countries,
languages, limit, offset, sort.

historical
The call is GET /news. Required on this operation: date. Query fields: date, keywords, sources,
countries, limit, offset, sort.

sources
The call is GET /sources. This operation does not mark an extra required field beyond the
credential and the operation name. Query fields: search, countries, languages, categories,
limit, offset.

Input port: input

This port is required. Send one object. One Mediastack request. Set operation plus the fields
that operation requires. Delivered as inputVariables.input. Do not put secrets on this port.
Example: {"operation":"live"}.

operation
Which official HTTP operation to run. Accepted values: live or historical or sources. Default:
first listed or instance operation. Example: 'live'.
Optional. Text. The stored default is first.
Allowed values: live or historical or sources.

categories
Comma-separated categories. Typical: general,business,technology,sports.
Optional. Text.
Allowed values: text, as described above.

countries
Comma-separated ISO country codes.
Optional. Text.
Allowed values: text, as described above.

date
YYYY-MM-DD or range for historical. Required by historical.
Optional. Text.
Allowed values: text, as described above.

keywords
Search keywords for live / historical. Official keywords.
Optional. Text.
Allowed values: text, as described above.

languages
Comma-separated language codes.
Optional. Text.
Allowed values: text, as described above.

limit
Page size.
Optional. A number.
Allowed values: a number, as described above.

offset
Offset.
Optional. A number.
Allowed values: a number, as described above.

sources
Comma-separated sources for live / historical.
Optional. Text.
Allowed values: text, as described above.

search
Source name search for sources.
Optional. Text.
Allowed values: text, as described above.

sort
News ordering. Accepted values: published_desc or published_asc or popularity. Example:
published_desc.
Optional. Text.
Allowed values: published_desc or published_asc or popularity.

Output port: output

You receive one object on this port. Success: {status:'ok', http_status, data}. Secrets never
echoed. A failed call raises an error the workflow can catch on an error boundary.

status
Exact ok on HTTP 2xx.
Optional. Text.
Allowed values: text, as described above.

http_status
Provider HTTP status code.
Optional. A number.
Allowed values: a number, as described above.

data
Parsed JSON body (or raw text if not JSON). Never includes the API secret.
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. Default operation when input.operation is blank. Accepted values:
live or historical or sources. Example: 'live'.
Required. A choice. The stored default is live.
Allowed values: live, historical, sources.

Access Key
The stored name is access_key. Provider secret. this node auth type query. Bind a a secret
stored on the node. Never log, never put on input.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Sort
The stored name is sort. Default news sort when input blank. Accepted values: published_desc or
published_asc or popularity.
Optional. Text.
Allowed values: text, as described above.

Timeout Seconds
The stored name is timeout_seconds. Connect+read timeout seconds. Default 25. Keep under the
daemon sandbox request budget.
Optional. A number. The stored default is 25.
Allowed values: a number, as described above.

When the call fails

On success, status is ok. data is the payload when the operation returns one. http_status is
present when the call used HTTP, and it is absent for work that stays inside the workflow. A
failed call raises an error the workflow can catch on an error boundary. Look for INVALID_INPUT
when a required field is missing or a value is not allowed, AUTH_FAILED when the credential was
rejected, RATE_LIMITED when the service is throttling, HTTP_ followed by the status when the
service returned an error status, REQUEST_FAILED when the call could not be completed. The error
does not include secrets. Check the operation, the required fields for that operation, the
credential, and the identifiers the call needs, such as an id or a host. If the service returns
a message inside data, read that message before you retry. If the status is unauthorized or
forbidden, replace the credential in settings. Do not paste it into the input.
