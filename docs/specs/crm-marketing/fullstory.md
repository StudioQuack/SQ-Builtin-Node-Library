FULLSTORY

What this node is for

Official Fullstory Server API V2 at https://api.fullstory.com/v2. Auth: Authorization:
Basic {apiKey}. Session replay URLs and event streams are highly sensitive (DPA).
segment.list is omitted (V1-only).

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the API key on the Authorization header, with the prefix Basic.

Calls go to https://api.fullstory.com.

Timeout (seconds) limits how long the node waits. A blank or non-positive value uses 25
seconds.

Send one object on the input with the fields that operation needs. Leave out fields you
are not using. Do not put secrets on the input.

A successful call returns status, http_status, and data. status is ok. http_status is
the vendor status code. data is the vendor body. JSON is parsed into an object. Any
other body is returned as text.

Operations

user.get
Fetch Fullstory user by FS id. The node calls GET
https://api.fullstory.com/v2/users/{id}. Text in braces is filled from the setting or
the input field with that name. Required: id.

user.search
List users matching filter criteria. The node calls GET
https://api.fullstory.com/v2/users. The query string includes email, uid, limit, and
paginationToken.

session.search
Recent replay URLs by uid, email, or session_uid. The node calls GET
https://api.fullstory.com/v2/sessions. The query string includes uid, email,
session_uid, and limit.

event.search
Captured events for one session (Activation). The node calls GET
https://api.fullstory.com/v2/sessions/{sessionId}/events. Text in braces is filled from
the setting or the input field with that name. Required: sessionId. The query string
includes limit.

Input port: input

This port is required. Send one object.
Per-operation fields. Do not put apiKey here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: user.get, user.search, session.search, and event.search. Default is
user.get.

id
Fullstory-generated user id for user.get. Fullstory-generated user id. FS user id.
Required for user.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

sessionId
Provider session id for event.search (userId:sessionId form; path-encoded). Required for
event.search.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

email
user.search and session.search email filter. Official email. Used when the operation is
user.search and session.search.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

uid
Customer user id for user.search and session.search. Used when the operation is
user.search and session.search.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

session_uid
Mutually exclusive with uid/email on session.search. Used when the operation is
session.search.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

limit
Page size. session.search default 20; single page only. Used when the operation is
user.search, session.search, and event.search.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

paginationToken
Next page token for user.search when the 200 body includes one. Used when the operation
is user.search.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data. Do not persist replay
URLs.

status
HTTP status.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON. Highly sensitive for session.search and event.search, do not log.
Returned with the result. The value is an object.
Allowed values: an object.

Settings

Settings stay on the node. A secret is not returned on the output and should not be sent
on the input.

Operation
Default operation when input.operation is blank. session.search and event.search return
replay URLs and event JSON, operator DPA must allow.
Required. The value is one of the listed choices.
Allowed values: user.get, user.search, session.search, and event.search. Default is
user.get.

API key
Stored as apiKey. Fullstory Server API key. Sent as Authorization: Basic {apiKey} per V2
Users. Do not put it on the input. Admin/Architect required for many reads. This is a
secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 25. Use 60
for event.search.
Optional. The value is a number.
Allowed values: a number. Default is 25.

When the call fails

The output does not include secret settings. A failure is a workflow error you can catch
with an error boundary event.

Invalid input means a required value is missing or a value is not one this node accepts.
The node does not call the vendor.

Authentication failed means the vendor rejected the credential. Check the secret
settings, the account permissions, and the host.

Rate limited means the vendor is throttling the account. Wait, then try again.

An HTTP error means the vendor returned an error status. The error name includes that
status, such as HTTP_400, HTTP_401, or HTTP_422. Read the vendor message to see which
field it rejected.

Request failed means the call did not finish. Check the timeout setting, the address,
and that the vendor can be reached.
