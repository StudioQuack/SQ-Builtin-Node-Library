FULLSTORY

What this node is for
This node uses the official Fullstory Server API V2 at https://api.fullstory.com/v2. Auth:
Authorization: Basic {apiKey}. Fullstory Server API V2 . users (session replay default-deny).

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://api.fullstory.com. The node sends API key in the Authorization header, after Basic. A
successful call returns status ok, the HTTP status, and the provider body in data.

Operations

user.get
The node sends GET /v2/users/id. Required: id.

user.search
The node sends GET /v2/users. No extra field is required.

session.search
The node sends GET /v2/sessions. No extra field is required.

event.search
The node sends GET /v2/sessions/sessionId/events. Required: sessionId.

Input port: input
This port is required. Send one object.

operation
Overrides config operation when non-blank. Accepted values: 'user.get', 'user.search',
'session.search', 'event.search'. segment.list is not offered.
Optional. Text.
Allowed values: user.get, user.search, session.search, event.search.

id
Fullstory-generated user id for user.get. Required for user.get.
Optional. Text.

sessionId
Provider session id for event.search (userId:sessionId form; path-encoded). Required for
event.search.
Optional. Text.

email
user.search / session.search email filter. Official email. Used by user.search, session.search.
Optional. Text.

uid
Customer user id for user.search / session.search. Used by user.search, session.search.
Optional. Text.

session_uid
Mutually exclusive with uid/email on session.search. Used by session.search.
Optional. Text.

limit
Page size. session.search default 20; single page only. Used by user.search, session.search,
event.search.
Optional. A number.

paginationToken
Next page token for user.search when the 200 body includes one. Used by user.search.
Optional. Text.

Output port: output
This port is required. You receive one object.

status
Exact 'ok' on HTTP 2xx.
Optional. Text.

http_status
Upstream status code.
Optional. A number.

data
Provider JSON. Highly sensitive for session.search / event.search . do not log.
Optional. An object.

Settings

Operation
Default operation when input.operation is blank. Accepted values: user.get, user.search,
session.search, event.search. session.search / event.search return replay URLs / event JSON .
operator DPA must allow.
Required. A choice.
Allowed values: user.get, user.search, session.search, event.search.

API key
Fullstory Server API key (StudioQuack secret). Sent as Authorization: Basic {apiKey} per V2
Users. Never log or place on INPUT. Admin/Architect required for many reads. Store this as a
secret. Do not send it on the input.
Required. A secret.

Timeout (seconds)
Per-request HTTP timeout. Positive number; 0 or less becomes 25. Use 60 for event.search. Keep
below the engine invoke budget.
Optional. A number.
Default: 25.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
