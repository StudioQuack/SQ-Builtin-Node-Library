WIKIPEDIA

What this node is for

search, get_page, get_summary, get_extract. No key. Set a contact User-Agent at the
daemon. CC BY-SA attribution required. Do not scrape HTML.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://en.wikipedia.org. This call does not send an API key. On success the
output has status ok, the HTTP status, and data with the parsed body. Leave optional
fields blank when you are not using them. Keep credentials in the settings.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

search

GET https://en.wikipedia.org/w/api.php?action=query&list=search&format=json. Requires
srsearch. Query fields: srsearch, srlimit, and sroffset.

get_page

GET
https://en.wikipedia.org/w/api.php?action=query&prop=revisions&rvslots=main&rvprop=content&format=json.
Requires titles. Query fields: titles.

get_summary

GET https://en.wikipedia.org/api/rest_v1/page/summary/{title}. Requires title. Path
fields: title.

get_extract

GET
https://en.wikipedia.org/w/api.php?action=query&prop=extracts&exintro=1&explaintext=1&format=json.
Requires titles. Query fields: titles.

Input port: input

This port is required. Send one object. Do not put secrets on this port. Per-invoke
fields for Wikipedia. Do not put secrets here. Example: {"operation":"search"}.

operation

Overrides config operation. Accepted values: search or get_page or get_summary or
get_extract. Example: 'search'. Optional.
Allowed values: search, get_page, get_summary, and get_extract.

srsearch

search REQUIRED. Example: workflow. Optional here. Required for search.
Allowed values: text.

srlimit

Max hits (API max 500). Example: 10. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

sroffset

Offset. Example: 0. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

titles

get_page / get_extract REQUIRED. Page title. Example:
Business_Process_Model_and_Notation. Optional here. Required for get_page and
get_extract.
Allowed values: text.

title

get_summary REQUIRED. Example: Earth. Optional here. Required for get_summary.
Allowed values: text.

Output port: output

The node returns one object on this port. Errors raise a workflow error for the error
boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code,
REQUEST_FAILED); secrets are redacted.

status

Present on HTTP 2xx. Accepted values: 'ok'. Absent on failure. Example: 'ok'. Optional.
Allowed values: ok.

http_status

HTTP status from the provider. Example: 200. Optional.
Allowed values: a number.

data

Parsed JSON body (or raw text if not JSON). Example: provider object. Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Default operation when input.operation is blank. Accepted values: search or get_page or
get_summary or get_extract. Example: 'search'. Required.
Allowed values: search, get_page, get_summary, and get_extract.
Default: search.

Timeout Seconds

Connect+read timeout seconds. Default 25. =0 falls back to 25. Example: 25. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Errors raise a workflow
error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP
status code, REQUEST_FAILED); secrets are redacted.
