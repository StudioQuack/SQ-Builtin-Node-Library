WIKIDATA

What this node is for

Official Wikibase Action API on www.wikidata.org: search (wbsearchentities) and
entity_get (wbgetentities). CC0 data. Required contact User-Agent. No scrape.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://www.wikidata.org. This call does not send an API key. On success the
output has status ok, the HTTP status, and data with the parsed body. Leave optional
fields blank when you are not using them. Keep credentials in the settings.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

search

GET https://www.wikidata.org/w/api.php?action=wbsearchentities&format=json. Requires
search. Query fields: search, language, limit, and type.

entity_get

GET https://www.wikidata.org/w/api.php?action=wbgetentities&format=json. Requires ids.
Query fields: ids, languages, and props.

Input port: input

This port is required. Send one object. Do not put secrets on this port. Per-invoke
fields for Wikidata. Do not put secrets here. Example: {"operation":"search"}.

operation

Overrides config operation. Accepted values: search or entity_get. Example: 'search'.
Optional.
Allowed values: search and entity_get.

search

search REQUIRED. Example: Earth. Optional here. Required for search.
Allowed values: text.

language

wbsearch language. Example: en. Optional.
Allowed values: text.

limit

Max hits. Example: 10. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

type

item or property. Example: item. Optional.
Allowed values: text.

ids

entity_get REQUIRED. Q/P ids pipe-separated. Example: Q2. Optional here. Required for
entity_get.
Allowed values: text.

languages

Label language filter. Example: en. Optional.
Allowed values: text.

props

labels or descriptions or claims or sitelinks. Example: labels or descriptions.
Optional.
Allowed values: labels, descriptions, and claims.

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

Default operation when input.operation is blank. Accepted values: search or entity_get.
Example: 'search'. Required.
Allowed values: search and entity_get.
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
