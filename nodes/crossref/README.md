CROSSREF

What this node is for

Operations: works_search, work_get, funders. Docs: https://www.crossref.org/documentation/retrieve-metadata/rest-api/.

How it works

Calls go to https://api.crossref.org/v1. This node does not attach a credential header of its own. Pick an operation, then send the fields that operation needs. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

works_search
GET /works. Query fields: query, rows, offset, filter, mailto, and cursor.

work_get
GET /works/{doi}. Requires doi. Query fields: mailto.

funders
GET /funders. Query fields: query, rows, offset, and mailto.

Input port: input

This port is required. Send one object. One Crossref request. Set operation plus the fields that operation requires.

operation
Which official HTTP operation to run. EXACT values: works_search, work_get, funders. Default: first listed or instance operation.
Optional.
Default: first.
Allowed values: text.

doi
Sent as path, query, or JSON body field doi for the selected operation. Omit when unused. Do not put secrets here.
Optional on the form. Required for work_get.
Allowed values: text.

filter
Sent as path, query, or JSON body field filter for the selected operation. Omit when unused. Do not put secrets here.
Optional.
Also sent on works_search.
Allowed values: text.

mailto
Sent as path, query, or JSON body field mailto for the selected operation. Omit when unused. Do not put secrets here.
Optional.
Also sent on works_search, work_get, and funders.
Allowed values: text.

offset
Sent as path, query, or JSON body field offset for the selected operation. Omit when unused. Do not put secrets here.
Optional.
Also sent on works_search and funders.
Allowed values: text.

query
Sent as path, query, or JSON body field query for the selected operation. Omit when unused. Do not put secrets here.
Optional.
Also sent on works_search and funders.
Allowed values: text.

rows
Sent as path, query, or JSON body field rows for the selected operation. Omit when unused. Do not put secrets here.
Optional.
Also sent on works_search and funders.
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
Default operation when input.operation is blank. EXACT: works_search, work_get, funders. Example: 'works_search'.
Required.
Default: works_search.
Allowed values: works_search, work_get, funders.

Mailto
Polite-pool contact email sent as mailto=. Recommended.
Optional.
Allowed values: text.

Timeout Seconds
Connect+read timeout seconds. Default 25. Keep under the daemon sandbox request budget.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later.
