GOOGLE BOOKS

What this node is for
Operations: volume_search, volume_get, bookshelf_list, bookshelf_get. Docs:
https://developers.google.com/books/docs/v1/using.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://www.googleapis.com/books/v1. The node sends Key as a query parameter. A successful call
returns status ok, the HTTP status, and the provider body in data.

Operations

volume_search
The node sends GET /volumes. Required: q.

volume_get
The node sends GET /volumes/volume_id. Required: volume_id.

bookshelf_list
The node sends GET /users/user_id/bookshelves. Required: user_id.

bookshelf_get
The node sends GET /users/user_id/bookshelves/shelf_id. Required: user_id, shelf_id.

Input port: input
This port is required. Send one object.

operation
Which official HTTP operation to run. Accepted values: volume_search, volume_get,
bookshelf_list, bookshelf_get. Default: first listed or instance operation. Example:
'volume_search'.
Optional. Text.
Allowed values: volume_search, volume_get, bookshelf_list, bookshelf_get.

langRestrict
Sent with the call as langRestrict. Used by volume_search.
Optional. Text.

maxResults
Sent with the call as maxResults. Used by volume_search.
Optional. Text.

q
Sent with the call as q. Required for volume_search.
Optional. Text.

shelf_id
Sent with the call as shelf id. Required for bookshelf_get.
Optional. Text.

startIndex
Sent with the call as startIndex. Used by volume_search.
Optional. Text.

user_id
Sent with the call as user id. Required for bookshelf_list, bookshelf_get.
Optional. Text.

volume_id
Sent with the call as volume id. Required for volume_get.
Optional. Text.

printType
volumes.list printType. Accepted values: all, books, magazines. volume_search. Used by
volume_search.
Optional. Text.

orderBy
volumes.list orderBy. Accepted values: relevance, newest. volume_search. Used by volume_search.
Optional. Text.

filter
volumes.list filter. Accepted values: partial, full, free-ebooks, paid-ebooks, ebooks.
volume_search. Used by volume_search.
Optional. Text.

projection
volumes projection. Accepted values: full, lite. volume_search / volume_get. Used by volume_get,
volume_search.
Optional. Text.

download
volumes.list download=epub restricts to EPUB. volume_search. Used by volume_search.
Optional. Text.

Output port: output
This port is required. You receive one object.

status
Exact ok on HTTP 2xx.
Optional. Text.

http_status
Provider HTTP status code.
Optional. A number.

data
Parsed JSON body (or raw text if not JSON). Never includes the API secret.
Optional. An object.

Settings

Operation
Default operation when input.operation is blank. Accepted values: volume_search, volume_get,
bookshelf_list, bookshelf_get. Example: 'volume_search'.
Required. A choice.
Allowed values: volume_search, volume_get, bookshelf_list, bookshelf_get.

Key
Provider secret. Bind a StudioQuack secret. Do not log it, and do not put it on the input. Store
this as a secret. Do not send it on the input.
Required. A secret.

Timeout Seconds
Connect+read timeout seconds. Default 25. Keep under the engine sandbox request budget.
Optional. A number.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
