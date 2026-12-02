Open Library

What this node is for

Operations: search, work_get, edition_get, author_get, isbn_get. Docs: https://openlibrary.org/developers/api. Internet Archive / Open Library terms.

How it works

The node calls https://openlibrary.org.

This node does not send an API key. The default wait is 25 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. search sends GET /search.json. Required fields: q. Query fields: q, limit, page. work_get sends GET /works/{work_id}.json. Required fields: work_id. edition_get sends GET /books/{edition_id}.json. Required fields: edition_id. author_get sends GET /authors/{author_id}.json. Required fields: author_id. isbn_get sends GET /isbn/{isbn}.json. Required fields: isbn.

Input port: input

This port is required. One Open Library request. Set operation plus the fields that operation requires. Delivered as the input. Do not put secrets on this port. Example: {"operation":"search"}.

operation

Which official HTTP operation to run. EXACT values: search, work_get, edition_get, author_get, isbn_get. Default: first listed or instance operation. Example: 'search'.
Text. Optional.

author_id

Sent as path, query, or JSON body field author_id for the selected operation. Omit when unused. Do not put secrets here.
Text. Optional. Required for author_get.

edition_id

Sent as path, query, or JSON body field edition_id for the selected operation. Omit when unused. Do not put secrets here.
Text. Optional. Required for edition_get.

isbn

Sent as path, query, or JSON body field isbn for the selected operation. Omit when unused. Do not put secrets here.
Text. Optional. Required for isbn_get.

limit

Sent as path, query, or JSON body field limit for the selected operation. Omit when unused. Do not put secrets here.
Text. Optional. Used by search.

page

Sent as path, query, or JSON body field page for the selected operation. Omit when unused. Do not put secrets here.
Text. Optional. Used by search.

q

Sent as path, query, or JSON body field q for the selected operation. Omit when unused. Do not put secrets here.
Text. Optional. Required for search.

work_id

Sent as path, query, or JSON body field work_id for the selected operation. Omit when unused. Do not put secrets here.
Text. Optional. Required for work_get.

Output port: output

This port is required. Success: {status:'ok', http_status, data}. Secrets never echoed. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted.

status

Exact ok on HTTP 2xx.
Text. Optional.

http_status

Provider HTTP status code.
Number. Optional. Default: 0.

data

Parsed JSON body (or raw text if not JSON). Never includes the API secret.
Object. Optional.

Settings

Operation

Default operation when input.operation is blank. EXACT: search, work_get, isbn_get, author_get, edition_get. Example: 'search'.
Stored as operation. Required. Choice. Default: search. Allowed values: search, work_get, isbn_get, author_get, edition_get.

Timeout Seconds

Connect+read timeout seconds. Default 25. Keep under the daemon sandbox request budget.
Stored as timeout_seconds. Optional. Number. Default: 25.

When the call fails

Success: {status:'ok', http_status, data}. Secrets never echoed. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
