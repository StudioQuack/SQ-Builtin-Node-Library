THE GUARDIAN

What this node is for

Operations: search, item_get, tags, sections, editions.
https://open-platform.theguardian.com/documentation/. Guardian Open Platform terms.
Query api-key. Attribution required. Do not republish full text beyond the allowance.
Secrets stay in settings.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://content.guardianapis.com. The Api-Key setting is sent as the query
parameter api-key. On success the output has status ok, the HTTP status, and data with
the parsed body. Leave optional fields blank when you are not using them. Keep
credentials in the settings.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

search

GET https://content.guardianapis.com/search. No input field is marked required. Query
fields: q, section, from-date, to-date, page, page-size, and order-by.

tags

GET https://content.guardianapis.com/tags. No input field is marked required. Query
fields: q and page.

sections

GET https://content.guardianapis.com/sections. No input field is marked required. Query
fields: q.

editions

GET https://content.guardianapis.com/editions. No input field is marked required. Query
fields: q.

item_get

GET https://content.guardianapis.com/{item_id}. Requires item_id. Path fields: item_id.
Query fields: show-fields and show-tags.

Input port: input

This port is required. Send one object. Do not put secrets on this port. One The
Guardian request. Set operation plus the fields that operation requires. Do not put
secrets on this port. Example: {"operation":"search"}.

operation

Which official HTTP operation to run. Accepted values: search or item_get or tags or
sections or editions. Default: first listed or instance operation. Example: 'search'.
Optional.
Allowed values: search, item_get, tags, editions, and sections.
Default: first listed or instance operation.

from-date

From date. Search can send it as a query parameter. Optional.
Allowed values: text.

item_id

Item id. Item_get requires it in the URL path. Optional here. Required for item_get.
Allowed values: text.

order-by

Order by. Search can send it as a query parameter. Optional.
Allowed values: text.

page

search / tags page (1-based). Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

page-size

search page-size (1 to 50). Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

q

Q. Search can send it as a query parameter. tags can send it as a query parameter.
sections can send it as a query parameter. editions can send it as a query parameter.
Optional.
Allowed values: text.

section

Section. Search can send it as a query parameter. Optional.
Allowed values: text.

show-fields

Show fields. Item_get can send it as a query parameter. Optional.
Allowed values: text.

show-tags

Show tags. Item_get can send it as a query parameter. Optional.
Allowed values: text.

to-date

To date. Search can send it as a query parameter. Optional.
Allowed values: text.

Output port: output

The node returns one object on this port. Success: {status:'ok', http_status, data}.
Secrets never echoed. Errors raise a workflow error for the error boundary event
(INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets
are redacted.

status

Exact ok on HTTP 2xx. Optional.
Allowed values: text.

http_status

Provider HTTP status code. Optional.
Allowed values: a number.

data

Parsed JSON body (or raw text if not JSON). Never includes the API secret. Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Default operation when input.operation is blank. Accepted values: search or item_get or
tags or editions or sections. Example: 'search'. Required.
Allowed values: search, item_get, tags, editions, and sections.
Default: search.

Api-Key

Provider secret. Bind a StudioQuack secret. Never log, never put on INPUT. Store this as
a credential. Do not send it on the input. Required.
Allowed values: a secret.

Timeout Seconds

Connect+read timeout seconds. Default 25. Keep under the daemon sandbox request budget.
Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Success: {status:'ok',
http_status, data}. Secrets never echoed. Errors raise a workflow error for the error
boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code,
REQUEST_FAILED); secrets are redacted.
