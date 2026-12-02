Slite

What this node is for

Slite API v1 via this node (nodes/slite/the operation list). Official Slite API v1. Header x-slite-api-key. Published rate limit 120 calls/minute. Often plan-gated. Official docs: OUTPUT is {status, http_status, data} or {error}. Secrets never appear on OUTPUT.

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://api.slite.com/v1. The node sends the api_key setting in the x-slite-api-key header.

Slite documents the key in the x-slite-api-key header. Notes are created and read under /v1/notes.

Operations

doc_create

Sends POST to /notes. Body fields: title, markdown, html, sliteml, parentNoteId, templateId, listPosition.

doc_get

Sends GET to /notes/{noteId}. Required input: noteId. Query fields: format, css, compact.

doc_update

Sends PUT to /notes/{noteId}. Required input: noteId. Body fields: title, markdown, html, sliteml, listPosition.

doc_delete

Sends DELETE to /notes/{noteId}. Required input: noteId.

doc_search

Sends GET to /search-notes. Query fields: query.

note_list

Sends GET to /notes. Query fields: parentNoteId, ownerId, orderBy, cursor.

channel_list

Sends GET to /notes. Query fields: parentNoteId, ownerId, orderBy, cursor.

account_me

Sends GET to /me.

Input port: input

This port is required. Send one object. One Slite official API call. Delivered as the input object. Set operation plus the path/query/body fields that operation lists in the operation list. Do not put secrets on this port. Example: {"operation":"doc_create"}.

operation
Which official HTTP verb to run. Overrides instance operation when non-blank. listen/trigger/webhook_listen never open a socket. they return an error telling you to use a workflow message event. Example: 'doc_create'.
Optional.
Allowed values: text.

title
Request field for operations that declare title as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Allowed values: text.

markdown
Slite note body (markdown). On create/update this is the official wire field. Alias: INPUT content is promoted to markdown when markdown is blank. Example: ' Hello'.
Optional.
Allowed values: text.

content
Agent-friendly alias for note body on doc_create/doc_update (mapped to markdown before HTTP). On doc_get, Slite returns body text in response field content.
Optional.
Allowed values: text.

html
Optional HTML body on create/update (official alternative to markdown).
Optional.
Allowed values: text.

format
doc_get query: content format md or html or sliteml (Slite format query param).
Optional.
Allowed values: text.

parentNoteId
Request field for operations that declare parentNoteId as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Allowed values: text.

templateId
Request field for operations that declare templateId as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Allowed values: text.

noteId
Request field for operations that declare noteId as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Allowed values: text.

query
Request field for operations that declare query as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Allowed values: text.

Output port: output

You receive one object on this port when the node finishes. result object. Success: status='ok', http_status, data (parsed JSON). Example: {"status":"ok","http_status":200,"data":{}}. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
Present on HTTP 2xx. Example: 'ok'.
Optional.
Allowed values: ok.

http_status
Provider HTTP status code. Example: 200.
Optional.
Allowed values: a number.

data
Parsed JSON body from the official API, or the raw string when not JSON. Example: {}.
Optional.
Allowed values: an object.

Settings

Operation
Default official API call for this instance when input.operation is blank. Default: doc_create. Example: doc_create.
Required.
Default: doc_create.
Allowed values: doc_create, doc_get, doc_update, doc_delete, doc_search, note_list, channel_list, or account_me.

Api Key
Provider credential for auth.type=header (configKey api_key). REQUIRED secret. StudioQuack secret binding only; never put this on INPUT. Never logged. Example: 'redacted-token'.
Required.
Allowed values: a secret. Do not put this value on the input port.

Timeout (seconds)
Connect+read timeout for the official HTTPS call. Positive integer. Blank/0/negative becomes 25. Example: 25.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
